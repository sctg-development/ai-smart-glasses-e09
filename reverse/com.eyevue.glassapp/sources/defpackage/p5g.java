package defpackage;

import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nBasicText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/TextMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,606:1\n235#2,3:607\n33#2,4:610\n238#2,2:614\n38#2:616\n240#2:617\n298#2,3:618\n69#2,4:621\n301#2:625\n302#2:628\n74#2:629\n303#2:630\n235#2,3:631\n33#2,4:634\n238#2,2:638\n38#2:640\n240#2:641\n26#3:626\n1#4:627\n*S KotlinDebug\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/TextMeasurePolicy\n*L\n382#1:607,3\n382#1:610,4\n382#1:614,2\n382#1:616\n382#1:617\n385#1:618,3\n385#1:621,4\n385#1:625\n385#1:628\n385#1:629\n385#1:630\n402#1:631,3\n402#1:634,4\n402#1:638,2\n402#1:640\n402#1:641\n396#1:626\n385#1:627\n*E\n"})
public final class p5g implements iy9 {

    @dza
    public final dm6<Boolean> a;

    @dza
    public final dm6<List<ocd>> b;

    @p9f({"SMAP\nBasicText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/TextMeasurePolicy$measure$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,606:1\n33#2,6:607\n33#2,6:613\n*S KotlinDebug\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/TextMeasurePolicy$measure$1\n*L\n412#1:607,6\n416#1:613,6\n*E\n"})
    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ List<zvb<t, gu7>> a;
        public final /* synthetic */ List<zvb<t, dm6<gu7>>> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends zvb<? extends t, gu7>> list, List<? extends zvb<? extends t, ? extends dm6<gu7>>> list2) {
            super(1);
            this.a = list;
            this.b = list2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            List<zvb<t, gu7>> list = this.a;
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    zvb<t, gu7> zvbVar = list.get(i);
                    t.a.m684place70tqf50$default(aVar, zvbVar.component1(), zvbVar.component2().m2088unboximpl(), 0.0f, 2, null);
                }
            }
            List<zvb<t, dm6<gu7>>> list2 = this.b;
            if (list2 != null) {
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    zvb<t, dm6<gu7>> zvbVar2 = list2.get(i2);
                    t tVarComponent1 = zvbVar2.component1();
                    dm6<gu7> dm6VarComponent2 = zvbVar2.component2();
                    t.a.m684place70tqf50$default(aVar, tVarComponent1, dm6VarComponent2 != null ? dm6VarComponent2.invoke().m2088unboximpl() : gu7.b.m2089getZeronOccac(), 0.0f, 2, null);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p5g(@dza dm6<Boolean> dm6Var, @dza dm6<? extends List<ocd>> dm6Var2) {
        this.a = dm6Var;
        this.b = dm6Var2;
    }

    @Override // defpackage.iy9
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo188measure3p2s80s(@dza n nVar, @dza List<? extends fy9> list, long j) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            fy9 fy9Var = list.get(i);
            if (!(fy9Var.getParentData() instanceof i6g)) {
                arrayList.add(fy9Var);
            }
        }
        List<ocd> listInvoke = this.b.invoke();
        ArrayList arrayList2 = null;
        if (listInvoke != null) {
            ArrayList arrayList3 = new ArrayList(listInvoke.size());
            int size2 = listInvoke.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ocd ocdVar = listInvoke.get(i2);
                zvb zvbVar = ocdVar != null ? new zvb(((fy9) arrayList.get(i2)).mo1911measureBRTryo0(nu2.Constraints$default(0, (int) Math.floor(ocdVar.getWidth()), 0, (int) Math.floor(ocdVar.getHeight()), 5, null)), gu7.m2070boximpl(hu7.IntOffset(Math.round(ocdVar.getLeft()), Math.round(ocdVar.getTop())))) : null;
                if (zvbVar != null) {
                    arrayList3.add(zvbVar);
                }
            }
            arrayList2 = arrayList3;
        }
        ArrayList arrayList4 = new ArrayList(list.size());
        int size3 = list.size();
        for (int i3 = 0; i3 < size3; i3++) {
            fy9 fy9Var2 = list.get(i3);
            if (fy9Var2.getParentData() instanceof i6g) {
                arrayList4.add(fy9Var2);
            }
        }
        return n.layout$default(nVar, ku2.m2962getMaxWidthimpl(j), ku2.m2961getMaxHeightimpl(j), null, new a(arrayList2, fu0.measureWithTextRangeMeasureConstraints(arrayList4, this.a)), 4, null);
    }
}
