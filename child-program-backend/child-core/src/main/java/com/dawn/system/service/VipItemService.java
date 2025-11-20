package com.dawn.system.service;

import com.dawn.system.domain.VipItem;

import java.util.List;

/**
 * 会员等级Service接口
 */
public interface VipItemService {
    /**
     * 查询会员等级
     *
     * @param id 会员等级主键
     * @return 会员等级
     */
    VipItem selectVipItemById(Long id);

    /**
     * 查询会员等级列表
     *
     * @param vipItem 会员等级
     * @return 会员等级集合
     */
    List<VipItem> selectVipItemList(VipItem vipItem);

    /**
     * 新增会员等级
     *
     * @param vipItem 会员等级
     * @return 结果
     */
    int insertVipItem(VipItem vipItem);

    /**
     * 修改会员等级
     *
     * @param vipItem 会员等级
     * @return 结果
     */
    int updateVipItem(VipItem vipItem);

    /**
     * 批量删除会员等级
     *
     * @param ids 需要删除的会员等级主键集合
     * @return 结果
     */
    int deleteVipItemByIds(Long[] ids);

    /**
     * 删除会员等级信息
     *
     * @param id 会员等级主键
     * @return 结果
     */
    int deleteVipItemById(Long id);
}
