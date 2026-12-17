package ${cfg.packageName}.service;

import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.common.util.IdGenerator;
import ${dtoPackage}.${functionCamel}SaveRequest;
import ${dtoPackage}.${functionCamel}View;
import ${cfg.packageName}.entity.${cfg.className};
import ${cfg.packageName}.mapper.${cfg.className}QueryMapper;
import ${cfg.packageName}.repository.${cfg.className}Repository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/**
 * ${cfg.functionName}领域服务（树：JPA 写 / MyBatis 读）。
 *
 * @author ${cfg.author}
 */
@Service
public class ${functionCamel}Service {

    private final ${cfg.className}Repository ${functionCamelLower}Repository;
    private final ${cfg.className}QueryMapper ${functionCamelLower}QueryMapper;

    public ${functionCamel}Service(${cfg.className}Repository ${functionCamelLower}Repository,
                                   ${cfg.className}QueryMapper ${functionCamelLower}QueryMapper) {
        this.${functionCamelLower}Repository = ${functionCamelLower}Repository;
        this.${functionCamelLower}QueryMapper = ${functionCamelLower}QueryMapper;
    }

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
     * 修改；禁止把父节点设为自己或自己的子孙（否则拼树成环，根列表会空）。
     */
    @Transactional
    public ${functionCamel}View update(${cfg.pkJavaType} ${cfg.pkField}, ${functionCamel}SaveRequest request) {
        ${cfg.className} entity = requireEntity(${cfg.pkField});
        ${cfg.pkJavaType} parent = request.get${cfg.treeParentField?cap_first}();
        if (parent != null && Objects.equals(parent, ${cfg.pkField})) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "父节点不能是自己");
        }
        if (parent != null && <#if cfg.pkJavaType == "Long">parent != 0L<#else>!Objects.equals(parent, 0)</#if>
                && isDescendantOf(parent, ${cfg.pkField}, ${functionCamelLower}QueryMapper.listAll())) {
            throw new BusinessException(ErrorCode.BAD_REQUEST, "父节点不能是自己的下级");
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

    /**
     * {@code candidate} 是否为 {@code ancestorId} 的子孙节点。
     */
    private boolean isDescendantOf(${cfg.pkJavaType} candidate, ${cfg.pkJavaType} ancestorId, List<${functionCamel}View> flat) {
        Set<${cfg.pkJavaType}> descendants = new HashSet<>();
        collectDescendants(ancestorId, flat, descendants);
        return descendants.contains(candidate);
    }

    private void collectDescendants(${cfg.pkJavaType} parentId, List<${functionCamel}View> flat, Set<${cfg.pkJavaType}> out) {
        for (${functionCamel}View node : flat) {
            if (Objects.equals(node.get${cfg.treeParentField?cap_first}(), parentId) && out.add(node.get${cfg.pkField?cap_first}())) {
                collectDescendants(node.get${cfg.pkField?cap_first}(), flat, out);
            }
        }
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
