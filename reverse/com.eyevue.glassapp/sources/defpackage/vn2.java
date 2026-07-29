package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nCompositionLocal.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocalKt\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,424:1\n125#2:425\n152#2,3:426\n37#3,2:429\n*S KotlinDebug\n*F\n+ 1 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocalKt\n*L\n420#1:425\n420#1:426,3\n420#1:429,2\n*E\n"})
public final class vn2 {

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ yzc<?>[] a;
        public final /* synthetic */ wm6<jm2, Integer, u1h> b;
        public final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(yzc<?>[] yzcVarArr, wm6<? super jm2, ? super Integer, u1h> wm6Var, int i) {
            super(2);
            this.a = yzcVarArr;
            this.b = wm6Var;
            this.c = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            yzc<?>[] yzcVarArr = this.a;
            vn2.CompositionLocalProvider((yzc<?>[]) Arrays.copyOf(yzcVarArr, yzcVarArr.length), this.b, jm2Var, oad.updateChangedFlags(this.c | 1));
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ yzc<?> a;
        public final /* synthetic */ wm6<jm2, Integer, u1h> b;
        public final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(yzc<?> yzcVar, wm6<? super jm2, ? super Integer, u1h> wm6Var, int i) {
            super(2);
            this.a = yzcVar;
            this.b = wm6Var;
            this.c = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            vn2.CompositionLocalProvider(this.a, this.b, jm2Var, oad.updateChangedFlags(this.c | 1));
        }
    }

    public static final class c extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ un2 a;
        public final /* synthetic */ wm6<jm2, Integer, u1h> b;
        public final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(un2 un2Var, wm6<? super jm2, ? super Integer, u1h> wm6Var, int i) {
            super(2);
            this.a = un2Var;
            this.b = wm6Var;
            this.c = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            vn2.CompositionLocalProvider(this.a, this.b, jm2Var, oad.updateChangedFlags(this.c | 1));
        }
    }

    @sk2(scheme = "[0[0]]")
    @rk2
    public static final void CompositionLocalProvider(@dza yzc<?>[] yzcVarArr, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b jm2 jm2Var, int i) {
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-1390796515);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1390796515, i, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:377)");
        }
        jm2VarStartRestartGroup.startProviders(yzcVarArr);
        wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i >> 3) & 14));
        jm2VarStartRestartGroup.endProviders();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a(yzcVarArr, wm6Var, i));
        }
    }

    @dza
    public static final <T> uzc<T> compositionLocalOf(@dza h7f<T> h7fVar, @dza dm6<? extends T> dm6Var) {
        return new vm4(h7fVar, dm6Var);
    }

    public static /* synthetic */ uzc compositionLocalOf$default(h7f h7fVar, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            h7fVar = j7f.structuralEqualityPolicy();
        }
        return compositionLocalOf(h7fVar, dm6Var);
    }

    @dza
    public static final <T> uzc<T> compositionLocalWithComputedDefaultOf(@dza gm6<? super rn2, ? extends T> gm6Var) {
        return new zo2(gm6Var);
    }

    @dza
    public static final <T> uzc<T> staticCompositionLocalOf(@dza dm6<? extends T> dm6Var) {
        return new rgf(dm6Var);
    }

    @sk2(scheme = "[0[0]]")
    @rk2
    public static final void CompositionLocalProvider(@dza yzc<?> yzcVar, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b jm2 jm2Var, int i) {
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-1350970552);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1350970552, i, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:398)");
        }
        jm2VarStartRestartGroup.startProvider(yzcVar);
        wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i >> 3) & 14));
        jm2VarStartRestartGroup.endProvider();
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(yzcVar, wm6Var, i));
        }
    }

    @sk2(scheme = "[0[0]]")
    @rk2
    public static final void CompositionLocalProvider(@dza un2 un2Var, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b jm2 jm2Var, int i) {
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(1853897736);
        int i2 = (i & 6) == 0 ? (jm2VarStartRestartGroup.changed(un2Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= jm2VarStartRestartGroup.changedInstance(wm6Var) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1853897736, i2, -1, "androidx.compose.runtime.CompositionLocalProvider (CompositionLocal.kt:417)");
            }
            r9c compositionLocals$runtime_release = un2Var.getCompositionLocals$runtime_release();
            ArrayList arrayList = new ArrayList(compositionLocals$runtime_release.size());
            for (Map.Entry<qn2<Object>, pah<Object>> entry : compositionLocals$runtime_release.entrySet()) {
                arrayList.add(entry.getValue().toProvided(entry.getKey()));
            }
            yzc[] yzcVarArr = (yzc[]) arrayList.toArray(new yzc[0]);
            CompositionLocalProvider((yzc<?>[]) Arrays.copyOf(yzcVarArr, yzcVarArr.length), wm6Var, jm2VarStartRestartGroup, i2 & 112);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new c(un2Var, wm6Var, i));
        }
    }
}
