package defpackage;

import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@zj7(containerOf = {"B"})
@g17
@np4
public final class fk7<B> extends tg6<Class<? extends B>, B> implements bz1<B>, Serializable {
    public static final fk7<Object> b = new fk7<>(uk7.of());
    public final uk7<Class<? extends B>, B> a;

    public static final class b<B> {
        public final uk7.d<Class<? extends B>, B> a = uk7.builder();

        private static <T> T cast(Class<T> cls, Object obj) {
            return (T) ztc.wrap(cls).cast(obj);
        }

        public fk7<B> build() {
            uk7<Class<? extends B>, B> uk7VarBuildOrThrow = this.a.buildOrThrow();
            return uk7VarBuildOrThrow.isEmpty() ? fk7.of() : new fk7<>(uk7VarBuildOrThrow);
        }

        @vn1
        public <T extends B> b<B> put(Class<T> key, T value) {
            this.a.put(key, value);
            return this;
        }

        @vn1
        public <T extends B> b<B> putAll(Map<? extends Class<? extends T>, ? extends T> map) {
            for (Map.Entry<? extends Class<? extends T>, ? extends T> entry : map.entrySet()) {
                Class key = entry.getKey();
                T value = entry.getValue();
                this.a.put((Class<? extends B>) key, (B) cast(key, value));
            }
            return this;
        }
    }

    public static <B> b<B> builder() {
        return new b<>();
    }

    public static <B, S extends B> fk7<B> copyOf(Map<? extends Class<? extends S>, ? extends S> map) {
        return map instanceof fk7 ? (fk7) map : new b().putAll(map).build();
    }

    public static <B> fk7<B> of() {
        return (fk7<B>) b;
    }

    @Override // defpackage.tg6, defpackage.ch6
    /* JADX INFO: renamed from: a */
    public Map<Class<? extends B>, B> m() {
        return this.a;
    }

    @Override // defpackage.bz1
    @tv1
    public <T extends B> T getInstance(Class<T> cls) {
        return this.a.get(bqc.checkNotNull(cls));
    }

    @Override // defpackage.bz1
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    @tv1
    public <T extends B> T putInstance(Class<T> type, T value) {
        throw new UnsupportedOperationException();
    }

    public Object readResolve() {
        return isEmpty() ? of() : this;
    }

    private fk7(uk7<Class<? extends B>, B> delegate) {
        this.a = delegate;
    }

    public static <B, T extends B> fk7<B> of(Class<T> type, T value) {
        return new fk7<>(uk7.of(type, value));
    }
}
