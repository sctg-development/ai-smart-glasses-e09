package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nStrings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1560:1\n80#1,22:1561\n114#1,5:1583\n131#1,5:1588\n80#1,22:1593\n108#1:1615\n80#1,22:1616\n114#1,5:1638\n125#1:1643\n114#1,5:1644\n131#1,5:1649\n142#1:1654\n131#1,5:1655\n80#1,22:1660\n114#1,5:1682\n131#1,5:1687\n1069#2,2:1692\n12647#3,2:1694\n12647#3,2:1696\n295#4,2:1698\n295#4,2:1700\n1557#4:1703\n1628#4,3:1704\n1557#4:1707\n1628#4,3:1708\n1#5:1702\n*S KotlinDebug\n*F\n+ 1 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n108#1:1561,22\n125#1:1583,5\n142#1:1588,5\n147#1:1593,22\n152#1:1615\n152#1:1616,22\n157#1:1638,5\n162#1:1643\n162#1:1644,5\n167#1:1649,5\n172#1:1654\n172#1:1655,5\n177#1:1660,22\n188#1:1682,5\n199#1:1687,5\n312#1:1692,2\n952#1:1694,2\n976#1:1696,2\n1015#1:1698,2\n1021#1:1700,2\n1382#1:1703\n1382#1:1704,3\n1407#1:1707\n1407#1:1708,3\n*E\n"})
public class zlf extends ulf {

    public static final class a extends st1 {
        public int a;
        public final /* synthetic */ CharSequence b;

        public a(CharSequence charSequence) {
            this.b = charSequence;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.a < this.b.length();
        }

        @Override // defpackage.st1
        public char nextChar() {
            CharSequence charSequence = this.b;
            int i = this.a;
            this.a = i + 1;
            return charSequence.charAt(i);
        }
    }

    @p9f({"SMAP\nSequences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Sequences.kt\nkotlin/sequences/SequencesKt__SequencesKt$Sequence$1\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,22:1\n1467#2:23\n*E\n"})
    public static final class b implements yfe<String> {
        public final /* synthetic */ CharSequence a;

        public b(CharSequence charSequence) {
            this.a = charSequence;
        }

        @Override // defpackage.yfe
        public Iterator<String> iterator() {
            return new au8(this.a);
        }
    }

    @dza
    public static final String commonPrefixWith(@dza CharSequence charSequence, @dza CharSequence charSequence2, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(charSequence2, "other");
        int iMin = Math.min(charSequence.length(), charSequence2.length());
        int i = 0;
        while (i < iMin && qu1.equals(charSequence.charAt(i), charSequence2.charAt(i), z)) {
            i++;
        }
        int i2 = i - 1;
        if (hasSurrogatePairAt(charSequence, i2) || hasSurrogatePairAt(charSequence2, i2)) {
            i--;
        }
        return charSequence.subSequence(0, i).toString();
    }

    public static /* synthetic */ String commonPrefixWith$default(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return commonPrefixWith(charSequence, charSequence2, z);
    }

    @dza
    public static final String commonSuffixWith(@dza CharSequence charSequence, @dza CharSequence charSequence2, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(charSequence2, "other");
        int length = charSequence.length();
        int length2 = charSequence2.length();
        int iMin = Math.min(length, length2);
        int i = 0;
        while (i < iMin && qu1.equals(charSequence.charAt((length - i) - 1), charSequence2.charAt((length2 - i) - 1), z)) {
            i++;
        }
        if (hasSurrogatePairAt(charSequence, (length - i) - 1) || hasSurrogatePairAt(charSequence2, (length2 - i) - 1)) {
            i--;
        }
        return charSequence.subSequence(length - i, length).toString();
    }

    public static /* synthetic */ String commonSuffixWith$default(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return commonSuffixWith(charSequence, charSequence2, z);
    }

    public static boolean contains(@dza CharSequence charSequence, @dza CharSequence charSequence2, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(charSequence2, "other");
        if (charSequence2 instanceof String) {
            if (indexOf$default(charSequence, (String) charSequence2, 0, z, 2, (Object) null) < 0) {
                return false;
            }
        } else if (l(charSequence, charSequence2, 0, charSequence.length(), z, false, 16, null) < 0) {
            return false;
        }
        return true;
    }

    public static /* synthetic */ boolean contains$default(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return contains(charSequence, charSequence2, z);
    }

    public static final boolean contentEqualsIgnoreCaseImpl(@k1b CharSequence charSequence, @k1b CharSequence charSequence2) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return ulf.equals((String) charSequence, (String) charSequence2, true);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!qu1.equals(charSequence.charAt(i), charSequence2.charAt(i), true)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean contentEqualsImpl(@k1b CharSequence charSequence, @k1b CharSequence charSequence2) {
        if ((charSequence instanceof String) && (charSequence2 instanceof String)) {
            return t08.areEqual(charSequence, charSequence2);
        }
        if (charSequence == charSequence2) {
            return true;
        }
        if (charSequence == null || charSequence2 == null || charSequence.length() != charSequence2.length()) {
            return false;
        }
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (charSequence.charAt(i) != charSequence2.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean endsWith(@dza CharSequence charSequence, char c, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return charSequence.length() > 0 && qu1.equals(charSequence.charAt(getLastIndex(charSequence)), c, z);
    }

    public static /* synthetic */ boolean endsWith$default(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return endsWith(charSequence, c, z);
    }

    @k1b
    public static final zvb<Integer, String> findAnyOf(@dza CharSequence charSequence, @dza Collection<String> collection, int i, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(collection, "strings");
        return findAnyOf$StringsKt__StringsKt(charSequence, collection, i, z, false);
    }

    private static final zvb<Integer, String> findAnyOf$StringsKt__StringsKt(CharSequence charSequence, Collection<String> collection, int i, boolean z, boolean z2) {
        Object next;
        String str;
        Object next2;
        String str2;
        if (!z && collection.size() == 1) {
            String str3 = (String) d92.single(collection);
            int iIndexOf$default = !z2 ? indexOf$default(charSequence, str3, i, false, 4, (Object) null) : lastIndexOf$default(charSequence, str3, i, false, 4, (Object) null);
            if (iIndexOf$default < 0) {
                return null;
            }
            return rtg.to(Integer.valueOf(iIndexOf$default), str3);
        }
        ju7 lu7Var = !z2 ? new lu7(y6d.coerceAtLeast(i, 0), charSequence.length()) : y6d.downTo(y6d.coerceAtMost(i, getLastIndex(charSequence)), 0);
        if (charSequence instanceof String) {
            int first = lu7Var.getFirst();
            int last = lu7Var.getLast();
            int step = lu7Var.getStep();
            if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
                while (true) {
                    Iterator<T> it = collection.iterator();
                    do {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                        str2 = (String) next2;
                    } while (!ulf.regionMatches(str2, 0, (String) charSequence, first, str2.length(), z));
                    String str4 = (String) next2;
                    if (str4 != null) {
                        return rtg.to(Integer.valueOf(first), str4);
                    }
                    if (first != last) {
                        first += step;
                    }
                }
            }
        } else {
            int first2 = lu7Var.getFirst();
            int last2 = lu7Var.getLast();
            int step2 = lu7Var.getStep();
            if ((step2 > 0 && first2 <= last2) || (step2 < 0 && last2 <= first2)) {
                while (true) {
                    Iterator<T> it2 = collection.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        str = (String) next;
                    } while (!regionMatchesImpl(str, 0, charSequence, first2, str.length(), z));
                    String str5 = (String) next;
                    if (str5 != null) {
                        return rtg.to(Integer.valueOf(first2), str5);
                    }
                    if (first2 != last2) {
                        first2 += step2;
                    }
                }
            }
        }
        return null;
    }

