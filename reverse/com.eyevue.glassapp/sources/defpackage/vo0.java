package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public abstract class vo0<T> {
    public final ArrayList<T> a = new ArrayList<>();
    public final Handler b = new Handler(Looper.getMainLooper());

    public static class a<T> implements Runnable {
        public final ArrayList<T> a;
        public final b<T> b;

        public a(ArrayList<T> arrayList, b<T> bVar) {
            this.a = arrayList;
            this.b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ArrayList<T> arrayList = this.a;
            if (arrayList == null || arrayList.isEmpty() || this.b == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList(this.a);
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                this.b.onHandle((T) obj);
            }
        }
    }

    public interface b<T> {
        void onHandle(T t);
    }

    public void a(b<T> bVar) {
        if (bVar == null) {
            return;
        }
        a aVar = new a(this.a, bVar);
        if (Thread.currentThread().getId() == Looper.getMainLooper().getThread().getId()) {
            aVar.run();
        } else {
            this.b.post(aVar);
        }
    }

    public boolean addCallback(T t) {
        if (t == null) {
            return false;
        }
        boolean zContains = this.a.contains(t);
        return !zContains ? this.a.add(t) : zContains;
    }

    public void release() {
        this.a.clear();
        this.b.removeCallbacksAndMessages(null);
    }

    public boolean removeCallback(T t) {
        if (t == null || this.a.isEmpty()) {
            return false;
        }
        return this.a.remove(t);
    }
}
