package com.hb0730.boot.admin.modules.sci.monitor.controller;

import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.modules.sci.science.service.SciPaperConferenceService;
import com.hb0730.boot.admin.security.model.UserInfo;
import com.hb0730.boot.admin.security.util.SecurityUtil;
import javax.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.core.io.Resource;

import java.io.*;
import java.net.MalformedURLException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;


@RestController
@RequestMapping("/sci/file")
@RequiredArgsConstructor
public class SciFileController {
    private final SciPaperConferenceService sciPaperConferenceService;
    @Value("${file.upload-dir}")
    private String uploadDir;

    @PostMapping("/upload")
    public R<String> handleFileUploadAppendix(@RequestParam("file") MultipartFile file) {
        // 1. 检查文件是否为空
        if (file.isEmpty()) {
            return R.NG("请先选择一个文件上传。");
        }

        // 获取当前用户信息
        UserInfo userInfo = SecurityUtil.getCurrentUser();
        if (userInfo == null) {
            return R.NG("用户未登录！");
        }
        // 动态生成用户专属的文件保存路径
        String userDir = "/" + userInfo.getDepartment() + "/" + userInfo.getNickname() + "/";
        File directory = new File(uploadDir + userDir);
        if (!directory.exists() && !directory.mkdirs()) {
            return R.NG("无法创建文件目录！");
        }

        // 3. 保存新文件
        String newFilePath = userDir + System.currentTimeMillis() + "_" + file.getOriginalFilename();  // 新文件名加时间戳
//        System.out.println(newFilePath);
        try {
            file.transferTo(new File(uploadDir+newFilePath));
            return R.OK(newFilePath);  // 返回新文件的保存路径
        } catch (IOException e) {
            return R.NG("文件上传失败！");
        }
    }
    @GetMapping("/preview")
    public ResponseEntity<Resource> previewPDF(@RequestParam String path) throws MalformedURLException {
        try {
            // 对路径进行 URL 解码，解决中文字符的问题
            String decodedPath = URLDecoder.decode(path, StandardCharsets.UTF_8.name());
            System.out.println(decodedPath);  // 打印解码后的路径，便于调试

            // 构造文件路径
            Path filePath = Paths.get(uploadDir,decodedPath);
            System.out.println(filePath);
            // 使用 FileSystemResource 而不是 UrlResource
            Resource resource = new FileSystemResource(filePath);

            // 设置响应头，指定返回的是 PDF 文件
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);

            // 返回资源实体
            return ResponseEntity.ok()
                    .headers(headers)
                    .body(resource);
        } catch (Exception e) {
            e.printStackTrace();  // 打印异常信息，便于调试
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(null);  // 返回错误信息
        }
    }

    @PostMapping("/download")
    public ResponseEntity<Resource> downloadPDF(@RequestBody List<String> pathList) throws IOException {
        if (pathList == null || pathList.isEmpty()) {
            return ResponseEntity.badRequest().build(); // 返回 400 错误
        }

        System.out.println(pathList);

        // 如果只有一个文件，直接下载
        if (pathList.size() == 1) {
            File pdfFile = new File(uploadDir+pathList.get(0));
            if (!pdfFile.exists()) {
                return ResponseEntity.notFound().build(); // 返回 404 错误
            }

            Resource resource = new UrlResource(pdfFile.toURI());
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            String encodedFilename = URLEncoder.encode(pdfFile.getName(), StandardCharsets.UTF_8.toString());
            headers.setContentDispositionFormData("attachment", encodedFilename);
            return ResponseEntity.ok()
                    .headers(headers)
                    .body(resource);
        }

        // 如果有多个文件，打包成 ZIP 文件
        File zipFile = File.createTempFile("pdfs", ".zip");

        try (FileOutputStream fos = new FileOutputStream(zipFile);
             ZipOutputStream zos = new ZipOutputStream(fos)) {

            Set<String> addedFiles = new HashSet<>(); // 用于追踪已添加的文件名

            for (String path : pathList) {
                File pdfFile = new File(uploadDir+path);
                if (pdfFile.exists()) {
                    String fileName = pdfFile.getName();
                    String uniqueFileName = fileName;

                    // 检查是否已经添加过同名文件
                    int count = 1;
                    while (addedFiles.contains(uniqueFileName)) {
                        uniqueFileName = fileName.replace(".", "_" + count++ + ".");
                    }
                    addedFiles.add(uniqueFileName);

                    try (FileInputStream fis = new FileInputStream(pdfFile)) {
                        ZipEntry zipEntry = new ZipEntry(uniqueFileName);
                        zos.putNextEntry(zipEntry);

                        byte[] buffer = new byte[1024];
                        int length;
                        while ((length = fis.read(buffer)) >= 0) {
                            zos.write(buffer, 0, length);
                        }
                        zos.closeEntry();
                    }
                }
            }
        }
        // 返回 ZIP 文件作为下载
        Resource resource = new UrlResource(zipFile.toURI());
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"pdfs.zip\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .contentLength(zipFile.length())
                .body(resource);
    }
    private void setExcelResponseProp(HttpServletResponse response, String rawFileName) throws UnsupportedEncodingException {
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        String fileName = URLEncoder.encode(rawFileName, "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");
    }
    // 删除文件的接口
    @DeleteMapping("/delete")
    public R<String> deleteFile(@Validated @RequestBody String filePath) {
        System.out.println(filePath);
        filePath = filePath.replace("\"", "");
        // 校验文件路径
        if (filePath == null || filePath.isEmpty()) {
            return R.NG("文件路径不能为空");
        }
        // 根据路径创建文件对象
        File file = new File(uploadDir+filePath);
        // 路径是个文件且不为空时删除文件
        if (file.isFile() && file.exists()) {
            return file.delete() ? R.OK("删除成功") : R.NG("删除失败");
        }
        return R.NG("删除失败");
    }
}
