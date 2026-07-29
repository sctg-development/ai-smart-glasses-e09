package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class fqe implements nw2 {
    public final String a;
    public final a b;
    public final uw c;
    public final uw d;
    public final uw e;
    public final boolean f;

    public enum a {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static a forId(int i) {
            if (i == 1) {
                return SIMULTANEOUSLY;
            }
            if (i == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i);
        }
    }

    public fqe(String str, a aVar, uw uwVar, uw uwVar2, uw uwVar3, boolean z) {
        this.a = str;
        this.b = aVar;
        this.c = uwVar;
        this.d = uwVar2;
        this.e = uwVar3;
        this.f = z;
    }

    public uw getEnd() {
        return this.d;
    }

    public String getName() {
        return this.a;
    }

    public uw getOffset() {
        return this.e;
    }

    public uw getStart() {
        return this.c;
    }

    public a getType() {
        return this.b;
    }

    public boolean isHidden() {
        return this.f;
    }

    @Override // defpackage.nw2
    public ev2 toContent(xa9 xa9Var, rp0 rp0Var) {
        return new isg(rp0Var, this);
    }

    public String toString() {
        return "Trim Path: {start: " + this.c + ", end: " + this.d + ", offset: " + this.e + qqh.e;
    }
}
