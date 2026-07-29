package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class tba implements l93 {
    public static final wqb<m93> b = wqb.natural().onResultOf(new bn6() { // from class: rba
        @Override // defpackage.bn6
        public final Object apply(Object obj) {
            return tba.lambda$static$0((m93) obj);
        }
    }).compound(wqb.natural().reverse().onResultOf(new bn6() { // from class: sba
        @Override // defpackage.bn6
        public final Object apply(Object obj) {
            return tba.lambda$static$1((m93) obj);
        }
    }));
    public final List<m93> a = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long lambda$static$0(m93 m93Var) {
        return Long.valueOf(m93Var.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long lambda$static$1(m93 m93Var) {
        return Long.valueOf(m93Var.c);
    }

    @Override // defpackage.l93
    public boolean addCues(m93 m93Var, long j) {
        r80.checkArgument(m93Var.b != ij1.b);
        r80.checkArgument(m93Var.c != ij1.b);
        boolean z = m93Var.b <= j && j < m93Var.d;
        for (int size = this.a.size() - 1; size >= 0; size--) {
            if (m93Var.b >= this.a.get(size).b) {
                this.a.add(size + 1, m93Var);
                return z;
            }
        }
        this.a.add(0, m93Var);
        return z;
    }

    @Override // defpackage.l93
    public void clear() {
        this.a.clear();
    }

    @Override // defpackage.l93
    public void discardCuesBeforeTimeUs(long j) {
        int i = 0;
        while (i < this.a.size()) {
            long j2 = this.a.get(i).b;
            if (j > j2 && j > this.a.get(i).d) {
                this.a.remove(i);
                i--;
            } else if (j < j2) {
                return;
            }
            i++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.l93
    public qk7<d93> getCuesAtTimeUs(long j) {
        if (!this.a.isEmpty()) {
            if (j >= this.a.get(0).b) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < this.a.size(); i++) {
                    m93 m93Var = this.a.get(i);
                    if (j >= m93Var.b && j < m93Var.d) {
                        arrayList.add(m93Var);
                    }
                    if (j < m93Var.b) {
                        break;
                    }
                }
                qk7 qk7VarSortedCopyOf = qk7.sortedCopyOf(b, arrayList);
                qk7.a aVarBuilder = qk7.builder();
                for (int i2 = 0; i2 < qk7VarSortedCopyOf.size(); i2++) {
                    aVarBuilder.addAll((Iterable) ((m93) qk7VarSortedCopyOf.get(i2)).a);
                }
                return aVarBuilder.build();
            }
        }
        return qk7.of();
    }

    @Override // defpackage.l93
    public long getNextCueChangeTimeUs(long j) {
        long jMin = -9223372036854775807L;
        for (int i = 0; i < this.a.size(); i++) {
            long j2 = this.a.get(i).b;
            long j3 = this.a.get(i).d;
            if (j < j2) {
                if (jMin != ij1.b) {
                    jMin = Math.min(jMin, j2);
                    break;
                }
                jMin = j2;
                break;
            }
            if (j < j3) {
                jMin = jMin == ij1.b ? j3 : Math.min(jMin, j3);
            }
        }
        if (jMin != ij1.b) {
            return jMin;
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.l93
    public long getPreviousCueChangeTimeUs(long j) {
        if (this.a.isEmpty()) {
            return ij1.b;
        }
        if (j < this.a.get(0).b) {
            return ij1.b;
        }
        long jMax = this.a.get(0).b;
        for (int i = 0; i < this.a.size(); i++) {
            long j2 = this.a.get(i).b;
            long j3 = this.a.get(i).d;
            if (j3 > j) {
                if (j2 > j) {
                    break;
                }
                jMax = Math.max(jMax, j2);
            } else {
                jMax = Math.max(jMax, j3);
            }
        }
        return jMax;
    }
}
