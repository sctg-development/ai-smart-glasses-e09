package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes5.dex */
public final class kk0 extends w0g.a {
    public final u61 a;
    public final boolean b;
    public final int c;
    public final int d;
    public final int e;

    public kk0(@l1b u61 u61Var, boolean z, int i, int i2, int i3) {
        this.a = u61Var;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    @Override // w0g.a
    public boolean a() {
        return this.b;
    }

    @Override // w0g.a
    public int b() {
        return this.d;
    }

    @Override // w0g.a
    @l1b
    public u61 c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof w0g.a)) {
            return false;
        }
        w0g.a aVar = (w0g.a) obj;
        u61 u61Var = this.a;
        if (u61Var != null ? u61Var.equals(aVar.c()) : aVar.c() == null) {
            if (this.b == aVar.a() && this.c == aVar.f() && this.d == aVar.b() && this.e == aVar.g()) {
                return true;
            }
        }
        return false;
    }

    @Override // w0g.a
    public int f() {
        return this.c;
    }

    @Override // w0g.a
    public int g() {
        return this.e;
    }

    public int hashCode() {
        u61 u61Var = this.a;
        return (((((((((u61Var == null ? 0 : u61Var.hashCode()) ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ (this.b ? 1231 : 1237)) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.d) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.e;
    }

    public String toString() {
        return "ExistenceFilterBloomFilterInfo{bloomFilter=" + this.a + ", applied=" + this.b + ", hashCount=" + this.c + ", bitmapLength=" + this.d + ", padding=" + this.e + qqh.e;
    }
}
