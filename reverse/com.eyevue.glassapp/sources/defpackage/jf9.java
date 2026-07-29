package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public final class jf9<K, V> extends we8<K, V, Map.Entry<? extends K, ? extends V>> {

    @dza
    public final hhe c;

    public static final class a<K, V> implements Map.Entry<K, V>, cc8 {
        public final K a;
        public final V b;

        public a(K k, V v) {
            this.a = k;
            this.b = v;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a copy$default(a aVar, Object obj, Object obj2, int i, Object obj3) {
            if ((i & 1) != 0) {
                obj = aVar.a;
            }
            if ((i & 2) != 0) {
                obj2 = aVar.b;
            }
            return aVar.copy(obj, obj2);
        }

        public final K component1() {
            return this.a;
        }

        public final V component2() {
            return this.b;
        }

        @dza
        public final a<K, V> copy(K k, V v) {
            return new a<>(k, v);
        }

        @Override // java.util.Map.Entry
        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return t08.areEqual(this.a, aVar.a) && t08.areEqual(this.b, aVar.b);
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
        public int hashCode() {
            K k = this.a;
            int iHashCode = (k == null ? 0 : k.hashCode()) * 31;
            V v = this.b;
            return iHashCode + (v != null ? v.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public V setValue(V v) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @dza
        public String toString() {
            return "MapEntry(key=" + this.a + ", value=" + this.b + ')';
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jf9(@dza final tc8<K> tc8Var, @dza final tc8<V> tc8Var2) {
        super(tc8Var, tc8Var2, null);
        t08.checkNotNullParameter(tc8Var, "keySerializer");
        t08.checkNotNullParameter(tc8Var2, "valueSerializer");
        this.c = phe.buildSerialDescriptor("kotlin.collections.Map.Entry", knf.c.a, new hhe[0], new gm6() { // from class: if9
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return jf9.descriptor$lambda$0(tc8Var, tc8Var2, (az1) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h descriptor$lambda$0(tc8 tc8Var, tc8 tc8Var2, az1 az1Var) {
        t08.checkNotNullParameter(az1Var, "$this$buildSerialDescriptor");
        az1.element$default(az1Var, "key", tc8Var.getDescriptor(), null, false, 12, null);
        az1.element$default(az1Var, "value", tc8Var2.getDescriptor(), null, false, 12, null);
        return u1h.a;
    }

    @Override // defpackage.we8
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public K getKey(@dza Map.Entry<? extends K, ? extends V> entry) {
        t08.checkNotNullParameter(entry, "<this>");
        return entry.getKey();
    }

    @Override // defpackage.we8
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public V getValue(@dza Map.Entry<? extends K, ? extends V> entry) {
        t08.checkNotNullParameter(entry, "<this>");
        return entry.getValue();
    }

    @Override // defpackage.we8
    @dza
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Map.Entry<K, V> toResult(K k, V v) {
        return new a(k, v);
    }

    @Override // defpackage.tc8, defpackage.gie, defpackage.t04
    @dza
    public hhe getDescriptor() {
        return this.c;
    }
}
