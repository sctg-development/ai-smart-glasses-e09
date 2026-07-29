package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class gle {
    public static final /* synthetic */ boolean e = false;

    @i1b
    public final yra.c a;
    public final boolean b;

    @i1b
    public yra.c c;
    public boolean d;

    public gle(@i1b oe9 oe9Var, boolean z) {
        if (oe9Var == null) {
            this.a = null;
        } else {
            this.a = yra.c.fromConfig(oe9Var);
        }
        this.b = z;
        if (z) {
            return;
        }
        this.c = this.a;
    }

    public boolean a() {
        return this.b;
    }

    @i1b
    public yra.c b() {
        bqc.checkState(!c(), "still waiting on service config");
        return this.c;
    }

    public boolean c() {
        return !this.d && a();
    }

    public void d(@i1b yra.c cVar) {
        bqc.checkState(a(), "unexpected service config update");
        boolean z = this.d;
        this.d = true;
        if (!z) {
            if (cVar == null) {
                this.c = this.a;
                return;
            }
            if (cVar.getError() == null) {
                this.c = cVar;
                return;
            }
            yra.c cVar2 = this.a;
            if (cVar2 != null) {
                this.c = cVar2;
                return;
            } else {
                this.c = cVar;
                return;
            }
        }
        if (cVar == null) {
            yra.c cVar3 = this.a;
            if (cVar3 != null) {
                this.c = cVar3;
                return;
            } else {
                this.c = null;
                return;
            }
        }
        if (cVar.getError() == null) {
            this.c = cVar;
            return;
        }
        yra.c cVar4 = this.c;
        if (cVar4 == null || cVar4.getError() == null) {
            return;
        }
        this.c = cVar;
    }
}
