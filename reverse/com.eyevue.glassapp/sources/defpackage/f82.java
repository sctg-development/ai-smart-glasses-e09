package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nCollectionInfo.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionInfo.android.kt\nandroidx/compose/ui/platform/accessibility/CollectionInfo_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,154:1\n33#2,6:155\n33#2,6:161\n340#2,11:167\n372#2,7:178\n70#3,4:185\n*S KotlinDebug\n*F\n+ 1 CollectionInfo.android.kt\nandroidx/compose/ui/platform/accessibility/CollectionInfo_androidKt\n*L\n43#1:155,6\n87#1:161,6\n122#1:167,11\n130#1:178,7\n128#1:185,4\n*E\n"})
public final class f82 {

    public static final class a extends ah8 implements dm6<Boolean> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    public static final class b extends ah8 implements dm6<Boolean> {
        public static final b a = new b();

        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    private static final boolean calculateIfHorizontallyStacked(List<see> list) {
        List listEmptyList;
        long jM2909unboximpl;
        if (list.size() < 2) {
            return true;
        }
        if (list.size() == 0 || list.size() == 1) {
            listEmptyList = t82.emptyList();
        } else {
            listEmptyList = new ArrayList();
            see seeVar = list.get(0);
            int lastIndex = t82.getLastIndex(list);
            int i = 0;
            while (i < lastIndex) {
                i++;
                see seeVar2 = list.get(i);
                see seeVar3 = seeVar2;
                see seeVar4 = seeVar;
                listEmptyList.add(kib.m2888boximpl(oib.Offset(Math.abs(kib.m2899getXimpl(seeVar4.getBoundsInRoot().m3557getCenterF1C5BW0()) - kib.m2899getXimpl(seeVar3.getBoundsInRoot().m3557getCenterF1C5BW0())), Math.abs(kib.m2900getYimpl(seeVar4.getBoundsInRoot().m3557getCenterF1C5BW0()) - kib.m2900getYimpl(seeVar3.getBoundsInRoot().m3557getCenterF1C5BW0())))));
                seeVar = seeVar2;
            }
        }
        if (listEmptyList.size() == 1) {
            jM2909unboximpl = ((kib) d92.first(listEmptyList)).m2909unboximpl();
        } else {
            if (listEmptyList.isEmpty()) {
                throw new UnsupportedOperationException("Empty collection can't be reduced.");
            }
            Object objFirst = d92.first((List<? extends Object>) listEmptyList);
            int lastIndex2 = t82.getLastIndex(listEmptyList);
            if (1 <= lastIndex2) {
                int i2 = 1;
                while (true) {
                    objFirst = kib.m2888boximpl(kib.m2904plusMKHz9U(((kib) objFirst).m2909unboximpl(), ((kib) listEmptyList.get(i2)).m2909unboximpl()));
                    if (i2 == lastIndex2) {
                        break;
                    }
                    i2++;
                }
            }
            jM2909unboximpl = ((kib) objFirst).m2909unboximpl();
        }
        return kib.m2900getYimpl(jM2909unboximpl) < kib.m2899getXimpl(jM2909unboximpl);
    }

    public static final boolean hasCollectionInfo(@dza see seeVar) {
        mee config = seeVar.getConfig();
        yee yeeVar = yee.a;
        return (nee.getOrNull(config, yeeVar.getCollectionInfo()) == null && nee.getOrNull(seeVar.getConfig(), yeeVar.getSelectableGroup()) == null) ? false : true;
    }

    private static final boolean isLazyCollection(e82 e82Var) {
        return e82Var.getRowCount() < 0 || e82Var.getColumnCount() < 0;
    }

    public static final void setCollectionInfo(@dza see seeVar, @dza i7 i7Var) {
        mee config = seeVar.getConfig();
        yee yeeVar = yee.a;
        e82 e82Var = (e82) nee.getOrNull(config, yeeVar.getCollectionInfo());
        if (e82Var != null) {
            i7Var.setCollectionInfo(toAccessibilityCollectionInfo(e82Var));
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (nee.getOrNull(seeVar.getConfig(), yeeVar.getSelectableGroup()) != null) {
            List<see> replacedChildren$ui_release = seeVar.getReplacedChildren$ui_release();
            int size = replacedChildren$ui_release.size();
            for (int i = 0; i < size; i++) {
                see seeVar2 = replacedChildren$ui_release.get(i);
                if (seeVar2.getConfig().contains(yee.a.getSelected())) {
                    arrayList.add(seeVar2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean zCalculateIfHorizontallyStacked = calculateIfHorizontallyStacked(arrayList);
        i7Var.setCollectionInfo(i7.f.obtain(zCalculateIfHorizontallyStacked ? 1 : arrayList.size(), zCalculateIfHorizontallyStacked ? arrayList.size() : 1, false, 0));
    }

    public static final void setCollectionItemInfo(@dza see seeVar, @dza i7 i7Var) {
        mee config = seeVar.getConfig();
        yee yeeVar = yee.a;
        g82 g82Var = (g82) nee.getOrNull(config, yeeVar.getCollectionItemInfo());
        if (g82Var != null) {
            i7Var.setCollectionItemInfo(toAccessibilityCollectionItemInfo(g82Var, seeVar));
        }
        see parent = seeVar.getParent();
        if (parent == null || nee.getOrNull(parent.getConfig(), yeeVar.getSelectableGroup()) == null) {
            return;
        }
        e82 e82Var = (e82) nee.getOrNull(parent.getConfig(), yeeVar.getCollectionInfo());
        if ((e82Var == null || !isLazyCollection(e82Var)) && seeVar.getConfig().contains(yeeVar.getSelected())) {
            ArrayList arrayList = new ArrayList();
            List<see> replacedChildren$ui_release = parent.getReplacedChildren$ui_release();
            int size = replacedChildren$ui_release.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                see seeVar2 = replacedChildren$ui_release.get(i2);
                if (seeVar2.getConfig().contains(yee.a.getSelected())) {
                    arrayList.add(seeVar2);
                    if (seeVar2.getLayoutNode$ui_release().getPlaceOrder$ui_release() < seeVar.getLayoutNode$ui_release().getPlaceOrder$ui_release()) {
                        i++;
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            boolean zCalculateIfHorizontallyStacked = calculateIfHorizontallyStacked(arrayList);
            i7.g gVarObtain = i7.g.obtain(zCalculateIfHorizontallyStacked ? 0 : i, 1, zCalculateIfHorizontallyStacked ? i : 0, 1, false, ((Boolean) seeVar.getConfig().getOrElse(yee.a.getSelected(), a.a)).booleanValue());
            if (gVarObtain != null) {
                i7Var.setCollectionItemInfo(gVarObtain);
            }
        }
    }

    private static final i7.f toAccessibilityCollectionInfo(e82 e82Var) {
        return i7.f.obtain(e82Var.getRowCount(), e82Var.getColumnCount(), false, 0);
    }

    private static final i7.g toAccessibilityCollectionItemInfo(g82 g82Var, see seeVar) {
        return i7.g.obtain(g82Var.getRowIndex(), g82Var.getRowSpan(), g82Var.getColumnIndex(), g82Var.getColumnSpan(), false, ((Boolean) seeVar.getConfig().getOrElse(yee.a.getSelected(), b.a)).booleanValue());
    }
}
