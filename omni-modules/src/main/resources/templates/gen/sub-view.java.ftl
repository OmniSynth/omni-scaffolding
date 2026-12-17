package ${subDtoPackage};

<#if subNeedBigDecimal>
import java.math.BigDecimal;
</#if>
<#if subNeedInstant>
import java.time.Instant;
</#if>

/**
 * ${cfg.subFunctionName}读模型。
 *
 * @author ${cfg.author}
 */
public class ${subCamel}View {

<#list subViewColumns as col>
    /** ${col.columnComment}。 */
    private ${col.javaType} ${col.javaField};

</#list>
<#list subViewColumns as col>
    public ${col.javaType} get${col.javaField?cap_first}() {
        return ${col.javaField};
    }

    public void set${col.javaField?cap_first}(${col.javaType} ${col.javaField}) {
        this.${col.javaField} = ${col.javaField};
    }

</#list>
}
