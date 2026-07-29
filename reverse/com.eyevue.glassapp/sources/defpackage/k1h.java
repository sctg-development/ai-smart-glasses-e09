package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class k1h {
    public final List<Integer> b = new ArrayList();
    public final ye4 c = new a();
    public final SparseArray<ArrayList<ye4>> a = new SparseArray<>();

    public class a implements ye4 {
        public a() {
        }

        @Override // defpackage.ye4
        public void connectEnd(@kya rf4 rf4Var, int i, int i2, @kya Map<String, List<String>> map) {
            ye4[] threadSafeArray = k1h.getThreadSafeArray(rf4Var, k1h.this.a);
            if (threadSafeArray == null) {
                return;
            }
            for (ye4 ye4Var : threadSafeArray) {
                if (ye4Var != null) {
                    ye4Var.connectEnd(rf4Var, i, i2, map);
                }
            }
        }

        @Override // defpackage.ye4
        public void connectStart(@kya rf4 rf4Var, int i, @kya Map<String, List<String>> map) {
            ye4[] threadSafeArray = k1h.getThreadSafeArray(rf4Var, k1h.this.a);
            if (threadSafeArray == null) {
                return;
            }
            for (ye4 ye4Var : threadSafeArray) {
                if (ye4Var != null) {
                    ye4Var.connectStart(rf4Var, i, map);
                }
            }
        }

        @Override // defpackage.ye4
        public void connectTrialEnd(@kya rf4 rf4Var, int i, @kya Map<String, List<String>> map) {
            ye4[] threadSafeArray = k1h.getThreadSafeArray(rf4Var, k1h.this.a);
            if (threadSafeArray == null) {
                return;
            }
            for (ye4 ye4Var : threadSafeArray) {
                if (ye4Var != null) {
                    ye4Var.connectTrialEnd(rf4Var, i, map);
                }
            }
        }

        @Override // defpackage.ye4
        public void connectTrialStart(@kya rf4 rf4Var, @kya Map<String, List<String>> map) {
            ye4[] threadSafeArray = k1h.getThreadSafeArray(rf4Var, k1h.this.a);
            if (threadSafeArray == null) {
                return;
            }
            for (ye4 ye4Var : threadSafeArray) {
                if (ye4Var != null) {
                    ye4Var.connectTrialStart(rf4Var, map);
                }
            }
        }

        @Override // defpackage.ye4
        public void downloadFromBeginning(@kya rf4 rf4Var, @kya kb1 kb1Var, @kya spd spdVar) {
            ye4[] threadSafeArray = k1h.getThreadSafeArray(rf4Var, k1h.this.a);
            if (threadSafeArray == null) {
                return;
            }
            for (ye4 ye4Var : threadSafeArray) {
                if (ye4Var != null) {
                    ye4Var.downloadFromBeginning(rf4Var, kb1Var, spdVar);
                }
            }
        }

        @Override // defpackage.ye4
        public void downloadFromBreakpoint(@kya rf4 rf4Var, @kya kb1 kb1Var) {
            ye4[] threadSafeArray = k1h.getThreadSafeArray(rf4Var, k1h.this.a);
            if (threadSafeArray == null) {
                return;
            }
            for (ye4 ye4Var : threadSafeArray) {
                if (ye4Var != null) {
                    ye4Var.downloadFromBreakpoint(rf4Var, kb1Var);
                }
            }
        }

        @Override // defpackage.ye4
        public void fetchEnd(@kya rf4 rf4Var, int i, long j) {
            ye4[] threadSafeArray = k1h.getThreadSafeArray(rf4Var, k1h.this.a);
            if (threadSafeArray == null) {
                return;
            }
            for (ye4 ye4Var : threadSafeArray) {
                if (ye4Var != null) {
                    ye4Var.fetchEnd(rf4Var, i, j);
                }
            }
        }

        @Override // defpackage.ye4
        public void fetchProgress(@kya rf4 rf4Var, int i, long j) {
            ye4[] threadSafeArray = k1h.getThreadSafeArray(rf4Var, k1h.this.a);
            if (threadSafeArray == null) {
                return;
            }
            for (ye4 ye4Var : threadSafeArray) {
                if (ye4Var != null) {
                    ye4Var.fetchProgress(rf4Var, i, j);
                }
            }
        }

        @Override // defpackage.ye4
        public void fetchStart(@kya rf4 rf4Var, int i, long j) {
            ye4[] threadSafeArray = k1h.getThreadSafeArray(rf4Var, k1h.this.a);
            if (threadSafeArray == null) {
                return;
            }
            for (ye4 ye4Var : threadSafeArray) {
                if (ye4Var != null) {
                    ye4Var.fetchStart(rf4Var, i, j);
                }
            }
        }

        @Override // defpackage.ye4
        public void taskEnd(@kya rf4 rf4Var, @kya pt4 pt4Var, @l1b Exception exc) {
            ye4[] threadSafeArray = k1h.getThreadSafeArray(rf4Var, k1h.this.a);
            if (threadSafeArray == null) {
                return;
            }
            for (ye4 ye4Var : threadSafeArray) {
                if (ye4Var != null) {
                    ye4Var.taskEnd(rf4Var, pt4Var, exc);
                }
            }
            if (k1h.this.b.contains(Integer.valueOf(rf4Var.getId()))) {
                k1h.this.detachListener(rf4Var.getId());
            }
        }

        @Override // defpackage.ye4
        public void taskStart(@kya rf4 rf4Var) {
            ye4[] threadSafeArray = k1h.getThreadSafeArray(rf4Var, k1h.this.a);
            if (threadSafeArray == null) {
                return;
            }
            for (ye4 ye4Var : threadSafeArray) {
                if (ye4Var != null) {
                    ye4Var.taskStart(rf4Var);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ye4[] getThreadSafeArray(rf4 rf4Var, SparseArray<ArrayList<ye4>> sparseArray) {
        ArrayList<ye4> arrayList = sparseArray.get(rf4Var.getId());
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        ye4[] ye4VarArr = new ye4[arrayList.size()];
        arrayList.toArray(ye4VarArr);
        return ye4VarArr;
    }

    public synchronized void addAutoRemoveListenersWhenTaskEnd(int i) {
        if (this.b.contains(Integer.valueOf(i))) {
            return;
        }
        this.b.add(Integer.valueOf(i));
    }

    public synchronized void attachAndEnqueueIfNotRun(@kya rf4 rf4Var, @kya ye4 ye4Var) {
        attachListener(rf4Var, ye4Var);
        if (!b(rf4Var)) {
            rf4Var.enqueue(this.c);
        }
    }

    public synchronized void attachListener(@kya rf4 rf4Var, @kya ye4 ye4Var) {
        try {
            int id = rf4Var.getId();
            ArrayList<ye4> arrayList = this.a.get(id);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.a.put(id, arrayList);
            }
            if (!arrayList.contains(ye4Var)) {
                arrayList.add(ye4Var);
                if (ye4Var instanceof sx8) {
                    ((sx8) ye4Var).setAlwaysRecoverAssistModelIfNotSet(true);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean b(@kya rf4 rf4Var) {
        return ohf.isSameTaskPendingOrRunning(rf4Var);
    }

    public synchronized void detachListener(int i) {
        this.a.remove(i);
    }

    public synchronized void enqueueTaskWithUnifiedListener(@kya rf4 rf4Var, @kya ye4 ye4Var) {
        attachListener(rf4Var, ye4Var);
        rf4Var.enqueue(this.c);
    }

    public synchronized void executeTaskWithUnifiedListener(@kya rf4 rf4Var, @kya ye4 ye4Var) {
        attachListener(rf4Var, ye4Var);
        rf4Var.execute(this.c);
    }

    @kya
    public ye4 getHostListener() {
        return this.c;
    }

    public synchronized void removeAutoRemoveListenersWhenTaskEnd(int i) {
        this.b.remove(Integer.valueOf(i));
    }

    public synchronized void detachListener(ye4 ye4Var) {
        try {
            int size = this.a.size();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < size; i++) {
                ArrayList<ye4> arrayListValueAt = this.a.valueAt(i);
                if (arrayListValueAt != null) {
                    arrayListValueAt.remove(ye4Var);
                    if (arrayListValueAt.isEmpty()) {
                        arrayList.add(Integer.valueOf(this.a.keyAt(i)));
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.a.remove(((Integer) it.next()).intValue());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean detachListener(@kya rf4 rf4Var, ye4 ye4Var) {
        int id = rf4Var.getId();
        ArrayList<ye4> arrayList = this.a.get(id);
        if (arrayList == null) {
            return false;
        }
        boolean zRemove = arrayList.remove(ye4Var);
        if (arrayList.isEmpty()) {
            this.a.remove(id);
        }
        return zRemove;
    }
}
