package defpackage;

import com.bumptech.glide.Priority;
import com.bumptech.glide.c;
import com.bumptech.glide.load.data.a;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class pj3<Transcode> {
    public final List<jga.a<?>> a = new ArrayList();
    public final List<md8> b = new ArrayList();
    public c c;
    public Object d;
    public int e;
    public int f;
    public Class<?> g;
    public sj3.e h;
    public oqb i;
    public Map<Class<?>, lng<?>> j;
    public Class<Transcode> k;
    public boolean l;
    public boolean m;
    public md8 n;
    public Priority o;
    public q74 p;
    public boolean q;
    public boolean r;

    public void a() {
        this.c = null;
        this.d = null;
        this.n = null;
        this.g = null;
        this.k = null;
        this.i = null;
        this.o = null;
        this.j = null;
        this.p = null;
        this.a.clear();
        this.l = false;
        this.b.clear();
        this.m = false;
    }

    public v60 b() {
        return this.c.getArrayPool();
    }

    public List<md8> c() {
        if (!this.m) {
            this.m = true;
            this.b.clear();
            List<jga.a<?>> listG = g();
            int size = listG.size();
            for (int i = 0; i < size; i++) {
                jga.a<?> aVar = listG.get(i);
                if (!this.b.contains(aVar.a)) {
                    this.b.add(aVar.a);
                }
                for (int i2 = 0; i2 < aVar.b.size(); i2++) {
                    if (!this.b.contains(aVar.b.get(i2))) {
                        this.b.add(aVar.b.get(i2));
                    }
                }
            }
        }
        return this.b;
    }

    public o74 d() {
        return this.h.getDiskCache();
    }

    public q74 e() {
        return this.p;
    }

    public int f() {
        return this.f;
    }

    public List<jga.a<?>> g() {
        if (!this.l) {
            this.l = true;
            this.a.clear();
            List modelLoaders = this.c.getRegistry().getModelLoaders(this.d);
            int size = modelLoaders.size();
            for (int i = 0; i < size; i++) {
                jga.a<?> aVarBuildLoadData = ((jga) modelLoaders.get(i)).buildLoadData(this.d, this.e, this.f, this.i);
                if (aVarBuildLoadData != null) {
                    this.a.add(aVarBuildLoadData);
                }
            }
        }
        return this.a;
    }

    public <Data> kz8<Data, ?, Transcode> h(Class<Data> cls) {
        return this.c.getRegistry().getLoadPath(cls, this.g, this.k);
    }

    public Class<?> i() {
        return this.d.getClass();
    }

    public List<jga<File, ?>> j(File file) throws cfd.c {
        return this.c.getRegistry().getModelLoaders(file);
    }

    public oqb k() {
        return this.i;
    }

    public Priority l() {
        return this.o;
    }

    public List<Class<?>> m() {
        return this.c.getRegistry().getRegisteredResourceClasses(this.d.getClass(), this.g, this.k);
    }

    public <Z> wnd<Z> n(jnd<Z> jndVar) {
        return this.c.getRegistry().getResultEncoder(jndVar);
    }

    public <T> a<T> o(T t) {
        return this.c.getRegistry().getRewinder(t);
    }

    public md8 p() {
        return this.n;
    }

    public <X> ft4<X> q(X x) throws cfd.e {
        return this.c.getRegistry().getSourceEncoder(x);
    }

    public Class<?> r() {
        return this.k;
    }

    public <Z> lng<Z> s(Class<Z> cls) {
        lng<Z> lngVar = (lng) this.j.get(cls);
        if (lngVar == null) {
            for (Map.Entry<Class<?>, lng<?>> entry : this.j.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    lngVar = (lng) entry.getValue();
                    break;
                }
            }
        }
        if (lngVar != null) {
            return lngVar;
        }
        if (!this.j.isEmpty() || !this.q) {
            return a2h.get();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    public int t() {
        return this.e;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean u(Class<?> cls) {
        return h(cls) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <R> void v(c cVar, Object obj, md8 md8Var, int i, int i2, q74 q74Var, Class<?> cls, Class<R> cls2, Priority priority, oqb oqbVar, Map<Class<?>, lng<?>> map, boolean z, boolean z2, sj3.e eVar) {
        this.c = cVar;
        this.d = obj;
        this.n = md8Var;
        this.e = i;
        this.f = i2;
        this.p = q74Var;
        this.g = cls;
        this.h = eVar;
        this.k = cls2;
        this.o = priority;
        this.i = oqbVar;
        this.j = map;
        this.q = z;
        this.r = z2;
    }

    public boolean w(jnd<?> jndVar) {
        return this.c.getRegistry().isResourceEncoderAvailable(jndVar);
    }

    public boolean x() {
        return this.r;
    }

    public boolean y(md8 md8Var) {
        List<jga.a<?>> listG = g();
        int size = listG.size();
        for (int i = 0; i < size; i++) {
            if (listG.get(i).a.equals(md8Var)) {
                return true;
            }
        }
        return false;
    }
}
