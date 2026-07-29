package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes7.dex */
public class wd2 {

    public static final class a<T> implements Comparator {
        public final /* synthetic */ gm6<T, Comparable<?>> a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(gm6<? super T, ? extends Comparable<?>> gm6Var) {
            this.a = gm6Var;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            gm6<T, Comparable<?>> gm6Var = this.a;
            return wd2.compareValues(gm6Var.invoke(t), gm6Var.invoke(t2));
        }
    }

    public static final class b<T> implements Comparator {
        public final /* synthetic */ Comparator<? super K> a;
        public final /* synthetic */ gm6<T, K> b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Comparator<? super K> comparator, gm6<? super T, ? extends K> gm6Var) {
            this.a = comparator;
            this.b = gm6Var;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            Comparator<? super K> comparator = this.a;
            gm6<T, K> gm6Var = this.b;
            return comparator.compare((Object) gm6Var.invoke(t), (Object) gm6Var.invoke(t2));
        }
    }

    public static final class c<T> implements Comparator {
        public final /* synthetic */ gm6<T, Comparable<?>> a;

        /* JADX WARN: Multi-variable type inference failed */
        public c(gm6<? super T, ? extends Comparable<?>> gm6Var) {
            this.a = gm6Var;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            gm6<T, Comparable<?>> gm6Var = this.a;
            return wd2.compareValues(gm6Var.invoke(t2), gm6Var.invoke(t));
        }
    }

    public static final class d<T> implements Comparator {
        public final /* synthetic */ Comparator<? super K> a;
        public final /* synthetic */ gm6<T, K> b;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Comparator<? super K> comparator, gm6<? super T, ? extends K> gm6Var) {
            this.a = comparator;
            this.b = gm6Var;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            Comparator<? super K> comparator = this.a;
            gm6<T, K> gm6Var = this.b;
            return comparator.compare((Object) gm6Var.invoke(t2), (Object) gm6Var.invoke(t));
        }
    }

    public static final class e<T> implements Comparator {
        public final /* synthetic */ Comparator<T> a;
        public final /* synthetic */ gm6<T, Comparable<?>> b;

        /* JADX WARN: Multi-variable type inference failed */
        public e(Comparator<T> comparator, gm6<? super T, ? extends Comparable<?>> gm6Var) {
            this.a = comparator;
            this.b = gm6Var;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.a.compare(t, t2);
            if (iCompare != 0) {
                return iCompare;
            }
            gm6<T, Comparable<?>> gm6Var = this.b;
            return wd2.compareValues(gm6Var.invoke(t), gm6Var.invoke(t2));
        }
    }

    public static final class f<T> implements Comparator {
        public final /* synthetic */ Comparator<T> a;
        public final /* synthetic */ Comparator<? super K> b;
        public final /* synthetic */ gm6<T, K> c;

        /* JADX WARN: Multi-variable type inference failed */
        public f(Comparator<T> comparator, Comparator<? super K> comparator2, gm6<? super T, ? extends K> gm6Var) {
            this.a = comparator;
            this.b = comparator2;
            this.c = gm6Var;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.a.compare(t, t2);
            if (iCompare != 0) {
                return iCompare;
            }
            Comparator<? super K> comparator = this.b;
            gm6<T, K> gm6Var = this.c;
            return comparator.compare((Object) gm6Var.invoke(t), (Object) gm6Var.invoke(t2));
        }
    }

    public static final class g<T> implements Comparator {
        public final /* synthetic */ Comparator<T> a;
        public final /* synthetic */ gm6<T, Comparable<?>> b;

        /* JADX WARN: Multi-variable type inference failed */
        public g(Comparator<T> comparator, gm6<? super T, ? extends Comparable<?>> gm6Var) {
            this.a = comparator;
            this.b = gm6Var;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.a.compare(t, t2);
            if (iCompare != 0) {
                return iCompare;
            }
            gm6<T, Comparable<?>> gm6Var = this.b;
            return wd2.compareValues(gm6Var.invoke(t2), gm6Var.invoke(t));
        }
    }

    public static final class h<T> implements Comparator {
        public final /* synthetic */ Comparator<T> a;
        public final /* synthetic */ Comparator<? super K> b;
        public final /* synthetic */ gm6<T, K> c;

        /* JADX WARN: Multi-variable type inference failed */
        public h(Comparator<T> comparator, Comparator<? super K> comparator2, gm6<? super T, ? extends K> gm6Var) {
            this.a = comparator;
            this.b = comparator2;
            this.c = gm6Var;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.a.compare(t, t2);
            if (iCompare != 0) {
                return iCompare;
            }
            Comparator<? super K> comparator = this.b;
            gm6<T, K> gm6Var = this.c;
            return comparator.compare((Object) gm6Var.invoke(t2), (Object) gm6Var.invoke(t));
        }
    }

    public static final class i<T> implements Comparator {
        public final /* synthetic */ Comparator<T> a;
        public final /* synthetic */ wm6<T, T, Integer> b;

        /* JADX WARN: Multi-variable type inference failed */
        public i(Comparator<T> comparator, wm6<? super T, ? super T, Integer> wm6Var) {
            this.a = comparator;
            this.b = wm6Var;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int iCompare = this.a.compare(t, t2);
            return iCompare != 0 ? iCompare : this.b.invoke(t, t2).intValue();
        }
    }

    @dza
    public static <T> Comparator<T> compareBy(@dza final gm6<? super T, ? extends Comparable<?>>... gm6VarArr) {
        t08.checkNotNullParameter(gm6VarArr, "selectors");
        if (gm6VarArr.length > 0) {
            return new Comparator() { // from class: ud2
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return wd2.compareBy$lambda$0$ComparisonsKt__ComparisonsKt(gm6VarArr, obj, obj2);
                }
            };
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int compareBy$lambda$0$ComparisonsKt__ComparisonsKt(gm6[] gm6VarArr, Object obj, Object obj2) {
        return compareValuesByImpl$ComparisonsKt__ComparisonsKt(obj, obj2, gm6VarArr);
    }

    @bq7
    private static final <T> Comparator<T> compareByDescending(gm6<? super T, ? extends Comparable<?>> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "selector");
        return new c(gm6Var);
    }

    public static <T extends Comparable<?>> int compareValues(@k1b T t, @k1b T t2) {
        if (t == t2) {
            return 0;
        }
        if (t == null) {
            return -1;
        }
        if (t2 == null) {
            return 1;
        }
        return t.compareTo(t2);
    }

    public static <T> int compareValuesBy(T t, T t2, @dza gm6<? super T, ? extends Comparable<?>>... gm6VarArr) {
        t08.checkNotNullParameter(gm6VarArr, "selectors");
        if (gm6VarArr.length > 0) {
            return compareValuesByImpl$ComparisonsKt__ComparisonsKt(t, t2, gm6VarArr);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    private static final <T> int compareValuesByImpl$ComparisonsKt__ComparisonsKt(T t, T t2, gm6<? super T, ? extends Comparable<?>>[] gm6VarArr) {
        for (gm6<? super T, ? extends Comparable<?>> gm6Var : gm6VarArr) {
            int iCompareValues = compareValues(gm6Var.invoke(t), gm6Var.invoke(t2));
            if (iCompareValues != 0) {
                return iCompareValues;
            }
        }
        return 0;
    }

    @dza
    public static <T extends Comparable<? super T>> Comparator<T> naturalOrder() {
        zsa zsaVar = zsa.a;
        t08.checkNotNull(zsaVar, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.naturalOrder>");
        return zsaVar;
    }

    @dza
    public static final <T> Comparator<T> nullsFirst(@dza final Comparator<? super T> comparator) {
        t08.checkNotNullParameter(comparator, "comparator");
        return new Comparator() { // from class: vd2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return wd2.nullsFirst$lambda$3$ComparisonsKt__ComparisonsKt(comparator, obj, obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int nullsFirst$lambda$3$ComparisonsKt__ComparisonsKt(Comparator comparator, Object obj, Object obj2) {
        if (obj == obj2) {
            return 0;
        }
        if (obj == null) {
            return -1;
        }
        if (obj2 == null) {
            return 1;
        }
        return comparator.compare(obj, obj2);
    }

    @dza
    public static final <T> Comparator<T> nullsLast(@dza final Comparator<? super T> comparator) {
        t08.checkNotNullParameter(comparator, "comparator");
        return new Comparator() { // from class: rd2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return wd2.nullsLast$lambda$4$ComparisonsKt__ComparisonsKt(comparator, obj, obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int nullsLast$lambda$4$ComparisonsKt__ComparisonsKt(Comparator comparator, Object obj, Object obj2) {
        if (obj == obj2) {
            return 0;
        }
        if (obj == null) {
            return 1;
        }
        if (obj2 == null) {
            return -1;
        }
        return comparator.compare(obj, obj2);
    }

    @dza
    public static <T extends Comparable<? super T>> Comparator<T> reverseOrder() {
        crd crdVar = crd.a;
        t08.checkNotNull(crdVar, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reverseOrder>");
        return crdVar;
    }

    @dza
    public static final <T> Comparator<T> reversed(@dza Comparator<T> comparator) {
        t08.checkNotNullParameter(comparator, "<this>");
        if (comparator instanceof erd) {
            return ((erd) comparator).getComparator();
        }
        Comparator<T> erdVar = zsa.a;
        if (t08.areEqual(comparator, erdVar)) {
            crd crdVar = crd.a;
            t08.checkNotNull(crdVar, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reversed>");
            return crdVar;
        }
        if (t08.areEqual(comparator, crd.a)) {
            t08.checkNotNull(erdVar, "null cannot be cast to non-null type java.util.Comparator<T of kotlin.comparisons.ComparisonsKt__ComparisonsKt.reversed>");
        } else {
            erdVar = new erd<>(comparator);
        }
        return erdVar;
    }

    @dza
    public static final <T> Comparator<T> then(@dza final Comparator<T> comparator, @dza final Comparator<? super T> comparator2) {
        t08.checkNotNullParameter(comparator, "<this>");
        t08.checkNotNullParameter(comparator2, "comparator");
        return new Comparator() { // from class: td2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return wd2.then$lambda$1$ComparisonsKt__ComparisonsKt(comparator, comparator2, obj, obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int then$lambda$1$ComparisonsKt__ComparisonsKt(Comparator comparator, Comparator comparator2, Object obj, Object obj2) {
        int iCompare = comparator.compare(obj, obj2);
        return iCompare != 0 ? iCompare : comparator2.compare(obj, obj2);
    }

    @bq7
    private static final <T> Comparator<T> thenBy(Comparator<T> comparator, gm6<? super T, ? extends Comparable<?>> gm6Var) {
        t08.checkNotNullParameter(comparator, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return new e(comparator, gm6Var);
    }

    @bq7
    private static final <T> Comparator<T> thenByDescending(Comparator<T> comparator, gm6<? super T, ? extends Comparable<?>> gm6Var) {
        t08.checkNotNullParameter(comparator, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        return new g(comparator, gm6Var);
    }

    @bq7
    private static final <T> Comparator<T> thenComparator(Comparator<T> comparator, wm6<? super T, ? super T, Integer> wm6Var) {
        t08.checkNotNullParameter(comparator, "<this>");
        t08.checkNotNullParameter(wm6Var, "comparison");
        return new i(comparator, wm6Var);
    }

    @dza
    public static final <T> Comparator<T> thenDescending(@dza final Comparator<T> comparator, @dza final Comparator<? super T> comparator2) {
        t08.checkNotNullParameter(comparator, "<this>");
        t08.checkNotNullParameter(comparator2, "comparator");
        return new Comparator() { // from class: sd2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return wd2.thenDescending$lambda$2$ComparisonsKt__ComparisonsKt(comparator, comparator2, obj, obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int thenDescending$lambda$2$ComparisonsKt__ComparisonsKt(Comparator comparator, Comparator comparator2, Object obj, Object obj2) {
        int iCompare = comparator.compare(obj, obj2);
        return iCompare != 0 ? iCompare : comparator2.compare(obj2, obj);
    }

    @bq7
    private static final <T, K> Comparator<T> compareByDescending(Comparator<? super K> comparator, gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        return new d(comparator, gm6Var);
    }

    @bq7
    private static final <T extends Comparable<? super T>> Comparator<T> nullsFirst() {
        return nullsFirst(naturalOrder());
    }

    @bq7
    private static final <T extends Comparable<? super T>> Comparator<T> nullsLast() {
        return nullsLast(naturalOrder());
    }

    @bq7
    private static final <T, K> Comparator<T> thenBy(Comparator<T> comparator, Comparator<? super K> comparator2, gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(comparator, "<this>");
        t08.checkNotNullParameter(comparator2, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        return new f(comparator, comparator2, gm6Var);
    }

    @bq7
    private static final <T, K> Comparator<T> thenByDescending(Comparator<T> comparator, Comparator<? super K> comparator2, gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(comparator, "<this>");
        t08.checkNotNullParameter(comparator2, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        return new h(comparator, comparator2, gm6Var);
    }

    @bq7
    private static final <T> Comparator<T> compareBy(gm6<? super T, ? extends Comparable<?>> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "selector");
        return new a(gm6Var);
    }

    @bq7
    private static final <T> int compareValuesBy(T t, T t2, gm6<? super T, ? extends Comparable<?>> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "selector");
        return compareValues(gm6Var.invoke(t), gm6Var.invoke(t2));
    }

    @bq7
    private static final <T, K> Comparator<T> compareBy(Comparator<? super K> comparator, gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        return new b(comparator, gm6Var);
    }

    @bq7
    private static final <T, K> int compareValuesBy(T t, T t2, Comparator<? super K> comparator, gm6<? super T, ? extends K> gm6Var) {
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        return comparator.compare(gm6Var.invoke(t), gm6Var.invoke(t2));
    }
}
