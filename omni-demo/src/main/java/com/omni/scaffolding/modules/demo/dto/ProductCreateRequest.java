package com.omni.scaffolding.modules.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 创建商品请求体。
 */
public class ProductCreateRequest {
    /**
     * 商品 SKU，业务唯一。
     */
    @NotBlank(message = "SKU 不能为空")
    private String sku;
    /**
     * 商品名称。
     */
    @NotBlank(message = "商品名称不能为空")
    private String name;
    /**
     * 类目编码，如 BOOK / GEAR。
     */
    @NotBlank(message = "类目不能为空")
    private String category;
    /**
     * 价格（分），须 >= 0。
     */
    @NotNull(message = "价格不能为空")
    @Min(value = 0, message = "价格不能为负数")
    private Long priceCents;
    /**
     * 初始库存，须 >= 0。
     */
    @NotNull(message = "库存不能为空")
    @Min(value = 0, message = "库存不能为负数")
    private Integer stock;

    public ProductCreateRequest() {
    }

    /**
     * 商品 SKU，业务唯一。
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
     * 类目编码，如 BOOK / GEAR。
     */
    public String getCategory() {
        return this.category;
    }

    /**
     * 价格（分），须 >= 0。
     */
    public Long getPriceCents() {
        return this.priceCents;
    }

    /**
     * 初始库存，须 >= 0。
     */
    public Integer getStock() {
        return this.stock;
    }

    /**
     * 商品 SKU，业务唯一。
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
     * 类目编码，如 BOOK / GEAR。
     */
    public void setCategory(final String category) {
        this.category = category;
    }

    /**
     * 价格（分），须 >= 0。
     */
    public void setPriceCents(final Long priceCents) {
        this.priceCents = priceCents;
    }

    /**
     * 初始库存，须 >= 0。
     */
    public void setStock(final Integer stock) {
        this.stock = stock;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof ProductCreateRequest)) return false;
        final ProductCreateRequest other = (ProductCreateRequest) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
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
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof ProductCreateRequest;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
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
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "ProductCreateRequest(sku=" + this.getSku() + ", name=" + this.getName() + ", category=" + this.getCategory() + ", priceCents=" + this.getPriceCents() + ", stock=" + this.getStock() + ")";
    }
}
