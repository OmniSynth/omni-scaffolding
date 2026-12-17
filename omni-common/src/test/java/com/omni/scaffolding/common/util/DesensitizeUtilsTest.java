package com.omni.scaffolding.common.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.omni.scaffolding.common.desensitize.Desensitize;
import com.omni.scaffolding.common.desensitize.DesensitizeContext;
import com.omni.scaffolding.common.desensitize.DesensitizeType;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class DesensitizeUtilsTest {
    @Test
    void maskName_variants() {
        assertThat(DesensitizeUtils.desensitize("张", DesensitizeType.NAME)).isEqualTo("*");
        assertThat(DesensitizeUtils.desensitize("张三", DesensitizeType.NAME)).isEqualTo("张*");
        assertThat(DesensitizeUtils.desensitize("张三丰", DesensitizeType.NAME)).isEqualTo("张*丰");
        assertThat(DesensitizeUtils.desensitize("欧阳修远", DesensitizeType.NAME)).isEqualTo("欧**远");
    }

    @Test
    void maskMobile_keepsPrefixAndSuffix() {
        assertThat(DesensitizeUtils.desensitize("13812345678", DesensitizeType.MOBILE)).isEqualTo("138****5678");
    }

    @Test
    void maskIdCard_keepsEnds() {
        assertThat(DesensitizeUtils.desensitize("110101199001011234", DesensitizeType.ID_CARD)).isEqualTo("1101**********1234");
    }

    @Test
    void maskEmail_keepsFirstLocalAndDomain() {
        assertThat(DesensitizeUtils.desensitize("admin@omni.local", DesensitizeType.EMAIL)).isEqualTo("a****@omni.local");
    }

    @Test
    void maskBankCard_keepsLast4() {
        assertThat(DesensitizeUtils.desensitize("6222021234567890", DesensitizeType.BANK_CARD)).isEqualTo("************7890");
    }

    @Test
    void maskAddress_keepsPrefix() {
        String address = "北京市朝阳区建国路1号";
        String masked = DesensitizeUtils.desensitize(address, DesensitizeType.ADDRESS);
        assertThat(masked).startsWith(address.substring(0, 6));
        assertThat(masked.substring(6)).matches("\\*+");
        assertThat(masked).hasSize(address.length());
    }

    @Test
    void maskCustom_usesKeepCounts() {
        assertThat(DesensitizeUtils.desensitize("ABCDEFGH", DesensitizeType.CUSTOM, 2, 2, '#')).isEqualTo("AB####GH");
    }

    @Test
    void jackson_serializesWithAnnotation() throws Exception {
        DemoVo vo = new DemoVo();
        vo.setRealName("张三丰");
        vo.setMobile("13812345678");
        vo.setIdCard("110101199001011234");
        vo.setEmail("zhang@omni.local");
        String json = new ObjectMapper().writeValueAsString(vo);
        assertThat(json).contains("\"realName\":\"张*丰\"");
        assertThat(json).contains("\"mobile\":\"138****5678\"");
        assertThat(json).contains("\"idCard\":\"1101**********1234\"");
        assertThat(json).contains("\"email\":\"z****@omni.local\"");
    }

    @Test
    void jackson_skipsWhenContextIgnored() throws Exception {
        DemoVo vo = new DemoVo();
        vo.setMobile("13812345678");
        String json = DesensitizeContext.runWithout(() -> {
            try {
                return new ObjectMapper().writeValueAsString(vo);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
        assertThat(json).contains("\"mobile\":\"13812345678\"");
    }


    static class DemoVo {
        @Desensitize(type = DesensitizeType.NAME)
        private String realName;
        @Desensitize(type = DesensitizeType.MOBILE)
        private String mobile;
        @Desensitize(type = DesensitizeType.ID_CARD)
        private String idCard;
        @Desensitize(type = DesensitizeType.EMAIL)
        private String email;

        public DemoVo() {
        }

        public String getRealName() {
            return this.realName;
        }

        public String getMobile() {
            return this.mobile;
        }

        public String getIdCard() {
            return this.idCard;
        }

        public String getEmail() {
            return this.email;
        }

        public void setRealName(final String realName) {
            this.realName = realName;
        }

        public void setMobile(final String mobile) {
            this.mobile = mobile;
        }

        public void setIdCard(final String idCard) {
            this.idCard = idCard;
        }

        public void setEmail(final String email) {
            this.email = email;
        }

        @java.lang.Override
        public boolean equals(final java.lang.Object o) {
            if (o == this) return true;
            if (!(o instanceof DesensitizeUtilsTest.DemoVo)) return false;
            final DesensitizeUtilsTest.DemoVo other = (DesensitizeUtilsTest.DemoVo) o;
            if (!other.canEqual((java.lang.Object) this)) return false;
            final java.lang.Object this$realName = this.getRealName();
            final java.lang.Object other$realName = other.getRealName();
            if (this$realName == null ? other$realName != null : !this$realName.equals(other$realName)) return false;
            final java.lang.Object this$mobile = this.getMobile();
            final java.lang.Object other$mobile = other.getMobile();
            if (this$mobile == null ? other$mobile != null : !this$mobile.equals(other$mobile)) return false;
            final java.lang.Object this$idCard = this.getIdCard();
            final java.lang.Object other$idCard = other.getIdCard();
            if (this$idCard == null ? other$idCard != null : !this$idCard.equals(other$idCard)) return false;
            final java.lang.Object this$email = this.getEmail();
            final java.lang.Object other$email = other.getEmail();
            if (this$email == null ? other$email != null : !this$email.equals(other$email)) return false;
            return true;
        }

        protected boolean canEqual(final java.lang.Object other) {
            return other instanceof DesensitizeUtilsTest.DemoVo;
        }

        @java.lang.Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            final java.lang.Object $realName = this.getRealName();
            result = result * PRIME + ($realName == null ? 43 : $realName.hashCode());
            final java.lang.Object $mobile = this.getMobile();
            result = result * PRIME + ($mobile == null ? 43 : $mobile.hashCode());
            final java.lang.Object $idCard = this.getIdCard();
            result = result * PRIME + ($idCard == null ? 43 : $idCard.hashCode());
            final java.lang.Object $email = this.getEmail();
            result = result * PRIME + ($email == null ? 43 : $email.hashCode());
            return result;
        }

        @java.lang.Override
        public java.lang.String toString() {
            return "DesensitizeUtilsTest.DemoVo(realName=" + this.getRealName() + ", mobile=" + this.getMobile() + ", idCard=" + this.getIdCard() + ", email=" + this.getEmail() + ")";
        }
    }
}
