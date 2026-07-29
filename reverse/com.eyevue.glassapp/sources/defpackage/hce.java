package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class hce implements gce {

    @dza
    public final Object a;

    @dza
    public final an6<Object, oce<?>, Object, u1h> b;

    @k1b
    public final an6<oce<?>, Object, Object, an6<Throwable, Object, y03, u1h>> c;

    @dza
    public final an6<Object, Object, Object, Object> d;

    /* JADX WARN: Multi-variable type inference failed */
    public hce(@dza Object obj, @dza an6<Object, ? super oce<?>, Object, u1h> an6Var, @k1b an6<? super oce<?>, Object, Object, ? extends an6<? super Throwable, Object, ? super y03, u1h>> an6Var2) {
        this.a = obj;
        this.b = an6Var;
        this.c = an6Var2;
        this.d = qce.a;
    }

    @Override // defpackage.mce
    @dza
    public Object getClauseObject() {
        return this.a;
    }

    @Override // defpackage.mce
    @k1b
    public an6<oce<?>, Object, Object, an6<Throwable, Object, y03, u1h>> getOnCancellationConstructor() {
        return this.c;
    }

    @Override // defpackage.mce
    @dza
    public an6<Object, Object, Object, Object> getProcessResFunc() {
        return this.d;
    }

    @Override // defpackage.mce
    @dza
    public an6<Object, oce<?>, Object, u1h> getRegFunc() {
        return this.b;
    }

    public /* synthetic */ hce(Object obj, an6 an6Var, an6 an6Var2, int i, oo3 oo3Var) {
        this(obj, an6Var, (i & 4) != 0 ? null : an6Var2);
    }
}
