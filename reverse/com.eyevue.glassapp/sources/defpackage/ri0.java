package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class ri0 extends t33.f.d.c {
    public final Double a;
    public final int b;
    public final boolean c;
    public final int d;
    public final long e;
    public final long f;

    public static final class b extends t33.f.d.c.a {
        public Double a;
        public int b;
        public boolean c;
        public int d;
        public long e;
        public long f;
        public byte g;

        @Override // t33.f.d.c.a
        public t33.f.d.c build() {
            if (this.g == 31) {
                return new ri0(this.a, this.b, this.c, this.d, this.e, this.f);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.g & 1) == 0) {
                sb.append(" batteryVelocity");
            }
            if ((this.g & 2) == 0) {
                sb.append(" proximityOn");
            }
            if ((this.g & 4) == 0) {
                sb.append(" orientation");
            }
            if ((this.g & 8) == 0) {
                sb.append(" ramUsed");
            }
            if ((this.g & 16) == 0) {
                sb.append(" diskUsed");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t33.f.d.c.a
        public t33.f.d.c.a setBatteryLevel(Double d) {
            this.a = d;
            return this;
        }

        @Override // t33.f.d.c.a
        public t33.f.d.c.a setBatteryVelocity(int i) {
            this.b = i;
            this.g = (byte) (this.g | 1);
            return this;
        }

        @Override // t33.f.d.c.a
        public t33.f.d.c.a setDiskUsed(long j) {
            this.f = j;
            this.g = (byte) (this.g | 16);
            return this;
        }

        @Override // t33.f.d.c.a
        public t33.f.d.c.a setOrientation(int i) {
            this.d = i;
            this.g = (byte) (this.g | 4);
            return this;
        }

        @Override // t33.f.d.c.a
        public t33.f.d.c.a setProximityOn(boolean z) {
            this.c = z;
            this.g = (byte) (this.g | 2);
            return this;
        }

        @Override // t33.f.d.c.a
        public t33.f.d.c.a setRamUsed(long j) {
            this.e = j;
            this.g = (byte) (this.g | 8);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33.f.d.c)) {
            return false;
        }
        t33.f.d.c cVar = (t33.f.d.c) obj;
        Double d = this.a;
        if (d != null ? d.equals(cVar.getBatteryLevel()) : cVar.getBatteryLevel() == null) {
            if (this.b == cVar.getBatteryVelocity() && this.c == cVar.isProximityOn() && this.d == cVar.getOrientation() && this.e == cVar.getRamUsed() && this.f == cVar.getDiskUsed()) {
                return true;
            }
        }
        return false;
    }

    @Override // t33.f.d.c
    @l1b
    public Double getBatteryLevel() {
        return this.a;
    }

    @Override // t33.f.d.c
    public int getBatteryVelocity() {
        return this.b;
    }

    @Override // t33.f.d.c
    public long getDiskUsed() {
        return this.f;
    }

    @Override // t33.f.d.c
    public int getOrientation() {
        return this.d;
    }

    @Override // t33.f.d.c
    public long getRamUsed() {
        return this.e;
    }

    public int hashCode() {
        Double d = this.a;
        int iHashCode = ((((((((d == null ? 0 : d.hashCode()) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ (this.c ? 1231 : 1237)) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.d) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j = this.e;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j2 = this.f;
        return i ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    @Override // t33.f.d.c
    public boolean isProximityOn() {
        return this.c;
    }

    public String toString() {
        return "Device{batteryLevel=" + this.a + ", batteryVelocity=" + this.b + ", proximityOn=" + this.c + ", orientation=" + this.d + ", ramUsed=" + this.e + ", diskUsed=" + this.f + qqh.e;
    }

    private ri0(@l1b Double d, int i, boolean z, int i2, long j, long j2) {
        this.a = d;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = j;
        this.f = j2;
    }
}
