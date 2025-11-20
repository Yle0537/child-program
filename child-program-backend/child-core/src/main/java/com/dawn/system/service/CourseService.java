package com.dawn.system.service;

import com.dawn.system.domain.Course;

import java.util.List;

/**
 * 课程Service接口
 */
public interface CourseService {
    /**
     * 查询课程
     *
     * @param id 课程主键
     * @return 课程
     */
    Course selectCourseById(Integer id);

    /**
     * 查询课程列表
     *
     * @param course 课程
     * @return 课程集合
     */
    List<Course> selectCourseList(Course course);

    /**
     * 新增课程
     *
     * @param course 课程
     * @return 结果
     */
    int insertCourse(Course course);

    /**
     * 修改课程
     *
     * @param course 课程
     * @return 结果
     */
    int updateCourse(Course course);

    /**
     * 批量删除课程
     *
     * @param ids 需要删除的课程主键集合
     * @return 结果
     */
    int deleteCourseByIds(Integer[] ids);

    /**
     * 删除课程信息
     *
     * @param id 课程主键
     * @return 结果
     */
    int deleteCourseById(Integer id);
}
