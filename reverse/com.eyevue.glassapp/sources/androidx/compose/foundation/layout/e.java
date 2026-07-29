package androidx.compose.foundation.layout;

import defpackage.ah8;
import defpackage.ddf;
import defpackage.dza;
import defpackage.edf;
import defpackage.gm6;
import defpackage.js7;
import defpackage.ms7;
import defpackage.om;
import defpackage.p9f;
import defpackage.u1h;
import defpackage.za1;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxScopeInstance\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,339:1\n135#2:340\n135#2:341\n*S KotlinDebug\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxScopeInstance\n*L\n280#1:340\n291#1:341\n*E\n"})
public final class e implements za1 {

    @dza
    public static final e a = new e();
    public static final int b = 0;

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxScopeInstance\n*L\n1#1,178:1\n281#2,3:179\n*E\n"})
    public static final class a extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ om a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(om omVar) {
            super(1);
            this.a = omVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("align");
            ms7Var.setValue(this.a);
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxScopeInstance\n*L\n1#1,178:1\n292#2,2:179\n*E\n"})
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
            ms7Var.setName("matchParentSize");
        }
    }

    private e() {
    }

    @Override // defpackage.za1
    @dza
    @edf
    public androidx.compose.ui.e align(@dza androidx.compose.ui.e eVar, @dza om omVar) {
        return eVar.then(new BoxChildDataElement(omVar, false, js7.isDebugInspectorInfoEnabled() ? new a(omVar) : js7.getNoInspectorInfo()));
    }

    @Override // defpackage.za1
    @dza
    @edf
    public androidx.compose.ui.e matchParentSize(@dza androidx.compose.ui.e eVar) {
        return eVar.then(new BoxChildDataElement(om.a.getCenter(), true, js7.isDebugInspectorInfoEnabled() ? new b() : js7.getNoInspectorInfo()));
    }
}
