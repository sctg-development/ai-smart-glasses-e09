package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class rj0 extends f59 {
    public final long a;
    public final long b;
    public final r12 c;
    public final Integer d;
    public final String e;
    public final List<v49> f;
    public final b2d g;

    public static final class b extends f59.a {
        public Long a;
        public Long b;
        public r12 c;
        public Integer d;
        public String e;
        public List<v49> f;
        public b2d g;

        @Override // f59.a
        public f59.a a(@l1b Integer num) {
            this.d = num;
            return this;
        }

        @Override // f59.a
        public f59.a b(@l1b String str) {
            this.e = str;
            return this;
        }

        @Override // f59.a
        public f59 build() {
            String str = "";
            if (this.a == null) {
                str = " requestTimeMs";
            }
            if (this.b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new rj0(this.a.longValue(), this.b.longValue(), this.c, this.d, this.e, this.f, this.g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // f59.a
        public f59.a setClientInfo(@l1b r12 r12Var) {
            this.c = r12Var;
            return this;
        }

        @Override // f59.a
        public f59.a setLogEvents(@l1b List<v49> list) {
            this.f = list;
            return this;
        }

        @Override // f59.a
        public f59.a setQosTier(@l1b b2d b2dVar) {
            this.g = b2dVar;
            return this;
        }

        @Override // f59.a
        public f59.a setRequestTimeMs(long j) {
            this.a = Long.valueOf(j);
            return this;
        }

        @Override // f59.a
        public f59.a setRequestUptimeMs(long j) {
            this.b = Long.valueOf(j);
            return this;
        }
    }

    public boolean equals(Object obj) {
        r12 r12Var;
        Integer num;
        String str;
        List<v49> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f59)) {
            return false;
        }
        f59 f59Var = (f59) obj;
        if (this.a == f59Var.getRequestTimeMs() && this.b == f59Var.getRequestUptimeMs() && ((r12Var = this.c) != null ? r12Var.equals(f59Var.getClientInfo()) : f59Var.getClientInfo() == null) && ((num = this.d) != null ? num.equals(f59Var.getLogSource()) : f59Var.getLogSource() == null) && ((str = this.e) != null ? str.equals(f59Var.getLogSourceName()) : f59Var.getLogSourceName() == null) && ((list = this.f) != null ? list.equals(f59Var.getLogEvents()) : f59Var.getLogEvents() == null)) {
            b2d b2dVar = this.g;
            if (b2dVar == null) {
                if (f59Var.getQosTier() == null) {
                    return true;
                }
            } else if (b2dVar.equals(f59Var.getQosTier())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.f59
    @l1b
    public r12 getClientInfo() {
        return this.c;
    }

    @Override // defpackage.f59
    @us4.a(name = "logEvent")
    @l1b
    public List<v49> getLogEvents() {
        return this.f;
    }

    @Override // defpackage.f59
    @l1b
    public Integer getLogSource() {
        return this.d;
    }

    @Override // defpackage.f59
    @l1b
    public String getLogSourceName() {
        return this.e;
    }

    @Override // defpackage.f59
    @l1b
    public b2d getQosTier() {
        return this.g;
    }

    @Override // defpackage.f59
    public long getRequestTimeMs() {
        return this.a;
    }

    @Override // defpackage.f59
    public long getRequestUptimeMs() {
        return this.b;
    }

    public int hashCode() {
        long j = this.a;
        int i = (((int) (j ^ (j >>> 32))) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j2 = this.b;
        int i2 = (i ^ ((int) ((j2 >>> 32) ^ j2))) * ZegoExpressErrorCode.CommonEngineNotStarted;
        r12 r12Var = this.c;
        int iHashCode = (i2 ^ (r12Var == null ? 0 : r12Var.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        Integer num = this.d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str = this.e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        List<v49> list = this.f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        b2d b2dVar = this.g;
        return iHashCode4 ^ (b2dVar != null ? b2dVar.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.a + ", requestUptimeMs=" + this.b + ", clientInfo=" + this.c + ", logSource=" + this.d + ", logSourceName=" + this.e + ", logEvents=" + this.f + ", qosTier=" + this.g + qqh.e;
    }

    private rj0(long j, long j2, @l1b r12 r12Var, @l1b Integer num, @l1b String str, @l1b List<v49> list, @l1b b2d b2dVar) {
        this.a = j;
        this.b = j2;
        this.c = r12Var;
        this.d = num;
        this.e = str;
        this.f = list;
        this.g = b2dVar;
    }
}
