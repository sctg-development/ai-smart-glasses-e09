package androidx.constraintlayout.widget;

import android.util.SparseIntArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public static final int c = -1;
    public SparseIntArray a = new SparseIntArray();
    public HashMap<Integer, HashSet<WeakReference<a>>> b = new HashMap<>();

    public interface a {
        void onNewValue(int key, int newValue, int oldValue);
    }

    public void addListener(int key, a listener) {
        HashSet<WeakReference<a>> hashSet = this.b.get(Integer.valueOf(key));
        if (hashSet == null) {
            hashSet = new HashSet<>();
            this.b.put(Integer.valueOf(key), hashSet);
        }
        hashSet.add(new WeakReference<>(listener));
    }

    public void clearListeners() {
        this.b.clear();
    }

    public void fireNewValue(int key, int value) {
        int i = this.a.get(key, -1);
        if (i == value) {
            return;
        }
        this.a.put(key, value);
        HashSet<WeakReference<a>> hashSet = this.b.get(Integer.valueOf(key));
        if (hashSet == null) {
            return;
        }
        Iterator<WeakReference<a>> it = hashSet.iterator();
        boolean z = false;
        while (it.hasNext()) {
            a aVar = it.next().get();
            if (aVar != null) {
                aVar.onNewValue(key, value, i);
            } else {
                z = true;
            }
        }
        if (z) {
            ArrayList arrayList = new ArrayList();
            for (WeakReference<a> weakReference : hashSet) {
                if (weakReference.get() == null) {
                    arrayList.add(weakReference);
                }
            }
            hashSet.removeAll(arrayList);
        }
    }

    public int getValue(int key) {
        return this.a.get(key, -1);
    }

    public void removeListener(int key, a listener) {
        HashSet<WeakReference<a>> hashSet = this.b.get(Integer.valueOf(key));
        if (hashSet == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (WeakReference<a> weakReference : hashSet) {
            a aVar = weakReference.get();
            if (aVar == null || aVar == listener) {
                arrayList.add(weakReference);
            }
        }
        hashSet.removeAll(arrayList);
    }

    public void removeListener(a listener) {
        Iterator<Integer> it = this.b.keySet().iterator();
        while (it.hasNext()) {
            removeListener(it.next().intValue(), listener);
        }
    }
}
