package com.dawn.system.controller;

import com.dawn.common.annotation.Log;
import com.dawn.common.core.controller.BaseController;
import com.dawn.common.core.domain.AjaxResult;
import com.dawn.common.core.page.TableDataInfo;
import com.dawn.common.enums.BusinessType;
import com.dawn.common.utils.SecurityUtils;
import com.dawn.common.utils.poi.ExcelUtil;
import com.dawn.system.domain.CartItem;
import com.dawn.system.domain.Order;
import com.dawn.system.domain.OrderItem;
import com.dawn.system.domain.VipItem;
import com.dawn.system.service.CartItemService;
import com.dawn.system.service.OrderService;
import com.dawn.system.service.VipItemService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

/**
 * 订单列表Controller
 */
@RestController
@RequestMapping("/system/order")
public class OrderController extends BaseController {
    @Autowired
    private OrderService orderService;

    @Autowired
    private CartItemService cartItemService;

    @Autowired
    private VipItemService vipItemService;

    /**
     * 查询订单列表列表
     */
    @PreAuthorize("@ss.hasPermi('system:order:list')")
    @GetMapping("/list")
    public TableDataInfo list(Order order) {
        startPage();
        List<Order> list = orderService.selectOrderList(order);
        return getDataTable(list);
    }

    @GetMapping("/my-list")
    public TableDataInfo userList() {
        startPage();
        List<Order> list = orderService.selectOrderListById(SecurityUtils.getUserId());
        return getDataTable(list);
    }

    /**
     * 导出订单列表列表
     */
    @PreAuthorize("@ss.hasPermi('system:order:export')")
    @Log(title = "订单列表", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, Order order) {
        List<Order> list = orderService.selectOrderList(order);
        ExcelUtil<Order> util = new ExcelUtil<Order>(Order.class);
        util.exportExcel(response, list, "订单列表数据");
    }

    /**
     * 获取订单列表详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:order:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(orderService.selectOrderById(id));
    }

    /**
     * 新增订单列表
     */
    @PreAuthorize("@ss.hasPermi('system:order:add')")
    @Log(title = "订单列表", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody Order order) {
        return toAjax(orderService.insertOrder(order));
    }

    /**
     * 修改订单列表
     */
    @PreAuthorize("@ss.hasPermi('system:order:edit')")
    @Log(title = "订单列表", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody Order order) {
        return toAjax(orderService.updateOrder(order));
    }

    /**
     * 删除订单列表
     */
    @PreAuthorize("@ss.hasPermi('system:order:remove')")
    @Log(title = "订单列表", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(orderService.deleteOrderByIds(ids));
    }

    @PostMapping("/create-normal")
    public AjaxResult createUserOrder(@RequestBody Order order) {
        List<CartItem> items = cartItemService.selectCartItemListById(SecurityUtils.getUserId());
        List<OrderItem> orderItemList = items.stream().map(item -> {
            OrderItem orderItem = new OrderItem();
            BeanUtils.copyProperties(item, orderItem, "id");
            return orderItem;
        }).toList();
        Long totalPrice = orderItemList.stream()
                .map(item -> item.getCount() * item.getPrice().longValue())
                .reduce(Long::sum)
                .orElse(0L);
        order.setUid(SecurityUtils.getUserId());
        order.setTime(new Date());
        order.setPirce(totalPrice.doubleValue());
        order.setOrderItemList(orderItemList);
        int rows = orderService.insertOrder(order);
        if (rows > 0) {
            cartItemService.deleteCartItemByIds(
                    items.stream().map(CartItem::getId).toArray(Long[]::new));
        }
        return toAjax(rows);
    }

    @PostMapping("/create-vip")
    public AjaxResult createUserVipOrder(@RequestBody Order order,
                                         @RequestParam Long id) {
        VipItem vipItem = vipItemService.selectVipItemById(id);
        OrderItem orderItem = new OrderItem();
        BeanUtils.copyProperties(vipItem, orderItem, "id");
        orderItem.setCount(1L);
        order.setUid(SecurityUtils.getUserId());
        order.setTime(new Date());
        order.setPirce(vipItem.getPrice().doubleValue());
        order.setOrderItemList(List.of(orderItem));
        return toAjax(orderService.insertOrder(order));
    }
}
