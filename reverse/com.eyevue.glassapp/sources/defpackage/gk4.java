package defpackage;

import androidx.lifecycle.j;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nDropUnlessLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DropUnlessLifecycle.kt\nandroidx/lifecycle/compose/DropUnlessLifecycleKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,108:1\n74#2:109\n74#2:116\n74#2:117\n1116#3,6:110\n*S KotlinDebug\n*F\n+ 1 DropUnlessLifecycle.kt\nandroidx/lifecycle/compose/DropUnlessLifecycleKt\n*L\n49#1:109\n81#1:116\n105#1:117\n57#1:110,6\n*E\n"})
public final class gk4 {

    public static final class a extends ah8 implements dm6<u1h> {
        public final /* synthetic */ js8 a;
        public final /* synthetic */ j.b b;
        public final /* synthetic */ dm6<u1h> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(js8 js8Var, j.b bVar, dm6<u1h> dm6Var) {
            super(0);
            this.a = js8Var;
            this.b = bVar;
            this.c = dm6Var;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.a.getLifecycle().getCurrentState().isAtLeast(this.b)) {
                this.c.invoke();
            }
        }
    }

    @vv1
    @dza
    @rk2
    public static final dm6<u1h> dropUnlessResumed(@k1b js8 js8Var, @dza dm6<u1h> dm6Var, @k1b jm2 jm2Var, int i, int i2) {
        jm2Var.startReplaceableGroup(1331131589);
        if ((i2 & 1) != 0) {
            js8Var = (js8) jm2Var.consume(g09.getLocalLifecycleOwner());
        }
        js8 js8Var2 = js8Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1331131589, i, -1, "androidx.lifecycle.compose.dropUnlessResumed (DropUnlessLifecycle.kt:106)");
        }
        int i3 = i << 3;
        dm6<u1h> dm6VarDropUnlessStateIsAtLeast = dropUnlessStateIsAtLeast(j.b.RESUMED, js8Var2, dm6Var, jm2Var, (i3 & 112) | 6 | (i3 & androidx.mediarouter.media.j.b), 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        jm2Var.endReplaceableGroup();
        return dm6VarDropUnlessStateIsAtLeast;
    }

    @vv1
    @dza
    @rk2
    public static final dm6<u1h> dropUnlessStarted(@k1b js8 js8Var, @dza dm6<u1h> dm6Var, @k1b jm2 jm2Var, int i, int i2) {
        jm2Var.startReplaceableGroup(1207869935);
        if ((i2 & 1) != 0) {
            js8Var = (js8) jm2Var.consume(g09.getLocalLifecycleOwner());
        }
        js8 js8Var2 = js8Var;
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(1207869935, i, -1, "androidx.lifecycle.compose.dropUnlessStarted (DropUnlessLifecycle.kt:82)");
        }
        int i3 = i << 3;
        dm6<u1h> dm6VarDropUnlessStateIsAtLeast = dropUnlessStateIsAtLeast(j.b.STARTED, js8Var2, dm6Var, jm2Var, (i3 & 112) | 6 | (i3 & androidx.mediarouter.media.j.b), 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        jm2Var.endReplaceableGroup();
        return dm6VarDropUnlessStateIsAtLeast;
    }

    @vv1
    @rk2
    private static final dm6<u1h> dropUnlessStateIsAtLeast(j.b bVar, js8 js8Var, dm6<u1h> dm6Var, jm2 jm2Var, int i, int i2) {
        jm2Var.startReplaceableGroup(-2057956404);
        if ((i2 & 2) != 0) {
            js8Var = (js8) jm2Var.consume(g09.getLocalLifecycleOwner());
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-2057956404, i, -1, "androidx.lifecycle.compose.dropUnlessStateIsAtLeast (DropUnlessLifecycle.kt:50)");
        }
        if (bVar == j.b.DESTROYED) {
            throw new IllegalArgumentException("Target state is not allowed to be `Lifecycle.State.DESTROYED` because Compose disposes of the composition before `Lifecycle.Event.ON_DESTROY` observers are invoked.");
        }
        jm2Var.startReplaceableGroup(565432844);
        boolean zChangedInstance = jm2Var.changedInstance(js8Var) | ((((i & 14) ^ 6) > 4 && jm2Var.changed(bVar)) || (i & 6) == 4) | ((((i & androidx.mediarouter.media.j.b) ^ 384) > 256 && jm2Var.changed(dm6Var)) || (i & 384) == 256);
        Object objRememberedValue = jm2Var.rememberedValue();
        if (zChangedInstance || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new a(js8Var, bVar, dm6Var);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        dm6<u1h> dm6Var2 = (dm6) objRememberedValue;
        jm2Var.endReplaceableGroup();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        jm2Var.endReplaceableGroup();
        return dm6Var2;
    }
}
