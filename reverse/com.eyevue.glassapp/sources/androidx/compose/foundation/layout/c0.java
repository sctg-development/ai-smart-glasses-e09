package androidx.compose.foundation.layout;

import com.arthenica.ffmpegkit.MediaInformation;
import com.arthenica.ffmpegkit.StreamInformation;
import defpackage.ah8;
import defpackage.dg4;
import defpackage.dza;
import defpackage.edf;
import defpackage.gm6;
import defpackage.it5;
import defpackage.js7;
import defpackage.ms7;
import defpackage.om;
import defpackage.p9f;
import defpackage.t08;
import defpackage.u1h;
import defpackage.yf4;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,1112:1\n135#2:1113\n135#2:1114\n135#2:1115\n135#2:1116\n135#2:1117\n135#2:1118\n135#2:1119\n135#2:1120\n135#2:1121\n135#2:1122\n135#2:1123\n135#2:1124\n135#2:1125\n135#2:1126\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n61#1:1113\n85#1:1114\n111#1:1115\n138#1:1116\n176#1:1117\n199#1:1118\n226#1:1119\n257#1:1120\n285#1:1121\n315#1:1122\n342#1:1123\n381#1:1124\n405#1:1125\n434#1:1126\n*E\n"})
public final class c0 {

    @dza
    public static final FillElement a;

    @dza
    public static final FillElement b;

    @dza
    public static final FillElement c;

    @dza
    public static final WrapContentElement d;

    @dza
    public static final WrapContentElement e;

    @dza
    public static final WrapContentElement f;

    @dza
    public static final WrapContentElement g;

    @dza
    public static final WrapContentElement h;

