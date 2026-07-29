package defpackage;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class fb4 implements Comparable<fb4> {
    public static final String b = "__name__";
    public static final Comparator<fb4> c;
    public static final cm7<fb4> d;
    public final iod a;

    static {
        Comparator<fb4> comparator = new Comparator() { // from class: eb4
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((fb4) obj).compareTo((fb4) obj2);
            }
        };
        c = comparator;
        d = new cm7<>(Collections.emptyList(), comparator);
    }

    private fb4(iod iodVar) {
        n80.hardAssert(isDocumentKey(iodVar), "Not a document key path: %s", iodVar);
        this.a = iodVar;
    }

    public static Comparator<fb4> comparator() {
        return c;
    }

    public static fb4 empty() {
        return fromSegments(Collections.emptyList());
    }

    public static cm7<fb4> emptyKeySet() {
        return d;
    }

    public static fb4 fromName(String str) {
        iod iodVarFromString = iod.fromString(str);
        boolean z = false;
        if (iodVarFromString.length() > 4 && iodVarFromString.getSegment(0).equals("projects") && iodVarFromString.getSegment(2).equals("databases") && iodVarFromString.getSegment(4).equals("documents")) {
            z = true;
        }
        n80.hardAssert(z, "Tried to parse an invalid key: %s", iodVarFromString);
        return fromPath(iodVarFromString.popFirst(5));
    }

    public static fb4 fromPath(iod iodVar) {
        return new fb4(iodVar);
    }

    public static fb4 fromPathString(String str) {
        return new fb4(iod.fromString(str));
    }

    public static fb4 fromSegments(List<String> list) {
        return new fb4(iod.fromSegments(list));
    }

    public static boolean isDocumentKey(iod iodVar) {
        return iodVar.length() % 2 == 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fb4.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((fb4) obj).a);
    }

    public String getCollectionGroup() {
        iod iodVar = this.a;
        return iodVar.getSegment(iodVar.length() - 2);
    }

    public iod getCollectionPath() {
        return this.a.popLast();
    }

    public String getDocumentId() {
        return this.a.getLastSegment();
    }

    public iod getPath() {
        return this.a;
    }

    public boolean hasCollectionId(String str) {
        if (this.a.length() >= 2) {
            iod iodVar = this.a;
            if (iodVar.a.get(iodVar.length() - 2).equals(str)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a.toString();
    }

    @Override // java.lang.Comparable
    public int compareTo(@kya fb4 fb4Var) {
        return this.a.compareTo(fb4Var.a);
    }
}
