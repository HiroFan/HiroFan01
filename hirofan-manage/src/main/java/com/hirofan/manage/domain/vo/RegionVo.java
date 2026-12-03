package com.hirofan.manage.domain.vo;

import com.hirofan.manage.domain.Region;
import lombok.Data;

@Data
public class RegionVo extends Region
{
    //点位数量
    private int nodeCount;
}
