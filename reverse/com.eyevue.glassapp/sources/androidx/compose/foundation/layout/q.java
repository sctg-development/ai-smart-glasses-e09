package androidx.compose.foundation.layout;

import defpackage.ah8;
import defpackage.dza;
import defpackage.gm6;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.t08;
import defpackage.ti8;
import defpackage.ttd;
import defpackage.u1h;
import defpackage.utd;
import defpackage.wtd;

/* JADX INFO: loaded from: classes.dex */
public interface q extends utd {

    public static final class a extends ah8 implements gm6<androidx.compose.ui.layout.t.a, u1h> {
        public final /* synthetic */ androidx.compose.ui.layout.n C;
        public final /* synthetic */ int F;
        public final /* synthetic */ int[] H;
        public final /* synthetic */ int[] a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;
        public final /* synthetic */ androidx.compose.ui.layout.t[] e;
        public final /* synthetic */ q f;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int[] iArr, int i, int i2, int i3, androidx.compose.ui.layout.t[] tVarArr, q qVar, int i4, androidx.compose.ui.layout.n nVar, int i5, int[] iArr2) {
            super(1);
            this.a = iArr;
            this.b = i;
            this.c = i2;
            this.d = i3;
            this.e = tVarArr;
            this.f = qVar;
            this.m = i4;
            this.C = nVar;
            this.F = i5;
            this.H = iArr2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(androidx.compose.ui.layout.t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza androidx.compose.ui.layout.t.a aVar) {
            int[] iArr = this.a;
            int i = iArr != null ? iArr[this.b] : 0;
            for (int i2 = this.c; i2 < this.d; i2++) {
                androidx.compose.ui.layout.t tVar = this.e[i2];
                t08.checkNotNull(tVar);
                int crossAxisPosition = this.f.getCrossAxisPosition(tVar, ttd.getRowColumnParentData(tVar), this.m, this.C.getLayoutDirection(), this.F) + i;
                if (this.f.isHorizontal()) {
                    androidx.compose.ui.layout.t.a.place$default(aVar, tVar, this.H[i2 - this.c], crossAxisPosition, 0.0f, 4, null);
                } else {
                    androidx.compose.ui.layout.t.a.place$default(aVar, tVar, crossAxisPosition, this.H[i2 - this.c], 0.0f, 4, null);
                }
            }
        }
    }

    @Override // defpackage.utd
    /* JADX INFO: renamed from: createConstraints-xF2OJ5Q */
    default long mo349createConstraintsxF2OJ5Q(int i, int i2, int i3, int i4, boolean z) {
        return isHorizontal() ? z.createRowConstraints(z, i, i2, i3, i4) : f.createColumnConstraints(z, i, i2, i3, i4);
    }

    @Override // defpackage.utd
    default int crossAxisSize(@dza androidx.compose.ui.layout.t tVar) {
        return isHorizontal() ? tVar.getMeasuredHeight() : tVar.getMeasuredWidth();
    }

    @dza
    k getCrossAxisAlignment();

    default int getCrossAxisPosition(@dza androidx.compose.ui.layout.t tVar, @k1b wtd wtdVar, int i, @dza ti8 ti8Var, int i2) {
        k crossAxisAlignment;
        if (wtdVar == null || (crossAxisAlignment = wtdVar.getCrossAxisAlignment()) == null) {
            crossAxisAlignment = getCrossAxisAlignment();
        }
        int iCrossAxisSize = i - crossAxisSize(tVar);
        if (isHorizontal()) {
            ti8Var = ti8.Ltr;
        }
        return crossAxisAlignment.align$foundation_layout_release(iCrossAxisSize, ti8Var, tVar, i2);
    }

    @dza
    c.e getHorizontalArrangement();

    @dza
    c.m getVerticalArrangement();

    boolean isHorizontal();

    @Override // defpackage.utd
    default int mainAxisSize(@dza androidx.compose.ui.layout.t tVar) {
        return isHorizontal() ? tVar.getMeasuredWidth() : tVar.getMeasuredHeight();
    }

    @Override // defpackage.utd
    @dza
    default jy9 placeHelper(@dza androidx.compose.ui.layout.t[] tVarArr, @dza androidx.compose.ui.layout.n nVar, int i, @dza int[] iArr, int i2, int i3, @k1b int[] iArr2, int i4, int i5, int i6) {
        int i7;
        int i8;
        if (isHorizontal()) {
            i8 = i2;
            i7 = i3;
        } else {
            i7 = i2;
            i8 = i3;
        }
        return androidx.compose.ui.layout.n.layout$default(nVar, i8, i7, null, new a(iArr2, i4, i5, i6, tVarArr, this, i3, nVar, i, iArr), 4, null);
    }

    @Override // defpackage.utd
    default void populateMainAxisPositions(int i, @dza int[] iArr, @dza int[] iArr2, @dza androidx.compose.ui.layout.n nVar) {
        if (isHorizontal()) {
            getHorizontalArrangement().arrange(nVar, i, iArr, nVar.getLayoutDirection(), iArr2);
        } else {
            getVerticalArrangement().arrange(nVar, i, iArr, iArr2);
        }
    }
}
