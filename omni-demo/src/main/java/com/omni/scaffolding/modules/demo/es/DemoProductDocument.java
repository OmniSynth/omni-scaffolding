package com.omni.scaffolding.modules.demo.es;

import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;
import java.time.Instant;

/**
 * 演示商品 ES 文档（与 MySQL {@code demo_product} 对应的检索模型）。
 *
 * <p>索引名默认 {@code omni_demo_product}，与 {@code omni.elasticsearch.product-index} 保持一致。
 */
@Document(indexName = "omni_demo_product")
public class DemoProductDocument {
    /**
     * 文档 ID，与商品主键一致。
     */
    @Id
    private String id;
    /**
     * 商品 SKU。
     */
    @Field(type = FieldType.Keyword)
    private String sku;
    /**
     * 商品名称（全文检索）。
     */
    @Field(type = FieldType.Text)
    private String name;
    /**
     * 类目编码。
     */
    @Field(type = FieldType.Keyword)
    private String category;
    /**
     * 价格（分）。
     */
    @Field(type = FieldType.Long)
    private Long priceCents;
    /**
     * 库存数量。
     */
    @Field(type = FieldType.Integer)
    private Integer stock;
    /**
     * 状态：ACTIVE / INACTIVE。
     */
    @Field(type = FieldType.Keyword)
    private String status;
    /**
     * 创建时间。
     */
    @Field(type = FieldType.Date)
    private Instant createdAt;

    /**
     * 文档 ID，与商品主键一致。
     */
    public String getId() {
        return this.id;
    }

    /**
     * 商品 SKU。
     */
    public String getSku() {
        return this.sku;
    }

    /**
     * 商品名称（全文检索）。
     */
    public String getName() {
        return this.name;
    }

    /**
     * 类目编码。
     */
    public String getCategory() {
        return this.category;
    }

    /**
     * 价格（分）。
     */
    public Long getPriceCents() {
        return this.priceCents;
    }

    /**
     * 库存数量。
     */
    public Integer getStock() {
        return this.stock;
    }

    /**
     * 状态：ACTIVE / INACTIVE。
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * 创建时间。
     */
    public Instant getCreatedAt() {
        return this.createdAt;
    }

    /**
     * 文档 ID，与商品主键一致。
     */
    public void setId(final String id) {
        this.id = id;
    }

    /**
     * 商品 SKU。
     */
    public void setSku(final String sku) {
        this.sku = sku;
    }

    /**
     * 商品名称（全文检索）。
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * 类目编码。
     */
    public void setCategory(final String category) {
        this.category = category;
    }

    /**
     * 价格（分）。
     */
    public void setPriceCents(final Long priceCents) {
        this.priceCents = priceCents;
    }

    /**
     * 库存数量。
     */
    public void setStock(final Integer stock) {
        this.stock = stock;
    }

    /**
     * 状态：ACTIVE / INACTIVE。
     */
    public void setStatus(final String status) {
        this.status = status;
    }

    /**
     * 创建时间。
     */
    public void setCreatedAt(final Instant createdAt) {
        this.createdAt = createdAt;
    }
}
