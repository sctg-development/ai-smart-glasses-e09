package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class lga {
    public final dma a;
    public final a b;

    public static class a {
        public final Map<Class<?>, C0505a<?>> a = new HashMap();

        /* JADX INFO: renamed from: lga$a$a, reason: collision with other inner class name */
        public static class C0505a<Model> {
            public final List<jga<Model, ?>> a;

            public C0505a(List<jga<Model, ?>> list) {
                this.a = list;
            }
        }

        public void clear() {
            this.a.clear();
        }

        @l1b
        public <Model> List<jga<Model, ?>> get(Class<Model> cls) {
            C0505a<?> c0505a = this.a.get(cls);
            if (c0505a == null) {
                return null;
            }
            return (List<jga<Model, ?>>) c0505a.a;
        }

        public <Model> void put(Class<Model> cls, List<jga<Model, ?>> list) {
            if (this.a.put(cls, new C0505a<>(list)) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public lga(@kya wmc.a<List<Throwable>> aVar) {
        this(new dma(aVar));
    }

    @kya
    private static <A> Class<A> getClass(@kya A a2) {
        return (Class<A>) a2.getClass();
    }

    @kya
    private synchronized <A> List<jga<A, ?>> getModelLoadersForClass(@kya Class<A> cls) {
        List<jga<A, ?>> listUnmodifiableList;
        listUnmodifiableList = this.b.get(cls);
        if (listUnmodifiableList == null) {
            listUnmodifiableList = Collections.unmodifiableList(this.a.b(cls));
            this.b.put(cls, listUnmodifiableList);
        }
        return listUnmodifiableList;
    }

    private <Model, Data> void tearDown(@kya List<kga<? extends Model, ? extends Data>> list) {
        Iterator<kga<? extends Model, ? extends Data>> it = list.iterator();
        while (it.hasNext()) {
            it.next().teardown();
        }
    }

    public synchronized <Model, Data> void append(@kya Class<Model> cls, @kya Class<Data> cls2, @kya kga<? extends Model, ? extends Data> kgaVar) {
        this.a.a(cls, cls2, kgaVar);
        this.b.clear();
    }

    public synchronized <Model, Data> jga<Model, Data> build(@kya Class<Model> cls, @kya Class<Data> cls2) {
        return this.a.build(cls, cls2);
    }

    @kya
    public synchronized List<Class<?>> getDataClasses(@kya Class<?> cls) {
        return this.a.c(cls);
    }

    @kya
    public <A> List<jga<A, ?>> getModelLoaders(@kya A a2) {
        List<jga<A, ?>> modelLoadersForClass = getModelLoadersForClass(getClass(a2));
        if (modelLoadersForClass.isEmpty()) {
            throw new cfd.c(a2);
        }
        int size = modelLoadersForClass.size();
        List<jga<A, ?>> listEmptyList = Collections.emptyList();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            jga<A, ?> jgaVar = modelLoadersForClass.get(i);
            if (jgaVar.handles(a2)) {
                if (z) {
                    listEmptyList = new ArrayList<>(size - i);
                    z = false;
                }
                listEmptyList.add(jgaVar);
            }
        }
        if (listEmptyList.isEmpty()) {
            throw new cfd.c(a2, modelLoadersForClass);
        }
        return listEmptyList;
    }

    public synchronized <Model, Data> void prepend(@kya Class<Model> cls, @kya Class<Data> cls2, @kya kga<? extends Model, ? extends Data> kgaVar) {
        this.a.d(cls, cls2, kgaVar);
        this.b.clear();
    }

    public synchronized <Model, Data> void remove(@kya Class<Model> cls, @kya Class<Data> cls2) {
        tearDown(this.a.e(cls, cls2));
        this.b.clear();
    }

    public synchronized <Model, Data> void replace(@kya Class<Model> cls, @kya Class<Data> cls2, @kya kga<? extends Model, ? extends Data> kgaVar) {
        tearDown(this.a.f(cls, cls2, kgaVar));
        this.b.clear();
    }

    private lga(@kya dma dmaVar) {
        this.b = new a();
        this.a = dmaVar;
    }
}
