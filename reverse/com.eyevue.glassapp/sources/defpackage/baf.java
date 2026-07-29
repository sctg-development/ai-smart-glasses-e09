package defpackage;

import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class baf implements iy9 {

    @dza
    public static final baf a = new baf();

    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
        }
    }

    private baf() {
    }

    @Override // defpackage.iy9
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo188measure3p2s80s(@dza n nVar, @dza List<? extends fy9> list, long j) {
        return n.layout$default(nVar, ku2.m2960getHasFixedWidthimpl(j) ? ku2.m2962getMaxWidthimpl(j) : 0, ku2.m2959getHasFixedHeightimpl(j) ? ku2.m2961getMaxHeightimpl(j) : 0, null, a.a, 4, null);
    }
}
