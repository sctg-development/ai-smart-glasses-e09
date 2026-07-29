package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
public class lg8<K, V> implements mg8<K, V> {
    public static final lg8 a = new lg8();

    private lg8() {
    }

    public static <K, V> lg8<K, V> getInstance() {
        return a;
    }

    @Override // defpackage.mg8
    public mg8<K, V> copy(K k, V v, mg8.a aVar, mg8<K, V> mg8Var, mg8<K, V> mg8Var2) {
        return this;
    }

    @Override // defpackage.mg8
    public K getKey() {
        return null;
    }

    @Override // defpackage.mg8
    public mg8<K, V> getLeft() {
        return this;
    }

    @Override // defpackage.mg8
    public mg8<K, V> getMax() {
        return this;
    }

    @Override // defpackage.mg8
    public mg8<K, V> getMin() {
        return this;
    }

    @Override // defpackage.mg8
    public mg8<K, V> getRight() {
        return this;
    }

    @Override // defpackage.mg8
    public V getValue() {
        return null;
    }

    @Override // defpackage.mg8
    public void inOrderTraversal(mg8.b<K, V> bVar) {
    }

    @Override // defpackage.mg8
    public mg8<K, V> insert(K k, V v, Comparator<K> comparator) {
        return new ng8(k, v);
    }

    @Override // defpackage.mg8
    public boolean isEmpty() {
        return true;
    }

    @Override // defpackage.mg8
    public boolean isRed() {
        return false;
    }

    @Override // defpackage.mg8
    public mg8<K, V> remove(K k, Comparator<K> comparator) {
        return this;
    }

    @Override // defpackage.mg8
    public boolean shortCircuitingInOrderTraversal(mg8.c<K, V> cVar) {
        return true;
    }

    @Override // defpackage.mg8
    public boolean shortCircuitingReverseOrderTraversal(mg8.c<K, V> cVar) {
        return true;
    }

    @Override // defpackage.mg8
    public int size() {
        return 0;
    }
}
