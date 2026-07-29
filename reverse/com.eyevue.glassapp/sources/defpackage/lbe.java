package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface lbe {

    public static final class a {
        public final nbe a;
        public final nbe b;

        public a(nbe nbeVar) {
            this(nbeVar, nbeVar);
        }

        public boolean equals(@l1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.a.equals(aVar.a) && this.b.equals(aVar.b);
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(this.a);
            if (this.a.equals(this.b)) {
                str = "";
            } else {
                str = ", " + this.b;
            }
            sb.append(str);
            sb.append("]");
            return sb.toString();
        }

        public a(nbe nbeVar, nbe nbeVar2) {
            this.a = (nbe) r80.checkNotNull(nbeVar);
            this.b = (nbe) r80.checkNotNull(nbeVar2);
        }
    }

    public static class b implements lbe {
        public final long d;
        public final a e;

        public b(long j) {
            this(j, 0L);
        }

        @Override // defpackage.lbe
        public long getDurationUs() {
            return this.d;
        }

        @Override // defpackage.lbe
        public a getSeekPoints(long j) {
            return this.e;
        }

        @Override // defpackage.lbe
        public boolean isSeekable() {
            return false;
        }

        public b(long j, long j2) {
            this.d = j;
            this.e = new a(j2 == 0 ? nbe.c : new nbe(0L, j2));
        }
    }

    long getDurationUs();

    a getSeekPoints(long j);

    boolean isSeekable();
}
