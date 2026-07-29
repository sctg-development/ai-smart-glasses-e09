package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class ux implements tx {
    public static final int c = 8;

    @dza
    public hog<yu4> a;

    @dza
    public final jqa<xu7> b = o7f.mutableStateOf$default(xu7.m5240boximpl(xu7.b.m5253getZeroYbymL2g()), null, 2, null);

    public ux(@dza hog<yu4> hogVar) {
        this.a = hogVar;
    }

    @dza
    public final jqa<xu7> getTargetSize$animation_release() {
        return this.b;
    }

    @Override // defpackage.tx
    @dza
    public hog<yu4> getTransition() {
        return this.a;
    }

    public void setTransition(@dza hog<yu4> hogVar) {
        this.a = hogVar;
    }
}
