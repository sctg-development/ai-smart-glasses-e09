package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class zh0 extends t33.a {
    public final int a;
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final long g;
    public final String h;
    public final List<t33.a.AbstractC0664a> i;

    public static final class b extends t33.a.b {
        public int a;
        public String b;
        public int c;
        public int d;
        public long e;
        public long f;
        public long g;
        public String h;
        public List<t33.a.AbstractC0664a> i;
        public byte j;

        @Override // t33.a.b
        public t33.a build() {
            String str;
            if (this.j == 63 && (str = this.b) != null) {
                return new zh0(this.a, str, this.c, this.d, this.e, this.f, this.g, this.h, this.i);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.j & 1) == 0) {
                sb.append(" pid");
            }
            if (this.b == null) {
                sb.append(" processName");
            }
            if ((this.j & 2) == 0) {
                sb.append(" reasonCode");
            }
            if ((this.j & 4) == 0) {
                sb.append(" importance");
            }
            if ((this.j & 8) == 0) {
                sb.append(" pss");
            }
            if ((this.j & 16) == 0) {
                sb.append(" rss");
            }
            if ((this.j & 32) == 0) {
                sb.append(" timestamp");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t33.a.b
        public t33.a.b setBuildIdMappingForArch(@l1b List<t33.a.AbstractC0664a> list) {
            this.i = list;
            return this;
        }

        @Override // t33.a.b
        public t33.a.b setImportance(int i) {
            this.d = i;
            this.j = (byte) (this.j | 4);
            return this;
        }

        @Override // t33.a.b
        public t33.a.b setPid(int i) {
            this.a = i;
            this.j = (byte) (this.j | 1);
            return this;
        }

        @Override // t33.a.b
        public t33.a.b setProcessName(String str) {
            if (str == null) {
                throw new NullPointerException("Null processName");
            }
            this.b = str;
            return this;
        }

        @Override // t33.a.b
        public t33.a.b setPss(long j) {
            this.e = j;
            this.j = (byte) (this.j | 8);
            return this;
        }

        @Override // t33.a.b
        public t33.a.b setReasonCode(int i) {
            this.c = i;
            this.j = (byte) (this.j | 2);
            return this;
        }

        @Override // t33.a.b
        public t33.a.b setRss(long j) {
            this.f = j;
            this.j = (byte) (this.j | 16);
            return this;
        }

        @Override // t33.a.b
        public t33.a.b setTimestamp(long j) {
            this.g = j;
            this.j = (byte) (this.j | 32);
            return this;
        }

        @Override // t33.a.b
        public t33.a.b setTraceFile(@l1b String str) {
            this.h = str;
            return this;
        }
    }

    public boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33.a)) {
            return false;
        }
        t33.a aVar = (t33.a) obj;
        if (this.a == aVar.getPid() && this.b.equals(aVar.getProcessName()) && this.c == aVar.getReasonCode() && this.d == aVar.getImportance() && this.e == aVar.getPss() && this.f == aVar.getRss() && this.g == aVar.getTimestamp() && ((str = this.h) != null ? str.equals(aVar.getTraceFile()) : aVar.getTraceFile() == null)) {
            List<t33.a.AbstractC0664a> list = this.i;
            if (list == null) {
                if (aVar.getBuildIdMappingForArch() == null) {
                    return true;
                }
            } else if (list.equals(aVar.getBuildIdMappingForArch())) {
                return true;
            }
        }
        return false;
    }

    @Override // t33.a
    @l1b
    public List<t33.a.AbstractC0664a> getBuildIdMappingForArch() {
        return this.i;
    }

    @Override // t33.a
    @kya
    public int getImportance() {
        return this.d;
    }

    @Override // t33.a
    @kya
    public int getPid() {
        return this.a;
    }

    @Override // t33.a
    @kya
    public String getProcessName() {
        return this.b;
    }

    @Override // t33.a
    @kya
    public long getPss() {
        return this.e;
    }

    @Override // t33.a
    @kya
    public int getReasonCode() {
        return this.c;
    }

    @Override // t33.a
    @kya
    public long getRss() {
        return this.f;
    }

    @Override // t33.a
    @kya
    public long getTimestamp() {
        return this.g;
    }

    @Override // t33.a
    @l1b
    public String getTraceFile() {
        return this.h;
    }

    public int hashCode() {
        int iHashCode = (((((((this.a ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.d) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j = this.e;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j2 = this.f;
        int i2 = (i ^ ((int) (j2 ^ (j2 >>> 32)))) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j3 = this.g;
        int i3 = (i2 ^ ((int) (j3 ^ (j3 >>> 32)))) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str = this.h;
        int iHashCode2 = (i3 ^ (str == null ? 0 : str.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        List<t33.a.AbstractC0664a> list = this.i;
        return iHashCode2 ^ (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "ApplicationExitInfo{pid=" + this.a + ", processName=" + this.b + ", reasonCode=" + this.c + ", importance=" + this.d + ", pss=" + this.e + ", rss=" + this.f + ", timestamp=" + this.g + ", traceFile=" + this.h + ", buildIdMappingForArch=" + this.i + qqh.e;
    }

    private zh0(int i, String str, int i2, int i3, long j, long j2, long j3, @l1b String str2, @l1b List<t33.a.AbstractC0664a> list) {
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = i3;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = str2;
        this.i = list;
    }
}
