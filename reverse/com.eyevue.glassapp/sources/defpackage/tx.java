package defpackage;

import androidx.compose.animation.f;
import androidx.compose.animation.g;
import androidx.compose.animation.h;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAnimatedVisibility.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityScope\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,885:1\n135#2:886\n*S KotlinDebug\n*F\n+ 1 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityScope\n*L\n662#1:886\n*E\n"})
public interface tx {

    public static final class a {
        @dza
        @Deprecated
        public static e animateEnterExit(@dza tx txVar, @dza e eVar, @dza g gVar, @dza h hVar, @dza String str) {
            return tx.super.animateEnterExit(eVar, gVar, hVar, str);
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 AnimatedVisibility.kt\nandroidx/compose/animation/AnimatedVisibilityScope\n*L\n1#1,178:1\n663#2,5:179\n*E\n"})
    public static final class b extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ g a;
        public final /* synthetic */ h b;
        public final /* synthetic */ String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(g gVar, h hVar, String str) {
            super(1);
            this.a = gVar;
            this.b = hVar;
            this.c = str;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("animateEnterExit");
            ms7Var.getProperties().set("enter", this.a);
            ms7Var.getProperties().set("exit", this.b);
            ms7Var.getProperties().set("label", this.c);
        }
    }

    public static final class c extends ah8 implements an6<e, jm2, Integer, e> {
        public final /* synthetic */ g b;
        public final /* synthetic */ h c;
        public final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(g gVar, h hVar, String str) {
            super(3);
            this.b = gVar;
            this.c = hVar;
            this.d = str;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ e invoke(e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final e invoke(@dza e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(1840112047);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1840112047, i, -1, "androidx.compose.animation.AnimatedVisibilityScope.animateEnterExit.<anonymous> (AnimatedVisibility.kt:668)");
            }
            e eVarThen = eVar.then(f.createModifier(tx.this.getTransition(), this.b, this.c, null, this.d, jm2Var, 0, 4));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarThen;
        }
    }

    static /* synthetic */ e animateEnterExit$default(tx txVar, e eVar, g gVar, h hVar, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateEnterExit");
        }
        if ((i & 1) != 0) {
            gVar = f.fadeIn$default(null, 0.0f, 3, null);
        }
        if ((i & 2) != 0) {
            hVar = f.fadeOut$default(null, 0.0f, 3, null);
        }
        if ((i & 4) != 0) {
            str = "animateEnterExit";
        }
        return txVar.animateEnterExit(eVar, gVar, hVar, str);
    }

    @dza
    default e animateEnterExit(@dza e eVar, @dza g gVar, @dza h hVar, @dza String str) {
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new b(gVar, hVar, str) : js7.getNoInspectorInfo(), new c(gVar, hVar, str));
    }

    @dza
    hog<yu4> getTransition();
}
