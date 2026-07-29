package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\n_Maps.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,595:1\n97#1,5:596\n112#1,5:601\n153#1,3:606\n144#1:609\n216#1:610\n217#1:612\n145#1:613\n216#1:614\n217#1:616\n1#2:611\n1#2:615\n1948#3,14:617\n1971#3,14:631\n2318#3,14:645\n2341#3,14:659\n1872#3,3:673\n*S KotlinDebug\n*F\n+ 1 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n77#1:596,5\n90#1:601,5\n126#1:606,3\n136#1:609\n136#1:610\n136#1:612\n136#1:613\n144#1:614\n144#1:616\n136#1:611\n231#1:617,14\n242#1:631,14\n391#1:645,14\n402#1:659,14\n575#1:673,3\n*E\n"})
public class rg9 extends qg9 {
    public static final <K, V> boolean all(@dza Map<? extends K, ? extends V> map, @dza gm6<? super Map.Entry<? extends K, ? extends V>, Boolean> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        if (map.isEmpty()) {
            return true;
        }
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (!gm6Var.invoke(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final <K, V> boolean any(@dza Map<? extends K, ? extends V> map) {
        t08.checkNotNullParameter(map, "<this>");
        return !map.isEmpty();
    }

    @bq7
    private static final <K, V> Iterable<Map.Entry<K, V>> asIterable(Map<? extends K, ? extends V> map) {
        t08.checkNotNullParameter(map, "<this>");
        return map.entrySet();
    }

    @dza
    public static <K, V> yfe<Map.Entry<K, V>> asSequence(@dza Map<? extends K, ? extends V> map) {
        t08.checkNotNullParameter(map, "<this>");
        return d92.asSequence(map.entrySet());
    }

    @bq7
    private static final <K, V> int count(Map<? extends K, ? extends V> map) {
        t08.checkNotNullParameter(map, "<this>");
        return map.size();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    @bq7
    @nxe(version = "1.5")
    private static final <K, V, R> R firstNotNullOf(Map<? extends K, ? extends V> map, gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        R rInvoke;
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            rInvoke = gm6Var.invoke(it.next());
            if (rInvoke != null) {
                if (rInvoke != null) {
                    return rInvoke;
                }
                throw new NoSuchElementException("No element of the map was transformed to a non-null value.");
            }
        }
        rInvoke = null;
        if (rInvoke != null) {
            return rInvoke;
        }
        throw new NoSuchElementException("No element of the map was transformed to a non-null value.");
    }

    @bq7
    @nxe(version = "1.5")
    private static final <K, V, R> R firstNotNullOfOrNull(Map<? extends K, ? extends V> map, gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            R rInvoke = gm6Var.invoke(it.next());
            if (rInvoke != null) {
                return rInvoke;
            }
        }
        return null;
    }

    @dza
    public static final <K, V, R> List<R> flatMap(@dza Map<? extends K, ? extends V> map, @dza gm6<? super Map.Entry<? extends K, ? extends V>, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            y82.addAll(arrayList, gm6Var.invoke(it.next()));
        }
        return arrayList;
    }

    @ysb
    @dza
    @fb8(name = "flatMapSequence")
    @nxe(version = "1.4")
    public static final <K, V, R> List<R> flatMapSequence(@dza Map<? extends K, ? extends V> map, @dza gm6<? super Map.Entry<? extends K, ? extends V>, ? extends yfe<? extends R>> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            y82.addAll(arrayList, gm6Var.invoke(it.next()));
        }
        return arrayList;
    }

