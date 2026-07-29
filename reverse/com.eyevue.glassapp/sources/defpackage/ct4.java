package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ct4 {
    public final it4 a;
    public final byte[] b;

    public ct4(@kya it4 it4Var, @kya byte[] bArr) {
        if (it4Var == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.a = it4Var;
        this.b = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ct4)) {
            return false;
        }
        ct4 ct4Var = (ct4) obj;
        if (this.a.equals(ct4Var.a)) {
            return Arrays.equals(this.b, ct4Var.b);
        }
        return false;
    }

    public byte[] getBytes() {
        return this.b;
    }

    public it4 getEncoding() {
        return this.a;
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ Arrays.hashCode(this.b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.a + ", bytes=[...]}";
    }
}
