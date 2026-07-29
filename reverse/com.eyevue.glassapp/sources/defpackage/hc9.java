package defpackage;

import android.util.LruCache;

/* JADX INFO: loaded from: classes.dex */
public final class hc9 {

    @p9f({"SMAP\nLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LruCache.kt\nandroidx/core/util/LruCacheKt$lruCache$1\n*L\n1#1,54:1\n*E\n"})
    public static final class a extends ah8 implements wm6<Object, Object, Integer> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.wm6
        @dza
        public final Integer invoke(@dza Object obj, @dza Object obj2) {
            return 1;
        }
    }

    @p9f({"SMAP\nLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LruCache.kt\nandroidx/core/util/LruCacheKt$lruCache$2\n*L\n1#1,54:1\n*E\n"})
    public static final class b extends ah8 implements gm6<Object, Object> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final Object invoke(@dza Object obj) {
            return null;
        }
    }

    @p9f({"SMAP\nLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LruCache.kt\nandroidx/core/util/LruCacheKt$lruCache$3\n*L\n1#1,54:1\n*E\n"})
    public static final class c extends ah8 implements en6<Boolean, Object, Object, Object, u1h> {
        public static final c a = new c();

        public c() {
            super(4);
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(Boolean bool, Object obj, Object obj2, Object obj3) {
            invoke(bool.booleanValue(), obj, obj2, obj3);
            return u1h.a;
        }

        public final void invoke(boolean z, @dza Object obj, @dza Object obj2, @k1b Object obj3) {
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    @p9f({"SMAP\nLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LruCache.kt\nandroidx/core/util/LruCacheKt$lruCache$4\n*L\n1#1,54:1\n*E\n"})
    public static final class d<K, V> extends LruCache<K, V> {
        public final /* synthetic */ wm6<K, V, Integer> a;
        public final /* synthetic */ gm6<K, V> b;
        public final /* synthetic */ en6<Boolean, K, V, V, u1h> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(int i, wm6<? super K, ? super V, Integer> wm6Var, gm6<? super K, ? extends V> gm6Var, en6<? super Boolean, ? super K, ? super V, ? super V, u1h> en6Var) {
            super(i);
            this.a = wm6Var;
            this.b = gm6Var;
            this.c = en6Var;
        }

        @Override // android.util.LruCache
        @k1b
        public V create(@dza K k) {
            return this.b.invoke(k);
        }

        @Override // android.util.LruCache
        public void entryRemoved(boolean z, @dza K k, @dza V v, @k1b V v2) {
            this.c.invoke(Boolean.valueOf(z), k, v, v2);
        }

        @Override // android.util.LruCache
        public int sizeOf(@dza K k, @dza V v) {
            return this.a.invoke(k, v).intValue();
        }
    }

    @dza
    public static final <K, V> LruCache<K, V> lruCache(int i, @dza wm6<? super K, ? super V, Integer> wm6Var, @dza gm6<? super K, ? extends V> gm6Var, @dza en6<? super Boolean, ? super K, ? super V, ? super V, u1h> en6Var) {
        return new d(i, wm6Var, gm6Var, en6Var);
    }

    public static /* synthetic */ LruCache lruCache$default(int i, wm6 wm6Var, gm6 gm6Var, en6 en6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            wm6Var = a.a;
        }
        if ((i2 & 4) != 0) {
            gm6Var = b.a;
        }
        if ((i2 & 8) != 0) {
            en6Var = c.a;
        }
        return new d(i, wm6Var, gm6Var, en6Var);
    }
}
