package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSnapshotStateMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/StateMapMutableIterator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,372:1\n317#1,4:373\n1#2:377\n1#2:378\n*S KotlinDebug\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/StateMapMutableIterator\n*L\n298#1:373,4\n298#1:377\n*E\n"})
public abstract class nff<K, V> {

    @dza
    public final r7f<K, V> a;

    @dza
    public final Iterator<Map.Entry<K, V>> b;
    public int c;

    @k1b
    public Map.Entry<? extends K, ? extends V> d;

    @k1b
    public Map.Entry<? extends K, ? extends V> e;

    /* JADX WARN: Multi-variable type inference failed */
    public nff(@dza r7f<K, V> r7fVar, @dza Iterator<? extends Map.Entry<? extends K, ? extends V>> it) {
        this.a = r7fVar;
        this.b = it;
        this.c = r7fVar.getModification$runtime_release();
        a();
    }

    public final void a() {
        this.d = this.e;
        this.e = this.b.hasNext() ? this.b.next() : null;
    }

    @k1b
    public final Map.Entry<K, V> b() {
        return this.d;
    }

    public final int c() {
        return this.c;
    }

    @k1b
    public final Map.Entry<K, V> d() {
        return this.e;
    }

    public final <T> T e(@dza dm6<? extends T> dm6Var) {
        if (getMap().getModification$runtime_release() != this.c) {
            throw new ConcurrentModificationException();
        }
        T tInvoke = dm6Var.invoke();
        this.c = getMap().getModification$runtime_release();
        return tInvoke;
    }

    public final void f(@k1b Map.Entry<? extends K, ? extends V> entry) {
        this.d = entry;
    }

    public final void g(int i) {
        this.c = i;
    }

    @dza
    public final Iterator<Map.Entry<K, V>> getIterator() {
        return this.b;
    }

    @dza
    public final r7f<K, V> getMap() {
        return this.a;
    }

    public final void h(@k1b Map.Entry<? extends K, ? extends V> entry) {
        this.e = entry;
    }

    public final boolean hasNext() {
        return this.e != null;
    }

    public final void remove() {
        if (getMap().getModification$runtime_release() != this.c) {
            throw new ConcurrentModificationException();
        }
        Map.Entry<? extends K, ? extends V> entry = this.d;
        if (entry == null) {
            throw new IllegalStateException();
        }
        this.a.remove(entry.getKey());
        this.d = null;
        u1h u1hVar = u1h.a;
        this.c = getMap().getModification$runtime_release();
    }
}
