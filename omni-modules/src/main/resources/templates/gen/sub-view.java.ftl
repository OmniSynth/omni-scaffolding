package ${subDtoPackage};

import lombok.Data;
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
@Data
public class ${subCamel}View {

<#list subViewColumns as col>
    /** ${col.columnComment}。 */
    private ${col.javaType} ${col.javaField};

</#list>
}
