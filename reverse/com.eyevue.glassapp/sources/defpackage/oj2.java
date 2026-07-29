package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class oj2<T> {
    public final String a;
    public final Set<f2d<? super T>> b;
    public final Set<iz3> c;
    public final int d;
    public final int e;
    public final dk2<T> f;
    public final Set<Class<?>> g;

    public static <T> b<T> builder(Class<T> cls) {
        return new b<>(cls, new Class[0]);
    }

    public static <T> oj2<T> intoSet(final T t, Class<T> cls) {
        return intoSetBuilder(cls).factory(new dk2() { // from class: jj2
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return oj2.lambda$intoSet$3(t, wj2Var);
            }
        }).build();
    }

    public static <T> b<T> intoSetBuilder(Class<T> cls) {
        return builder(cls).intoSet();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$intoSet$3(Object obj, wj2 wj2Var) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$intoSet$4(Object obj, wj2 wj2Var) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$of$0(Object obj, wj2 wj2Var) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$of$1(Object obj, wj2 wj2Var) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$of$2(Object obj, wj2 wj2Var) {
        return obj;
    }

    @Deprecated
    public static <T> oj2<T> of(Class<T> cls, final T t) {
        return builder(cls).factory(new dk2() { // from class: kj2
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return oj2.lambda$of$0(t, wj2Var);
            }
        }).build();
    }

    public Set<iz3> getDependencies() {
        return this.c;
    }

    public dk2<T> getFactory() {
        return this.f;
    }

    @l1b
    public String getName() {
        return this.a;
    }

    public Set<f2d<? super T>> getProvidedInterfaces() {
        return this.b;
    }

    public Set<Class<?>> getPublishedEvents() {
        return this.g;
    }

    public boolean isAlwaysEager() {
        return this.d == 1;
    }

    public boolean isEagerInDefaultApp() {
        return this.d == 2;
    }

    public boolean isLazy() {
        return this.d == 0;
    }

    public boolean isValue() {
        return this.e == 0;
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + this.d + ", type=" + this.e + ", deps=" + Arrays.toString(this.c.toArray()) + qqh.e;
    }

    public oj2<T> withFactory(dk2<T> dk2Var) {
        return new oj2<>(this.a, this.b, this.c, this.d, this.e, dk2Var, this.g);
    }

    public static class b<T> {
        public String a;
        public final Set<f2d<? super T>> b;
        public final Set<iz3> c;
        public int d;
        public int e;
        public dk2<T> f;
        public final Set<Class<?>> g;

        /* JADX INFO: Access modifiers changed from: private */
        @vn1
        public b<T> intoSet() {
            this.e = 1;
            return this;
        }

        @vn1
        private b<T> setInstantiation(int i) {
            cqc.checkState(this.d == 0, "Instantiation type has already been set.");
            this.d = i;
            return this;
        }

        private void validateInterface(f2d<?> f2dVar) {
            cqc.checkArgument(!this.b.contains(f2dVar), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        @vn1
        public b<T> add(iz3 iz3Var) {
            cqc.checkNotNull(iz3Var, "Null dependency");
            validateInterface(iz3Var.getInterface());
            this.c.add(iz3Var);
            return this;
        }

        @vn1
        public b<T> alwaysEager() {
            return setInstantiation(1);
        }

        public oj2<T> build() {
            cqc.checkState(this.f != null, "Missing required property: factory.");
            return new oj2<>(this.a, new HashSet(this.b), new HashSet(this.c), this.d, this.e, this.f, this.g);
        }

        @vn1
        public b<T> eagerInDefaultApp() {
            return setInstantiation(2);
        }

        @vn1
        public b<T> factory(dk2<T> dk2Var) {
            this.f = (dk2) cqc.checkNotNull(dk2Var, "Null factory");
            return this;
        }

        public b<T> name(@kya String str) {
            this.a = str;
            return this;
        }

        @vn1
        public b<T> publishes(Class<?> cls) {
            this.g.add(cls);
            return this;
        }

        @SafeVarargs
        private b(Class<T> cls, Class<? super T>... clsArr) {
            this.a = null;
            HashSet hashSet = new HashSet();
            this.b = hashSet;
            this.c = new HashSet();
            this.d = 0;
            this.e = 0;
            this.g = new HashSet();
            cqc.checkNotNull(cls, "Null interface");
            hashSet.add(f2d.unqualified(cls));
            for (Class<? super T> cls2 : clsArr) {
                cqc.checkNotNull(cls2, "Null interface");
                this.b.add(f2d.unqualified(cls2));
            }
        }

        @SafeVarargs
        private b(f2d<T> f2dVar, f2d<? super T>... f2dVarArr) {
            this.a = null;
            HashSet hashSet = new HashSet();
            this.b = hashSet;
            this.c = new HashSet();
            this.d = 0;
            this.e = 0;
            this.g = new HashSet();
            cqc.checkNotNull(f2dVar, "Null interface");
            hashSet.add(f2dVar);
            for (f2d<? super T> f2dVar2 : f2dVarArr) {
                cqc.checkNotNull(f2dVar2, "Null interface");
            }
            Collections.addAll(this.b, f2dVarArr);
        }
    }

    private oj2(@l1b String str, Set<f2d<? super T>> set, Set<iz3> set2, int i, int i2, dk2<T> dk2Var, Set<Class<?>> set3) {
        this.a = str;
        this.b = Collections.unmodifiableSet(set);
        this.c = Collections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = dk2Var;
        this.g = Collections.unmodifiableSet(set3);
    }

    @SafeVarargs
    public static <T> b<T> builder(Class<T> cls, Class<? super T>... clsArr) {
        return new b<>(cls, clsArr);
    }

    public static <T> oj2<T> intoSet(final T t, f2d<T> f2dVar) {
        return intoSetBuilder(f2dVar).factory(new dk2() { // from class: ij2
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return oj2.lambda$intoSet$4(t, wj2Var);
            }
        }).build();
    }

    public static <T> b<T> intoSetBuilder(f2d<T> f2dVar) {
        return builder(f2dVar).intoSet();
    }

    @SafeVarargs
    public static <T> oj2<T> of(final T t, Class<T> cls, Class<? super T>... clsArr) {
        return builder(cls, clsArr).factory(new dk2() { // from class: lj2
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return oj2.lambda$of$1(t, wj2Var);
            }
        }).build();
    }

    public static <T> b<T> builder(f2d<T> f2dVar) {
        return new b<>(f2dVar, new f2d[0]);
    }

    @SafeVarargs
    public static <T> oj2<T> of(final T t, f2d<T> f2dVar, f2d<? super T>... f2dVarArr) {
        return builder(f2dVar, f2dVarArr).factory(new dk2() { // from class: hj2
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return oj2.lambda$of$2(t, wj2Var);
            }
        }).build();
    }

    @SafeVarargs
    public static <T> b<T> builder(f2d<T> f2dVar, f2d<? super T>... f2dVarArr) {
        return new b<>(f2dVar, f2dVarArr);
    }
}
