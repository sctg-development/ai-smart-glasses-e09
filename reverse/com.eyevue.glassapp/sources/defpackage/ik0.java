package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class ik0 extends sgf.b {
    public final int a;
    public final String b;
    public final int c;
    public final long d;
    public final long e;
    public final boolean f;
    public final int g;
    public final String h;
    public final String i;

    public ik0(int i, String str, int i2, long j, long j2, boolean z, int i3, String str2, String str3) {
        this.a = i;
        if (str == null) {
            throw new NullPointerException("Null model");
        }
        this.b = str;
        this.c = i2;
        this.d = j;
        this.e = j2;
        this.f = z;
        this.g = i3;
        if (str2 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        this.h = str2;
        if (str3 == null) {
            throw new NullPointerException("Null modelClass");
        }
        this.i = str3;
    }

    @Override // sgf.b
    public int arch() {
        return this.a;
    }

    @Override // sgf.b
    public int availableProcessors() {
        return this.c;
    }

    @Override // sgf.b
    public long diskSpace() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sgf.b)) {
            return false;
        }
        sgf.b bVar = (sgf.b) obj;
        return this.a == bVar.arch() && this.b.equals(bVar.model()) && this.c == bVar.availableProcessors() && this.d == bVar.totalRam() && this.e == bVar.diskSpace() && this.f == bVar.isEmulator() && this.g == bVar.state() && this.h.equals(bVar.manufacturer()) && this.i.equals(bVar.modelClass());
    }

    public int hashCode() {
        int iHashCode = (((((this.a ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.b.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j = this.d;
        int i = (iHashCode ^ ((int) (j ^ (j >>> 32)))) * ZegoExpressErrorCode.CommonEngineNotStarted;
        long j2 = this.e;
        return ((((((((i ^ ((int) (j2 ^ (j2 >>> 32)))) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ (this.f ? 1231 : 1237)) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.g) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.h.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.i.hashCode();
    }

    @Override // sgf.b
    public boolean isEmulator() {
        return this.f;
    }

    @Override // sgf.b
    public String manufacturer() {
        return this.h;
    }

    @Override // sgf.b
    public String model() {
        return this.b;
    }

    @Override // sgf.b
    public String modelClass() {
        return this.i;
    }

    @Override // sgf.b
    public int state() {
        return this.g;
    }

    public String toString() {
        return "DeviceData{arch=" + this.a + ", model=" + this.b + ", availableProcessors=" + this.c + ", totalRam=" + this.d + ", diskSpace=" + this.e + ", isEmulator=" + this.f + ", state=" + this.g + ", manufacturer=" + this.h + ", modelClass=" + this.i + qqh.e;
    }

    @Override // sgf.b
    public long totalRam() {
        return this.d;
    }
}
