package defpackage;

import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ds4 implements iy9 {

    @dza
    public static final ds4 a = new ds4();

    @dza
    public static final gm6<t.a, u1h> b = a.a;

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

    private ds4() {
    }

    @Override // defpackage.iy9
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo188measure3p2s80s(@dza n nVar, @dza List<? extends fy9> list, long j) {
        return n.layout$default(nVar, ku2.m2962getMaxWidthimpl(j), ku2.m2961getMaxHeightimpl(j), null, b, 4, null);
    }
}
