package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ic9 {

    @p9f({"SMAP\nLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LruCache.kt\nandroidx/collection/LruCacheKt$lruCache$1\n*L\n1#1,355:1\n*E\n"})
    public static final class a extends ah8 implements wm6<Object, Object, Integer> {
        public static final a a = new a();

        public a() {
            super(2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.wm6
        @dza
        public final Integer invoke(@dza Object obj, @dza Object obj2) {
            t08.checkNotNullParameter(obj, "<anonymous parameter 0>");
            t08.checkNotNullParameter(obj2, "<anonymous parameter 1>");
            return 1;
        }
    }

    @p9f({"SMAP\nLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LruCache.kt\nandroidx/collection/LruCacheKt$lruCache$2\n*L\n1#1,355:1\n*E\n"})
    public static final class b extends ah8 implements gm6<Object, Object> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final Object invoke(@dza Object obj) {
            t08.checkNotNullParameter(obj, "it");
            return null;
        }
    }

    @p9f({"SMAP\nLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LruCache.kt\nandroidx/collection/LruCacheKt$lruCache$3\n*L\n1#1,355:1\n*E\n"})
    public static final class c extends ah8 implements en6<Boolean, Object, Object, Object, u1h> {
        public static final c a = new c();

        public c() {
            super(4);
        }

        public final void invoke(boolean z, @dza Object obj, @dza Object obj2, @k1b Object obj3) {
            t08.checkNotNullParameter(obj, "<anonymous parameter 1>");
            t08.checkNotNullParameter(obj2, "<anonymous parameter 2>");
        }

        @Override // defpackage.en6
        public /* bridge */ /* synthetic */ u1h invoke(Boolean bool, Object obj, Object obj2, Object obj3) {
            invoke(bool.booleanValue(), obj, obj2, obj3);
            return u1h.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    @p9f({"SMAP\nLruCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LruCache.kt\nandroidx/collection/LruCacheKt$lruCache$4\n*L\n1#1,355:1\n*E\n"})
    public static final class d<K, V> extends gc9<K, V> {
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

        @Override // defpackage.gc9
        @k1b
        public V create(@dza K k) {
            t08.checkNotNullParameter(k, "key");
            return this.b.invoke(k);
        }

        @Override // defpackage.gc9
        public void entryRemoved(boolean z, @dza K k, @dza V v, @k1b V v2) {
            t08.checkNotNullParameter(k, "key");
            t08.checkNotNullParameter(v, "oldValue");
            this.c.invoke(Boolean.valueOf(z), k, v, v2);
        }

        @Override // defpackage.gc9
        public int sizeOf(@dza K k, @dza V v) {
            t08.checkNotNullParameter(k, "key");
            t08.checkNotNullParameter(v, "value");
            return this.a.invoke(k, v).intValue();
        }
    }

    @dza
    public static final <K, V> gc9<K, V> lruCache(int i, @dza wm6<? super K, ? super V, Integer> wm6Var, @dza gm6<? super K, ? extends V> gm6Var, @dza en6<? super Boolean, ? super K, ? super V, ? super V, u1h> en6Var) {
        t08.checkNotNullParameter(wm6Var, "sizeOf");
        t08.checkNotNullParameter(gm6Var, "create");
        t08.checkNotNullParameter(en6Var, "onEntryRemoved");
        return new d(i, wm6Var, gm6Var, en6Var);
    }

    public static /* synthetic */ gc9 lruCache$default(int i, wm6 wm6Var, gm6 gm6Var, en6 en6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            wm6Var = a.a;
        }
        if ((i2 & 4) != 0) {
            gm6Var = b.a;
        }
        if ((i2 & 8) != 0) {
            en6Var = c.a;
        }
        t08.checkNotNullParameter(wm6Var, "sizeOf");
        t08.checkNotNullParameter(gm6Var, "create");
        t08.checkNotNullParameter(en6Var, "onEntryRemoved");
        return new d(i, wm6Var, gm6Var, en6Var);
    }
}
