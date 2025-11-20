package com.dawn.system.service;

import com.dawn.system.domain.Event;

import java.util.List;

/**
 * 活动管理Service接口
 */
public interface EventService {
    /**
     * 查询活动管理
     *
     * @param id 活动管理主键
     * @return 活动管理
     */
    Event selectEventById(Long id);

    /**
     * 查询活动管理列表
     *
     * @param event 活动管理
     * @return 活动管理集合
     */
    List<Event> selectEventList(Event event);

    /**
     * 新增活动管理
     *
     * @param event 活动管理
     * @return 结果
     */
    int insertEvent(Event event);

    /**
     * 修改活动管理
     *
     * @param event 活动管理
     * @return 结果
     */
    int updateEvent(Event event);

    /**
     * 批量删除活动管理
     *
     * @param ids 需要删除的活动管理主键集合
     * @return 结果
     */
    int deleteEventByIds(Long[] ids);

    /**
     * 删除活动管理信息
     *
     * @param id 活动管理主键
     * @return 结果
     */
    int deleteEventById(Long id);
}
