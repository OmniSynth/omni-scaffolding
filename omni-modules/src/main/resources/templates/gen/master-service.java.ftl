package ${cfg.packageName}.service;

import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.api.PageQuery;
import com.omni.scaffolding.common.api.PageResult;
import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.common.util.IdGenerator;
import ${cfg.packageName}.dto.excel.${functionCamel}ExportRow;
import ${dtoPackage}.${functionCamel}SaveRequest;
import ${dtoPackage}.${functionCamel}View;
import ${subDtoPackage}.${subCamel}SaveRequest;
import ${subDtoPackage}.${subCamel}View;
import ${cfg.packageName}.entity.${cfg.className};
import ${cfg.packageName}.entity.${cfg.subClassName};
import ${cfg.packageName}.mapper.${cfg.className}QueryMapper;
import ${cfg.packageName}.mapper.${cfg.subClassName}QueryMapper;
import ${cfg.packageName}.repository.${cfg.className}Repository;
import ${cfg.packageName}.repository.${cfg.subClassName}Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
<#if needInstant>
import java.time.Instant;
</#if>
import java.util.ArrayList;
import java.util.List;

/**
 * ${cfg.functionName}主子表服务（JPA 写 / MyBatis 读）。
 *
 * @author ${cfg.author}
 */
@Service
public class ${functionCamel}Service {

    private static final long EXPORT_LIMIT = 10_000L;

    private final ${cfg.className}Repository ${functionCamelLower}Repository;
    private final ${cfg.subClassName}Repository ${subCamelLower}Repository;
    private final ${cfg.className}QueryMapper ${functionCamelLower}QueryMapper;
    private final ${cfg.subClassName}QueryMapper ${subCamelLower}QueryMapper;

    public ${functionCamel}Service(${cfg.className}Repository ${functionCamelLower}Repository,
                                   ${cfg.subClassName}Repository ${subCamelLower}Repository,
                                   ${cfg.className}QueryMapper ${functionCamelLower}QueryMapper,
                                   ${cfg.subClassName}QueryMapper ${subCamelLower}QueryMapper) {
        this.${functionCamelLower}Repository = ${functionCamelLower}Repository;
        this.${subCamelLower}Repository = ${subCamelLower}Repository;
        this.${functionCamelLower}QueryMapper = ${functionCamelLower}QueryMapper;
        this.${subCamelLower}QueryMapper = ${subCamelLower}QueryMapper;
    }

