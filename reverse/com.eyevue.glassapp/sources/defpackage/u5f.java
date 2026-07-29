package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class u5f implements ada.a {
    public final float a;
    public final int b;

    public u5f(float f, int i) {
        this.a = f;
        this.b = i;
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u5f.class != obj.getClass()) {
            return false;
        }
        u5f u5fVar = (u5f) obj;
        return this.a == u5fVar.a && this.b == u5fVar.b;
    }

    public int hashCode() {
        return ((527 + fu5.hashCode(this.a)) * 31) + this.b;
    }

    public String toString() {
        return "smta: captureFrameRate=" + this.a + ", svcTemporalLayerCount=" + this.b;
    }
}
