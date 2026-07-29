package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nJvmAnnotatedString.jvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JvmAnnotatedString.jvm.kt\nandroidx/compose/ui/text/JvmAnnotatedString_jvmKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,81:1\n151#2,3:82\n33#2,4:85\n154#2,2:89\n38#2:91\n156#2:92\n151#2,3:93\n33#2,4:96\n154#2,2:100\n38#2:102\n156#2:103\n151#2,3:104\n33#2,4:107\n154#2,2:111\n38#2:113\n156#2:114\n256#2,3:115\n33#2,4:118\n259#2,2:122\n38#2:124\n261#2:125\n*S KotlinDebug\n*F\n+ 1 JvmAnnotatedString.jvm.kt\nandroidx/compose/ui/text/JvmAnnotatedString_jvmKt\n*L\n45#1:82,3\n45#1:85,4\n45#1:89,2\n45#1:91\n45#1:92\n49#1:93,3\n49#1:96,4\n49#1:100,2\n49#1:102\n49#1:103\n52#1:104,3\n52#1:107,4\n52#1:111,2\n52#1:113\n52#1:114\n74#1:115,3\n74#1:118,4\n74#1:122,2\n74#1:124\n74#1:125\n*E\n"})
public final class na8 {
    private static final void collectRangeTransitions(List<? extends iz.c<?>> list, SortedSet<Integer> sortedSet) {
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                iz.c<?> cVar = list.get(i);
                sortedSet.add(Integer.valueOf(cVar.getStart()));
                sortedSet.add(Integer.valueOf(cVar.getEnd()));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final iz transform(@dza iz izVar, @dza an6<? super String, ? super Integer, ? super Integer, String> an6Var) {
        ArrayList arrayList;
        ArrayList arrayList2;
        TreeSet treeSetSortedSetOf = une.sortedSetOf(0, Integer.valueOf(izVar.getText().length()));
        collectRangeTransitions(izVar.getSpanStylesOrNull$ui_text_release(), treeSetSortedSetOf);
        collectRangeTransitions(izVar.getParagraphStylesOrNull$ui_text_release(), treeSetSortedSetOf);
        collectRangeTransitions(izVar.getAnnotations$ui_text_release(), treeSetSortedSetOf);
        gdd.h hVar = new gdd.h();
        hVar.a = "";
        Map mapMutableMapOf = pg9.mutableMapOf(rtg.to(0, 0));
        d92.windowed$default(treeSetSortedSetOf, 2, 0, false, new a(hVar, an6Var, izVar, mapMutableMapOf), 6, null);
        List<iz.c<eaf>> spanStylesOrNull$ui_text_release = izVar.getSpanStylesOrNull$ui_text_release();
        ArrayList arrayList3 = null;
        if (spanStylesOrNull$ui_text_release != null) {
            arrayList = new ArrayList(spanStylesOrNull$ui_text_release.size());
            int size = spanStylesOrNull$ui_text_release.size();
            for (int i = 0; i < size; i++) {
                iz.c<eaf> cVar = spanStylesOrNull$ui_text_release.get(i);
                eaf item = cVar.getItem();
                Object obj = mapMutableMapOf.get(Integer.valueOf(cVar.getStart()));
                t08.checkNotNull(obj);
                int iIntValue = ((Number) obj).intValue();
                Object obj2 = mapMutableMapOf.get(Integer.valueOf(cVar.getEnd()));
                t08.checkNotNull(obj2);
                arrayList.add(new iz.c(item, iIntValue, ((Number) obj2).intValue()));
            }
        } else {
            arrayList = null;
        }
        List<iz.c<rwb>> paragraphStylesOrNull$ui_text_release = izVar.getParagraphStylesOrNull$ui_text_release();
        if (paragraphStylesOrNull$ui_text_release != null) {
            arrayList2 = new ArrayList(paragraphStylesOrNull$ui_text_release.size());
            int size2 = paragraphStylesOrNull$ui_text_release.size();
            for (int i2 = 0; i2 < size2; i2++) {
                iz.c<rwb> cVar2 = paragraphStylesOrNull$ui_text_release.get(i2);
                rwb item2 = cVar2.getItem();
                Object obj3 = mapMutableMapOf.get(Integer.valueOf(cVar2.getStart()));
                t08.checkNotNull(obj3);
                int iIntValue2 = ((Number) obj3).intValue();
                Object obj4 = mapMutableMapOf.get(Integer.valueOf(cVar2.getEnd()));
                t08.checkNotNull(obj4);
                arrayList2.add(new iz.c(item2, iIntValue2, ((Number) obj4).intValue()));
            }
        } else {
            arrayList2 = null;
        }
        List<iz.c<? extends Object>> annotations$ui_text_release = izVar.getAnnotations$ui_text_release();
        if (annotations$ui_text_release != null) {
            arrayList3 = new ArrayList(annotations$ui_text_release.size());
            int size3 = annotations$ui_text_release.size();
            for (int i3 = 0; i3 < size3; i3++) {
                iz.c<? extends Object> cVar3 = annotations$ui_text_release.get(i3);
                Object item3 = cVar3.getItem();
                Object obj5 = mapMutableMapOf.get(Integer.valueOf(cVar3.getStart()));
                t08.checkNotNull(obj5);
                int iIntValue3 = ((Number) obj5).intValue();
                Object obj6 = mapMutableMapOf.get(Integer.valueOf(cVar3.getEnd()));
                t08.checkNotNull(obj6);
                arrayList3.add(new iz.c(item3, iIntValue3, ((Number) obj6).intValue()));
            }
        }
        return new iz((String) hVar.a, arrayList, arrayList2, arrayList3);
    }

    public static final class a extends ah8 implements gm6<List<? extends Integer>, Integer> {
        public final /* synthetic */ gdd.h<String> a;
        public final /* synthetic */ an6<String, Integer, Integer, String> b;
        public final /* synthetic */ iz c;
        public final /* synthetic */ Map<Integer, Integer> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(gdd.h<String> hVar, an6<? super String, ? super Integer, ? super Integer, String> an6Var, iz izVar, Map<Integer, Integer> map) {
            super(1);
            this.a = hVar;
            this.b = an6Var;
            this.c = izVar;
            this.d = map;
        }

        /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.String] */
        @k1b
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Integer invoke2(@dza List<Integer> list) {
            int iIntValue = list.get(0).intValue();
            int iIntValue2 = list.get(1).intValue();
            this.a.a = this.a.a + this.b.invoke(this.c.getText(), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
            return this.d.put(Integer.valueOf(iIntValue2), Integer.valueOf(this.a.a.length()));
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Integer invoke(List<? extends Integer> list) {
            return invoke2((List<Integer>) list);
        }
    }
}
