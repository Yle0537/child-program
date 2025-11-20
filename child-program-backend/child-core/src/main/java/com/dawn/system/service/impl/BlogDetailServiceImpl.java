package com.dawn.system.service.impl;

import com.dawn.system.domain.BlogDetail;
import com.dawn.system.mapper.BlogDetailMapper;
import com.dawn.system.service.BlogDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 博客文章详情Service业务层处理
 */
@Service
public class BlogDetailServiceImpl implements BlogDetailService {
    @Autowired
    private BlogDetailMapper blogDetailMapper;

    /**
     * 查询博客文章详情
     *
     * @param id 博客文章详情主键
     * @return 博客文章详情
     */
    @Override
    public BlogDetail selectBlogDetailById(Long id) {
        return blogDetailMapper.selectBlogDetailById(id);
    }

    /**
     * 查询博客文章详情列表
     *
     * @param blogDetail 博客文章详情
     * @return 博客文章详情
     */
    @Override
    public List<BlogDetail> selectBlogDetailList(BlogDetail blogDetail) {
        return blogDetailMapper.selectBlogDetailList(blogDetail);
    }

    /**
     * 新增博客文章详情
     *
     * @param blogDetail 博客文章详情
     * @return 结果
     */
    @Override
    public int insertBlogDetail(BlogDetail blogDetail) {
        return blogDetailMapper.insertBlogDetail(blogDetail);
    }

    /**
     * 修改博客文章详情
     *
     * @param blogDetail 博客文章详情
     * @return 结果
     */
    @Override
    public int updateBlogDetail(BlogDetail blogDetail) {
        return blogDetailMapper.updateBlogDetail(blogDetail);
    }

    /**
     * 批量删除博客文章详情
     *
     * @param ids 需要删除的博客文章详情主键
     * @return 结果
     */
    @Override
    public int deleteBlogDetailByIds(Long[] ids) {
        return blogDetailMapper.deleteBlogDetailByIds(ids);
    }

    /**
     * 删除博客文章详情信息
     *
     * @param id 博客文章详情主键
     * @return 结果
     */
    @Override
    public int deleteBlogDetailById(Long id) {
        return blogDetailMapper.deleteBlogDetailById(id);
    }
}
