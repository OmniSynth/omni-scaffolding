package ${cfg.packageName}.entity;

<#if cfg.extendsAudit>
import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
</#if>
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
<#if subNeedBigDecimal>
import java.math.BigDecimal;
</#if>
<#if subNeedInstant>
import java.time.Instant;
</#if>

/**
 * ${cfg.subFunctionName}实体（子表）。
 *
 * @author ${cfg.author}
 */
@Entity
@Table(name = "${cfg.subTableName}")
public class ${cfg.subClassName}<#if cfg.extendsAudit> extends BaseAuditableEntity</#if> {

<#list subEntityColumns as col>
    /**
     * ${col.columnComment}。
     */
<#if col.pk>
    @Id
</#if>
    @Column(name = "${col.columnName}"<#if !col.nullable>, nullable = false</#if>)
    private ${col.javaType} ${col.javaField}<#if col.logicDelete> = 0</#if>;

</#list>
<#list subEntityColumns as col>
    public ${col.javaType} get${col.javaField?cap_first}() {
        return ${col.javaField};
    }

    public void set${col.javaField?cap_first}(${col.javaType} ${col.javaField}) {
        this.${col.javaField} = ${col.javaField};
    }

</#list>
}
