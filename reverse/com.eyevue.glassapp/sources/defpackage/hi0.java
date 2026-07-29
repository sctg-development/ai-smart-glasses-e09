package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class hi0 extends t33.f.c {
    public final int a;
    public final String b;
    public final int c;
    public final long d;
    public final long e;
    public final boolean f;
    public final int g;
    public final String h;
    public final String i;

    public static final class b extends t33.f.c.a {
        public int a;
        public String b;
        public int c;
        public long d;
        public long e;
        public boolean f;
        public int g;
        public String h;
        public String i;
        public byte j;

        @Override // t33.f.c.a
        public t33.f.c build() {
            String str;
            String str2;
            String str3;
            if (this.j == 63 && (str = this.b) != null && (str2 = this.h) != null && (str3 = this.i) != null) {
                return new hi0(this.a, str, this.c, this.d, this.e, this.f, this.g, str2, str3);
            }
            StringBuilder sb = new StringBuilder();
            if ((this.j & 1) == 0) {
                sb.append(" arch");
            }
            if (this.b == null) {
                sb.append(" model");
            }
            if ((this.j & 2) == 0) {
                sb.append(" cores");
            }
            if ((this.j & 4) == 0) {
                sb.append(" ram");
            }
            if ((this.j & 8) == 0) {
                sb.append(" diskSpace");
            }
            if ((this.j & 16) == 0) {
                sb.append(" simulator");
            }
            if ((this.j & 32) == 0) {
                sb.append(" state");
            }
            if (this.h == null) {
                sb.append(" manufacturer");
            }
            if (this.i == null) {
                sb.append(" modelClass");
            }
            throw new IllegalStateException("Missing required properties:" + ((Object) sb));
        }

        @Override // t33.f.c.a
        public t33.f.c.a setArch(int i) {
            this.a = i;
            this.j = (byte) (this.j | 1);
            return this;
        }

        @Override // t33.f.c.a
        public t33.f.c.a setCores(int i) {
            this.c = i;
            this.j = (byte) (this.j | 2);
            return this;
        }

        @Override // t33.f.c.a
        public t33.f.c.a setDiskSpace(long j) {
            this.e = j;
            this.j = (byte) (this.j | 8);
            return this;
        }

        @Override // t33.f.c.a
        public t33.f.c.a setManufacturer(String str) {
            if (str == null) {
                throw new NullPointerException("Null manufacturer");
            }
            this.h = str;
            return this;
        }

        @Override // t33.f.c.a
        public t33.f.c.a setModel(String str) {
            if (str == null) {
                throw new NullPointerException("Null model");
            }
            this.b = str;
            return this;
        }

        @Override // t33.f.c.a
        public t33.f.c.a setModelClass(String str) {
            if (str == null) {
                throw new NullPointerException("Null modelClass");
            }
            this.i = str;
            return this;
        }

        @Override // t33.f.c.a
        public t33.f.c.a setRam(long j) {
            this.d = j;
            this.j = (byte) (this.j | 4);
            return this;
        }

        @Override // t33.f.c.a
        public t33.f.c.a setSimulator(boolean z) {
            this.f = z;
            this.j = (byte) (this.j | 16);
            return this;
        }

        @Override // t33.f.c.a
        public t33.f.c.a setState(int i) {
            this.g = i;
            this.j = (byte) (this.j | 32);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t33.f.c)) {
            return false;
        }
        t33.f.c cVar = (t33.f.c) obj;
        return this.a == cVar.getArch() && this.b.equals(cVar.getModel()) && this.c == cVar.getCores() && this.d == cVar.getRam() && this.e == cVar.getDiskSpace() && this.f == cVar.isSimulator() && this.g == cVar.getState() && this.h.equals(cVar.getManufacturer()) && this.i.equals(cVar.getModelClass());
    }

    @Override // t33.f.c
    @kya
    public int getArch() {
        return this.a;
    }

    @Override // t33.f.c
    public int getCores() {
        return this.c;
    }

    @Override // t33.f.c
    public long getDiskSpace() {
        return this.e;
    }

    @Override // t33.f.c
    @kya
    public String getManufacturer() {
        return this.h;
    }

    @Override // t33.f.c
    @kya
    public String getModel() {
        return this.b;
    }

    @Override // t33.f.c
    @kya
    public String getModelClass() {
        return this.i;
    }

    @Override // t33.f.c
    public long getRam() {
        return this.d;
    }

    @Override // t33.f.c
    public int getState() {
        return this.g;
    }

    public int hashCode() {
        int iHashCode = (((((this.a ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j = this.d;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j2 = this.e;
        return ((((((((i ^ ((int) (j2 ^ (j2 >>> 32)))) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ (this.f ? 1231 : 1237)) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.g) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.h.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.i.hashCode();
    }

    @Override // t33.f.c
    public boolean isSimulator() {
        return this.f;
    }

    public String toString() {
        return "Device{arch=" + this.a + ", model=" + this.b + ", cores=" + this.c + ", ram=" + this.d + ", diskSpace=" + this.e + ", simulator=" + this.f + ", state=" + this.g + ", manufacturer=" + this.h + ", modelClass=" + this.i + qqh.e;
    }

    private hi0(int i, String str, int i2, long j, long j2, boolean z, int i3, String str2, String str3) {
        this.a = i;
        this.b = str;
        this.c = i2;
        this.d = j;
        this.e = j2;
        this.f = z;
        this.g = i3;
        this.h = str2;
        this.i = str3;
    }
}
