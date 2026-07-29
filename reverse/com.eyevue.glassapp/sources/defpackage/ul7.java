package defpackage;

import java.util.AbstractMap;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.EmptyStackException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public class ul7<K, V> implements Iterator<Map.Entry<K, V>> {
    public final ArrayDeque<og8<K, V>> a = new ArrayDeque<>();
    public final boolean b;

    public ul7(mg8<K, V> mg8Var, K k, Comparator<K> comparator, boolean z) {
        this.b = z;
        while (!mg8Var.isEmpty()) {
            int iCompare = k != null ? z ? comparator.compare(k, mg8Var.getKey()) : comparator.compare(mg8Var.getKey(), k) : 1;
            if (iCompare < 0) {
                mg8Var = z ? mg8Var.getLeft() : mg8Var.getRight();
            } else if (iCompare == 0) {
                this.a.push((og8) mg8Var);
                return;
            } else {
                this.a.push((og8) mg8Var);
                mg8Var = z ? mg8Var.getRight() : mg8Var.getLeft();
            }
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.a.size() > 0;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove called on immutable collection");
    }

    @Override // java.util.Iterator
    public Map.Entry<K, V> next() {
        try {
            og8<K, V> og8VarPop = this.a.pop();
            AbstractMap.SimpleEntry simpleEntry = new AbstractMap.SimpleEntry(og8VarPop.getKey(), og8VarPop.getValue());
            if (this.b) {
                for (mg8<K, V> left = og8VarPop.getLeft(); !left.isEmpty(); left = left.getRight()) {
                    this.a.push((og8) left);
                }
            } else {
                for (mg8<K, V> right = og8VarPop.getRight(); !right.isEmpty(); right = right.getLeft()) {
                    this.a.push((og8) right);
                }
            }
            return simpleEntry;
        } catch (EmptyStackException unused) {
            throw new NoSuchElementException();
        }
    }
}
