package defpackage;

import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import androidx.mediarouter.media.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSimpleLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleLayout.kt\nandroidx/compose/foundation/text/selection/SimpleLayoutKt\n+ 2 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 3 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 4 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,53:1\n78#2,6:54\n85#2,4:69\n89#2,2:79\n93#2:84\n368#3,9:60\n377#3,3:81\n4032#4,6:73\n*S KotlinDebug\n*F\n+ 1 SimpleLayout.kt\nandroidx/compose/foundation/text/selection/SimpleLayoutKt\n*L\n33#1:54,6\n33#1:69,4\n33#1:79,2\n33#1:84\n33#1:60,9\n33#1:81,3\n33#1:73,6\n*E\n"})
public final class twe {

    @p9f({"SMAP\nSimpleLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleLayout.kt\nandroidx/compose/foundation/text/selection/SimpleLayoutKt$SimpleLayout$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,53:1\n151#2,3:54\n33#2,4:57\n154#2,2:61\n38#2:63\n156#2:64\n256#2,3:65\n33#2,4:68\n259#2,2:72\n38#2:74\n261#2:75\n256#2,3:76\n33#2,4:79\n259#2,2:83\n38#2:85\n261#2:86\n*S KotlinDebug\n*F\n+ 1 SimpleLayout.kt\nandroidx/compose/foundation/text/selection/SimpleLayoutKt$SimpleLayout$1\n*L\n34#1:54,3\n34#1:57,4\n34#1:61,2\n34#1:63\n34#1:64\n38#1:65,3\n38#1:68,4\n38#1:72,2\n38#1:74\n38#1:75\n42#1:76,3\n42#1:79,4\n42#1:83,2\n42#1:85\n42#1:86\n*E\n"})
    public static final class a implements iy9 {
        public static final a a = new a();

        /* JADX INFO: renamed from: twe$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nSimpleLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleLayout.kt\nandroidx/compose/foundation/text/selection/SimpleLayoutKt$SimpleLayout$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,53:1\n33#2,6:54\n*S KotlinDebug\n*F\n+ 1 SimpleLayout.kt\nandroidx/compose/foundation/text/selection/SimpleLayoutKt$SimpleLayout$1$1\n*L\n47#1:54,6\n*E\n"})
        public static final class C0700a extends ah8 implements gm6<t.a, u1h> {
            public final /* synthetic */ List<t> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0700a(List<? extends t> list) {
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
                    t.a.place$default(aVar, list.get(i), 0, 0, 0.0f, 4, null);
                }
            }
        }

        @Override // defpackage.iy9
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final jy9 mo188measure3p2s80s(@dza n nVar, @dza List<? extends fy9> list, long j) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            Integer numValueOf = 0;
            for (int i = 0; i < size; i++) {
                arrayList.add(list.get(i).mo1911measureBRTryo0(j));
            }
            int size2 = arrayList.size();
            Integer numValueOf2 = numValueOf;
            for (int i2 = 0; i2 < size2; i2++) {
                numValueOf2 = Integer.valueOf(Math.max(numValueOf2.intValue(), ((t) arrayList.get(i2)).getWidth()));
            }
            int iIntValue = numValueOf2.intValue();
            int size3 = arrayList.size();
            for (int i3 = 0; i3 < size3; i3++) {
                numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), ((t) arrayList.get(i3)).getHeight()));
            }
            return n.layout$default(nVar, iIntValue, numValueOf.intValue(), null, new C0700a(arrayList), 4, null);
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ e a;
        public final /* synthetic */ wm6<jm2, Integer, u1h> b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(e eVar, wm6<? super jm2, ? super Integer, u1h> wm6Var, int i, int i2) {
            super(2);
            this.a = eVar;
            this.b = wm6Var;
            this.c = i;
            this.d = i2;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            twe.SimpleLayout(this.a, this.b, jm2Var, oad.updateChangedFlags(this.c | 1), this.d);
        }
    }

    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    public static final void SimpleLayout(@k1b e eVar, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var, @k1b jm2 jm2Var, int i, int i2) {
        int i3;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-2105228848);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (jm2VarStartRestartGroup.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= jm2VarStartRestartGroup.changedInstance(wm6Var) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                eVar = e.m0;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-2105228848, i3, -1, "androidx.compose.foundation.text.selection.SimpleLayout (SimpleLayout.kt:31)");
            }
            a aVar = a.a;
            int i5 = ((i3 >> 3) & 14) | 384 | ((i3 << 3) & 112);
            int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, 0);
            wn2 currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
            e eVarMaterializeModifier = c.materializeModifier(jm2VarStartRestartGroup, eVar);
            hm2.a aVar2 = hm2.p;
            dm6<hm2> constructor = aVar2.getConstructor();
            int i6 = ((i5 << 6) & j.b) | 6;
            if (jm2VarStartRestartGroup.getApplier() == null) {
                nl2.invalidApplier();
            }
            jm2VarStartRestartGroup.startReusableNode();
            if (jm2VarStartRestartGroup.getInserting()) {
                jm2VarStartRestartGroup.createNode(constructor);
            } else {
                jm2VarStartRestartGroup.useNode();
            }
            jm2 jm2VarM2420constructorimpl = j5h.m2420constructorimpl(jm2VarStartRestartGroup);
            j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar, aVar2.getSetMeasurePolicy());
            j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar2.getSetResolvedCompositionLocals());
            wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar2.getSetCompositeKeyHash();
            if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
            }
            j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar2.getSetModifier());
            wm6Var.invoke(jm2VarStartRestartGroup, Integer.valueOf((i6 >> 6) & 14));
            jm2VarStartRestartGroup.endNode();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(eVar, wm6Var, i, i2));
        }
    }
}
