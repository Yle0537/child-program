package com.dawn.web.controller.system;

import com.dawn.common.config.DarnConfig;
import com.dawn.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 首页
 */
@RestController
public class SysIndexController {
    /**
     * 系统基础配置
     */
    @Autowired
    private DarnConfig darnConfig;

    /**
     * 访问首页，提示语
     */
    @RequestMapping("/")
    public String index() {
        return StringUtils.format("欢迎使用{}后台管理，当前版本：v{}，请通过前端地址访问。",
                                  darnConfig.getName(), darnConfig.getVersion());
    }
}
