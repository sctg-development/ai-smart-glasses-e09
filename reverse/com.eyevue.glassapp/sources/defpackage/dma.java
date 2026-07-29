package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class dma {
    public static final c e = new c();
    public static final jga<Object, Object> f = new a();
    public final List<b<?, ?>> a;
    public final c b;
    public final Set<b<?, ?>> c;
    public final wmc.a<List<Throwable>> d;

    public static class a implements jga<Object, Object> {
        @Override // defpackage.jga
        @l1b
        public jga.a<Object> buildLoadData(@kya Object obj, int i, int i2, @kya oqb oqbVar) {
            return null;
        }

        @Override // defpackage.jga
        public boolean handles(@kya Object obj) {
            return false;
        }
    }

    public static class b<Model, Data> {
        public final Class<Model> a;
        public final Class<Data> b;
        public final kga<? extends Model, ? extends Data> c;

        public b(@kya Class<Model> cls, @kya Class<Data> cls2, @kya kga<? extends Model, ? extends Data> kgaVar) {
            this.a = cls;
            this.b = cls2;
            this.c = kgaVar;
        }

        public boolean handles(@kya Class<?> cls, @kya Class<?> cls2) {
            return handles(cls) && this.b.isAssignableFrom(cls2);
        }

        public boolean handles(@kya Class<?> cls) {
            return this.a.isAssignableFrom(cls);
        }
    }

    public static class c {
        @kya
        public <Model, Data> cma<Model, Data> build(@kya List<jga<Model, Data>> list, @kya wmc.a<List<Throwable>> aVar) {
            return new cma<>(list, aVar);
        }
    }

    public dma(@kya wmc.a<List<Throwable>> aVar) {
        this(aVar, e);
    }

    private <Model, Data> void add(@kya Class<Model> cls, @kya Class<Data> cls2, @kya kga<? extends Model, ? extends Data> kgaVar, boolean z) {
        b<?, ?> bVar = new b<>(cls, cls2, kgaVar);
        List<b<?, ?>> list = this.a;
        list.add(z ? list.size() : 0, bVar);
    }

    @kya
    private static <Model, Data> jga<Model, Data> emptyModelLoader() {
        return (jga<Model, Data>) f;
    }

    @kya
    private <Model, Data> kga<Model, Data> getFactory(@kya b<?, ?> bVar) {
        return (kga<Model, Data>) bVar.c;
    }

    public synchronized <Model, Data> void a(@kya Class<Model> cls, @kya Class<Data> cls2, @kya kga<? extends Model, ? extends Data> kgaVar) {
        add(cls, cls2, kgaVar, true);
    }

    @kya
    public synchronized <Model> List<jga<Model, ?>> b(@kya Class<Model> cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b<?, ?> bVar : this.a) {
                if (!this.c.contains(bVar) && bVar.handles(cls)) {
                    this.c.add(bVar);
                    arrayList.add(build(bVar));
                    this.c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.c.clear();
            throw th;
        }
        return arrayList;
    }

    @kya
    public synchronized <Model, Data> jga<Model, Data> build(@kya Class<Model> cls, @kya Class<Data> cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (b<?, ?> bVar : this.a) {
                if (this.c.contains(bVar)) {
                    z = true;
                } else if (bVar.handles(cls, cls2)) {
                    this.c.add(bVar);
                    arrayList.add(build(bVar));
                    this.c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.b.build(arrayList, this.d);
            }
            if (arrayList.size() == 1) {
                return (jga) arrayList.get(0);
            }
            if (!z) {
                throw new cfd.c((Class<?>) cls, (Class<?>) cls2);
            }
            return emptyModelLoader();
        } catch (Throwable th) {
            this.c.clear();
            throw th;
        }
    }

    @kya
    public synchronized List<Class<?>> c(@kya Class<?> cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b<?, ?> bVar : this.a) {
            if (!arrayList.contains(bVar.b) && bVar.handles(cls)) {
                arrayList.add(bVar.b);
            }
        }
        return arrayList;
    }

    public synchronized <Model, Data> void d(@kya Class<Model> cls, @kya Class<Data> cls2, @kya kga<? extends Model, ? extends Data> kgaVar) {
        add(cls, cls2, kgaVar, false);
    }

    @kya
    public synchronized <Model, Data> List<kga<? extends Model, ? extends Data>> e(@kya Class<Model> cls, @kya Class<Data> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<b<?, ?>> it = this.a.iterator();
        while (it.hasNext()) {
            b<?, ?> next = it.next();
            if (next.handles(cls, cls2)) {
                it.remove();
                arrayList.add(getFactory(next));
            }
        }
        return arrayList;
    }

    @kya
    public synchronized <Model, Data> List<kga<? extends Model, ? extends Data>> f(@kya Class<Model> cls, @kya Class<Data> cls2, @kya kga<? extends Model, ? extends Data> kgaVar) {
        List<kga<? extends Model, ? extends Data>> listE;
        listE = e(cls, cls2);
        a(cls, cls2, kgaVar);
        return listE;
    }

    @mkh
    public dma(@kya wmc.a<List<Throwable>> aVar, @kya c cVar) {
        this.a = new ArrayList();
        this.c = new HashSet();
        this.d = aVar;
        this.b = cVar;
    }

    @kya
    private <Model, Data> jga<Model, Data> build(@kya b<?, ?> bVar) {
        return (jga) zpc.checkNotNull(bVar.c.build(this));
    }
}
