package ${cfg.packageName}.service;

import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.common.util.IdGenerator;
import ${dtoPackage}.${functionCamel}SaveRequest;
import ${dtoPackage}.${functionCamel}View;
import ${cfg.packageName}.entity.${cfg.className};
import ${cfg.packageName}.mapper.${cfg.className}QueryMapper;
import ${cfg.packageName}.repository.${cfg.className}Repository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * ${cfg.functionName}领域服务（树：JPA 写 / MyBatis 读）。
 *
 * @author ${cfg.author}
 */
@Service
@RequiredArgsConstructor
public class ${functionCamel}Service {

    private final ${cfg.className}Repository ${functionCamelLower}Repository;
    private final ${cfg.className}QueryMapper ${functionCamelLower}QueryMapper;

    /**
     * 树形列表。
     */
    @Transactional(readOnly = true)
    public List<${functionCamel}View> tree() {
        return buildTree(${functionCamelLower}QueryMapper.listAll());
    }

    /**
     * 详情。
     */
    @Transactional(readOnly = true)
    public ${functionCamel}View detail(${cfg.pkJavaType} ${cfg.pkField}) {
        ${functionCamel}View view = ${functionCamelLower}QueryMapper.findById(${cfg.pkField});
        if (view == null) {
            throw new BusinessException(ErrorCode.NOT_FOUND, "${cfg.functionName}不存在");
        }
        return view;
    }

    /**
     * 新增。
     */
    @Transactional
    public ${functionCamel}View create(${functionCamel}SaveRequest request) {
        ${cfg.className} entity = new ${cfg.className}();
        entity.set${cfg.pkField?cap_first}(IdGenerator.nextId());
<#if cfg.hasDeleted>
        entity.setDeleted(0);
</#if>
        applyMutable(entity, request);
        if (entity.get${cfg.treeParentField?cap_first}() == null) {
            entity.set${cfg.treeParentField?cap_first}(<#if cfg.pkJavaType == "Long">0L<#else>0</#if>);
        }
        ${functionCamelLower}Repository.saveAndFlush(entity);
        return detail(entity.get${cfg.pkField?cap_first}());
    }

    /**
     * 修改。
     */
    @Transactional
    public ${functionCamel}View update(${cfg.pkJavaType} ${cfg.pkField}, ${functionCamel}SaveRequest request) {
        ${cfg.className} entity = requireEntity(${cfg.pkField});
        ${cfg.pkJavaType} parent = request.get${cfg.treeParentField?cap_first}();
        if (parent != null && Objects.equals(parent, ${cfg.pkField})) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "父节点不能是自己");
        }
        applyMutable(entity, request);
        ${functionCamelLower}Repository.saveAndFlush(entity);
        return detail(${cfg.pkField});
    }

    /**
     * 删除。
     */
    @Transactional
    public void remove(${cfg.pkJavaType} ${cfg.pkField}) {
        boolean hasChild = ${functionCamelLower}QueryMapper.listAll().stream()
                .anyMatch(n -> Objects.equals(n.get${cfg.treeParentField?cap_first}(), ${cfg.pkField}));
        if (hasChild) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "存在子节点，无法删除");
        }
        ${cfg.className} entity = requireEntity(${cfg.pkField});
<#if cfg.hasDeleted>
        entity.setDeleted(1);
        ${functionCamelLower}Repository.save(entity);
<#else>
        ${functionCamelLower}Repository.delete(entity);
</#if>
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

    private List<${functionCamel}View> buildTree(List<${functionCamel}View> flat) {
        Map<${cfg.pkJavaType}, ${functionCamel}View> byId = new LinkedHashMap<>();
        for (${functionCamel}View node : flat) {
            node.setChildren(new ArrayList<>());
            byId.put(node.get${cfg.pkField?cap_first}(), node);
        }
        List<${functionCamel}View> roots = new ArrayList<>();
        for (${functionCamel}View node : flat) {
            ${cfg.pkJavaType} parentId = node.get${cfg.treeParentField?cap_first}();
            if (parentId == null || <#if cfg.pkJavaType == "Long">parentId == 0L<#else>Objects.equals(parentId, 0)</#if> || !byId.containsKey(parentId)) {
                roots.add(node);
            } else {
                byId.get(parentId).getChildren().add(node);
            }
        }
        roots.sort(Comparator.comparing(${functionCamel}View::get${cfg.pkField?cap_first}));
        return roots;
    }
}
