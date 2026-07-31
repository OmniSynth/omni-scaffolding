package ${cfg.packageName}.mapper;

import ${dtoPackage}.${functionCamel}View;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * ${cfg.functionName}读模型 Mapper（树）。
 *
 * @author ${cfg.author}
 */
@Mapper
public interface ${cfg.className}QueryMapper {

    /**
     * 全部未删除节点（扁平）。
     */
    List<${functionCamel}View> listAll();

    /**
     * 详情。
     */
    ${functionCamel}View findById(@Param("id") ${cfg.pkJavaType} id);
}
