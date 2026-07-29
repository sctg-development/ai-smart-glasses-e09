package defpackage;

import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
@g17
@mp4
public abstract class qg6<K, V> extends gf6<K, V> implements tz8<K, V> {

    public static abstract class a<K, V> extends qg6<K, V> {
        public final tz8<K, V> a;

        public a(tz8<K, V> delegate) {
            this.a = (tz8) bqc.checkNotNull(delegate);
        }

        @Override // defpackage.qg6, defpackage.gf6, defpackage.ch6
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final tz8<K, V> m() {
            return this.a;
        }
    }

    @Override // defpackage.tz8, defpackage.bn6
    public V apply(K key) {
        return m().apply(key);
    }

    @Override // defpackage.gf6, defpackage.ch6
    /* JADX INFO: renamed from: b */
    public abstract tz8<K, V> m();

    @Override // defpackage.tz8
    @vn1
    public V get(K key) throws ExecutionException {
        return m().get(key);
    }

    @Override // defpackage.tz8
    @vn1
    public uk7<K, V> getAll(Iterable<? extends K> keys) throws ExecutionException {
        return m().getAll(keys);
    }

    @Override // defpackage.tz8
    @vn1
    public V getUnchecked(K key) {
        return m().getUnchecked(key);
    }

    @Override // defpackage.tz8
    public void refresh(K key) {
        m().refresh(key);
    }
}
