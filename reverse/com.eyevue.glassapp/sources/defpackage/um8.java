package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyLayoutBeyondBoundsState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutBeyondBoundsState.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsStateKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,62:1\n33#2,6:63\n*S KotlinDebug\n*F\n+ 1 LazyLayoutBeyondBoundsState.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsStateKt\n*L\n50#1:63,6\n*E\n"})
public final class um8 {
    @dza
    public static final List<Integer> calculateLazyLayoutPinnedIndices(@dza an8 an8Var, @dza mn8 mn8Var, @dza qm8 qm8Var) {
        if (!qm8Var.hasIntervals() && mn8Var.isEmpty()) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        lu7 lu7Var = qm8Var.hasIntervals() ? new lu7(qm8Var.getStart(), Math.min(qm8Var.getEnd(), an8Var.getItemCount() - 1)) : lu7.e.getEMPTY();
        int size = mn8Var.size();
        for (int i = 0; i < size; i++) {
            mn8.a aVar = mn8Var.get(i);
            int iFindIndexByKey = bn8.findIndexByKey(an8Var, aVar.getKey(), aVar.getIndex());
            int first = lu7Var.getFirst();
            if ((iFindIndexByKey > lu7Var.getLast() || first > iFindIndexByKey) && iFindIndexByKey >= 0 && iFindIndexByKey < an8Var.getItemCount()) {
                arrayList.add(Integer.valueOf(iFindIndexByKey));
            }
        }
        int first2 = lu7Var.getFirst();
        int last = lu7Var.getLast();
        if (first2 <= last) {
            while (true) {
                arrayList.add(Integer.valueOf(first2));
                if (first2 == last) {
                    break;
                }
                first2++;
            }
        }
        return arrayList;
    }
}
