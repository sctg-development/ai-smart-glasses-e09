package defpackage;

import androidx.lifecycle.j;

/* JADX INFO: loaded from: classes3.dex */
@ddf(parameters = 0)
public final class ps8 implements js8 {
    public static final int b = 8;

    @dza
    public final j a;

    @p9f({"SMAP\nLifecycleEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LifecycleEffect.kt\nandroidx/lifecycle/compose/LifecycleStartStopEffectScope$onStopOrDispose$1\n*L\n1#1,747:1\n*E\n"})
    public static final class a implements qs8 {
        public final /* synthetic */ gm6<js8, u1h> a;
        public final /* synthetic */ ps8 b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(gm6<? super js8, u1h> gm6Var, ps8 ps8Var) {
            this.a = gm6Var;
            this.b = ps8Var;
        }

        @Override // defpackage.qs8
        public void runStopOrDisposeEffect() {
            this.a.invoke(this.b);
        }
    }

    public ps8(@dza j jVar) {
        this.a = jVar;
    }

    @Override // defpackage.js8
    @dza
    public j getLifecycle() {
        return this.a;
    }

    @dza
    public final qs8 onStopOrDispose(@dza gm6<? super js8, u1h> gm6Var) {
        return new a(gm6Var, this);
    }
}
