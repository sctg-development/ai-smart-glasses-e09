package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class k9d<T> implements eff<T>, ro1<T>, ro6<T> {
    public final /* synthetic */ eff<T> a;

    @k1b
    public final s68 b;

    /* JADX WARN: Multi-variable type inference failed */
    public k9d(@dza eff<? extends T> effVar, @k1b s68 s68Var) {
        this.a = effVar;
        this.b = s68Var;
    }

    @Override // defpackage.tqe, defpackage.iu5
    @k1b
    public Object collect(@dza dv5<? super T> dv5Var, @dza uy2<?> uy2Var) {
        return this.a.collect(dv5Var, uy2Var);
    }

    @Override // defpackage.ro6
    @dza
    public iu5<T> fuse(@dza y03 y03Var, int i, @dza pe1 pe1Var) {
        return gff.fuseStateFlow(this, y03Var, i, pe1Var);
    }

    @Override // defpackage.tqe
    @dza
    public List<T> getReplayCache() {
        return this.a.getReplayCache();
    }

    @Override // defpackage.eff
    public T getValue() {
        return this.a.getValue();
    }
}
