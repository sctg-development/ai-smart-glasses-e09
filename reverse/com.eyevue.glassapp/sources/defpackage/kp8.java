package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyStaggeredGridItemProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridItemProvider.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,100:1\n1223#2,6:101\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridItemProvider.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProviderKt\n*L\n43#1:101,6\n*E\n"})
public final class kp8 {

    public static final class b extends ah8 implements dm6<gp8> {
        public final /* synthetic */ bff<gm6<xp8, u1h>> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(bff<? extends gm6<? super xp8, u1h>> bffVar) {
            super(0);
            this.a = bffVar;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final gp8 invoke() {
            return new gp8(this.a.getValue());
        }
    }

    public static final class c extends ah8 implements dm6<jp8> {
        public final /* synthetic */ bff<gp8> a;
        public final /* synthetic */ fq8 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(bff<gp8> bffVar, fq8 fq8Var) {
            super(0);
            this.a = bffVar;
            this.b = fq8Var;
        }

        @Override // defpackage.dm6
        @dza
        public final jp8 invoke() {
            gp8 value = this.a.getValue();
            return new jp8(this.b, value, new hta(this.b.getNearestRange$foundation_release(), value));
        }
    }

    @dza
    @rk2
    public static final dm6<ip8> rememberStaggeredGridItemProviderLambda(@dza fq8 fq8Var, @dza gm6<? super xp8, u1h> gm6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(690901732, i, -1, "androidx.compose.foundation.lazy.staggeredgrid.rememberStaggeredGridItemProviderLambda (LazyStaggeredGridItemProvider.kt:40)");
        }
        bff bffVarRememberUpdatedState = j7f.rememberUpdatedState(gm6Var, jm2Var, (i >> 3) & 14);
        boolean zChanged = jm2Var.changed(fq8Var);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new fyc(j7f.derivedStateOf(j7f.referentialEqualityPolicy(), new c(j7f.derivedStateOf(j7f.referentialEqualityPolicy(), new b(bffVarRememberUpdatedState)), fq8Var))) { // from class: kp8.a
                @Override // defpackage.fyc, defpackage.qc8
                @k1b
                public Object get() {
                    return ((bff) this.receiver).getValue();
                }
            };
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        qc8 qc8Var = (qc8) objRememberedValue;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return qc8Var;
    }
}
