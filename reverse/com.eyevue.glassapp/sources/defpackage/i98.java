package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: loaded from: classes7.dex */
@zhe(with = k98.class)
public final class i98 extends a88 implements Map<String, a88>, cc8 {

    @dza
    public static final a Companion = new a(null);

    @dza
    public final Map<String, a88> a;

    public static final class a {
        private a() {
        }

        @dza
        public final tc8<i98> serializer() {
            return k98.a;
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i98(@dza Map<String, ? extends a88> map) {
        super(null);
        t08.checkNotNullParameter(map, "content");
        this.a = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toString$lambda$1(Map.Entry entry) {
        t08.checkNotNullParameter(entry, "<destruct>");
        String str = (String) entry.getKey();
        a88 a88Var = (a88) entry.getValue();
        StringBuilder sb = new StringBuilder();
        rkf.printQuoted(sb, str);
        sb.append(':');
        sb.append(a88Var);
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: compute, reason: avoid collision after fix types in other method */
    public a88 compute2(String str, BiFunction<? super String, ? super a88, ? extends a88> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: computeIfAbsent, reason: avoid collision after fix types in other method */
    public a88 computeIfAbsent2(String str, Function<? super String, ? extends a88> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: computeIfPresent, reason: avoid collision after fix types in other method */
    public a88 computeIfPresent2(String str, BiFunction<? super String, ? super a88, ? extends a88> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean containsKey(@dza String str) {
        t08.checkNotNullParameter(str, "key");
        return this.a.containsKey(str);
    }

    public boolean containsValue(@dza a88 a88Var) {
        t08.checkNotNullParameter(a88Var, "value");
        return this.a.containsValue(a88Var);
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map.Entry<String, a88>> entrySet() {
        return getEntries();
    }

    @Override // java.util.Map
    public boolean equals(@k1b Object obj) {
        return t08.areEqual(this.a, obj);
    }

    @k1b
    public a88 get(@dza String str) {
        t08.checkNotNullParameter(str, "key");
        return this.a.get(str);
    }

    @dza
    public Set<Map.Entry<String, a88>> getEntries() {
        return this.a.entrySet();
    }

    @dza
    public Set<String> getKeys() {
        return this.a.keySet();
    }

    public int getSize() {
        return this.a.size();
    }

    @dza
    public Collection<a88> getValues() {
        return this.a.values();
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.Map
    public final /* bridge */ Set<String> keySet() {
        return getKeys();
    }

    /* JADX INFO: renamed from: merge, reason: avoid collision after fix types in other method */
    public a88 merge2(String str, a88 a88Var, BiFunction<? super a88, ? super a88, ? extends a88> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: put, reason: avoid collision after fix types in other method */
    public a88 put2(String str, a88 a88Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends a88> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: putIfAbsent, reason: avoid collision after fix types in other method */
    public a88 putIfAbsent2(String str, a88 a88Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Map
    public a88 remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: replace, reason: avoid collision after fix types in other method */
    public a88 replace2(String str, a88 a88Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void replaceAll(BiFunction<? super String, ? super a88, ? extends a88> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    @dza
    public String toString() {
        return d92.joinToString$default(this.a.entrySet(), ",", "{", qqh.e, 0, null, new gm6() { // from class: h98
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return i98.toString$lambda$1((Map.Entry) obj);
            }
        }, 24, null);
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<a88> values() {
        return getValues();
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ a88 compute(String str, BiFunction<? super String, ? super a88, ? extends a88> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ a88 computeIfAbsent(String str, Function<? super String, ? extends a88> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ a88 computeIfPresent(String str, BiFunction<? super String, ? super a88, ? extends a88> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof String) {
            return containsKey((String) obj);
        }
        return false;
    }

    @Override // java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof a88) {
            return containsValue((a88) obj);
        }
        return false;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Map
    public final /* bridge */ a88 get(Object obj) {
        if (obj instanceof String) {
            return get((String) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ a88 merge(String str, a88 a88Var, BiFunction<? super a88, ? super a88, ? extends a88> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ a88 put(String str, a88 a88Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ a88 putIfAbsent(String str, a88 a88Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ a88 replace(String str, a88 a88Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ a88 get(Object obj) {
        if (obj instanceof String) {
            return get((String) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public /* bridge */ /* synthetic */ boolean replace(String str, a88 a88Var, a88 a88Var2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: replace, reason: avoid collision after fix types in other method */
    public boolean replace2(String str, a88 a88Var, a88 a88Var2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
