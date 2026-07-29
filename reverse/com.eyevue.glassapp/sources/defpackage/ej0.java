package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public final class ej0 extends c85 {
    public final Integer a;

    public static final class b extends c85.a {
        public Integer a;

        @Override // c85.a
        public c85 build() {
            return new ej0(this.a);
        }

        @Override // c85.a
        public c85.a setOriginAssociatedProductId(@l1b Integer num) {
            this.a = num;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c85)) {
            return false;
        }
        Integer num = this.a;
        Integer originAssociatedProductId = ((c85) obj).getOriginAssociatedProductId();
        if (num == null) {
            return originAssociatedProductId == null;
        }
        return num.equals(originAssociatedProductId);
    }

    @Override // defpackage.c85
    @l1b
    public Integer getOriginAssociatedProductId() {
        return this.a;
    }

    public int hashCode() {
        Integer num = this.a;
        return (num == null ? 0 : num.hashCode()) ^ ZegoExpressErrorCode.CommonEngineNotStarted;
    }

    public String toString() {
        return "ExternalPRequestContext{originAssociatedProductId=" + this.a + qqh.e;
    }

    private ej0(@l1b Integer num) {
        this.a = num;
    }
}
