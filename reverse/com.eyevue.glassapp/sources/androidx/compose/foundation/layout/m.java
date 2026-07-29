package androidx.compose.foundation.layout;

import defpackage.ddf;
import defpackage.dza;
import defpackage.fy9;
import defpackage.k1b;
import defpackage.ku2;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.tt7;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nFlowLayoutBuildingBlocks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayoutBuildingBlocks.kt\nandroidx/compose/foundation/layout/FlowLayoutBuildingBlocks\n+ 2 RowColumnImpl.kt\nandroidx/compose/foundation/layout/OrientationIndependentConstraints\n*L\n1#1,197:1\n229#2:198\n229#2:199\n*S KotlinDebug\n*F\n+ 1 FlowLayoutBuildingBlocks.kt\nandroidx/compose/foundation/layout/FlowLayoutBuildingBlocks\n*L\n119#1:198\n173#1:199\n*E\n"})
public final class m {
    public static final int g = 8;
    public final int a;

    @dza
    public final p b;
    public final long c;
    public final int d;
    public final int e;
    public final int f;

    @ddf(parameters = 0)
    public static final class a {
        public static final int e = 8;

        @dza
        public final fy9 a;

        @k1b
        public final androidx.compose.ui.layout.t b;
        public final long c;
        public boolean d;

        public /* synthetic */ a(fy9 fy9Var, androidx.compose.ui.layout.t tVar, long j, boolean z, oo3 oo3Var) {
            this(fy9Var, tVar, j, z);
        }

        @dza
        public final fy9 getEllipsis() {
            return this.a;
        }

        /* JADX INFO: renamed from: getEllipsisSize-OO21N7I, reason: not valid java name */
        public final long m395getEllipsisSizeOO21N7I() {
            return this.c;
        }

        public final boolean getPlaceEllipsisOnLastContentLine() {
            return this.d;
        }

        @k1b
        public final androidx.compose.ui.layout.t getPlaceable() {
            return this.b;
        }

        public final void setPlaceEllipsisOnLastContentLine(boolean z) {
            this.d = z;
        }

        private a(fy9 fy9Var, androidx.compose.ui.layout.t tVar, long j, boolean z) {
            this.a = fy9Var;
            this.b = tVar;
            this.c = j;
            this.d = z;
        }

        public /* synthetic */ a(fy9 fy9Var, androidx.compose.ui.layout.t tVar, long j, boolean z, int i, oo3 oo3Var) {
            this(fy9Var, tVar, j, (i & 8) != 0 ? true : z, null);
        }
    }

    @ddf(parameters = 1)
    public static final class b {
        public static final int c = 0;
        public final boolean a;
        public final boolean b;

        /* JADX WARN: Illegal instructions before constructor call */
        public b() {
            boolean z = false;
            this(z, z, 3, null);
        }

        public final boolean isLastItemInContainer() {
            return this.b;
        }

        public final boolean isLastItemInLine() {
            return this.a;
        }

        public b(boolean z, boolean z2) {
            this.a = z;
            this.b = z2;
        }

        public /* synthetic */ b(boolean z, boolean z2, int i, oo3 oo3Var) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2);
        }
    }

    public /* synthetic */ m(int i, p pVar, long j, int i2, int i3, int i4, oo3 oo3Var) {
        this(i, pVar, j, i2, i3, i4);
    }

    @k1b
    public final a getWrapEllipsisInfo(@dza b bVar, boolean z, int i, int i2, int i3, int i4) {
        a aVarEllipsisInfo$foundation_layout_release;
        if (!bVar.isLastItemInContainer() || (aVarEllipsisInfo$foundation_layout_release = this.b.ellipsisInfo$foundation_layout_release(z, i, i2)) == null) {
            return null;
        }
        aVarEllipsisInfo$foundation_layout_release.setPlaceEllipsisOnLastContentLine(i >= 0 && (i4 == 0 || (i3 - tt7.m4554getFirstimpl(aVarEllipsisInfo$foundation_layout_release.m395getEllipsisSizeOO21N7I()) >= 0 && i4 < this.a)));
        return aVarEllipsisInfo$foundation_layout_release;
    }

    @dza
    /* JADX INFO: renamed from: getWrapInfo-OpUlnko, reason: not valid java name */
    public final b m394getWrapInfoOpUlnko(boolean z, int i, long j, @k1b tt7 tt7Var, int i2, int i3, int i4, boolean z2, boolean z3) {
        int i5 = i3 + i4;
        if (tt7Var == null) {
            return new b(true, true);
        }
        if (this.b.getType$foundation_layout_release() != o.a.Visible && (i2 >= this.d || tt7.m4555getSecondimpl(j) - tt7.m4555getSecondimpl(tt7Var.m4558unboximpl()) < 0)) {
            return new b(true, true);
        }
        if (i != 0 && (i >= this.a || tt7.m4554getFirstimpl(j) - tt7.m4554getFirstimpl(tt7Var.m4558unboximpl()) < 0)) {
            return z2 ? new b(true, true) : new b(true, m394getWrapInfoOpUlnko(z, 0, tt7.m4550constructorimpl(ku2.m2962getMaxWidthimpl(this.c), (tt7.m4555getSecondimpl(j) - this.f) - i4), tt7.m4547boximpl(tt7.m4550constructorimpl(tt7.m4554getFirstimpl(tt7Var.m4558unboximpl()) - this.e, tt7.m4555getSecondimpl(tt7Var.m4558unboximpl()))), i2 + 1, i5, 0, true, false).isLastItemInContainer());
        }
        int iMax = i3 + Math.max(i4, tt7.m4555getSecondimpl(tt7Var.m4558unboximpl()));
        tt7 tt7VarM399ellipsisSizeF35zmw$foundation_layout_release = z3 ? null : this.b.m399ellipsisSizeF35zmw$foundation_layout_release(z, i2, iMax);
        if (tt7VarM399ellipsisSizeF35zmw$foundation_layout_release != null) {
            tt7VarM399ellipsisSizeF35zmw$foundation_layout_release.m4558unboximpl();
            if (i + 1 >= this.a || ((tt7.m4554getFirstimpl(j) - tt7.m4554getFirstimpl(tt7Var.m4558unboximpl())) - this.e) - tt7.m4554getFirstimpl(tt7VarM399ellipsisSizeF35zmw$foundation_layout_release.m4558unboximpl()) < 0) {
                if (z3) {
                    return new b(true, true);
                }
                b bVarM394getWrapInfoOpUlnko = m394getWrapInfoOpUlnko(false, 0, tt7.m4550constructorimpl(ku2.m2962getMaxWidthimpl(this.c), (tt7.m4555getSecondimpl(j) - this.f) - Math.max(i4, tt7.m4555getSecondimpl(tt7Var.m4558unboximpl()))), tt7VarM399ellipsisSizeF35zmw$foundation_layout_release, i2 + 1, iMax, 0, true, true);
                return new b(bVarM394getWrapInfoOpUlnko.isLastItemInContainer(), bVarM394getWrapInfoOpUlnko.isLastItemInContainer());
            }
        }
        return new b(false, false);
    }

    private m(int i, p pVar, long j, int i2, int i3, int i4) {
        this.a = i;
        this.b = pVar;
        this.c = j;
        this.d = i2;
        this.e = i3;
        this.f = i4;
    }
}
