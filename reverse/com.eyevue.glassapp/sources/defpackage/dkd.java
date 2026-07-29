package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class dkd implements l93 {
    public final ArrayList<m93> a = new ArrayList<>();

    private int getIndexOfCuesStartingAfter(long j) {
        for (int i = 0; i < this.a.size(); i++) {
            if (j < this.a.get(i).b) {
                return i;
            }
        }
        return this.a.size();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0025  */
    @Override // defpackage.l93
    public boolean addCues(m93 m93Var, long j) {
        boolean z;
        r80.checkArgument(m93Var.b != ij1.b);
        if (m93Var.b <= j) {
            long j2 = m93Var.d;
            if (j2 == ij1.b || j < j2) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        for (int size = this.a.size() - 1; size >= 0; size--) {
            if (m93Var.b >= this.a.get(size).b) {
                this.a.add(size + 1, m93Var);
                return z;
            }
            if (this.a.get(size).b <= j) {
                z = false;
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
        int indexOfCuesStartingAfter = getIndexOfCuesStartingAfter(j);
        if (indexOfCuesStartingAfter == 0) {
            return;
        }
        long j2 = this.a.get(indexOfCuesStartingAfter - 1).d;
        if (j2 == ij1.b || j2 >= j) {
            indexOfCuesStartingAfter--;
        }
        this.a.subList(0, indexOfCuesStartingAfter).clear();
    }

    @Override // defpackage.l93
    public qk7<d93> getCuesAtTimeUs(long j) {
        int indexOfCuesStartingAfter = getIndexOfCuesStartingAfter(j);
        if (indexOfCuesStartingAfter == 0) {
            return qk7.of();
        }
        m93 m93Var = this.a.get(indexOfCuesStartingAfter - 1);
        long j2 = m93Var.d;
        return (j2 == ij1.b || j < j2) ? m93Var.a : qk7.of();
    }

    @Override // defpackage.l93
    public long getNextCueChangeTimeUs(long j) {
        if (this.a.isEmpty()) {
            return Long.MIN_VALUE;
        }
        if (j < this.a.get(0).b) {
            return this.a.get(0).b;
        }
        for (int i = 1; i < this.a.size(); i++) {
            m93 m93Var = this.a.get(i);
            if (j < m93Var.b) {
                long j2 = this.a.get(i - 1).d;
                return (j2 == ij1.b || j2 <= j || j2 >= m93Var.b) ? m93Var.b : j2;
            }
        }
        long j3 = ((m93) e48.getLast(this.a)).d;
        if (j3 == ij1.b || j >= j3) {
            return Long.MIN_VALUE;
        }
        return j3;
    }

    @Override // defpackage.l93
    public long getPreviousCueChangeTimeUs(long j) {
        if (this.a.isEmpty() || j < this.a.get(0).b) {
            return ij1.b;
        }
        for (int i = 1; i < this.a.size(); i++) {
            long j2 = this.a.get(i).b;
            if (j == j2) {
                return j2;
            }
            if (j < j2) {
                m93 m93Var = this.a.get(i - 1);
                long j3 = m93Var.d;
                return (j3 == ij1.b || j3 > j) ? m93Var.b : j3;
            }
        }
        m93 m93Var2 = (m93) e48.getLast(this.a);
        long j4 = m93Var2.d;
        return (j4 == ij1.b || j < j4) ? m93Var2.b : j4;
    }
}
