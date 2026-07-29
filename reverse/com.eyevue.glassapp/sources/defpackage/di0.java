package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class di0 extends t33.e.b {
    public final String a;
    public final byte[] b;

    public static final class b extends t33.e.b.a {
        public String a;
        public byte[] b;

        @Override // t33.e.b.a
        public t33.e.b build() {
            byte[] bArr;
            String str = this.a;
            if (str != null && (bArr = this.b) != null) {
                return new di0(str, bArr);
            }
            StringBuilder sb = new StringBuilder();
            if (this.a == null) {
                sb.append(" filename");
            }
            if (this.b == null) {
                sb.append(" contents");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t33.e.b.a
        public t33.e.b.a setContents(byte[] bArr) {
            if (bArr == null) {
                throw new NullPointerException("Null contents");
            }
            this.b = bArr;
            return this;
        }

        @Override // t33.e.b.a
        public t33.e.b.a setFilename(String str) {
            if (str == null) {
                throw new NullPointerException("Null filename");
            }
            this.a = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33.e.b)) {
            return false;
        }
        t33.e.b bVar = (t33.e.b) obj;
        if (this.a.equals(bVar.getFilename())) {
            if (Arrays.equals(this.b, bVar instanceof di0 ? ((di0) bVar).b : bVar.getContents())) {
                return true;
            }
        }
        return false;
    }

    @Override // t33.e.b
    @kya
    public byte[] getContents() {
        return this.b;
    }

    @Override // t33.e.b
    @kya
    public String getFilename() {
        return this.a;
    }

    public int hashCode() {
        return ((this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ Arrays.hashCode(this.b);
    }

    public String toString() {
        return "File{filename=" + this.a + ", contents=" + Arrays.toString(this.b) + qqh.e;
    }

    private di0(String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
    }
}
