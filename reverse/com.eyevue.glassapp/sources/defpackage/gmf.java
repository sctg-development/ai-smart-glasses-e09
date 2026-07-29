package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\n_Strings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,2487:1\n130#1,2:2488\n221#1,5:2490\n507#1,5:2496\n507#1,5:2501\n467#1:2506\n1188#1,2:2507\n468#1,2:2509\n1190#1:2511\n470#1:2512\n467#1:2513\n1188#1,2:2514\n468#1,2:2516\n1190#1:2518\n470#1:2519\n1188#1,3:2520\n497#1,2:2523\n497#1,2:2525\n755#1,4:2527\n724#1,4:2531\n740#1,4:2535\n787#1,4:2539\n887#1,5:2543\n928#1,3:2548\n931#1,3:2558\n946#1,3:2561\n949#1,3:2571\n1046#1,3:2588\n1016#1,4:2591\n1005#1:2595\n1188#1,2:2596\n1190#1:2599\n1006#1:2600\n1188#1,3:2601\n1037#1:2604\n1179#1:2605\n1180#1:2607\n1038#1:2608\n1179#1,2:2609\n1188#1,3:2611\n1985#1,2:2614\n1987#1,6:2617\n2009#1,2:2623\n2011#1,6:2626\n2432#1,6:2632\n2462#1,7:2638\n1#2:2495\n1#2:2598\n1#2:2606\n1#2:2616\n1#2:2625\n381#3,7:2551\n381#3,7:2564\n381#3,7:2574\n381#3,7:2581\n*S KotlinDebug\n*F\n+ 1 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n56#1:2488,2\n66#1:2490,5\n425#1:2496,5\n434#1:2501,5\n445#1:2506\n445#1:2507,2\n445#1:2509,2\n445#1:2511\n445#1:2512\n456#1:2513\n456#1:2514,2\n456#1:2516,2\n456#1:2518\n456#1:2519\n467#1:2520,3\n479#1:2523,2\n488#1:2525,2\n682#1:2527,4\n697#1:2531,4\n711#1:2535,4\n774#1:2539,4\n847#1:2543,5\n903#1:2548,3\n903#1:2558,3\n916#1:2561,3\n916#1:2571,3\n975#1:2588,3\n985#1:2591,4\n995#1:2595\n995#1:2596,2\n995#1:2599\n995#1:2600\n1005#1:2601,3\n1029#1:2604\n1029#1:2605\n1029#1:2607\n1029#1:2608\n1037#1:2609,2\n1791#1:2611,3\n2079#1:2614,2\n2079#1:2617,6\n2096#1:2623,2\n2096#1:2626,6\n2421#1:2632,6\n2449#1:2638,7\n995#1:2598\n1029#1:2606\n2079#1:2616\n2096#1:2625\n903#1:2551,7\n916#1:2564,7\n930#1:2574,7\n948#1:2581,7\n*E\n"})
public class gmf extends amf {

    @p9f({"SMAP\nIterables.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Iterables.kt\nkotlin/collections/CollectionsKt__IterablesKt$Iterable$1\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,17:1\n2476#2:18\n*E\n"})
    public static final class a implements Iterable<Character>, cc8 {
        public final /* synthetic */ CharSequence a;

        public a(CharSequence charSequence) {
            this.a = charSequence;
        }

        @Override // java.lang.Iterable
        public Iterator<Character> iterator() {
            return zlf.iterator(this.a);
        }
    }

    @p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,22:1\n2484#2:23\n*E\n"})
    public static final class b implements yfe<Character> {
        public final /* synthetic */ CharSequence a;

        public b(CharSequence charSequence) {
            this.a = charSequence;
        }

        @Override // defpackage.yfe
        public Iterator<Character> iterator() {
            return zlf.iterator(this.a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [K] */
    public static final class c<K> implements jz6<Character, K> {
        public final /* synthetic */ CharSequence a;
        public final /* synthetic */ gm6<Character, K> b;

        /* JADX WARN: Multi-variable type inference failed */
        public c(CharSequence charSequence, gm6<? super Character, ? extends K> gm6Var) {
            this.a = charSequence;
            this.b = gm6Var;
        }

        @Override // defpackage.jz6
        public /* bridge */ /* synthetic */ Object keyOf(Character ch) {
            return keyOf(ch.charValue());
        }

        @Override // defpackage.jz6
        public Iterator<Character> sourceIterator() {
            return zlf.iterator(this.a);
        }

        public K keyOf(char c) {
            return this.b.invoke(Character.valueOf(c));
        }
    }

    public static final boolean all(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int i = 0; i < charSequence.length(); i++) {
            if (!gm6Var.invoke(Character.valueOf(charSequence.charAt(i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final boolean any(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return !(charSequence.length() == 0);
    }

    @dza
    public static final Iterable<Character> asIterable(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return ((charSequence instanceof String) && charSequence.length() == 0) ? t82.emptyList() : new a(charSequence);
    }

    @dza
    public static final yfe<Character> asSequence(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return ((charSequence instanceof String) && charSequence.length() == 0) ? kge.emptySequence() : new b(charSequence);
    }

    @dza
    public static final <K, V> Map<K, V> associate(@dza CharSequence charSequence, @dza gm6<? super Character, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(charSequence.length()), 16));
        for (int i = 0; i < charSequence.length(); i++) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(Character.valueOf(charSequence.charAt(i)));
            linkedHashMap.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return linkedHashMap;
    }

    @dza
    public static final <K> Map<K, Character> associateBy(@dza CharSequence charSequence, @dza gm6<? super Character, ? extends K> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(charSequence.length()), 16));
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            linkedHashMap.put(gm6Var.invoke(Character.valueOf(cCharAt)), Character.valueOf(cCharAt));
        }
        return linkedHashMap;
    }

    @dza
    public static final <K, M extends Map<? super K, ? super Character>> M associateByTo(@dza CharSequence charSequence, @dza M m, @dza gm6<? super Character, ? extends K> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            m.put(gm6Var.invoke(Character.valueOf(cCharAt)), Character.valueOf(cCharAt));
        }
        return m;
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M associateTo(@dza CharSequence charSequence, @dza M m, @dza gm6<? super Character, ? extends zvb<? extends K, ? extends V>> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (int i = 0; i < charSequence.length(); i++) {
            zvb<? extends K, ? extends V> zvbVarInvoke = gm6Var.invoke(Character.valueOf(charSequence.charAt(i)));
            m.put(zvbVarInvoke.getFirst(), zvbVarInvoke.getSecond());
        }
        return m;
    }

    @dza
    @nxe(version = "1.3")
    public static final <V> Map<Character, V> associateWith(@dza CharSequence charSequence, @dza gm6<? super Character, ? extends V> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(y6d.coerceAtMost(charSequence.length(), 128)), 16));
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            linkedHashMap.put(Character.valueOf(cCharAt), gm6Var.invoke(Character.valueOf(cCharAt)));
        }
        return linkedHashMap;
    }