    @dza
    public static final WrapContentElement i;

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,178:1\n86#2,3:179\n*E\n"})
    public static final class a extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ float a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f) {
            super(1);
            this.a = f;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName(StreamInformation.KEY_HEIGHT);
            ms7Var.setValue(yf4.m5424boximpl(this.a));
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,178:1\n200#2,4:179\n*E\n"})
    public static final class b extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f, float f2) {
            super(1);
            this.a = f;
            this.b = f2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("heightIn");
            ms7Var.getProperties().set("min", yf4.m5424boximpl(this.a));
            ms7Var.getProperties().set("max", yf4.m5424boximpl(this.b));
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,178:1\n286#2,3:179\n*E\n"})
    public static final class c extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ float a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f) {
            super(1);
            this.a = f;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("requiredHeight");
            ms7Var.setValue(yf4.m5424boximpl(this.a));
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,178:1\n406#2,4:179\n*E\n"})
    public static final class d extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(float f, float f2) {
            super(1);
            this.a = f;
            this.b = f2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("requiredHeightIn");
            ms7Var.getProperties().set("min", yf4.m5424boximpl(this.a));
            ms7Var.getProperties().set("max", yf4.m5424boximpl(this.b));
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,178:1\n316#2,3:179\n*E\n"})
    public static final class e extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ float a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(float f) {
            super(1);
            this.a = f;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("requiredSize");
            ms7Var.setValue(yf4.m5424boximpl(this.a));
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,178:1\n343#2,4:179\n*E\n"})
    public static final class f extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(float f, float f2) {
            super(1);
            this.a = f;
            this.b = f2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("requiredSize");
            ms7Var.getProperties().set(StreamInformation.KEY_WIDTH, yf4.m5424boximpl(this.a));
            ms7Var.getProperties().set(StreamInformation.KEY_HEIGHT, yf4.m5424boximpl(this.b));
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,178:1\n435#2,6:179\n*E\n"})
    public static final class g extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(float f, float f2, float f3, float f4) {
            super(1);
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("requiredSizeIn");
            ms7Var.getProperties().set("minWidth", yf4.m5424boximpl(this.a));
            ms7Var.getProperties().set("minHeight", yf4.m5424boximpl(this.b));
            ms7Var.getProperties().set("maxWidth", yf4.m5424boximpl(this.c));
            ms7Var.getProperties().set("maxHeight", yf4.m5424boximpl(this.d));
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,178:1\n258#2,3:179\n*E\n"})
    public static final class h extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ float a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(float f) {
            super(1);
            this.a = f;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("requiredWidth");
            ms7Var.setValue(yf4.m5424boximpl(this.a));
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,178:1\n382#2,4:179\n*E\n"})
    public static final class i extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(float f, float f2) {
            super(1);
            this.a = f;
            this.b = f2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("requiredWidthIn");
            ms7Var.getProperties().set("min", yf4.m5424boximpl(this.a));
            ms7Var.getProperties().set("max", yf4.m5424boximpl(this.b));
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,178:1\n112#2,3:179\n*E\n"})
    public static final class j extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ float a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(float f) {
            super(1);
            this.a = f;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName(MediaInformation.KEY_SIZE);
            ms7Var.setValue(yf4.m5424boximpl(this.a));
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,178:1\n139#2,4:179\n*E\n"})
    public static final class k extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(float f, float f2) {
            super(1);
            this.a = f;
            this.b = f2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName(MediaInformation.KEY_SIZE);
            ms7Var.getProperties().set(StreamInformation.KEY_WIDTH, yf4.m5424boximpl(this.a));
            ms7Var.getProperties().set(StreamInformation.KEY_HEIGHT, yf4.m5424boximpl(this.b));
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,178:1\n227#2,6:179\n*E\n"})
    public static final class l extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(float f, float f2, float f3, float f4) {
            super(1);
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("sizeIn");
            ms7Var.getProperties().set("minWidth", yf4.m5424boximpl(this.a));
            ms7Var.getProperties().set("minHeight", yf4.m5424boximpl(this.b));
            ms7Var.getProperties().set("maxWidth", yf4.m5424boximpl(this.c));
            ms7Var.getProperties().set("maxHeight", yf4.m5424boximpl(this.d));
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,178:1\n62#2,3:179\n*E\n"})
    public static final class m extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ float a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(float f) {
            super(1);
            this.a = f;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName(StreamInformation.KEY_WIDTH);
            ms7Var.setValue(yf4.m5424boximpl(this.a));
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Size.kt\nandroidx/compose/foundation/layout/SizeKt\n*L\n1#1,178:1\n177#2,4:179\n*E\n"})
    public static final class n extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(float f, float f2) {
            super(1);
            this.a = f;
            this.b = f2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("widthIn");
            ms7Var.getProperties().set("min", yf4.m5424boximpl(this.a));
            ms7Var.getProperties().set("max", yf4.m5424boximpl(this.b));
        }
    }

    static {
        FillElement.a aVar = FillElement.f;
        a = aVar.width(1.0f);
        b = aVar.height(1.0f);
        c = aVar.size(1.0f);
        WrapContentElement.a aVar2 = WrapContentElement.C;
        om.a aVar3 = om.a;
        d = aVar2.width(aVar3.getCenterHorizontally(), false);
        e = aVar2.width(aVar3.getStart(), false);
        f = aVar2.height(aVar3.getCenterVertically(), false);
        g = aVar2.height(aVar3.getTop(), false);
        h = aVar2.size(aVar3.getCenter(), false);
        i = aVar2.size(aVar3.getTopStart(), false);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: defaultMinSize-VpY3zN4, reason: not valid java name */
    public static final androidx.compose.ui.e m367defaultMinSizeVpY3zN4(@dza androidx.compose.ui.e eVar, float f2, float f3) {
        return eVar.then(new UnspecifiedConstraintsElement(f2, f3, null));
    }

    /* JADX INFO: renamed from: defaultMinSize-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m368defaultMinSizeVpY3zN4$default(androidx.compose.ui.e eVar, float f2, float f3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        if ((i2 & 2) != 0) {
            f3 = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        return m367defaultMinSizeVpY3zN4(eVar, f2, f3);
    }

    @dza
    @edf
    public static final androidx.compose.ui.e fillMaxHeight(@dza androidx.compose.ui.e eVar, @it5(from = 0.0d, to = 1.0d) float f2) {
        return eVar.then(f2 == 1.0f ? b : FillElement.f.height(f2));
    }

    public static /* synthetic */ androidx.compose.ui.e fillMaxHeight$default(androidx.compose.ui.e eVar, float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = 1.0f;
        }
        return fillMaxHeight(eVar, f2);
    }

    @dza
    @edf
    public static final androidx.compose.ui.e fillMaxSize(@dza androidx.compose.ui.e eVar, @it5(from = 0.0d, to = 1.0d) float f2) {
        return eVar.then(f2 == 1.0f ? c : FillElement.f.size(f2));
    }

    public static /* synthetic */ androidx.compose.ui.e fillMaxSize$default(androidx.compose.ui.e eVar, float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = 1.0f;
        }
        return fillMaxSize(eVar, f2);
    }

    @dza
    @edf
    public static final androidx.compose.ui.e fillMaxWidth(@dza androidx.compose.ui.e eVar, @it5(from = 0.0d, to = 1.0d) float f2) {
        return eVar.then(f2 == 1.0f ? a : FillElement.f.width(f2));
    }

    public static /* synthetic */ androidx.compose.ui.e fillMaxWidth$default(androidx.compose.ui.e eVar, float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = 1.0f;
        }
        return fillMaxWidth(eVar, f2);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: height-3ABfNKs, reason: not valid java name */
    public static final androidx.compose.ui.e m369height3ABfNKs(@dza androidx.compose.ui.e eVar, float f2) {
        return eVar.then(new SizeElement(0.0f, f2, 0.0f, f2, true, js7.isDebugInspectorInfoEnabled() ? new a(f2) : js7.getNoInspectorInfo(), 5, null));
    }

    @dza
    @edf
    /* JADX INFO: renamed from: heightIn-VpY3zN4, reason: not valid java name */
    public static final androidx.compose.ui.e m370heightInVpY3zN4(@dza androidx.compose.ui.e eVar, float f2, float f3) {
        return eVar.then(new SizeElement(0.0f, f2, 0.0f, f3, true, js7.isDebugInspectorInfoEnabled() ? new b(f2, f3) : js7.getNoInspectorInfo(), 5, null));
    }

    /* JADX INFO: renamed from: heightIn-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m371heightInVpY3zN4$default(androidx.compose.ui.e eVar, float f2, float f3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        if ((i2 & 2) != 0) {
            f3 = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        return m370heightInVpY3zN4(eVar, f2, f3);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: requiredHeight-3ABfNKs, reason: not valid java name */
    public static final androidx.compose.ui.e m372requiredHeight3ABfNKs(@dza androidx.compose.ui.e eVar, float f2) {
        return eVar.then(new SizeElement(0.0f, f2, 0.0f, f2, false, js7.isDebugInspectorInfoEnabled() ? new c(f2) : js7.getNoInspectorInfo(), 5, null));
    }

    @dza
    @edf
    /* JADX INFO: renamed from: requiredHeightIn-VpY3zN4, reason: not valid java name */
    public static final androidx.compose.ui.e m373requiredHeightInVpY3zN4(@dza androidx.compose.ui.e eVar, float f2, float f3) {
        return eVar.then(new SizeElement(0.0f, f2, 0.0f, f3, false, js7.isDebugInspectorInfoEnabled() ? new d(f2, f3) : js7.getNoInspectorInfo(), 5, null));
    }

    /* JADX INFO: renamed from: requiredHeightIn-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m374requiredHeightInVpY3zN4$default(androidx.compose.ui.e eVar, float f2, float f3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        if ((i2 & 2) != 0) {
            f3 = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        return m373requiredHeightInVpY3zN4(eVar, f2, f3);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: requiredSize-3ABfNKs, reason: not valid java name */
    public static final androidx.compose.ui.e m375requiredSize3ABfNKs(@dza androidx.compose.ui.e eVar, float f2) {
        return eVar.then(new SizeElement(f2, f2, f2, f2, false, js7.isDebugInspectorInfoEnabled() ? new e(f2) : js7.getNoInspectorInfo(), null));
    }

    @dza
    @edf
    /* JADX INFO: renamed from: requiredSize-6HolHcs, reason: not valid java name */
    public static final androidx.compose.ui.e m376requiredSize6HolHcs(@dza androidx.compose.ui.e eVar, long j2) {
        return m377requiredSizeVpY3zN4(eVar, dg4.m1333getWidthD9Ej5fM(j2), dg4.m1331getHeightD9Ej5fM(j2));
    }

    @dza
    @edf
    /* JADX INFO: renamed from: requiredSize-VpY3zN4, reason: not valid java name */
    public static final androidx.compose.ui.e m377requiredSizeVpY3zN4(@dza androidx.compose.ui.e eVar, float f2, float f3) {
        return eVar.then(new SizeElement(f2, f3, f2, f3, false, js7.isDebugInspectorInfoEnabled() ? new f(f2, f3) : js7.getNoInspectorInfo(), null));
    }

    @dza
    @edf
    /* JADX INFO: renamed from: requiredSizeIn-qDBjuR0, reason: not valid java name */
    public static final androidx.compose.ui.e m378requiredSizeInqDBjuR0(@dza androidx.compose.ui.e eVar, float f2, float f3, float f4, float f5) {
        return eVar.then(new SizeElement(f2, f3, f4, f5, false, js7.isDebugInspectorInfoEnabled() ? new g(f2, f3, f4, f5) : js7.getNoInspectorInfo(), null));
    }

    /* JADX INFO: renamed from: requiredSizeIn-qDBjuR0$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m379requiredSizeInqDBjuR0$default(androidx.compose.ui.e eVar, float f2, float f3, float f4, float f5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        if ((i2 & 2) != 0) {
            f3 = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        if ((i2 & 4) != 0) {
            f4 = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        if ((i2 & 8) != 0) {
            f5 = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        return m378requiredSizeInqDBjuR0(eVar, f2, f3, f4, f5);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: requiredWidth-3ABfNKs, reason: not valid java name */
    public static final androidx.compose.ui.e m380requiredWidth3ABfNKs(@dza androidx.compose.ui.e eVar, float f2) {
        return eVar.then(new SizeElement(f2, 0.0f, f2, 0.0f, false, js7.isDebugInspectorInfoEnabled() ? new h(f2) : js7.getNoInspectorInfo(), 10, null));
    }

    @dza
    @edf
    /* JADX INFO: renamed from: requiredWidthIn-VpY3zN4, reason: not valid java name */
    public static final androidx.compose.ui.e m381requiredWidthInVpY3zN4(@dza androidx.compose.ui.e eVar, float f2, float f3) {
        return eVar.then(new SizeElement(f2, 0.0f, f3, 0.0f, false, js7.isDebugInspectorInfoEnabled() ? new i(f2, f3) : js7.getNoInspectorInfo(), 10, null));
    }

    /* JADX INFO: renamed from: requiredWidthIn-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m382requiredWidthInVpY3zN4$default(androidx.compose.ui.e eVar, float f2, float f3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        if ((i2 & 2) != 0) {
            f3 = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        return m381requiredWidthInVpY3zN4(eVar, f2, f3);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: size-3ABfNKs, reason: not valid java name */
    public static final androidx.compose.ui.e m383size3ABfNKs(@dza androidx.compose.ui.e eVar, float f2) {
        return eVar.then(new SizeElement(f2, f2, f2, f2, true, js7.isDebugInspectorInfoEnabled() ? new j(f2) : js7.getNoInspectorInfo(), null));
    }

    @dza
    @edf
    /* JADX INFO: renamed from: size-6HolHcs, reason: not valid java name */
    public static final androidx.compose.ui.e m384size6HolHcs(@dza androidx.compose.ui.e eVar, long j2) {
        return m385sizeVpY3zN4(eVar, dg4.m1333getWidthD9Ej5fM(j2), dg4.m1331getHeightD9Ej5fM(j2));
    }

    @dza
    @edf
    /* JADX INFO: renamed from: size-VpY3zN4, reason: not valid java name */
    public static final androidx.compose.ui.e m385sizeVpY3zN4(@dza androidx.compose.ui.e eVar, float f2, float f3) {
        return eVar.then(new SizeElement(f2, f3, f2, f3, true, js7.isDebugInspectorInfoEnabled() ? new k(f2, f3) : js7.getNoInspectorInfo(), null));
    }

    @dza
    @edf
    /* JADX INFO: renamed from: sizeIn-qDBjuR0, reason: not valid java name */
    public static final androidx.compose.ui.e m386sizeInqDBjuR0(@dza androidx.compose.ui.e eVar, float f2, float f3, float f4, float f5) {
        return eVar.then(new SizeElement(f2, f3, f4, f5, true, js7.isDebugInspectorInfoEnabled() ? new l(f2, f3, f4, f5) : js7.getNoInspectorInfo(), null));
    }

    /* JADX INFO: renamed from: sizeIn-qDBjuR0$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m387sizeInqDBjuR0$default(androidx.compose.ui.e eVar, float f2, float f3, float f4, float f5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        if ((i2 & 2) != 0) {
            f3 = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        if ((i2 & 4) != 0) {
            f4 = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        if ((i2 & 8) != 0) {
            f5 = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        return m386sizeInqDBjuR0(eVar, f2, f3, f4, f5);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: width-3ABfNKs, reason: not valid java name */
    public static final androidx.compose.ui.e m388width3ABfNKs(@dza androidx.compose.ui.e eVar, float f2) {
        return eVar.then(new SizeElement(f2, 0.0f, f2, 0.0f, true, js7.isDebugInspectorInfoEnabled() ? new m(f2) : js7.getNoInspectorInfo(), 10, null));
    }

    @dza
    @edf
    /* JADX INFO: renamed from: widthIn-VpY3zN4, reason: not valid java name */
    public static final androidx.compose.ui.e m389widthInVpY3zN4(@dza androidx.compose.ui.e eVar, float f2, float f3) {
        return eVar.then(new SizeElement(f2, 0.0f, f3, 0.0f, true, js7.isDebugInspectorInfoEnabled() ? new n(f2, f3) : js7.getNoInspectorInfo(), 10, null));
    }

    /* JADX INFO: renamed from: widthIn-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m390widthInVpY3zN4$default(androidx.compose.ui.e eVar, float f2, float f3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f2 = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        if ((i2 & 2) != 0) {
            f3 = yf4.b.m5446getUnspecifiedD9Ej5fM();
        }
        return m389widthInVpY3zN4(eVar, f2, f3);
    }

    @dza
    @edf
    public static final androidx.compose.ui.e wrapContentHeight(@dza androidx.compose.ui.e eVar, @dza om.c cVar, boolean z) {
        WrapContentElement wrapContentElementHeight;
        om.a aVar = om.a;
        if (!t08.areEqual(cVar, aVar.getCenterVertically()) || z) {
            wrapContentElementHeight = (!t08.areEqual(cVar, aVar.getTop()) || z) ? WrapContentElement.C.height(cVar, z) : g;
        } else {
            wrapContentElementHeight = f;
        }
        return eVar.then(wrapContentElementHeight);
    }

    public static /* synthetic */ androidx.compose.ui.e wrapContentHeight$default(androidx.compose.ui.e eVar, om.c cVar, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            cVar = om.a.getCenterVertically();
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        return wrapContentHeight(eVar, cVar, z);
    }

    @dza
    @edf
    public static final androidx.compose.ui.e wrapContentSize(@dza androidx.compose.ui.e eVar, @dza om omVar, boolean z) {
        WrapContentElement size;
        om.a aVar = om.a;
        if (!t08.areEqual(omVar, aVar.getCenter()) || z) {
            size = (!t08.areEqual(omVar, aVar.getTopStart()) || z) ? WrapContentElement.C.size(omVar, z) : i;
        } else {
            size = h;
        }
        return eVar.then(size);
    }

    public static /* synthetic */ androidx.compose.ui.e wrapContentSize$default(androidx.compose.ui.e eVar, om omVar, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            omVar = om.a.getCenter();
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        return wrapContentSize(eVar, omVar, z);
    }

    @dza
    @edf
    public static final androidx.compose.ui.e wrapContentWidth(@dza androidx.compose.ui.e eVar, @dza om.b bVar, boolean z) {
        WrapContentElement wrapContentElementWidth;
        om.a aVar = om.a;
        if (!t08.areEqual(bVar, aVar.getCenterHorizontally()) || z) {
            wrapContentElementWidth = (!t08.areEqual(bVar, aVar.getStart()) || z) ? WrapContentElement.C.width(bVar, z) : e;
        } else {
            wrapContentElementWidth = d;
        }
        return eVar.then(wrapContentElementWidth);
    }

    public static /* synthetic */ androidx.compose.ui.e wrapContentWidth$default(androidx.compose.ui.e eVar, om.b bVar, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            bVar = om.a.getCenterHorizontally();
        }
        if ((i2 & 2) != 0) {
            z = false;
        }
        return wrapContentWidth(eVar, bVar, z);
    }
}
