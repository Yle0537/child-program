package com.dawn.system.domain;

import com.dawn.common.annotation.Excel;
import com.dawn.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;

/**
 * 会员等级对象 db_vip_item
 */
public class VipItem extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 会员商品ID
     */
    private Long id;

    /**
     * 会员等级名称
     */
    @Excel(name = "会员等级名称")
    private String title;

    /**
     * 会员价格
     */
    @Excel(name = "会员价格")
    private BigDecimal price;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("title", getTitle())
                .append("price", getPrice())
                .toString();
    }
}
