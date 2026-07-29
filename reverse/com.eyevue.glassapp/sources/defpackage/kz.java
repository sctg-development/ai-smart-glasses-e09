package defpackage;

import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAnnotatedStringResolveInlineContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedStringResolveInlineContent.kt\nandroidx/compose/foundation/text/AnnotatedStringResolveInlineContentKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,89:1\n33#2,6:90\n33#2,4:96\n38#2:134\n78#3:100\n76#3,8:101\n85#3,4:118\n89#3,2:128\n93#3:133\n368#4,9:109\n377#4,3:130\n4032#5,6:122\n*S KotlinDebug\n*F\n+ 1 AnnotatedStringResolveInlineContent.kt\nandroidx/compose/foundation/text/AnnotatedStringResolveInlineContentKt\n*L\n46#1:90,6\n75#1:96,4\n75#1:134\n76#1:100\n76#1:101,8\n76#1:118,4\n76#1:128,2\n76#1:133\n76#1:109,9\n76#1:130,3\n76#1:122,6\n*E\n"})
public final class kz {

    @dza
    public static final zvb<List<iz.c<efc>>, List<iz.c<an6<String, jm2, Integer, u1h>>>> a = new zvb<>(t82.emptyList(), t82.emptyList());

    @p9f({"SMAP\nAnnotatedStringResolveInlineContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedStringResolveInlineContent.kt\nandroidx/compose/foundation/text/AnnotatedStringResolveInlineContentKt$InlineChildren$1$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,89:1\n151#2,3:90\n33#2,4:93\n154#2,2:97\n38#2:99\n156#2:100\n*S KotlinDebug\n*F\n+ 1 AnnotatedStringResolveInlineContent.kt\nandroidx/compose/foundation/text/AnnotatedStringResolveInlineContentKt$InlineChildren$1$2\n*L\n79#1:90,3\n79#1:93,4\n79#1:97,2\n79#1:99\n79#1:100\n*E\n"})
    public static final class a implements iy9 {
        public static final a a = new a();

        /* JADX INFO: renamed from: kz$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nAnnotatedStringResolveInlineContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatedStringResolveInlineContent.kt\nandroidx/compose/foundation/text/AnnotatedStringResolveInlineContentKt$InlineChildren$1$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,89:1\n33#2,6:90\n*S KotlinDebug\n*F\n+ 1 AnnotatedStringResolveInlineContent.kt\nandroidx/compose/foundation/text/AnnotatedStringResolveInlineContentKt$InlineChildren$1$2$1\n*L\n81#1:90,6\n*E\n"})
        public static final class C0480a extends ah8 implements gm6<t.a, u1h> {
            public final /* synthetic */ List<t> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0480a(List<? extends t> list) {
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
                    t.a.placeRelative$default(aVar, list.get(i), 0, 0, 0.0f, 4, null);
                }
            }
        }

        @Override // defpackage.iy9
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final jy9 mo188measure3p2s80s(@dza n nVar, @dza List<? extends fy9> list, long j) {
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                arrayList.add(list.get(i).mo1911measureBRTryo0(j));
            }
            return n.layout$default(nVar, ku2.m2962getMaxWidthimpl(j), ku2.m2961getMaxHeightimpl(j), null, new C0480a(arrayList), 4, null);
        }
    }

    public static final class b extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ iz a;
        public final /* synthetic */ List<iz.c<an6<String, jm2, Integer, u1h>>> b;
        public final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(iz izVar, List<iz.c<an6<String, jm2, Integer, u1h>>> list, int i) {
            super(2);
            this.a = izVar;
            this.b = list;
            this.c = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            kz.InlineChildren(this.a, this.b, jm2Var, oad.updateChangedFlags(this.c | 1));
        }
    }

    @sk2(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @rk2
    public static final void InlineChildren(@dza iz izVar, @dza List<iz.c<an6<String, jm2, Integer, u1h>>> list, @k1b jm2 jm2Var, int i) {
        int i2;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-1794596951);
        if ((i & 6) == 0) {
            i2 = (jm2VarStartRestartGroup.changed(izVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= jm2VarStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1794596951, i2, -1, "androidx.compose.foundation.text.InlineChildren (AnnotatedStringResolveInlineContent.kt:73)");
            }
            int size = list.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                iz.c<an6<String, jm2, Integer, u1h>> cVar = list.get(i4);
                an6<String, jm2, Integer, u1h> an6VarComponent1 = cVar.component1();
                int iComponent2 = cVar.component2();
                int iComponent3 = cVar.component3();
                a aVar = a.a;
                e.a aVar2 = e.m0;
                int currentCompositeKeyHash = nl2.getCurrentCompositeKeyHash(jm2VarStartRestartGroup, i3);
                wn2 currentCompositionLocalMap = jm2VarStartRestartGroup.getCurrentCompositionLocalMap();
                e eVarMaterializeModifier = c.materializeModifier(jm2VarStartRestartGroup, aVar2);
                hm2.a aVar3 = hm2.p;
                dm6<hm2> constructor = aVar3.getConstructor();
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
                j5h.m2427setimpl(jm2VarM2420constructorimpl, aVar, aVar3.getSetMeasurePolicy());
                j5h.m2427setimpl(jm2VarM2420constructorimpl, currentCompositionLocalMap, aVar3.getSetResolvedCompositionLocals());
                wm6<hm2, Integer, u1h> setCompositeKeyHash = aVar3.getSetCompositeKeyHash();
                if (jm2VarM2420constructorimpl.getInserting() || !t08.areEqual(jm2VarM2420constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    jm2VarM2420constructorimpl.updateRememberedValue(Integer.valueOf(currentCompositeKeyHash));
                    jm2VarM2420constructorimpl.apply(Integer.valueOf(currentCompositeKeyHash), setCompositeKeyHash);
                }
                j5h.m2427setimpl(jm2VarM2420constructorimpl, eVarMaterializeModifier, aVar3.getSetModifier());
                an6VarComponent1.invoke(izVar.subSequence(iComponent2, iComponent3).getText(), jm2VarStartRestartGroup, 0);
                jm2VarStartRestartGroup.endNode();
                i4++;
                i3 = 0;
            }
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new b(izVar, list, i));
        }
    }

    public static final boolean hasInlineContent(@dza iz izVar) {
        return izVar.hasStringAnnotations(iq7.a, 0, izVar.getText().length());
    }

    @dza
    public static final zvb<List<iz.c<efc>>, List<iz.c<an6<String, jm2, Integer, u1h>>>> resolveInlineContent(@dza iz izVar, @k1b Map<String, hq7> map) {
        if (map == null || map.isEmpty()) {
            return a;
        }
        List<iz.c<String>> stringAnnotations = izVar.getStringAnnotations(iq7.a, 0, izVar.getText().length());
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = stringAnnotations.size();
        for (int i = 0; i < size; i++) {
            iz.c<String> cVar = stringAnnotations.get(i);
            hq7 hq7Var = map.get(cVar.getItem());
            if (hq7Var != null) {
                arrayList.add(new iz.c(hq7Var.getPlaceholder(), cVar.getStart(), cVar.getEnd()));
                arrayList2.add(new iz.c(hq7Var.getChildren(), cVar.getStart(), cVar.getEnd()));
            }
        }
        return new zvb<>(arrayList, arrayList2);
    }
}
