package com.hb0730.boot.admin.modules.sci.science.mapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.hb0730.boot.admin.modules.sci.science.model.entity.SciPaperJournal;
import com.hb0730.boot.admin.modules.sci.science.model.query.SciPaperJournalQuery;

import java.util.List;

/**
* @author 31673
* @description 针对表【sci_paper_journal(科研期刊论文表)】的数据库操作Mapper
* @createDate 2024-10-24 12:39:19
* @Entity com.hb0730.boot.admin.modules.sci.entity.SciPaperJournal
*/
public interface SciPaperJournalMapper extends BaseMapper<SciPaperJournal> {

    List<SciPaperJournal> queryPage(Page<SciPaperJournal> page, SciPaperJournalQuery query);

    int updateByIds(Integer status, List<String> ids);
}




