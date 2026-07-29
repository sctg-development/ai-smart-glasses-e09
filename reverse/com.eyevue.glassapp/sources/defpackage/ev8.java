package defpackage;

import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ev8 implements iy9 {

    @dza
    public final dm6<Boolean> a;

    @p9f({"SMAP\nBasicText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/LinksTextMeasurePolicy$measure$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,606:1\n33#2,6:607\n*S KotlinDebug\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/LinksTextMeasurePolicy$measure$1\n*L\n436#1:607,6\n*E\n"})
    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ List<fy9> a;
        public final /* synthetic */ ev8 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends fy9> list, ev8 ev8Var) {
            super(1);
            this.a = list;
            this.b = ev8Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            List listMeasureWithTextRangeMeasureConstraints = fu0.measureWithTextRangeMeasureConstraints(this.a, this.b.a);
            if (listMeasureWithTextRangeMeasureConstraints != null) {
                int size = listMeasureWithTextRangeMeasureConstraints.size();
                for (int i = 0; i < size; i++) {
                    zvb zvbVar = (zvb) listMeasureWithTextRangeMeasureConstraints.get(i);
                    t tVar = (t) zvbVar.component1();
                    dm6 dm6Var = (dm6) zvbVar.component2();
                    t.a.m684place70tqf50$default(aVar, tVar, dm6Var != null ? ((gu7) dm6Var.invoke()).m2088unboximpl() : gu7.b.m2089getZeronOccac(), 0.0f, 2, null);
                }
            }
        }
    }

    public ev8(@dza dm6<Boolean> dm6Var) {
        this.a = dm6Var;
    }

    @Override // defpackage.iy9
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo188measure3p2s80s(@dza n nVar, @dza List<? extends fy9> list, long j) {
        return n.layout$default(nVar, ku2.m2962getMaxWidthimpl(j), ku2.m2961getMaxHeightimpl(j), null, new a(list, this), 4, null);
    }
}