    @Transactional(readOnly = true)
    public PageResult<${functionCamel}View> list(<#list queryColumns as col><#if col.queryType == "BETWEEN">${col.javaType} ${col.javaField}From,
                                                 ${col.javaType} ${col.javaField}To<#elseif col.queryType == "IN">List<${col.javaType}> ${col.javaField}<#else>${col.javaType} ${col.javaField}</#if>,
                                                 </#list>Long page,
                                                 Long size) {
        PageQuery pq = PageQuery.of(page, size);
        long total = ${functionCamelLower}QueryMapper.count(<#list queryColumns as col><#if col.queryType == "BETWEEN">${col.javaField}From, ${col.javaField}To<#else>${col.javaField}</#if><#if col_has_next>, </#if></#list>);
        if (total == 0) {
            return pq.toResult(0, List.of());
        }
        return pq.toResult(total, ${functionCamelLower}QueryMapper.list(<#list queryColumns as col><#if col.queryType == "BETWEEN">${col.javaField}From, ${col.javaField}To<#else>${col.javaField}</#if>, </#list>pq.getSize(), pq.getOffset()));
    }

    @Transactional(readOnly = true)
    public List<${functionCamel}ExportRow> export(<#list queryColumns as col><#if col.queryType == "BETWEEN">${col.javaType} ${col.javaField}From,
                                                  ${col.javaType} ${col.javaField}To<#elseif col.queryType == "IN">List<${col.javaType}> ${col.javaField}<#else>${col.javaType} ${col.javaField}</#if><#if col_has_next>,
                                                  </#if></#list>) {
        return ${functionCamelLower}QueryMapper.list(<#list queryColumns as col><#if col.queryType == "BETWEEN">${col.javaField}From, ${col.javaField}To<#else>${col.javaField}</#if>, </#list>EXPORT_LIMIT, 0).stream()
                .map(this::toExportRow)
                .toList();
    }

    @Transactional(readOnly = true)
    public ${functionCamel}View detail(${cfg.pkJavaType} ${cfg.pkField}) {
        ${functionCamel}View view = ${functionCamelLower}QueryMapper.findById(${cfg.pkField});
        if (view == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "${cfg.functionName}不存在");
        }
        return view;
    }

    @Transactional(readOnly = true)
    public List<${subCamel}View> listChildren(${cfg.pkJavaType} ${cfg.pkField}) {
        detail(${cfg.pkField});
        return ${subCamelLower}QueryMapper.listBy${cfg.subFkField?cap_first}(${cfg.pkField});
    }

    @Transactional
    public ${functionCamel}View create(${functionCamel}SaveRequest request) {
        ${cfg.className} entity = new ${cfg.className}();
        entity.set${cfg.pkField?cap_first}(IdGenerator.nextId());
<#if cfg.hasDeleted>
        entity.setDeleted(0);
</#if>
        applyMutable(entity, request);
        ${functionCamelLower}Repository.saveAndFlush(entity);
        replaceChildren(entity.get${cfg.pkField?cap_first}(), request.getChildren());
        return detail(entity.get${cfg.pkField?cap_first}());
    }

    @Transactional
    public ${functionCamel}View update(${cfg.pkJavaType} ${cfg.pkField}, ${functionCamel}SaveRequest request) {
        ${cfg.className} entity = requireEntity(${cfg.pkField});
        applyMutable(entity, request);
        ${functionCamelLower}Repository.saveAndFlush(entity);
        replaceChildren(${cfg.pkField}, request.getChildren());
        return detail(${cfg.pkField});
    }

    @Transactional
    public void remove(${cfg.pkJavaType} ${cfg.pkField}) {
        ${cfg.className} entity = requireEntity(${cfg.pkField});
        ${subCamelLower}Repository.deleteBy${cfg.subFkField?cap_first}(${cfg.pkField});
<#if cfg.hasDeleted>
        entity.setDeleted(1);
        ${functionCamelLower}Repository.save(entity);
<#else>
        ${functionCamelLower}Repository.delete(entity);
</#if>
    }

    private void replaceChildren(${cfg.pkJavaType} ${cfg.pkField}, List<${subCamel}SaveRequest> children) {
        ${subCamelLower}Repository.deleteBy${cfg.subFkField?cap_first}(${cfg.pkField});
        if (children == null || children.isEmpty()) {
            return;
        }
        List<${cfg.subClassName}> rows = new ArrayList<>();
        for (${subCamel}SaveRequest line : children) {
            ${cfg.subClassName} child = new ${cfg.subClassName}();
            child.set${subPkField?cap_first}(IdGenerator.nextId());
            child.set${cfg.subFkField?cap_first}(${cfg.pkField});
<#list subFormColumns as col>
<#if col.javaField != cfg.subFkField && col.javaField != subPkField>
            child.set${col.javaField?cap_first}(line.get${col.javaField?cap_first}());
</#if>
</#list>
<#if subHasDeleted>
            child.setDeleted(0);
</#if>
            rows.add(child);
        }
        ${subCamelLower}Repository.saveAll(rows);
    }

    private ${cfg.className} requireEntity(${cfg.pkJavaType} ${cfg.pkField}) {
<#if cfg.hasDeleted>
        return ${functionCamelLower}Repository.findBy${cfg.pkField?cap_first}AndDeleted(${cfg.pkField}, 0)
                .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "${cfg.functionName}不存在"));
<#else>
        return ${functionCamelLower}Repository.findById(${cfg.pkField})
                .orElseThrow(() -> new BusinessException(ErrorCode.NOT_FOUND, "${cfg.functionName}不存在"));
</#if>
    }

    private void applyMutable(${cfg.className} entity, ${functionCamel}SaveRequest request) {
<#list formColumns as col>
        entity.set${col.javaField?cap_first}(request.get${col.javaField?cap_first}());
</#list>
    }

    private ${functionCamel}ExportRow toExportRow(${functionCamel}View view) {
        ${functionCamel}ExportRow row = new ${functionCamel}ExportRow();
<#list exportColumns as col>
<#if col.javaType == "Boolean">
        row.set${col.javaField?cap_first}(Boolean.TRUE.equals(view.get${col.javaField?cap_first}()) ? "是" : "否");
<#else>
        row.set${col.javaField?cap_first}(view.get${col.javaField?cap_first}());
</#if>
</#list>
        return row;
    }
}
