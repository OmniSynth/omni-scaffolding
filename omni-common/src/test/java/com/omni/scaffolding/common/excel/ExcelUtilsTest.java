package com.omni.scaffolding.common.excel;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

class ExcelUtilsTest {
    @Test
    void writeAndRead_roundTrip_withDropdownAndRequired() {
        DemoRow row = new DemoRow();
        row.setSku("SKU-001");
        row.setName("机械键盘");
        row.setStatus(DemoStatus.ACTIVE);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ExcelUtils.write(out, DemoRow.class, List.of(row));
        List<DemoRow> loaded = ExcelUtils.read(new ByteArrayInputStream(out.toByteArray()), DemoRow.class);
        assertThat(loaded).hasSize(1);
        assertThat(loaded.getFirst().getSku()).isEqualTo("SKU-001");
        assertThat(loaded.getFirst().getName()).isEqualTo("机械键盘");
        assertThat(loaded.getFirst().getStatus()).isEqualTo(DemoStatus.ACTIVE);
    }

    @Test
    void writeTemplate_containsHeaderOnly() {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        ExcelUtils.writeTemplate(out, DemoRow.class);
        List<DemoRow> loaded = ExcelUtils.read(new ByteArrayInputStream(out.toByteArray()), DemoRow.class);
        assertThat(loaded).isEmpty();
    }


    @ExcelSheet("商品导入")
    public static class DemoRow {
        @ExcelColumn(name = "SKU", order = 1, required = true, width = 16, comment = "业务唯一键")
        private String sku;
        @ExcelColumn(name = "名称", order = 2, required = true)
        private String name;
        @ExcelColumn(name = "状态", order = 3, dropdownEnum = DemoStatus.class, required = true)
        private DemoStatus status;

        public DemoRow() {
        }

        public String getSku() {
            return this.sku;
        }

        public String getName() {
            return this.name;
        }

        public DemoStatus getStatus() {
            return this.status;
        }

        public void setSku(final String sku) {
            this.sku = sku;
        }

        public void setName(final String name) {
            this.name = name;
        }

        public void setStatus(final DemoStatus status) {
            this.status = status;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof ExcelUtilsTest.DemoRow)) return false;
            final ExcelUtilsTest.DemoRow other = (ExcelUtilsTest.DemoRow) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            final java.lang.Object this$sku = this.getSku();
            final java.lang.Object other$sku = other.getSku();
            if (this$sku == null ? other$sku != null : !this$sku.equals(other$sku)) return false;
            final java.lang.Object this$name = this.getName();
            final java.lang.Object other$name = other.getName();
            if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
            final java.lang.Object this$status = this.getStatus();
            final java.lang.Object other$status = other.getStatus();
            if (this$status == null ? other$status != null : !this$status.equals(other$status)) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof ExcelUtilsTest.DemoRow;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            final java.lang.Object $sku = this.getSku();
            result = result * PRIME + ($sku == null ? 43 : $sku.hashCode());
            final java.lang.Object $name = this.getName();
            result = result * PRIME + ($name == null ? 43 : $name.hashCode());
            final java.lang.Object $status = this.getStatus();
            result = result * PRIME + ($status == null ? 43 : $status.hashCode());
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "ExcelUtilsTest.DemoRow(sku=" + this.getSku() + ", name=" + this.getName() + ", status=" + this.getStatus() + ")";
        }
    }


    public enum DemoStatus implements ExcelDropdownLabel {
        ACTIVE("启用"), INACTIVE("停用");
        private final String label;

        DemoStatus(String label) {
            this.label = label;
        }

        @Override
        public String getLabel() {
            return label;
        }
    }
}
