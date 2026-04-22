package com.hb0730.boot.admin.modules.sys.system.service;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.alibaba.excel.EasyExcel;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hb0730.boot.admin.base.R;
import com.hb0730.boot.admin.base.util.PasswordUtil;
import com.hb0730.boot.admin.core.service.BaseServiceImpl;
import com.hb0730.boot.admin.data.domain.BasePage;
import com.hb0730.boot.admin.modules.sys.system.event.SysUserImportListener;
import com.hb0730.boot.admin.modules.sys.system.mapper.SysRoleMapper;
import com.hb0730.boot.admin.modules.sys.system.mapper.SysUserMapper;
import com.hb0730.boot.admin.modules.sys.system.mapper.SysUserRoleMapper;
import com.hb0730.boot.admin.modules.sys.system.model.dto.SysUserImportExcelDTO;
import com.hb0730.boot.admin.modules.sys.system.model.dto.SysUserImportFailItemDTO;
import com.hb0730.boot.admin.modules.sys.system.model.dto.SysUserImportResultDTO;
import com.hb0730.boot.admin.modules.sys.system.model.entity.SysRole;
import com.hb0730.boot.admin.modules.sys.system.model.entity.SysUser;
import com.hb0730.boot.admin.modules.sys.system.model.entity.SysUserRole;
import com.hb0730.boot.admin.modules.sys.system.model.query.UserQuery;
import com.hb0730.boot.admin.modules.sys.system.model.vo.UserVO;
import com.hb0730.boot.admin.security.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Nonnull;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 用户服务
 *
 * @author <a href="mailto:huangbing0730@gmail">hb0730</a>
 * @date 2023/2/4
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SysUserService extends BaseServiceImpl<SysUserMapper, SysUser> {

    private final SysUserMapper sysUserMapper;
    private final SysRoleMapper sysRoleMapper;
    private final SysUserRoleMapper sysUserRoleMapper;

    /**
     * 根据用户名获取用户信息
     *
     * @param username 用户名
     * @return 用户信息
     */
    public Optional<SysUser> loadUserByUsername(String username) {
        LambdaQueryWrapper<SysUser> queryWrapper = Wrappers.lambdaQuery(SysUser.class)
                .eq(SysUser::getUsername, username);
        return Optional.ofNullable(getOne(queryWrapper));
    }

    /**
     * 获取用户角色编码
     *
     * @param username 用户名
     * @return 角色编码集合
     */
    @Nonnull
    public Set<String> getRoleCodeByUsername(String username) {
        Set<String> res = this.baseMapper.getRoleCodeByUsername(username);
        return res == null ? Collections.emptySet() : res;
    }

    /**
     * 获取全部角色编码
     *
     * @return 角色编码集合
     */
    public Set<String> allRoleCode() {
        Set<String> res = this.baseMapper.allRoleCode();
        return res == null ? Collections.emptySet() : res;
    }

    /**
     * 根据用户ID获取角色ID集合
     *
     * @param userId 用户ID
     * @return 角色ID集合
     */
    public Set<String> queryRoleIdsByUserId(String userId) {
        Set<String> res = baseMapper.queryUserRole(userId);
        return res == null ? Collections.emptySet() : res;
    }

    /**
     * 分页查询用户
     *
     * @param query 查询条件
     * @return 分页结果
     */
    public BasePage<UserVO> queryPage(UserQuery query) {
        Page<UserVO> page = new Page<>(query.getCurrent(), query.getSize());
        List<UserVO> vos = this.baseMapper.queryPage(page, query);
        return new BasePage<>(page.getCurrent(), page.getSize(), page.getTotal(), vos);
    }

    /**
     * 列表查询用户
     *
     * @param query 查询条件
     * @return 列表结果
     */
    public List<UserVO> queryList(UserQuery query) {
        return this.baseMapper.queryPage(null, query);
    }

    /**
     * 帐号是否存在（对外接口返回）
     *
     * @param username 帐号
     * @return 是否存在
     */
    public R<Boolean> hashUsername(String username) {
        return R.OK(existsByUsername(username));
    }

    /**
     * 根据ID获取详情
     *
     * @param id 用户ID
     * @return 用户详情
     */
    public R<UserVO> detail(String id) {
        SysUser user = getById(id);
        UserVO res = BeanUtil.toBean(user, UserVO.class);
        res.setPassword(null);
        return R.OK(res);
    }

    /**
     * 根据用户名获取详情
     *
     * @param username 用户名
     * @return 用户详情
     */
    public R<UserVO> detailByUsername(String username) {
        LambdaQueryWrapper<SysUser> queryWrapper = Wrappers.lambdaQuery(SysUser.class)
                .eq(SysUser::getUsername, username);
        SysUser user = getOne(queryWrapper);
        UserVO res = BeanUtil.toBean(user, UserVO.class);
        res.setPassword(null);
        return R.OK(res);
    }

    /**
     * 根据用户ID获取角色ID集合
     *
     * @param id 用户ID
     * @return 角色ID列表
     */
    public R<List<String>> getRoleIdsByUserId(String id) {
        Set<String> roleIds = this.queryRoleIdsByUserId(id);
        return R.OK(new ArrayList<>(roleIds));
    }

    /**
     * 新增用户
     *
     * @param vo 用户VO
     * @return 结果
     */
    @Transactional(rollbackFor = Exception.class)
    public R<UserVO> save(UserVO vo) {
        String username = vo.getUsername();
        if (existsByUsername(username)) {
            return R.NG("帐号已存在");
        }

        String password = vo.getPassword();
        if (StrUtil.isBlank(password)) {
            return R.NG("密码不能为空");
        }

        String newPassword = PasswordUtil.encoder(password);
        SysUser user = BeanUtil.toBean(vo, SysUser.class);
        user.setPassword(newPassword);
        user.setPhone(vo.getPhone());

        // 默认启用
        if (user.getIsEnabled() == null) {
            user.setIsEnabled(1);
        }

        // 保存用户
        super.save(user);

        // 保存角色关系
        List<String> roleIds = vo.getRoleIds();
        if (CollectionUtil.isNotEmpty(roleIds)) {
            baseMapper.saveUserRole(user.getId(), new HashSet<>(roleIds));
        }

        return R.OK(vo);
    }

    /**
     * 更新用户
     *
     * @param id 用户ID
     * @param vo 用户VO
     * @return 结果
     */
    @Transactional(rollbackFor = Exception.class)
    public R<UserVO> updateById(String id, UserVO vo) {
        SysUser user = getById(id);
        if (user == null) {
            return R.NG("用户不存在");
        }

        BeanUtil.copyProperties(vo, user);
        if (StrUtil.isNotBlank(vo.getPhone())) {
            user.setPhone(vo.getPhone());
        }

        super.updateById(user);

        List<String> roleIds = vo.getRoleIds();
        baseMapper.delUserRoleByUserid(user.getId());
        if (CollectionUtil.isNotEmpty(roleIds)) {
            baseMapper.saveUserRole(user.getId(), new HashSet<>(roleIds));
        }

        return R.OK(vo);
    }

    /**
     * 批量删除用户
     *
     * @param ids 用户ID集合
     * @return 结果
     */
    @Transactional(rollbackFor = Exception.class)
    public R<String> deleteByIds(List<String> ids) {
        if (CollectionUtil.isEmpty(ids)) {
            return R.NG("参数不能为空");
        }
        removeByIds(ids);
        baseMapper.delUserRoleByUserids(ids);
        return R.OK();
    }

    /**
     * 重置密码
     *
     * @param username 用户名
     * @param passwd 新密码
     * @return 结果
     */
    public R<String> resetPassword(@Nonnull String username, @Nonnull String passwd) {
        String newPassword = PasswordUtil.encoder(passwd);
        this.baseMapper.resetPassword(username, newPassword);
        return R.OK();
    }

    /**
     * 修改密码
     *
     * @param username 用户名
     * @param oldPasswd 旧密码
     * @param newPasswd 新密码
     * @return 结果
     */
    public R<String> changePasswd(@Nonnull String username, @Nonnull String oldPasswd, @Nonnull String newPasswd) {
        SysUser user = baseMapper.getByUsername(username);
        if (user == null) {
            return R.NG("用户不存在");
        }
        if (!PasswordUtil.matches(oldPasswd, user.getPassword())) {
            return R.NG("原密码错误");
        }
        String newPassword = PasswordUtil.encoder(newPasswd);
        this.baseMapper.resetPassword(username, newPassword);
        return R.OK();
    }

    /**
     * 获取当前登录人信息
     *
     * @return 当前用户信息
     */
    public R<SysUser> getSelfInfo() {
        String username = SecurityUtil.getCurrentUsername();
        SysUser user = baseMapper.getByUsername(username);
        if (user == null) {
            return R.NG("用户不存在");
        }
        return R.OK(user);
    }

    /**
     * 根据用户名更新信息
     *
     * @param username 用户名
     * @param user 用户信息
     * @return 结果
     */
    public R<String> updateByName(String username, SysUser user) {
        baseMapper.updateByUsername(username, user);
        return R.OK("更新成功");
    }

    /**
     * 导入用户 Excel
     *
     * 处理流程：
     * 1. 读取上传的 Excel 文件
     * 2. 按模板表头解析为 SysUserImportExcelDTO 集合
     * 3. 预提取 Excel 中所有帐号
     * 4. 一次性批量查询数据库已存在帐号，做查重优化
     * 5. 逐行校验数据
     * 6. 校验通过后写入 sys_user
     * 7. 同时写入 sys_user_role，初始化默认角色 user
     *
     * @param file 上传的 Excel 文件
     * @return 导入结果
     */
    @Transactional(rollbackFor = Exception.class)
    public SysUserImportResultDTO importUserExcel(MultipartFile file) {
        SysUserImportResultDTO result = new SysUserImportResultDTO();

        try (InputStream inputStream = file.getInputStream()) {
            SysUserImportListener listener = new SysUserImportListener();

            EasyExcel.read(inputStream, SysUserImportExcelDTO.class, listener)
                    .sheet()
                    .headRowNumber(1)
                    .doRead();

            List<SysUserImportExcelDTO> rows = listener.getDataList();
            result.setTotal(rows.size());

            // 查询默认角色 user
            SysRole defaultRole = getDefaultUserRole();
            if (defaultRole == null) {
                result.setAllSuccess(false);
                result.setFailCount(result.getTotal());
                result.setMessage("系统中不存在 role_code = user 的默认角色，无法完成导入");
                return result;
            }

            // Excel 内部帐号查重集合
            Set<String> excelUsernameSet = new HashSet<>();

            // 批量提取 Excel 中所有非空 username
            Set<String> importUsernames = rows.stream()
                    .filter(Objects::nonNull)
                    .map(SysUserImportExcelDTO::getUsername)
                    .filter(StringUtils::hasText)
                    .map(this::trim)
                    .collect(Collectors.toSet());

            // 批量查询数据库已存在帐号
            Set<String> dbUsernameSet = new HashSet<>();
            if (CollectionUtil.isNotEmpty(importUsernames)) {
                List<SysUser> existsUsers = sysUserMapper.selectList(
                        new LambdaQueryWrapper<SysUser>()
                                .in(SysUser::getUsername, importUsernames)
                                .select(SysUser::getUsername)
                );
                dbUsernameSet = existsUsers.stream()
                        .map(SysUser::getUsername)
                        .filter(StringUtils::hasText)
                        .collect(Collectors.toSet());
            }

            // 逐行处理
            for (int i = 0; i < rows.size(); i++) {
                SysUserImportExcelDTO row = rows.get(i);
                int excelRowNum = i + 2;

                // 空行跳过
                if (isAllBlank(row)) {
                    continue;
                }

                String errorMsg = validateRow(row, excelRowNum, excelUsernameSet, dbUsernameSet);
                if (StringUtils.hasText(errorMsg)) {
                    result.getFailDetails().add(buildFailItem(row, excelRowNum, errorMsg));
                    continue;
                }

                SysUser user = convertToEntity(row);

                // 先生成ID再插入
                user.setId(generateId());

                // 审计字段
                user.setCreated(LocalDateTime.now());
                user.setCreatedBy(SecurityUtil.getCurrentUsername());
                user.setModified(LocalDateTime.now());
                user.setModifiedBy(SecurityUtil.getCurrentUsername());

                // 插入用户
                sysUserMapper.insert(user);

                // 插入用户角色关系
                SysUserRole userRole = new SysUserRole();
                userRole.setId(generateId());
                userRole.setUserId(user.getId());
                userRole.setRoleId(defaultRole.getId());
                sysUserRoleMapper.insert(userRole);

                result.setSuccessCount(result.getSuccessCount() + 1);
            }

            result.setFailCount(result.getFailDetails().size());

            if (result.getFailCount() == 0) {
                result.setAllSuccess(true);
                result.setMessage("全部导入成功");
            } else {
                result.setAllSuccess(false);
                result.setMessage("部分数据导入失败，请下载失败明细");
            }

            return result;

        } catch (Exception e) {
            log.error("导入用户 Excel 失败", e);
            result.setAllSuccess(false);
            result.setMessage("导入失败：" + e.getMessage());
            return result;
        }
    }

    /**
     * 构造导入失败明细
     *
     * @param row 当前Excel行数据
     * @param excelRowNum Excel实际行号
     * @param errorMsg 错误信息
     * @return 失败明细对象
     */
    private SysUserImportFailItemDTO buildFailItem(SysUserImportExcelDTO row, int excelRowNum, String errorMsg) {
        SysUserImportFailItemDTO failItem = new SysUserImportFailItemDTO();
        failItem.setRowNum(excelRowNum);
        failItem.setUsername(StringUtils.hasText(row.getUsername()) ? trim(row.getUsername()) : "");
        failItem.setNickname(StringUtils.hasText(row.getNickname()) ? trim(row.getNickname()) : "");
        failItem.setMessage(errorMsg);
        return failItem;
    }


    /**
     * 校验单行导入数据是否合法
     *
     * @param row Excel 当前行
     * @param excelRowNum Excel 实际行号
     * @param excelUsernameSet Excel 内部用户名查重集合
     * @param dbUsernameSet 数据库中已存在用户名集合
     * @return 错误信息；通过返回 null
     */
    private String validateRow(SysUserImportExcelDTO row,
                               int excelRowNum,
                               Set<String> excelUsernameSet,
                               Set<String> dbUsernameSet) {

        if (!StringUtils.hasText(row.getDepartment())) {
            return "第" + excelRowNum + "行：院系部门不能为空";
        }

        if (!StringUtils.hasText(row.getUsername())) {
            return "第" + excelRowNum + "行：帐号不能为空";
        }

        if (!StringUtils.hasText(row.getNickname())) {
            return "第" + excelRowNum + "行：姓名不能为空";
        }

        String username = trim(row.getUsername());

        if (!username.matches("\\d{5}")) {
            return "第" + excelRowNum + "行：帐号必须为5位数字";
        }

        if (trim(row.getNickname()).length() > 50) {
            return "第" + excelRowNum + "行：姓名长度不能超过50个字符";
        }

        if (StringUtils.hasText(row.getSex())
                && !"男".equals(trim(row.getSex()))
                && !"女".equals(trim(row.getSex()))) {
            return "第" + excelRowNum + "行：性别只能填写“男”或“女”";
        }

        if (excelUsernameSet.contains(username)) {
            return "第" + excelRowNum + "行：帐号重复（Excel内重复）";
        }
        excelUsernameSet.add(username);

        if (dbUsernameSet.contains(username)) {
            return "第" + excelRowNum + "行：帐号已存在于系统中";
        }

        return null;
    }


    /**
     * 将 Excel DTO 转换为 SysUser 实体
     *
     * @param row Excel DTO
     * @return SysUser 实体
     */
    private SysUser convertToEntity(SysUserImportExcelDTO row) {
        SysUser user = new SysUser();

        user.setDepartment(trim(row.getDepartment()));
        user.setUsername(trim(row.getUsername()));
        user.setNickname(trim(row.getNickname()));
        user.setIdnumber(trim(row.getIdnumber()));
        user.setPhone(trim(row.getPhone()));
        user.setMajor(trim(row.getMajor()));
        user.setJobtitle(trim(row.getJobtitle()));
        user.setDegree(trim(row.getDegree()));
        user.setGraduate(trim(row.getGraduate()));
        user.setNation(trim(row.getNation()));
        user.setEmail(trim(row.getEmail()));

        String sex = trim(row.getSex());
        if ("男".equals(sex)) {
            user.setSex(1);
        } else if ("女".equals(sex)) {
            user.setSex(0);
        } else {
            user.setSex(null);
        }

        // 默认密码：AYNU@ + 帐号
        String rawPassword = "AYNU@" + user.getUsername();
        user.setPassword(PasswordUtil.encoder(rawPassword));

        // 默认启用
        user.setIsEnabled(1);

        return user;
    }

    /**
     * 判断一行是否整行空白
     *
     * @param row Excel 行对象
     * @return true-整行空白；false-存在内容
     */
    private boolean isAllBlank(SysUserImportExcelDTO row) {
        return !StringUtils.hasText(row.getDepartment())
                && !StringUtils.hasText(row.getUsername())
                && !StringUtils.hasText(row.getNickname())
                && !StringUtils.hasText(row.getSex())
                && !StringUtils.hasText(row.getIdnumber())
                && !StringUtils.hasText(row.getPhone())
                && !StringUtils.hasText(row.getMajor())
                && !StringUtils.hasText(row.getJobtitle())
                && !StringUtils.hasText(row.getDegree())
                && !StringUtils.hasText(row.getGraduate())
                && !StringUtils.hasText(row.getNation())
                && !StringUtils.hasText(row.getEmail());
    }

    /**
     * 查询默认角色 user
     *
     * @return 角色对象
     */
    private SysRole getDefaultUserRole() {
        return sysRoleMapper.selectOne(
                new LambdaQueryWrapper<SysRole>()
                        .eq(SysRole::getRoleCode, "user")
                        .last("limit 1")
        );
    }

    /**
     * 判断帐号是否已存在
     *
     * @param username 帐号
     * @return true-存在，false-不存在
     */
    private boolean existsByUsername(String username) {
        return this.count(
                Wrappers.lambdaQuery(SysUser.class)
                        .eq(SysUser::getUsername, username)
        ) > 0;
    }

    /**
     * 去除字符串前后空格
     *
     * @param str 原字符串
     * @return 去空格后的字符串
     */
    private String trim(String str) {
        return str == null ? null : str.trim();
    }
    private String generateId() {
        return UUID.randomUUID().toString().replace("-", "").toLowerCase();
    }

}
