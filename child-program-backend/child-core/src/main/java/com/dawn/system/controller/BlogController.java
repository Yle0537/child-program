package com.dawn.system.controller;

import com.dawn.common.annotation.Log;
import com.dawn.common.core.controller.BaseController;
import com.dawn.common.core.domain.AjaxResult;
import com.dawn.common.core.page.TableDataInfo;
import com.dawn.common.enums.BusinessType;
import com.dawn.common.utils.poi.ExcelUtil;
import com.dawn.system.domain.Blog;
import com.dawn.system.service.BlogService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 博客文章管理Controller
 */
@RestController
@RequestMapping("/system/blog")
public class BlogController extends BaseController {
    @Autowired
    private BlogService blogService;

    /**
     * 查询博客文章管理列表
     */
    @GetMapping("/list")
    public TableDataInfo list(Blog blog) {
        startPage();
        List<Blog> list = blogService.selectBlogList(blog);
        return getDataTable(list);
    }

    /**
     * 导出博客文章管理列表
     */
    @PreAuthorize("@ss.hasPermi('system:blog:export')")
    @Log(title = "博客文章管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Blog blog) {
        List<Blog> list = blogService.selectBlogList(blog);
        ExcelUtil<Blog> util = new ExcelUtil<Blog>(Blog.class);
        util.exportExcel(response, list, "博客文章管理数据");
    }

    /**
     * 获取博客文章管理详细信息
     */
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(blogService.selectBlogById(id));
    }

    /**
     * 新增博客文章管理
     */
    @PreAuthorize("@ss.hasPermi('system:blog:add')")
    @Log(title = "博客文章管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Blog blog) {
        return toAjax(blogService.insertBlog(blog));
    }

    /**
     * 修改博客文章管理
     */
    @PreAuthorize("@ss.hasPermi('system:blog:edit')")
    @Log(title = "博客文章管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Blog blog) {
        return toAjax(blogService.updateBlog(blog));
    }

    /**
     * 删除博客文章管理
     */
    @PreAuthorize("@ss.hasPermi('system:blog:remove')")
    @Log(title = "博客文章管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(blogService.deleteBlogByIds(ids));
    }
}
