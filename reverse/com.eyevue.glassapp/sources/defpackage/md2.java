package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class md2 {
    public static final String f = "...";
    public static final String g = "]";
    public static final String h = "[";
    public int a;
    public String b;
    public String c;
    public int d;
    public int e;

    public md2(int i, String str, String str2) {
        this.a = i;
        this.b = str;
        this.c = str2;
    }

    private boolean areStringsEqual() {
        return this.b.equals(this.c);
    }

    private String compactString(String str) {
        String str2 = "[" + str.substring(this.d, (str.length() - this.e) + 1) + "]";
        if (this.d > 0) {
            str2 = computeCommonPrefix() + str2;
        }
        if (this.e <= 0) {
            return str2;
        }
        return str2 + computeCommonSuffix();
    }

    private String computeCommonPrefix() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.d > this.a ? "..." : "");
        sb.append(this.b.substring(Math.max(0, this.d - this.a), this.d));
        return sb.toString();
    }

    private String computeCommonSuffix() {
        int iMin = Math.min((this.b.length() - this.e) + 1 + this.a, this.b.length());
        StringBuilder sb = new StringBuilder();
        String str = this.b;
        sb.append(str.substring((str.length() - this.e) + 1, iMin));
        sb.append((this.b.length() - this.e) + 1 < this.b.length() - this.a ? "..." : "");
        return sb.toString();
    }

    private void findCommonPrefix() {
        this.d = 0;
        int iMin = Math.min(this.b.length(), this.c.length());
        while (true) {
            int i = this.d;
            if (i >= iMin || this.b.charAt(i) != this.c.charAt(this.d)) {
                return;
            } else {
                this.d++;
            }
        }
    }

    private void findCommonSuffix() {
        int length = this.b.length() - 1;
        int length2 = this.c.length() - 1;
        while (true) {
            int i = this.d;
            if (length2 < i || length < i || this.b.charAt(length) != this.c.charAt(length2)) {
                break;
            }
            length2--;
            length--;
        }
        this.e = this.b.length() - length;
    }

    public String compact(String str) {
        if (this.b == null || this.c == null || areStringsEqual()) {
            return l80.format(str, this.b, this.c);
        }
        findCommonPrefix();
        findCommonSuffix();
        return l80.format(str, compactString(this.b), compactString(this.c));
    }
}
