package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class z84 {
    public static final int a = 0;

    @p9f({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n*L\n1#1,497:1\n*E\n"})
    public static final class a implements y84 {
        public final /* synthetic */ dm6<u1h> a;

        public a(dm6<u1h> dm6Var) {
            this.a = dm6Var;
        }

        @Override // defpackage.y84
        public void dispose() {
            this.a.invoke();
        }
    }

    @dza
    public final y84 onDispose(@dza dm6<u1h> dm6Var) {
        return new a(dm6Var);
    }
}
