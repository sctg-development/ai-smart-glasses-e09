package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class xjd implements nw2 {
    public final String a;
    public final uw b;
    public final uw c;
    public final hx d;
    public final boolean e;

    public xjd(String str, uw uwVar, uw uwVar2, hx hxVar, boolean z) {
        this.a = str;
        this.b = uwVar;
        this.c = uwVar2;
        this.d = hxVar;
        this.e = z;
    }

    public uw getCopies() {
        return this.b;
    }

    public String getName() {
        return this.a;
    }

    public uw getOffset() {
        return this.c;
    }

    public hx getTransform() {
        return this.d;
    }

    public boolean isHidden() {
        return this.e;
    }

    @Override // defpackage.nw2
    @l1b
    public ev2 toContent(xa9 xa9Var, rp0 rp0Var) {
        return new yjd(xa9Var, rp0Var, this);
    }
}
