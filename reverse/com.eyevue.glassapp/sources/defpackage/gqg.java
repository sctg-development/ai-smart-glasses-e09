package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class gqg implements ad7 {
    public boolean a;
    public int b;

    public int getEmitterStatus() {
        return this.b;
    }

    public boolean isEmitterSupport() {
        return this.a;
    }

    @Override // defpackage.ad7
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return 0;
        }
        byte b = bArr[0];
        setEmitterSupport((b & 15) == 1).setEmitterStatus((b >> 4) & 15);
        return 1;
    }

    public gqg setEmitterStatus(int i) {
        this.b = i;
        return this;
    }

    public gqg setEmitterSupport(boolean z) {
        this.a = z;
        return this;
    }

    @Override // defpackage.ad7
    public byte[] toData() {
        return new byte[]{mj1.intToByte(((this.b << 4) | (this.a ? 1 : 0)) == true ? 1 : 0)};
    }

    public String toString() {
        return "TransmitterInfo{emitterSupport=" + this.a + ", emitterStatus=" + this.b + '}';
    }
}
