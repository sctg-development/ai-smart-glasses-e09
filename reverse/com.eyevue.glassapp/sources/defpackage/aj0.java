package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class aj0 extends ox4 {
    public final String a;
    public final byte[] b;
    public final byte[] c;

    public static final class b extends ox4.a {
        public String a;
        public byte[] b;
        public byte[] c;

        @Override // ox4.a
        public ox4 build() {
            return new aj0(this.a, this.b, this.c);
        }

        @Override // ox4.a
        public ox4.a setExperimentIdsClear(byte[] bArr) {
            this.b = bArr;
            return this;
        }

        @Override // ox4.a
        public ox4.a setExperimentIdsEncrypted(byte[] bArr) {
            this.c = bArr;
            return this;
        }

        @Override // ox4.a
        public ox4.a setPseudonymousId(String str) {
            this.a = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ox4)) {
            return false;
        }
        ox4 ox4Var = (ox4) obj;
        String str = this.a;
        if (str != null ? str.equals(ox4Var.getPseudonymousId()) : ox4Var.getPseudonymousId() == null) {
            boolean z = ox4Var instanceof aj0;
            if (Arrays.equals(this.b, z ? ((aj0) ox4Var).b : ox4Var.getExperimentIdsClear())) {
                if (Arrays.equals(this.c, z ? ((aj0) ox4Var).c : ox4Var.getExperimentIdsEncrypted())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.ox4
    @l1b
    public byte[] getExperimentIdsClear() {
        return this.b;
    }

    @Override // defpackage.ox4
    @l1b
    public byte[] getExperimentIdsEncrypted() {
        return this.c;
    }

    @Override // defpackage.ox4
    @l1b
    public String getPseudonymousId() {
        return this.a;
    }

    public int hashCode() {
        String str = this.a;
        return (((((str == null ? 0 : str.hashCode()) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ Arrays.hashCode(this.b)) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ Arrays.hashCode(this.c);
    }

    public String toString() {
        return "EventContext{pseudonymousId=" + this.a + ", experimentIdsClear=" + Arrays.toString(this.b) + ", experimentIdsEncrypted=" + Arrays.toString(this.c) + qqh.e;
    }

    private aj0(@l1b String str, @l1b byte[] bArr, @l1b byte[] bArr2) {
        this.a = str;
        this.b = bArr;
        this.c = bArr2;
    }
}
