package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyListHeaders.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListHeaders.kt\nandroidx/compose/foundation/lazy/LazyListHeadersKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,95:1\n1#2:96\n69#3,6:97\n*S KotlinDebug\n*F\n+ 1 LazyListHeaders.kt\nandroidx/compose/foundation/lazy/LazyListHeadersKt\n*L\n57#1:97,6\n*E\n"})
public final class vn8 {
    @k1b
    public static final go8 findOrComposeLazyListHeader(@dza List<go8> list, @dza io8 io8Var, @dza List<Integer> list2, int i, int i2, int i3) {
        int index = ((go8) d92.first((List) list)).getIndex();
        int size = list2.size();
        int iIntValue = -1;
        int iIntValue2 = -1;
        int i4 = 0;
        while (i4 < size && list2.get(i4).intValue() <= index) {
            iIntValue2 = list2.get(i4).intValue();
            i4++;
            iIntValue = ((i4 < 0 || i4 > t82.getLastIndex(list2)) ? -1 : list2.get(i4)).intValue();
        }
        int size2 = list.size();
        int offset = Integer.MIN_VALUE;
        int offset2 = Integer.MIN_VALUE;
        int i5 = -1;
        for (int i6 = 0; i6 < size2; i6++) {
            go8 go8Var = list.get(i6);
            if (go8Var.getIndex() == iIntValue2) {
                offset = go8Var.getOffset();
                i5 = i6;
            } else if (go8Var.getIndex() == iIntValue) {
                offset2 = go8Var.getOffset();
            }
        }
        if (iIntValue2 == -1) {
            return null;
        }
        go8 go8VarM2299getAndMeasure0kLqBqw$default = io8.m2299getAndMeasure0kLqBqw$default(io8Var, iIntValue2, 0L, 2, null);
        go8VarM2299getAndMeasure0kLqBqw$default.setNonScrollableItem(true);
        int iMax = offset != Integer.MIN_VALUE ? Math.max(-i, offset) : -i;
        if (offset2 != Integer.MIN_VALUE) {
            iMax = Math.min(iMax, offset2 - go8VarM2299getAndMeasure0kLqBqw$default.getSize());
        }
        go8VarM2299getAndMeasure0kLqBqw$default.position(iMax, i2, i3);
        if (i5 != -1) {
            list.set(i5, go8VarM2299getAndMeasure0kLqBqw$default);
        } else {
            list.add(0, go8VarM2299getAndMeasure0kLqBqw$default);
        }
        return go8VarM2299getAndMeasure0kLqBqw$default;
    }
}
