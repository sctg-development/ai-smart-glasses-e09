package androidx.compose.ui.layout;

import defpackage.ah8;
import defpackage.ddf;
import defpackage.dza;
import defpackage.fy9;
import defpackage.gm6;
import defpackage.jy9;
import defpackage.ku2;
import defpackage.nu2;
import defpackage.p9f;
import defpackage.qj8;
import defpackage.u1h;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nRootMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootMeasurePolicy.kt\nandroidx/compose/ui/layout/RootMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,68:1\n151#2,3:69\n33#2,4:72\n154#2,2:76\n38#2:78\n156#2:79\n33#2,6:80\n*S KotlinDebug\n*F\n+ 1 RootMeasurePolicy.kt\nandroidx/compose/ui/layout/RootMeasurePolicy\n*L\n47#1:69,3\n47#1:72,4\n47#1:76,2\n47#1:78\n47#1:79\n52#1:80,6\n*E\n"})
public final class v extends qj8.f {

    @dza
    public static final v c = new v();
    public static final int d = 0;

    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }
    }

    public static final class b extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(t tVar) {
            super(1);
            this.a = tVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            t.a.placeRelativeWithLayer$default(aVar, this.a, 0, 0, 0.0f, (gm6) null, 12, (Object) null);
        }
    }

    @p9f({"SMAP\nRootMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RootMeasurePolicy.kt\nandroidx/compose/ui/layout/RootMeasurePolicy$measure$4\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,68:1\n33#2,6:69\n*S KotlinDebug\n*F\n+ 1 RootMeasurePolicy.kt\nandroidx/compose/ui/layout/RootMeasurePolicy$measure$4\n*L\n60#1:69,6\n*E\n"})
    public static final class c extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ List<t> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends t> list) {
            super(1);
            this.a = list;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            List<t> list = this.a;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                t.a.placeRelativeWithLayer$default(aVar, list.get(i), 0, 0, 0.0f, (gm6) null, 12, (Object) null);
            }
        }
    }

    private v() {
        super("Undefined intrinsics block and it is required");
    }

    @Override // defpackage.iy9
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo188measure3p2s80s(@dza n nVar, @dza List<? extends fy9> list, long j) {
        if (list.isEmpty()) {
            return n.layout$default(nVar, ku2.m2964getMinWidthimpl(j), ku2.m2963getMinHeightimpl(j), null, a.a, 4, null);
        }
        if (list.size() == 1) {
            t tVarMo1911measureBRTryo0 = list.get(0).mo1911measureBRTryo0(j);
            return n.layout$default(nVar, nu2.m3483constrainWidthK40F9xA(j, tVarMo1911measureBRTryo0.getWidth()), nu2.m3482constrainHeightK40F9xA(j, tVarMo1911measureBRTryo0.getHeight()), null, new b(tVarMo1911measureBRTryo0), 4, null);
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(list.get(i).mo1911measureBRTryo0(j));
        }
        int size2 = arrayList.size();
        int iMax = 0;
        int iMax2 = 0;
        for (int i2 = 0; i2 < size2; i2++) {
            t tVar = (t) arrayList.get(i2);
            iMax = Math.max(tVar.getWidth(), iMax);
            iMax2 = Math.max(tVar.getHeight(), iMax2);
        }
        return n.layout$default(nVar, nu2.m3483constrainWidthK40F9xA(j, iMax), nu2.m3482constrainHeightK40F9xA(j, iMax2), null, new c(arrayList), 4, null);
    }
}
