package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;

/* JADX INFO: loaded from: classes5.dex */
@d17(emulated = true, serializable = true)
@np4
public abstract class cl7<E> extends dl7<E> implements nna<E> {
    private static final long serialVersionUID = 912559;

    @tv1
    @jm8
    public transient qk7<E> c;

    @tv1
    @jm8
    public transient ml7<nna.a<E>> d;

    public class a extends i3h<E> {
        public int a;

        @tv1
        public E b;
        public final /* synthetic */ Iterator c;
        public final /* synthetic */ cl7 d;

        public a(final cl7 this$0, final Iterator val$entryIterator) {
            this.c = val$entryIterator;
            this.d = this$0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a > 0 || this.c.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            if (this.a <= 0) {
                nna.a aVar = (nna.a) this.c.next();
                this.b = (E) aVar.getElement();
                this.a = aVar.getCount();
            }
            this.a--;
            E e = this.b;
            Objects.requireNonNull(e);
            return e;
        }
    }

    public static class b<E> extends gk7.b<E> {

        @tv1
        public w2b<E> b;
        public boolean c;
        public boolean d;

        public b() {
            this(4);
        }

        @tv1
        public static <T> w2b<T> b(Iterable<T> iterable) {
            if (iterable instanceof lfd) {
                return ((lfd) iterable).e;
            }
            if (iterable instanceof v2) {
                return ((v2) iterable).c;
            }
            return null;
        }

