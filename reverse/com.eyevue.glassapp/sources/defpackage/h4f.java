package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class h4f implements g4f {
    public final boolean a;

    @dza
    public final wm6<xu7, xu7, dl5<xu7>> b;

    /* JADX WARN: Multi-variable type inference failed */
    public h4f(boolean z, @dza wm6<? super xu7, ? super xu7, ? extends dl5<xu7>> wm6Var) {
        this.a = z;
        this.b = wm6Var;
    }

    @Override // defpackage.g4f
    @dza
    /* JADX INFO: renamed from: createAnimationSpec-TemP2vQ */
    public dl5<xu7> mo1918createAnimationSpecTemP2vQ(long j, long j2) {
        return this.b.invoke(xu7.m5240boximpl(j), xu7.m5240boximpl(j2));
    }

    @Override // defpackage.g4f
    public boolean getClip() {
        return this.a;
    }

    @dza
    public final wm6<xu7, xu7, dl5<xu7>> getSizeAnimationSpec() {
        return this.b;
    }

    public /* synthetic */ h4f(boolean z, wm6 wm6Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? true : z, wm6Var);
    }
}
