package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class xvc<E> extends cs1<E> implements yvc<E> {
    public xvc(@dza y03 y03Var, @dza zr1<E> zr1Var) {
        super(y03Var, zr1Var, true, true);
    }

    @Override // defpackage.yvc
    public /* bridge */ /* synthetic */ pfe getChannel() {
        return getChannel();
    }

    @Override // defpackage.w0, defpackage.b78, defpackage.s68
    public boolean isActive() {
        return super.isActive();
    }

    @Override // defpackage.w0
    public void p(@dza Throwable th, boolean z) {
        if (q().close(th) || z) {
            return;
        }
        k13.handleCoroutineException(getContext(), th);
    }

    @Override // defpackage.w0
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public void onCompleted(@dza u1h u1hVar) {
        pfe.a.close$default(q(), null, 1, null);
    }
}