        @vn1
        public b<E> addCopies(E element, int occurrences) {
            Objects.requireNonNull(this.b);
            if (occurrences == 0) {
                return this;
            }
            if (this.c) {
                this.b = new w2b<>(this.b);
                this.d = false;
            }
            this.c = false;
            bqc.checkNotNull(element);
            w2b<E> w2bVar = this.b;
            w2bVar.put(element, occurrences + w2bVar.get(element));
            return this;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @vn1
        public b<E> setCount(E e, int i) {
            Objects.requireNonNull(this.b);
            if (i == 0 && !this.d) {
                this.b = new x2b(this.b);
                this.d = true;
            } else if (this.c) {
                this.b = new w2b<>(this.b);
                this.d = false;
            }
            this.c = false;
            bqc.checkNotNull(e);
            if (i == 0) {
                this.b.remove(e);
            } else {
                this.b.put((E) bqc.checkNotNull(e), i);
            }
            return this;
        }

        public b(int estimatedDistinct) {
            this.c = false;
            this.d = false;
            this.b = w2b.b(estimatedDistinct);
        }

        @Override // gk7.b
        public cl7<E> build() {
            Objects.requireNonNull(this.b);
            if (this.b.q() == 0) {
                return cl7.of();
            }
            if (this.d) {
                this.b = new w2b<>(this.b);
                this.d = false;
            }
            this.c = true;
            return new lfd(this.b);
        }

        @Override // gk7.b
        @vn1
        public b<E> add(E element) {
            return addCopies(element, 1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // gk7.b
        @vn1
        public b<E> addAll(Iterable<? extends E> elements) {
            Objects.requireNonNull(this.b);
            if (elements instanceof nna) {
                nna nnaVarB = ona.b(elements);
                w2b w2bVarB = b(nnaVarB);
                if (w2bVarB != null) {
                    w2b<E> w2bVar = this.b;
                    w2bVar.c(Math.max(w2bVar.q(), w2bVarB.q()));
                    for (int iD = w2bVarB.d(); iD >= 0; iD = w2bVarB.l(iD)) {
                        addCopies(w2bVarB.f(iD), w2bVarB.g(iD));
                    }
                } else {
                    Set<nna.a<E>> setEntrySet = nnaVarB.entrySet();
                    w2b<E> w2bVar2 = this.b;
                    w2bVar2.c(Math.max(w2bVar2.q(), setEntrySet.size()));
                    for (nna.a<E> aVar : nnaVarB.entrySet()) {
                        addCopies(aVar.getElement(), aVar.getCount());
                    }
                }
            } else {
                super.addAll((Iterable) elements);
            }
            return this;
        }

        @Override // gk7.b
        @vn1
        public b<E> add(E... elements) {
            super.add((Object[]) elements);
            return this;
        }

        public b(boolean forSubtype) {
            this.c = false;
            this.d = false;
            this.b = null;
        }

        @Override // gk7.b
        @vn1
        public b<E> addAll(Iterator<? extends E> elements) {
            super.addAll((Iterator) elements);
            return this;
        }
    }

    public final class c extends yn7<nna.a<E>> {

        @i48
        private static final long serialVersionUID = 0;

        private c() {
        }

        @g17
        @i48
        private void readObject(ObjectInputStream stream) throws InvalidObjectException {
            throw new InvalidObjectException("Use EntrySetSerializedForm");
        }

        @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection
        public boolean contains(@tv1 Object o) {
            if (!(o instanceof nna.a)) {
                return false;
            }
            nna.a aVar = (nna.a) o;
            return aVar.getCount() > 0 && cl7.this.count(aVar.getElement()) == aVar.getCount();
        }

        @Override // defpackage.ml7, java.util.Collection, java.util.Set
        public int hashCode() {
            return cl7.this.hashCode();
        }

        @Override // defpackage.gk7
        public boolean isPartialView() {
            return cl7.this.isPartialView();
        }

        @Override // defpackage.yn7
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public nna.a<E> get(int index) {
            return cl7.this.g(index);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return cl7.this.elementSet().size();
        }

        @Override // defpackage.yn7, defpackage.ml7, defpackage.gk7
        @g17
        @i48
        public Object writeReplace() {
            return new d(cl7.this);
        }

        public /* synthetic */ c(cl7 cl7Var, a aVar) {
            this();
        }
    }

    @g17
    @i48
    public static class d<E> implements Serializable {
        public final cl7<E> a;

        public d(cl7<E> multiset) {
            this.a = multiset;
        }

        public Object readResolve() {
            return this.a.entrySet();
        }
    }

    public static <E> b<E> builder() {
        return new b<>();
    }

    private static <E> cl7<E> copyFromElements(E... elements) {
        return new b().add((Object[]) elements).build();
    }

    public static <E> cl7<E> copyOf(E[] elements) {
        return copyFromElements(elements);
    }

    private ml7<nna.a<E>> createEntrySet() {
        return isEmpty() ? ml7.of() : new c(this, null);
    }

    public static <E> cl7<E> f(Collection<? extends nna.a<? extends E>> entries) {
        b bVar = new b(entries.size());
        for (nna.a<? extends E> aVar : entries) {
            bVar.addCopies(aVar.getElement(), aVar.getCount());
        }
        return bVar.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$toImmutableMultiset$0(Object obj) {
        return 1;
    }

    public static <E> cl7<E> of() {
        return lfd.C;
    }

    @g17
    @i48
    private void readObject(ObjectInputStream stream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @ye7
    public static <E> Collector<E, ?, cl7<E>> toImmutableMultiset() {
        return y72.O(Function.identity(), new ToIntFunction() { // from class: bl7
            @Override // java.util.function.ToIntFunction
            public final int applyAsInt(Object obj) {
                return cl7.lambda$toImmutableMultiset$0(obj);
            }
        });
    }

    @Override // defpackage.gk7
    @g17
    public int a(Object[] dst, int offset) {
        i3h<nna.a<E>> it = entrySet().iterator();
        while (it.hasNext()) {
            nna.a<E> next = it.next();
            Arrays.fill(dst, offset, next.getCount() + offset, next.getElement());
            offset += next.getCount();
        }
        return offset;
    }

    @Override // defpackage.nna
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public final int add(E element, int occurrences) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.gk7
    public qk7<E> asList() {
        qk7<E> qk7Var = this.c;
        if (qk7Var != null) {
            return qk7Var;
        }
        qk7<E> qk7VarAsList = super.asList();
        this.c = qk7VarAsList;
        return qk7VarAsList;
    }

    @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection
    public boolean contains(@tv1 Object object) {
        return count(object) > 0;
    }

    @Override // defpackage.nna
    public abstract ml7<E> elementSet();

    @Override // java.util.Collection, defpackage.nna
    public boolean equals(@tv1 Object object) {
        return ona.d(this, object);
    }

    public abstract nna.a<E> g(int index);

    @Override // java.util.Collection, defpackage.nna
    public int hashCode() {
        return sne.b(entrySet());
    }

    @Override // defpackage.nna
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public final int remove(@tv1 Object element, int occurrences) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.nna
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public final int setCount(E element, int count) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, defpackage.nna
    public String toString() {
        return entrySet().toString();
    }

    @Override // defpackage.gk7
    @g17
    @i48
    public abstract Object writeReplace();

    public static <E> cl7<E> copyOf(Iterable<? extends E> elements) {
        if (elements instanceof cl7) {
            cl7<E> cl7Var = (cl7) elements;
            if (!cl7Var.isPartialView()) {
                return cl7Var;
            }
        }
        b bVar = new b(ona.e(elements));
        bVar.addAll((Iterable) elements);
        return bVar.build();
    }

    public static <E> cl7<E> of(E e1) {
        return copyFromElements(e1);
    }

    @ye7
    public static <T, E> Collector<T, ?, cl7<E>> toImmutableMultiset(Function<? super T, ? extends E> elementFunction, ToIntFunction<? super T> countFunction) {
        return y72.O(elementFunction, countFunction);
    }

    @Override // defpackage.nna
    public ml7<nna.a<E>> entrySet() {
        ml7<nna.a<E>> ml7Var = this.d;
        if (ml7Var != null) {
            return ml7Var;
        }
        ml7<nna.a<E>> ml7VarCreateEntrySet = createEntrySet();
        this.d = ml7VarCreateEntrySet;
        return ml7VarCreateEntrySet;
    }

    @Override // defpackage.gk7, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public i3h<E> iterator() {
        return new a(this, entrySet().iterator());
    }

    @Override // defpackage.nna
    @ka4("Always throws UnsupportedOperationException")
    @vn1
    @Deprecated
    public final boolean setCount(E element, int oldCount, int newCount) {
        throw new UnsupportedOperationException();
    }

    public static <E> cl7<E> of(E e1, E e2) {
        return copyFromElements(e1, e2);
    }

    public static <E> cl7<E> of(E e1, E e2, E e3) {
        return copyFromElements(e1, e2, e3);
    }

    public static <E> cl7<E> of(E e1, E e2, E e3, E e4) {
        return copyFromElements(e1, e2, e3, e4);
    }

    public static <E> cl7<E> of(E e1, E e2, E e3, E e4, E e5) {
        return copyFromElements(e1, e2, e3, e4, e5);
    }

    public static <E> cl7<E> of(E e1, E e2, E e3, E e4, E e5, E e6, E... others) {
        return new b().add((Object) e1).add((Object) e2).add((Object) e3).add((Object) e4).add((Object) e5).add((Object) e6).add((Object[]) others).build();
    }

    public static <E> cl7<E> copyOf(Iterator<? extends E> elements) {
        return new b().addAll((Iterator) elements).build();
    }
}