    @ysb
    @dza
    @fb8(name = "flatMapSequenceTo")
    @nxe(version = "1.4")
    public static final <K, V, R, C extends Collection<? super R>> C flatMapSequenceTo(@dza Map<? extends K, ? extends V> map, @dza C c, @dza gm6<? super Map.Entry<? extends K, ? extends V>, ? extends yfe<? extends R>> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            y82.addAll(c, gm6Var.invoke(it.next()));
        }
        return c;
    }

    @dza
    public static final <K, V, R, C extends Collection<? super R>> C flatMapTo(@dza Map<? extends K, ? extends V> map, @dza C c, @dza gm6<? super Map.Entry<? extends K, ? extends V>, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            y82.addAll(c, gm6Var.invoke(it.next()));
        }
        return c;
    }

    @m77
    public static final <K, V> void forEach(@dza Map<? extends K, ? extends V> map, @dza gm6<? super Map.Entry<? extends K, ? extends V>, u1h> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            gm6Var.invoke(it.next());
        }
    }

    @dza
    public static final <K, V, R> List<R> map(@dza Map<? extends K, ? extends V> map, @dza gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList(map.size());
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(gm6Var.invoke(it.next()));
        }
        return arrayList;
    }

    @dza
    public static final <K, V, R> List<R> mapNotNull(@dza Map<? extends K, ? extends V> map, @dza gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            R rInvoke = gm6Var.invoke(it.next());
            if (rInvoke != null) {
                arrayList.add(rInvoke);
            }
        }
        return arrayList;
    }

    @dza
    public static final <K, V, R, C extends Collection<? super R>> C mapNotNullTo(@dza Map<? extends K, ? extends V> map, @dza C c, @dza gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            R rInvoke = gm6Var.invoke(it.next());
            if (rInvoke != null) {
                c.add(rInvoke);
            }
        }
        return c;
    }

    @dza
    public static final <K, V, R, C extends Collection<? super R>> C mapTo(@dza Map<? extends K, ? extends V> map, @dza C c, @dza gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(c, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            c.add(gm6Var.invoke(it.next()));
        }
        return c;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <K, V, R extends Comparable<? super R>> Map.Entry<K, V> maxByOrNull(Map<? extends K, ? extends V> map, gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        Map.Entry<K, V> entry;
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<K, V> entry2 = (Object) it.next();
            if (it.hasNext()) {
                R rInvoke = gm6Var.invoke(entry2);
                do {
                    Map.Entry<K, V> entry3 = (Object) it.next();
                    R rInvoke2 = gm6Var.invoke(entry3);
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        entry2 = entry3;
                        rInvoke = rInvoke2;
                    }
                } while (it.hasNext());
            }
            entry = entry2;
        } else {
            entry = null;
        }
        return entry;
    }

    @fb8(name = "maxByOrThrow")
    @bq7
    @nxe(version = "1.7")
    private static final <K, V, R extends Comparable<? super R>> Map.Entry<K, V> maxByOrThrow(Map<? extends K, ? extends V> map, gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Map.Entry<K, V> entry = (Object) it.next();
        if (it.hasNext()) {
            R rInvoke = gm6Var.invoke(entry);
            do {
                Map.Entry<K, V> entry2 = (Object) it.next();
                R rInvoke2 = gm6Var.invoke(entry2);
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    entry = entry2;
                    rInvoke = rInvoke2;
                }
            } while (it.hasNext());
        }
        return entry;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <K, V> double maxOf(Map<? extends K, ? extends V> map, gm6<? super Map.Entry<? extends K, ? extends V>, Double> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = gm6Var.invoke((Object) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke((Object) it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final <K, V> Double m4134maxOfOrNull(Map<? extends K, ? extends V> map, gm6<? super Map.Entry<? extends K, ? extends V>, Double> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke((Object) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke((Object) it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <K, V, R> R maxOfWith(Map<? extends K, ? extends V> map, Comparator<? super R> comparator, gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rInvoke = gm6Var.invoke((Object) it.next());
        while (it.hasNext()) {
            R rInvoke2 = gm6Var.invoke((Object) it.next());
            if (comparator.compare(rInvoke, rInvoke2) < 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <K, V, R> R maxOfWithOrNull(Map<? extends K, ? extends V> map, Comparator<? super R> comparator, gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rInvoke = gm6Var.invoke((Object) it.next());
        while (it.hasNext()) {
            R rInvoke2 = gm6Var.invoke((Object) it.next());
            if (comparator.compare(rInvoke, rInvoke2) < 0) {
                rInvoke = (Object) rInvoke2;
            }
        }
        return rInvoke;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <K, V> Map.Entry<K, V> maxWithOrNull(Map<? extends K, ? extends V> map, Comparator<? super Map.Entry<? extends K, ? extends V>> comparator) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return (Map.Entry) d92.maxWithOrNull(map.entrySet(), comparator);
    }

    @fb8(name = "maxWithOrThrow")
    @bq7
    @nxe(version = "1.7")
    private static final <K, V> Map.Entry<K, V> maxWithOrThrow(Map<? extends K, ? extends V> map, Comparator<? super Map.Entry<? extends K, ? extends V>> comparator) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return (Map.Entry) d92.maxWithOrThrow(map.entrySet(), comparator);
    }

    @bq7
    @nxe(version = "1.4")
    private static final <K, V, R extends Comparable<? super R>> Map.Entry<K, V> minByOrNull(Map<? extends K, ? extends V> map, gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        Map.Entry<K, V> entry;
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry<K, V> entry2 = (Object) it.next();
            if (it.hasNext()) {
                R rInvoke = gm6Var.invoke(entry2);
                do {
                    Map.Entry<K, V> entry3 = (Object) it.next();
                    R rInvoke2 = gm6Var.invoke(entry3);
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        entry2 = entry3;
                        rInvoke = rInvoke2;
                    }
                } while (it.hasNext());
            }
            entry = entry2;
        } else {
            entry = null;
        }
        return entry;
    }

    @fb8(name = "minByOrThrow")
    @bq7
    @nxe(version = "1.7")
    private static final <K, V, R extends Comparable<? super R>> Map.Entry<K, V> minByOrThrow(Map<? extends K, ? extends V> map, gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Map.Entry<K, V> entry = (Object) it.next();
        if (it.hasNext()) {
            R rInvoke = gm6Var.invoke(entry);
            do {
                Map.Entry<K, V> entry2 = (Object) it.next();
                R rInvoke2 = gm6Var.invoke(entry2);
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    entry = entry2;
                    rInvoke = rInvoke2;
                }
            } while (it.hasNext());
        }
        return entry;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <K, V> double minOf(Map<? extends K, ? extends V> map, gm6<? super Map.Entry<? extends K, ? extends V>, Double> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = gm6Var.invoke((Object) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke((Object) it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final <K, V> Double m4138minOfOrNull(Map<? extends K, ? extends V> map, gm6<? super Map.Entry<? extends K, ? extends V>, Double> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke((Object) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke((Object) it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <K, V, R> R minOfWith(Map<? extends K, ? extends V> map, Comparator<? super R> comparator, gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rInvoke = gm6Var.invoke((Object) it.next());
        while (it.hasNext()) {
            R rInvoke2 = gm6Var.invoke((Object) it.next());
            if (comparator.compare(rInvoke, rInvoke2) > 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <K, V, R> R minOfWithOrNull(Map<? extends K, ? extends V> map, Comparator<? super R> comparator, gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rInvoke = gm6Var.invoke((Object) it.next());
        while (it.hasNext()) {
            R rInvoke2 = gm6Var.invoke((Object) it.next());
            if (comparator.compare(rInvoke, rInvoke2) > 0) {
                rInvoke = (Object) rInvoke2;
            }
        }
        return rInvoke;
    }

    @bq7
    @nxe(version = "1.4")
    private static final <K, V> Map.Entry<K, V> minWithOrNull(Map<? extends K, ? extends V> map, Comparator<? super Map.Entry<? extends K, ? extends V>> comparator) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return (Map.Entry) d92.minWithOrNull(map.entrySet(), comparator);
    }

    @fb8(name = "minWithOrThrow")
    @bq7
    @nxe(version = "1.7")
    private static final <K, V> Map.Entry<K, V> minWithOrThrow(Map<? extends K, ? extends V> map, Comparator<? super Map.Entry<? extends K, ? extends V>> comparator) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        return (Map.Entry) d92.minWithOrThrow(map.entrySet(), comparator);
    }

    public static final <K, V> boolean none(@dza Map<? extends K, ? extends V> map) {
        t08.checkNotNullParameter(map, "<this>");
        return map.isEmpty();
    }

    @dza
    @nxe(version = "1.1")
    public static final <K, V, M extends Map<? extends K, ? extends V>> M onEach(@dza M m, @dza gm6<? super Map.Entry<? extends K, ? extends V>, u1h> gm6Var) {
        t08.checkNotNullParameter(m, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        Iterator<Map.Entry<K, V>> it = m.entrySet().iterator();
        while (it.hasNext()) {
            gm6Var.invoke(it.next());
        }
        return m;
    }

    @dza
    @nxe(version = "1.4")
    public static final <K, V, M extends Map<? extends K, ? extends V>> M onEachIndexed(@dza M m, @dza wm6<? super Integer, ? super Map.Entry<? extends K, ? extends V>, u1h> wm6Var) {
        t08.checkNotNullParameter(m, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        Iterator<T> it = m.entrySet().iterator();
        int i = 0;
        while (it.hasNext()) {
            a06 a06Var = (Object) it.next();
            int i2 = i + 1;
            if (i < 0) {
                t82.throwIndexOverflow();
            }
            wm6Var.invoke(Integer.valueOf(i), a06Var);
            i = i2;
        }
        return m;
    }

    @dza
    public static final <K, V> List<zvb<K, V>> toList(@dza Map<? extends K, ? extends V> map) {
        t08.checkNotNullParameter(map, "<this>");
        if (map.size() == 0) {
            return t82.emptyList();
        }
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return t82.emptyList();
        }
        Map.Entry<? extends K, ? extends V> next = it.next();
        if (!it.hasNext()) {
            return s82.listOf(new zvb(next.getKey(), next.getValue()));
        }
        ArrayList arrayList = new ArrayList(map.size());
        arrayList.add(new zvb(next.getKey(), next.getValue()));
        do {
            Map.Entry<? extends K, ? extends V> next2 = it.next();
            arrayList.add(new zvb(next2.getKey(), next2.getValue()));
        } while (it.hasNext());
        return arrayList;
    }

    public static final <K, V> boolean any(@dza Map<? extends K, ? extends V> map, @dza gm6<? super Map.Entry<? extends K, ? extends V>, Boolean> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        if (map.isEmpty()) {
            return false;
        }
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (gm6Var.invoke(it.next()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static final <K, V> int count(@dza Map<? extends K, ? extends V> map, @dza gm6<? super Map.Entry<? extends K, ? extends V>, Boolean> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int i = 0;
        if (map.isEmpty()) {
            return 0;
        }
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (gm6Var.invoke(it.next()).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final <K, V> float m4132maxOf(Map<? extends K, ? extends V> map, gm6<? super Map.Entry<? extends K, ? extends V>, Float> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = gm6Var.invoke((Object) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, gm6Var.invoke((Object) it.next()).floatValue());
        }
        return fFloatValue;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final <K, V> Float m4135maxOfOrNull(Map<? extends K, ? extends V> map, gm6<? super Map.Entry<? extends K, ? extends V>, Float> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = gm6Var.invoke((Object) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, gm6Var.invoke((Object) it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final <K, V> float m4136minOf(Map<? extends K, ? extends V> map, gm6<? super Map.Entry<? extends K, ? extends V>, Float> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = gm6Var.invoke((Object) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, gm6Var.invoke((Object) it.next()).floatValue());
        }
        return fFloatValue;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final <K, V> Float m4139minOfOrNull(Map<? extends K, ? extends V> map, gm6<? super Map.Entry<? extends K, ? extends V>, Float> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = gm6Var.invoke((Object) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, gm6Var.invoke((Object) it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    public static final <K, V> boolean none(@dza Map<? extends K, ? extends V> map, @dza gm6<? super Map.Entry<? extends K, ? extends V>, Boolean> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        if (map.isEmpty()) {
            return true;
        }
        Iterator<Map.Entry<? extends K, ? extends V>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            if (gm6Var.invoke(it.next()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final <K, V, R extends Comparable<? super R>> R m4133maxOf(Map<? extends K, ? extends V> map, gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rInvoke = gm6Var.invoke((Object) it.next());
        while (it.hasNext()) {
            R rInvoke2 = gm6Var.invoke((Object) it.next());
            if (rInvoke.compareTo(rInvoke2) < 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <K, V, R extends Comparable<? super R>> R maxOfOrNull(Map<? extends K, ? extends V> map, gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rInvoke = gm6Var.invoke((Object) it.next());
        while (it.hasNext()) {
            R rInvoke2 = gm6Var.invoke((Object) it.next());
            if (rInvoke.compareTo(rInvoke2) < 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final <K, V, R extends Comparable<? super R>> R m4137minOf(Map<? extends K, ? extends V> map, gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        R rInvoke = gm6Var.invoke((Object) it.next());
        while (it.hasNext()) {
            R rInvoke2 = gm6Var.invoke((Object) it.next());
            if (rInvoke.compareTo(rInvoke2) > 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <K, V, R extends Comparable<? super R>> R minOfOrNull(Map<? extends K, ? extends V> map, gm6<? super Map.Entry<? extends K, ? extends V>, ? extends R> gm6Var) {
        t08.checkNotNullParameter(map, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        Iterator<T> it = map.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        R rInvoke = gm6Var.invoke((Object) it.next());
        while (it.hasNext()) {
            R rInvoke2 = gm6Var.invoke((Object) it.next());
            if (rInvoke.compareTo(rInvoke2) > 0) {
                rInvoke = rInvoke2;
            }
        }
        return rInvoke;
    }
}
