package com.dawn.system.mapper;

import com.dawn.system.domain.Blog;
import com.dawn.system.domain.BlogDetail;

import java.util.List;

/**
 * 博客文章管理Mapper接口
 */
public interface BlogMapper {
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
     * 删除博客文章管理
     *
     * @param id 博客文章管理主键
     * @return 结果
     */
    int deleteBlogById(Long id);

    /**
     * 批量删除博客文章管理
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBlogByIds(Long[] ids);

    /**
     * 批量删除博客文章详情
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteBlogDetailByIds(Long[] ids);

    /**
     * 批量新增博客文章详情
     *
     * @param blogDetailList 博客文章详情列表
     * @return 结果
     */
    int batchBlogDetail(List<BlogDetail> blogDetailList);


    /**
     * 通过博客文章管理主键删除博客文章详情信息
     *
     * @param id 博客文章管理ID
     * @return 结果
     */
    int deleteBlogDetailById(Long id);
}
