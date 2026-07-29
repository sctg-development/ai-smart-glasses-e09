package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class kg8<K, V> extends og8<K, V> {
    public int e;

    public kg8(K k, V v, mg8<K, V> mg8Var, mg8<K, V> mg8Var2) {
        super(k, v, mg8Var, mg8Var2);
        this.e = -1;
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
        return new kg8(k, v, mg8Var, mg8Var2);
    }

    @Override // defpackage.og8
    public mg8.a b() {
        return mg8.a.BLACK;
    }

    @Override // defpackage.og8
    public void c(mg8<K, V> mg8Var) {
        if (this.e != -1) {
            throw new IllegalStateException("Can't set left after using size");
        }
        super.c(mg8Var);
    }

    @Override // defpackage.mg8
    public boolean isRed() {
        return false;
    }

    @Override // defpackage.mg8
    public int size() {
        if (this.e == -1) {
            this.e = getLeft().size() + 1 + getRight().size();
        }
        return this.e;
    }
}
