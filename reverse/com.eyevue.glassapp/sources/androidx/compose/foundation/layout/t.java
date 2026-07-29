package androidx.compose.foundation.layout;

import defpackage.ah8;
import defpackage.an6;
import defpackage.d92;
import defpackage.dza;
import defpackage.fy9;
import defpackage.gm6;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.ku2;
import defpackage.l08;
import defpackage.n08;
import defpackage.nu2;
import defpackage.oo3;
import defpackage.pla;
import defpackage.t08;
import defpackage.t82;
import defpackage.tt7;
import defpackage.u1h;
import defpackage.xj8;
import defpackage.yf4;
import defpackage.yqb;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class t implements pla, q {
    public final boolean a;

    @dza
    public final androidx.compose.foundation.layout.c.e b;

    @dza
    public final androidx.compose.foundation.layout.c.m c;
    public final float d;

    @dza
    public final k e;
    public final float f;
    public final int g;
    public final int h;

    @dza
    public final p i;

    @dza
    public final an6<l08, Integer, Integer, Integer> j;

    @dza
    public final an6<l08, Integer, Integer, Integer> k;

    @dza
    public final an6<l08, Integer, Integer, Integer> l;

    @dza
    public final an6<l08, Integer, Integer, Integer> m;

    public static final class a extends ah8 implements an6<l08, Integer, Integer, Integer> {
        public static final a a = new a();

        public a() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Integer invoke(l08 l08Var, Integer num, Integer num2) {
            return invoke(l08Var, num.intValue(), num2.intValue());
        }

        @dza
        public final Integer invoke(@dza l08 l08Var, int i, int i2) {
            return Integer.valueOf(l08Var.maxIntrinsicHeight(i2));
        }
    }

    public static final class b extends ah8 implements an6<l08, Integer, Integer, Integer> {
        public static final b a = new b();

        public b() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Integer invoke(l08 l08Var, Integer num, Integer num2) {
            return invoke(l08Var, num.intValue(), num2.intValue());
        }

        @dza
        public final Integer invoke(@dza l08 l08Var, int i, int i2) {
            return Integer.valueOf(l08Var.maxIntrinsicWidth(i2));
        }
    }

    public static final class c extends ah8 implements an6<l08, Integer, Integer, Integer> {
        public static final c a = new c();

        public c() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Integer invoke(l08 l08Var, Integer num, Integer num2) {
            return invoke(l08Var, num.intValue(), num2.intValue());
        }

        @dza
        public final Integer invoke(@dza l08 l08Var, int i, int i2) {
            return Integer.valueOf(l08Var.maxIntrinsicWidth(i2));
        }
    }

    public static final class d extends ah8 implements an6<l08, Integer, Integer, Integer> {
        public static final d a = new d();

        public d() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Integer invoke(l08 l08Var, Integer num, Integer num2) {
            return invoke(l08Var, num.intValue(), num2.intValue());
        }

        @dza
        public final Integer invoke(@dza l08 l08Var, int i, int i2) {
            return Integer.valueOf(l08Var.maxIntrinsicHeight(i2));
        }
    }

    public static final class e extends ah8 implements gm6<androidx.compose.ui.layout.t.a, u1h> {
        public static final e a = new e();

        public e() {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza androidx.compose.ui.layout.t.a aVar) {
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.ui.layout.t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }
    }

    public static final class f extends ah8 implements gm6<androidx.compose.ui.layout.t.a, u1h> {
        public static final f a = new f();

        public f() {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza androidx.compose.ui.layout.t.a aVar) {
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.ui.layout.t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }
    }

    public static final class g extends ah8 implements an6<l08, Integer, Integer, Integer> {
        public static final g a = new g();

        public g() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Integer invoke(l08 l08Var, Integer num, Integer num2) {
            return invoke(l08Var, num.intValue(), num2.intValue());
        }

        @dza
        public final Integer invoke(@dza l08 l08Var, int i, int i2) {
            return Integer.valueOf(l08Var.minIntrinsicHeight(i2));
        }
    }

    public static final class h extends ah8 implements an6<l08, Integer, Integer, Integer> {
        public static final h a = new h();

        public h() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Integer invoke(l08 l08Var, Integer num, Integer num2) {
            return invoke(l08Var, num.intValue(), num2.intValue());
        }

        @dza
        public final Integer invoke(@dza l08 l08Var, int i, int i2) {
            return Integer.valueOf(l08Var.minIntrinsicWidth(i2));
        }
    }

    public static final class i extends ah8 implements an6<l08, Integer, Integer, Integer> {
        public static final i a = new i();

        public i() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Integer invoke(l08 l08Var, Integer num, Integer num2) {
            return invoke(l08Var, num.intValue(), num2.intValue());
        }

        @dza
        public final Integer invoke(@dza l08 l08Var, int i, int i2) {
            return Integer.valueOf(l08Var.minIntrinsicWidth(i2));
        }
    }

    public static final class j extends ah8 implements an6<l08, Integer, Integer, Integer> {
        public static final j a = new j();

        public j() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Integer invoke(l08 l08Var, Integer num, Integer num2) {
            return invoke(l08Var, num.intValue(), num2.intValue());
        }

        @dza
        public final Integer invoke(@dza l08 l08Var, int i, int i2) {
            return Integer.valueOf(l08Var.minIntrinsicHeight(i2));
        }
    }

    public /* synthetic */ t(boolean z, androidx.compose.foundation.layout.c.e eVar, androidx.compose.foundation.layout.c.m mVar, float f2, k kVar, float f3, int i2, int i3, p pVar, oo3 oo3Var) {
        this(z, eVar, mVar, f2, kVar, f3, i2, i3, pVar);
    }

    /* JADX INFO: renamed from: component4-D9Ej5fM, reason: not valid java name */
    private final float m410component4D9Ej5fM() {
        return this.d;
    }

    /* JADX INFO: renamed from: component6-D9Ej5fM, reason: not valid java name */
    private final float m411component6D9Ej5fM() {
        return this.f;
    }

    private final int component7() {
        return this.g;
    }

    private final int component8() {
        return this.h;
    }

    private final p component9() {
        return this.i;
    }

    public final boolean component1() {
        return this.a;
    }

    @dza
    public final androidx.compose.foundation.layout.c.e component2() {
        return this.b;
    }

    @dza
    public final androidx.compose.foundation.layout.c.m component3() {
        return this.c;
    }

    @dza
    public final k component5() {
        return this.e;
    }

    @dza
    /* JADX INFO: renamed from: copy-QuyCDyQ, reason: not valid java name */
    public final t m413copyQuyCDyQ(boolean z, @dza androidx.compose.foundation.layout.c.e eVar, @dza androidx.compose.foundation.layout.c.m mVar, float f2, @dza k kVar, float f3, int i2, int i3, @dza p pVar) {
        return new t(z, eVar, mVar, f2, kVar, f3, i2, i3, pVar, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return this.a == tVar.a && t08.areEqual(this.b, tVar.b) && t08.areEqual(this.c, tVar.c) && yf4.m5431equalsimpl0(this.d, tVar.d) && t08.areEqual(this.e, tVar.e) && yf4.m5431equalsimpl0(this.f, tVar.f) && this.g == tVar.g && this.h == tVar.h && t08.areEqual(this.i, tVar.i);
    }

    @Override // androidx.compose.foundation.layout.q
    @dza
    public k getCrossAxisAlignment() {
        return this.e;
    }

    @Override // androidx.compose.foundation.layout.q
    @dza
    public androidx.compose.foundation.layout.c.e getHorizontalArrangement() {
        return this.b;
    }

    @dza
    public final an6<l08, Integer, Integer, Integer> getMaxCrossAxisIntrinsicItemSize() {
        return this.k;
    }

    @dza
    public final an6<l08, Integer, Integer, Integer> getMaxMainAxisIntrinsicItemSize() {
        return this.j;
    }

    @dza
    public final an6<l08, Integer, Integer, Integer> getMinCrossAxisIntrinsicItemSize() {
        return this.l;
    }

    @dza
    public final an6<l08, Integer, Integer, Integer> getMinMainAxisIntrinsicItemSize() {
        return this.m;
    }

    @Override // androidx.compose.foundation.layout.q
    @dza
    public androidx.compose.foundation.layout.c.m getVerticalArrangement() {
        return this.c;
    }

    public int hashCode() {
        return (((((((((((((((Boolean.hashCode(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + yf4.m5432hashCodeimpl(this.d)) * 31) + this.e.hashCode()) * 31) + yf4.m5432hashCodeimpl(this.f)) * 31) + Integer.hashCode(this.g)) * 31) + Integer.hashCode(this.h)) * 31) + this.i.hashCode();
    }

    public final int intrinsicCrossAxisSize(@dza List<? extends l08> list, int i2, int i3, int i4, int i5, int i6, @dza p pVar) {
        return tt7.m4554getFirstimpl(n.intrinsicCrossAxisSize((List<? extends l08>) list, (an6<? super l08, ? super Integer, ? super Integer, Integer>) this.m, (an6<? super l08, ? super Integer, ? super Integer, Integer>) this.l, i2, i3, i4, i5, i6, pVar));
    }

    @Override // androidx.compose.foundation.layout.q
    public boolean isHorizontal() {
        return this.a;
    }

    @Override // defpackage.pla
    public int maxIntrinsicHeight(@dza n08 n08Var, @dza List<? extends List<? extends l08>> list, int i2) {
        p pVar = this.i;
        List list2 = (List) d92.getOrNull(list, 1);
        l08 l08Var = list2 != null ? (l08) d92.firstOrNull(list2) : null;
        List list3 = (List) d92.getOrNull(list, 2);
        pVar.m401setOverflowMeasurableshBUhpc$foundation_layout_release(l08Var, list3 != null ? (l08) d92.firstOrNull(list3) : null, isHorizontal(), nu2.Constraints$default(0, i2, 0, 0, 13, null));
        if (isHorizontal()) {
            List<? extends l08> listEmptyList = (List) d92.firstOrNull((List) list);
            if (listEmptyList == null) {
                listEmptyList = t82.emptyList();
            }
            return intrinsicCrossAxisSize(listEmptyList, i2, n08Var.mo642roundToPx0680j_4(this.d), n08Var.mo642roundToPx0680j_4(this.f), this.g, this.h, this.i);
        }
        List<? extends l08> listEmptyList2 = (List) d92.firstOrNull((List) list);
        if (listEmptyList2 == null) {
            listEmptyList2 = t82.emptyList();
        }
        return maxIntrinsicMainAxisSize(listEmptyList2, i2, n08Var.mo642roundToPx0680j_4(this.d));
    }

    public final int maxIntrinsicMainAxisSize(@dza List<? extends l08> list, int i2, int i3) {
        return n.maxIntrinsicMainAxisSize(list, this.j, i2, i3, this.g);
    }

    @Override // defpackage.pla
    public int maxIntrinsicWidth(@dza n08 n08Var, @dza List<? extends List<? extends l08>> list, int i2) {
        p pVar = this.i;
        List list2 = (List) d92.getOrNull(list, 1);
        l08 l08Var = list2 != null ? (l08) d92.firstOrNull(list2) : null;
        List list3 = (List) d92.getOrNull(list, 2);
        pVar.m401setOverflowMeasurableshBUhpc$foundation_layout_release(l08Var, list3 != null ? (l08) d92.firstOrNull(list3) : null, isHorizontal(), nu2.Constraints$default(0, 0, 0, i2, 7, null));
        if (isHorizontal()) {
            List<? extends l08> listEmptyList = (List) d92.firstOrNull((List) list);
            if (listEmptyList == null) {
                listEmptyList = t82.emptyList();
            }
            return maxIntrinsicMainAxisSize(listEmptyList, i2, n08Var.mo642roundToPx0680j_4(this.d));
        }
        List<? extends l08> listEmptyList2 = (List) d92.firstOrNull((List) list);
        if (listEmptyList2 == null) {
            listEmptyList2 = t82.emptyList();
        }
        return intrinsicCrossAxisSize(listEmptyList2, i2, n08Var.mo642roundToPx0680j_4(this.d), n08Var.mo642roundToPx0680j_4(this.f), this.g, this.h, this.i);
    }

    @Override // defpackage.pla
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public jy9 mo414measure3p2s80s(@dza androidx.compose.ui.layout.n nVar, @dza List<? extends List<? extends fy9>> list, long j2) {
        if (this.h == 0 || this.g == 0 || list.isEmpty() || (ku2.m2961getMaxHeightimpl(j2) == 0 && this.i.getType$foundation_layout_release() != o.a.Visible)) {
            return androidx.compose.ui.layout.n.layout$default(nVar, 0, 0, null, e.a, 4, null);
        }
        List list2 = (List) d92.first((List) list);
        if (list2.isEmpty()) {
            return androidx.compose.ui.layout.n.layout$default(nVar, 0, 0, null, f.a, 4, null);
        }
        List list3 = (List) d92.getOrNull(list, 1);
        fy9 fy9Var = list3 != null ? (fy9) d92.firstOrNull(list3) : null;
        List list4 = (List) d92.getOrNull(list, 2);
        fy9 fy9Var2 = list4 != null ? (fy9) d92.firstOrNull(list4) : null;
        this.i.setItemCount$foundation_layout_release(list2.size());
        this.i.m400setOverflowMeasurableshBUhpc$foundation_layout_release(this, fy9Var, fy9Var2, j2);
        return n.m396breakDownItemsdi9J0FM(nVar, this, list2.iterator(), this.d, this.f, yqb.m5532constructorimpl(j2, isHorizontal() ? xj8.Horizontal : xj8.Vertical), this.g, this.h, this.i);
    }

    @Override // defpackage.pla
    public int minIntrinsicHeight(@dza n08 n08Var, @dza List<? extends List<? extends l08>> list, int i2) {
        p pVar = this.i;
        List list2 = (List) d92.getOrNull(list, 1);
        l08 l08Var = list2 != null ? (l08) d92.firstOrNull(list2) : null;
        List list3 = (List) d92.getOrNull(list, 2);
        pVar.m401setOverflowMeasurableshBUhpc$foundation_layout_release(l08Var, list3 != null ? (l08) d92.firstOrNull(list3) : null, isHorizontal(), nu2.Constraints$default(0, i2, 0, 0, 13, null));
        if (isHorizontal()) {
            List<? extends l08> listEmptyList = (List) d92.firstOrNull((List) list);
            if (listEmptyList == null) {
                listEmptyList = t82.emptyList();
            }
            return intrinsicCrossAxisSize(listEmptyList, i2, n08Var.mo642roundToPx0680j_4(this.d), n08Var.mo642roundToPx0680j_4(this.f), this.g, this.h, this.i);
        }
        List<? extends l08> listEmptyList2 = (List) d92.firstOrNull((List) list);
        if (listEmptyList2 == null) {
            listEmptyList2 = t82.emptyList();
        }
        return minIntrinsicMainAxisSize(listEmptyList2, i2, n08Var.mo642roundToPx0680j_4(this.d), n08Var.mo642roundToPx0680j_4(this.f), this.g, this.h, this.i);
    }

    public final int minIntrinsicMainAxisSize(@dza List<? extends l08> list, int i2, int i3, int i4, int i5, int i6, @dza p pVar) {
        return n.minIntrinsicMainAxisSize(list, this.m, this.l, i2, i3, i4, i5, i6, pVar);
    }

    @Override // defpackage.pla
    public int minIntrinsicWidth(@dza n08 n08Var, @dza List<? extends List<? extends l08>> list, int i2) {
        p pVar = this.i;
        List list2 = (List) d92.getOrNull(list, 1);
        l08 l08Var = list2 != null ? (l08) d92.firstOrNull(list2) : null;
        List list3 = (List) d92.getOrNull(list, 2);
        pVar.m401setOverflowMeasurableshBUhpc$foundation_layout_release(l08Var, list3 != null ? (l08) d92.firstOrNull(list3) : null, isHorizontal(), nu2.Constraints$default(0, 0, 0, i2, 7, null));
        if (isHorizontal()) {
            List<? extends l08> listEmptyList = (List) d92.firstOrNull((List) list);
            if (listEmptyList == null) {
                listEmptyList = t82.emptyList();
            }
            return minIntrinsicMainAxisSize(listEmptyList, i2, n08Var.mo642roundToPx0680j_4(this.d), n08Var.mo642roundToPx0680j_4(this.f), this.g, this.h, this.i);
        }
        List<? extends l08> listEmptyList2 = (List) d92.firstOrNull((List) list);
        if (listEmptyList2 == null) {
            listEmptyList2 = t82.emptyList();
        }
        return intrinsicCrossAxisSize(listEmptyList2, i2, n08Var.mo642roundToPx0680j_4(this.d), n08Var.mo642roundToPx0680j_4(this.f), this.g, this.h, this.i);
    }

    @dza
    public String toString() {
        return "FlowMeasurePolicy(isHorizontal=" + this.a + ", horizontalArrangement=" + this.b + ", verticalArrangement=" + this.c + ", mainAxisSpacing=" + ((Object) yf4.m5437toStringimpl(this.d)) + ", crossAxisAlignment=" + this.e + ", crossAxisArrangementSpacing=" + ((Object) yf4.m5437toStringimpl(this.f)) + ", maxItemsInMainAxis=" + this.g + ", maxLines=" + this.h + ", overflow=" + this.i + ')';
    }

    private t(boolean z, androidx.compose.foundation.layout.c.e eVar, androidx.compose.foundation.layout.c.m mVar, float f2, k kVar, float f3, int i2, int i3, p pVar) {
        this.a = z;
        this.b = eVar;
        this.c = mVar;
        this.d = f2;
        this.e = kVar;
        this.f = f3;
        this.g = i2;
        this.h = i3;
        this.i = pVar;
        this.j = isHorizontal() ? c.a : d.a;
        this.k = isHorizontal() ? a.a : b.a;
        this.l = isHorizontal() ? g.a : h.a;
        this.m = isHorizontal() ? i.a : j.a;
    }
}
