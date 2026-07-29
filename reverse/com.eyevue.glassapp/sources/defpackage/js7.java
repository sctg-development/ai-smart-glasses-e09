package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class js7 {

    @dza
    public static final gm6<ms7, u1h> a = a.a;
    public static boolean b;

    public static final class a extends ah8 implements gm6<ms7, u1h> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n*L\n1#1,178:1\n*E\n"})
    public static final class b extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ gm6<ms7, u1h> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(gm6<? super ms7, u1h> gm6Var) {
            super(1);
            this.a = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            this.a.invoke(ms7Var);
        }
    }

    @dza
    public static final gm6<ms7, u1h> debugInspectorInfo(@dza gm6<? super ms7, u1h> gm6Var) {
        return isDebugInspectorInfoEnabled() ? new b(gm6Var) : getNoInspectorInfo();
    }

    @dza
    public static final gm6<ms7, u1h> getNoInspectorInfo() {
        return a;
    }

    @qz3(level = uz3.WARNING, message = "This API will create more invalidations of your modifier than necessary, so it's use is discouraged. Implementing the inspectableProperties method on ModifierNodeElement is the recommended zero-cost alternative to exposing properties on a Modifier to tooling.")
    @dza
    public static final e inspectable(@dza e eVar, @dza gm6<? super ms7, u1h> gm6Var, @dza gm6<? super e, ? extends e> gm6Var2) {
        return inspectableWrapper(eVar, gm6Var, gm6Var2.invoke(e.m0));
    }

    @dza
    @o1d
    public static final e inspectableWrapper(@dza e eVar, @dza gm6<? super ms7, u1h> gm6Var, @dza e eVar2) {
        gs7 gs7Var = new gs7(gm6Var);
        return eVar.then(gs7Var).then(eVar2).then(gs7Var.getEnd());
    }

    public static final boolean isDebugInspectorInfoEnabled() {
        return b;
    }

    public static final void setDebugInspectorInfoEnabled(boolean z) {
        b = z;
    }
}
