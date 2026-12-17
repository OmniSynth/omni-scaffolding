package com.omni.scaffolding.modules.demo.dto;

import java.time.Instant;

/**
 * 商品读模型（MyBatis 查询结果），与写侧 {@code DemoProduct} Entity 分离。
 */
public class ProductView {
    /**
     * 商品 ID。
     */
    private Long id;
    /**
     * 商品 SKU。
     */
    private String sku;
    /**
     * 商品名称。
     */
    private String name;
    /**
     * 类目编码。
     */
    private String category;
    /**
     * 价格（分）。
     */
    private Long priceCents;
    /**
     * 库存数量。
     */
    private Integer stock;
    /**
     * 状态：ACTIVE / INACTIVE。
     */
    private String status;
    /**
     * 创建时间。
     */
    private Instant createdAt;

    public ProductView() {
    }

    /**
     * 商品 ID。
     */
    public Long getId() {
        return this.id;
    }

    /**
     * 商品 SKU。
     */
    public String getSku() {
        return this.sku;
    }

    /**
     * 商品名称。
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
     * 商品 ID。
     */
    public void setId(final Long id) {
        this.id = id;
    }

    /**
     * 商品 SKU。
     */
    public void setSku(final String sku) {
        this.sku = sku;
    }

    /**
     * 商品名称。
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

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof ProductView)) return false;
        final ProductView other = (ProductView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$id = this.getId();
        final java.lang.Object other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
        final java.lang.Object this$priceCents = this.getPriceCents();
        final java.lang.Object other$priceCents = other.getPriceCents();
        if (this$priceCents == null ? other$priceCents != null : !this$priceCents.equals(other$priceCents)) return false;
        final java.lang.Object this$stock = this.getStock();
        final java.lang.Object other$stock = other.getStock();
        if (this$stock == null ? other$stock != null : !this$stock.equals(other$stock)) return false;
        final java.lang.Object this$sku = this.getSku();
        final java.lang.Object other$sku = other.getSku();
        if (this$sku == null ? other$sku != null : !this$sku.equals(other$sku)) return false;
        final java.lang.Object this$name = this.getName();
        final java.lang.Object other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
        final java.lang.Object this$category = this.getCategory();
        final java.lang.Object other$category = other.getCategory();
        if (this$category == null ? other$category != null : !this$category.equals(other$category)) return false;
        final java.lang.Object this$status = this.getStatus();
        final java.lang.Object other$status = other.getStatus();
        if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
        final java.lang.Object this$createdAt = this.getCreatedAt();
        final java.lang.Object other$createdAt = other.getCreatedAt();
        if (this$createdAt == null ? other$createdAt != null : !this$createdAt.equals(other$createdAt)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof ProductView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $id = this.getId();
        result = result * PRIME + ($id == null ? 43 : $id.hashCode());
        final java.lang.Object $priceCents = this.getPriceCents();
        result = result * PRIME + ($priceCents == null ? 43 : $priceCents.hashCode());
        final java.lang.Object $stock = this.getStock();
        result = result * PRIME + ($stock == null ? 43 : $stock.hashCode());
        final java.lang.Object $sku = this.getSku();
        result = result * PRIME + ($sku == null ? 43 : $sku.hashCode());
        final java.lang.Object $name = this.getName();
        result = result * PRIME + ($name == null ? 43 : $name.hashCode());
        final java.lang.Object $category = this.getCategory();
        result = result * PRIME + ($category == null ? 43 : $category.hashCode());
        final java.lang.Object $status = this.getStatus();
        result = result * PRIME + ($status == null ? 43 : $status.hashCode());
        final java.lang.Object $createdAt = this.getCreatedAt();
        result = result * PRIME + ($createdAt == null ? 43 : $createdAt.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "ProductView(id=" + this.getId() + ", sku=" + this.getSku() + ", name=" + this.getName() + ", category=" + this.getCategory() + ", priceCents=" + this.getPriceCents() + ", stock=" + this.getStock() + ", status=" + this.getStatus() + ", createdAt=" + this.getCreatedAt() + ")";
    }
}
