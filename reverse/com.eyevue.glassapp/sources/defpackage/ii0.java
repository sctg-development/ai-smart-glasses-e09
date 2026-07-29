package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class ii0 extends t33.f.d {
    public final long a;
    public final String b;
    public final t33.f.d.a c;
    public final t33.f.d.c d;
    public final t33.f.d.AbstractC0679d e;
    public final t33.f.d.AbstractC0680f f;

    public static final class b extends t33.f.d.b {
        public long a;
        public String b;
        public t33.f.d.a c;
        public t33.f.d.c d;
        public t33.f.d.AbstractC0679d e;
        public t33.f.d.AbstractC0680f f;
        public byte g;

        @Override // t33.f.d.b
        public t33.f.d build() {
            String str;
            t33.f.d.a aVar;
            t33.f.d.c cVar;
            if (this.g == 1 && (str = this.b) != null && (aVar = this.c) != null && (cVar = this.d) != null) {
                return new ii0(this.a, str, aVar, cVar, this.e, this.f);
            }
            StringBuilder sb = new StringBuilder();
            if ((1 & this.g) == 0) {
                sb.append(" timestamp");
            }
            if (this.b == null) {
                sb.append(" type");
            }
            if (this.c == null) {
                sb.append(" app");
            }
            if (this.d == null) {
                sb.append(" device");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t33.f.d.b
        public t33.f.d.b setApp(t33.f.d.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null app");
            }
            this.c = aVar;
            return this;
        }

        @Override // t33.f.d.b
        public t33.f.d.b setDevice(t33.f.d.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null device");
            }
            this.d = cVar;
            return this;
        }

        @Override // t33.f.d.b
        public t33.f.d.b setLog(t33.f.d.AbstractC0679d abstractC0679d) {
            this.e = abstractC0679d;
            return this;
        }

        @Override // t33.f.d.b
        public t33.f.d.b setRollouts(t33.f.d.AbstractC0680f abstractC0680f) {
            this.f = abstractC0680f;
            return this;
        }

        @Override // t33.f.d.b
        public t33.f.d.b setTimestamp(long j) {
            this.a = j;
            this.g = (byte) (this.g | 1);
            return this;
        }

        @Override // t33.f.d.b
        public t33.f.d.b setType(String str) {
            if (str == null) {
                throw new NullPointerException("Null type");
            }
            this.b = str;
            return this;
        }

        public b() {
        }

        private b(t33.f.d dVar) {
            this.a = dVar.getTimestamp();
            this.b = dVar.getType();
            this.c = dVar.getApp();
            this.d = dVar.getDevice();
            this.e = dVar.getLog();
            this.f = dVar.getRollouts();
            this.g = (byte) 1;
        }
    }

    public boolean equals(Object obj) {
        t33.f.d.AbstractC0679d abstractC0679d;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33.f.d)) {
            return false;
        }
        t33.f.d dVar = (t33.f.d) obj;
        if (this.a == dVar.getTimestamp() && this.b.equals(dVar.getType()) && this.c.equals(dVar.getApp()) && this.d.equals(dVar.getDevice()) && ((abstractC0679d = this.e) != null ? abstractC0679d.equals(dVar.getLog()) : dVar.getLog() == null)) {
            t33.f.d.AbstractC0680f abstractC0680f = this.f;
            if (abstractC0680f == null) {
                if (dVar.getRollouts() == null) {
                    return true;
                }
            } else if (abstractC0680f.equals(dVar.getRollouts())) {
                return true;
            }
        }
        return false;
    }

    @Override // t33.f.d
    @kya
    public t33.f.d.a getApp() {
        return this.c;
    }

    @Override // t33.f.d
    @kya
    public t33.f.d.c getDevice() {
        return this.d;
    }

    @Override // t33.f.d
    @l1b
    public t33.f.d.AbstractC0679d getLog() {
        return this.e;
    }

    @Override // t33.f.d
    @l1b
    public t33.f.d.AbstractC0680f getRollouts() {
        return this.f;
    }

    @Override // t33.f.d
    public long getTimestamp() {
        return this.a;
    }

    @Override // t33.f.d
    @kya
    public String getType() {
        return this.b;
    }

    public int hashCode() {
        long j = this.a;
        int iHashCode = (((((((((int) (j ^ (j >>> 32))) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.d.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted;
        t33.f.d.AbstractC0679d abstractC0679d = this.e;
        int iHashCode2 = (iHashCode ^ (abstractC0679d == null ? 0 : abstractC0679d.hashCode())) * ZegoExpressErrorCode.CommonEngineNotStarted;
        t33.f.d.AbstractC0680f abstractC0680f = this.f;
        return iHashCode2 ^ (abstractC0680f != null ? abstractC0680f.hashCode() : 0);
    }

    @Override // t33.f.d
    public t33.f.d.b toBuilder() {
        return new b(this);
    }

    public String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + qqh.e;
    }

    private ii0(long j, String str, t33.f.d.a aVar, t33.f.d.c cVar, @l1b t33.f.d.AbstractC0679d abstractC0679d, @l1b t33.f.d.AbstractC0680f abstractC0680f) {
        this.a = j;
        this.b = str;
        this.c = aVar;
        this.d = cVar;
        this.e = abstractC0679d;
        this.f = abstractC0680f;
    }
}
