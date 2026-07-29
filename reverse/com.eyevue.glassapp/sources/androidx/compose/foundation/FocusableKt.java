package androidx.compose.foundation;

import defpackage.ah8;
import defpackage.dza;
import defpackage.edf;
import defpackage.gha;
import defpackage.gm6;
import defpackage.gs7;
import defpackage.js7;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.p9f;
import defpackage.u1h;
import defpackage.voa;
import defpackage.zb6;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nFocusable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Focusable.kt\nandroidx/compose/foundation/FocusableKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,355:1\n135#2:356\n*S KotlinDebug\n*F\n+ 1 Focusable.kt\nandroidx/compose/foundation/FocusableKt\n*L\n111#1:356\n*E\n"})
public final class FocusableKt {

    @dza
    public static final gs7 a;

    @dza
    public static final FocusableKt$FocusableInNonTouchModeElement$1 b;

    public static final class a extends ah8 implements gm6<androidx.compose.ui.focus.i, u1h> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.ui.focus.i iVar) {
            invoke2(iVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza androidx.compose.ui.focus.i iVar) {
            iVar.setCanFocus(false);
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Focusable.kt\nandroidx/compose/foundation/FocusableKt\n*L\n1#1,178:1\n111#2:179\n*E\n"})
    public static final class b extends ah8 implements gm6<ms7, u1h> {
        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("focusGroup");
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1] */
    static {
        a = new gs7(js7.isDebugInspectorInfoEnabled() ? new b() : js7.getNoInspectorInfo());
        b = new gha<zb6>() { // from class: androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1
            @Override // defpackage.gha
            public boolean equals(@k1b Object obj) {
                return this == obj;
            }

            @Override // defpackage.gha
            public int hashCode() {
                return System.identityHashCode(this);
            }

            @Override // defpackage.gha
            public void inspectableProperties(@dza ms7 ms7Var) {
                ms7Var.setName("focusableInNonTouchMode");
            }

            @Override // defpackage.gha
            @dza
            public zb6 create() {
                return new zb6();
            }

            @Override // defpackage.gha
            public void update(@dza zb6 zb6Var) {
            }
        };
    }

    @dza
    @edf
    public static final androidx.compose.ui.e focusGroup(@dza androidx.compose.ui.e eVar) {
        return androidx.compose.ui.focus.g.focusTarget(androidx.compose.ui.focus.k.focusProperties(eVar.then(a), a.a));
    }

    @dza
    @edf
    public static final androidx.compose.ui.e focusable(@dza androidx.compose.ui.e eVar, boolean z, @k1b voa voaVar) {
        return eVar.then(z ? new FocusableElement(voaVar) : androidx.compose.ui.e.m0);
    }

    public static /* synthetic */ androidx.compose.ui.e focusable$default(androidx.compose.ui.e eVar, boolean z, voa voaVar, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            voaVar = null;
        }
        return focusable(eVar, z, voaVar);
    }

    @dza
    public static final androidx.compose.ui.e focusableInNonTouchMode(@dza androidx.compose.ui.e eVar, boolean z, @k1b voa voaVar) {
        return focusable(eVar.then(z ? b : androidx.compose.ui.e.m0), z, voaVar);
    }
}
