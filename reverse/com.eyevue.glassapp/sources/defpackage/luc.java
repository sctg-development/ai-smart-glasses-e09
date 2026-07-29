package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/PrioritySet\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n*L\n1#1,4151:1\n4551#2,7:4152\n61#3,7:4159\n61#3,7:4166\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/PrioritySet\n*L\n4092#1:4152,7\n4140#1:4159,7\n4141#1:4166,7\n*E\n"})
public final class luc {
    public static final int b = 8;

    @dza
    public final List<Integer> a;

    /* JADX WARN: Multi-variable type inference failed */
    public luc() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public final void add(int i) {
        if (!this.a.isEmpty()) {
            if (this.a.get(0).intValue() == i) {
                return;
            }
            List<Integer> list = this.a;
            if (list.get(list.size() - 1).intValue() == i) {
                return;
            }
        }
        int size = this.a.size();
        this.a.add(Integer.valueOf(i));
        while (size > 0) {
            int i2 = ((size + 1) >>> 1) - 1;
            int iIntValue = this.a.get(i2).intValue();
            if (i <= iIntValue) {
                break;
            }
            this.a.set(size, Integer.valueOf(iIntValue));
            size = i2;
        }
        this.a.set(size, Integer.valueOf(i));
    }

    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    public final boolean isNotEmpty() {
        return !this.a.isEmpty();
    }

    public final int peek() {
        return ((Number) d92.first((List) this.a)).intValue();
    }

    public final int takeMax() {
        int iIntValue;
        if (!(this.a.size() > 0)) {
            qm2.composeImmediateRuntimeError("Set is empty");
        }
        int iIntValue2 = this.a.get(0).intValue();
        while (!this.a.isEmpty() && this.a.get(0).intValue() == iIntValue2) {
            List<Integer> list = this.a;
            list.set(0, (Integer) d92.last((List) list));
            List<Integer> list2 = this.a;
            list2.remove(list2.size() - 1);
            int size = this.a.size();
            int size2 = this.a.size() >>> 1;
            int i = 0;
            while (i < size2) {
                int iIntValue3 = this.a.get(i).intValue();
                int i2 = (i + 1) * 2;
                int i3 = i2 - 1;
                int iIntValue4 = this.a.get(i3).intValue();
                if (i2 < size && (iIntValue = this.a.get(i2).intValue()) > iIntValue4) {
                    if (iIntValue <= iIntValue3) {
                        break;
                    }
                    this.a.set(i, Integer.valueOf(iIntValue));
                    this.a.set(i2, Integer.valueOf(iIntValue3));
                    i = i2;
                } else {
                    if (iIntValue4 <= iIntValue3) {
                        break;
                    }
                    this.a.set(i, Integer.valueOf(iIntValue4));
                    this.a.set(i3, Integer.valueOf(iIntValue3));
                    i = i3;
                }
            }
        }
        return iIntValue2;
    }

    public final void validateHeap() {
        int size = this.a.size();
        int i = size / 2;
        int i2 = 0;
        while (i2 < i) {
            int i3 = i2 + 1;
            int i4 = i3 * 2;
            boolean z = true;
            if (!(this.a.get(i2).intValue() >= this.a.get(i4 + (-1)).intValue())) {
                gqc.throwIllegalStateException("Check failed.");
            }
            if (i4 < size && this.a.get(i2).intValue() < this.a.get(i4).intValue()) {
                z = false;
            }
            if (!z) {
                gqc.throwIllegalStateException("Check failed.");
            }
            i2 = i3;
        }
    }

    public luc(@dza List<Integer> list) {
        this.a = list;
    }

    public /* synthetic */ luc(List list, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? new ArrayList() : list);
    }
}
