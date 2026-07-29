package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class lj0 extends on7 {
    public final int a;
    public final fb4 b;
    public final byte[] c;
    public final byte[] d;

    public lj0(int i, fb4 fb4Var, byte[] bArr, byte[] bArr2) {
        this.a = i;
        if (fb4Var == null) {
            throw new NullPointerException("Null documentKey");
        }
        this.b = fb4Var;
        if (bArr == null) {
            throw new NullPointerException("Null arrayValue");
        }
        this.c = bArr;
        if (bArr2 == null) {
            throw new NullPointerException("Null directionalValue");
        }
        this.d = bArr2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof on7)) {
            return false;
        }
        on7 on7Var = (on7) obj;
        if (this.a == on7Var.getIndexId() && this.b.equals(on7Var.getDocumentKey())) {
            boolean z = on7Var instanceof lj0;
            if (Arrays.equals(this.c, z ? ((lj0) on7Var).c : on7Var.getArrayValue())) {
                if (Arrays.equals(this.d, z ? ((lj0) on7Var).d : on7Var.getDirectionalValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.on7
    public byte[] getArrayValue() {
        return this.c;
    }

    @Override // defpackage.on7
    public byte[] getDirectionalValue() {
        return this.d;
    }

    @Override // defpackage.on7
    public fb4 getDocumentKey() {
        return this.b;
    }

    @Override // defpackage.on7
    public int getIndexId() {
        return this.a;
    }

    public int hashCode() {
        return ((((((this.a ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ Arrays.hashCode(this.c)) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ Arrays.hashCode(this.d);
    }

    public String toString() {
        return "IndexEntry{indexId=" + this.a + ", documentKey=" + this.b + ", arrayValue=" + Arrays.toString(this.c) + ", directionalValue=" + Arrays.toString(this.d) + qqh.e;
    }
}
