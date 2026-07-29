package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class mn {

    @dza
    public static final mn a = new mn();

    public static final class a {

        @dza
        public final lu7 a;

        @dza
        public final List<Integer> b;

        public a(@dza lu7 lu7Var, @dza List<Integer> list) {
            t08.checkNotNullParameter(lu7Var, "resultRange");
            t08.checkNotNullParameter(list, "resultIndices");
            this.a = lu7Var;
            this.b = list;
        }

        @dza
        public final List<Integer> getResultIndices() {
            return this.b;
        }

        @dza
        public final lu7 getResultRange() {
            return this.a;
        }
    }

    public static final class b {

        @dza
        public final String a;
        public final int b;

        public b(@dza String str, int i) {
            t08.checkNotNullParameter(str, "name");
            this.a = str;
            this.b = i;
        }

        public static /* synthetic */ b copy$default(b bVar, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = bVar.a;
            }
            if ((i2 & 2) != 0) {
                i = bVar.b;
            }
            return bVar.copy(str, i);
        }

        @dza
        public final String component1() {
            return this.a;
        }

        public final int component2() {
            return this.b;
        }

        @dza
        public final b copy(@dza String str, int i) {
            t08.checkNotNullParameter(str, "name");
            return new b(str, i);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return t08.areEqual(this.a, bVar.a) && this.b == bVar.b;
        }

        public final int getIndex() {
            return this.b;
        }

        @dza
        public final String getName() {
            return this.a;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + Integer.hashCode(this.b);
        }

        @dza
        public String toString() {
            return "ResultColumn(name=" + this.a + ", index=" + this.b + ')';
        }
    }

    public static final class c implements Comparable<c> {

        @dza
        public static final a d = new a(null);

        @dza
        public static final c e = new c(t82.emptyList(), Integer.MAX_VALUE, Integer.MAX_VALUE);

        @dza
        public final List<a> a;
        public final int b;
        public final int c;

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            @dza
            public final c build(@dza List<a> list) {
                t08.checkNotNullParameter(list, "matches");
                List<a> list2 = list;
                int i = 0;
                int last = 0;
                for (a aVar : list2) {
                    last += ((aVar.getResultRange().getLast() - aVar.getResultRange().getFirst()) + 1) - aVar.getResultIndices().size();
                }
                Iterator<T> it = list2.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                int first = ((a) it.next()).getResultRange().getFirst();
                while (it.hasNext()) {
                    int first2 = ((a) it.next()).getResultRange().getFirst();
                    if (first > first2) {
                        first = first2;
                    }
                }
                Iterator<T> it2 = list2.iterator();
                if (!it2.hasNext()) {
                    throw new NoSuchElementException();
                }
                int last2 = ((a) it2.next()).getResultRange().getLast();
                while (it2.hasNext()) {
                    int last3 = ((a) it2.next()).getResultRange().getLast();
                    if (last2 < last3) {
                        last2 = last3;
                    }
                }
                Iterable lu7Var = new lu7(first, last2);
                if (!(lu7Var instanceof Collection) || !((Collection) lu7Var).isEmpty()) {
                    Iterator it3 = lu7Var.iterator();
                    int i2 = 0;
                    while (it3.hasNext()) {
                        int iNextInt = ((ut7) it3).nextInt();
                        Iterator<T> it4 = list2.iterator();
                        int i3 = 0;
                        while (it4.hasNext()) {
                            if (((a) it4.next()).getResultRange().contains(iNextInt)) {
                                i3++;
                            }
                            if (i3 > 1) {
                                i2++;
                                if (i2 >= 0) {
                                    break;
                                }
                                t82.throwCountOverflow();
                                break;
                            }
                        }
                    }
                    i = i2;
                }
                return new c(list, last, i);
            }

            @dza
            public final c getNO_SOLUTION() {
                return c.e;
            }

            private a() {
            }
        }

        public c(@dza List<a> list, int i, int i2) {
            t08.checkNotNullParameter(list, "matches");
            this.a = list;
            this.b = i;
            this.c = i2;
        }

        public final int getCoverageOffset() {
            return this.b;
        }

        @dza
        public final List<a> getMatches() {
            return this.a;
        }

        public final int getOverlaps() {
            return this.c;
        }

        @Override // java.lang.Comparable
        public int compareTo(@dza c cVar) {
            t08.checkNotNullParameter(cVar, "other");
            int iCompare = t08.compare(this.c, cVar.c);
            return iCompare != 0 ? iCompare : t08.compare(this.b, cVar.b);
        }
    }

    public static final class d extends ah8 implements an6<Integer, Integer, List<? extends b>, u1h> {
        public final /* synthetic */ String[] a;
        public final /* synthetic */ List<List<a>> b;
        public final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(String[] strArr, List<? extends List<a>> list, int i) {
            super(3);
            this.a = strArr;
            this.b = list;
            this.c = i;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ u1h invoke(Integer num, Integer num2, List<? extends b> list) {
            invoke(num.intValue(), num2.intValue(), (List<b>) list);
            return u1h.a;
        }

        public final void invoke(int i, int i2, @dza List<b> list) {
            Object next;
            t08.checkNotNullParameter(list, "resultColumnsSublist");
            String[] strArr = this.a;
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                Iterator<T> it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!t08.areEqual(str, ((b) next).component1()));
                b bVar = (b) next;
                if (bVar == null) {
                    return;
                }
                arrayList.add(Integer.valueOf(bVar.getIndex()));
            }
            this.b.get(this.c).add(new a(new lu7(i, i2 - 1), arrayList));
        }
    }

    public static final class e extends ah8 implements gm6<List<? extends Integer>, u1h> {
        public final /* synthetic */ List<List<a>> a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(List<? extends List<a>> list, int i) {
            super(1);
            this.a = list;
            this.b = i;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(List<? extends Integer> list) {
            invoke2((List<Integer>) list);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza List<Integer> list) {
            t08.checkNotNullParameter(list, "indices");
            List<Integer> list2 = list;
            Iterator<T> it = list2.iterator();
            if (!it.hasNext()) {
                throw new NoSuchElementException();
            }
            int iIntValue = ((Number) it.next()).intValue();
            while (it.hasNext()) {
                int iIntValue2 = ((Number) it.next()).intValue();
                if (iIntValue > iIntValue2) {
                    iIntValue = iIntValue2;
                }
            }
            Iterator<T> it2 = list2.iterator();
            if (!it2.hasNext()) {
                throw new NoSuchElementException();
            }
            int iIntValue3 = ((Number) it2.next()).intValue();
            while (it2.hasNext()) {
                int iIntValue4 = ((Number) it2.next()).intValue();
                if (iIntValue3 < iIntValue4) {
                    iIntValue3 = iIntValue4;
                }
            }
            this.a.get(this.b).add(new a(new lu7(iIntValue, iIntValue3), list));
        }
    }

    public static final class f extends ah8 implements gm6<List<? extends a>, u1h> {
        public final /* synthetic */ gdd.h<c> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(gdd.h<c> hVar) {
            super(1);
            this.a = hVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(List<? extends a> list) {
            invoke2((List<a>) list);
            return u1h.a;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [T, mn$c] */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza List<a> list) {
            t08.checkNotNullParameter(list, "it");
            ?? Build = c.d.build(list);
            if (Build.compareTo(this.a.a) < 0) {
                this.a.a = Build;
            }
        }
    }

    private mn() {
    }

    public static /* synthetic */ void a(mn mnVar, List list, List list2, int i, gm6 gm6Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            list2 = new ArrayList();
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        mnVar.dfs(list, list2, i, gm6Var);
    }

    private final <T> void dfs(List<? extends List<? extends T>> list, List<T> list2, int i, gm6<? super List<? extends T>, u1h> gm6Var) {
        if (i == list.size()) {
            gm6Var.invoke(d92.toList(list2));
            return;
        }
        Iterator<T> it = list.get(i).iterator();
        while (it.hasNext()) {
            list2.add(it.next());
            a.dfs(list, list2, i + 1, gm6Var);
            y82.removeLast(list2);
        }
    }

    private final void rabinKarpSearch(List<b> list, String[] strArr, an6<? super Integer, ? super Integer, ? super List<b>, u1h> an6Var) {
        int i = 0;
        int iHashCode = 0;
        for (String str : strArr) {
            iHashCode += str.hashCode();
        }
        int length = strArr.length;
        Iterator<T> it = list.subList(0, length).iterator();
        int iHashCode2 = 0;
        while (it.hasNext()) {
            iHashCode2 += ((b) it.next()).getName().hashCode();
        }
        while (true) {
            if (iHashCode == iHashCode2) {
                an6Var.invoke(Integer.valueOf(i), Integer.valueOf(length), list.subList(i, length));
            }
            int i2 = i + 1;
            int i3 = length + 1;
            if (i3 > list.size()) {
                return;
            }
            iHashCode2 = (iHashCode2 - list.get(i).getName().hashCode()) + list.get(length).getName().hashCode();
            i = i2;
            length = i3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, mn$c] */
    @lb8
    @dza
    public static final int[][] resolve(@dza String[] strArr, @dza String[][] strArr2) {
        t08.checkNotNullParameter(strArr, "resultColumns");
        t08.checkNotNullParameter(strArr2, "mappings");
        int length = strArr.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            String strSubstring = strArr[i2];
            if (strSubstring.charAt(0) == '`' && strSubstring.charAt(strSubstring.length() - 1) == '`') {
                strSubstring = strSubstring.substring(1, strSubstring.length() - 1);
                t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            Locale locale = Locale.US;
            t08.checkNotNullExpressionValue(locale, "US");
            String lowerCase = strSubstring.toLowerCase(locale);
            t08.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            strArr[i2] = lowerCase;
        }
        int length2 = strArr2.length;
        for (int i3 = 0; i3 < length2; i3++) {
            int length3 = strArr2[i3].length;
            for (int i4 = 0; i4 < length3; i4++) {
                String[] strArr3 = strArr2[i3];
                String str = strArr3[i4];
                Locale locale2 = Locale.US;
                t08.checkNotNullExpressionValue(locale2, "US");
                String lowerCase2 = str.toLowerCase(locale2);
                t08.checkNotNullExpressionValue(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                strArr3[i4] = lowerCase2;
            }
        }
        Set setCreateSetBuilder = une.createSetBuilder();
        for (String[] strArr4 : strArr2) {
            y82.addAll(setCreateSetBuilder, strArr4);
        }
        Set setBuild = une.build(setCreateSetBuilder);
        List listCreateListBuilder = s82.createListBuilder();
        int length4 = strArr.length;
        int i5 = 0;
        int i6 = 0;
        while (i5 < length4) {
            String str2 = strArr[i5];
            int i7 = i6 + 1;
            if (setBuild.contains(str2)) {
                listCreateListBuilder.add(new b(str2, i6));
            }
            i5++;
            i6 = i7;
        }
        List<b> listBuild = s82.build(listCreateListBuilder);
        int length5 = strArr2.length;
        ArrayList arrayList = new ArrayList(length5);
        for (int i8 = 0; i8 < length5; i8++) {
            arrayList.add(new ArrayList());
        }
        int length6 = strArr2.length;
        int i9 = 0;
        int i10 = 0;
        while (i9 < length6) {
            String[] strArr5 = strArr2[i9];
            int i11 = i10 + 1;
            a.rabinKarpSearch(listBuild, strArr5, new d(strArr5, arrayList, i10));
            if (((List) arrayList.get(i10)).isEmpty()) {
                ArrayList arrayList2 = new ArrayList(strArr5.length);
                int length7 = strArr5.length;
                for (int i12 = i; i12 < length7; i12++) {
                    String str3 = strArr5[i12];
                    List listCreateListBuilder2 = s82.createListBuilder();
                    for (b bVar : listBuild) {
                        if (t08.areEqual(str3, bVar.getName())) {
                            listCreateListBuilder2.add(Integer.valueOf(bVar.getIndex()));
                        }
                    }
                    List listBuild2 = s82.build(listCreateListBuilder2);
                    if (listBuild2.isEmpty()) {
                        throw new IllegalStateException(("Column " + str3 + " not found in result").toString());
                    }
                    arrayList2.add(listBuild2);
                }
                a(a, arrayList2, null, 0, new e(arrayList, i10), 6, null);
            }
            i9++;
            i10 = i11;
            i = 0;
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((List) it.next()).isEmpty()) {
                    throw new IllegalStateException("Failed to find matches for all mappings");
                }
            }
        }
        gdd.h hVar = new gdd.h();
        hVar.a = c.d.getNO_SOLUTION();
        a(a, arrayList, null, 0, new f(hVar), 6, null);
        List<a> matches = ((c) hVar.a).getMatches();
        ArrayList arrayList3 = new ArrayList(u82.collectionSizeOrDefault(matches, 10));
        Iterator<T> it2 = matches.iterator();
        while (it2.hasNext()) {
            arrayList3.add(d92.toIntArray(((a) it2.next()).getResultIndices()));
        }
        Object[] array = arrayList3.toArray(new int[0][]);
        t08.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        return (int[][]) array;
    }
}
