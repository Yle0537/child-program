package com.dawn.system.mapper;

import com.dawn.system.domain.Teacher;

import java.util.List;

/**
 * 教师管理Mapper接口
 */
public interface TeacherMapper {
    /**
     * 查询教师管理
     *
     * @param id 教师管理主键
     * @return 教师管理
     */
    Teacher selectTeacherById(Long id);

    /**
     * 查询教师管理列表
     *
     * @param teacher 教师管理
     * @return 教师管理集合
     */
    List<Teacher> selectTeacherList(Teacher teacher);

    /**
     * 新增教师管理
     *
     * @param teacher 教师管理
     * @return 结果
     */
    int insertTeacher(Teacher teacher);

    /**
     * 修改教师管理
     *
     * @param teacher 教师管理
     * @return 结果
     */
    int updateTeacher(Teacher teacher);

    /**
     * 删除教师管理
     *
     * @param id 教师管理主键
     * @return 结果
     */
    int deleteTeacherById(Long id);

    /**
     * 批量删除教师管理
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteTeacherByIds(Long[] ids);
}
