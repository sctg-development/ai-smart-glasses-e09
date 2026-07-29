package defpackage;

import android.content.Context;
import im.zego.zegoexpress.ZegoExpressErrorCode;

/* JADX INFO: loaded from: classes4.dex */
public final class yi0 extends b63 {
    public final Context b;
    public final t22 c;
    public final t22 d;
    public final String e;

    public yi0(Context context, t22 t22Var, t22 t22Var2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.b = context;
        if (t22Var == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.c = t22Var;
        if (t22Var2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.d = t22Var2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.e = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b63)) {
            return false;
        }
        b63 b63Var = (b63) obj;
        return this.b.equals(b63Var.getApplicationContext()) && this.c.equals(b63Var.getWallClock()) && this.d.equals(b63Var.getMonotonicClock()) && this.e.equals(b63Var.getBackendName());
    }

    @Override // defpackage.b63
    public Context getApplicationContext() {
        return this.b;
    }

    @Override // defpackage.b63
    @kya
    public String getBackendName() {
        return this.e;
    }

    @Override // defpackage.b63
    public t22 getMonotonicClock() {
        return this.d;
    }

    @Override // defpackage.b63
    public t22 getWallClock() {
        return this.c;
    }

    public int hashCode() {
        return ((((((this.b.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.c.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.d.hashCode()) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.e.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.b + ", wallClock=" + this.c + ", monotonicClock=" + this.d + ", backendName=" + this.e + qqh.e;
    }
}