    public static /* synthetic */ zvb findAnyOf$default(CharSequence charSequence, Collection collection, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return findAnyOf(charSequence, collection, i, z);
    }

    @k1b
    public static final zvb<Integer, String> findLastAnyOf(@dza CharSequence charSequence, @dza Collection<String> collection, int i, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(collection, "strings");
        return findAnyOf$StringsKt__StringsKt(charSequence, collection, i, z, true);
    }

    public static /* synthetic */ zvb findLastAnyOf$default(CharSequence charSequence, Collection collection, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = getLastIndex(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return findLastAnyOf(charSequence, collection, i, z);
    }

    @dza
    public static final lu7 getIndices(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return new lu7(0, charSequence.length() - 1);
    }

    public static int getLastIndex(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final boolean hasSurrogatePairAt(@dza CharSequence charSequence, int i) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return i >= 0 && i <= charSequence.length() + (-2) && Character.isHighSurrogate(charSequence.charAt(i)) && Character.isLowSurrogate(charSequence.charAt(i + 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @bq7
    @nxe(version = "1.3")
    private static final <C extends CharSequence & R, R> R ifBlank(C c, dm6<? extends R> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "defaultValue");
        return isBlank(c) ? dm6Var.invoke() : c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @bq7
    @nxe(version = "1.3")
    private static final <C extends CharSequence & R, R> R ifEmpty(C c, dm6<? extends R> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "defaultValue");
        return c.length() == 0 ? dm6Var.invoke() : c;
    }

    public static final int indexOf(@dza CharSequence charSequence, char c, int i, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? indexOfAny(charSequence, new char[]{c}, i, z) : ((String) charSequence).indexOf(c, i);
    }

    private static final int indexOf$StringsKt__StringsKt(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        ju7 lu7Var = !z2 ? new lu7(y6d.coerceAtLeast(i, 0), y6d.coerceAtMost(i2, charSequence.length())) : y6d.downTo(y6d.coerceAtMost(i, getLastIndex(charSequence)), y6d.coerceAtLeast(i2, 0));
        if (!(charSequence instanceof String) || !(charSequence2 instanceof String)) {
            int first = lu7Var.getFirst();
            int last = lu7Var.getLast();
            int step = lu7Var.getStep();
            if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
                return -1;
            }
            while (!regionMatchesImpl(charSequence2, 0, charSequence, first, charSequence2.length(), z)) {
                if (first == last) {
                    return -1;
                }
                first += step;
            }
            return first;
        }
        int first2 = lu7Var.getFirst();
        int last2 = lu7Var.getLast();
        int step2 = lu7Var.getStep();
        if ((step2 <= 0 || first2 > last2) && (step2 >= 0 || last2 > first2)) {
            return -1;
        }
        while (true) {
            String str = (String) charSequence2;
            if (ulf.regionMatches(str, 0, (String) charSequence, first2, str.length(), z)) {
                return first2;
            }
            if (first2 == last2) {
                return -1;
            }
            first2 += step2;
        }
    }

    public static /* synthetic */ int indexOf$default(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return indexOf(charSequence, c, i, z);
    }

    public static final int indexOfAny(@dza CharSequence charSequence, @dza char[] cArr, int i, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(a80.single(cArr), i);
        }
        int iCoerceAtLeast = y6d.coerceAtLeast(i, 0);
        int lastIndex = getLastIndex(charSequence);
        if (iCoerceAtLeast > lastIndex) {
            return -1;
        }
        while (true) {
            char cCharAt = charSequence.charAt(iCoerceAtLeast);
            for (char c : cArr) {
                if (qu1.equals(c, cCharAt, z)) {
                    return iCoerceAtLeast;
                }
            }
            if (iCoerceAtLeast == lastIndex) {
                return -1;
            }
            iCoerceAtLeast++;
        }
    }

    public static /* synthetic */ int indexOfAny$default(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return indexOfAny(charSequence, cArr, i, z);
    }

    public static boolean isBlank(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        for (int i = 0; i < charSequence.length(); i++) {
            if (!pu1.isWhitespace(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @bq7
    private static final boolean isEmpty(CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return charSequence.length() == 0;
    }

    @bq7
    private static final boolean isNotBlank(CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return !isBlank(charSequence);
    }

    @bq7
    private static final boolean isNotEmpty(CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return charSequence.length() > 0;
    }

    @bq7
    private static final boolean isNullOrBlank(CharSequence charSequence) {
        return charSequence == null || isBlank(charSequence);
    }

    @bq7
    private static final boolean isNullOrEmpty(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    @dza
    public static final st1 iterator(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return new a(charSequence);
    }

    public static /* synthetic */ int l(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            z2 = false;
        }
        return indexOf$StringsKt__StringsKt(charSequence, charSequence2, i, i2, z, z2);
    }

    public static final int lastIndexOf(@dza CharSequence charSequence, char c, int i, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return (z || !(charSequence instanceof String)) ? lastIndexOfAny(charSequence, new char[]{c}, i, z) : ((String) charSequence).lastIndexOf(c, i);
    }

    public static /* synthetic */ int lastIndexOf$default(CharSequence charSequence, char c, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = getLastIndex(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return lastIndexOf(charSequence, c, i, z);
    }

    public static final int lastIndexOfAny(@dza CharSequence charSequence, @dza char[] cArr, int i, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(cArr, "chars");
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(a80.single(cArr), i);
        }
        for (int iCoerceAtMost = y6d.coerceAtMost(i, getLastIndex(charSequence)); -1 < iCoerceAtMost; iCoerceAtMost--) {
            char cCharAt = charSequence.charAt(iCoerceAtMost);
            for (char c : cArr) {
                if (qu1.equals(c, cCharAt, z)) {
                    return iCoerceAtMost;
                }
            }
        }
        return -1;
    }

    public static /* synthetic */ int lastIndexOfAny$default(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = getLastIndex(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return lastIndexOfAny(charSequence, cArr, i, z);
    }

    @dza
    public static final yfe<String> lineSequence(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return new b(charSequence);
    }

    @dza
    public static final List<String> lines(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return xge.toList(lineSequence(charSequence));
    }

    public static /* synthetic */ yfe m(CharSequence charSequence, char[] cArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return rangesDelimitedBy$StringsKt__StringsKt(charSequence, cArr, i, z, i2);
    }

    @bq7
    private static final boolean matches(CharSequence charSequence, med medVar) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(medVar, "regex");
        return medVar.matches(charSequence);
    }

    public static /* synthetic */ yfe n(CharSequence charSequence, String[] strArr, int i, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            z = false;
        }
        if ((i3 & 8) != 0) {
            i2 = 0;
        }
        return rangesDelimitedBy$StringsKt__StringsKt(charSequence, strArr, i, z, i2);
    }

    public static /* synthetic */ List o(CharSequence charSequence, med medVar, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(medVar, "regex");
        return medVar.split(charSequence, i);
    }

    @bq7
    private static final String orEmpty(String str) {
        return str == null ? "" : str;
    }

    public static /* synthetic */ yfe p(CharSequence charSequence, med medVar, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(medVar, "regex");
        return medVar.splitToSequence(charSequence, i);
    }

    @dza
    public static final CharSequence padEnd(@dza CharSequence charSequence, int i, char c) {
        t08.checkNotNullParameter(charSequence, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException("Desired length " + i + " is less than zero.");
        }
        if (i <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(charSequence);
        int length = i - charSequence.length();
        int i2 = 1;
        if (1 <= length) {
            while (true) {
                sb.append(c);
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        return sb;
    }

    public static /* synthetic */ CharSequence padEnd$default(CharSequence charSequence, int i, char c, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            c = ' ';
        }
        return padEnd(charSequence, i, c);
    }

    @dza
    public static final CharSequence padStart(@dza CharSequence charSequence, int i, char c) {
        t08.checkNotNullParameter(charSequence, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException("Desired length " + i + " is less than zero.");
        }
        if (i <= charSequence.length()) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(i);
        int length = i - charSequence.length();
        int i2 = 1;
        if (1 <= length) {
            while (true) {
                sb.append(c);
                if (i2 == length) {
                    break;
                }
                i2++;
            }
        }
        sb.append(charSequence);
        return sb;
    }

    public static /* synthetic */ CharSequence padStart$default(CharSequence charSequence, int i, char c, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            c = ' ';
        }
        return padStart(charSequence, i, c);
    }

    public static /* synthetic */ String q(CharSequence charSequence, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = charSequence.length();
        }
        t08.checkNotNullParameter(charSequence, "<this>");
        return charSequence.subSequence(i, i2).toString();
    }

    private static final yfe<lu7> rangesDelimitedBy$StringsKt__StringsKt(CharSequence charSequence, final char[] cArr, int i, final boolean z, int i2) {
        requireNonNegativeLimit(i2);
        return new vy3(charSequence, i, i2, new wm6() { // from class: wlf
            @Override // defpackage.wm6
            public final Object invoke(Object obj, Object obj2) {
                return zlf.rangesDelimitedBy$lambda$14$StringsKt__StringsKt(cArr, z, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zvb rangesDelimitedBy$lambda$14$StringsKt__StringsKt(char[] cArr, boolean z, CharSequence charSequence, int i) {
        t08.checkNotNullParameter(charSequence, "$this$DelimitedRangesSequence");
        int iIndexOfAny = indexOfAny(charSequence, cArr, i, z);
        if (iIndexOfAny < 0) {
            return null;
        }
        return rtg.to(Integer.valueOf(iIndexOfAny), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zvb rangesDelimitedBy$lambda$16$StringsKt__StringsKt(List list, boolean z, CharSequence charSequence, int i) {
        t08.checkNotNullParameter(charSequence, "$this$DelimitedRangesSequence");
        zvb<Integer, String> zvbVarFindAnyOf$StringsKt__StringsKt = findAnyOf$StringsKt__StringsKt(charSequence, list, i, z, false);
        if (zvbVarFindAnyOf$StringsKt__StringsKt != null) {
            return rtg.to(zvbVarFindAnyOf$StringsKt__StringsKt.getFirst(), Integer.valueOf(zvbVarFindAnyOf$StringsKt__StringsKt.getSecond().length()));
        }
        return null;
    }

    public static final boolean regionMatchesImpl(@dza CharSequence charSequence, int i, @dza CharSequence charSequence2, int i2, int i3, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(charSequence2, "other");
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!qu1.equals(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    @dza
    public static final CharSequence removePrefix(@dza CharSequence charSequence, @dza CharSequence charSequence2) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(charSequence2, "prefix");
        return startsWith$default(charSequence, charSequence2, false, 2, (Object) null) ? charSequence.subSequence(charSequence2.length(), charSequence.length()) : charSequence.subSequence(0, charSequence.length());
    }

    @dza
    public static final CharSequence removeRange(@dza CharSequence charSequence, int i, int i2) {
        t08.checkNotNullParameter(charSequence, "<this>");
        if (i2 < i) {
            throw new IndexOutOfBoundsException("End index (" + i2 + ") is less than start index (" + i + ").");
        }
        if (i2 == i) {
            return charSequence.subSequence(0, charSequence.length());
        }
        StringBuilder sb = new StringBuilder(charSequence.length() - (i2 - i));
        sb.append(charSequence, 0, i);
        t08.checkNotNullExpressionValue(sb, "append(...)");
        sb.append(charSequence, i2, charSequence.length());
        t08.checkNotNullExpressionValue(sb, "append(...)");
        return sb;
    }

    @dza
    public static final CharSequence removeSuffix(@dza CharSequence charSequence, @dza CharSequence charSequence2) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(charSequence2, "suffix");
        return endsWith$default(charSequence, charSequence2, false, 2, (Object) null) ? charSequence.subSequence(0, charSequence.length() - charSequence2.length()) : charSequence.subSequence(0, charSequence.length());
    }

    @dza
    public static final CharSequence removeSurrounding(@dza CharSequence charSequence, @dza CharSequence charSequence2, @dza CharSequence charSequence3) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(charSequence2, "prefix");
        t08.checkNotNullParameter(charSequence3, "suffix");
        return (charSequence.length() >= charSequence2.length() + charSequence3.length() && startsWith$default(charSequence, charSequence2, false, 2, (Object) null) && endsWith$default(charSequence, charSequence3, false, 2, (Object) null)) ? charSequence.subSequence(charSequence2.length(), charSequence.length() - charSequence3.length()) : charSequence.subSequence(0, charSequence.length());
    }

    @bq7
    private static final String replace(CharSequence charSequence, med medVar, String str) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(medVar, "regex");
        t08.checkNotNullParameter(str, "replacement");
        return medVar.replace(charSequence, str);
    }

    @dza
    public static final String replaceAfter(@dza String str, char c, @dza String str2, @dza String str3) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, "replacement");
        t08.checkNotNullParameter(str3, "missingDelimiterValue");
        int iIndexOf$default = indexOf$default((CharSequence) str, c, 0, false, 6, (Object) null);
        return iIndexOf$default == -1 ? str3 : replaceRange((CharSequence) str, iIndexOf$default + 1, str.length(), (CharSequence) str2).toString();
    }

    public static /* synthetic */ String replaceAfter$default(String str, char c, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = str;
        }
        return replaceAfter(str, c, str2, str3);
    }

    @dza
    public static final String replaceAfterLast(@dza String str, @dza String str2, @dza String str3, @dza String str4) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, itg.c0);
        t08.checkNotNullParameter(str3, "replacement");
        t08.checkNotNullParameter(str4, "missingDelimiterValue");
        int iLastIndexOf$default = lastIndexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
        return iLastIndexOf$default == -1 ? str4 : replaceRange((CharSequence) str, iLastIndexOf$default + str2.length(), str.length(), (CharSequence) str3).toString();
    }

    public static /* synthetic */ String replaceAfterLast$default(String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 4) != 0) {
            str4 = str;
        }
        return replaceAfterLast(str, str2, str3, str4);
    }

    @dza
    public static final String replaceBefore(@dza String str, char c, @dza String str2, @dza String str3) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, "replacement");
        t08.checkNotNullParameter(str3, "missingDelimiterValue");
        int iIndexOf$default = indexOf$default((CharSequence) str, c, 0, false, 6, (Object) null);
        return iIndexOf$default == -1 ? str3 : replaceRange((CharSequence) str, 0, iIndexOf$default, (CharSequence) str2).toString();
    }

