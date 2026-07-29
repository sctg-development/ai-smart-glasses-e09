package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class ei0 extends t33.f {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final t33.f.a g;
    public final t33.f.AbstractC0681f h;
    public final t33.f.e i;
    public final t33.f.c j;
    public final List<t33.f.d> k;
    public final int l;

    public static final class b extends t33.f.b {
        public String a;
        public String b;
        public String c;
        public long d;
        public Long e;
        public boolean f;
        public t33.f.a g;
        public t33.f.AbstractC0681f h;
        public t33.f.e i;
        public t33.f.c j;
        public List<t33.f.d> k;
        public int l;
        public byte m;

        @Override // t33.f.b
        public t33.f build() {
            String str;
            String str2;
            t33.f.a aVar;
            if (this.m == 7 && (str = this.a) != null && (str2 = this.b) != null && (aVar = this.g) != null) {
                return new ei0(str, str2, this.c, this.d, this.e, this.f, aVar, this.h, this.i, this.j, this.k, this.l);
            }
            StringBuilder sb = new StringBuilder();
            if (this.a == null) {
                sb.append(" generator");
            }
            if (this.b == null) {
                sb.append(" identifier");
            }
            if ((this.m & 1) == 0) {
                sb.append(" startedAt");
            }
            if ((this.m & 2) == 0) {
                sb.append(" crashed");
            }
            if (this.g == null) {
                sb.append(" app");
            }
            if ((this.m & 4) == 0) {
                sb.append(" generatorType");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t33.f.b
        public t33.f.b setApp(t33.f.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null app");
            }
            this.g = aVar;
            return this;
        }

        @Override // t33.f.b
        public t33.f.b setAppQualitySessionId(@l1b String str) {
            this.c = str;
            return this;
        }

        @Override // t33.f.b
        public t33.f.b setCrashed(boolean z) {
            this.f = z;
            this.m = (byte) (this.m | 2);
            return this;
        }

        @Override // t33.f.b
        public t33.f.b setDevice(t33.f.c cVar) {
            this.j = cVar;
            return this;
        }

        @Override // t33.f.b
        public t33.f.b setEndedAt(Long l) {
            this.e = l;
            return this;
        }

        @Override // t33.f.b
        public t33.f.b setEvents(List<t33.f.d> list) {
            this.k = list;
            return this;
        }

        @Override // t33.f.b
        public t33.f.b setGenerator(String str) {
            if (str == null) {
                throw new NullPointerException("Null generator");
            }
            this.a = str;
            return this;
        }

        @Override // t33.f.b
        public t33.f.b setGeneratorType(int i) {
            this.l = i;
            this.m = (byte) (this.m | 4);
            return this;
        }

        @Override // t33.f.b
        public t33.f.b setIdentifier(String str) {
            if (str == null) {
                throw new NullPointerException("Null identifier");
            }
            this.b = str;
            return this;
        }

        @Override // t33.f.b
        public t33.f.b setOs(t33.f.e eVar) {
            this.i = eVar;
            return this;
        }

        @Override // t33.f.b
        public t33.f.b setStartedAt(long j) {
            this.d = j;
            this.m = (byte) (this.m | 1);
            return this;
        }

        @Override // t33.f.b
        public t33.f.b setUser(t33.f.AbstractC0681f abstractC0681f) {
            this.h = abstractC0681f;
            return this;
        }

        public b() {
        }

        private b(t33.f fVar) {
            this.a = fVar.getGenerator();
            this.b = fVar.getIdentifier();
            this.c = fVar.getAppQualitySessionId();
            this.d = fVar.getStartedAt();
            this.e = fVar.getEndedAt();
            this.f = fVar.isCrashed();
            this.g = fVar.getApp();
            this.h = fVar.getUser();
            this.i = fVar.getOs();
            this.j = fVar.getDevice();
            this.k = fVar.getEvents();
            this.l = fVar.getGeneratorType();
            this.m = (byte) 7;
        }
    }

    public boolean equals(Object obj) {
        String str;
        Long l;
        t33.f.AbstractC0681f abstractC0681f;
        t33.f.e eVar;
        t33.f.c cVar;
        List<t33.f.d> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33.f)) {
            return false;
        }
        t33.f fVar = (t33.f) obj;
        return this.a.equals(fVar.getGenerator()) && this.b.equals(fVar.getIdentifier()) && ((str = this.c) != null ? str.equals(fVar.getAppQualitySessionId()) : fVar.getAppQualitySessionId() == null) && this.d == fVar.getStartedAt() && ((l = this.e) != null ? l.equals(fVar.getEndedAt()) : fVar.getEndedAt() == null) && this.f == fVar.isCrashed() && this.g.equals(fVar.getApp()) && ((abstractC0681f = this.h) != null ? abstractC0681f.equals(fVar.getUser()) : fVar.getUser() == null) && ((eVar = this.i) != null ? eVar.equals(fVar.getOs()) : fVar.getOs() == null) && ((cVar = this.j) != null ? cVar.equals(fVar.getDevice()) : fVar.getDevice() == null) && ((list = this.k) != null ? list.equals(fVar.getEvents()) : fVar.getEvents() == null) && this.l == fVar.getGeneratorType();
    }

    @Override // t33.f
    @kya
    public t33.f.a getApp() {
        return this.g;
    }

    @Override // t33.f
    @l1b
    public String getAppQualitySessionId() {
        return this.c;
    }

    @Override // t33.f
    @l1b
    public t33.f.c getDevice() {
        return this.j;
    }

    @Override // t33.f
    @l1b
    public Long getEndedAt() {
        return this.e;
    }

    @Override // t33.f
    @l1b
    public List<t33.f.d> getEvents() {
        return this.k;
    }

    @Override // t33.f
    @kya
    public String getGenerator() {
        return this.a;
    }

    @Override // t33.f
    public int getGeneratorType() {
        return this.l;
    }

    @Override // t33.f
    @kya
    @us4.b
    public String getIdentifier() {
        return this.b;
    }

    @Override // t33.f
    @l1b
    public t33.f.e getOs() {
        return this.i;
    }

    @Override // t33.f
    public long getStartedAt() {
        return this.d;
    }

    @Override // t33.f
    @l1b
    public t33.f.AbstractC0681f getUser() {
        return this.h;
    }

    public int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted;
        String str = this.c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j = this.d;
        int i = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * ZegoExpressErrorCode.CommonEngineNotStarted;
        Long l = this.e;
        int iHashCode3 = (((((i ^ (l == null ? 0 : l.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ (this.f ? 1231 : 1237)) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.g.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted;
        t33.f.AbstractC0681f abstractC0681f = this.h;
        int iHashCode4 = (iHashCode3 ^ (abstractC0681f == null ? 0 : abstractC0681f.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        t33.f.e eVar = this.i;
        int iHashCode5 = (iHashCode4 ^ (eVar == null ? 0 : eVar.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        t33.f.c cVar = this.j;
        int iHashCode6 = (iHashCode5 ^ (cVar == null ? 0 : cVar.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        List<t33.f.d> list = this.k;
        return ((iHashCode6 ^ (list != null ? list.hashCode() : 0)) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.l;
    }

    @Override // t33.f
    public boolean isCrashed() {
        return this.f;
    }

    @Override // t33.f
    public t33.f.b toBuilder() {
        return new b(this);
    }

    public String toString() {
        return "Session{generator=" + this.a + ", identifier=" + this.b + ", appQualitySessionId=" + this.c + ", startedAt=" + this.d + ", endedAt=" + this.e + ", crashed=" + this.f + ", app=" + this.g + ", user=" + this.h + ", os=" + this.i + ", device=" + this.j + ", events=" + this.k + ", generatorType=" + this.l + qqh.e;
    }

    private ei0(String str, String str2, @l1b String str3, long j, @l1b Long l, boolean z, t33.f.a aVar, @l1b t33.f.AbstractC0681f abstractC0681f, @l1b t33.f.e eVar, @l1b t33.f.c cVar, @l1b List<t33.f.d> list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = aVar;
        this.h = abstractC0681f;
        this.i = eVar;
        this.j = cVar;
        this.k = list;
        this.l = i;
    }
}
