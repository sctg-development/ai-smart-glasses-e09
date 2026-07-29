package androidx.compose.foundation;

import defpackage.ah8;
import defpackage.dza;
import defpackage.e92;
import defpackage.edf;
import defpackage.gm6;
import defpackage.it5;
import defpackage.js7;
import defpackage.lpe;
import defpackage.ms7;
import defpackage.p9f;
import defpackage.qc1;
import defpackage.u1h;
import defpackage.zcd;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nBackground.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Background.kt\nandroidx/compose/foundation/BackgroundKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,205:1\n135#2:206\n135#2:207\n*S KotlinDebug\n*F\n+ 1 Background.kt\nandroidx/compose/foundation/BackgroundKt\n*L\n58#1:206\n89#1:207\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: androidx.compose.foundation.a$a, reason: collision with other inner class name */
    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Background.kt\nandroidx/compose/foundation/BackgroundKt\n*L\n1#1,178:1\n90#2,5:179\n*E\n"})
    public static final class C0037a extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ float a;
        public final /* synthetic */ qc1 b;
        public final /* synthetic */ lpe c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0037a(float f, qc1 qc1Var, lpe lpeVar) {
            super(1);
            this.a = f;
            this.b = qc1Var;
            this.c = lpeVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("background");
            ms7Var.getProperties().set("alpha", Float.valueOf(this.a));
            ms7Var.getProperties().set("brush", this.b);
            ms7Var.getProperties().set("shape", this.c);
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Background.kt\nandroidx/compose/foundation/BackgroundKt\n*L\n1#1,178:1\n59#2,5:179\n*E\n"})
    public static final class b extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ long a;
        public final /* synthetic */ lpe b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, lpe lpeVar) {
            super(1);
            this.a = j;
            this.b = lpeVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("background");
            ms7Var.setValue(e92.m1574boximpl(this.a));
            ms7Var.getProperties().set("color", e92.m1574boximpl(this.a));
            ms7Var.getProperties().set("shape", this.b);
        }
    }

    @dza
    @edf
    public static final androidx.compose.ui.e background(@dza androidx.compose.ui.e eVar, @dza qc1 qc1Var, @dza lpe lpeVar, @it5(from = 0.0d, to = 1.0d) float f) {
        return eVar.then(new BackgroundElement(0L, qc1Var, f, lpeVar, js7.isDebugInspectorInfoEnabled() ? new C0037a(f, qc1Var, lpeVar) : js7.getNoInspectorInfo(), 1, null));
    }

    public static /* synthetic */ androidx.compose.ui.e background$default(androidx.compose.ui.e eVar, qc1 qc1Var, lpe lpeVar, float f, int i, Object obj) {
        if ((i & 2) != 0) {
            lpeVar = zcd.getRectangleShape();
        }
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        return background(eVar, qc1Var, lpeVar, f);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: background-bw27NRU, reason: not valid java name */
    public static final androidx.compose.ui.e m250backgroundbw27NRU(@dza androidx.compose.ui.e eVar, long j, @dza lpe lpeVar) {
        return eVar.then(new BackgroundElement(j, null, 1.0f, lpeVar, js7.isDebugInspectorInfoEnabled() ? new b(j, lpeVar) : js7.getNoInspectorInfo(), 2, null));
    }

    /* JADX INFO: renamed from: background-bw27NRU$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m251backgroundbw27NRU$default(androidx.compose.ui.e eVar, long j, lpe lpeVar, int i, Object obj) {
        if ((i & 2) != 0) {
            lpeVar = zcd.getRectangleShape();
        }
        return m250backgroundbw27NRU(eVar, j, lpeVar);
    }
}
