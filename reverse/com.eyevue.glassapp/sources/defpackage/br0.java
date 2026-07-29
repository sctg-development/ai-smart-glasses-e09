package defpackage;

import defpackage.br0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class br0<B extends br0<B>> implements Comparable<B> {
    public final List<String> a;

    public br0(List<String> list) {
        this.a = list;
    }

    private static int compareSegments(String str, String str2) {
        boolean zIsNumericId = isNumericId(str);
        boolean zIsNumericId2 = isNumericId(str2);
        if (zIsNumericId && !zIsNumericId2) {
            return -1;
        }
        if (zIsNumericId || !zIsNumericId2) {
            return (zIsNumericId && zIsNumericId2) ? Long.compare(extractNumericId(str), extractNumericId(str2)) : v8h.compareUtf8Strings(str, str2);
        }
        return 1;
    }

    private static long extractNumericId(String str) {
        return Long.parseLong(str.substring(4, str.length() - 2));
    }

    private static boolean isNumericId(String str) {
        return str.startsWith("__id") && str.endsWith(e7h.c.d);
    }

    public abstract B a(List<String> list);

    public B append(String str) {
        ArrayList arrayList = new ArrayList(this.a);
        arrayList.add(str);
        return (B) a(arrayList);
    }

    public abstract String canonicalString();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof br0) && compareTo((br0) obj) == 0;
    }

    public String getFirstSegment() {
        return this.a.get(0);
    }

    public String getLastSegment() {
        return this.a.get(length() - 1);
    }

    public String getSegment(int i) {
        return this.a.get(i);
    }

    public int hashCode() {
        return ((getClass().hashCode() + 37) * 37) + this.a.hashCode();
    }

    public boolean isEmpty() {
        return length() == 0;
    }

    public boolean isImmediateParentOf(B b) {
        if (length() + 1 != b.length()) {
            return false;
        }
        for (int i = 0; i < length(); i++) {
            if (!getSegment(i).equals(b.getSegment(i))) {
                return false;
            }
        }
        return true;
    }

    public boolean isPrefixOf(B b) {
        if (length() > b.length()) {
            return false;
        }
        for (int i = 0; i < length(); i++) {
            if (!getSegment(i).equals(b.getSegment(i))) {
                return false;
            }
        }
        return true;
    }

    public B keepFirst(int i) {
        return (B) a(this.a.subList(0, i));
    }

    public int length() {
        return this.a.size();
    }

    public B popFirst() {
        return (B) popFirst(1);
    }

    public B popLast() {
        return (B) a(this.a.subList(0, length() - 1));
    }

    public String toString() {
        return canonicalString();
    }

    @Override // java.lang.Comparable
    public int compareTo(@kya B b) {
        int length = length();
        int length2 = b.length();
        for (int i = 0; i < length && i < length2; i++) {
            int iCompareSegments = compareSegments(getSegment(i), b.getSegment(i));
            if (iCompareSegments != 0) {
                return iCompareSegments;
            }
        }
        return Integer.compare(length, length2);
    }

    public B popFirst(int i) {
        int length = length();
        n80.hardAssert(length >= i, "Can't call popFirst with count > length() (%d > %d)", Integer.valueOf(i), Integer.valueOf(length));
        return (B) a(this.a.subList(i, length));
    }

    public B append(B b) {
        ArrayList arrayList = new ArrayList(this.a);
        arrayList.addAll(b.a);
        return (B) a(arrayList);
    }
}
