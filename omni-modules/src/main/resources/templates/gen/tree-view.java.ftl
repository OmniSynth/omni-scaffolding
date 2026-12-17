package ${dtoPackage};

<#if hasDictColumns>
import com.omni.scaffolding.common.dict.DictText;
</#if>
<#if needBigDecimal>
import java.math.BigDecimal;
</#if>
<#if needInstant>
import java.time.Instant;
</#if>
import java.util.ArrayList;
import java.util.List;

/**
 * ${cfg.functionName}读模型（树）。
 *
 * @author ${cfg.author}
 */
public class ${functionCamel}View {

<#list viewColumns as col>
    /** ${col.columnComment}。 */
<#if col.dictType?? && col.dictType?has_content>
    @DictText("${col.dictType}")
</#if>
    private ${col.javaType} ${col.javaField};

</#list>
    /** 子节点。 */
    private List<${functionCamel}View> children = new ArrayList<>();

<#list viewColumns as col>
    public ${col.javaType} get${col.javaField?cap_first}() {
        return ${col.javaField};
    }

    public void set${col.javaField?cap_first}(${col.javaType} ${col.javaField}) {
        this.${col.javaField} = ${col.javaField};
    }

</#list>
    public List<${functionCamel}View> getChildren() {
        return children;
    }

    public void setChildren(List<${functionCamel}View> children) {
        this.children = children;
    }
}
