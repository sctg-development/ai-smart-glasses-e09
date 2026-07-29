package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyGridItemProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridItemProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridItemProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,101:1\n1223#2,6:102\n*S KotlinDebug\n*F\n+ 1 LazyGridItemProvider.kt\nandroidx/compose/foundation/lazy/grid/LazyGridItemProviderKt\n*L\n43#1:102,6\n*E\n"})
public final class fl8 {

    public static final class b extends ah8 implements dm6<bl8> {
        public final /* synthetic */ bff<gm6<vl8, u1h>> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(bff<? extends gm6<? super vl8, u1h>> bffVar) {
            super(0);
            this.a = bffVar;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final bl8 invoke() {
            return new bl8(this.a.getValue());
        }
    }

    public static final class c extends ah8 implements dm6<el8> {
        public final /* synthetic */ bff<bl8> a;
        public final /* synthetic */ fm8 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(bff<bl8> bffVar, fm8 fm8Var) {
            super(0);
            this.a = bffVar;
            this.b = fm8Var;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final el8 invoke() {
            bl8 value = this.a.getValue();
            return new el8(this.b, value, new hta(this.b.getNearestRange$foundation_release(), value));
        }
    }

    @dza
    @rk2
    @u55
    public static final dm6<dl8> rememberLazyGridItemProviderLambda(@dza fm8 fm8Var, @dza gm6<? super vl8, u1h> gm6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1898306282, i, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridItemProviderLambda (LazyGridItemProvider.kt:40)");
        }
        bff bffVarRememberUpdatedState = j7f.rememberUpdatedState(gm6Var, jm2Var, (i >> 3) & 14);
        boolean z = (((i & 14) ^ 6) > 4 && jm2Var.changed(fm8Var)) || (i & 6) == 4;
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new fyc(j7f.derivedStateOf(j7f.referentialEqualityPolicy(), new c(j7f.derivedStateOf(j7f.referentialEqualityPolicy(), new b(bffVarRememberUpdatedState)), fm8Var))) { // from class: fl8.a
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
