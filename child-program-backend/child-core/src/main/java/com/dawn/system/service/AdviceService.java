package com.dawn.system.service;

import com.dawn.system.domain.Advice;

import java.util.List;

/**
 * 用户意见Service接口
 */
public interface AdviceService {
    /**
     * 查询用户意见
     *
     * @param id 用户意见主键
     * @return 用户意见
     */
    Advice selectAdviceById(Long id);

    Advice selectAdviceByAddress(String ip);

    /**
     * 查询用户意见列表
     *
     * @param advice 用户意见
     * @return 用户意见集合
     */
    List<Advice> selectAdviceList(Advice advice);

    /**
     * 新增用户意见
     *
     * @param advice 用户意见
     * @return 结果
     */
    int insertAdvice(Advice advice);

    /**
     * 修改用户意见
     *
     * @param advice 用户意见
     * @return 结果
     */
    int updateAdvice(Advice advice);

    /**
     * 批量删除用户意见
     *
     * @param ids 需要删除的用户意见主键集合
     * @return 结果
     */
    int deleteAdviceByIds(Long[] ids);

    /**
     * 删除用户意见信息
     *
     * @param id 用户意见主键
     * @return 结果
     */
    int deleteAdviceById(Long id);
}
