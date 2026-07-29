package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class sd0 {
    public static final sd0 d = new b().build();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public static final class b {
        public boolean a;
        public boolean b;
        public boolean c;

        public b() {
        }

        public sd0 build() {
            if (this.a || !(this.b || this.c)) {
                return new sd0(this);
            }
            throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
        }

        @vn1
        public b setIsFormatSupported(boolean z) {
            this.a = z;
            return this;
        }

        @vn1
        public b setIsGaplessSupported(boolean z) {
            this.b = z;
            return this;
        }

        @vn1
        public b setIsSpeedChangeSupported(boolean z) {
            this.c = z;
            return this;
        }

        public b(sd0 sd0Var) {
            this.a = sd0Var.a;
            this.b = sd0Var.b;
            this.c = sd0Var.c;
        }
    }

    public b buildUpon() {
        return new b(this);
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sd0.class != obj.getClass()) {
            return false;
        }
        sd0 sd0Var = (sd0) obj;
        return this.a == sd0Var.a && this.b == sd0Var.b && this.c == sd0Var.c;
    }

    public int hashCode() {
        return ((this.a ? 1 : 0) << 2) + ((this.b ? 1 : 0) << 1) + (this.c ? 1 : 0);
    }

    private sd0(b bVar) {
        this.a = bVar.a;
        this.b = bVar.b;
        this.c = bVar.c;
    }
}
