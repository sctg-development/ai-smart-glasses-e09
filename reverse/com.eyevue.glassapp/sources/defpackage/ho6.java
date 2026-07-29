package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class ho6 {
    public static final fm6<Object, Object> a = new x();
    public static final Runnable b = new r();
    public static final j8 c = new o();
    public static final su2<Object> d = new p();
    public static final su2<Throwable> e = new t();
    public static final su2<Throwable> f = new h0();
    public static final p79 g = new q();
    public static final sqc<Object> h = new m0();
    public static final sqc<Object> i = new u();
    public static final Callable<Object> j = new g0();
    public static final Comparator<Object> k = new c0();
    public static final su2<vof> l = new a0();

    public static final class a<T> implements su2<T> {
        public final j8 a;

        public a(j8 j8Var) {
            this.a = j8Var;
        }

        @Override // defpackage.su2
        public void accept(T t) throws Exception {
            this.a.run();
        }
    }

    public static final class a0 implements su2<vof> {
        @Override // defpackage.su2
        public void accept(vof vofVar) throws Exception {
            vofVar.request(Long.MAX_VALUE);
        }
    }

    public static final class b<T1, T2, R> implements fm6<Object[], R> {
        public final fz0<? super T1, ? super T2, ? extends R> a;

        public b(fz0<? super T1, ? super T2, ? extends R> fz0Var) {
            this.a = fz0Var;
        }

        @Override // defpackage.fm6
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 2) {
                return this.a.apply(objArr[0], objArr[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
        }
    }

    public enum b0 implements Comparator<Object> {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    public static final class c<T1, T2, T3, R> implements fm6<Object[], R> {
        public final ym6<T1, T2, T3, R> a;

        public c(ym6<T1, T2, T3, R> ym6Var) {
            this.a = ym6Var;
        }

        @Override // defpackage.fm6
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length == 3) {
                return this.a.apply((T1) objArr[0], (T2) objArr[1], (T3) objArr[2]);
            }
            throw new IllegalArgumentException("Array of size 3 expected but got " + objArr.length);
        }
    }

    public static final class c0 implements Comparator<Object> {
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    public static final class d<T1, T2, T3, T4, R> implements fm6<Object[], R> {
        public final cn6<T1, T2, T3, T4, R> a;

        public d(cn6<T1, T2, T3, T4, R> cn6Var) {
            this.a = cn6Var;
        }

        @Override // defpackage.fm6
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length != 4) {
                throw new IllegalArgumentException("Array of size 4 expected but got " + objArr.length);
            }
            return this.a.apply((T1) objArr[0], (T2) objArr[1], (T3) objArr[2], (T4) objArr[3]);
        }
    }

    public static final class d0<T> implements j8 {
        public final su2<? super pza<T>> a;

        public d0(su2<? super pza<T>> su2Var) {
            this.a = su2Var;
        }

        @Override // defpackage.j8
        public void run() throws Exception {
            this.a.accept(pza.createOnComplete());
        }
    }

    public static final class e<T1, T2, T3, T4, T5, R> implements fm6<Object[], R> {
        public final in6<T1, T2, T3, T4, T5, R> a;

        public e(in6<T1, T2, T3, T4, T5, R> in6Var) {
            this.a = in6Var;
        }

        @Override // defpackage.fm6
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length != 5) {
                throw new IllegalArgumentException("Array of size 5 expected but got " + objArr.length);
            }
            return this.a.apply((T1) objArr[0], (T2) objArr[1], (T3) objArr[2], (T4) objArr[3], (T5) objArr[4]);
        }
    }

    public static final class e0<T> implements su2<Throwable> {
        public final su2<? super pza<T>> a;

        public e0(su2<? super pza<T>> su2Var) {
            this.a = su2Var;
        }

        @Override // defpackage.su2
        public void accept(Throwable th) throws Exception {
            this.a.accept(pza.createOnError(th));
        }
    }

    public static final class f<T1, T2, T3, T4, T5, T6, R> implements fm6<Object[], R> {
        public final ln6<T1, T2, T3, T4, T5, T6, R> a;

        public f(ln6<T1, T2, T3, T4, T5, T6, R> ln6Var) {
            this.a = ln6Var;
        }

        @Override // defpackage.fm6
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length != 6) {
                throw new IllegalArgumentException("Array of size 6 expected but got " + objArr.length);
            }
            return this.a.apply((T1) objArr[0], (T2) objArr[1], (T3) objArr[2], (T4) objArr[3], (T5) objArr[4], (T6) objArr[5]);
        }
    }

    public static final class f0<T> implements su2<T> {
        public final su2<? super pza<T>> a;

        public f0(su2<? super pza<T>> su2Var) {
            this.a = su2Var;
        }

        @Override // defpackage.su2
        public void accept(T t) throws Exception {
            this.a.accept(pza.createOnNext(t));
        }
    }

    public static final class g<T1, T2, T3, T4, T5, T6, T7, R> implements fm6<Object[], R> {
        public final on6<T1, T2, T3, T4, T5, T6, T7, R> a;

        public g(on6<T1, T2, T3, T4, T5, T6, T7, R> on6Var) {
            this.a = on6Var;
        }

        @Override // defpackage.fm6
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length != 7) {
                throw new IllegalArgumentException("Array of size 7 expected but got " + objArr.length);
            }
            return this.a.apply((T1) objArr[0], (T2) objArr[1], (T3) objArr[2], (T4) objArr[3], (T5) objArr[4], (T6) objArr[5], (T7) objArr[6]);
        }
    }

    public static final class g0 implements Callable<Object> {
        @Override // java.util.concurrent.Callable
        public Object call() {
            return null;
        }
    }

    public static final class h<T1, T2, T3, T4, T5, T6, T7, T8, R> implements fm6<Object[], R> {
        public final rn6<T1, T2, T3, T4, T5, T6, T7, T8, R> a;

        public h(rn6<T1, T2, T3, T4, T5, T6, T7, T8, R> rn6Var) {
            this.a = rn6Var;
        }

        @Override // defpackage.fm6
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length != 8) {
                throw new IllegalArgumentException("Array of size 8 expected but got " + objArr.length);
            }
            return this.a.apply((T1) objArr[0], (T2) objArr[1], (T3) objArr[2], (T4) objArr[3], (T5) objArr[4], (T6) objArr[5], (T7) objArr[6], (T8) objArr[7]);
        }
    }

    public static final class h0 implements su2<Throwable> {
        @Override // defpackage.su2
        public void accept(Throwable th) {
            exd.onError(new slb(th));
        }
    }

    public static final class i<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> implements fm6<Object[], R> {
        public final un6<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> a;

        public i(un6<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> un6Var) {
            this.a = un6Var;
        }

        @Override // defpackage.fm6
        public R apply(Object[] objArr) throws Exception {
            if (objArr.length != 9) {
                throw new IllegalArgumentException("Array of size 9 expected but got " + objArr.length);
            }
            return this.a.apply((T1) objArr[0], (T2) objArr[1], (T3) objArr[2], (T4) objArr[3], (T5) objArr[4], (T6) objArr[5], (T7) objArr[6], (T8) objArr[7], (T9) objArr[8]);
        }
    }

    public static final class i0<T> implements fm6<T, acg<T>> {
        public final TimeUnit a;
        public final d6e b;

        public i0(TimeUnit timeUnit, d6e d6eVar) {
            this.a = timeUnit;
            this.b = d6eVar;
        }

        @Override // defpackage.fm6
        public acg<T> apply(T t) throws Exception {
            return new acg<>(t, this.b.now(this.a), this.a);
        }
    }

    public static final class j<T> implements Callable<List<T>> {
        public final int a;

        public j(int i) {
            this.a = i;
        }

        @Override // java.util.concurrent.Callable
        public List<T> call() throws Exception {
            return new ArrayList(this.a);
        }
    }

    public static final class j0<K, T> implements bz0<Map<K, T>, T> {
        public final fm6<? super T, ? extends K> a;

        public j0(fm6<? super T, ? extends K> fm6Var) {
            this.a = fm6Var;
        }

        @Override // defpackage.bz0
        public void accept(Map<K, T> map, T t) throws Exception {
            map.put(this.a.apply(t), t);
        }
    }

    public static final class k<T> implements sqc<T> {
        public final l91 a;

        public k(l91 l91Var) {
            this.a = l91Var;
        }

        @Override // defpackage.sqc
        public boolean test(T t) throws Exception {
            return !this.a.getAsBoolean();
        }
    }

    public static final class k0<K, V, T> implements bz0<Map<K, V>, T> {
        public final fm6<? super T, ? extends V> a;
        public final fm6<? super T, ? extends K> b;

        public k0(fm6<? super T, ? extends V> fm6Var, fm6<? super T, ? extends K> fm6Var2) {
            this.a = fm6Var;
            this.b = fm6Var2;
        }

        @Override // defpackage.bz0
        public void accept(Map<K, V> map, T t) throws Exception {
            map.put(this.b.apply(t), this.a.apply(t));
        }
    }

    public static class l implements su2<vof> {
        public final int a;

        public l(int i) {
            this.a = i;
        }

        @Override // defpackage.su2
        public void accept(vof vofVar) throws Exception {
            vofVar.request(this.a);
        }
    }

    public static final class l0<K, V, T> implements bz0<Map<K, Collection<V>>, T> {
        public final fm6<? super K, ? extends Collection<? super V>> a;
        public final fm6<? super T, ? extends V> b;
        public final fm6<? super T, ? extends K> c;

        public l0(fm6<? super K, ? extends Collection<? super V>> fm6Var, fm6<? super T, ? extends V> fm6Var2, fm6<? super T, ? extends K> fm6Var3) {
            this.a = fm6Var;
            this.b = fm6Var2;
            this.c = fm6Var3;
        }

        @Override // defpackage.bz0
        public void accept(Map<K, Collection<V>> map, T t) throws Exception {
            K kApply = this.c.apply(t);
            Collection<? super V> collectionApply = (Collection) map.get(kApply);
            if (collectionApply == null) {
                collectionApply = this.a.apply(kApply);
                map.put(kApply, collectionApply);
            }
            collectionApply.add(this.b.apply(t));
        }
    }

    public static final class m<T, U> implements fm6<T, U> {
        public final Class<U> a;

        public m(Class<U> cls) {
            this.a = cls;
        }

        @Override // defpackage.fm6
        public U apply(T t) throws Exception {
            return this.a.cast(t);
        }
    }

    public static final class m0 implements sqc<Object> {
        @Override // defpackage.sqc
        public boolean test(Object obj) {
            return true;
        }
    }

    public static final class n<T, U> implements sqc<T> {
        public final Class<U> a;

        public n(Class<U> cls) {
            this.a = cls;
        }

        @Override // defpackage.sqc
        public boolean test(T t) throws Exception {
            return this.a.isInstance(t);
        }
    }

    public static final class o implements j8 {
        @Override // defpackage.j8
        public void run() {
        }

        public String toString() {
            return "EmptyAction";
        }
    }

    public static final class p implements su2<Object> {
        @Override // defpackage.su2
        public void accept(Object obj) {
        }

        public String toString() {
            return "EmptyConsumer";
        }
    }

    public static final class q implements p79 {
        @Override // defpackage.p79
        public void accept(long j) {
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

    public static final class s<T> implements sqc<T> {
        public final T a;

        public s(T t) {
            this.a = t;
        }

        @Override // defpackage.sqc
        public boolean test(T t) throws Exception {
            return d3b.equals(t, this.a);
        }
    }

    public static final class t implements su2<Throwable> {
        @Override // defpackage.su2
        public void accept(Throwable th) {
            exd.onError(th);
        }
    }

    public static final class u implements sqc<Object> {
        @Override // defpackage.sqc
        public boolean test(Object obj) {
            return false;
        }
    }

    public static final class v implements j8 {
        public final Future<?> a;

        public v(Future<?> future) {
            this.a = future;
        }

        @Override // defpackage.j8
        public void run() throws Exception {
            this.a.get();
        }
    }

    public enum w implements Callable<Set<Object>> {
        INSTANCE;

        @Override // java.util.concurrent.Callable
        public Set<Object> call() throws Exception {
            return new HashSet();
        }
    }

    public static final class x implements fm6<Object, Object> {
        @Override // defpackage.fm6
        public Object apply(Object obj) {
            return obj;
        }

        public String toString() {
            return "IdentityFunction";
        }
    }

    public static final class y<T, U> implements Callable<U>, fm6<T, U> {
        public final U a;

        public y(U u) {
            this.a = u;
        }

        @Override // defpackage.fm6
        public U apply(T t) throws Exception {
            return this.a;
        }

        @Override // java.util.concurrent.Callable
        public U call() throws Exception {
            return this.a;
        }
    }

    public static final class z<T> implements fm6<List<T>, List<T>> {
        public final Comparator<? super T> a;

        public z(Comparator<? super T> comparator) {
            this.a = comparator;
        }

        @Override // defpackage.fm6
        public List<T> apply(List<T> list) {
            Collections.sort(list, this.a);
            return list;
        }
    }

    private ho6() {
        throw new IllegalStateException("No instances!");
    }

    public static <T> su2<T> actionConsumer(j8 j8Var) {
        return new a(j8Var);
    }

    public static <T> sqc<T> alwaysFalse() {
        return (sqc<T>) i;
    }

    public static <T> sqc<T> alwaysTrue() {
        return (sqc<T>) h;
    }

    public static <T> su2<T> boundedConsumer(int i2) {
        return new l(i2);
    }

    public static <T, U> fm6<T, U> castFunction(Class<U> cls) {
        return new m(cls);
    }

    public static <T> Callable<List<T>> createArrayList(int i2) {
        return new j(i2);
    }

    public static <T> Callable<Set<T>> createHashSet() {
        return w.INSTANCE;
    }

    public static <T> su2<T> emptyConsumer() {
        return (su2<T>) d;
    }

    public static <T> sqc<T> equalsWith(T t2) {
        return new s(t2);
    }

    public static j8 futureAction(Future<?> future) {
        return new v(future);
    }

    public static <T> fm6<T, T> identity() {
        return (fm6<T, T>) a;
    }

    public static <T, U> sqc<T> isInstanceOf(Class<U> cls) {
        return new n(cls);
    }

    public static <T> Callable<T> justCallable(T t2) {
        return new y(t2);
    }

    public static <T, U> fm6<T, U> justFunction(U u2) {
        return new y(u2);
    }

    public static <T> fm6<List<T>, List<T>> listSorter(Comparator<? super T> comparator) {
        return new z(comparator);
    }

    public static <T> Comparator<T> naturalComparator() {
        return b0.INSTANCE;
    }

    public static <T> Comparator<T> naturalOrder() {
        return (Comparator<T>) k;
    }

    public static <T> j8 notificationOnComplete(su2<? super pza<T>> su2Var) {
        return new d0(su2Var);
    }

    public static <T> su2<Throwable> notificationOnError(su2<? super pza<T>> su2Var) {
        return new e0(su2Var);
    }

    public static <T> su2<T> notificationOnNext(su2<? super pza<T>> su2Var) {
        return new f0(su2Var);
    }

    public static <T> Callable<T> nullSupplier() {
        return (Callable<T>) j;
    }

    public static <T> sqc<T> predicateReverseFor(l91 l91Var) {
        return new k(l91Var);
    }

    public static <T> fm6<T, acg<T>> timestampWith(TimeUnit timeUnit, d6e d6eVar) {
        return new i0(timeUnit, d6eVar);
    }

    public static <T1, T2, R> fm6<Object[], R> toFunction(fz0<? super T1, ? super T2, ? extends R> fz0Var) {
        d3b.requireNonNull(fz0Var, "f is null");
        return new b(fz0Var);
    }

    public static <T, K> bz0<Map<K, T>, T> toMapKeySelector(fm6<? super T, ? extends K> fm6Var) {
        return new j0(fm6Var);
    }

    public static <T, K, V> bz0<Map<K, V>, T> toMapKeyValueSelector(fm6<? super T, ? extends K> fm6Var, fm6<? super T, ? extends V> fm6Var2) {
        return new k0(fm6Var2, fm6Var);
    }

    public static <T, K, V> bz0<Map<K, Collection<V>>, T> toMultimapKeyValueSelector(fm6<? super T, ? extends K> fm6Var, fm6<? super T, ? extends V> fm6Var2, fm6<? super K, ? extends Collection<? super V>> fm6Var3) {
        return new l0(fm6Var3, fm6Var2, fm6Var);
    }

    public static <T1, T2, T3, R> fm6<Object[], R> toFunction(ym6<T1, T2, T3, R> ym6Var) {
        d3b.requireNonNull(ym6Var, "f is null");
        return new c(ym6Var);
    }

    public static <T1, T2, T3, T4, R> fm6<Object[], R> toFunction(cn6<T1, T2, T3, T4, R> cn6Var) {
        d3b.requireNonNull(cn6Var, "f is null");
        return new d(cn6Var);
    }

    public static <T1, T2, T3, T4, T5, R> fm6<Object[], R> toFunction(in6<T1, T2, T3, T4, T5, R> in6Var) {
        d3b.requireNonNull(in6Var, "f is null");
        return new e(in6Var);
    }

    public static <T1, T2, T3, T4, T5, T6, R> fm6<Object[], R> toFunction(ln6<T1, T2, T3, T4, T5, T6, R> ln6Var) {
        d3b.requireNonNull(ln6Var, "f is null");
        return new f(ln6Var);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, R> fm6<Object[], R> toFunction(on6<T1, T2, T3, T4, T5, T6, T7, R> on6Var) {
        d3b.requireNonNull(on6Var, "f is null");
        return new g(on6Var);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> fm6<Object[], R> toFunction(rn6<T1, T2, T3, T4, T5, T6, T7, T8, R> rn6Var) {
        d3b.requireNonNull(rn6Var, "f is null");
        return new h(rn6Var);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> fm6<Object[], R> toFunction(un6<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> un6Var) {
        d3b.requireNonNull(un6Var, "f is null");
        return new i(un6Var);
    }
}
