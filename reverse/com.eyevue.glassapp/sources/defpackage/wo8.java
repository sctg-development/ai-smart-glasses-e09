package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazySaveableStateHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolderKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,108:1\n77#2:109\n1223#3,6:110\n*S KotlinDebug\n*F\n+ 1 LazySaveableStateHolder.kt\nandroidx/compose/foundation/lazy/layout/LazySaveableStateHolderKt\n*L\n43#1:109\n46#1:110,6\n*E\n"})
public final class wo8 {

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ vo8 a;
        public final /* synthetic */ an6<a3e, jm2, Integer, u1h> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(vo8 vo8Var, an6<? super a3e, ? super jm2, ? super Integer, u1h> an6Var) {
            super(2);
            this.a = vo8Var;
            this.b = an6Var;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        @rk2
        public final void invoke(@k1b jm2 jm2Var, int i) {
            if ((i & 3) == 2 && jm2Var.getSkipping()) {
                jm2Var.skipToGroupEnd();
                return;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1863926504, i, -1, "androidx.compose.foundation.lazy.layout.LazySaveableStateHolderProvider.<anonymous> (LazySaveableStateHolder.kt:49)");
            }
            this.a.setWrappedHolder(c3e.rememberSaveableStateHolder(jm2Var, 0));
            this.b.invoke(this.a, jm2Var, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ an6<a3e, jm2, Integer, u1h> a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(an6<? super a3e, ? super jm2, ? super Integer, u1h> an6Var, int i) {
            super(2);
            this.a = an6Var;
            this.b = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            wo8.LazySaveableStateHolderProvider(this.a, jm2Var, oad.updateChangedFlags(this.b | 1));
        }
    }

    public static final class c extends ah8 implements dm6<vo8> {
        public final /* synthetic */ d3e a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(d3e d3eVar) {
            super(0);
            this.a = d3eVar;
        }

        @Override // defpackage.dm6
        @dza
        public final vo8 invoke() {
            return new vo8(this.a, pg9.emptyMap());
        }
    }

    @sk2(scheme = "[0[0]]")
    @rk2
    public static final void LazySaveableStateHolderProvider(@dza an6<? super a3e, ? super jm2, ? super Integer, u1h> an6Var, @k1b jm2 jm2Var, int i) {
        int i2;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(674185128);
        if ((i & 6) == 0) {
            i2 = (jm2VarStartRestartGroup.changedInstance(an6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(674185128, i2, -1, "androidx.compose.foundation.lazy.layout.LazySaveableStateHolderProvider (LazySaveableStateHolder.kt:41)");
            }
            d3e d3eVar = (d3e) jm2VarStartRestartGroup.consume(f3e.getLocalSaveableStateRegistry());
            Object[] objArr = {d3eVar};
            o3e<vo8, Map<String, List<Object>>> o3eVarSaver = vo8.d.saver(d3eVar);
            boolean zChangedInstance = jm2VarStartRestartGroup.changedInstance(d3eVar);
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new c(d3eVar);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            vo8 vo8Var = (vo8) egd.rememberSaveable(objArr, (o3e) o3eVarSaver, (String) null, (dm6) objRememberedValue, jm2VarStartRestartGroup, 0, 4);
            vn2.CompositionLocalProvider(f3e.getLocalSaveableStateRegistry().provides(vo8Var), wk2.rememberComposableLambda(1863926504, true, new a(vo8Var, an6Var), jm2VarStartRestartGroup, 54), jm2VarStartRestartGroup, yzc.i | 48);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(an6Var, i));
        }
    }
}
