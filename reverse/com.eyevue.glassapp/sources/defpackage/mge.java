package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.SortedSet;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\n_SequencesJvm.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _SequencesJvm.kt\nkotlin/sequences/SequencesKt___SequencesJvmKt\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,172:1\n1437#2,14:173\n1843#2,14:187\n*S KotlinDebug\n*F\n+ 1 _SequencesJvm.kt\nkotlin/sequences/SequencesKt___SequencesJvmKt\n*L\n89#1:173,14\n126#1:187,14\n*E\n"})
public class mge extends kge {
    @dza
    public static final <R> yfe<R> filterIsInstance(@dza yfe<?> yfeVar, @dza final Class<R> cls) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(cls, "klass");
        yfe<R> yfeVarFilter = xge.filter(yfeVar, new gm6() { // from class: lge
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return Boolean.valueOf(cls.isInstance(obj));
            }
        });
        t08.checkNotNull(yfeVarFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesJvmKt.filterIsInstance>");
        return yfeVarFilter;
    }

    @dza
    public static final <C extends Collection<? super R>, R> C filterIsInstanceTo(@dza yfe<?> yfeVar, @dza C c, @dza Class<R> cls) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(cls, "klass");
        for (Object obj : yfeVar) {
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
    public static final /* synthetic */ Double m3281max(yfe yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return xge.m5199maxOrNull((yfe<Double>) yfeVar);
    }

    @qz3(message = "Use maxByOrNull instead.", replaceWith = @bkd(expression = "this.maxByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <T, R extends Comparable<? super R>> T maxBy(yfe<? extends T> yfeVar, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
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
    public static final /* synthetic */ Object maxWith(yfe yfeVar, Comparator comparator) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return xge.maxWithOrNull(yfeVar, comparator);
    }

    @qz3(message = "Use minOrNull instead.", replaceWith = @bkd(expression = "this.minOrNull()", imports = {}))
    @nxe(version = "1.1")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: min, reason: collision with other method in class */
    public static final /* synthetic */ Double m3283min(yfe yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return xge.m5207minOrNull((yfe<Double>) yfeVar);
    }

    @qz3(message = "Use minByOrNull instead.", replaceWith = @bkd(expression = "this.minByOrNull(selector)", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ <T, R extends Comparable<? super R>> T minBy(yfe<? extends T> yfeVar, gm6<? super T, ? extends R> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<? extends T> it = yfeVar.iterator();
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
    public static final /* synthetic */ Object minWith(yfe yfeVar, Comparator comparator) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return xge.minWithOrNull(yfeVar, comparator);
    }

    @ysb
    @bq7
    @fb8(name = "sumOfBigDecimal")
    @nxe(version = "1.4")
    private static final <T> BigDecimal sumOfBigDecimal(yfe<? extends T> yfeVar, gm6<? super T, ? extends BigDecimal> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(0L);
        t08.checkNotNullExpressionValue(bigDecimalValueOf, "valueOf(...)");
        Iterator<? extends T> it = yfeVar.iterator();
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
    private static final <T> BigInteger sumOfBigInteger(yfe<? extends T> yfeVar, gm6<? super T, ? extends BigInteger> gm6Var) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        BigInteger bigIntegerValueOf = BigInteger.valueOf(0L);
        t08.checkNotNullExpressionValue(bigIntegerValueOf, "valueOf(...)");
        Iterator<? extends T> it = yfeVar.iterator();
        while (it.hasNext()) {
            bigIntegerValueOf = bigIntegerValueOf.add(gm6Var.invoke(it.next()));
            t08.checkNotNullExpressionValue(bigIntegerValueOf, "add(...)");
        }
        return bigIntegerValueOf;
    }

    @dza
    public static final <T extends Comparable<? super T>> SortedSet<T> toSortedSet(@dza yfe<? extends T> yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return (SortedSet) xge.toCollection(yfeVar, new TreeSet());
    }

    @qz3(message = "Use maxOrNull instead.", replaceWith = @bkd(expression = "this.maxOrNull()", imports = {}))
    @nxe(version = "1.1")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: max, reason: collision with other method in class */
    public static final /* synthetic */ Float m3282max(yfe yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return xge.m5200maxOrNull((yfe<Float>) yfeVar);
    }

    @qz3(message = "Use minOrNull instead.", replaceWith = @bkd(expression = "this.minOrNull()", imports = {}))
    @nxe(version = "1.1")
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    /* JADX INFO: renamed from: min, reason: collision with other method in class */
    public static final /* synthetic */ Float m3284min(yfe yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return xge.m5208minOrNull((yfe<Float>) yfeVar);
    }

    @dza
    public static final <T> SortedSet<T> toSortedSet(@dza yfe<? extends T> yfeVar, @dza Comparator<? super T> comparator) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return (SortedSet) xge.toCollection(yfeVar, new TreeSet(comparator));
    }

    @qz3(message = "Use maxOrNull instead.", replaceWith = @bkd(expression = "this.maxOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Comparable max(yfe yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return xge.maxOrNull(yfeVar);
    }

    @qz3(message = "Use minOrNull instead.", replaceWith = @bkd(expression = "this.minOrNull()", imports = {}))
    @tz3(errorSince = "1.5", hiddenSince = "1.6", warningSince = "1.4")
    public static final /* synthetic */ Comparable min(yfe yfeVar) {
        t08.checkNotNullParameter(yfeVar, "<this>");
        return xge.minOrNull(yfeVar);
    }
}
