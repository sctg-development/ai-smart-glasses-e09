package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public class lfd<E> extends cl7<E> {
    public static final lfd<Object> C = new lfd<>(w2b.a());
    public final transient w2b<E> e;
    public final transient int f;

    @tv1
    @jm8
    public transient ml7<E> m;

    public final class b extends yn7<E> {
        private b() {
        }

        @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tv1 Object object) {
            return lfd.this.contains(object);
        }

        @Override // defpackage.yn7
        public E get(int index) {
            return lfd.this.e.f(index);
        }

        @Override // defpackage.gk7
        public boolean isPartialView() {
            return true;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return lfd.this.e.q();
        }

        @Override // defpackage.yn7, defpackage.ml7, defpackage.gk7
        @g17
        @i48
        public Object writeReplace() {
            return super.writeReplace();
        }
    }

    @g17
    public static class c implements Serializable {
        private static final long serialVersionUID = 0;
        public final Object[] a;
        public final int[] b;

        public c(nna<? extends Object> multiset) {
            int size = multiset.entrySet().size();
            this.a = new Object[size];
            this.b = new int[size];
            int i = 0;
            for (nna.a<? extends Object> aVar : multiset.entrySet()) {
                this.a[i] = aVar.getElement();
                this.b[i] = aVar.getCount();
                i++;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Object readResolve() {
            cl7.b bVar = new cl7.b(this.a.length);
            int i = 0;
            while (true) {
                Object[] objArr = this.a;
                if (i >= objArr.length) {
                    return bVar.build();
                }
                bVar.addCopies(objArr[i], this.b[i]);
                i++;
            }
        }
    }

    public lfd(w2b<E> contents) {
        this.e = contents;
        long jG = 0;
        for (int i = 0; i < contents.q(); i++) {
            jG += (long) contents.g(i);
        }
        this.f = y08.saturatedCast(jG);
    }

    @Override // defpackage.nna
    public int count(@tv1 Object element) {
        return this.e.get(element);
    }

    @Override // defpackage.cl7
    public nna.a<E> g(int index) {
        return this.e.e(index);
    }

    @Override // defpackage.gk7
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, defpackage.nna
    public int size() {
        return this.f;
    }

    @Override // defpackage.cl7, defpackage.gk7
    @g17
    @i48
    public Object writeReplace() {
        return new c(this);
    }

    @Override // defpackage.cl7, defpackage.nna
    public ml7<E> elementSet() {
        ml7<E> ml7Var = this.m;
        if (ml7Var != null) {
            return ml7Var;
        }
        b bVar = new b();
        this.m = bVar;
        return bVar;
    }
}
