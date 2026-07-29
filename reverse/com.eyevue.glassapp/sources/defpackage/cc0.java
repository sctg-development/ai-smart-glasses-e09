package defpackage;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/1764")
@ak7
public final class cc0 {
    public static final IdentityHashMap<c<?>, Object> b;
    public static final cc0 c;
    public static final /* synthetic */ boolean d = false;
    public final IdentityHashMap<c<?>, Object> a;

    public static final class b {
        public static final /* synthetic */ boolean c = false;
        public cc0 a;
        public IdentityHashMap<c<?>, Object> b;

        private IdentityHashMap<c<?>, Object> data(int i) {
            if (this.b == null) {
                this.b = new IdentityHashMap<>(i);
            }
            return this.b;
        }

        public cc0 build() {
            if (this.b != null) {
                for (Map.Entry entry : this.a.a.entrySet()) {
                    if (!this.b.containsKey(entry.getKey())) {
                        this.b.put((c) entry.getKey(), entry.getValue());
                    }
                }
                this.a = new cc0(this.b);
                this.b = null;
            }
            return this.a;
        }

        @h55("https://github.com/grpc/grpc-java/issues/5777")
        public <T> b discard(c<T> cVar) {
            if (this.a.a.containsKey(cVar)) {
                IdentityHashMap identityHashMap = new IdentityHashMap(this.a.a);
                identityHashMap.remove(cVar);
                this.a = new cc0(identityHashMap);
            }
            IdentityHashMap<c<?>, Object> identityHashMap2 = this.b;
            if (identityHashMap2 != null) {
                identityHashMap2.remove(cVar);
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <T> b set(c<T> cVar, T t) {
            data(1).put(cVar, t);
            return this;
        }

        public b setAll(cc0 cc0Var) {
            data(cc0Var.a.size()).putAll(cc0Var.a);
            return this;
        }

        private b(cc0 cc0Var) {
            this.a = cc0Var;
        }
    }

    @ak7
    public static final class c<T> {
        public final String a;

        private c(String str) {
            this.a = str;
        }

        public static <T> c<T> create(String str) {
            return new c<>(str);
        }

        @Deprecated
        public static <T> c<T> of(String str) {
            return new c<>(str);
        }

        public String toString() {
            return this.a;
        }
    }

    static {
        IdentityHashMap<c<?>, Object> identityHashMap = new IdentityHashMap<>();
        b = identityHashMap;
        c = new cc0(identityHashMap);
    }

    @Deprecated
    public static b newBuilder(cc0 cc0Var) {
        bqc.checkNotNull(cc0Var, "base");
        return new b();
    }

    public Set<c<?>> b() {
        return Collections.unmodifiableSet(this.a.keySet());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cc0.class != obj.getClass()) {
            return false;
        }
        cc0 cc0Var = (cc0) obj;
        if (this.a.size() != cc0Var.a.size()) {
            return false;
        }
        for (Map.Entry<c<?>, Object> entry : this.a.entrySet()) {
            if (!cc0Var.a.containsKey(entry.getKey()) || !v3b.equal(entry.getValue(), cc0Var.a.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    @i1b
    public <T> T get(c<T> cVar) {
        return (T) this.a.get(cVar);
    }

    public int hashCode() {
        int iHashCode = 0;
        for (Map.Entry<c<?>, Object> entry : this.a.entrySet()) {
            iHashCode += v3b.hashCode(entry.getKey(), entry.getValue());
        }
        return iHashCode;
    }

    @Deprecated
    public Set<c<?>> keys() {
        return Collections.unmodifiableSet(this.a.keySet());
    }

    public b toBuilder() {
        return new b();
    }

    public String toString() {
        return this.a.toString();
    }

    private cc0(IdentityHashMap<c<?>, Object> identityHashMap) {
        this.a = identityHashMap;
    }

    public static b newBuilder() {
        return new b();
    }
}
