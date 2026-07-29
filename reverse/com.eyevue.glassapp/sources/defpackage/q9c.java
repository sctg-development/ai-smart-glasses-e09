package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class q9c extends v9c<qn2<Object>, pah<Object>> implements r9c {

    @dza
    public static final b F = new b(null);
    public static final int H = 0;

    @dza
    public static final q9c L;

    @ddf(parameters = 0)
    public static final class a extends x9c<qn2<Object>, pah<Object>> implements r9c.a {
        public static final int F = 8;

        @dza
        public q9c C;

        public a(@dza q9c q9cVar) {
            super(q9cVar);
            this.C = q9cVar;
        }

        public /* bridge */ boolean containsKey(qn2<Object> qn2Var) {
            return super.containsKey(qn2Var);
        }

        public /* bridge */ boolean containsValue(pah<Object> pahVar) {
            return super.containsValue((Object) pahVar);
        }

        public /* bridge */ pah<Object> get(qn2<Object> qn2Var) {
            return (pah) super.get(qn2Var);
        }

        @dza
        public final q9c getMap$runtime_release() {
            return this.C;
        }

        public /* bridge */ pah<Object> getOrDefault(qn2<Object> qn2Var, pah<Object> pahVar) {
            return (pah) super.getOrDefault((Object) qn2Var, pahVar);
        }

        public /* bridge */ pah<Object> remove(qn2<Object> qn2Var) {
            return (pah) super.remove(qn2Var);
        }

        public final void setMap$runtime_release(@dza q9c q9cVar) {
            this.C = q9cVar;
        }

        @Override // defpackage.x9c, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof qn2) {
                return containsKey((qn2<Object>) obj);
            }
            return false;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof pah) {
                return containsValue((pah<Object>) obj);
            }
            return false;
        }

        @Override // defpackage.x9c, java.util.AbstractMap, java.util.Map
        public final /* bridge */ pah<Object> get(Object obj) {
            if (obj instanceof qn2) {
                return get((qn2<Object>) obj);
            }
            return null;
        }

        public final /* bridge */ pah getOrDefault(Object obj, pah pahVar) {
            return !(obj instanceof qn2) ? pahVar : getOrDefault((qn2<Object>) obj, (pah<Object>) pahVar);
        }

        @Override // defpackage.x9c, java.util.AbstractMap, java.util.Map
        public final /* bridge */ pah<Object> remove(Object obj) {
            if (obj instanceof qn2) {
                return remove((qn2<Object>) obj);
            }
            return null;
        }

        @Override // defpackage.x9c, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (obj instanceof qn2) {
                return get((qn2<Object>) obj);
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof qn2) ? obj2 : getOrDefault((qn2<Object>) obj, (pah<Object>) obj2);
        }

        @Override // defpackage.x9c, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (obj instanceof qn2) {
                return remove((qn2<Object>) obj);
            }
            return null;
        }

        @Override // defpackage.x9c, rac.a, r9c.a
        @dza
        public q9c build() {
            q9c q9cVar;
            if (getNode$runtime_release() == this.C.getNode$runtime_release()) {
                q9cVar = this.C;
            } else {
                a(new aoa());
                q9cVar = new q9c(getNode$runtime_release(), size());
            }
            this.C = q9cVar;
            return q9cVar;
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        public static /* synthetic */ void getEmpty$annotations() {
        }

        @dza
        public final q9c getEmpty() {
            return q9c.L;
        }

        private b() {
        }
    }

    static {
        xrg eMPTY$runtime_release = xrg.e.getEMPTY$runtime_release();
        t08.checkNotNull(eMPTY$runtime_release, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.ValueHolder<kotlin.Any?>>");
        L = new q9c(eMPTY$runtime_release, 0);
    }

    public q9c(@dza xrg<qn2<Object>, pah<Object>> xrgVar, int i) {
        super(xrgVar, i);
    }

    public /* bridge */ boolean containsKey(qn2<Object> qn2Var) {
        return super.containsKey(qn2Var);
    }

    public /* bridge */ boolean containsValue(pah<Object> pahVar) {
        return super.containsValue((Object) pahVar);
    }

    @Override // defpackage.wn2
    public /* bridge */ pah<Object> get(qn2<Object> qn2Var) {
        return (pah) super.get(qn2Var);
    }

    @Override // defpackage.v9c, defpackage.t2, defpackage.vk7
    @dza
    public nl7<Map.Entry<qn2<Object>, pah<Object>>> getEntries() {
        return super.getEntries();
    }

    public /* bridge */ pah<Object> getOrDefault(qn2<Object> qn2Var, pah<Object> pahVar) {
        return (pah) super.getOrDefault((Object) qn2Var, pahVar);
    }

    @Override // defpackage.r9c
    @dza
    public r9c putValue(@dza qn2<Object> qn2Var, @dza pah<Object> pahVar) {
        xrg.b<qn2<Object>, pah<Object>> bVarPut = getNode$runtime_release().put(qn2Var.hashCode(), qn2Var, pahVar, 0);
        return bVarPut == null ? this : new q9c(bVarPut.getNode(), size() + bVarPut.getSizeDelta());
    }

    @Override // defpackage.v9c, defpackage.t2, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof qn2) {
            return containsKey((qn2<Object>) obj);
        }
        return false;
    }

    @Override // defpackage.t2, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof pah) {
            return containsValue((pah<Object>) obj);
        }
        return false;
    }

    @Override // defpackage.v9c, defpackage.t2, java.util.Map
    public final /* bridge */ pah<Object> get(Object obj) {
        if (obj instanceof qn2) {
            return get((qn2<Object>) obj);
        }
        return null;
    }

    public final /* bridge */ pah getOrDefault(Object obj, pah pahVar) {
        return !(obj instanceof qn2) ? pahVar : getOrDefault((qn2<Object>) obj, (pah<Object>) pahVar);
    }

    @Override // defpackage.v9c, defpackage.t2, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (obj instanceof qn2) {
            return get((qn2<Object>) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof qn2) ? obj2 : getOrDefault((qn2<Object>) obj, (pah<Object>) obj2);
    }

    @Override // defpackage.v9c, defpackage.rac, defpackage.r9c
    @dza
    public a builder() {
        return new a(this);
    }

    @Override // defpackage.wn2
    public <T> T get(@dza qn2<T> qn2Var) {
        return (T) xn2.read(this, qn2Var);
    }
}
