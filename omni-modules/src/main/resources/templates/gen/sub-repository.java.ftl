package ${cfg.packageName}.repository;

import ${cfg.packageName}.entity.${cfg.subClassName};
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * ${cfg.subFunctionName} JPA 写仓储。
 *
 * @author ${cfg.author}
 */
public interface ${cfg.subClassName}Repository extends JpaRepository<${cfg.subClassName}, ${subPkJavaType}> {

    List<${cfg.subClassName}> findBy${cfg.subFkField?cap_first}(${cfg.pkJavaType} ${cfg.subFkField});

    void deleteBy${cfg.subFkField?cap_first}(${cfg.pkJavaType} ${cfg.subFkField});
}
