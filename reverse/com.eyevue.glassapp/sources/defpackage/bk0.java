package defpackage;

import im.zego.zegoexpress.ZegoExpressErrorCode;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class bk0 extends g6e {
    public final t22 e;
    public final Map<guc, g6e.b> f;

    public bk0(t22 t22Var, Map<guc, g6e.b> map) {
        if (t22Var == null) {
            throw new NullPointerException("Null clock");
        }
        this.e = t22Var;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f = map;
    }

    @Override // defpackage.g6e
    public t22 b() {
        return this.e;
    }

    @Override // defpackage.g6e
    public Map<guc, g6e.b> c() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g6e)) {
            return false;
        }
        g6e g6eVar = (g6e) obj;
        return this.e.equals(g6eVar.b()) && this.f.equals(g6eVar.c());
    }

    public int hashCode() {
        return ((this.e.hashCode() ^ ZegoExpressErrorCode.CommonEngineNotStarted) * ZegoExpressErrorCode.CommonEngineNotStarted) ^ this.f.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.e + ", values=" + this.f + qqh.e;
    }
}
