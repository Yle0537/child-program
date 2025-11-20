package com.dawn.system.mapper;

import com.dawn.system.domain.Order;
import com.dawn.system.domain.OrderItem;

import java.util.List;

/**
 * 订单列表Mapper接口
 */
public interface OrderMapper {
    /**
     * 查询订单列表
     *
     * @param id 订单列表主键
     * @return 订单列表
     */
    Order selectOrderById(Long id);

    /**
     * 查询订单列表列表
     *
     * @param order 订单列表
     * @return 订单列表集合
     */
    List<Order> selectOrderList(Order order);

    List<Order> selectOrderListById(Long userId);

    /**
     * 新增订单列表
     *
     * @param order 订单列表
     * @return 结果
     */
    int insertOrder(Order order);

    /**
     * 修改订单列表
     *
     * @param order 订单列表
     * @return 结果
     */
    int updateOrder(Order order);

    /**
     * 删除订单列表
     *
     * @param id 订单列表主键
     * @return 结果
     */
    int deleteOrderById(Long id);

    /**
     * 批量删除订单列表
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteOrderByIds(Long[] ids);

    /**
     * 批量删除订单商品列表
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    int deleteOrderItemByOrderIds(Long[] ids);

    /**
     * 批量新增订单商品列表
     *
     * @param orderItemList 订单商品列表列表
     * @return 结果
     */
    int batchOrderItem(List<OrderItem> orderItemList);


    /**
     * 通过订单列表主键删除订单商品列表信息
     *
     * @param id 订单列表ID
     * @return 结果
     */
    int deleteOrderItemByOrderId(Long id);
}
