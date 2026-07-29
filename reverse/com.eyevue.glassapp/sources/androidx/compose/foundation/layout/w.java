package androidx.compose.foundation.layout;

import com.arthenica.ffmpegkit.StreamInformation;
import defpackage.ah8;
import defpackage.dza;
import defpackage.edf;
import defpackage.gm6;
import defpackage.js7;
import defpackage.ms7;
import defpackage.p08;
import defpackage.p9f;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nIntrinsic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Intrinsic.kt\nandroidx/compose/foundation/layout/IntrinsicKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,285:1\n135#2:286\n135#2:287\n135#2:288\n135#2:289\n*S KotlinDebug\n*F\n+ 1 Intrinsic.kt\nandroidx/compose/foundation/layout/IntrinsicKt\n*L\n52#1:286\n76#1:287\n98#1:288\n120#1:289\n*E\n"})
public final class w {

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Intrinsic.kt\nandroidx/compose/foundation/layout/IntrinsicKt\n*L\n1#1,178:1\n77#2,3:179\n*E\n"})
    public static final class a extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ p08 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(p08 p08Var) {
            super(1);
            this.a = p08Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName(StreamInformation.KEY_HEIGHT);
            ms7Var.getProperties().set("intrinsicSize", this.a);
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Intrinsic.kt\nandroidx/compose/foundation/layout/IntrinsicKt\n*L\n1#1,178:1\n121#2,3:179\n*E\n"})
    public static final class b extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ p08 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(p08 p08Var) {
            super(1);
            this.a = p08Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("requiredHeight");
            ms7Var.getProperties().set("intrinsicSize", this.a);
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Intrinsic.kt\nandroidx/compose/foundation/layout/IntrinsicKt\n*L\n1#1,178:1\n99#2,3:179\n*E\n"})
    public static final class c extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ p08 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p08 p08Var) {
            super(1);
            this.a = p08Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("requiredWidth");
            ms7Var.getProperties().set("intrinsicSize", this.a);
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Intrinsic.kt\nandroidx/compose/foundation/layout/IntrinsicKt\n*L\n1#1,178:1\n53#2,3:179\n*E\n"})
    public static final class d extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ p08 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p08 p08Var) {
            super(1);
            this.a = p08Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName(StreamInformation.KEY_WIDTH);
            ms7Var.getProperties().set("intrinsicSize", this.a);
        }
    }

    @dza
    @edf
    public static final androidx.compose.ui.e height(@dza androidx.compose.ui.e eVar, @dza p08 p08Var) {
        return eVar.then(new IntrinsicHeightElement(p08Var, true, js7.isDebugInspectorInfoEnabled() ? new a(p08Var) : js7.getNoInspectorInfo()));
    }

    @dza
    @edf
    public static final androidx.compose.ui.e requiredHeight(@dza androidx.compose.ui.e eVar, @dza p08 p08Var) {
        return eVar.then(new IntrinsicHeightElement(p08Var, false, js7.isDebugInspectorInfoEnabled() ? new b(p08Var) : js7.getNoInspectorInfo()));
    }

    @dza
    @edf
    public static final androidx.compose.ui.e requiredWidth(@dza androidx.compose.ui.e eVar, @dza p08 p08Var) {
        return eVar.then(new IntrinsicWidthElement(p08Var, false, js7.isDebugInspectorInfoEnabled() ? new c(p08Var) : js7.getNoInspectorInfo()));
    }

    @dza
    @edf
    public static final androidx.compose.ui.e width(@dza androidx.compose.ui.e eVar, @dza p08 p08Var) {
        return eVar.then(new IntrinsicWidthElement(p08Var, true, js7.isDebugInspectorInfoEnabled() ? new d(p08Var) : js7.getNoInspectorInfo()));
    }
}
