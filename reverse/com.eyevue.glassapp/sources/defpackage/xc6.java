package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nFontMatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontMatcher.kt\nandroidx/compose/ui/text/font/FontMatcher\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,166:1\n102#1,34:190\n102#1,34:235\n108#1,28:280\n108#1,28:319\n235#2,3:167\n33#2,4:170\n238#2,2:174\n38#2:176\n240#2:177\n235#2,3:178\n33#2,4:181\n238#2,2:185\n38#2:187\n240#2:188\n235#2,3:224\n33#2,4:227\n238#2,2:231\n38#2:233\n240#2:234\n235#2,3:269\n33#2,4:272\n238#2,2:276\n38#2:278\n240#2:279\n235#2,3:308\n33#2,4:311\n238#2,2:315\n38#2:317\n240#2:318\n235#2,3:347\n33#2,4:350\n238#2,2:354\n38#2:356\n240#2:357\n235#2,3:358\n33#2,4:361\n238#2,2:365\n38#2:367\n240#2:368\n235#2,3:369\n33#2,4:372\n238#2,2:376\n38#2:378\n240#2:379\n1#3:189\n*S KotlinDebug\n*F\n+ 1 FontMatcher.kt\nandroidx/compose/ui/text/font/FontMatcher\n*L\n65#1:190,34\n71#1:235,34\n80#1:280,28\n87#1:319,28\n49#1:167,3\n49#1:170,4\n49#1:174,2\n49#1:176\n49#1:177\n57#1:178,3\n57#1:181,4\n57#1:185,2\n57#1:187\n57#1:188\n65#1:224,3\n65#1:227,4\n65#1:231,2\n65#1:233\n65#1:234\n71#1:269,3\n71#1:272,4\n71#1:276,2\n71#1:278\n71#1:279\n80#1:308,3\n80#1:311,4\n80#1:315,2\n80#1:317\n80#1:318\n87#1:347,3\n87#1:350,4\n87#1:354,2\n87#1:356\n87#1:357\n135#1:358,3\n135#1:361,4\n135#1:365,2\n135#1:367\n135#1:368\n135#1:369,3\n135#1:372,4\n135#1:376,2\n135#1:378\n135#1:379\n*E\n"})
public final class xc6 {
    public static final int a = 0;

