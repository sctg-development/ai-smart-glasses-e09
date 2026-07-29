package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public final class zi0<T> extends jx4<T> {
    public final Integer a;
    public final T b;
    public final guc c;
    public final zvc d;
    public final ox4 e;

    public zi0(@l1b Integer num, T t, guc gucVar, @l1b zvc zvcVar, @l1b ox4 ox4Var) {
        this.a = num;
        if (t == null) {
            throw new NullPointerException("Null payload");
        }
        this.b = t;
        if (gucVar == null) {
            throw new NullPointerException("Null priority");
        }
        this.c = gucVar;
        this.d = zvcVar;
        this.e = ox4Var;
    }

    public boolean equals(Object obj) {
        zvc zvcVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jx4)) {
            return false;
        }
        jx4 jx4Var = (jx4) obj;
        Integer num = this.a;
        if (num != null ? num.equals(jx4Var.getCode()) : jx4Var.getCode() == null) {
            if (this.b.equals(jx4Var.getPayload()) && this.c.equals(jx4Var.getPriority()) && ((zvcVar = this.d) != null ? zvcVar.equals(jx4Var.getProductData()) : jx4Var.getProductData() == null)) {
                ox4 ox4Var = this.e;
                if (ox4Var == null) {
                    if (jx4Var.getEventContext() == null) {
                        return true;
                    }
                } else if (ox4Var.equals(jx4Var.getEventContext())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.jx4
    @l1b
    public Integer getCode() {
        return this.a;
    }

    @Override // defpackage.jx4
    @l1b
    public ox4 getEventContext() {
        return this.e;
    }

    @Override // defpackage.jx4
    public T getPayload() {
        return this.b;
    }

    @Override // defpackage.jx4
    public guc getPriority() {
        return this.c;
    }

    @Override // defpackage.jx4
    @l1b
    public zvc getProductData() {
        return this.d;
    }

    public int hashCode() {
        Integer num = this.a;
        int iHashCode = ((((((num == null ? 0 : num.hashCode()) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted;
        zvc zvcVar = this.d;
        int iHashCode2 = (iHashCode ^ (zvcVar == null ? 0 : zvcVar.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        ox4 ox4Var = this.e;
        return iHashCode2 ^ (ox4Var != null ? ox4Var.hashCode() : 0);
    }

    public String toString() {
        return "Event{code=" + this.a + ", payload=" + this.b + ", priority=" + this.c + ", productData=" + this.d + ", eventContext=" + this.e + qqh.e;
    }
}
