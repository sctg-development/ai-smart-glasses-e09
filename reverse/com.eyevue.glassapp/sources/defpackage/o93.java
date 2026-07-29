package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class o93 implements npf {
    public static final String c = "CuesWithTimingSubtitle";
    public static final wqb<m93> d = wqb.natural().onResultOf(new bn6() { // from class: n93
        @Override // defpackage.bn6
        public final Object apply(Object obj) {
            return o93.lambda$static$0((m93) obj);
        }
    });
    public final qk7<qk7<d93>> a;
    public final long[] b;

    /* JADX WARN: Code duplicated, block: B:23:0x00b4  */
    /* JADX WARN: Multi-variable type inference failed */
    public o93(List<m93> list) {
        if (list.size() == 1) {
            m93 m93Var = (m93) e48.getOnlyElement(list);
            long jNormalizeUnsetStartTimeToZero = normalizeUnsetStartTimeToZero(m93Var.b);
            if (m93Var.c == ij1.b) {
                this.a = qk7.of(m93Var.a);
                this.b = new long[]{jNormalizeUnsetStartTimeToZero};
                return;
            } else {
                this.a = qk7.of((qk7) m93Var.a, qk7.of());
                this.b = new long[]{jNormalizeUnsetStartTimeToZero, m93Var.c + jNormalizeUnsetStartTimeToZero};
                return;
            }
        }
        long[] jArr = new long[list.size() * 2];
        this.b = jArr;
        Arrays.fill(jArr, Long.MAX_VALUE);
        ArrayList arrayList = new ArrayList();
        qk7 qk7VarSortedCopyOf = qk7.sortedCopyOf(d, list);
        int i = 0;
        for (int i2 = 0; i2 < qk7VarSortedCopyOf.size(); i2++) {
            m93 m93Var2 = (m93) qk7VarSortedCopyOf.get(i2);
            long jNormalizeUnsetStartTimeToZero2 = normalizeUnsetStartTimeToZero(m93Var2.b);
            long j = m93Var2.c + jNormalizeUnsetStartTimeToZero2;
            if (i != 0) {
                int i3 = i - 1;
                long j2 = this.b[i3];
                if (j2 < jNormalizeUnsetStartTimeToZero2) {
                    this.b[i] = jNormalizeUnsetStartTimeToZero2;
                    arrayList.add(m93Var2.a);
                    i++;
                } else if (j2 == jNormalizeUnsetStartTimeToZero2 && ((qk7) arrayList.get(i3)).isEmpty()) {
                    arrayList.set(i3, m93Var2.a);
                } else {
                    q49.w(c, "Truncating unsupported overlapping cues.");
                    this.b[i3] = jNormalizeUnsetStartTimeToZero2;
                    arrayList.set(i3, m93Var2.a);
                }
            } else {
                this.b[i] = jNormalizeUnsetStartTimeToZero2;
                arrayList.add(m93Var2.a);
                i++;
            }
            if (m93Var2.c != ij1.b) {
                this.b[i] = j;
                arrayList.add(qk7.of());
                i++;
            }
        }
        this.a = qk7.copyOf((Collection) arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Comparable lambda$static$0(m93 m93Var) {
        return Long.valueOf(normalizeUnsetStartTimeToZero(m93Var.b));
    }

    private static long normalizeUnsetStartTimeToZero(long j) {
        if (j == ij1.b) {
            return 0L;
        }
        return j;
    }

    @Override // defpackage.npf
    public long getEventTime(int i) {
        r80.checkArgument(i < this.a.size());
        return this.b[i];
    }

    @Override // defpackage.npf
    public int getEventTimeCount() {
        return this.a.size();
    }

    @Override // defpackage.npf
    public int getNextEventTimeIndex(long j) {
        int iBinarySearchCeil = x8h.binarySearchCeil(this.b, j, false, false);
        if (iBinarySearchCeil < this.a.size()) {
            return iBinarySearchCeil;
        }
        return -1;
    }

    @Override // defpackage.npf
    public qk7<d93> getCues(long j) {
        int iBinarySearchFloor = x8h.binarySearchFloor(this.b, j, true, false);
        return iBinarySearchFloor == -1 ? qk7.of() : this.a.get(iBinarySearchFloor);
    }
}