    public static /* synthetic */ List filterByClosestWeight$ui_text_release$default(xc6 xc6Var, List list, rd6 rd6Var, boolean z, rd6 rd6Var2, rd6 rd6Var3, int i, Object obj) {
        rd6 rd6Var4 = null;
        if ((i & 4) != 0) {
            rd6Var2 = null;
        }
        if ((i & 8) != 0) {
            rd6Var3 = null;
        }
        int size = list.size();
        rd6 rd6Var5 = null;
        for (int i2 = 0; i2 < size; i2++) {
            rd6 weight = ((fc6) list.get(i2)).getWeight();
            if ((rd6Var2 == null || weight.compareTo(rd6Var2) >= 0) && (rd6Var3 == null || weight.compareTo(rd6Var3) <= 0)) {
                if (weight.compareTo(rd6Var) >= 0) {
                    if (weight.compareTo(rd6Var) <= 0) {
                        rd6Var4 = weight;
                        rd6Var5 = rd6Var4;
                        break;
                    }
                    if (rd6Var5 == null || weight.compareTo(rd6Var5) < 0) {
                        rd6Var5 = weight;
                    }
                } else if (rd6Var4 == null || weight.compareTo(rd6Var4) > 0) {
                    rd6Var4 = weight;
                }
            }
        }
        if (!z ? rd6Var5 != null : rd6Var4 == null) {
            rd6Var4 = rd6Var5;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        for (int i3 = 0; i3 < size2; i3++) {
            Object obj2 = list.get(i3);
            if (t08.areEqual(((fc6) obj2).getWeight(), rd6Var4)) {
                arrayList.add(obj2);
            }
        }
        return arrayList;
    }

    @dza
    public final List<fc6> filterByClosestWeight$ui_text_release(@dza List<? extends fc6> list, @dza rd6 rd6Var, boolean z, @k1b rd6 rd6Var2, @k1b rd6 rd6Var3) {
        int size = list.size();
        rd6 rd6Var4 = null;
        rd6 rd6Var5 = null;
        for (int i = 0; i < size; i++) {
            rd6 weight = list.get(i).getWeight();
            if ((rd6Var2 == null || weight.compareTo(rd6Var2) >= 0) && (rd6Var3 == null || weight.compareTo(rd6Var3) <= 0)) {
                if (weight.compareTo(rd6Var) >= 0) {
                    if (weight.compareTo(rd6Var) <= 0) {
                        rd6Var4 = weight;
                        rd6Var5 = rd6Var4;
                        break;
                    }
                    if (rd6Var5 == null || weight.compareTo(rd6Var5) < 0) {
                        rd6Var5 = weight;
                    }
                } else if (rd6Var4 == null || weight.compareTo(rd6Var4) > 0) {
                    rd6Var4 = weight;
                }
            }
        }
        if (!z ? rd6Var5 != null : rd6Var4 == null) {
            rd6Var4 = rd6Var5;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size2 = list.size();
        for (int i2 = 0; i2 < size2; i2++) {
            fc6 fc6Var = list.get(i2);
            if (t08.areEqual(fc6Var.getWeight(), rd6Var4)) {
                arrayList.add(fc6Var);
            }
        }
        return arrayList;
    }

    @dza
    /* JADX INFO: renamed from: matchFont-RetOiIg, reason: not valid java name */
    public final List<fc6> m5186matchFontRetOiIg(@dza lc6 lc6Var, @dza rd6 rd6Var, int i) {
        if (lc6Var instanceof tc6) {
            return m5187matchFontRetOiIg((tc6) lc6Var, rd6Var, i);
        }
        throw new IllegalArgumentException("Only FontFamily instances that presents a list of Fonts can be used");
    }

    @dza
    /* JADX INFO: renamed from: matchFont-RetOiIg, reason: not valid java name */
    public final List<fc6> m5187matchFontRetOiIg(@dza tc6 tc6Var, @dza rd6 rd6Var, int i) {
        return m5185matchFontRetOiIg(tc6Var.getFonts(), rd6Var, i);
    }

    @dza
    /* JADX INFO: renamed from: matchFont-RetOiIg, reason: not valid java name */
    public final List<fc6> m5185matchFontRetOiIg(@dza List<? extends fc6> list, @dza rd6 rd6Var, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            fc6 fc6Var = list.get(i3);
            fc6 fc6Var2 = fc6Var;
            if (t08.areEqual(fc6Var2.getWeight(), rd6Var) && nd6.m3390equalsimpl0(fc6Var2.mo1790getStyle_LCdwA(), i)) {
                arrayList.add(fc6Var);
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList(list.size());
        int size2 = list.size();
        for (int i4 = 0; i4 < size2; i4++) {
            fc6 fc6Var3 = list.get(i4);
            if (nd6.m3390equalsimpl0(fc6Var3.mo1790getStyle_LCdwA(), i)) {
                arrayList2.add(fc6Var3);
            }
        }
        if (!arrayList2.isEmpty()) {
            list = arrayList2;
        }
        List<? extends fc6> list2 = list;
        rd6.a aVar = rd6.b;
        rd6 rd6Var2 = null;
        if (rd6Var.compareTo(aVar.getW400()) < 0) {
            int size3 = list2.size();
            rd6 rd6Var3 = null;
            for (int i5 = 0; i5 < size3; i5++) {
                rd6 weight = list2.get(i5).getWeight();
                if (weight.compareTo(rd6Var) < 0) {
                    if (rd6Var2 == null || weight.compareTo(rd6Var2) > 0) {
                        rd6Var2 = weight;
                    }
                } else {
                    if (weight.compareTo(rd6Var) <= 0) {
                        rd6Var3 = weight;
                        rd6Var2 = rd6Var3;
                        break;
                    }
                    if (rd6Var3 == null || weight.compareTo(rd6Var3) < 0) {
                        rd6Var3 = weight;
                    }
                }
            }
            if (rd6Var2 != null) {
                rd6Var3 = rd6Var2;
            }
            ArrayList arrayList3 = new ArrayList(list2.size());
            int size4 = list2.size();
            while (i2 < size4) {
                fc6 fc6Var4 = list2.get(i2);
                if (t08.areEqual(fc6Var4.getWeight(), rd6Var3)) {
                    arrayList3.add(fc6Var4);
                }
                i2++;
            }
            return arrayList3;
        }
        if (rd6Var.compareTo(aVar.getW500()) > 0) {
            int size5 = list2.size();
            rd6 rd6Var4 = null;
            for (int i6 = 0; i6 < size5; i6++) {
                rd6 weight2 = list2.get(i6).getWeight();
                if (weight2.compareTo(rd6Var) < 0) {
                    if (rd6Var2 == null || weight2.compareTo(rd6Var2) > 0) {
                        rd6Var2 = weight2;
                    }
                } else {
                    if (weight2.compareTo(rd6Var) <= 0) {
                        rd6Var4 = weight2;
                        rd6Var2 = rd6Var4;
                        break;
                    }
                    if (rd6Var4 == null || weight2.compareTo(rd6Var4) < 0) {
                        rd6Var4 = weight2;
                    }
                }
            }
            if (rd6Var4 == null) {
                rd6Var4 = rd6Var2;
            }
            ArrayList arrayList4 = new ArrayList(list2.size());
            int size6 = list2.size();
            while (i2 < size6) {
                fc6 fc6Var5 = list2.get(i2);
                if (t08.areEqual(fc6Var5.getWeight(), rd6Var4)) {
                    arrayList4.add(fc6Var5);
                }
                i2++;
            }
            return arrayList4;
        }
        rd6 w500 = aVar.getW500();
        int size7 = list2.size();
        rd6 rd6Var5 = null;
        rd6 rd6Var6 = null;
        for (int i7 = 0; i7 < size7; i7++) {
            rd6 weight3 = list2.get(i7).getWeight();
            if (w500 == null || weight3.compareTo(w500) <= 0) {
                if (weight3.compareTo(rd6Var) < 0) {
                    if (rd6Var5 == null || weight3.compareTo(rd6Var5) > 0) {
                        rd6Var5 = weight3;
                    }
                } else {
                    if (weight3.compareTo(rd6Var) <= 0) {
                        rd6Var5 = weight3;
                        rd6Var6 = rd6Var5;
                        break;
                    }
                    if (rd6Var6 == null || weight3.compareTo(rd6Var6) < 0) {
                        rd6Var6 = weight3;
                    }
                }
            }
        }
        if (rd6Var6 != null) {
            rd6Var5 = rd6Var6;
        }
        ArrayList arrayList5 = new ArrayList(list2.size());
        int size8 = list2.size();
        for (int i8 = 0; i8 < size8; i8++) {
            fc6 fc6Var6 = list2.get(i8);
            if (t08.areEqual(fc6Var6.getWeight(), rd6Var5)) {
                arrayList5.add(fc6Var6);
            }
        }
        if (!arrayList5.isEmpty()) {
            return arrayList5;
        }
        rd6 w501 = rd6.b.getW500();
        int size9 = list2.size();
        rd6 rd6Var7 = null;
        for (int i9 = 0; i9 < size9; i9++) {
            rd6 weight4 = list2.get(i9).getWeight();
            if (w501 == null || weight4.compareTo(w501) >= 0) {
                if (weight4.compareTo(rd6Var) < 0) {
                    if (rd6Var2 == null || weight4.compareTo(rd6Var2) > 0) {
                        rd6Var2 = weight4;
                    }
                } else {
                    if (weight4.compareTo(rd6Var) <= 0) {
                        rd6Var2 = weight4;
                        rd6Var7 = rd6Var2;
                        break;
                    }
                    if (rd6Var7 == null || weight4.compareTo(rd6Var7) < 0) {
                        rd6Var7 = weight4;
                    }
                }
            }
        }
        if (rd6Var7 != null) {
            rd6Var2 = rd6Var7;
        }
        ArrayList arrayList6 = new ArrayList(list2.size());
        int size10 = list2.size();
        while (i2 < size10) {
            fc6 fc6Var7 = list2.get(i2);
            if (t08.areEqual(fc6Var7.getWeight(), rd6Var2)) {
                arrayList6.add(fc6Var7);
            }
            i2++;
        }
        return arrayList6;
    }
}
