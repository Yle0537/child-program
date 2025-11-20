package com.dawn.system.controller;

import com.dawn.common.annotation.Log;
import com.dawn.common.core.controller.BaseController;
import com.dawn.common.core.domain.AjaxResult;
import com.dawn.common.core.page.TableDataInfo;
import com.dawn.common.enums.BusinessType;
import com.dawn.common.utils.poi.ExcelUtil;
import com.dawn.system.domain.VipItem;
import com.dawn.system.service.VipItemService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 会员等级Controller
 */
@RestController
@RequestMapping("/system/vip")
public class VipItemController extends BaseController {
    @Autowired
    private VipItemService vipItemService;

    /**
     * 查询会员等级列表
     */
    @GetMapping("/list")
    public TableDataInfo list(VipItem vipItem) {
        startPage();
        List<VipItem> list = vipItemService.selectVipItemList(vipItem);
        return getDataTable(list);
    }

    /**
     * 导出会员等级列表
     */
    @PreAuthorize("@ss.hasPermi('system:vip:export')")
    @Log(title = "会员等级", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, VipItem vipItem) {
        List<VipItem> list = vipItemService.selectVipItemList(vipItem);
        ExcelUtil<VipItem> util = new ExcelUtil<VipItem>(VipItem.class);
        util.exportExcel(response, list, "会员等级数据");
    }

    /**
     * 获取会员等级详细信息
     */
    @PreAuthorize("@ss.hasPermi('system:vip:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id) {
        return success(vipItemService.selectVipItemById(id));
    }

    /**
     * 新增会员等级
     */
    @PreAuthorize("@ss.hasPermi('system:vip:add')")
    @Log(title = "会员等级", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody VipItem vipItem) {
        return toAjax(vipItemService.insertVipItem(vipItem));
    }

    /**
     * 修改会员等级
     */
    @PreAuthorize("@ss.hasPermi('system:vip:edit')")
    @Log(title = "会员等级", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody VipItem vipItem) {
        return toAjax(vipItemService.updateVipItem(vipItem));
    }

    /**
     * 删除会员等级
     */
    @PreAuthorize("@ss.hasPermi('system:vip:remove')")
    @Log(title = "会员等级", businessType = BusinessType.DELETE)
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids) {
        return toAjax(vipItemService.deleteVipItemByIds(ids));
    }
}
