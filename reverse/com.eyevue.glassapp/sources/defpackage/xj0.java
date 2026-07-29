package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public final class xj0 extends zvc {
    public final Integer a;

    public xj0(@l1b Integer num) {
        this.a = num;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zvc)) {
            return false;
        }
        Integer num = this.a;
        Integer productId = ((zvc) obj).getProductId();
        if (num == null) {
            return productId == null;
        }
        return num.equals(productId);
    }

    @Override // defpackage.zvc
    @l1b
    public Integer getProductId() {
        return this.a;
    }

    public int hashCode() {
        Integer num = this.a;
        return (num == null ? 0 : num.hashCode()) ^ ZegoExpressErrorCode.CommonEngineNotStarted;
    }

    public String toString() {
        return "ProductData{productId=" + this.a + qqh.e;
    }
}
