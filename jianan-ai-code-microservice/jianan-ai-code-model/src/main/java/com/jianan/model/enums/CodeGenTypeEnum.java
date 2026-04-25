package com.jianan.model.enums;

import cn.hutool.core.util.ObjUtil;
import lombok.Getter;

@Getter
public enum CodeGenTypeEnum {


    // 枚举实例，分别表示原生HTML模式和原生多文件模式
    HTML("原生 HTML 模式", "html"),    // HTML模式，用于生成原生HTML代码
    MULTI_FILE("原生多文件模式", "multi_file"),  // 多文件模式，用于生成多个文件
    VUE_PROJECT("Vue 工程模式", "vue_project");

    // 枚举的文本描述
    private final String text;
    // 枚举的值
    private final String value;


    /**
     * 枚举构造函数
     *
     * @param text  枚举的文本描述
     * @param value 枚举的值
     */
    CodeGenTypeEnum(String text, String value) {
        this.text = text;
        this.value = value;
    }

    /**
     * 根据 value 获取枚举
     *
     * @param value 枚举值的value
     * @return 枚举值
     */
    public static CodeGenTypeEnum getEnumByValue(String value) {
        if (ObjUtil.isEmpty(value)) {
            return null;
        }
        for (CodeGenTypeEnum anEnum : CodeGenTypeEnum.values()) {
            if (anEnum.value.equals(value)) {
                return anEnum;
            }
        }
        return null;
    }
}
