package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public final class lci extends ti7 {
    public final int a;
    public final int b;

    public /* synthetic */ lci(int i, int i2, n9i n9iVar) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ti7) {
            ti7 ti7Var = (ti7) obj;
            if (this.a == ti7Var.getImageFormat() && this.b == ti7Var.getStorageType()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ti7
    public final int getImageFormat() {
        return this.a;
    }

    @Override // defpackage.ti7
    public final int getStorageType() {
        return this.b;
    }

    public final int hashCode() {
        return ((this.a ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b;
    }

    public final String toString() {
        int i = this.a;
        int i2 = this.b;
        StringBuilder sb = new StringBuilder(65);
        sb.append("ImageProperties{imageFormat=");
        sb.append(i);
        sb.append(", storageType=");
        sb.append(i2);
        sb.append(qqh.e);
        return sb.toString();
    }
}
