package androidx.compose.foundation.layout;

import defpackage.ah8;
import defpackage.dza;
import defpackage.edf;
import defpackage.gm6;
import defpackage.it5;
import defpackage.js7;
import defpackage.ms7;
import defpackage.p9f;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAspectRatio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AspectRatio.kt\nandroidx/compose/foundation/layout/AspectRatioKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,236:1\n135#2:237\n*S KotlinDebug\n*F\n+ 1 AspectRatio.kt\nandroidx/compose/foundation/layout/AspectRatioKt\n*L\n63#1:237\n*E\n"})
public final class d {

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 AspectRatio.kt\nandroidx/compose/foundation/layout/AspectRatioKt\n*L\n1#1,178:1\n64#2,4:179\n*E\n"})
    public static final class a extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ float a;
        public final /* synthetic */ boolean b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f, boolean z) {
            super(1);
            this.a = f;
            this.b = z;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("aspectRatio");
            ms7Var.getProperties().set(androidx.constraintlayout.widget.d.U1, Float.valueOf(this.a));
            ms7Var.getProperties().set("matchHeightConstraintsFirst", Boolean.valueOf(this.b));
        }
    }

    @dza
    @edf
    public static final androidx.compose.ui.e aspectRatio(@dza androidx.compose.ui.e eVar, @it5(from = 0.0d, fromInclusive = false) float f, boolean z) {
        return eVar.then(new AspectRatioElement(f, z, js7.isDebugInspectorInfoEnabled() ? new a(f, z) : js7.getNoInspectorInfo()));
    }

    public static /* synthetic */ androidx.compose.ui.e aspectRatio$default(androidx.compose.ui.e eVar, float f, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return aspectRatio(eVar, f, z);
    }
}
