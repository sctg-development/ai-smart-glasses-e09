package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class rmg {
    public static final rmg b = new b().build();
    public static final int c = 5;
    public final int a;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && rmg.class == obj.getClass() && this.a == ((rmg) obj).a;
    }

    public int getMaxAttempts() {
        return this.a;
    }

    public int hashCode() {
        return this.a;
    }

    public String toString() {
        return "TransactionOptions{maxAttempts=" + this.a + '}';
    }

    public static final class b {
        public int a;

        public b() {
            this.a = 5;
        }

        @kya
        public rmg build() {
            return new rmg(this.a);
        }

        @kya
        public b setMaxAttempts(int i) {
            if (i < 1) {
                throw new IllegalArgumentException("Max attempts must be at least 1");
            }
            this.a = i;
            return this;
        }

        public b(@kya rmg rmgVar) {
            this.a = 5;
            this.a = rmgVar.a;
        }
    }

    private rmg(int i) {
        this.a = i;
    }
}
