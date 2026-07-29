package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,143:1\n77#2:144\n*S KotlinDebug\n*F\n+ 1 SaveableStateHolder.kt\nandroidx/compose/runtime/saveable/SaveableStateHolderKt\n*L\n66#1:144\n*E\n"})
public final class c3e {

    public static final class a extends ah8 implements dm6<b3e> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final b3e invoke() {
            return new b3e(null, 1, null);
        }
    }

    @dza
    @rk2
    public static final a3e rememberSaveableStateHolder(@k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(15454635, i, -1, "androidx.compose.runtime.saveable.rememberSaveableStateHolder (SaveableStateHolder.kt:60)");
        }
        jm2Var.startReplaceGroup(-796080049);
        b3e b3eVar = (b3e) egd.rememberSaveable(new Object[0], (o3e) b3e.d.getSaver(), (String) null, (dm6) a.a, jm2Var, gu1.l, 4);
        b3eVar.setParentSaveableStateRegistry((d3e) jm2Var.consume(f3e.getLocalSaveableStateRegistry()));
        jm2Var.endReplaceGroup();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return b3eVar;
    }
}
