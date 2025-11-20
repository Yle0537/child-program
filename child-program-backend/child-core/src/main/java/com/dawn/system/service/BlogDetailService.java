package com.dawn.system.service;

import com.dawn.system.domain.BlogDetail;

import java.util.List;

/**
 * 博客文章详情Service接口
 */
public interface BlogDetailService {
    /**
     * 查询博客文章详情
     *
     * @param id 博客文章详情主键
     * @return 博客文章详情
     */
    BlogDetail selectBlogDetailById(Long id);

    /**
     * 查询博客文章详情列表
     *
     * @param blogDetail 博客文章详情
     * @return 博客文章详情集合
     */
    List<BlogDetail> selectBlogDetailList(BlogDetail blogDetail);

    /**
     * 新增博客文章详情
     *
     * @param blogDetail 博客文章详情
     * @return 结果
     */
    int insertBlogDetail(BlogDetail blogDetail);

    /**
     * 修改博客文章详情
     *
     * @param blogDetail 博客文章详情
     * @return 结果
     */
    int updateBlogDetail(BlogDetail blogDetail);

    /**
     * 批量删除博客文章详情
     *
     * @param ids 需要删除的博客文章详情主键集合
     * @return 结果
     */
    int deleteBlogDetailByIds(Long[] ids);

    /**
     * 删除博客文章详情信息
     *
     * @param id 博客文章详情主键
     * @return 结果
     */
    int deleteBlogDetailById(Long id);
}
