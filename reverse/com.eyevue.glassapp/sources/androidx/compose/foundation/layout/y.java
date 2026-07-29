package androidx.compose.foundation.layout;

import defpackage.ah8;
import defpackage.cub;
import defpackage.dza;
import defpackage.edf;
import defpackage.eub;
import defpackage.gm6;
import defpackage.itg;
import defpackage.ms7;
import defpackage.p9f;
import defpackage.ti8;
import defpackage.u1h;
import defpackage.yf4;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,484:1\n148#2:485\n148#2:486\n148#2:487\n148#2:488\n148#2:489\n148#2:490\n148#2:491\n148#2:492\n148#2:493\n148#2:494\n148#2:495\n148#2:496\n148#2:497\n148#2:498\n148#2:499\n*S KotlinDebug\n*F\n+ 1 Padding.kt\nandroidx/compose/foundation/layout/PaddingKt\n*L\n51#1:485\n52#1:486\n53#1:487\n54#1:488\n84#1:489\n85#1:490\n157#1:491\n158#1:492\n159#1:493\n160#1:494\n284#1:495\n294#1:496\n295#1:497\n296#1:498\n297#1:499\n*E\n"})
public final class y {

    public static final class a extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f, float f2, float f3, float f4) {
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
            ms7Var.setName("absolutePadding");
            ms7Var.getProperties().set(itg.m0, yf4.m5424boximpl(this.a));
            ms7Var.getProperties().set("top", yf4.m5424boximpl(this.b));
            ms7Var.getProperties().set(itg.o0, yf4.m5424boximpl(this.c));
            ms7Var.getProperties().set("bottom", yf4.m5424boximpl(this.d));
        }
    }

    public static final class b extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;
        public final /* synthetic */ float c;
        public final /* synthetic */ float d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f, float f2, float f3, float f4) {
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
            ms7Var.setName("padding");
            ms7Var.getProperties().set("start", yf4.m5424boximpl(this.a));
            ms7Var.getProperties().set("top", yf4.m5424boximpl(this.b));
            ms7Var.getProperties().set("end", yf4.m5424boximpl(this.c));
            ms7Var.getProperties().set("bottom", yf4.m5424boximpl(this.d));
        }
    }

    public static final class c extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f, float f2) {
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
            ms7Var.setName("padding");
            ms7Var.getProperties().set("horizontal", yf4.m5424boximpl(this.a));
            ms7Var.getProperties().set("vertical", yf4.m5424boximpl(this.b));
        }
    }

    public static final class d extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ float a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(float f) {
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
            ms7Var.setName("padding");
            ms7Var.setValue(yf4.m5424boximpl(this.a));
        }
    }

    public static final class e extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ cub a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(cub cubVar) {
            super(1);
            this.a = cubVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("padding");
            ms7Var.getProperties().set("paddingValues", this.a);
        }
    }

    @dza
    @edf
    /* JADX INFO: renamed from: PaddingValues-0680j_4, reason: not valid java name */
    public static final cub m420PaddingValues0680j_4(float f) {
        return new eub(f, f, f, f, null);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: PaddingValues-YgX7TsA, reason: not valid java name */
    public static final cub m421PaddingValuesYgX7TsA(float f, float f2) {
        return new eub(f, f2, f, f2, null);
    }

    /* JADX INFO: renamed from: PaddingValues-YgX7TsA$default, reason: not valid java name */
    public static /* synthetic */ cub m422PaddingValuesYgX7TsA$default(float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = yf4.m5426constructorimpl(0);
        }
        if ((i & 2) != 0) {
            f2 = yf4.m5426constructorimpl(0);
        }
        return m421PaddingValuesYgX7TsA(f, f2);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: PaddingValues-a9UjIt4, reason: not valid java name */
    public static final cub m423PaddingValuesa9UjIt4(float f, float f2, float f3, float f4) {
        return new eub(f, f2, f3, f4, null);
    }

    /* JADX INFO: renamed from: PaddingValues-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ cub m424PaddingValuesa9UjIt4$default(float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = yf4.m5426constructorimpl(0);
        }
        if ((i & 2) != 0) {
            f2 = yf4.m5426constructorimpl(0);
        }
        if ((i & 4) != 0) {
            f3 = yf4.m5426constructorimpl(0);
        }
        if ((i & 8) != 0) {
            f4 = yf4.m5426constructorimpl(0);
        }
        return m423PaddingValuesa9UjIt4(f, f2, f3, f4);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: absolutePadding-qDBjuR0, reason: not valid java name */
    public static final androidx.compose.ui.e m425absolutePaddingqDBjuR0(@dza androidx.compose.ui.e eVar, float f, float f2, float f3, float f4) {
        return eVar.then(new PaddingElement(f, f2, f3, f4, false, new a(f, f2, f3, f4), null));
    }

    /* JADX INFO: renamed from: absolutePadding-qDBjuR0$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m426absolutePaddingqDBjuR0$default(androidx.compose.ui.e eVar, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = yf4.m5426constructorimpl(0);
        }
        if ((i & 2) != 0) {
            f2 = yf4.m5426constructorimpl(0);
        }
        if ((i & 4) != 0) {
            f3 = yf4.m5426constructorimpl(0);
        }
        if ((i & 8) != 0) {
            f4 = yf4.m5426constructorimpl(0);
        }
        return m425absolutePaddingqDBjuR0(eVar, f, f2, f3, f4);
    }

    @edf
    public static final float calculateEndPadding(@dza cub cubVar, @dza ti8 ti8Var) {
        return ti8Var == ti8.Ltr ? cubVar.mo1097calculateRightPaddingu2uoSUM(ti8Var) : cubVar.mo1096calculateLeftPaddingu2uoSUM(ti8Var);
    }

    @edf
    public static final float calculateStartPadding(@dza cub cubVar, @dza ti8 ti8Var) {
        return ti8Var == ti8.Ltr ? cubVar.mo1096calculateLeftPaddingu2uoSUM(ti8Var) : cubVar.mo1097calculateRightPaddingu2uoSUM(ti8Var);
    }

    @dza
    @edf
    public static final androidx.compose.ui.e padding(@dza androidx.compose.ui.e eVar, @dza cub cubVar) {
        return eVar.then(new PaddingValuesElement(cubVar, new e(cubVar)));
    }

    @dza
    @edf
    /* JADX INFO: renamed from: padding-3ABfNKs, reason: not valid java name */
    public static final androidx.compose.ui.e m427padding3ABfNKs(@dza androidx.compose.ui.e eVar, float f) {
        return eVar.then(new PaddingElement(f, f, f, f, true, new d(f), null));
    }

    @dza
    @edf
    /* JADX INFO: renamed from: padding-VpY3zN4, reason: not valid java name */
    public static final androidx.compose.ui.e m428paddingVpY3zN4(@dza androidx.compose.ui.e eVar, float f, float f2) {
        return eVar.then(new PaddingElement(f, f2, f, f2, true, new c(f, f2), null));
    }

    /* JADX INFO: renamed from: padding-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m429paddingVpY3zN4$default(androidx.compose.ui.e eVar, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = yf4.m5426constructorimpl(0);
        }
        if ((i & 2) != 0) {
            f2 = yf4.m5426constructorimpl(0);
        }
        return m428paddingVpY3zN4(eVar, f, f2);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: padding-qDBjuR0, reason: not valid java name */
    public static final androidx.compose.ui.e m430paddingqDBjuR0(@dza androidx.compose.ui.e eVar, float f, float f2, float f3, float f4) {
        return eVar.then(new PaddingElement(f, f2, f3, f4, true, new b(f, f2, f3, f4), null));
    }

    /* JADX INFO: renamed from: padding-qDBjuR0$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m431paddingqDBjuR0$default(androidx.compose.ui.e eVar, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = yf4.m5426constructorimpl(0);
        }
        if ((i & 2) != 0) {
            f2 = yf4.m5426constructorimpl(0);
        }
        if ((i & 4) != 0) {
            f3 = yf4.m5426constructorimpl(0);
        }
        if ((i & 8) != 0) {
            f4 = yf4.m5426constructorimpl(0);
        }
        return m430paddingqDBjuR0(eVar, f, f2, f3, f4);
    }
}
