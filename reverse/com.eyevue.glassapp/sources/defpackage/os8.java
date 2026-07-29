package defpackage;

import androidx.lifecycle.j;

/* JADX INFO: loaded from: classes3.dex */
@ddf(parameters = 0)
public final class os8 implements js8 {
    public static final int b = 8;

    @dza
    public final j a;

    @p9f({"SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleResumePauseEffectScope$onPauseOrDispose$1\n*L\n1#1,747:1\n*E\n"})
    public static final class a implements ls8 {
        public final /* synthetic */ gm6<js8, u1h> a;
        public final /* synthetic */ os8 b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(gm6<? super js8, u1h> gm6Var, os8 os8Var) {
            this.a = gm6Var;
            this.b = os8Var;
        }

        @Override // defpackage.ls8
        public void runPauseOrOnDisposeEffect() {
            this.a.invoke(this.b);
        }
    }

    public os8(@dza j jVar) {
        this.a = jVar;
    }

    @Override // defpackage.js8
    @dza
    public j getLifecycle() {
        return this.a;
    }

    @dza
    public final ls8 onPauseOrDispose(@dza gm6<? super js8, u1h> gm6Var) {
        return new a(gm6Var, this);
    }
}
