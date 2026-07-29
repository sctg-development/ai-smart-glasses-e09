package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class od2 extends AssertionError {
    public static final int c = 20;
    private static final long serialVersionUID = 1;
    public String a;
    public String b;

    public static class b {
        public static final String d = "...";
        public static final String e = "]";
        public static final String f = "[";
        public final int a;
        public final String b;
        public final String c;

        public class a {
            public final String a;
            public final String b;

            private String extractDiff(String str) {
                return "[" + str.substring(this.a.length(), str.length() - this.b.length()) + "]";
            }

            public String actualDiff() {
                return extractDiff(b.this.c);
            }

            public String compactPrefix() {
                if (this.a.length() <= b.this.a) {
                    return this.a;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("...");
                String str = this.a;
                sb.append(str.substring(str.length() - b.this.a));
                return sb.toString();
            }

            public String compactSuffix() {
                if (this.b.length() <= b.this.a) {
                    return this.b;
                }
                return this.b.substring(0, b.this.a) + "...";
            }

            public String expectedDiff() {
                return extractDiff(b.this.b);
            }

            private a() {
                String strSharedPrefix = b.this.sharedPrefix();
                this.a = strSharedPrefix;
                this.b = b.this.sharedSuffix(strSharedPrefix);
            }
        }

        public b(int i, String str, String str2) {
            this.a = i;
            this.b = str;
            this.c = str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String sharedPrefix() {
            int iMin = Math.min(this.b.length(), this.c.length());
            for (int i = 0; i < iMin; i++) {
                if (this.b.charAt(i) != this.c.charAt(i)) {
                    return this.b.substring(0, i);
                }
            }
            return this.b.substring(0, iMin);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String sharedSuffix(String str) {
            int iMin = Math.min(this.b.length() - str.length(), this.c.length() - str.length()) - 1;
            int i = 0;
            while (i <= iMin) {
                String str2 = this.b;
                char cCharAt = str2.charAt((str2.length() - 1) - i);
                String str3 = this.c;
                if (cCharAt != str3.charAt((str3.length() - 1) - i)) {
                    break;
                }
                i++;
            }
            String str4 = this.b;
            return str4.substring(str4.length() - i);
        }

        public String compact(String str) {
            String str2;
            String str3 = this.b;
            if (str3 == null || (str2 = this.c) == null || str3.equals(str2)) {
                return m80.a(str, this.b, this.c);
            }
            a aVar = new a();
            String strCompactPrefix = aVar.compactPrefix();
            String strCompactSuffix = aVar.compactSuffix();
            return m80.a(str, strCompactPrefix + aVar.expectedDiff() + strCompactSuffix, strCompactPrefix + aVar.actualDiff() + strCompactSuffix);
        }
    }

    public od2(String str, String str2, String str3) {
        super(str);
        this.a = str2;
        this.b = str3;
    }

    public String getActual() {
        return this.b;
    }

    public String getExpected() {
        return this.a;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return new b(20, this.a, this.b).compact(super.getMessage());
    }
}
