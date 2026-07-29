package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nGrouping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Grouping.kt\nkotlin/collections/GroupingKt__GroupingKt\n*L\n1#1,291:1\n80#1,6:292\n53#1:298\n80#1,6:299\n80#1,6:305\n53#1:311\n80#1,6:312\n80#1,6:318\n53#1:324\n80#1,6:325\n80#1,6:331\n189#1:337\n80#1,6:338\n*S KotlinDebug\n*F\n+ 1 Grouping.kt\nkotlin/collections/GroupingKt__GroupingKt\n*L\n53#1:292,6\n112#1:298\n112#1:299,6\n143#1:305,6\n164#1:311\n164#1:312,6\n189#1:318,6\n211#1:324\n211#1:325,6\n239#1:331,6\n257#1:337\n257#1:338,6\n*E\n"})
public class nz6 extends mz6 {
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    @dza
    @nxe(version = "1.1")
    public static final <T, K, R> Map<K, R> aggregate(@dza jz6<T, ? extends K> jz6Var, @dza en6<? super K, ? super R, ? super T, ? super Boolean, ? extends R> en6Var) {
        t08.checkNotNullParameter(jz6Var, "<this>");
        t08.checkNotNullParameter(en6Var, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> itSourceIterator = jz6Var.sourceIterator();
        while (itSourceIterator.hasNext()) {
            ?? next = itSourceIterator.next();
            Object objKeyOf = jz6Var.keyOf(next);
            a05 a05Var = (Object) linkedHashMap.get(objKeyOf);
            linkedHashMap.put(objKeyOf, en6Var.invoke(objKeyOf, a05Var, next, Boolean.valueOf(a05Var == null && !linkedHashMap.containsKey(objKeyOf))));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    @dza
    @nxe(version = "1.1")
    public static final <T, K, R, M extends Map<? super K, R>> M aggregateTo(@dza jz6<T, ? extends K> jz6Var, @dza M m, @dza en6<? super K, ? super R, ? super T, ? super Boolean, ? extends R> en6Var) {
        t08.checkNotNullParameter(jz6Var, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(en6Var, "operation");
        Iterator<T> itSourceIterator = jz6Var.sourceIterator();
        while (itSourceIterator.hasNext()) {
            ?? next = itSourceIterator.next();
            Object objKeyOf = jz6Var.keyOf(next);
            a05 a05Var = (Object) m.get(objKeyOf);
            m.put(objKeyOf, en6Var.invoke(objKeyOf, a05Var, next, Boolean.valueOf(a05Var == null && !m.containsKey(objKeyOf))));
        }
        return m;
    }

    @dza
    @nxe(version = "1.1")
    public static final <T, K, M extends Map<? super K, Integer>> M eachCountTo(@dza jz6<T, ? extends K> jz6Var, @dza M m) {
        t08.checkNotNullParameter(jz6Var, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        Iterator<T> itSourceIterator = jz6Var.sourceIterator();
        while (itSourceIterator.hasNext()) {
            K kKeyOf = jz6Var.keyOf(itSourceIterator.next());
            Object obj = m.get(kKeyOf);
            if (obj == null && !m.containsKey(kKeyOf)) {
                obj = 0;
            }
            m.put(kKeyOf, Integer.valueOf(((Number) obj).intValue() + 1));
        }
        return m;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    @dza
    @nxe(version = "1.1")
    public static final <T, K, R> Map<K, R> fold(@dza jz6<T, ? extends K> jz6Var, @dza wm6<? super K, ? super T, ? extends R> wm6Var, @dza an6<? super K, ? super R, ? super T, ? extends R> an6Var) {
        t08.checkNotNullParameter(jz6Var, "<this>");
        t08.checkNotNullParameter(wm6Var, "initialValueSelector");
        t08.checkNotNullParameter(an6Var, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> itSourceIterator = jz6Var.sourceIterator();
        while (itSourceIterator.hasNext()) {
            ?? next = itSourceIterator.next();
            Object objKeyOf = jz6Var.keyOf(next);
            R rInvoke = (Object) linkedHashMap.get(objKeyOf);
            if (rInvoke == null && !linkedHashMap.containsKey(objKeyOf)) {
                rInvoke = wm6Var.invoke(objKeyOf, next);
            }
            linkedHashMap.put(objKeyOf, an6Var.invoke(objKeyOf, rInvoke, next));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    @dza
    @nxe(version = "1.1")
    public static final <T, K, R, M extends Map<? super K, R>> M foldTo(@dza jz6<T, ? extends K> jz6Var, @dza M m, @dza wm6<? super K, ? super T, ? extends R> wm6Var, @dza an6<? super K, ? super R, ? super T, ? extends R> an6Var) {
        t08.checkNotNullParameter(jz6Var, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "initialValueSelector");
        t08.checkNotNullParameter(an6Var, "operation");
        Iterator<T> itSourceIterator = jz6Var.sourceIterator();
        while (itSourceIterator.hasNext()) {
            ?? next = itSourceIterator.next();
            Object objKeyOf = jz6Var.keyOf(next);
            R rInvoke = (Object) m.get(objKeyOf);
            if (rInvoke == null && !m.containsKey(objKeyOf)) {
                rInvoke = wm6Var.invoke(objKeyOf, next);
            }
            m.put(objKeyOf, an6Var.invoke(objKeyOf, rInvoke, next));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    @nxe(version = "1.1")
    public static final <S, T extends S, K> Map<K, S> reduce(@dza jz6<T, ? extends K> jz6Var, @dza an6<? super K, ? super S, ? super T, ? extends S> an6Var) {
        t08.checkNotNullParameter(jz6Var, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator itSourceIterator = jz6Var.sourceIterator();
        while (itSourceIterator.hasNext()) {
            S sInvoke = (Object) itSourceIterator.next();
            Object objKeyOf = jz6Var.keyOf(sInvoke);
            a05 a05Var = (Object) linkedHashMap.get(objKeyOf);
            if (!(a05Var == null && !linkedHashMap.containsKey(objKeyOf))) {
                sInvoke = an6Var.invoke(objKeyOf, a05Var, sInvoke);
            }
            linkedHashMap.put(objKeyOf, sInvoke);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    @nxe(version = "1.1")
    public static final <S, T extends S, K, M extends Map<? super K, S>> M reduceTo(@dza jz6<T, ? extends K> jz6Var, @dza M m, @dza an6<? super K, ? super S, ? super T, ? extends S> an6Var) {
        t08.checkNotNullParameter(jz6Var, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(an6Var, "operation");
        Iterator itSourceIterator = jz6Var.sourceIterator();
        while (itSourceIterator.hasNext()) {
            S sInvoke = (Object) itSourceIterator.next();
            Object objKeyOf = jz6Var.keyOf(sInvoke);
            a05 a05Var = (Object) m.get(objKeyOf);
            if (!(a05Var == null && !m.containsKey(objKeyOf))) {
                sInvoke = an6Var.invoke(objKeyOf, a05Var, sInvoke);
            }
            m.put(objKeyOf, sInvoke);
        }
        return m;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object] */
    @dza
    @nxe(version = "1.1")
    public static final <T, K, R, M extends Map<? super K, R>> M foldTo(@dza jz6<T, ? extends K> jz6Var, @dza M m, R r, @dza wm6<? super R, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(jz6Var, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "operation");
        Iterator<T> itSourceIterator = jz6Var.sourceIterator();
        while (itSourceIterator.hasNext()) {
            ?? next = itSourceIterator.next();
            K kKeyOf = jz6Var.keyOf(next);
            a06 a06Var = (Object) m.get(kKeyOf);
            if (a06Var == null && !m.containsKey(kKeyOf)) {
                a06Var = (Object) r;
            }
            m.put(kKeyOf, wm6Var.invoke(a06Var, next));
        }
        return m;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    @dza
    @nxe(version = "1.1")
    public static final <T, K, R> Map<K, R> fold(@dza jz6<T, ? extends K> jz6Var, R r, @dza wm6<? super R, ? super T, ? extends R> wm6Var) {
        t08.checkNotNullParameter(jz6Var, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<T> itSourceIterator = jz6Var.sourceIterator();
        while (itSourceIterator.hasNext()) {
            ?? next = itSourceIterator.next();
            K kKeyOf = jz6Var.keyOf(next);
            a06 a06Var = (Object) linkedHashMap.get(kKeyOf);
            if (a06Var == null && !linkedHashMap.containsKey(kKeyOf)) {
                a06Var = (Object) r;
            }
            linkedHashMap.put(kKeyOf, wm6Var.invoke(a06Var, next));
        }
        return linkedHashMap;
    }
}
