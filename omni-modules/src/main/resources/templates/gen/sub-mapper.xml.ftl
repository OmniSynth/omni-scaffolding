<?xml version="1.0" encoding="UTF-8" ?>
<!DOCTYPE mapper PUBLIC "-//mybatis.org//DTD Mapper 3.0//EN"
        "https://mybatis.org/dtd/mybatis-3-mapper.dtd">
<mapper namespace="${cfg.packageName}.mapper.${cfg.subClassName}QueryMapper">

    <select id="listBy${cfg.subFkField?cap_first}" resultType="${subDtoPackage}.${subCamel}View">
        SELECT
<#list subViewColumns as col>
        ${col.columnName} AS ${col.javaField}<#if col_has_next>,</#if>
</#list>
        FROM ${cfg.subTableName}
        WHERE ${cfg.subFkColumn} = ${r"#{"}${cfg.subFkField}${r"}"}
<#list subViewColumns as col>
<#if col.logicDelete>
          AND deleted = 0
</#if>
</#list>
        ORDER BY ${subPkColumn}
    </select>
</mapper>
