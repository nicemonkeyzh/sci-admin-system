package com.hb0730.boot.admin.modules.sci.monitor.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hb0730.boot.admin.modules.sci.monitor.model.entity.SciSum;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

public interface SciSumMapper extends BaseMapper<SciSum> {


    List<SciSum> selectDetailByYear(String year);

    List<SciSum> selectCensusByYear(String year);
}
