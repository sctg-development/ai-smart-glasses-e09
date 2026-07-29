package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class mff<K, V> extends nff<K, V> implements Iterator<Map.Entry<K, V>>, fc8 {

    @p9f({"SMAP\nSnapshotStateMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/StateMapMutableEntriesIterator$next$1\n+ 2 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/StateMapMutableIterator\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,372:1\n317#2,4:373\n1#3:377\n*S KotlinDebug\n*F\n+ 1 SnapshotStateMap.kt\nandroidx/compose/runtime/snapshots/StateMapMutableEntriesIterator$next$1\n*L\n334#1:373,4\n334#1:377\n*E\n"})
    public static final class a implements Map.Entry<K, V>, ic8.a {
        public final K a;
        public V b;
        public final /* synthetic */ mff<K, V> c;

        public a(mff<K, V> mffVar) {
            this.c = mffVar;
            Map.Entry<K, V> entryB = mffVar.b();
            t08.checkNotNull(entryB);
            this.a = entryB.getKey();
            Map.Entry<K, V> entryB2 = mffVar.b();
            t08.checkNotNull(entryB2);
            this.b = entryB2.getValue();
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.b;
        }

        @Override // java.util.Map.Entry
        public void setValue(V v) {
            this.b = v;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Map.Entry
        public V setValue(V v) {
            mff<K, V> mffVar = this.c;
            if (mffVar.getMap().getModification$runtime_release() != mffVar.c) {
                throw new ConcurrentModificationException();
            }
            V v2 = (V) getValue();
            mffVar.getMap().put(getKey(), v);
            setValue((Object) v);
            return v2;
        }
    }

    public mff(@dza r7f<K, V> r7fVar, @dza Iterator<? extends Map.Entry<? extends K, ? extends V>> it) {
        super(r7fVar, it);
    }

    @Override // java.util.Iterator
    @dza
    public Map.Entry<K, V> next() {
        a();
        if (b() != null) {
            return new a(this);
        }
        throw new IllegalStateException();
    }
}
