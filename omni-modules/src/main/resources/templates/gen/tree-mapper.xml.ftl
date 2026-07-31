<?xml version="1.0" encoding="UTF-8" ?>
<!DOCTYPE mapper PUBLIC "-//mybatis.org//DTD Mapper 3.0//EN"
        "https://mybatis.org/dtd/mybatis-3-mapper.dtd">
<mapper namespace="${cfg.packageName}.mapper.${cfg.className}QueryMapper">

    <sql id="BaseColumns">
<#list viewColumns as col>
        ${col.columnName} AS ${col.javaField}<#if col_has_next>,</#if>
</#list>
    </sql>

    <select id="listAll" resultType="${dtoPackage}.${functionCamel}View">
        SELECT
        <include refid="BaseColumns"/>
        FROM ${cfg.tableName}
        WHERE 1 = 1
<#if cfg.hasDeleted>
          AND deleted = 0
</#if>
        ORDER BY ${cfg.pkColumn}
    </select>

    <select id="findById" resultType="${dtoPackage}.${functionCamel}View">
        SELECT
        <include refid="BaseColumns"/>
        FROM ${cfg.tableName}
        WHERE ${cfg.pkColumn} = ${r"#{id}"}
<#if cfg.hasDeleted>
          AND deleted = 0
</#if>
    </select>
</mapper>
