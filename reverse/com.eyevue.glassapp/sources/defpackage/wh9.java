package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class wh9 {
    public final a a;
    public final cx b;
    public final ww c;
    public final boolean d;

    public enum a {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public wh9(a aVar, cx cxVar, ww wwVar, boolean z) {
        this.a = aVar;
        this.b = cxVar;
        this.c = wwVar;
        this.d = z;
    }

    public a getMaskMode() {
        return this.a;
    }

    public cx getMaskPath() {
        return this.b;
    }

    public ww getOpacity() {
        return this.c;
    }

    public boolean isInverted() {
        return this.d;
    }
}
