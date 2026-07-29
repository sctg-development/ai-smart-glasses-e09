package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class bj0 extends ux4 {
    public final String a;
    public final Integer b;
    public final ct4 c;
    public final long d;
    public final long e;
    public final Map<String, String> f;
    public final Integer g;
    public final String h;
    public final byte[] i;
    public final byte[] j;

    public static final class b extends ux4.a {
        public String a;
        public Integer b;
        public ct4 c;
        public Long d;
        public Long e;
        public Map<String, String> f;
        public Integer g;
        public String h;
        public byte[] i;
        public byte[] j;

        @Override // ux4.a
        public Map<String, String> a() {
            Map<String, String> map = this.f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // ux4.a
        public ux4.a b(Map<String, String> map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f = map;
            return this;
        }

        @Override // ux4.a
        public ux4 build() {
            String str = "";
            if (this.a == null) {
                str = " transportName";
            }
            if (this.c == null) {
                str = str + " encodedPayload";
            }
            if (this.d == null) {
                str = str + " eventMillis";
            }
            if (this.e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new bj0(this.a, this.b, this.c, this.d.longValue(), this.e.longValue(), this.f, this.g, this.h, this.i, this.j);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // ux4.a
        public ux4.a setCode(Integer num) {
            this.b = num;
            return this;
        }

        @Override // ux4.a
        public ux4.a setEncodedPayload(ct4 ct4Var) {
            if (ct4Var == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.c = ct4Var;
            return this;
        }

        @Override // ux4.a
        public ux4.a setEventMillis(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // ux4.a
        public ux4.a setExperimentIdsClear(byte[] bArr) {
            this.i = bArr;
            return this;
        }

        @Override // ux4.a
        public ux4.a setExperimentIdsEncrypted(byte[] bArr) {
            this.j = bArr;
            return this;
        }

        @Override // ux4.a
        public ux4.a setProductId(Integer num) {
            this.g = num;
            return this;
        }

        @Override // ux4.a
        public ux4.a setPseudonymousId(String str) {
            this.h = str;
            return this;
        }

        @Override // ux4.a
        public ux4.a setTransportName(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.a = str;
            return this;
        }

        @Override // ux4.a
        public ux4.a setUptimeMillis(long j) {
            this.e = Long.valueOf(j);
            return this;
        }
    }

    @Override // defpackage.ux4
    public Map<String, String> a() {
        return this.f;
    }

    public boolean equals(Object obj) {
        Integer num;
        Integer num2;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ux4)) {
            return false;
        }
        ux4 ux4Var = (ux4) obj;
        if (this.a.equals(ux4Var.getTransportName()) && ((num = this.b) != null ? num.equals(ux4Var.getCode()) : ux4Var.getCode() == null) && this.c.equals(ux4Var.getEncodedPayload()) && this.d == ux4Var.getEventMillis() && this.e == ux4Var.getUptimeMillis() && this.f.equals(ux4Var.a()) && ((num2 = this.g) != null ? num2.equals(ux4Var.getProductId()) : ux4Var.getProductId() == null) && ((str = this.h) != null ? str.equals(ux4Var.getPseudonymousId()) : ux4Var.getPseudonymousId() == null)) {
            boolean z = ux4Var instanceof bj0;
            if (Arrays.equals(this.i, z ? ((bj0) ux4Var).i : ux4Var.getExperimentIdsClear())) {
                if (Arrays.equals(this.j, z ? ((bj0) ux4Var).j : ux4Var.getExperimentIdsEncrypted())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.ux4
    @l1b
    public Integer getCode() {
        return this.b;
    }

    @Override // defpackage.ux4
    public ct4 getEncodedPayload() {
        return this.c;
    }

    @Override // defpackage.ux4
    public long getEventMillis() {
        return this.d;
    }

    @Override // defpackage.ux4
    @l1b
    public byte[] getExperimentIdsClear() {
        return this.i;
    }

    @Override // defpackage.ux4
    @l1b
    public byte[] getExperimentIdsEncrypted() {
        return this.j;
    }

    @Override // defpackage.ux4
    @l1b
    public Integer getProductId() {
        return this.g;
    }

    @Override // defpackage.ux4
    @l1b
    public String getPseudonymousId() {
        return this.h;
    }

    @Override // defpackage.ux4
    public String getTransportName() {
        return this.a;
    }

    @Override // defpackage.ux4
    public long getUptimeMillis() {
        return this.e;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted;
        Integer num = this.b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j = this.d;
        int i = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j2 = this.e;
        int iHashCode3 = (((i ^ ((int) (j2 ^ (j2 >>> 32)))) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.f.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted;
        Integer num2 = this.g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str = this.h;
        return ((((iHashCode4 ^ (str != null ? str.hashCode() : 0)) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ Arrays.hashCode(this.i)) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ Arrays.hashCode(this.j);
    }

    public String toString() {
        return "EventInternal{transportName=" + this.a + ", code=" + this.b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + ", productId=" + this.g + ", pseudonymousId=" + this.h + ", experimentIdsClear=" + Arrays.toString(this.i) + ", experimentIdsEncrypted=" + Arrays.toString(this.j) + qqh.e;
    }

    private bj0(String str, @l1b Integer num, ct4 ct4Var, long j, long j2, Map<String, String> map, @l1b Integer num2, @l1b String str2, @l1b byte[] bArr, @l1b byte[] bArr2) {
        this.a = str;
        this.b = num;
        this.c = ct4Var;
        this.d = j;
        this.e = j2;
        this.f = map;
        this.g = num2;
        this.h = str2;
        this.i = bArr;
        this.j = bArr2;
    }
}
