package ${cfg.packageName}.entity;

<#if cfg.extendsAudit>
import com.omni.scaffolding.common.persistence.BaseAuditableEntity;
</#if>
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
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
@Getter
@Setter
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
    private ${col.javaType} ${col.javaField};

</#list>
}
