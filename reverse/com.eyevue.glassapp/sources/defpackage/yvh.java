package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nWindowInsetsSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsSize.kt\nandroidx/compose/foundation/layout/WindowInsetsSizeKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,214:1\n135#2:215\n135#2:216\n135#2:217\n135#2:218\n*S KotlinDebug\n*F\n+ 1 WindowInsetsSize.kt\nandroidx/compose/foundation/layout/WindowInsetsSizeKt\n*L\n50#1:215\n75#1:216\n98#1:217\n117#1:218\n*E\n"})
public final class yvh {

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsSize.kt\nandroidx/compose/foundation/layout/WindowInsetsSizeKt\n*L\n1#1,178:1\n118#2,3:179\n*E\n"})
    public static final class a extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ ysh a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ysh yshVar) {
            super(1);
            this.a = yshVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("insetsBottomHeight");
            ms7Var.getProperties().set("insets", this.a);
        }
    }

    public static final class b extends ah8 implements wm6<ysh, cz3, Integer> {
        public static final b a = new b();

        public b() {
            super(2);
        }

        @Override // defpackage.wm6
        @dza
        public final Integer invoke(@dza ysh yshVar, @dza cz3 cz3Var) {
            return Integer.valueOf(yshVar.getBottom(cz3Var));
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsSize.kt\nandroidx/compose/foundation/layout/WindowInsetsSizeKt\n*L\n1#1,178:1\n76#2,3:179\n*E\n"})
    public static final class c extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ ysh a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ysh yshVar) {
            super(1);
            this.a = yshVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("insetsEndWidth");
            ms7Var.getProperties().set("insets", this.a);
        }
    }

    public static final class d extends ah8 implements an6<ysh, ti8, cz3, Integer> {
        public static final d a = new d();

        public d() {
            super(3);
        }

        @Override // defpackage.an6
        @dza
        public final Integer invoke(@dza ysh yshVar, @dza ti8 ti8Var, @dza cz3 cz3Var) {
            return Integer.valueOf(ti8Var == ti8.Rtl ? yshVar.getLeft(cz3Var, ti8Var) : yshVar.getRight(cz3Var, ti8Var));
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsSize.kt\nandroidx/compose/foundation/layout/WindowInsetsSizeKt\n*L\n1#1,178:1\n51#2,3:179\n*E\n"})
    public static final class e extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ ysh a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ysh yshVar) {
            super(1);
            this.a = yshVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("insetsStartWidth");
            ms7Var.getProperties().set("insets", this.a);
        }
    }

    public static final class f extends ah8 implements an6<ysh, ti8, cz3, Integer> {
        public static final f a = new f();

        public f() {
            super(3);
        }

        @Override // defpackage.an6
        @dza
        public final Integer invoke(@dza ysh yshVar, @dza ti8 ti8Var, @dza cz3 cz3Var) {
            return Integer.valueOf(ti8Var == ti8.Ltr ? yshVar.getLeft(cz3Var, ti8Var) : yshVar.getRight(cz3Var, ti8Var));
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 WindowInsetsSize.kt\nandroidx/compose/foundation/layout/WindowInsetsSizeKt\n*L\n1#1,178:1\n99#2,3:179\n*E\n"})
    public static final class g extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ ysh a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(ysh yshVar) {
            super(1);
            this.a = yshVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("insetsTopHeight");
            ms7Var.getProperties().set("insets", this.a);
        }
    }

    public static final class h extends ah8 implements wm6<ysh, cz3, Integer> {
        public static final h a = new h();

        public h() {
            super(2);
        }

        @Override // defpackage.wm6
        @dza
        public final Integer invoke(@dza ysh yshVar, @dza cz3 cz3Var) {
            return Integer.valueOf(yshVar.getTop(cz3Var));
        }
    }

    @dza
    @edf
    public static final androidx.compose.ui.e windowInsetsBottomHeight(@dza androidx.compose.ui.e eVar, @dza ysh yshVar) {
        return eVar.then(new xz3(yshVar, js7.isDebugInspectorInfoEnabled() ? new a(yshVar) : js7.getNoInspectorInfo(), b.a));
    }

    @dza
    @edf
    public static final androidx.compose.ui.e windowInsetsEndWidth(@dza androidx.compose.ui.e eVar, @dza ysh yshVar) {
        return eVar.then(new b04(yshVar, js7.isDebugInspectorInfoEnabled() ? new c(yshVar) : js7.getNoInspectorInfo(), d.a));
    }

    @dza
    @edf
    public static final androidx.compose.ui.e windowInsetsStartWidth(@dza androidx.compose.ui.e eVar, @dza ysh yshVar) {
        return eVar.then(new b04(yshVar, js7.isDebugInspectorInfoEnabled() ? new e(yshVar) : js7.getNoInspectorInfo(), f.a));
    }

    @dza
    @edf
    public static final androidx.compose.ui.e windowInsetsTopHeight(@dza androidx.compose.ui.e eVar, @dza ysh yshVar) {
        return eVar.then(new xz3(yshVar, js7.isDebugInspectorInfoEnabled() ? new g(yshVar) : js7.getNoInspectorInfo(), h.a));
    }
}
