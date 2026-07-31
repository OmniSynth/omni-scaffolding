package ${cfg.packageName}.mapper;

import ${subDtoPackage}.${subCamel}View;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * ${cfg.subFunctionName}读 Mapper。
 *
 * @author ${cfg.author}
 */
@Mapper
public interface ${cfg.subClassName}QueryMapper {

    List<${subCamel}View> listBy${cfg.subFkField?cap_first}(@Param("${cfg.subFkField}") ${cfg.pkJavaType} ${cfg.subFkField});
}
