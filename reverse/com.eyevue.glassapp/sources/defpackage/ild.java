package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ild {
    public final yb7 a;
    public final c67 b;

    public static class b {
        public yb7 a;
        public c67.b b = new c67.b();

        public ild build() {
            if (this.a != null) {
                return new ild(this);
            }
            throw new IllegalStateException("url == null");
        }

        public b header(String str, String str2) {
            this.b.set(str, str2);
            return this;
        }

        public b url(yb7 yb7Var) {
            if (yb7Var == null) {
                throw new IllegalArgumentException("url == null");
            }
            this.a = yb7Var;
            return this;
        }
    }

    public c67 headers() {
        return this.b;
    }

    public yb7 httpUrl() {
        return this.a;
    }

    public b newBuilder() {
        return new b();
    }

    public String toString() {
        return "Request{url=" + this.a + '}';
    }

    private ild(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b.build();
    }
}
