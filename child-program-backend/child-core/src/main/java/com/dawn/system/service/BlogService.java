package com.dawn.system.service;

import com.dawn.system.domain.Blog;

import java.util.List;

/**
 * 博客文章管理Service接口
 */
public interface BlogService {
    /**
     * 查询博客文章管理
     *
     * @param id 博客文章管理主键
     * @return 博客文章管理
     */
    Blog selectBlogById(Long id);

    /**
     * 查询博客文章管理列表
     *
     * @param blog 博客文章管理
     * @return 博客文章管理集合
     */
    List<Blog> selectBlogList(Blog blog);

    /**
     * 新增博客文章管理
     *
     * @param blog 博客文章管理
     * @return 结果
     */
    int insertBlog(Blog blog);

    /**
     * 修改博客文章管理
     *
     * @param blog 博客文章管理
     * @return 结果
     */
    int updateBlog(Blog blog);

    /**
     * 批量删除博客文章管理
     *
     * @param ids 需要删除的博客文章管理主键集合
     * @return 结果
     */
    int deleteBlogByIds(Long[] ids);

    /**
     * 删除博客文章管理信息
     *
     * @param id 博客文章管理主键
     * @return 结果
     */
    int deleteBlogById(Long id);
}
