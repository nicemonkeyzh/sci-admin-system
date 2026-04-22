package com.hb0730.boot.admin.modules.sci.monitor.model.query;

import com.hb0730.boot.admin.data.domain.TreeData;
import com.hb0730.boot.admin.modules.sci.monitor.model.entity.SciActUserinfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString
public class SciActUserinfoTree extends SciActUserinfo implements TreeData<SciActUserinfoTree> {
    @Schema(description = "子菜单")
    private List<SciActUserinfoTree> children = new ArrayList<>();

    public SciActUserinfoTree setChildren(List<SciActUserinfoTree> children) {
        this.children = children;
        return this;
    }
    public List<SciActUserinfoTree> getChildren() {
        return children;
    }

}
