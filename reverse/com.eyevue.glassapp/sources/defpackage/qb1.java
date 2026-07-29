package defpackage;

import android.util.SparseArray;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class qb1 implements pf4 {
    public static final int g = 1;
    public final SparseArray<kb1> a;
    public final HashMap<String, String> b;

    @kya
    public final te8 c;
    public final SparseArray<oe7> d;
    public final List<Integer> e;
    public final List<Integer> f;

    public qb1() {
        this(new SparseArray(), new ArrayList(), new HashMap());
    }

    public synchronized int a() {
        int iIntValue;
        int i = 0;
        int size = 0;
        int i2 = 0;
        while (true) {
            try {
                iIntValue = 1;
                if (size >= this.e.size()) {
                    size = 0;
                    break;
                }
                Integer num = this.e.get(size);
                if (num == null) {
                    i = i2 + 1;
                    break;
                }
                int iIntValue2 = num.intValue();
                if (i2 != 0) {
                    int i3 = i2 + 1;
                    if (iIntValue2 != i3) {
                        i = i3;
                        break;
                    }
                    size++;
                    i2 = iIntValue2;
                } else {
                    if (iIntValue2 != 1) {
                        size = 0;
                        i = 1;
                        break;
                    }
                    size++;
                    i2 = iIntValue2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i != 0) {
            iIntValue = i;
        } else if (!this.e.isEmpty()) {
            List<Integer> list = this.e;
            iIntValue = 1 + list.get(list.size() - 1).intValue();
            size = this.e.size();
        }
        this.e.add(size, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    @Override // defpackage.pb1
    @kya
    public kb1 createAndInsert(@kya rf4 rf4Var) {
        int id = rf4Var.getId();
        kb1 kb1Var = new kb1(id, rf4Var.getUrl(), rf4Var.getParentFile(), rf4Var.getFilename());
        synchronized (this) {
            this.a.put(id, kb1Var);
            this.d.remove(id);
        }
        return kb1Var;
    }

    @Override // defpackage.pb1
    public kb1 findAnotherInfoFromCompare(@kya rf4 rf4Var, @kya kb1 kb1Var) {
        SparseArray<kb1> sparseArrayClone;
        synchronized (this) {
            sparseArrayClone = this.a.clone();
        }
        int size = sparseArrayClone.size();
        for (int i = 0; i < size; i++) {
            kb1 kb1VarValueAt = sparseArrayClone.valueAt(i);
            if (kb1VarValueAt != kb1Var && kb1VarValueAt.isSameFrom(rf4Var)) {
                return kb1VarValueAt;
            }
        }
        return null;
    }

    @Override // defpackage.pb1
    public synchronized int findOrCreateId(@kya rf4 rf4Var) {
        Integer num = this.c.get(rf4Var);
        if (num != null) {
            return num.intValue();
        }
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            kb1 kb1VarValueAt = this.a.valueAt(i);
            if (kb1VarValueAt != null && kb1VarValueAt.isSameFrom(rf4Var)) {
                return kb1VarValueAt.a;
            }
        }
        int size2 = this.d.size();
        for (int i2 = 0; i2 < size2; i2++) {
            oe7 oe7VarValueAt = this.d.valueAt(i2);
            if (oe7VarValueAt != null && oe7VarValueAt.compareIgnoreId(rf4Var)) {
                return oe7VarValueAt.getId();
            }
        }
        int iA = a();
        this.d.put(iA, rf4Var.mock(iA));
        this.c.add(rf4Var, iA);
        return iA;
    }

    @Override // defpackage.pb1
    public kb1 get(int i) {
        return this.a.get(i);
    }

    @Override // defpackage.pf4
    @l1b
    public kb1 getAfterCompleted(int i) {
        return null;
    }

    @Override // defpackage.pb1
    @l1b
    public String getResponseFilename(String str) {
        return this.b.get(str);
    }

    @Override // defpackage.pb1
    public boolean isFileDirty(int i) {
        return this.f.contains(Integer.valueOf(i));
    }

    @Override // defpackage.pb1
    public boolean isOnlyMemoryCache() {
        return true;
    }

    @Override // defpackage.pf4
    public boolean markFileClear(int i) {
        boolean zRemove;
        synchronized (this.f) {
            zRemove = this.f.remove(Integer.valueOf(i));
        }
        return zRemove;
    }

    @Override // defpackage.pf4
    public boolean markFileDirty(int i) {
        if (this.f.contains(Integer.valueOf(i))) {
            return false;
        }
        synchronized (this.f) {
            try {
                if (this.f.contains(Integer.valueOf(i))) {
                    return false;
                }
                this.f.add(Integer.valueOf(i));
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.pf4
    public void onSyncToFilesystemSuccess(@kya kb1 kb1Var, int i, long j) throws IOException {
        kb1 kb1Var2 = this.a.get(kb1Var.a);
        if (kb1Var != kb1Var2) {
            throw new IOException("Info not on store!");
        }
        kb1Var2.getBlock(i).increaseCurrentOffset(j);
    }

    @Override // defpackage.pf4
    public void onTaskEnd(int i, @kya pt4 pt4Var, @l1b Exception exc) {
        if (pt4Var == pt4.COMPLETED) {
            remove(i);
        }
    }

    @Override // defpackage.pf4
    public void onTaskStart(int i) {
    }

    @Override // defpackage.pb1
    public synchronized void remove(int i) {
        try {
            this.a.remove(i);
            if (this.d.get(i) == null) {
                this.e.remove(Integer.valueOf(i));
            }
            this.c.remove(i);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.pb1
    public boolean update(@kya kb1 kb1Var) {
        String filename = kb1Var.getFilename();
        if (kb1Var.a() && filename != null) {
            this.b.put(kb1Var.getUrl(), filename);
        }
        kb1 kb1Var2 = this.a.get(kb1Var.a);
        if (kb1Var2 == null) {
            return false;
        }
        if (kb1Var2 == kb1Var) {
            return true;
        }
        synchronized (this) {
            this.a.put(kb1Var.a, kb1Var.copy());
        }
        return true;
    }

    public qb1(SparseArray<kb1> sparseArray, List<Integer> list, HashMap<String, String> map, SparseArray<oe7> sparseArray2, List<Integer> list2, te8 te8Var) {
        this.d = sparseArray2;
        this.f = list;
        this.a = sparseArray;
        this.b = map;
        this.e = list2;
        this.c = te8Var;
    }

    public qb1(SparseArray<kb1> sparseArray, List<Integer> list, HashMap<String, String> map) {
        this.d = new SparseArray<>();
        this.a = sparseArray;
        this.f = list;
        this.b = map;
        this.c = new te8();
        int size = sparseArray.size();
        this.e = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            this.e.add(Integer.valueOf(sparseArray.valueAt(i).a));
        }
        Collections.sort(this.e);
    }
}
