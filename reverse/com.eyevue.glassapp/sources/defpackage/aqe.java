package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class aqe implements nw2 {
    public final String a;
    public final int b;
    public final cx c;
    public final boolean d;

    public aqe(String str, int i, cx cxVar, boolean z) {
        this.a = str;
        this.b = i;
        this.c = cxVar;
        this.d = z;
    }

    public String getName() {
        return this.a;
    }

    public cx getShapePath() {
        return this.c;
    }

    public boolean isHidden() {
        return this.d;
    }

    @Override // defpackage.nw2
    public ev2 toContent(xa9 xa9Var, rp0 rp0Var) {
        return new ppe(xa9Var, rp0Var, this);
    }

    public String toString() {
        return "ShapePath{name=" + this.a + ", index=" + this.b + '}';
    }
}
