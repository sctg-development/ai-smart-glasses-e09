package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
public interface mg8<K, V> {

    public enum a {
        RED,
        BLACK
    }

    public static abstract class b<K, V> implements c<K, V> {
        @Override // mg8.c
        public boolean shouldContinue(K k, V v) {
            visitEntry(k, v);
            return true;
        }

        public abstract void visitEntry(K k, V v);
    }

    public interface c<K, V> {
        boolean shouldContinue(K k, V v);
    }

    mg8<K, V> copy(K k, V v, a aVar, mg8<K, V> mg8Var, mg8<K, V> mg8Var2);

    K getKey();

    mg8<K, V> getLeft();

    mg8<K, V> getMax();

    mg8<K, V> getMin();

    mg8<K, V> getRight();

    V getValue();

    void inOrderTraversal(b<K, V> bVar);

    mg8<K, V> insert(K k, V v, Comparator<K> comparator);

    boolean isEmpty();

    boolean isRed();

    mg8<K, V> remove(K k, Comparator<K> comparator);

    boolean shortCircuitingInOrderTraversal(c<K, V> cVar);

    boolean shortCircuitingReverseOrderTraversal(c<K, V> cVar);

    int size();
}