    @dza
    @nxe(version = "1.3")
    public static final <V, M extends Map<? super Character, ? super V>> M associateWithTo(@dza CharSequence charSequence, @dza M m, @dza gm6<? super Character, ? extends V> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "valueSelector");
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            m.put(Character.valueOf(cCharAt), gm6Var.invoke(Character.valueOf(cCharAt)));
        }
        return m;
    }

    @dza
    @nxe(version = "1.2")
    public static List<String> chunked(@dza CharSequence charSequence, int i) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return windowed(charSequence, i, i, true);
    }

    @dza
    @nxe(version = "1.2")
    public static final yfe<String> chunkedSequence(@dza CharSequence charSequence, int i) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return chunkedSequence(charSequence, i, new gm6() { // from class: dmf
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return gmf.chunkedSequence$lambda$22$StringsKt___StringsKt((CharSequence) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String chunkedSequence$lambda$22$StringsKt___StringsKt(CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "it");
        return charSequence.toString();
    }

    @bq7
    private static final int count(CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return charSequence.length();
    }

    @dza
    public static final CharSequence drop(@dza CharSequence charSequence, int i) {
        t08.checkNotNullParameter(charSequence, "<this>");
        if (i >= 0) {
            return charSequence.subSequence(y6d.coerceAtMost(i, charSequence.length()), charSequence.length());
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @dza
    public static final CharSequence dropLast(@dza CharSequence charSequence, int i) {
        t08.checkNotNullParameter(charSequence, "<this>");
        if (i >= 0) {
            return take(charSequence, y6d.coerceAtLeast(charSequence.length() - i, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @dza
    public static final CharSequence dropLastWhile(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = zlf.getLastIndex(charSequence); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(Character.valueOf(charSequence.charAt(lastIndex))).booleanValue()) {
                return charSequence.subSequence(0, lastIndex + 1);
            }
        }
        return "";
    }

    @dza
    public static final CharSequence dropWhile(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!gm6Var.invoke(Character.valueOf(charSequence.charAt(i))).booleanValue()) {
                return charSequence.subSequence(i, charSequence.length());
            }
        }
        return "";
    }

    @bq7
    private static final char elementAtOrElse(CharSequence charSequence, int i, gm6<? super Integer, Character> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i < 0 || i >= charSequence.length()) ? gm6Var.invoke(Integer.valueOf(i)).charValue() : charSequence.charAt(i);
    }

    @bq7
    private static final Character elementAtOrNull(CharSequence charSequence, int i) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return getOrNull(charSequence, i);
    }

    @dza
    public static final CharSequence filter(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) throws IOException {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        StringBuilder sb = new StringBuilder();
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = charSequence.charAt(i);
            if (gm6Var.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                sb.append(cCharAt);
            }
        }
        return sb;
    }

    @dza
    public static final CharSequence filterIndexed(@dza CharSequence charSequence, @dza wm6<? super Integer, ? super Character, Boolean> wm6Var) throws IOException {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(wm6Var, "predicate");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            char cCharAt = charSequence.charAt(i);
            int i3 = i2 + 1;
            if (wm6Var.invoke(Integer.valueOf(i2), Character.valueOf(cCharAt)).booleanValue()) {
                sb.append(cCharAt);
            }
            i++;
            i2 = i3;
        }
        return sb;
    }

    @dza
    public static final <C extends Appendable> C filterIndexedTo(@dza CharSequence charSequence, @dza C c2, @dza wm6<? super Integer, ? super Character, Boolean> wm6Var) throws IOException {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "predicate");
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            char cCharAt = charSequence.charAt(i);
            int i3 = i2 + 1;
            if (wm6Var.invoke(Integer.valueOf(i2), Character.valueOf(cCharAt)).booleanValue()) {
                c2.append(cCharAt);
            }
            i++;
            i2 = i3;
        }
        return c2;
    }

    @dza
    public static final CharSequence filterNot(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) throws IOException {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (!gm6Var.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                sb.append(cCharAt);
            }
        }
        return sb;
    }

    @dza
    public static final <C extends Appendable> C filterNotTo(@dza CharSequence charSequence, @dza C c2, @dza gm6<? super Character, Boolean> gm6Var) throws IOException {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (!gm6Var.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                c2.append(cCharAt);
            }
        }
        return c2;
    }

    @dza
    public static final <C extends Appendable> C filterTo(@dza CharSequence charSequence, @dza C c2, @dza gm6<? super Character, Boolean> gm6Var) throws IOException {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = charSequence.charAt(i);
            if (gm6Var.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                c2.append(cCharAt);
            }
        }
        return c2;
    }

    @bq7
    private static final Character find(CharSequence charSequence, gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (gm6Var.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                return Character.valueOf(cCharAt);
            }
        }
        return null;
    }

    @bq7
    private static final Character findLast(CharSequence charSequence, gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = charSequence.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                char cCharAt = charSequence.charAt(length);
                if (gm6Var.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                    return Character.valueOf(cCharAt);
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return null;
    }

    public static final char first(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(0);
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:11:0x0026  */
    @bq7
    @nxe(version = "1.5")
    private static final <R> R firstNotNullOf(CharSequence charSequence, gm6<? super Character, ? extends R> gm6Var) {
        R rInvoke;
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        for (int i = 0; i < charSequence.length(); i++) {
            rInvoke = gm6Var.invoke(Character.valueOf(charSequence.charAt(i)));
            if (rInvoke != null) {
                if (rInvoke != null) {
                    return rInvoke;
                }
                throw new NoSuchElementException("No element of the char sequence was transformed to a non-null value.");
            }
        }
        rInvoke = null;
        if (rInvoke != null) {
            return rInvoke;
        }
        throw new NoSuchElementException("No element of the char sequence was transformed to a non-null value.");
    }

    @bq7
    @nxe(version = "1.5")
    private static final <R> R firstNotNullOfOrNull(CharSequence charSequence, gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        for (int i = 0; i < charSequence.length(); i++) {
            R rInvoke = gm6Var.invoke(Character.valueOf(charSequence.charAt(i)));
            if (rInvoke != null) {
                return rInvoke;
            }
        }
        return null;
    }

    @k1b
    public static final Character firstOrNull(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(0));
    }

    @dza
    public static final <R> List<R> flatMap(@dza CharSequence charSequence, @dza gm6<? super Character, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < charSequence.length(); i++) {
            y82.addAll(arrayList, gm6Var.invoke(Character.valueOf(charSequence.charAt(i))));
        }
        return arrayList;
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterable")
    @nxe(version = "1.4")
    private static final <R> List<R> flatMapIndexedIterable(CharSequence charSequence, wm6<? super Integer, ? super Character, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            y82.addAll(arrayList, wm6Var.invoke(Integer.valueOf(i2), Character.valueOf(charSequence.charAt(i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    @ysb
    @bq7
    @fb8(name = "flatMapIndexedIterableTo")
    @nxe(version = "1.4")
    private static final <R, C extends Collection<? super R>> C flatMapIndexedIterableTo(CharSequence charSequence, C c2, wm6<? super Integer, ? super Character, ? extends Iterable<? extends R>> wm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            y82.addAll(c2, wm6Var.invoke(Integer.valueOf(i2), Character.valueOf(charSequence.charAt(i))));
            i++;
            i2++;
        }
        return c2;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C flatMapTo(@dza CharSequence charSequence, @dza C c2, @dza gm6<? super Character, ? extends Iterable<? extends R>> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (int i = 0; i < charSequence.length(); i++) {
            y82.addAll(c2, gm6Var.invoke(Character.valueOf(charSequence.charAt(i))));
        }
        return c2;
    }

    public static final <R> R fold(@dza CharSequence charSequence, R r, @dza wm6<? super R, ? super Character, ? extends R> wm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (int i = 0; i < charSequence.length(); i++) {
            r = wm6Var.invoke(r, Character.valueOf(charSequence.charAt(i)));
        }
        return r;
    }

    public static final <R> R foldIndexed(@dza CharSequence charSequence, R r, @dza an6<? super Integer, ? super R, ? super Character, ? extends R> an6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            r = an6Var.invoke(Integer.valueOf(i2), r, Character.valueOf(charSequence.charAt(i)));
            i++;
            i2++;
        }
        return r;
    }

    public static final <R> R foldRight(@dza CharSequence charSequence, R r, @dza wm6<? super Character, ? super R, ? extends R> wm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        for (int lastIndex = zlf.getLastIndex(charSequence); lastIndex >= 0; lastIndex--) {
            r = wm6Var.invoke(Character.valueOf(charSequence.charAt(lastIndex)), r);
        }
        return r;
    }

    public static final <R> R foldRightIndexed(@dza CharSequence charSequence, R r, @dza an6<? super Integer, ? super Character, ? super R, ? extends R> an6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        for (int lastIndex = zlf.getLastIndex(charSequence); lastIndex >= 0; lastIndex--) {
            r = an6Var.invoke(Integer.valueOf(lastIndex), Character.valueOf(charSequence.charAt(lastIndex)), r);
        }
        return r;
    }

    public static final void forEach(@dza CharSequence charSequence, @dza gm6<? super Character, u1h> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        for (int i = 0; i < charSequence.length(); i++) {
            gm6Var.invoke(Character.valueOf(charSequence.charAt(i)));
        }
    }

    public static final void forEachIndexed(@dza CharSequence charSequence, @dza wm6<? super Integer, ? super Character, u1h> wm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            wm6Var.invoke(Integer.valueOf(i2), Character.valueOf(charSequence.charAt(i)));
            i++;
            i2++;
        }
    }

    @bq7
    private static final char getOrElse(CharSequence charSequence, int i, gm6<? super Integer, Character> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "defaultValue");
        return (i < 0 || i >= charSequence.length()) ? gm6Var.invoke(Integer.valueOf(i)).charValue() : charSequence.charAt(i);
    }

    @k1b
    public static final Character getOrNull(@dza CharSequence charSequence, int i) {
        t08.checkNotNullParameter(charSequence, "<this>");
        if (i < 0 || i >= charSequence.length()) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(i));
    }

    @dza
    public static final <K> Map<K, List<Character>> groupBy(@dza CharSequence charSequence, @dza gm6<? super Character, ? extends K> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            K kInvoke = gm6Var.invoke(Character.valueOf(cCharAt));
            Object arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Character.valueOf(cCharAt));
        }
        return linkedHashMap;
    }

    @dza
    public static final <K, M extends Map<? super K, List<Character>>> M groupByTo(@dza CharSequence charSequence, @dza M m, @dza gm6<? super Character, ? extends K> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            K kInvoke = gm6Var.invoke(Character.valueOf(cCharAt));
            Object arrayList = m.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(Character.valueOf(cCharAt));
        }
        return m;
    }

    @dza
    @nxe(version = "1.1")
    public static final <K> jz6<Character, K> groupingBy(@dza CharSequence charSequence, @dza gm6<? super Character, ? extends K> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        return new c(charSequence, gm6Var);
    }

    public static final int indexOfFirst(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (gm6Var.invoke(Character.valueOf(charSequence.charAt(i))).booleanValue()) {
                return i;
            }
        }
        return -1;
    }

    public static final int indexOfLast(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = charSequence.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (gm6Var.invoke(Character.valueOf(charSequence.charAt(length))).booleanValue()) {
                    return length;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return -1;
    }

    public static char last(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        if (charSequence.length() != 0) {
            return charSequence.charAt(zlf.getLastIndex(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    @k1b
    public static final Character lastOrNull(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(charSequence.length() - 1));
    }

    @dza
    public static final <R> List<R> map(@dza CharSequence charSequence, @dza gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList(charSequence.length());
        for (int i = 0; i < charSequence.length(); i++) {
            arrayList.add(gm6Var.invoke(Character.valueOf(charSequence.charAt(i))));
        }
        return arrayList;
    }

    @dza
    public static final <R> List<R> mapIndexed(@dza CharSequence charSequence, @dza wm6<? super Integer, ? super Character, ? extends R> wm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList(charSequence.length());
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            arrayList.add(wm6Var.invoke(Integer.valueOf(i2), Character.valueOf(charSequence.charAt(i))));
            i++;
            i2++;
        }
        return arrayList;
    }

    @dza
    public static final <R> List<R> mapIndexedNotNull(@dza CharSequence charSequence, @dza wm6<? super Integer, ? super Character, ? extends R> wm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            int i3 = i2 + 1;
            R rInvoke = wm6Var.invoke(Integer.valueOf(i2), Character.valueOf(charSequence.charAt(i)));
            if (rInvoke != null) {
                arrayList.add(rInvoke);
            }
            i++;
            i2 = i3;
        }
        return arrayList;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C mapIndexedNotNullTo(@dza CharSequence charSequence, @dza C c2, @dza wm6<? super Integer, ? super Character, ? extends R> wm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            int i3 = i2 + 1;
            R rInvoke = wm6Var.invoke(Integer.valueOf(i2), Character.valueOf(charSequence.charAt(i)));
            if (rInvoke != null) {
                c2.add(rInvoke);
            }
            i++;
            i2 = i3;
        }
        return c2;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C mapIndexedTo(@dza CharSequence charSequence, @dza C c2, @dza wm6<? super Integer, ? super Character, ? extends R> wm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(wm6Var, "transform");
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            c2.add(wm6Var.invoke(Integer.valueOf(i2), Character.valueOf(charSequence.charAt(i))));
            i++;
            i2++;
        }
        return c2;
    }

    @dza
    public static final <R> List<R> mapNotNull(@dza CharSequence charSequence, @dza gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < charSequence.length(); i++) {
            R rInvoke = gm6Var.invoke(Character.valueOf(charSequence.charAt(i)));
            if (rInvoke != null) {
                arrayList.add(rInvoke);
            }
        }
        return arrayList;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C mapNotNullTo(@dza CharSequence charSequence, @dza C c2, @dza gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (int i = 0; i < charSequence.length(); i++) {
            R rInvoke = gm6Var.invoke(Character.valueOf(charSequence.charAt(i)));
            if (rInvoke != null) {
                c2.add(rInvoke);
            }
        }
        return c2;
    }

    @dza
    public static final <R, C extends Collection<? super R>> C mapTo(@dza CharSequence charSequence, @dza C c2, @dza gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "transform");
        for (int i = 0; i < charSequence.length(); i++) {
            c2.add(gm6Var.invoke(Character.valueOf(charSequence.charAt(i))));
        }
        return c2;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <R extends Comparable<? super R>> Character maxByOrNull(@dza CharSequence charSequence, @dza gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = zlf.getLastIndex(charSequence);
        if (lastIndex == 0) {
            return Character.valueOf(cCharAt);
        }
        R rInvoke = gm6Var.invoke(Character.valueOf(cCharAt));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                R rInvoke2 = gm6Var.invoke(Character.valueOf(cCharAt2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    cCharAt = cCharAt2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @fb8(name = "maxByOrThrow")
    @nxe(version = "1.7")
    public static final <R extends Comparable<? super R>> char maxByOrThrow(@dza CharSequence charSequence, @dza gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = zlf.getLastIndex(charSequence);
        if (lastIndex == 0) {
            return cCharAt;
        }
        R rInvoke = gm6Var.invoke(Character.valueOf(cCharAt));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                R rInvoke2 = gm6Var.invoke(Character.valueOf(cCharAt2));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    cCharAt = cCharAt2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return cCharAt;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final double maxOf(CharSequence charSequence, gm6<? super Character, Double> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = gm6Var.invoke(Character.valueOf(charSequence.charAt(0))).doubleValue();
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(Character.valueOf(charSequence.charAt(i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final Double m1980maxOfOrNull(CharSequence charSequence, gm6<? super Character, Double> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(Character.valueOf(charSequence.charAt(0))).doubleValue();
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.max(dDoubleValue, gm6Var.invoke(Character.valueOf(charSequence.charAt(i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R maxOfWith(CharSequence charSequence, Comparator<? super R> comparator, gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = gm6Var.invoke(Character.valueOf(charSequence.charAt(0)));
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Character.valueOf(charSequence.charAt(i)));
                if (comparator.compare(rInvoke, rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R maxOfWithOrNull(CharSequence charSequence, Comparator<? super R> comparator, gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Character.valueOf(charSequence.charAt(0)));
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Character.valueOf(charSequence.charAt(i)));
                if (comparator.compare(rInvoke, rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Character maxOrNull(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                if (t08.compare((int) cCharAt, (int) cCharAt2) < 0) {
                    cCharAt = cCharAt2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @fb8(name = "maxOrThrow")
    @nxe(version = "1.7")
    public static final char maxOrThrow(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                if (t08.compare((int) cCharAt, (int) cCharAt2) < 0) {
                    cCharAt = cCharAt2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return cCharAt;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Character maxWithOrNull(@dza CharSequence charSequence, @dza Comparator<? super Character> comparator) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                if (comparator.compare(Character.valueOf(cCharAt), Character.valueOf(cCharAt2)) < 0) {
                    cCharAt = cCharAt2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @fb8(name = "maxWithOrThrow")
    @nxe(version = "1.7")
    public static final char maxWithOrThrow(@dza CharSequence charSequence, @dza Comparator<? super Character> comparator) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                if (comparator.compare(Character.valueOf(cCharAt), Character.valueOf(cCharAt2)) < 0) {
                    cCharAt = cCharAt2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return cCharAt;
    }

    @nxe(version = "1.4")
    @k1b
    public static final <R extends Comparable<? super R>> Character minByOrNull(@dza CharSequence charSequence, @dza gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = zlf.getLastIndex(charSequence);
        if (lastIndex == 0) {
            return Character.valueOf(cCharAt);
        }
        R rInvoke = gm6Var.invoke(Character.valueOf(cCharAt));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                R rInvoke2 = gm6Var.invoke(Character.valueOf(cCharAt2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    cCharAt = cCharAt2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @fb8(name = "minByOrThrow")
    @nxe(version = "1.7")
    public static final <R extends Comparable<? super R>> char minByOrThrow(@dza CharSequence charSequence, @dza gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = zlf.getLastIndex(charSequence);
        if (lastIndex == 0) {
            return cCharAt;
        }
        R rInvoke = gm6Var.invoke(Character.valueOf(cCharAt));
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                R rInvoke2 = gm6Var.invoke(Character.valueOf(cCharAt2));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    cCharAt = cCharAt2;
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return cCharAt;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final double minOf(CharSequence charSequence, gm6<? super Character, Double> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        double dDoubleValue = gm6Var.invoke(Character.valueOf(charSequence.charAt(0))).doubleValue();
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(Character.valueOf(charSequence.charAt(i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final Double m1984minOfOrNull(CharSequence charSequence, gm6<? super Character, Double> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        double dDoubleValue = gm6Var.invoke(Character.valueOf(charSequence.charAt(0))).doubleValue();
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                dDoubleValue = Math.min(dDoubleValue, gm6Var.invoke(Character.valueOf(charSequence.charAt(i))).doubleValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Double.valueOf(dDoubleValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R minOfWith(CharSequence charSequence, Comparator<? super R> comparator, gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        R rInvoke = gm6Var.invoke(Character.valueOf(charSequence.charAt(0)));
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Character.valueOf(charSequence.charAt(i)));
                if (comparator.compare(rInvoke, rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R> R minOfWithOrNull(CharSequence charSequence, Comparator<? super R> comparator, gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Character.valueOf(charSequence.charAt(0)));
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Character.valueOf(charSequence.charAt(i)));
                if (comparator.compare(rInvoke, rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Character minOrNull(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                if (t08.compare((int) cCharAt, (int) cCharAt2) > 0) {
                    cCharAt = cCharAt2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @fb8(name = "minOrThrow")
    @nxe(version = "1.7")
    public static final char minOrThrow(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                if (t08.compare((int) cCharAt, (int) cCharAt2) > 0) {
                    cCharAt = cCharAt2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return cCharAt;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Character minWithOrNull(@dza CharSequence charSequence, @dza Comparator<? super Character> comparator) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                if (comparator.compare(Character.valueOf(cCharAt), Character.valueOf(cCharAt2)) > 0) {
                    cCharAt = cCharAt2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @fb8(name = "minWithOrThrow")
    @nxe(version = "1.7")
    public static final char minWithOrThrow(@dza CharSequence charSequence, @dza Comparator<? super Character> comparator) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (charSequence.length() == 0) {
            throw new NoSuchElementException();
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                char cCharAt2 = charSequence.charAt(i);
                if (comparator.compare(Character.valueOf(cCharAt), Character.valueOf(cCharAt2)) > 0) {
                    cCharAt = cCharAt2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return cCharAt;
    }

    public static final boolean none(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return charSequence.length() == 0;
    }

    @dza
    @nxe(version = "1.1")
    public static final <S extends CharSequence> S onEach(@dza S s, @dza gm6<? super Character, u1h> gm6Var) {
        t08.checkNotNullParameter(s, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        for (int i = 0; i < s.length(); i++) {
            gm6Var.invoke(Character.valueOf(s.charAt(i)));
        }
        return s;
    }

    @dza
    @nxe(version = "1.4")
    public static final <S extends CharSequence> S onEachIndexed(@dza S s, @dza wm6<? super Integer, ? super Character, u1h> wm6Var) {
        t08.checkNotNullParameter(s, "<this>");
        t08.checkNotNullParameter(wm6Var, "action");
        int i = 0;
        int i2 = 0;
        while (i < s.length()) {
            wm6Var.invoke(Integer.valueOf(i2), Character.valueOf(s.charAt(i)));
            i++;
            i2++;
        }
        return s;
    }

    @dza
    public static final zvb<CharSequence, CharSequence> partition(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (gm6Var.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                sb.append(cCharAt);
            } else {
                sb2.append(cCharAt);
            }
        }
        return new zvb<>(sb, sb2);
    }

    @bq7
    @nxe(version = "1.3")
    private static final char random(CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return random(charSequence, j6d.a);
    }

    @bq7
    @nxe(version = "1.4")
    private static final Character randomOrNull(CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return randomOrNull(charSequence, j6d.a);
    }

    public static final char reduce(@dza CharSequence charSequence, @dza wm6<? super Character, ? super Character, Character> wm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (charSequence.length() == 0) {
            throw new UnsupportedOperationException("Empty char sequence can't be reduced.");
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                cCharAt = wm6Var.invoke(Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i))).charValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return cCharAt;
    }

    public static final char reduceIndexed(@dza CharSequence charSequence, @dza an6<? super Integer, ? super Character, ? super Character, Character> an6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (charSequence.length() == 0) {
            throw new UnsupportedOperationException("Empty char sequence can't be reduced.");
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                cCharAt = an6Var.invoke(Integer.valueOf(i), Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i))).charValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return cCharAt;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Character reduceIndexedOrNull(@dza CharSequence charSequence, @dza an6<? super Integer, ? super Character, ? super Character, Character> an6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                cCharAt = an6Var.invoke(Integer.valueOf(i), Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i))).charValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Character reduceOrNull(@dza CharSequence charSequence, @dza wm6<? super Character, ? super Character, Character> wm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (charSequence.length() == 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(0);
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                cCharAt = wm6Var.invoke(Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i))).charValue();
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Character.valueOf(cCharAt);
    }

    public static final char reduceRight(@dza CharSequence charSequence, @dza wm6<? super Character, ? super Character, Character> wm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = zlf.getLastIndex(charSequence);
        if (lastIndex < 0) {
            throw new UnsupportedOperationException("Empty char sequence can't be reduced.");
        }
        char cCharAt = charSequence.charAt(lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            cCharAt = wm6Var.invoke(Character.valueOf(charSequence.charAt(i)), Character.valueOf(cCharAt)).charValue();
        }
        return cCharAt;
    }

    public static final char reduceRightIndexed(@dza CharSequence charSequence, @dza an6<? super Integer, ? super Character, ? super Character, Character> an6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = zlf.getLastIndex(charSequence);
        if (lastIndex < 0) {
            throw new UnsupportedOperationException("Empty char sequence can't be reduced.");
        }
        char cCharAt = charSequence.charAt(lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            cCharAt = an6Var.invoke(Integer.valueOf(i), Character.valueOf(charSequence.charAt(i)), Character.valueOf(cCharAt)).charValue();
        }
        return cCharAt;
    }

    @nxe(version = "1.4")
    @k1b
    public static final Character reduceRightIndexedOrNull(@dza CharSequence charSequence, @dza an6<? super Integer, ? super Character, ? super Character, Character> an6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        int lastIndex = zlf.getLastIndex(charSequence);
        if (lastIndex < 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            cCharAt = an6Var.invoke(Integer.valueOf(i), Character.valueOf(charSequence.charAt(i)), Character.valueOf(cCharAt)).charValue();
        }
        return Character.valueOf(cCharAt);
    }

    @nxe(version = "1.4")
    @k1b
    public static final Character reduceRightOrNull(@dza CharSequence charSequence, @dza wm6<? super Character, ? super Character, Character> wm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        int lastIndex = zlf.getLastIndex(charSequence);
        if (lastIndex < 0) {
            return null;
        }
        char cCharAt = charSequence.charAt(lastIndex);
        for (int i = lastIndex - 1; i >= 0; i--) {
            cCharAt = wm6Var.invoke(Character.valueOf(charSequence.charAt(i)), Character.valueOf(cCharAt)).charValue();
        }
        return Character.valueOf(cCharAt);
    }

    @dza
    public static final CharSequence reversed(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return new StringBuilder(charSequence).reverse();
    }

    @dza
    @nxe(version = "1.4")
    public static final <R> List<R> runningFold(@dza CharSequence charSequence, R r, @dza wm6<? super R, ? super Character, ? extends R> wm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (charSequence.length() == 0) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(charSequence.length() + 1);
        arrayList.add(r);
        for (int i = 0; i < charSequence.length(); i++) {
            r = wm6Var.invoke(r, Character.valueOf(charSequence.charAt(i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @dza
    @nxe(version = "1.4")
    public static final <R> List<R> runningFoldIndexed(@dza CharSequence charSequence, R r, @dza an6<? super Integer, ? super R, ? super Character, ? extends R> an6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (charSequence.length() == 0) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(charSequence.length() + 1);
        arrayList.add(r);
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            r = an6Var.invoke(Integer.valueOf(i), r, Character.valueOf(charSequence.charAt(i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @dza
    @nxe(version = "1.4")
    public static final List<Character> runningReduce(@dza CharSequence charSequence, @dza wm6<? super Character, ? super Character, Character> wm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (charSequence.length() == 0) {
            return t82.emptyList();
        }
        char cCharAt = charSequence.charAt(0);
        ArrayList arrayList = new ArrayList(charSequence.length());
        arrayList.add(Character.valueOf(cCharAt));
        int length = charSequence.length();
        int i = 1;
        while (i < length) {
            Character chInvoke = wm6Var.invoke(Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i)));
            char cCharValue = chInvoke.charValue();
            arrayList.add(chInvoke);
            i++;
            cCharAt = cCharValue;
        }
        return arrayList;
    }

    @dza
    @nxe(version = "1.4")
    public static final List<Character> runningReduceIndexed(@dza CharSequence charSequence, @dza an6<? super Integer, ? super Character, ? super Character, Character> an6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (charSequence.length() == 0) {
            return t82.emptyList();
        }
        char cCharAt = charSequence.charAt(0);
        ArrayList arrayList = new ArrayList(charSequence.length());
        arrayList.add(Character.valueOf(cCharAt));
        int length = charSequence.length();
        int i = 1;
        while (i < length) {
            Character chInvoke = an6Var.invoke(Integer.valueOf(i), Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i)));
            char cCharValue = chInvoke.charValue();
            arrayList.add(chInvoke);
            i++;
            cCharAt = cCharValue;
        }
        return arrayList;
    }

    @dza
    @nxe(version = "1.4")
    public static final <R> List<R> scan(@dza CharSequence charSequence, R r, @dza wm6<? super R, ? super Character, ? extends R> wm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(wm6Var, "operation");
        if (charSequence.length() == 0) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(charSequence.length() + 1);
        arrayList.add(r);
        for (int i = 0; i < charSequence.length(); i++) {
            r = wm6Var.invoke(r, Character.valueOf(charSequence.charAt(i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    @dza
    @nxe(version = "1.4")
    public static final <R> List<R> scanIndexed(@dza CharSequence charSequence, R r, @dza an6<? super Integer, ? super R, ? super Character, ? extends R> an6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(an6Var, "operation");
        if (charSequence.length() == 0) {
            return s82.listOf(r);
        }
        ArrayList arrayList = new ArrayList(charSequence.length() + 1);
        arrayList.add(r);
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            r = an6Var.invoke(Integer.valueOf(i), r, Character.valueOf(charSequence.charAt(i)));
            arrayList.add(r);
        }
        return arrayList;
    }

    public static char single(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        int length = charSequence.length();
        if (length == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (length == 1) {
            return charSequence.charAt(0);
        }
        throw new IllegalArgumentException("Char sequence has more than one element.");
    }

    @k1b
    public static final Character singleOrNull(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        if (charSequence.length() == 1) {
            return Character.valueOf(charSequence.charAt(0));
        }
        return null;
    }

    @dza
    public static final CharSequence slice(@dza CharSequence charSequence, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? "" : zlf.subSequence(charSequence, lu7Var);
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final int sumBy(@dza CharSequence charSequence, @dza gm6<? super Character, Integer> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iIntValue = 0;
        for (int i = 0; i < charSequence.length(); i++) {
            iIntValue += gm6Var.invoke(Character.valueOf(charSequence.charAt(i))).intValue();
        }
        return iIntValue;
    }

    @qz3(message = "Use sumOf instead.", replaceWith = @bkd(expression = "this.sumOf(selector)", imports = {}))
    @tz3(warningSince = "1.5")
    public static final double sumByDouble(@dza CharSequence charSequence, @dza gm6<? super Character, Double> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        double dDoubleValue = 0.0d;
        for (int i = 0; i < charSequence.length(); i++) {
            dDoubleValue += gm6Var.invoke(Character.valueOf(charSequence.charAt(i))).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfDouble")
    @nxe(version = "1.4")
    private static final double sumOfDouble(CharSequence charSequence, gm6<? super Character, Double> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        double dDoubleValue = 0.0d;
        for (int i = 0; i < charSequence.length(); i++) {
            dDoubleValue += gm6Var.invoke(Character.valueOf(charSequence.charAt(i))).doubleValue();
        }
        return dDoubleValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfInt")
    @nxe(version = "1.4")
    private static final int sumOfInt(CharSequence charSequence, gm6<? super Character, Integer> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iIntValue = 0;
        for (int i = 0; i < charSequence.length(); i++) {
            iIntValue += gm6Var.invoke(Character.valueOf(charSequence.charAt(i))).intValue();
        }
        return iIntValue;
    }

    @ysb
    @bq7
    @fb8(name = "sumOfLong")
    @nxe(version = "1.4")
    private static final long sumOfLong(CharSequence charSequence, gm6<? super Character, Long> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jLongValue = 0;
        for (int i = 0; i < charSequence.length(); i++) {
            jLongValue += gm6Var.invoke(Character.valueOf(charSequence.charAt(i))).longValue();
        }
        return jLongValue;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfUInt")
    @nxe(version = "1.5")
    private static final int sumOfUInt(CharSequence charSequence, gm6<? super Character, qxg> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        int iM4029constructorimpl = qxg.m4029constructorimpl(0);
        for (int i = 0; i < charSequence.length(); i++) {
            iM4029constructorimpl = qxg.m4029constructorimpl(iM4029constructorimpl + gm6Var.invoke(Character.valueOf(charSequence.charAt(i))).m4081unboximpl());
        }
        return iM4029constructorimpl;
    }

    @ysb
    @bq7
    @noh(markerClass = {s65.class})
    @fb8(name = "sumOfULong")
    @nxe(version = "1.5")
    private static final long sumOfULong(CharSequence charSequence, gm6<? super Character, iyg> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        long jM2347constructorimpl = iyg.m2347constructorimpl(0L);
        for (int i = 0; i < charSequence.length(); i++) {
            jM2347constructorimpl = iyg.m2347constructorimpl(jM2347constructorimpl + gm6Var.invoke(Character.valueOf(charSequence.charAt(i))).m2399unboximpl());
        }
        return jM2347constructorimpl;
    }

    @dza
    public static final CharSequence take(@dza CharSequence charSequence, int i) {
        t08.checkNotNullParameter(charSequence, "<this>");
        if (i >= 0) {
            return charSequence.subSequence(0, y6d.coerceAtMost(i, charSequence.length()));
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @dza
    public static final CharSequence takeLast(@dza CharSequence charSequence, int i) {
        t08.checkNotNullParameter(charSequence, "<this>");
        if (i >= 0) {
            int length = charSequence.length();
            return charSequence.subSequence(length - y6d.coerceAtMost(i, length), length);
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @dza
    public static final CharSequence takeLastWhile(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = zlf.getLastIndex(charSequence); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(Character.valueOf(charSequence.charAt(lastIndex))).booleanValue()) {
                return charSequence.subSequence(lastIndex + 1, charSequence.length());
            }
        }
        return charSequence.subSequence(0, charSequence.length());
    }

    @dza
    public static final CharSequence takeWhile(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!gm6Var.invoke(Character.valueOf(charSequence.charAt(i))).booleanValue()) {
                return charSequence.subSequence(0, i);
            }
        }
        return charSequence.subSequence(0, charSequence.length());
    }

    @dza
    public static <C extends Collection<? super Character>> C toCollection(@dza CharSequence charSequence, @dza C c2) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(c2, FirebaseAnalytics.d.z);
        for (int i = 0; i < charSequence.length(); i++) {
            c2.add(Character.valueOf(charSequence.charAt(i)));
        }
        return c2;
    }

    @dza
    public static final HashSet<Character> toHashSet(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return (HashSet) toCollection(charSequence, new HashSet(og9.mapCapacity(y6d.coerceAtMost(charSequence.length(), 128))));
    }

    @dza
    public static final List<Character> toList(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        int length = charSequence.length();
        if (length != 0) {
            return length != 1 ? toMutableList(charSequence) : s82.listOf(Character.valueOf(charSequence.charAt(0)));
        }
        return t82.emptyList();
    }

    @dza
    public static final List<Character> toMutableList(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return (List) toCollection(charSequence, new ArrayList(charSequence.length()));
    }

    @dza
    public static final Set<Character> toSet(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        int length = charSequence.length();
        if (length != 0) {
            return length != 1 ? (Set) toCollection(charSequence, new LinkedHashSet(og9.mapCapacity(y6d.coerceAtMost(charSequence.length(), 128)))) : une.setOf(Character.valueOf(charSequence.charAt(0)));
        }
        return vne.emptySet();
    }

    @dza
    @nxe(version = "1.2")
    public static final List<String> windowed(@dza CharSequence charSequence, int i, int i2, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return windowed(charSequence, i, i2, z, new gm6() { // from class: bmf
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return gmf.windowed$lambda$23$StringsKt___StringsKt((CharSequence) obj);
            }
        });
    }

    public static /* synthetic */ List windowed$default(CharSequence charSequence, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return windowed(charSequence, i, i2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String windowed$lambda$23$StringsKt___StringsKt(CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "it");
        return charSequence.toString();
    }

    @dza
    @nxe(version = "1.2")
    public static final yfe<String> windowedSequence(@dza CharSequence charSequence, int i, int i2, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return windowedSequence(charSequence, i, i2, z, new gm6() { // from class: cmf
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return gmf.windowedSequence$lambda$24$StringsKt___StringsKt((CharSequence) obj);
            }
        });
    }

    public static /* synthetic */ yfe windowedSequence$default(CharSequence charSequence, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return windowedSequence(charSequence, i, i2, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String windowedSequence$lambda$24$StringsKt___StringsKt(CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "it");
        return charSequence.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object windowedSequence$lambda$25$StringsKt___StringsKt(int i, CharSequence charSequence, gm6 gm6Var, int i2) {
        int length = i + i2;
        if (length < 0 || length > charSequence.length()) {
            length = charSequence.length();
        }
        return gm6Var.invoke(charSequence.subSequence(i2, length));
    }

    @dza
    public static final Iterable<zn7<Character>> withIndex(@dza final CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return new ao7(new dm6() { // from class: emf
            @Override // defpackage.dm6
            public final Object invoke() {
                return zlf.iterator(charSequence);
            }
        });
    }

    @dza
    public static final <V> List<V> zip(@dza CharSequence charSequence, @dza CharSequence charSequence2, @dza wm6<? super Character, ? super Character, ? extends V> wm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(charSequence2, "other");
        t08.checkNotNullParameter(wm6Var, "transform");
        int iMin = Math.min(charSequence.length(), charSequence2.length());
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(wm6Var.invoke(Character.valueOf(charSequence.charAt(i)), Character.valueOf(charSequence2.charAt(i))));
        }
        return arrayList;
    }

    @dza
    @nxe(version = "1.2")
    public static final <R> List<R> zipWithNext(@dza CharSequence charSequence, @dza wm6<? super Character, ? super Character, ? extends R> wm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(wm6Var, "transform");
        int length = charSequence.length() - 1;
        if (length < 1) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList(length);
        int i = 0;
        while (i < length) {
            Character chValueOf = Character.valueOf(charSequence.charAt(i));
            i++;
            arrayList.add(wm6Var.invoke(chValueOf, Character.valueOf(charSequence.charAt(i))));
        }
        return arrayList;
    }

    public static final boolean any(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int i = 0; i < charSequence.length(); i++) {
            if (gm6Var.invoke(Character.valueOf(charSequence.charAt(i))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @dza
    @nxe(version = "1.2")
    public static final <R> List<R> chunked(@dza CharSequence charSequence, int i, @dza gm6<? super CharSequence, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        return windowed(charSequence, i, i, true, gm6Var);
    }

    @dza
    @nxe(version = "1.2")
    public static final <R> yfe<R> chunkedSequence(@dza CharSequence charSequence, int i, @dza gm6<? super CharSequence, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        return windowedSequence(charSequence, i, i, true, gm6Var);
    }

    public static final int count(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int i = 0;
        for (int i2 = 0; i2 < charSequence.length(); i2++) {
            if (gm6Var.invoke(Character.valueOf(charSequence.charAt(i2))).booleanValue()) {
                i++;
            }
        }
        return i;
    }

    @k1b
    public static final Character firstOrNull(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (gm6Var.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                return Character.valueOf(cCharAt);
            }
        }
        return null;
    }

    @k1b
    public static final Character lastOrNull(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = charSequence.length() - 1;
        if (length < 0) {
            return null;
        }
        while (true) {
            int i = length - 1;
            char cCharAt = charSequence.charAt(length);
            if (gm6Var.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                return Character.valueOf(cCharAt);
            }
            if (i < 0) {
                return null;
            }
            length = i;
        }
    }

    public static final boolean none(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int i = 0; i < charSequence.length(); i++) {
            if (gm6Var.invoke(Character.valueOf(charSequence.charAt(i))).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    @nxe(version = "1.3")
    public static char random(@dza CharSequence charSequence, @dza j6d j6dVar) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (charSequence.length() != 0) {
            return charSequence.charAt(j6dVar.nextInt(charSequence.length()));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    @nxe(version = "1.4")
    @k1b
    public static final Character randomOrNull(@dza CharSequence charSequence, @dza j6d j6dVar) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(j6dVar, "random");
        if (charSequence.length() == 0) {
            return null;
        }
        return Character.valueOf(charSequence.charAt(j6dVar.nextInt(charSequence.length())));
    }

    @bq7
    private static final String reversed(String str) {
        t08.checkNotNullParameter(str, "<this>");
        return reversed((CharSequence) str).toString();
    }

    @k1b
    public static final Character singleOrNull(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Character chValueOf = null;
        boolean z = false;
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (gm6Var.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                if (z) {
                    return null;
                }
                chValueOf = Character.valueOf(cCharAt);
                z = true;
            }
        }
        if (z) {
            return chValueOf;
        }
        return null;
    }

    @dza
    @nxe(version = "1.2")
    public static final <R> List<R> windowed(@dza CharSequence charSequence, int i, int i2, boolean z, @dza gm6<? super CharSequence, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        b5f.checkWindowSizeStep(i, i2);
        int length = charSequence.length();
        int i3 = 0;
        ArrayList arrayList = new ArrayList((length / i2) + (length % i2 == 0 ? 0 : 1));
        while (i3 >= 0 && i3 < length) {
            int i4 = i3 + i;
            if (i4 < 0 || i4 > length) {
                if (!z) {
                    break;
                }
                i4 = length;
            }
            arrayList.add(gm6Var.invoke(charSequence.subSequence(i3, i4)));
            i3 += i2;
        }
        return arrayList;
    }

    public static /* synthetic */ List windowed$default(CharSequence charSequence, int i, int i2, boolean z, gm6 gm6Var, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return windowed(charSequence, i, i2, z, gm6Var);
    }

    @dza
    @nxe(version = "1.2")
    public static final <R> yfe<R> windowedSequence(@dza final CharSequence charSequence, final int i, int i2, boolean z, @dza final gm6<? super CharSequence, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        b5f.checkWindowSizeStep(i, i2);
        return xge.map(d92.asSequence(y6d.step(z ? zlf.getIndices(charSequence) : y6d.until(0, (charSequence.length() - i) + 1), i2)), new gm6() { // from class: fmf
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return gmf.windowedSequence$lambda$25$StringsKt___StringsKt(i, charSequence, gm6Var, ((Integer) obj).intValue());
            }
        });
    }

    public static /* synthetic */ yfe windowedSequence$default(CharSequence charSequence, int i, int i2, boolean z, gm6 gm6Var, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        return windowedSequence(charSequence, i, i2, z, gm6Var);
    }

    @dza
    public static final <K, V, M extends Map<? super K, ? super V>> M associateByTo(@dza CharSequence charSequence, @dza M m, @dza gm6<? super Character, ? extends K> gm6Var, @dza gm6<? super Character, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            m.put(gm6Var.invoke(Character.valueOf(cCharAt)), gm6Var2.invoke(Character.valueOf(cCharAt)));
        }
        return m;
    }

    @dza
    public static String drop(@dza String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        if (i >= 0) {
            String strSubstring = str.substring(y6d.coerceAtMost(i, str.length()));
            t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @dza
    public static String dropLast(@dza String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        if (i >= 0) {
            return take(str, y6d.coerceAtLeast(str.length() - i, 0));
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @dza
    public static final String filterNot(@dza String str, @dza gm6<? super Character, Boolean> gm6Var) throws IOException {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (!gm6Var.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    @dza
    public static final String slice(@dza String str, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(lu7Var, "indices");
        return lu7Var.isEmpty() ? "" : zlf.substring(str, lu7Var);
    }

    @dza
    public static String take(@dza String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        if (i >= 0) {
            String strSubstring = str.substring(0, y6d.coerceAtMost(i, str.length()));
            t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @dza
    public static final String filterIndexed(@dza String str, @dza wm6<? super Integer, ? super Character, Boolean> wm6Var) throws IOException {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(wm6Var, "predicate");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            int i3 = i2 + 1;
            if (wm6Var.invoke(Integer.valueOf(i2), Character.valueOf(cCharAt)).booleanValue()) {
                sb.append(cCharAt);
            }
            i++;
            i2 = i3;
        }
        return sb.toString();
    }

    public static final char first(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (gm6Var.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                return cCharAt;
            }
        }
        throw new NoSuchElementException("Char sequence contains no character matching the predicate.");
    }

    public static final char last(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = charSequence.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                char cCharAt = charSequence.charAt(length);
                if (gm6Var.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                    return cCharAt;
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        throw new NoSuchElementException("Char sequence contains no character matching the predicate.");
    }

    @dza
    public static final String takeLast(@dza String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        if (i >= 0) {
            int length = str.length();
            String strSubstring = str.substring(length - y6d.coerceAtMost(i, length));
            t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        throw new IllegalArgumentException(("Requested character count " + i + " is less than zero.").toString());
    }

    @dza
    public static final List<zvb<Character, Character>> zip(@dza CharSequence charSequence, @dza CharSequence charSequence2) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(charSequence2, "other");
        int iMin = Math.min(charSequence.length(), charSequence2.length());
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(rtg.to(Character.valueOf(charSequence.charAt(i)), Character.valueOf(charSequence2.charAt(i))));
        }
        return arrayList;
    }

    @dza
    public static final <K, V> Map<K, V> associateBy(@dza CharSequence charSequence, @dza gm6<? super Character, ? extends K> gm6Var, @dza gm6<? super Character, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap(y6d.coerceAtLeast(og9.mapCapacity(charSequence.length()), 16));
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            linkedHashMap.put(gm6Var.invoke(Character.valueOf(cCharAt)), gm6Var2.invoke(Character.valueOf(cCharAt)));
        }
        return linkedHashMap;
    }

    @dza
    public static final String dropLastWhile(@dza String str, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = zlf.getLastIndex(str); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(Character.valueOf(str.charAt(lastIndex))).booleanValue()) {
                String strSubstring = str.substring(0, lastIndex + 1);
                t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        return "";
    }

    @dza
    public static final String dropWhile(@dza String str, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!gm6Var.invoke(Character.valueOf(str.charAt(i))).booleanValue()) {
                String strSubstring = str.substring(i);
                t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        return "";
    }

    @dza
    public static final String filter(@dza String str, @dza gm6<? super Character, Boolean> gm6Var) throws IOException {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (gm6Var.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    public static final char single(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        Character chValueOf = null;
        boolean z = false;
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            if (gm6Var.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                if (!z) {
                    chValueOf = Character.valueOf(cCharAt);
                    z = true;
                } else {
                    throw new IllegalArgumentException("Char sequence contains more than one matching element.");
                }
            }
        }
        if (z) {
            t08.checkNotNull(chValueOf, "null cannot be cast to non-null type kotlin.Char");
            return chValueOf.charValue();
        }
        throw new NoSuchElementException("Char sequence contains no character matching the predicate.");
    }

    @dza
    public static final CharSequence slice(@dza CharSequence charSequence, @dza Iterable<Integer> iterable) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(iterable, "indices");
        int iCollectionSizeOrDefault = u82.collectionSizeOrDefault(iterable, 10);
        if (iCollectionSizeOrDefault == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder(iCollectionSizeOrDefault);
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(charSequence.charAt(it.next().intValue()));
        }
        return sb;
    }

    @dza
    public static final String takeLastWhile(@dza String str, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        for (int lastIndex = zlf.getLastIndex(str); -1 < lastIndex; lastIndex--) {
            if (!gm6Var.invoke(Character.valueOf(str.charAt(lastIndex))).booleanValue()) {
                String strSubstring = str.substring(lastIndex + 1);
                t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        return str;
    }

    @dza
    public static final String takeWhile(@dza String str, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!gm6Var.invoke(Character.valueOf(str.charAt(i))).booleanValue()) {
                String strSubstring = str.substring(0, i);
                t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
        }
        return str;
    }

    @dza
    @nxe(version = "1.2")
    public static final List<zvb<Character, Character>> zipWithNext(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        int length = charSequence.length() - 1;
        if (length < 1) {
            return t82.emptyList();
        }
        ArrayList arrayList = new ArrayList(length);
        int i = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            i++;
            arrayList.add(rtg.to(Character.valueOf(cCharAt), Character.valueOf(charSequence.charAt(i))));
        }
        return arrayList;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final float m1978maxOf(CharSequence charSequence, gm6<? super Character, Float> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() != 0) {
            float fFloatValue = gm6Var.invoke(Character.valueOf(charSequence.charAt(0))).floatValue();
            int lastIndex = zlf.getLastIndex(charSequence);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.max(fFloatValue, gm6Var.invoke(Character.valueOf(charSequence.charAt(i))).floatValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOfOrNull, reason: collision with other method in class */
    private static final Float m1981maxOfOrNull(CharSequence charSequence, gm6<? super Character, Float> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(Character.valueOf(charSequence.charAt(0))).floatValue();
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.max(fFloatValue, gm6Var.invoke(Character.valueOf(charSequence.charAt(i))).floatValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final float m1982minOf(CharSequence charSequence, gm6<? super Character, Float> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() != 0) {
            float fFloatValue = gm6Var.invoke(Character.valueOf(charSequence.charAt(0))).floatValue();
            int lastIndex = zlf.getLastIndex(charSequence);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    fFloatValue = Math.min(fFloatValue, gm6Var.invoke(Character.valueOf(charSequence.charAt(i))).floatValue());
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return fFloatValue;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOfOrNull, reason: collision with other method in class */
    private static final Float m1985minOfOrNull(CharSequence charSequence, gm6<? super Character, Float> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        float fFloatValue = gm6Var.invoke(Character.valueOf(charSequence.charAt(0))).floatValue();
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                fFloatValue = Math.min(fFloatValue, gm6Var.invoke(Character.valueOf(charSequence.charAt(i))).floatValue());
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return Float.valueOf(fFloatValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public static final <K, V, M extends Map<? super K, List<V>>> M groupByTo(@dza CharSequence charSequence, @dza M m, @dza gm6<? super Character, ? extends K> gm6Var, @dza gm6<? super Character, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(m, FirebaseAnalytics.d.z);
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            K kInvoke = gm6Var.invoke(Character.valueOf(cCharAt));
            Object arrayList = m.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList();
                m.put(kInvoke, arrayList);
            }
            ((List) arrayList).add(gm6Var2.invoke(Character.valueOf(cCharAt)));
        }
        return m;
    }

    @dza
    public static final zvb<String, String> partition(@dza String str, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (gm6Var.invoke(Character.valueOf(cCharAt)).booleanValue()) {
                sb.append(cCharAt);
            } else {
                sb2.append(cCharAt);
            }
        }
        return new zvb<>(sb.toString(), sb2.toString());
    }

    @dza
    public static final <K, V> Map<K, List<V>> groupBy(@dza CharSequence charSequence, @dza gm6<? super Character, ? extends K> gm6Var, @dza gm6<? super Character, ? extends V> gm6Var2) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "keySelector");
        t08.checkNotNullParameter(gm6Var2, "valueTransform");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            K kInvoke = gm6Var.invoke(Character.valueOf(cCharAt));
            List<V> arrayList = linkedHashMap.get(kInvoke);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                linkedHashMap.put(kInvoke, arrayList);
            }
            arrayList.add(gm6Var2.invoke(Character.valueOf(cCharAt)));
        }
        return linkedHashMap;
    }

    @bq7
    private static final String slice(String str, Iterable<Integer> iterable) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(iterable, "indices");
        return slice((CharSequence) str, iterable).toString();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: maxOf, reason: collision with other method in class */
    private static final <R extends Comparable<? super R>> R m1979maxOf(CharSequence charSequence, gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() != 0) {
            R rInvoke = gm6Var.invoke(Character.valueOf(charSequence.charAt(0)));
            int lastIndex = zlf.getLastIndex(charSequence);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Character.valueOf(charSequence.charAt(i)));
                    if (rInvoke.compareTo(rInvoke2) < 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R extends Comparable<? super R>> R maxOfOrNull(CharSequence charSequence, gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Character.valueOf(charSequence.charAt(0)));
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Character.valueOf(charSequence.charAt(i)));
                if (rInvoke.compareTo(rInvoke2) < 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    /* JADX INFO: renamed from: minOf, reason: collision with other method in class */
    private static final <R extends Comparable<? super R>> R m1983minOf(CharSequence charSequence, gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() != 0) {
            R rInvoke = gm6Var.invoke(Character.valueOf(charSequence.charAt(0)));
            int lastIndex = zlf.getLastIndex(charSequence);
            int i = 1;
            if (1 <= lastIndex) {
                while (true) {
                    R rInvoke2 = gm6Var.invoke(Character.valueOf(charSequence.charAt(i)));
                    if (rInvoke.compareTo(rInvoke2) > 0) {
                        rInvoke = rInvoke2;
                    }
                    if (i == lastIndex) {
                        break;
                    }
                    i++;
                }
            }
            return rInvoke;
        }
        throw new NoSuchElementException();
    }

    @ysb
    @bq7
    @nxe(version = "1.4")
    private static final <R extends Comparable<? super R>> R minOfOrNull(CharSequence charSequence, gm6<? super Character, ? extends R> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "selector");
        if (charSequence.length() == 0) {
            return null;
        }
        R rInvoke = gm6Var.invoke(Character.valueOf(charSequence.charAt(0)));
        int lastIndex = zlf.getLastIndex(charSequence);
        int i = 1;
        if (1 <= lastIndex) {
            while (true) {
                R rInvoke2 = gm6Var.invoke(Character.valueOf(charSequence.charAt(i)));
                if (rInvoke.compareTo(rInvoke2) > 0) {
                    rInvoke = rInvoke2;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return rInvoke;
    }
}
