package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kc {
    @dza
    public static final <I, O> rc<u1h> registerForActivityResult(@dza hc hcVar, @dza mc<I, O> mcVar, I i, @dza uc ucVar, @dza final gm6<? super O, u1h> gm6Var) {
        return new lc(hcVar.registerForActivityResult(mcVar, ucVar, new gc() { // from class: ic
            @Override // defpackage.gc
            public final void onActivityResult(Object obj) {
                gm6Var.invoke(obj);
            }
        }), mcVar, i);
    }

    @dza
    public static final <I, O> rc<u1h> registerForActivityResult(@dza hc hcVar, @dza mc<I, O> mcVar, I i, @dza final gm6<? super O, u1h> gm6Var) {
        return new lc(hcVar.registerForActivityResult(mcVar, new gc() { // from class: jc
            @Override // defpackage.gc
            public final void onActivityResult(Object obj) {
                gm6Var.invoke(obj);
            }
        }), mcVar, i);
    }
}
