package androidx.compose.foundation.layout;

import defpackage.ah8;
import defpackage.ddf;
import defpackage.dza;
import defpackage.fy9;
import defpackage.gm6;
import defpackage.ixa;
import defpackage.k1b;
import defpackage.ku2;
import defpackage.l08;
import defpackage.p9f;
import defpackage.t08;
import defpackage.tt7;
import defpackage.u1h;
import defpackage.wm6;
import defpackage.xj8;
import defpackage.yqb;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nFlowLayoutOverflow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayoutOverflow.kt\nandroidx/compose/foundation/layout/FlowLayoutOverflowState\n+ 2 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n*L\n1#1,906:1\n231#2:907\n231#2:908\n*S KotlinDebug\n*F\n+ 1 FlowLayoutOverflow.kt\nandroidx/compose/foundation/layout/FlowLayoutOverflowState\n*L\n813#1:907\n825#1:908\n*E\n"})
public final class p {
    public static final int m = 8;

    @dza
    public final o.a a;
    public final int b;
    public final int c;
    public int d = -1;
    public int e;

    @k1b
    public fy9 f;

    @k1b
    public androidx.compose.ui.layout.t g;

    @k1b
    public fy9 h;

    @k1b
    public androidx.compose.ui.layout.t i;

    @k1b
    public tt7 j;

    @k1b
    public tt7 k;

