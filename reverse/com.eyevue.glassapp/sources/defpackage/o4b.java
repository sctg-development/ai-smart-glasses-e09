package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public class o4b<K, V> extends t60<K, V> implements mab<K, V> {
    public transient af9 m;

    private void notifyChange(Object obj) {
        af9 af9Var = this.m;
        if (af9Var != null) {
            af9Var.notifyCallbacks(this, 0, obj);
        }
    }

    @Override // defpackage.mab
    public void addOnMapChangedCallback(mab.a<? extends mab<K, V>, K, V> aVar) {
        if (this.m == null) {
            this.m = new af9();
        }
        this.m.add(aVar);
    }

    @Override // defpackage.rte, java.util.Map
    public void clear() {
        if (isEmpty()) {
            return;
        }
        super.clear();
        notifyChange(null);
    }

    @Override // defpackage.rte, java.util.Map
    public V put(K k, V v) {
        super.put(k, v);
        notifyChange(k);
        return v;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.t60
    public boolean removeAll(Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            int iIndexOfKey = indexOfKey(it.next());
            if (iIndexOfKey >= 0) {
                removeAt(iIndexOfKey);
                z = true;
            }
        }
        return z;
    }

    @Override // defpackage.rte
    public V removeAt(int i) {
        K kKeyAt = keyAt(i);
        V v = (V) super.removeAt(i);
        if (v != null) {
            notifyChange(kKeyAt);
        }
        return v;
    }

    @Override // defpackage.mab
    public void removeOnMapChangedCallback(mab.a<? extends mab<K, V>, K, V> aVar) {
        af9 af9Var = this.m;
        if (af9Var != null) {
            af9Var.remove(aVar);
        }
    }

    @Override // defpackage.t60
    public boolean retainAll(Collection<?> collection) {
        boolean z = false;
        for (int size = size() - 1; size >= 0; size--) {
            if (!collection.contains(keyAt(size))) {
                removeAt(size);
                z = true;
            }
        }
        return z;
    }

    @Override // defpackage.rte
    public V setValueAt(int i, V v) {
        K kKeyAt = keyAt(i);
        V v2 = (V) super.setValueAt(i, v);
        notifyChange(kKeyAt);
        return v2;
    }
}
