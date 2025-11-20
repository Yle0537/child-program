package com.dawn.system.domain;

import com.dawn.common.annotation.Excel;
import com.dawn.common.core.domain.BaseEntity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;
import java.util.List;

/**
 * 博客文章管理对象 db_blog
 */
public class Blog extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 文章ID
     */
    private Long id;

    /**
     * 文章标题
     */
    @Excel(name = "文章标题")
    private String title;

    /**
     * 文章简介
     */
    @Excel(name = "文章简介")
    private String description;

    /**
     * 发表人
     */
    @Excel(name = "发表人")
    private String author;

    /**
     * 发布时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "发布时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date time;

    /**
     * 博客文章详情信息
     */
    private List<BlogDetail> blogDetailList;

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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public Date getTime() {
        return time;
    }

    public void setTime(Date time) {
        this.time = time;
    }

    public List<BlogDetail> getBlogDetailList() {
        return blogDetailList;
    }

    public void setBlogDetailList(List<BlogDetail> blogDetailList) {
        this.blogDetailList = blogDetailList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("id", getId())
                .append("title", getTitle())
                .append("description", getDescription())
                .append("author", getAuthor())
                .append("time", getTime())
                .append("blogDetailList", getBlogDetailList())
                .toString();
    }
}
