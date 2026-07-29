package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class hl1<K, V> extends t60<K, V> {
    public int m;

    @Override // defpackage.rte, java.util.Map
    public void clear() {
        this.m = 0;
        super.clear();
    }

    @Override // defpackage.rte, java.util.Map
    public int hashCode() {
        if (this.m == 0) {
            this.m = super.hashCode();
        }
        return this.m;
    }

    @Override // defpackage.rte, java.util.Map
    public V put(K k, V v) {
        this.m = 0;
        return (V) super.put(k, v);
    }

    @Override // defpackage.rte
    public void putAll(rte<? extends K, ? extends V> rteVar) {
        this.m = 0;
        super.putAll(rteVar);
    }

    @Override // defpackage.rte
    public V removeAt(int i) {
        this.m = 0;
        return (V) super.removeAt(i);
    }

    @Override // defpackage.rte
    public V setValueAt(int i, V v) {
        this.m = 0;
        return (V) super.setValueAt(i, v);
    }
}