    @k1b
    public wm6<? super Boolean, ? super Integer, ? extends fy9> l;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[o.a.values().length];
            try {
                iArr[o.a.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o.a.Clip.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[o.a.ExpandIndicator.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[o.a.ExpandOrCollapseIndicator.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public static final class b extends ah8 implements gm6<androidx.compose.ui.layout.t, u1h> {
        public final /* synthetic */ q b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(q qVar) {
            super(1);
            this.b = qVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.ui.layout.t tVar) {
            invoke2(tVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b androidx.compose.ui.layout.t tVar) {
            int iMainAxisSize;
            int iCrossAxisSize;
            if (tVar != null) {
                q qVar = this.b;
                iMainAxisSize = qVar.mainAxisSize(tVar);
                iCrossAxisSize = qVar.crossAxisSize(tVar);
            } else {
                iMainAxisSize = 0;
                iCrossAxisSize = 0;
            }
            p.this.j = tt7.m4547boximpl(tt7.m4550constructorimpl(iMainAxisSize, iCrossAxisSize));
            p.this.g = tVar;
        }
    }

    public static final class c extends ah8 implements gm6<androidx.compose.ui.layout.t, u1h> {
        public final /* synthetic */ q b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(q qVar) {
            super(1);
            this.b = qVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.ui.layout.t tVar) {
            invoke2(tVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b androidx.compose.ui.layout.t tVar) {
            int iMainAxisSize;
            int iCrossAxisSize;
            if (tVar != null) {
                q qVar = this.b;
                iMainAxisSize = qVar.mainAxisSize(tVar);
                iCrossAxisSize = qVar.crossAxisSize(tVar);
            } else {
                iMainAxisSize = 0;
                iCrossAxisSize = 0;
            }
            p.this.k = tt7.m4547boximpl(tt7.m4550constructorimpl(iMainAxisSize, iCrossAxisSize));
            p.this.i = tVar;
        }
    }

    public p(@dza o.a aVar, int i, int i2) {
        this.a = aVar;
        this.b = i;
        this.c = i2;
    }

    public static /* synthetic */ p copy$default(p pVar, o.a aVar, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            aVar = pVar.a;
        }
        if ((i3 & 2) != 0) {
            i = pVar.b;
        }
        if ((i3 & 4) != 0) {
            i2 = pVar.c;
        }
        return pVar.copy(aVar, i, i2);
    }

    @dza
    public final o.a component1$foundation_layout_release() {
        return this.a;
    }

    public final int component2$foundation_layout_release() {
        return this.b;
    }

    public final int component3$foundation_layout_release() {
        return this.c;
    }

    @dza
    public final p copy(@dza o.a aVar, int i, int i2) {
        return new p(aVar, i, i2);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0043 A[PHI: r12 r13
      0x0043: PHI (r12v10 fy9) = (r12v4 fy9), (r12v14 fy9) binds: [B:35:0x006d, B:20:0x003c] A[DONT_GENERATE, DONT_INLINE]
      0x0043: PHI (r13v3 tt7) = (r13v1 tt7), (r13v6 tt7) binds: [B:35:0x006d, B:20:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    @k1b
    public final m.a ellipsisInfo$foundation_layout_release(boolean z, int i, int i2) {
        fy9 fy9VarInvoke;
        tt7 tt7Var;
        androidx.compose.ui.layout.t tVar;
        fy9 fy9Var;
        androidx.compose.ui.layout.t tVar2;
        int i3 = a.a[this.a.ordinal()];
        if (i3 == 1 || i3 == 2) {
            return null;
        }
        if (i3 != 3 && i3 != 4) {
            throw new ixa();
        }
        if (z) {
            wm6<? super Boolean, ? super Integer, ? extends fy9> wm6Var = this.l;
            if (wm6Var == null || (fy9VarInvoke = wm6Var.invoke(Boolean.TRUE, Integer.valueOf(getNoOfItemsShown$foundation_layout_release()))) == null) {
                fy9VarInvoke = this.f;
            }
            tt7Var = this.j;
            if (this.l == null) {
                tVar = this.g;
                fy9Var = fy9VarInvoke;
                tVar2 = tVar;
            } else {
                fy9Var = fy9VarInvoke;
                tVar2 = null;
            }
        } else {
            if (i < this.b - 1 || i2 < this.c) {
                fy9VarInvoke = null;
            } else {
                wm6<? super Boolean, ? super Integer, ? extends fy9> wm6Var2 = this.l;
                if (wm6Var2 == null || (fy9VarInvoke = wm6Var2.invoke(Boolean.FALSE, Integer.valueOf(getNoOfItemsShown$foundation_layout_release()))) == null) {
                    fy9VarInvoke = this.h;
                }
            }
            tt7Var = this.k;
            if (this.l == null) {
                tVar = this.i;
                fy9Var = fy9VarInvoke;
                tVar2 = tVar;
            } else {
                fy9Var = fy9VarInvoke;
                tVar2 = null;
            }
        }
        if (fy9Var == null) {
            return null;
        }
        t08.checkNotNull(tt7Var);
        return new m.a(fy9Var, tVar2, tt7Var.m4558unboximpl(), false, 8, null);
    }

    @k1b
    /* JADX INFO: renamed from: ellipsisSize-F35zm-w$foundation_layout_release, reason: not valid java name */
    public final tt7 m399ellipsisSizeF35zmw$foundation_layout_release(boolean z, int i, int i2) {
        int i3 = a.a[this.a.ordinal()];
        if (i3 == 1 || i3 == 2) {
            return null;
        }
        if (i3 == 3) {
            if (z) {
                return this.j;
            }
            return null;
        }
        if (i3 != 4) {
            throw new ixa();
        }
        if (z) {
            return this.j;
        }
        if (i + 1 < this.b || i2 < this.c) {
            return null;
        }
        return this.k;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.a == pVar.a && this.b == pVar.b && this.c == pVar.c;
    }

    public final int getItemCount$foundation_layout_release() {
        return this.e;
    }

    public final int getItemShown$foundation_layout_release() {
        return this.d;
    }

    public final int getMinCrossAxisSizeToShowCollapse$foundation_layout_release() {
        return this.c;
    }

    public final int getMinLinesToShowCollapse$foundation_layout_release() {
        return this.b;
    }

    public final int getNoOfItemsShown$foundation_layout_release() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        throw new IllegalStateException("Accessing noOfItemsShown before it is set. Are you calling this in the Composition phase, rather than in the draw phase? Consider our samples on how to use it during the draw phase or consider using ContextualFlowRow/ContextualFlowColumn which initializes this method in the composition phase.");
    }

    @dza
    public final o.a getType$foundation_layout_release() {
        return this.a;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + Integer.hashCode(this.b)) * 31) + Integer.hashCode(this.c);
    }

    public final void setItemCount$foundation_layout_release(int i) {
        this.e = i;
    }

    public final void setItemShown$foundation_layout_release(int i) {
        this.d = i;
    }

    /* JADX INFO: renamed from: setOverflowMeasurables--hBUhpc$foundation_layout_release, reason: not valid java name */
    public final void m401setOverflowMeasurableshBUhpc$foundation_layout_release(@k1b l08 l08Var, @k1b l08 l08Var2, boolean z, long j) {
        long jM5532constructorimpl = yqb.m5532constructorimpl(j, z ? xj8.Horizontal : xj8.Vertical);
        if (l08Var != null) {
            int iMainAxisMin = n.mainAxisMin(l08Var, z, ku2.m2961getMaxHeightimpl(jM5532constructorimpl));
            this.j = tt7.m4547boximpl(tt7.m4550constructorimpl(iMainAxisMin, n.crossAxisMin(l08Var, z, iMainAxisMin)));
            this.f = l08Var instanceof fy9 ? (fy9) l08Var : null;
            this.g = null;
        }
        if (l08Var2 != null) {
            int iMainAxisMin2 = n.mainAxisMin(l08Var2, z, ku2.m2961getMaxHeightimpl(jM5532constructorimpl));
            this.k = tt7.m4547boximpl(tt7.m4550constructorimpl(iMainAxisMin2, n.crossAxisMin(l08Var2, z, iMainAxisMin2)));
            this.h = l08Var2 instanceof fy9 ? (fy9) l08Var2 : null;
            this.i = null;
        }
    }

    /* JADX INFO: renamed from: setOverflowMeasurables-VKLhPVY$foundation_layout_release, reason: not valid java name */
    public final void m402setOverflowMeasurablesVKLhPVY$foundation_layout_release(@dza q qVar, long j, @dza wm6<? super Boolean, ? super Integer, ? extends fy9> wm6Var) {
        this.d = 0;
        this.l = wm6Var;
        m400setOverflowMeasurableshBUhpc$foundation_layout_release(qVar, wm6Var.invoke(Boolean.TRUE, 0), wm6Var.invoke(Boolean.FALSE, 0), j);
    }

    @dza
    public String toString() {
        return "FlowLayoutOverflowState(type=" + this.a + ", minLinesToShowCollapse=" + this.b + ", minCrossAxisSizeToShowCollapse=" + this.c + ')';
    }

    /* JADX INFO: renamed from: setOverflowMeasurables--hBUhpc$foundation_layout_release, reason: not valid java name */
    public final void m400setOverflowMeasurableshBUhpc$foundation_layout_release(@dza q qVar, @k1b fy9 fy9Var, @k1b fy9 fy9Var2, long j) {
        xj8 xj8Var = qVar.isHorizontal() ? xj8.Horizontal : xj8.Vertical;
        long jM5545toBoxConstraintsOenEA2s = yqb.m5545toBoxConstraintsOenEA2s(yqb.m5534copyyUG9Ft0$default(yqb.m5532constructorimpl(j, xj8Var), 0, 0, 0, 0, 10, null), xj8Var);
        if (fy9Var != null) {
            n.m397measureAndCacherqJ1uqs(fy9Var, qVar, jM5545toBoxConstraintsOenEA2s, new b(qVar));
            this.f = fy9Var;
        }
        if (fy9Var2 != null) {
            n.m397measureAndCacherqJ1uqs(fy9Var2, qVar, jM5545toBoxConstraintsOenEA2s, new c(qVar));
            this.h = fy9Var2;
        }
    }
}
