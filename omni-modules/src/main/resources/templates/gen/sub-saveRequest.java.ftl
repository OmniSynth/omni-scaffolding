package ${subDtoPackage};

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
<#if subNeedBigDecimal>
import java.math.BigDecimal;
</#if>
<#if subNeedInstant>
import java.time.Instant;
</#if>

/**
 * ${cfg.subFunctionName}保存请求。
 *
 * @author ${cfg.author}
 */
public class ${subCamel}SaveRequest {

<#list subFormColumns as col>
    /** ${col.columnComment}。 */
<#if col.required && col.javaType == "String">
    @NotBlank(message = "${col.columnComment}不能为空")
<#elseif col.required>
    @NotNull(message = "${col.columnComment}不能为空")
</#if>
    private ${col.javaType} ${col.javaField};

</#list>
<#list subFormColumns as col>
    public ${col.javaType} get${col.javaField?cap_first}() {
        return ${col.javaField};
    }

    public void set${col.javaField?cap_first}(${col.javaType} ${col.javaField}) {
        this.${col.javaField} = ${col.javaField};
    }

</#list>
}
