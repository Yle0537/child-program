package com.dawn.system.service;

import com.dawn.system.domain.CartItem;

import java.util.List;

/**
 * 购物车商品Service接口
 */
public interface CartItemService {
    /**
     * 查询购物车商品
     *
     * @param id 购物车商品主键
     * @return 购物车商品
     */
    CartItem selectCartItemById(Long id);

    CartItem selectCartItemByIdAndUser(Long id, Long userId);

    /**
     * 查询购物车商品列表
     *
     * @param cartItem 购物车商品
     * @return 购物车商品集合
     */
    List<CartItem> selectCartItemList(CartItem cartItem);

    List<CartItem> selectCartItemListById(Long userId);

    int deleteCartItemByIdAndUser(Long id, Long userId);

    /**
     * 新增购物车商品
     *
     * @param cartItem 购物车商品
     * @return 结果
     */
    int insertCartItem(CartItem cartItem);

    CartItem selectCartItem(Integer courseId, Long userId);

    long selectCartItemCount(Long userId);

    /**
     * 修改购物车商品
     *
     * @param cartItem 购物车商品
     * @return 结果
     */
    int updateCartItem(CartItem cartItem);

    /**
     * 批量删除购物车商品
     *
     * @param ids 需要删除的购物车商品主键集合
     * @return 结果
     */
    int deleteCartItemByIds(Long[] ids);

    /**
     * 删除购物车商品信息
     *
     * @param id 购物车商品主键
     * @return 结果
     */
    int deleteCartItemById(Long id);
}