    public static /* synthetic */ String replaceBefore$default(String str, char c, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = str;
        }
        return replaceBefore(str, c, str2, str3);
    }

    @dza
    public static final String replaceBeforeLast(@dza String str, char c, @dza String str2, @dza String str3) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, "replacement");
        t08.checkNotNullParameter(str3, "missingDelimiterValue");
        int iLastIndexOf$default = lastIndexOf$default((CharSequence) str, c, 0, false, 6, (Object) null);
        return iLastIndexOf$default == -1 ? str3 : replaceRange((CharSequence) str, 0, iLastIndexOf$default, (CharSequence) str2).toString();
    }

    public static /* synthetic */ String replaceBeforeLast$default(String str, char c, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = str;
        }
        return replaceBeforeLast(str, c, str2, str3);
    }

    @bq7
    private static final String replaceFirst(CharSequence charSequence, med medVar, String str) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(medVar, "regex");
        t08.checkNotNullParameter(str, "replacement");
        return medVar.replaceFirst(charSequence, str);
    }

    @ysb
    @bq7
    @noh(markerClass = {l65.class})
    @fb8(name = "replaceFirstCharWithChar")
    @nxe(version = "1.5")
    private static final String replaceFirstCharWithChar(String str, gm6<? super Character, Character> gm6Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        if (str.length() <= 0) {
            return str;
        }
        char cCharValue = gm6Var.invoke(Character.valueOf(str.charAt(0))).charValue();
        String strSubstring = str.substring(1);
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return cCharValue + strSubstring;
    }

    @ysb
    @bq7
    @noh(markerClass = {l65.class})
    @fb8(name = "replaceFirstCharWithCharSequence")
    @nxe(version = "1.5")
    private static final String replaceFirstCharWithCharSequence(String str, gm6<? super Character, ? extends CharSequence> gm6Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(gm6Var, "transform");
        if (str.length() <= 0) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append((Object) gm6Var.invoke(Character.valueOf(str.charAt(0))));
        String strSubstring = str.substring(1);
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        return sb.toString();
    }

    @dza
    public static CharSequence replaceRange(@dza CharSequence charSequence, int i, int i2, @dza CharSequence charSequence2) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(charSequence2, "replacement");
        if (i2 >= i) {
            StringBuilder sb = new StringBuilder();
            sb.append(charSequence, 0, i);
            t08.checkNotNullExpressionValue(sb, "append(...)");
            sb.append(charSequence2);
            sb.append(charSequence, i2, charSequence.length());
            t08.checkNotNullExpressionValue(sb, "append(...)");
            return sb;
        }
        throw new IndexOutOfBoundsException("End index (" + i2 + ") is less than start index (" + i + ").");
    }

    public static final void requireNonNegativeLimit(int i) {
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("Limit must be non-negative, but was " + i).toString());
    }

    @dza
    public static final List<String> split(@dza CharSequence charSequence, @dza String[] strArr, boolean z, int i) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(strArr, "delimiters");
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return split$StringsKt__StringsKt(charSequence, str, z, i);
            }
        }
        Iterable iterableAsIterable = xge.asIterable(n(charSequence, strArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(iterableAsIterable, 10));
        Iterator it = iterableAsIterable.iterator();
        while (it.hasNext()) {
            arrayList.add(substring(charSequence, (lu7) it.next()));
        }
        return arrayList;
    }

    private static final List<String> split$StringsKt__StringsKt(CharSequence charSequence, String str, boolean z, int i) {
        requireNonNegativeLimit(i);
        int length = 0;
        int iIndexOf = indexOf(charSequence, str, 0, z);
        if (iIndexOf == -1 || i == 1) {
            return s82.listOf(charSequence.toString());
        }
        boolean z2 = i > 0;
        ArrayList arrayList = new ArrayList(z2 ? y6d.coerceAtMost(i, 10) : 10);
        do {
            arrayList.add(charSequence.subSequence(length, iIndexOf).toString());
            length = str.length() + iIndexOf;
            if (z2 && arrayList.size() == i - 1) {
                break;
            }
            iIndexOf = indexOf(charSequence, str, length, z);
        } while (iIndexOf != -1);
        arrayList.add(charSequence.subSequence(length, charSequence.length()).toString());
        return arrayList;
    }

    public static /* synthetic */ List split$default(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return split(charSequence, strArr, z, i);
    }

    @dza
    public static final yfe<String> splitToSequence(@dza final CharSequence charSequence, @dza String[] strArr, boolean z, int i) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(strArr, "delimiters");
        return xge.map(n(charSequence, strArr, 0, z, i, 2, null), new gm6() { // from class: ylf
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return zlf.splitToSequence$lambda$18$StringsKt__StringsKt(charSequence, (lu7) obj);
            }
        });
    }

    public static /* synthetic */ yfe splitToSequence$default(CharSequence charSequence, String[] strArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return splitToSequence(charSequence, strArr, z, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String splitToSequence$lambda$18$StringsKt__StringsKt(CharSequence charSequence, lu7 lu7Var) {
        t08.checkNotNullParameter(lu7Var, "it");
        return substring(charSequence, lu7Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String splitToSequence$lambda$20$StringsKt__StringsKt(CharSequence charSequence, lu7 lu7Var) {
        t08.checkNotNullParameter(lu7Var, "it");
        return substring(charSequence, lu7Var);
    }

    public static final boolean startsWith(@dza CharSequence charSequence, char c, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return charSequence.length() > 0 && qu1.equals(charSequence.charAt(0), c, z);
    }

    public static /* synthetic */ boolean startsWith$default(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return startsWith(charSequence, c, z);
    }

    @dza
    public static final CharSequence subSequence(@dza CharSequence charSequence, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(lu7Var, "range");
        return charSequence.subSequence(lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1);
    }

    @dza
    public static final String substring(@dza String str, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(lu7Var, "range");
        String strSubstring = str.substring(lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1);
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @dza
    public static String substringAfter(@dza String str, char c, @dza String str2) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, "missingDelimiterValue");
        int iIndexOf$default = indexOf$default((CharSequence) str, c, 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return str2;
        }
        String strSubstring = str.substring(iIndexOf$default + 1, str.length());
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ String substringAfter$default(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return substringAfter(str, c, str2);
    }

    @dza
    public static String substringAfterLast(@dza String str, char c, @dza String str2) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, "missingDelimiterValue");
        int iLastIndexOf$default = lastIndexOf$default((CharSequence) str, c, 0, false, 6, (Object) null);
        if (iLastIndexOf$default == -1) {
            return str2;
        }
        String strSubstring = str.substring(iLastIndexOf$default + 1, str.length());
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ String substringAfterLast$default(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return substringAfterLast(str, c, str2);
    }

    @dza
    public static final String substringBefore(@dza String str, char c, @dza String str2) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, "missingDelimiterValue");
        int iIndexOf$default = indexOf$default((CharSequence) str, c, 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return str2;
        }
        String strSubstring = str.substring(0, iIndexOf$default);
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ String substringBefore$default(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return substringBefore(str, c, str2);
    }

    @dza
    public static final String substringBeforeLast(@dza String str, char c, @dza String str2) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, "missingDelimiterValue");
        int iLastIndexOf$default = lastIndexOf$default((CharSequence) str, c, 0, false, 6, (Object) null);
        if (iLastIndexOf$default == -1) {
            return str2;
        }
        String strSubstring = str.substring(0, iLastIndexOf$default);
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static /* synthetic */ String substringBeforeLast$default(String str, char c, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = str;
        }
        return substringBeforeLast(str, c, str2);
    }

    @nxe(version = "1.5")
    public static final boolean toBooleanStrict(@dza String str) {
        t08.checkNotNullParameter(str, "<this>");
        if (t08.areEqual(str, "true")) {
            return true;
        }
        if (t08.areEqual(str, "false")) {
            return false;
        }
        throw new IllegalArgumentException("The string doesn't represent a boolean value: " + str);
    }

    @nxe(version = "1.5")
    @k1b
    public static Boolean toBooleanStrictOrNull(@dza String str) {
        t08.checkNotNullParameter(str, "<this>");
        if (t08.areEqual(str, "true")) {
            return Boolean.TRUE;
        }
        if (t08.areEqual(str, "false")) {
            return Boolean.FALSE;
        }
        return null;
    }

    @dza
    public static final CharSequence trim(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zBooleanValue = gm6Var.invoke(Character.valueOf(charSequence.charAt(!z ? i : length))).booleanValue();
            if (z) {
                if (!zBooleanValue) {
                    break;
                }
                length--;
            } else if (zBooleanValue) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    @dza
    public static final CharSequence trimEnd(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = charSequence.length() - 1;
        if (length < 0) {
            return "";
        }
        while (true) {
            int i = length - 1;
            if (!gm6Var.invoke(Character.valueOf(charSequence.charAt(length))).booleanValue()) {
                return charSequence.subSequence(0, length + 1);
            }
            if (i < 0) {
                return "";
            }
            length = i;
        }
    }

    @dza
    public static final CharSequence trimStart(@dza CharSequence charSequence, @dza gm6<? super Character, Boolean> gm6Var) {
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

    public static /* synthetic */ boolean contains$default(CharSequence charSequence, char c, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return contains(charSequence, c, z);
    }

    public static final boolean endsWith(@dza CharSequence charSequence, @dza CharSequence charSequence2, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(charSequence2, "suffix");
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? ulf.endsWith$default((String) charSequence, (String) charSequence2, false, 2, null) : regionMatchesImpl(charSequence, charSequence.length() - charSequence2.length(), charSequence2, 0, charSequence2.length(), z);
    }

    public static /* synthetic */ boolean endsWith$default(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return endsWith(charSequence, charSequence2, z);
    }

    public static /* synthetic */ int indexOf$default(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return indexOf(charSequence, str, i, z);
    }

    public static /* synthetic */ int indexOfAny$default(CharSequence charSequence, Collection collection, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return indexOfAny(charSequence, (Collection<String>) collection, i, z);
    }

    public static /* synthetic */ int lastIndexOf$default(CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = getLastIndex(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return lastIndexOf(charSequence, str, i, z);
    }

    public static /* synthetic */ int lastIndexOfAny$default(CharSequence charSequence, Collection collection, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = getLastIndex(charSequence);
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return lastIndexOfAny(charSequence, (Collection<String>) collection, i, z);
    }

    public static /* synthetic */ String padEnd$default(String str, int i, char c, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            c = ' ';
        }
        return padEnd(str, i, c);
    }

    public static /* synthetic */ String padStart$default(String str, int i, char c, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            c = ' ';
        }
        return padStart(str, i, c);
    }

    @bq7
    private static final String replace(CharSequence charSequence, med medVar, gm6<? super mi9, ? extends CharSequence> gm6Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(medVar, "regex");
        t08.checkNotNullParameter(gm6Var, "transform");
        return medVar.replace(charSequence, gm6Var);
    }

    public static /* synthetic */ String replaceAfter$default(String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 4) != 0) {
            str4 = str;
        }
        return replaceAfter(str, str2, str3, str4);
    }

    public static /* synthetic */ String replaceAfterLast$default(String str, char c, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = str;
        }
        return replaceAfterLast(str, c, str2, str3);
    }

    public static /* synthetic */ String replaceBefore$default(String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 4) != 0) {
            str4 = str;
        }
        return replaceBefore(str, str2, str3, str4);
    }

    public static /* synthetic */ String replaceBeforeLast$default(String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 4) != 0) {
            str4 = str;
        }
        return replaceBeforeLast(str, str2, str3, str4);
    }

    public static /* synthetic */ List split$default(CharSequence charSequence, char[] cArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return split(charSequence, cArr, z, i);
    }

    @dza
    public static final yfe<String> splitToSequence(@dza final CharSequence charSequence, @dza char[] cArr, boolean z, int i) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(cArr, "delimiters");
        return xge.map(m(charSequence, cArr, 0, z, i, 2, null), new gm6() { // from class: vlf
            @Override // defpackage.gm6
            public final Object invoke(Object obj) {
                return zlf.splitToSequence$lambda$20$StringsKt__StringsKt(charSequence, (lu7) obj);
            }
        });
    }

    public static /* synthetic */ yfe splitToSequence$default(CharSequence charSequence, char[] cArr, boolean z, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return splitToSequence(charSequence, cArr, z, i);
    }

    public static final boolean startsWith(@dza CharSequence charSequence, @dza CharSequence charSequence2, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(charSequence2, "prefix");
        return (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) ? ulf.startsWith$default((String) charSequence, (String) charSequence2, false, 2, null) : regionMatchesImpl(charSequence, 0, charSequence2, 0, charSequence2.length(), z);
    }

    public static /* synthetic */ boolean startsWith$default(CharSequence charSequence, CharSequence charSequence2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return startsWith(charSequence, charSequence2, z);
    }

    @qz3(message = "Use parameters named startIndex and endIndex.", replaceWith = @bkd(expression = "subSequence(startIndex = start, endIndex = end)", imports = {}))
    @bq7
    private static final CharSequence subSequence(String str, int i, int i2) {
        t08.checkNotNullParameter(str, "<this>");
        return str.subSequence(i, i2);
    }

    @bq7
    private static final String substring(CharSequence charSequence, int i, int i2) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return charSequence.subSequence(i, i2).toString();
    }

    public static /* synthetic */ String substringAfter$default(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return substringAfter(str, str2, str3);
    }

    public static /* synthetic */ String substringAfterLast$default(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return substringAfterLast(str, str2, str3);
    }

    public static /* synthetic */ String substringBefore$default(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return substringBefore(str, str2, str3);
    }

    public static /* synthetic */ String substringBeforeLast$default(String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str3 = str;
        }
        return substringBeforeLast(str, str2, str3);
    }

    private static final yfe<lu7> rangesDelimitedBy$StringsKt__StringsKt(CharSequence charSequence, String[] strArr, int i, final boolean z, int i2) {
        requireNonNegativeLimit(i2);
        final List listAsList = q70.asList(strArr);
        return new vy3(charSequence, i, i2, new wm6() { // from class: xlf
            @Override // defpackage.wm6
            public final Object invoke(Object obj, Object obj2) {
                return zlf.rangesDelimitedBy$lambda$16$StringsKt__StringsKt(listAsList, z, (CharSequence) obj, ((Integer) obj2).intValue());
            }
        });
    }

    @dza
    public static final String replaceAfter(@dza String str, @dza String str2, @dza String str3, @dza String str4) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, itg.c0);
        t08.checkNotNullParameter(str3, "replacement");
        t08.checkNotNullParameter(str4, "missingDelimiterValue");
        int iIndexOf$default = indexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
        return iIndexOf$default == -1 ? str4 : replaceRange((CharSequence) str, iIndexOf$default + str2.length(), str.length(), (CharSequence) str3).toString();
    }

    @dza
    public static final String replaceAfterLast(@dza String str, char c, @dza String str2, @dza String str3) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, "replacement");
        t08.checkNotNullParameter(str3, "missingDelimiterValue");
        int iLastIndexOf$default = lastIndexOf$default((CharSequence) str, c, 0, false, 6, (Object) null);
        return iLastIndexOf$default == -1 ? str3 : replaceRange((CharSequence) str, iLastIndexOf$default + 1, str.length(), (CharSequence) str2).toString();
    }

    @dza
    public static final String replaceBefore(@dza String str, @dza String str2, @dza String str3, @dza String str4) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, itg.c0);
        t08.checkNotNullParameter(str3, "replacement");
        t08.checkNotNullParameter(str4, "missingDelimiterValue");
        int iIndexOf$default = indexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
        return iIndexOf$default == -1 ? str4 : replaceRange((CharSequence) str, 0, iIndexOf$default, (CharSequence) str3).toString();
    }

    @dza
    public static final String replaceBeforeLast(@dza String str, @dza String str2, @dza String str3, @dza String str4) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, itg.c0);
        t08.checkNotNullParameter(str3, "replacement");
        t08.checkNotNullParameter(str4, "missingDelimiterValue");
        int iLastIndexOf$default = lastIndexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
        return iLastIndexOf$default == -1 ? str4 : replaceRange((CharSequence) str, 0, iLastIndexOf$default, (CharSequence) str3).toString();
    }

    @bq7
    @noh(markerClass = {l65.class})
    @nxe(version = "1.6")
    private static final yfe<String> splitToSequence(CharSequence charSequence, med medVar, int i) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(medVar, "regex");
        return medVar.splitToSequence(charSequence, i);
    }

    public static /* synthetic */ boolean startsWith$default(CharSequence charSequence, CharSequence charSequence2, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return startsWith(charSequence, charSequence2, i, z);
    }

    @dza
    public static final String substring(@dza CharSequence charSequence, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(lu7Var, "range");
        return charSequence.subSequence(lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1).toString();
    }

    @dza
    public static String substringAfter(@dza String str, @dza String str2, @dza String str3) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, itg.c0);
        t08.checkNotNullParameter(str3, "missingDelimiterValue");
        int iIndexOf$default = indexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return str3;
        }
        String strSubstring = str.substring(iIndexOf$default + str2.length(), str.length());
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @dza
    public static final String substringAfterLast(@dza String str, @dza String str2, @dza String str3) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, itg.c0);
        t08.checkNotNullParameter(str3, "missingDelimiterValue");
        int iLastIndexOf$default = lastIndexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
        if (iLastIndexOf$default == -1) {
            return str3;
        }
        String strSubstring = str.substring(iLastIndexOf$default + str2.length(), str.length());
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @dza
    public static final String substringBefore(@dza String str, @dza String str2, @dza String str3) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, itg.c0);
        t08.checkNotNullParameter(str3, "missingDelimiterValue");
        int iIndexOf$default = indexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return str3;
        }
        String strSubstring = str.substring(0, iIndexOf$default);
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @dza
    public static final String substringBeforeLast(@dza String str, @dza String str2, @dza String str3) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, itg.c0);
        t08.checkNotNullParameter(str3, "missingDelimiterValue");
        int iLastIndexOf$default = lastIndexOf$default((CharSequence) str, str2, 0, false, 6, (Object) null);
        if (iLastIndexOf$default == -1) {
            return str3;
        }
        String strSubstring = str.substring(0, iLastIndexOf$default);
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final boolean contains(@dza CharSequence charSequence, char c, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        return indexOf$default(charSequence, c, 0, z, 2, (Object) null) >= 0;
    }

    public static final int indexOf(@dza CharSequence charSequence, @dza String str, int i, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(str, svg.b.e);
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(str, i);
        }
        return l(charSequence, str, i, charSequence.length(), z, false, 16, null);
    }

    public static final int lastIndexOf(@dza CharSequence charSequence, @dza String str, int i, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(str, svg.b.e);
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).lastIndexOf(str, i);
        }
        return indexOf$StringsKt__StringsKt(charSequence, str, i, 0, z, true);
    }

    @dza
    public static String removePrefix(@dza String str, @dza CharSequence charSequence) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(charSequence, "prefix");
        if (!startsWith$default((CharSequence) str, charSequence, false, 2, (Object) null)) {
            return str;
        }
        String strSubstring = str.substring(charSequence.length());
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @dza
    public static String removeSuffix(@dza String str, @dza CharSequence charSequence) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(charSequence, "suffix");
        if (!endsWith$default((CharSequence) str, charSequence, false, 2, (Object) null)) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - charSequence.length());
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @dza
    public static final String removeSurrounding(@dza String str, @dza CharSequence charSequence, @dza CharSequence charSequence2) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(charSequence, "prefix");
        t08.checkNotNullParameter(charSequence2, "suffix");
        if (str.length() < charSequence.length() + charSequence2.length() || !startsWith$default((CharSequence) str, charSequence, false, 2, (Object) null) || !endsWith$default((CharSequence) str, charSequence2, false, 2, (Object) null)) {
            return str;
        }
        String strSubstring = str.substring(charSequence.length(), str.length() - charSequence2.length());
        t08.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @bq7
    private static final String trim(String str) {
        t08.checkNotNullParameter(str, "<this>");
        return trim((CharSequence) str).toString();
    }

    @bq7
    private static final boolean contains(CharSequence charSequence, med medVar) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(medVar, "regex");
        return medVar.containsMatchIn(charSequence);
    }

    public static final boolean startsWith(@dza CharSequence charSequence, @dza CharSequence charSequence2, int i, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(charSequence2, "prefix");
        if (!z && (charSequence instanceof String) && (charSequence2 instanceof String)) {
            return ulf.startsWith$default((String) charSequence, (String) charSequence2, i, false, 4, null);
        }
        return regionMatchesImpl(charSequence, i, charSequence2, 0, charSequence2.length(), z);
    }

    @dza
    public static final String trim(@dza String str, @dza gm6<? super Character, Boolean> gm6Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zBooleanValue = gm6Var.invoke(Character.valueOf(str.charAt(!z ? i : length))).booleanValue();
            if (z) {
                if (!zBooleanValue) {
                    break;
                }
                length--;
            } else if (zBooleanValue) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    @bq7
    private static final String trimEnd(String str) {
        t08.checkNotNullParameter(str, "<this>");
        return trimEnd((CharSequence) str).toString();
    }

    @bq7
    private static final String trimStart(String str) {
        t08.checkNotNullParameter(str, "<this>");
        return trimStart((CharSequence) str).toString();
    }

    @bq7
    private static final String removeRange(String str, int i, int i2) {
        t08.checkNotNullParameter(str, "<this>");
        return removeRange((CharSequence) str, i, i2).toString();
    }

    @dza
    public static final CharSequence removeSurrounding(@dza CharSequence charSequence, @dza CharSequence charSequence2) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(charSequence2, itg.c0);
        return removeSurrounding(charSequence, charSequence2, charSequence2);
    }

    @bq7
    private static final String replaceRange(String str, int i, int i2, CharSequence charSequence) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(charSequence, "replacement");
        return replaceRange((CharSequence) str, i, i2, charSequence).toString();
    }

    @dza
    public static final String trimEnd(@dza String str, @dza gm6<? super Character, Boolean> gm6Var) {
        CharSequence charSequenceSubSequence;
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i = length - 1;
            if (!gm6Var.invoke(Character.valueOf(str.charAt(length))).booleanValue()) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i;
        }
        return charSequenceSubSequence.toString();
    }

    @dza
    public static final String trimStart(@dza String str, @dza gm6<? super Character, Boolean> gm6Var) {
        CharSequence charSequenceSubSequence;
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!gm6Var.invoke(Character.valueOf(str.charAt(i))).booleanValue()) {
                charSequenceSubSequence = str.subSequence(i, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = "";
        return charSequenceSubSequence.toString();
    }

    @dza
    public static final CharSequence removeRange(@dza CharSequence charSequence, @dza lu7 lu7Var) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(lu7Var, "range");
        return removeRange(charSequence, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1);
    }

    @dza
    public static String removeSurrounding(@dza String str, @dza CharSequence charSequence) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(charSequence, itg.c0);
        return removeSurrounding(str, charSequence, charSequence);
    }

    @dza
    public static final CharSequence replaceRange(@dza CharSequence charSequence, @dza lu7 lu7Var, @dza CharSequence charSequence2) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(lu7Var, "range");
        t08.checkNotNullParameter(charSequence2, "replacement");
        return replaceRange(charSequence, lu7Var.getStart().intValue(), lu7Var.getEndInclusive().intValue() + 1, charSequence2);
    }

    public static final int indexOfAny(@dza CharSequence charSequence, @dza Collection<String> collection, int i, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(collection, "strings");
        zvb<Integer, String> zvbVarFindAnyOf$StringsKt__StringsKt = findAnyOf$StringsKt__StringsKt(charSequence, collection, i, z, false);
        if (zvbVarFindAnyOf$StringsKt__StringsKt != null) {
            return zvbVarFindAnyOf$StringsKt__StringsKt.getFirst().intValue();
        }
        return -1;
    }

    public static final int lastIndexOfAny(@dza CharSequence charSequence, @dza Collection<String> collection, int i, boolean z) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(collection, "strings");
        zvb<Integer, String> zvbVarFindAnyOf$StringsKt__StringsKt = findAnyOf$StringsKt__StringsKt(charSequence, collection, i, z, true);
        if (zvbVarFindAnyOf$StringsKt__StringsKt != null) {
            return zvbVarFindAnyOf$StringsKt__StringsKt.getFirst().intValue();
        }
        return -1;
    }

    @dza
    public static final String padEnd(@dza String str, int i, char c) {
        t08.checkNotNullParameter(str, "<this>");
        return padEnd((CharSequence) str, i, c).toString();
    }

    @dza
    public static String padStart(@dza String str, int i, char c) {
        t08.checkNotNullParameter(str, "<this>");
        return padStart((CharSequence) str, i, c).toString();
    }

    @bq7
    private static final String removeRange(String str, lu7 lu7Var) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(lu7Var, "range");
        return removeRange((CharSequence) str, lu7Var).toString();
    }

    @bq7
    private static final String replaceRange(String str, lu7 lu7Var, CharSequence charSequence) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(lu7Var, "range");
        t08.checkNotNullParameter(charSequence, "replacement");
        return replaceRange((CharSequence) str, lu7Var, charSequence).toString();
    }

    @dza
    public static final CharSequence trim(@dza CharSequence charSequence, @dza char... cArr) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(cArr, "chars");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zContains = a80.contains(cArr, charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zContains) {
                    break;
                }
                length--;
            } else if (zContains) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    @dza
    public static final List<String> split(@dza CharSequence charSequence, @dza char[] cArr, boolean z, int i) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(cArr, "delimiters");
        if (cArr.length == 1) {
            return split$StringsKt__StringsKt(charSequence, String.valueOf(cArr[0]), z, i);
        }
        Iterable iterableAsIterable = xge.asIterable(m(charSequence, cArr, 0, z, i, 2, null));
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(iterableAsIterable, 10));
        Iterator it = iterableAsIterable.iterator();
        while (it.hasNext()) {
            arrayList.add(substring(charSequence, (lu7) it.next()));
        }
        return arrayList;
    }

    @dza
    public static final CharSequence trimEnd(@dza CharSequence charSequence, @dza char... cArr) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(cArr, "chars");
        int length = charSequence.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (!a80.contains(cArr, charSequence.charAt(length))) {
                    return charSequence.subSequence(0, length + 1);
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return "";
    }

    @dza
    public static final CharSequence trimStart(@dza CharSequence charSequence, @dza char... cArr) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(cArr, "chars");
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!a80.contains(cArr, charSequence.charAt(i))) {
                return charSequence.subSequence(i, charSequence.length());
            }
        }
        return "";
    }

    @dza
    public static final String trim(@dza String str, @dza char... cArr) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(cArr, "chars");
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zContains = a80.contains(cArr, str.charAt(!z ? i : length));
            if (z) {
                if (!zContains) {
                    break;
                }
                length--;
            } else if (zContains) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    @dza
    public static final String trimEnd(@dza String str, @dza char... cArr) {
        CharSequence charSequenceSubSequence;
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(cArr, "chars");
        int length = str.length() - 1;
        if (length < 0) {
            charSequenceSubSequence = "";
            break;
        }
        while (true) {
            int i = length - 1;
            if (!a80.contains(cArr, str.charAt(length))) {
                charSequenceSubSequence = str.subSequence(0, length + 1);
                break;
            }
            if (i < 0) {
                charSequenceSubSequence = "";
                break;
            }
            length = i;
        }
        return charSequenceSubSequence.toString();
    }

    @dza
    public static String trimStart(@dza String str, @dza char... cArr) {
        CharSequence charSequenceSubSequence;
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(cArr, "chars");
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!a80.contains(cArr, str.charAt(i))) {
                charSequenceSubSequence = str.subSequence(i, str.length());
                return charSequenceSubSequence.toString();
            }
        }
        charSequenceSubSequence = "";
        return charSequenceSubSequence.toString();
    }

    @dza
    public static CharSequence trim(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        int length = charSequence.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean zIsWhitespace = pu1.isWhitespace(charSequence.charAt(!z ? i : length));
            if (z) {
                if (!zIsWhitespace) {
                    break;
                }
                length--;
            } else if (zIsWhitespace) {
                i++;
            } else {
                z = true;
            }
        }
        return charSequence.subSequence(i, length + 1);
    }

    @bq7
    private static final List<String> split(CharSequence charSequence, med medVar, int i) {
        t08.checkNotNullParameter(charSequence, "<this>");
        t08.checkNotNullParameter(medVar, "regex");
        return medVar.split(charSequence, i);
    }

    @dza
    public static final CharSequence trimEnd(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        int length = charSequence.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (!pu1.isWhitespace(charSequence.charAt(length))) {
                    return charSequence.subSequence(0, length + 1);
                }
                if (i >= 0) {
                    length = i;
                }
            }
        }
        return "";
    }

    @dza
    public static final CharSequence trimStart(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "<this>");
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            if (!pu1.isWhitespace(charSequence.charAt(i))) {
                return charSequence.subSequence(i, charSequence.length());
            }
        }
        return "";
    }
}
