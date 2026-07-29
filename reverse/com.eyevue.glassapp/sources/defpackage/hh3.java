package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class hh3 implements Comparable<hh3> {
    public static final String c = "(default)";
    public static final hh3 d = forDatabase("", "");
    public final String a;
    public final String b;

    private hh3(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static hh3 forDatabase(String str, String str2) {
        return new hh3(str, str2);
    }

    public static hh3 forProject(String str) {
        return forDatabase(str, "(default)");
    }

    public static hh3 fromName(String str) {
        iod iodVarFromString = iod.fromString(str);
        boolean z = false;
        if (iodVarFromString.length() > 3 && iodVarFromString.getSegment(0).equals("projects") && iodVarFromString.getSegment(2).equals("databases")) {
            z = true;
        }
        n80.hardAssert(z, "Tried to parse an invalid resource name: %s", iodVarFromString);
        return new hh3(iodVarFromString.getSegment(1), iodVarFromString.getSegment(3));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hh3.class != obj.getClass()) {
            return false;
        }
        hh3 hh3Var = (hh3) obj;
        return this.a.equals(hh3Var.a) && this.b.equals(hh3Var.b);
    }

    public String getDatabaseId() {
        return this.b;
    }

    public String getProjectId() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        return "DatabaseId(" + this.a + ", " + this.b + wja.d;
    }

    @Override // java.lang.Comparable
    public int compareTo(@kya hh3 hh3Var) {
        int iCompareTo = this.a.compareTo(hh3Var.a);
        return iCompareTo != 0 ? iCompareTo : this.b.compareTo(hh3Var.b);
    }
}
