package ${cfg.packageName}.dto.excel;

import com.omni.scaffolding.common.excel.ExcelColumn;
import com.omni.scaffolding.common.excel.ExcelSheet;
import lombok.Data;
<#if needBigDecimal>
import java.math.BigDecimal;
</#if>
<#if needInstant>
import java.time.Instant;
</#if>

/**
 * ${cfg.functionName}导出行。
 *
 * @author ${cfg.author}
 */
@Data
@ExcelSheet("${cfg.functionName}数据")
public class ${functionCamel}ExportRow {

<#list exportColumns as col>
    /** ${col.columnComment}。 */
    @ExcelColumn(name = "${col.columnComment}", order = ${col_index + 1}, width = 16)
<#if col.javaType == "Boolean">
    private String ${col.javaField};
<#else>
    private ${col.javaType} ${col.javaField};
</#if>

</#list>
}
