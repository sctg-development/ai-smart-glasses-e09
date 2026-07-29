package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class ng8<K, V> extends og8<K, V> {
    public ng8(K k, V v) {
        super(k, v, lg8.getInstance(), lg8.getInstance());
    }

    @Override // defpackage.og8
    public og8<K, V> a(K k, V v, mg8<K, V> mg8Var, mg8<K, V> mg8Var2) {
        if (k == null) {
            k = getKey();
        }
        if (v == null) {
            v = getValue();
        }
        if (mg8Var == null) {
            mg8Var = getLeft();
        }
        if (mg8Var2 == null) {
            mg8Var2 = getRight();
        }
        return new ng8(k, v, mg8Var, mg8Var2);
    }

    @Override // defpackage.og8
    public mg8.a b() {
        return mg8.a.RED;
    }

    @Override // defpackage.mg8
    public boolean isRed() {
        return true;
    }

    @Override // defpackage.mg8
    public int size() {
        return getLeft().size() + 1 + getRight().size();
    }

    public ng8(K k, V v, mg8<K, V> mg8Var, mg8<K, V> mg8Var2) {
        super(k, v, mg8Var, mg8Var2);
    }
}
