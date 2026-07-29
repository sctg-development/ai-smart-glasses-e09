package androidx.compose.foundation.layout;

import defpackage.ah8;
import defpackage.cz3;
import defpackage.dza;
import defpackage.edf;
import defpackage.gm6;
import defpackage.gu7;
import defpackage.ms7;
import defpackage.p9f;
import defpackage.svg;
import defpackage.u1h;
import defpackage.yf4;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nOffset.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Offset.kt\nandroidx/compose/foundation/layout/OffsetKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,256:1\n148#2:257\n148#2:258\n*S KotlinDebug\n*F\n+ 1 Offset.kt\nandroidx/compose/foundation/layout/OffsetKt\n*L\n49#1:257\n75#1:258\n*E\n"})
public final class x {

    public static final class a extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ float a;
        public final /* synthetic */ float b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f, float f2) {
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
            ms7Var.setName("absoluteOffset");
            ms7Var.getProperties().set("x", yf4.m5424boximpl(this.a));
            ms7Var.getProperties().set("y", yf4.m5424boximpl(this.b));
        }
    }

    public static final class b extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ gm6<cz3, gu7> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(gm6<? super cz3, gu7> gm6Var) {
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
            ms7Var.setName("absoluteOffset");
            ms7Var.getProperties().set(svg.c.R, this.a);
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
            ms7Var.setName(svg.c.R);
            ms7Var.getProperties().set("x", yf4.m5424boximpl(this.a));
            ms7Var.getProperties().set("y", yf4.m5424boximpl(this.b));
        }
    }

    public static final class d extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ gm6<cz3, gu7> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(gm6<? super cz3, gu7> gm6Var) {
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
            ms7Var.setName(svg.c.R);
            ms7Var.getProperties().set(svg.c.R, this.a);
        }
    }

    @dza
    public static final androidx.compose.ui.e absoluteOffset(@dza androidx.compose.ui.e eVar, @dza gm6<? super cz3, gu7> gm6Var) {
        return eVar.then(new OffsetPxElement(gm6Var, false, new b(gm6Var)));
    }

    @dza
    @edf
    /* JADX INFO: renamed from: absoluteOffset-VpY3zN4, reason: not valid java name */
    public static final androidx.compose.ui.e m416absoluteOffsetVpY3zN4(@dza androidx.compose.ui.e eVar, float f, float f2) {
        return eVar.then(new OffsetElement(f, f2, false, new a(f, f2), null));
    }

    /* JADX INFO: renamed from: absoluteOffset-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m417absoluteOffsetVpY3zN4$default(androidx.compose.ui.e eVar, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = yf4.m5426constructorimpl(0);
        }
        if ((i & 2) != 0) {
            f2 = yf4.m5426constructorimpl(0);
        }
        return m416absoluteOffsetVpY3zN4(eVar, f, f2);
    }

    @dza
    public static final androidx.compose.ui.e offset(@dza androidx.compose.ui.e eVar, @dza gm6<? super cz3, gu7> gm6Var) {
        return eVar.then(new OffsetPxElement(gm6Var, true, new d(gm6Var)));
    }

    @dza
    @edf
    /* JADX INFO: renamed from: offset-VpY3zN4, reason: not valid java name */
    public static final androidx.compose.ui.e m418offsetVpY3zN4(@dza androidx.compose.ui.e eVar, float f, float f2) {
        return eVar.then(new OffsetElement(f, f2, true, new c(f, f2), null));
    }

    /* JADX INFO: renamed from: offset-VpY3zN4$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m419offsetVpY3zN4$default(androidx.compose.ui.e eVar, float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = yf4.m5426constructorimpl(0);
        }
        if ((i & 2) != 0) {
            f2 = yf4.m5426constructorimpl(0);
        }
        return m418offsetVpY3zN4(eVar, f, f2);
    }
}
