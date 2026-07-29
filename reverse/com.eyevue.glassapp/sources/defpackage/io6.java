package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class io6 {
    public static final im6<Object, Object> a = new x();
    public static final Runnable b = new r();
    public static final k8 c = new o();
    public static final tu2<Object> d = new p();
    public static final tu2<Throwable> e = new t();
    public static final tu2<Throwable> f = new g0();
    public static final o79 g = new q();
    public static final tqc<Object> h = new l0();
    public static final tqc<Object> i = new u();
    public static final sqf<Object> j = new f0();
    public static final tu2<vof> k = new a0();

    public static final class a<T> implements tu2<T> {
        public final k8 a;

        public a(k8 action) {
            this.a = action;
        }

        @Override // defpackage.tu2
        public void accept(T t) throws Throwable {
            this.a.run();
        }
    }

    public static final class a0 implements tu2<vof> {
        @Override // defpackage.tu2
        public void accept(vof t) {
            t.request(Long.MAX_VALUE);
        }
    }

    public static final class b<T1, T2, R> implements im6<Object[], R> {
        public final ez0<? super T1, ? super T2, ? extends R> a;

        public b(ez0<? super T1, ? super T2, ? extends R> f) {
            this.a = f;
        }

        @Override // defpackage.im6
        public R apply(Object[] a) throws Throwable {
            if (a.length == 2) {
                return this.a.apply(a[0], a[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + a.length);
        }
    }

    public enum b0 implements Comparator<Object> {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(Object o1, Object o2) {
            return ((Comparable) o1).compareTo(o2);
        }
    }

    public static final class c<T1, T2, T3, R> implements im6<Object[], R> {
        public final zm6<T1, T2, T3, R> a;

        public c(zm6<T1, T2, T3, R> f) {
            this.a = f;
        }

        @Override // defpackage.im6
        public R apply(Object[] objArr) throws Throwable {
            if (objArr.length == 3) {
                return this.a.apply((T1) objArr[0], (T2) objArr[1], (T3) objArr[2]);
            }
            throw new IllegalArgumentException("Array of size 3 expected but got " + objArr.length);
        }
    }

    public static final class c0<T> implements k8 {
        public final tu2<? super oza<T>> a;

        public c0(tu2<? super oza<T>> onNotification) {
            this.a = onNotification;
        }

        @Override // defpackage.k8
        public void run() throws Throwable {
            this.a.accept(oza.createOnComplete());
        }
    }

    public static final class d<T1, T2, T3, T4, R> implements im6<Object[], R> {
        public final dn6<T1, T2, T3, T4, R> a;

        public d(dn6<T1, T2, T3, T4, R> f) {
            this.a = f;
        }

        @Override // defpackage.im6
        public R apply(Object[] objArr) throws Throwable {
            if (objArr.length != 4) {
                throw new IllegalArgumentException("Array of size 4 expected but got " + objArr.length);
            }
            return this.a.apply((T1) objArr[0], (T2) objArr[1], (T3) objArr[2], (T4) objArr[3]);
        }
    }

    public static final class d0<T> implements tu2<Throwable> {
        public final tu2<? super oza<T>> a;

        public d0(tu2<? super oza<T>> onNotification) {
            this.a = onNotification;
        }

        @Override // defpackage.tu2
        public void accept(Throwable v) throws Throwable {
            this.a.accept(oza.createOnError(v));
        }
    }

    public static final class e<T1, T2, T3, T4, T5, R> implements im6<Object[], R> {
        public final gn6<T1, T2, T3, T4, T5, R> a;

        public e(gn6<T1, T2, T3, T4, T5, R> f) {
            this.a = f;
        }

        @Override // defpackage.im6
        public R apply(Object[] objArr) throws Throwable {
            if (objArr.length != 5) {
                throw new IllegalArgumentException("Array of size 5 expected but got " + objArr.length);
            }
            return this.a.apply((T1) objArr[0], (T2) objArr[1], (T3) objArr[2], (T4) objArr[3], (T5) objArr[4]);
        }
    }

    public static final class e0<T> implements tu2<T> {
        public final tu2<? super oza<T>> a;

        public e0(tu2<? super oza<T>> onNotification) {
            this.a = onNotification;
        }

        @Override // defpackage.tu2
        public void accept(T v) throws Throwable {
            this.a.accept(oza.createOnNext(v));
        }
    }

    public static final class f<T1, T2, T3, T4, T5, T6, R> implements im6<Object[], R> {
        public final jn6<T1, T2, T3, T4, T5, T6, R> a;

        public f(jn6<T1, T2, T3, T4, T5, T6, R> f) {
            this.a = f;
        }

        @Override // defpackage.im6
        public R apply(Object[] objArr) throws Throwable {
            if (objArr.length != 6) {
                throw new IllegalArgumentException("Array of size 6 expected but got " + objArr.length);
            }
            return this.a.apply((T1) objArr[0], (T2) objArr[1], (T3) objArr[2], (T4) objArr[3], (T5) objArr[4], (T6) objArr[5]);
        }
    }

    public static final class f0 implements sqf<Object> {
        @Override // defpackage.sqf
        public Object get() {
            return null;
        }
    }

    public static final class g<T1, T2, T3, T4, T5, T6, T7, R> implements im6<Object[], R> {
        public final mn6<T1, T2, T3, T4, T5, T6, T7, R> a;

        public g(mn6<T1, T2, T3, T4, T5, T6, T7, R> f) {
            this.a = f;
        }

        @Override // defpackage.im6
        public R apply(Object[] objArr) throws Throwable {
            if (objArr.length != 7) {
                throw new IllegalArgumentException("Array of size 7 expected but got " + objArr.length);
            }
            return this.a.apply((T1) objArr[0], (T2) objArr[1], (T3) objArr[2], (T4) objArr[3], (T5) objArr[4], (T6) objArr[5], (T7) objArr[6]);
        }
    }

    public static final class g0 implements tu2<Throwable> {
        @Override // defpackage.tu2
        public void accept(Throwable error) {
            dxd.onError(new rlb(error));
        }
    }

    public static final class h<T1, T2, T3, T4, T5, T6, T7, T8, R> implements im6<Object[], R> {
        public final pn6<T1, T2, T3, T4, T5, T6, T7, T8, R> a;

        public h(pn6<T1, T2, T3, T4, T5, T6, T7, T8, R> f) {
            this.a = f;
        }

        @Override // defpackage.im6
        public R apply(Object[] objArr) throws Throwable {
            if (objArr.length != 8) {
                throw new IllegalArgumentException("Array of size 8 expected but got " + objArr.length);
            }
            return this.a.apply((T1) objArr[0], (T2) objArr[1], (T3) objArr[2], (T4) objArr[3], (T5) objArr[4], (T6) objArr[5], (T7) objArr[6], (T8) objArr[7]);
        }
    }

    public static final class h0<T> implements im6<T, bcg<T>> {
        public final TimeUnit a;
        public final e6e b;

        public h0(TimeUnit unit, e6e scheduler) {
            this.a = unit;
            this.b = scheduler;
        }

        @Override // defpackage.im6
        public bcg<T> apply(T t) {
            return new bcg<>(t, this.b.now(this.a), this.a);
        }
    }

    public static final class i<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> implements im6<Object[], R> {
        public final sn6<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> a;

        public i(sn6<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> f) {
            this.a = f;
        }

        @Override // defpackage.im6
        public R apply(Object[] objArr) throws Throwable {
            if (objArr.length != 9) {
                throw new IllegalArgumentException("Array of size 9 expected but got " + objArr.length);
            }
            return this.a.apply((T1) objArr[0], (T2) objArr[1], (T3) objArr[2], (T4) objArr[3], (T5) objArr[4], (T6) objArr[5], (T7) objArr[6], (T8) objArr[7], (T9) objArr[8]);
        }
    }

    public static final class i0<K, T> implements az0<Map<K, T>, T> {
        public final im6<? super T, ? extends K> a;

        public i0(im6<? super T, ? extends K> keySelector) {
            this.a = keySelector;
        }

        @Override // defpackage.az0
        public void accept(Map<K, T> m, T t) throws Throwable {
            m.put(this.a.apply(t), t);
        }
    }

    public static final class j<T> implements sqf<List<T>> {
        public final int a;

        public j(int capacity) {
            this.a = capacity;
        }

        @Override // defpackage.sqf
        public List<T> get() {
            return new ArrayList(this.a);
        }
    }

    public static final class j0<K, V, T> implements az0<Map<K, V>, T> {
        public final im6<? super T, ? extends V> a;
        public final im6<? super T, ? extends K> b;

        public j0(im6<? super T, ? extends V> valueSelector, im6<? super T, ? extends K> keySelector) {
            this.a = valueSelector;
            this.b = keySelector;
        }

        @Override // defpackage.az0
        public void accept(Map<K, V> m, T t) throws Throwable {
            m.put(this.b.apply(t), this.a.apply(t));
        }
    }

    public static final class k<T> implements tqc<T> {
        public final j91 a;

        public k(j91 supplier) {
            this.a = supplier;
        }

        @Override // defpackage.tqc
        public boolean test(T t) throws Throwable {
            return !this.a.getAsBoolean();
        }
    }

    public static final class k0<K, V, T> implements az0<Map<K, Collection<V>>, T> {
        public final im6<? super K, ? extends Collection<? super V>> a;
        public final im6<? super T, ? extends V> b;
        public final im6<? super T, ? extends K> c;

        public k0(im6<? super K, ? extends Collection<? super V>> collectionFactory, im6<? super T, ? extends V> valueSelector, im6<? super T, ? extends K> keySelector) {
            this.a = collectionFactory;
            this.b = valueSelector;
            this.c = keySelector;
        }

        @Override // defpackage.az0
        public void accept(Map<K, Collection<V>> m, T t) throws Throwable {
            K kApply = this.c.apply(t);
            Collection<? super V> collectionApply = (Collection) m.get(kApply);
            if (collectionApply == null) {
                collectionApply = this.a.apply(kApply);
                m.put(kApply, collectionApply);
            }
            collectionApply.add(this.b.apply(t));
        }
    }

    public static class l implements tu2<vof> {
        public final int a;

        public l(int bufferSize) {
            this.a = bufferSize;
        }

        @Override // defpackage.tu2
        public void accept(vof s) {
            s.request(this.a);
        }
    }

    public static final class l0 implements tqc<Object> {
        @Override // defpackage.tqc
        public boolean test(Object o) {
            return true;
        }
    }

    public static final class m<T, U> implements im6<T, U> {
        public final Class<U> a;

        public m(Class<U> clazz) {
            this.a = clazz;
        }

        @Override // defpackage.im6
        public U apply(T t) {
            return this.a.cast(t);
        }
    }

    public static final class n<T, U> implements tqc<T> {
        public final Class<U> a;

        public n(Class<U> clazz) {
            this.a = clazz;
        }

        @Override // defpackage.tqc
        public boolean test(T t) {
            return this.a.isInstance(t);
        }
    }

    public static final class o implements k8 {
        @Override // defpackage.k8
        public void run() {
        }

        public String toString() {
            return "EmptyAction";
        }
    }

    public static final class p implements tu2<Object> {
        @Override // defpackage.tu2
        public void accept(Object v) {
        }

        public String toString() {
            return "EmptyConsumer";
        }
    }

    public static final class q implements o79 {
        @Override // defpackage.o79
        public void accept(long v) {
        }
    }

    public static final class r implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
        }

        public String toString() {
            return "EmptyRunnable";
        }
    }

    public static final class s<T> implements tqc<T> {
        public final T a;

        public s(T value) {
            this.a = value;
        }

        @Override // defpackage.tqc
        public boolean test(T t) {
            return Objects.equals(t, this.a);
        }
    }

    public static final class t implements tu2<Throwable> {
        @Override // defpackage.tu2
        public void accept(Throwable error) {
            dxd.onError(error);
        }
    }

    public static final class u implements tqc<Object> {
        @Override // defpackage.tqc
        public boolean test(Object o) {
            return false;
        }
    }

    public static final class v implements k8 {
        public final Future<?> a;

        public v(Future<?> future) {
            this.a = future;
        }

        @Override // defpackage.k8
        public void run() throws Exception {
            this.a.get();
        }
    }

    public enum w implements sqf<Set<Object>> {
        INSTANCE;

        @Override // defpackage.sqf
        public Set<Object> get() {
            return new HashSet();
        }
    }

    public static final class x implements im6<Object, Object> {
        @Override // defpackage.im6
        public Object apply(Object v) {
            return v;
        }

        public String toString() {
            return "IdentityFunction";
        }
    }

    public static final class y<T, U> implements Callable<U>, sqf<U>, im6<T, U> {
        public final U a;

        public y(U value) {
            this.a = value;
        }

        @Override // defpackage.im6
        public U apply(T t) {
            return this.a;
        }

        @Override // java.util.concurrent.Callable
        public U call() {
            return this.a;
        }

        @Override // defpackage.sqf
        public U get() {
            return this.a;
        }
    }

    public static final class z<T> implements im6<List<T>, List<T>> {
        public final Comparator<? super T> a;

        public z(Comparator<? super T> comparator) {
            this.a = comparator;
        }

        @Override // defpackage.im6
        public List<T> apply(List<T> v) {
            Collections.sort(v, this.a);
            return v;
        }
    }

    private io6() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> tu2<T> actionConsumer(k8 action) {
        return new a(action);
    }

    @iya
    public static <T> tqc<T> alwaysFalse() {
        return (tqc<T>) i;
    }

    @iya
    public static <T> tqc<T> alwaysTrue() {
        return (tqc<T>) h;
    }

    public static <T> tu2<T> boundedConsumer(int bufferSize) {
        return new l(bufferSize);
    }

    @iya
    public static <T, U> im6<T, U> castFunction(@iya Class<U> target) {
        return new m(target);
    }

    public static <T> sqf<List<T>> createArrayList(int capacity) {
        return new j(capacity);
    }

    public static <T> sqf<Set<T>> createHashSet() {
        return w.INSTANCE;
    }

    public static <T> tu2<T> emptyConsumer() {
        return (tu2<T>) d;
    }

    public static <T> tqc<T> equalsWith(T value) {
        return new s(value);
    }

    @iya
    public static k8 futureAction(@iya Future<?> future) {
        return new v(future);
    }

    @iya
    public static <T> im6<T, T> identity() {
        return (im6<T, T>) a;
    }

    public static <T, U> tqc<T> isInstanceOf(Class<U> clazz) {
        return new n(clazz);
    }

    @iya
    public static <T> Callable<T> justCallable(@iya T value) {
        return new y(value);
    }

    @iya
    public static <T, U> im6<T, U> justFunction(@iya U value) {
        return new y(value);
    }

    @iya
    public static <T> sqf<T> justSupplier(@iya T value) {
        return new y(value);
    }

    public static <T> im6<List<T>, List<T>> listSorter(final Comparator<? super T> comparator) {
        return new z(comparator);
    }

    public static <T> Comparator<T> naturalComparator() {
        return b0.INSTANCE;
    }

    public static <T> k8 notificationOnComplete(tu2<? super oza<T>> onNotification) {
        return new c0(onNotification);
    }

    public static <T> tu2<Throwable> notificationOnError(tu2<? super oza<T>> onNotification) {
        return new d0(onNotification);
    }

    public static <T> tu2<T> notificationOnNext(tu2<? super oza<T>> onNotification) {
        return new e0(onNotification);
    }

    @iya
    public static <T> sqf<T> nullSupplier() {
        return (sqf<T>) j;
    }

    public static <T> tqc<T> predicateReverseFor(j91 supplier) {
        return new k(supplier);
    }

    public static <T> im6<T, bcg<T>> timestampWith(TimeUnit unit, e6e scheduler) {
        return new h0(unit, scheduler);
    }

    @iya
    public static <T1, T2, R> im6<Object[], R> toFunction(@iya ez0<? super T1, ? super T2, ? extends R> f2) {
        return new b(f2);
    }

    public static <T, K> az0<Map<K, T>, T> toMapKeySelector(final im6<? super T, ? extends K> keySelector) {
        return new i0(keySelector);
    }

    public static <T, K, V> az0<Map<K, V>, T> toMapKeyValueSelector(final im6<? super T, ? extends K> keySelector, final im6<? super T, ? extends V> valueSelector) {
        return new j0(valueSelector, keySelector);
    }

    public static <T, K, V> az0<Map<K, Collection<V>>, T> toMultimapKeyValueSelector(final im6<? super T, ? extends K> keySelector, final im6<? super T, ? extends V> valueSelector, final im6<? super K, ? extends Collection<? super V>> collectionFactory) {
        return new k0(collectionFactory, valueSelector, keySelector);
    }

    @iya
    public static <T1, T2, T3, R> im6<Object[], R> toFunction(@iya zm6<T1, T2, T3, R> f2) {
        return new c(f2);
    }

    @iya
    public static <T1, T2, T3, T4, R> im6<Object[], R> toFunction(@iya dn6<T1, T2, T3, T4, R> f2) {
        return new d(f2);
    }

    @iya
    public static <T1, T2, T3, T4, T5, R> im6<Object[], R> toFunction(@iya gn6<T1, T2, T3, T4, T5, R> f2) {
        return new e(f2);
    }

    @iya
    public static <T1, T2, T3, T4, T5, T6, R> im6<Object[], R> toFunction(@iya jn6<T1, T2, T3, T4, T5, T6, R> f2) {
        return new f(f2);
    }

    @iya
    public static <T1, T2, T3, T4, T5, T6, T7, R> im6<Object[], R> toFunction(@iya mn6<T1, T2, T3, T4, T5, T6, T7, R> f2) {
        return new g(f2);
    }

    @iya
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> im6<Object[], R> toFunction(@iya pn6<T1, T2, T3, T4, T5, T6, T7, T8, R> f2) {
        return new h(f2);
    }

    @iya
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> im6<Object[], R> toFunction(@iya sn6<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> f2) {
        return new i(f2);
    }
}
