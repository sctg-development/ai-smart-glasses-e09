package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class dj0 extends y45 {
    public final byte[] a;
    public final byte[] b;

    public static final class b extends y45.a {
        public byte[] a;
        public byte[] b;

        @Override // y45.a
        public y45 build() {
            return new dj0(this.a, this.b);
        }

        @Override // y45.a
        public y45.a setClearBlob(@l1b byte[] bArr) {
            this.a = bArr;
            return this;
        }

        @Override // y45.a
        public y45.a setEncryptedBlob(@l1b byte[] bArr) {
            this.b = bArr;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y45)) {
            return false;
        }
        y45 y45Var = (y45) obj;
        boolean z = y45Var instanceof dj0;
        if (Arrays.equals(this.a, z ? ((dj0) y45Var).a : y45Var.getClearBlob())) {
            if (Arrays.equals(this.b, z ? ((dj0) y45Var).b : y45Var.getEncryptedBlob())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.y45
    @l1b
    public byte[] getClearBlob() {
        return this.a;
    }

    @Override // defpackage.y45
    @l1b
    public byte[] getEncryptedBlob() {
        return this.b;
    }

    public int hashCode() {
        return ((Arrays.hashCode(this.a) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ Arrays.hashCode(this.b);
    }

    public String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.a) + ", encryptedBlob=" + Arrays.toString(this.b) + qqh.e;
    }

    private dj0(@l1b byte[] bArr, @l1b byte[] bArr2) {
        this.a = bArr;
        this.b = bArr2;
    }
}
