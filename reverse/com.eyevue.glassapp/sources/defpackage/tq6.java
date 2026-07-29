package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class tq6 implements lpe {
    public static final int b = 0;

    @dza
    public final an6<w1c, v3f, ti8, u1h> a;

    /* JADX WARN: Multi-variable type inference failed */
    public tq6(@dza an6<? super w1c, ? super v3f, ? super ti8, u1h> an6Var) {
        this.a = an6Var;
    }

    @Override // defpackage.lpe
    @dza
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    public vrb mo3047createOutlinePq9zytI(long j, @dza ti8 ti8Var, @dza cz3 cz3Var) {
        w1c w1cVarPath = hu.Path();
        this.a.invoke(w1cVarPath, v3f.m4806boximpl(j), ti8Var);
        w1cVarPath.close();
        return new vrb.a(w1cVarPath);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        tq6 tq6Var = obj instanceof tq6 ? (tq6) obj : null;
        return (tq6Var != null ? tq6Var.a : null) == this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
