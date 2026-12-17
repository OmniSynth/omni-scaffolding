package com.omni.scaffolding.modules.demo.dto;

/**
 * 商品类目聚合统计读模型（MyBatis）。
 */
public class CategoryStatsView {
    /**
     * 类目编码。
     */
    private String category;
    /**
     * 该类目下商品总数（未删除）。
     */
    private Long productCount;
    /**
     * 库存合计。
     */
    private Long totalStock;
    /**
     * 平均价格（分）。
     */
    private Long avgPriceCents;
    /**
     * 上架（ACTIVE）商品数。
     */
    private Long activeCount;

    public CategoryStatsView() {
    }

    /**
     * 类目编码。
     */
    public String getCategory() {
        return this.category;
    }

    /**
     * 该类目下商品总数（未删除）。
     */
    public Long getProductCount() {
        return this.productCount;
    }

    /**
     * 库存合计。
     */
    public Long getTotalStock() {
        return this.totalStock;
    }

    /**
     * 平均价格（分）。
     */
    public Long getAvgPriceCents() {
        return this.avgPriceCents;
    }

    /**
     * 上架（ACTIVE）商品数。
     */
    public Long getActiveCount() {
        return this.activeCount;
    }

    /**
     * 类目编码。
     */
    public void setCategory(final String category) {
        this.category = category;
    }

    /**
     * 该类目下商品总数（未删除）。
     */
    public void setProductCount(final Long productCount) {
        this.productCount = productCount;
    }

    /**
     * 库存合计。
     */
    public void setTotalStock(final Long totalStock) {
        this.totalStock = totalStock;
    }

    /**
     * 平均价格（分）。
     */
    public void setAvgPriceCents(final Long avgPriceCents) {
        this.avgPriceCents = avgPriceCents;
    }

    /**
     * 上架（ACTIVE）商品数。
     */
    public void setActiveCount(final Long activeCount) {
        this.activeCount = activeCount;
    }

    @java.lang.Override
    public boolean equals(final java.lang.Object o) {
        if (o == this) return true;
        if (!(o instanceof CategoryStatsView)) return false;
        final CategoryStatsView other = (CategoryStatsView) o;
        if (!other.canEqual((java.lang.Object) this)) return false;
        final java.lang.Object this$productCount = this.getProductCount();
        final java.lang.Object other$productCount = other.getProductCount();
        if (this$productCount == null ? other$productCount != null : !this$productCount.equals(other$productCount)) return false;
        final java.lang.Object this$totalStock = this.getTotalStock();
        final java.lang.Object other$totalStock = other.getTotalStock();
        if (this$totalStock == null ? other$totalStock != null : !this$totalStock.equals(other$totalStock)) return false;
        final java.lang.Object this$avgPriceCents = this.getAvgPriceCents();
        final java.lang.Object other$avgPriceCents = other.getAvgPriceCents();
        if (this$avgPriceCents == null ? other$avgPriceCents != null : !this$avgPriceCents.equals(other$avgPriceCents)) return false;
        final java.lang.Object this$activeCount = this.getActiveCount();
        final java.lang.Object other$activeCount = other.getActiveCount();
        if (this$activeCount == null ? other$activeCount != null : !this$activeCount.equals(other$activeCount)) return false;
        final java.lang.Object this$category = this.getCategory();
        final java.lang.Object other$category = other.getCategory();
        if (this$category == null ? other$category != null : !this$category.equals(other$category)) return false;
        return true;
    }

    protected boolean canEqual(final java.lang.Object other) {
        return other instanceof CategoryStatsView;
    }

    @java.lang.Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final java.lang.Object $productCount = this.getProductCount();
        result = result * PRIME + ($productCount == null ? 43 : $productCount.hashCode());
        final java.lang.Object $totalStock = this.getTotalStock();
        result = result * PRIME + ($totalStock == null ? 43 : $totalStock.hashCode());
        final java.lang.Object $avgPriceCents = this.getAvgPriceCents();
        result = result * PRIME + ($avgPriceCents == null ? 43 : $avgPriceCents.hashCode());
        final java.lang.Object $activeCount = this.getActiveCount();
        result = result * PRIME + ($activeCount == null ? 43 : $activeCount.hashCode());
        final java.lang.Object $category = this.getCategory();
        result = result * PRIME + ($category == null ? 43 : $category.hashCode());
        return result;
    }

    @java.lang.Override
    public java.lang.String toString() {
        return "CategoryStatsView(category=" + this.getCategory() + ", productCount=" + this.getProductCount() + ", totalStock=" + this.getTotalStock() + ", avgPriceCents=" + this.getAvgPriceCents() + ", activeCount=" + this.getActiveCount() + ")";
    }
}
