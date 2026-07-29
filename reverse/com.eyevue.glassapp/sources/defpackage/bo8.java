package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyListItemProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListItemProvider.kt\nandroidx/compose/foundation/lazy/LazyListItemProviderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,106:1\n1223#2,6:107\n*S KotlinDebug\n*F\n+ 1 LazyListItemProvider.kt\nandroidx/compose/foundation/lazy/LazyListItemProviderKt\n*L\n46#1:107,6\n*E\n"})
public final class bo8 {

    public static final class b extends ah8 implements dm6<xn8> {
        public final /* synthetic */ bff<gm6<mo8, u1h>> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(bff<? extends gm6<? super mo8, u1h>> bffVar) {
            super(0);
            this.a = bffVar;
        }

        @Override // defpackage.dm6
        @dza
        public final xn8 invoke() {
            return new xn8(this.a.getValue());
        }
    }

    public static final class c extends ah8 implements dm6<ao8> {
        public final /* synthetic */ bff<xn8> a;
        public final /* synthetic */ ro8 b;
        public final /* synthetic */ androidx.compose.foundation.lazy.a c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(bff<xn8> bffVar, ro8 ro8Var, androidx.compose.foundation.lazy.a aVar) {
            super(0);
            this.a = bffVar;
            this.b = ro8Var;
            this.c = aVar;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final ao8 invoke() {
            xn8 value = this.a.getValue();
            return new ao8(this.b, value, this.c, new hta(this.b.getNearestRange$foundation_release(), value));
        }
    }

    @dza
    @rk2
    public static final dm6<zn8> rememberLazyListItemProviderLambda(@dza ro8 ro8Var, @dza gm6<? super mo8, u1h> gm6Var, @k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-343736148, i, -1, "androidx.compose.foundation.lazy.rememberLazyListItemProviderLambda (LazyListItemProvider.kt:43)");
        }
        bff bffVarRememberUpdatedState = j7f.rememberUpdatedState(gm6Var, jm2Var, (i >> 3) & 14);
        boolean z = (((i & 14) ^ 6) > 4 && jm2Var.changed(ro8Var)) || (i & 6) == 4;
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new fyc(j7f.derivedStateOf(j7f.referentialEqualityPolicy(), new c(j7f.derivedStateOf(j7f.referentialEqualityPolicy(), new b(bffVarRememberUpdatedState)), ro8Var, new androidx.compose.foundation.lazy.a()))) { // from class: bo8.a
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
