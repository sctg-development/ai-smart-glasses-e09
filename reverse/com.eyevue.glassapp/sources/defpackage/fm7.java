package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@jp4
public final class fm7<B> extends tg6<hvg<? extends B>, B> implements gvg<B> {
    public final uk7<hvg<? extends B>, B> a;

    public static final class b<B> {
        public final uk7.d<hvg<? extends B>, B> a;

        public fm7<B> build() {
            return new fm7<>(this.a.buildOrThrow());
        }

        @vn1
        public <T extends B> b<B> put(Class<T> key, T value) {
            this.a.put(hvg.of((Class) key), value);
            return this;
        }

        private b() {
            this.a = uk7.builder();
        }

        @vn1
        public <T extends B> b<B> put(hvg<T> key, T value) {
            this.a.put(key.h(), value);
            return this;
        }
    }

    public static <B> b<B> builder() {
        return new b<>();
    }

    public static <B> fm7<B> of() {
        return new fm7<>(uk7.of());
    }

    @tv1
    private <T extends B> T trustedGet(hvg<T> hvgVar) {
        return this.a.get(hvgVar);
    }

    @Override // defpackage.tg6, defpackage.ch6
    /* JADX INFO: renamed from: a */
    public Map<hvg<? extends B>, B> m() {
        return this.a;
    }

    @Override // defpackage.gvg
    @tv1
    public <T extends B> T getInstance(hvg<T> hvgVar) {
        return (T) trustedGet(hvgVar.h());
    }

    @Override // defpackage.tg6, java.util.Map
    @ka4("Always throws UnsupportedOperationException")
    @Deprecated
    public void putAll(Map<? extends hvg<? extends B>, ? extends B> map) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.gvg
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    @tv1
    public <T extends B> T putInstance(hvg<T> type, T value) {
        throw new UnsupportedOperationException();
    }

    private fm7(uk7<hvg<? extends B>, B> delegate) {
        this.a = delegate;
    }

    @Override // defpackage.gvg
    @tv1
    public <T extends B> T getInstance(Class<T> cls) {
        return (T) trustedGet(hvg.of((Class) cls));
    }

    @Override // defpackage.tg6, java.util.Map
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    @tv1
    public B put(hvg<? extends B> key, B value) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.gvg
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    @tv1
    public <T extends B> T putInstance(Class<T> type, T value) {
        throw new UnsupportedOperationException();
    }
}
