package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class lce<P, Q> implements kce<P, Q> {

    @dza
    public final Object a;

    @dza
    public final an6<Object, oce<?>, Object, u1h> b;

    @dza
    public final an6<Object, Object, Object, Object> c;

    @k1b
    public final an6<oce<?>, Object, Object, an6<Throwable, Object, y03, u1h>> d;

    /* JADX WARN: Multi-variable type inference failed */
    public lce(@dza Object obj, @dza an6<Object, ? super oce<?>, Object, u1h> an6Var, @dza an6<Object, Object, Object, ? extends Object> an6Var2, @k1b an6<? super oce<?>, Object, Object, ? extends an6<? super Throwable, Object, ? super y03, u1h>> an6Var3) {
        this.a = obj;
        this.b = an6Var;
        this.c = an6Var2;
        this.d = an6Var3;
    }

    @Override // defpackage.mce
    @dza
    public Object getClauseObject() {
        return this.a;
    }

    @Override // defpackage.mce
    @k1b
    public an6<oce<?>, Object, Object, an6<Throwable, Object, y03, u1h>> getOnCancellationConstructor() {
        return this.d;
    }

    @Override // defpackage.mce
    @dza
    public an6<Object, Object, Object, Object> getProcessResFunc() {
        return this.c;
    }

    @Override // defpackage.mce
    @dza
    public an6<Object, oce<?>, Object, u1h> getRegFunc() {
        return this.b;
    }

    public /* synthetic */ lce(Object obj, an6 an6Var, an6 an6Var2, an6 an6Var3, int i, oo3 oo3Var) {
        this(obj, an6Var, an6Var2, (i & 8) != 0 ? null : an6Var3);
    }
}
