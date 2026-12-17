package ${dtoPackage};

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
<#if needBigDecimal>
import java.math.BigDecimal;
</#if>
<#if needInstant>
import java.time.Instant;
</#if>

/**
 * ${cfg.functionName}新增 / 修改请求体。
 *
 * @author ${cfg.author}
 */
public class ${functionCamel}SaveRequest {

<#list formColumns as col>
    /** ${col.columnComment}。 */
<#if col.required && col.javaType == "String">
    @NotBlank(message = "${col.columnComment}不能为空")
<#elseif col.required>
    @NotNull(message = "${col.columnComment}不能为空")
</#if>
    private ${col.javaType} ${col.javaField};

</#list>
<#list formColumns as col>
    public ${col.javaType} get${col.javaField?cap_first}() {
        return ${col.javaField};
    }

    public void set${col.javaField?cap_first}(${col.javaType} ${col.javaField}) {
        this.${col.javaField} = ${col.javaField};
    }

</#list>
}
