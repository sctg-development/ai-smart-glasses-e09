package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\n_CollectionsJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _CollectionsJvm.kt\nkotlin/collections/CollectionsKt___CollectionsJvmKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,168:1\n1971#2,14:169\n2341#2,14:183\n*S KotlinDebug\n*F\n+ 1 _CollectionsJvm.kt\nkotlin/collections/CollectionsKt___CollectionsJvmKt\n*L\n89#1:169,14\n126#1:183,14\n*E\n"})
public class a92 extends z82 {
    @dza
    public static final <R> List<R> filterIsInstance(@dza Iterable<?> iterable, @dza Class<R> cls) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(cls, "klass");
        return (List) filterIsInstanceTo(iterable, new ArrayList(), cls);
    }

    @dza
    public static final <C extends Collection<? super R>, R> C filterIsInstanceTo(@dza Iterable<?> iterable, @dza C c, @dza Class<R> cls) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(cls, "klass");
        for (Object obj : iterable) {
            if (cls.isInstance(obj)) {
                c.add(obj);
            }
        }
        return c;
    }

    @qz3(message = "Use maxOrNull instead.", replaceWith = @bkd(expression = "this.maxOrNull()", imports = {}))
    @nxe(version = "1.1")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: max, reason: collision with other method in class */
    public static final /* synthetic */ Double m103max(Iterable iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        return d92.m1272maxOrNull((Iterable<Double>) iterable);
    }

    @qz3(message = "Use maxByOrNull instead.", replaceWith = @bkd(expression = "this.maxByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <T, R extends Comparable<? super R>> T maxBy(Iterable<? extends T> iterable, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (it.hasNext()) {
            R rInvoke = gm6Var.invoke(next);
            do {
                T next2 = it.next();
                R rInvoke2 = gm6Var.invoke(next2);
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    next = next2;
                    rInvoke = rInvoke2;
                }
            } while (it.hasNext());
        }
        return (T) next;
    }

    @qz3(message = "Use maxWithOrNull instead.", replaceWith = @bkd(expression = "this.maxWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Object maxWith(Iterable iterable, Comparator comparator) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return d92.maxWithOrNull(iterable, comparator);
    }

    @qz3(message = "Use minOrNull instead.", replaceWith = @bkd(expression = "this.minOrNull()", imports = {}))
    @nxe(version = "1.1")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: min, reason: collision with other method in class */
    public static final /* synthetic */ Double m105min(Iterable iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        return d92.m1280minOrNull((Iterable<Double>) iterable);
    }

    @qz3(message = "Use minByOrNull instead.", replaceWith = @bkd(expression = "this.minByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <T, R extends Comparable<? super R>> T minBy(Iterable<? extends T> iterable, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T next = it.next();
        if (it.hasNext()) {
            R rInvoke = gm6Var.invoke(next);
            do {
                T next2 = it.next();
                R rInvoke2 = gm6Var.invoke(next2);
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    next = next2;
                    rInvoke = rInvoke2;
                }
            } while (it.hasNext());
        }
        return (T) next;
    }

    @qz3(message = "Use minWithOrNull instead.", replaceWith = @bkd(expression = "this.minWithOrNull(comparator)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Object minWith(Iterable iterable, Comparator comparator) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return d92.minWithOrNull(iterable, comparator);
    }

    public static <T> void reverse(@dza List<T> list) {
        t08.checkNotNullParameter(list, "<this>");
        Collections.reverse(list);
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigDecimal")
    @nxe(version = "1.4")
    private static final <T> BigDecimal sumOfBigDecimal(Iterable<? extends T> iterable, gm6<? super T, ? extends BigDecimal> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        t08.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            bigDecimalValueOf = bigDecimalValueOf.add(gm6Var.invoke(it.next()));
            t08.checkNotNullExpressionValue(bigDecimalValueOf, "add(...)");
        }
        return bigDecimalValueOf;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigInteger")
    @nxe(version = "1.4")
    private static final <T> BigInteger sumOfBigInteger(Iterable<? extends T> iterable, gm6<? super T, ? extends BigInteger> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        t08.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        Iterator<? extends T> it = iterable.iterator();
        while (it.hasNext()) {
            bigIntegerValueOf = bigIntegerValueOf.add(gm6Var.invoke(it.next()));
            t08.checkNotNullExpressionValue(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @dza
    public static final <T extends Comparable<? super T>> SortedSet<T> toSortedSet(@dza Iterable<? extends T> iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        return (SortedSet) d92.toCollection(iterable, new TreeSet());
    }

    @qz3(message = "Use maxOrNull instead.", replaceWith = @bkd(expression = "this.maxOrNull()", imports = {}))
    @nxe(version = "1.1")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: max, reason: collision with other method in class */
    public static final /* synthetic */ Float m104max(Iterable iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        return d92.m1273maxOrNull((Iterable<Float>) iterable);
    }

    @qz3(message = "Use minOrNull instead.", replaceWith = @bkd(expression = "this.minOrNull()", imports = {}))
    @nxe(version = "1.1")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: min, reason: collision with other method in class */
    public static final /* synthetic */ Float m106min(Iterable iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        return d92.m1281minOrNull((Iterable<Float>) iterable);
    }

    @dza
    public static final <T> SortedSet<T> toSortedSet(@dza Iterable<? extends T> iterable, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return (SortedSet) d92.toCollection(iterable, new TreeSet(comparator));
    }

    @qz3(message = "Use maxOrNull instead.", replaceWith = @bkd(expression = "this.maxOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Comparable max(Iterable iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        return d92.maxOrNull(iterable);
    }

    @qz3(message = "Use minOrNull instead.", replaceWith = @bkd(expression = "this.minOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Comparable min(Iterable iterable) {
        t08.checkNotNullParameter(iterable, "<this>");
        return d92.minOrNull(iterable);
    }
}
