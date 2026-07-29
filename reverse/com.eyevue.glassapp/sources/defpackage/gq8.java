package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyStaggeredGridState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridState.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,595:1\n1223#2,6:596\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridState.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridStateKt\n*L\n74#1:596,6\n*E\n"})
public final class gq8 {

    public static final class a extends ah8 implements dm6<fq8> {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2) {
            super(0);
            this.a = i;
            this.b = i2;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final fq8 invoke() {
            return new fq8(this.a, this.b);
        }
    }

    @dza
    @rk2
    public static final fq8 rememberLazyStaggeredGridState(int i, int i2, @k1b jm2 jm2Var, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i = 0;
        }
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(161145796, i3, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberLazyStaggeredGridState (LazyStaggeredGridState.kt:73)");
        }
        Object[] objArr = new Object[0];
        o3e<fq8, Object> saver = fq8.w.getSaver();
        boolean z = ((((i3 & 14) ^ 6) > 4 && jm2Var.changed(i)) || (i3 & 6) == 4) | ((((i3 & 112) ^ 48) > 32 && jm2Var.changed(i2)) || (i3 & 48) == 32);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new a(i, i2);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        fq8 fq8Var = (fq8) egd.rememberSaveable(objArr, (o3e) saver, (String) null, (dm6) objRememberedValue, jm2Var, 0, 4);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return fq8Var;
    }
}
