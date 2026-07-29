package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class qj0 extends v49 {
    public final long a;
    public final Integer b;
    public final gj2 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;
    public final nua h;
    public final y45 i;

    public static final class b extends v49.a {
        public Long a;
        public Integer b;
        public gj2 c;
        public Long d;
        public byte[] e;
        public String f;
        public Long g;
        public nua h;
        public y45 i;

        @Override // v49.a
        public v49.a a(@l1b byte[] bArr) {
            this.e = bArr;
            return this;
        }

        @Override // v49.a
        public v49.a b(@l1b String str) {
            this.f = str;
            return this;
        }

        @Override // v49.a
        public v49 build() {
            String str = "";
            if (this.a == null) {
                str = " eventTimeMs";
            }
            if (this.d == null) {
                str = str + " eventUptimeMs";
            }
            if (this.g == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new qj0(this.a.longValue(), this.b, this.c, this.d.longValue(), this.e, this.f, this.g.longValue(), this.h, this.i);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // v49.a
        public v49.a setComplianceData(@l1b gj2 gj2Var) {
            this.c = gj2Var;
            return this;
        }

        @Override // v49.a
        public v49.a setEventCode(@l1b Integer num) {
            this.b = num;
            return this;
        }

        @Override // v49.a
        public v49.a setEventTimeMs(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // v49.a
        public v49.a setEventUptimeMs(long j) {
            this.d = Long.valueOf(j);
            return this;
        }

        @Override // v49.a
        public v49.a setExperimentIds(@l1b y45 y45Var) {
            this.i = y45Var;
            return this;
        }

        @Override // v49.a
        public v49.a setNetworkConnectionInfo(@l1b nua nuaVar) {
            this.h = nuaVar;
            return this;
        }

        @Override // v49.a
        public v49.a setTimezoneOffsetSeconds(long j) {
            this.g = Long.valueOf(j);
            return this;
        }
    }

    public boolean equals(Object obj) {
        Integer num;
        gj2 gj2Var;
        String str;
        nua nuaVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v49)) {
            return false;
        }
        v49 v49Var = (v49) obj;
        if (this.a == v49Var.getEventTimeMs() && ((num = this.b) != null ? num.equals(v49Var.getEventCode()) : v49Var.getEventCode() == null) && ((gj2Var = this.c) != null ? gj2Var.equals(v49Var.getComplianceData()) : v49Var.getComplianceData() == null) && this.d == v49Var.getEventUptimeMs()) {
            if (Arrays.equals(this.e, v49Var instanceof qj0 ? ((qj0) v49Var).e : v49Var.getSourceExtension()) && ((str = this.f) != null ? str.equals(v49Var.getSourceExtensionJsonProto3()) : v49Var.getSourceExtensionJsonProto3() == null) && this.g == v49Var.getTimezoneOffsetSeconds() && ((nuaVar = this.h) != null ? nuaVar.equals(v49Var.getNetworkConnectionInfo()) : v49Var.getNetworkConnectionInfo() == null)) {
                y45 y45Var = this.i;
                if (y45Var == null) {
                    if (v49Var.getExperimentIds() == null) {
                        return true;
                    }
                } else if (y45Var.equals(v49Var.getExperimentIds())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.v49
    @l1b
    public gj2 getComplianceData() {
        return this.c;
    }

    @Override // defpackage.v49
    @l1b
    public Integer getEventCode() {
        return this.b;
    }

    @Override // defpackage.v49
    public long getEventTimeMs() {
        return this.a;
    }

    @Override // defpackage.v49
    public long getEventUptimeMs() {
        return this.d;
    }

    @Override // defpackage.v49
    @l1b
    public y45 getExperimentIds() {
        return this.i;
    }

    @Override // defpackage.v49
    @l1b
    public nua getNetworkConnectionInfo() {
        return this.h;
    }

    @Override // defpackage.v49
    @l1b
    public byte[] getSourceExtension() {
        return this.e;
    }

    @Override // defpackage.v49
    @l1b
    public String getSourceExtensionJsonProto3() {
        return this.f;
    }

    @Override // defpackage.v49
    public long getTimezoneOffsetSeconds() {
        return this.g;
    }

    public int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted;
        Integer num = this.b;
        int iHashCode = (i ^ (num == null ? 0 : num.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        gj2 gj2Var = this.c;
        int iHashCode2 = (iHashCode ^ (gj2Var == null ? 0 : gj2Var.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j2 = this.d;
        int iHashCode3 = (((iHashCode2 ^ ((int) (j2 ^ (j2 >>> 32)))) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ Arrays.hashCode(this.e)) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str = this.f;
        int iHashCode4 = (iHashCode3 ^ (str == null ? 0 : str.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j3 = this.g;
        int i2 = (iHashCode4 ^ ((int) ((j3 >>> 32) ^ j3))) * ZegoExpressErrorCode.CommonEngineNotStarted;
        nua nuaVar = this.h;
        int iHashCode5 = (i2 ^ (nuaVar == null ? 0 : nuaVar.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        y45 y45Var = this.i;
        return iHashCode5 ^ (y45Var != null ? y45Var.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.i + qqh.e;
    }

    private qj0(long j, @l1b Integer num, @l1b gj2 gj2Var, long j2, @l1b byte[] bArr, @l1b String str, long j3, @l1b nua nuaVar, @l1b y45 y45Var) {
        this.a = j;
        this.b = num;
        this.c = gj2Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.h = nuaVar;
        this.i = y45Var;
    }
}
