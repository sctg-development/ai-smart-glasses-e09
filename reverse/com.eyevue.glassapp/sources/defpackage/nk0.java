package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class nk0 extends mqg {
    public final String a;
    public final byte[] b;
    public final guc c;

    public static final class b extends mqg.a {
        public String a;
        public byte[] b;
        public guc c;

        @Override // mqg.a
        public mqg build() {
            String str = "";
            if (this.a == null) {
                str = " backendName";
            }
            if (this.c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new nk0(this.a, this.b, this.c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // mqg.a
        public mqg.a setBackendName(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.a = str;
            return this;
        }

        @Override // mqg.a
        public mqg.a setExtras(@l1b byte[] bArr) {
            this.b = bArr;
            return this;
        }

        @Override // mqg.a
        public mqg.a setPriority(guc gucVar) {
            if (gucVar == null) {
                throw new NullPointerException("Null priority");
            }
            this.c = gucVar;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mqg)) {
            return false;
        }
        mqg mqgVar = (mqg) obj;
        if (this.a.equals(mqgVar.getBackendName())) {
            if (Arrays.equals(this.b, mqgVar instanceof nk0 ? ((nk0) mqgVar).b : mqgVar.getExtras()) && this.c.equals(mqgVar.getPriority())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.mqg
    public String getBackendName() {
        return this.a;
    }

    @Override // defpackage.mqg
    @l1b
    public byte[] getExtras() {
        return this.b;
    }

    @Override // defpackage.mqg
    @fpd({fpd.a.LIBRARY_GROUP})
    public guc getPriority() {
        return this.c;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ Arrays.hashCode(this.b)) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c.hashCode();
    }

    private nk0(String str, @l1b byte[] bArr, guc gucVar) {
        this.a = str;
        this.b = bArr;
        this.c = gucVar;
    }
}
