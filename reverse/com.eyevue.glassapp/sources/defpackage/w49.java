package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class w49 {
    public static final w49 c = new a().build();
    public final long a;
    public final b b;

    public static final class a {
        public long a = 0;
        public b b = b.REASON_UNKNOWN;

        public w49 build() {
            return new w49(this.a, this.b);
        }

        public a setEventsDroppedCount(long j) {
            this.a = j;
            return this;
        }

        public a setReason(b bVar) {
            this.b = bVar;
            return this;
        }
    }

    public enum b implements xyc {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);

        public final int a;

        b(int i) {
            this.a = i;
        }

        @Override // defpackage.xyc
        public int getNumber() {
            return this.a;
        }
    }

    public w49(long j, b bVar) {
        this.a = j;
        this.b = bVar;
    }

    public static w49 getDefaultInstance() {
        return c;
    }

    public static a newBuilder() {
        return new a();
    }

    @czc(tag = 1)
    public long getEventsDroppedCount() {
        return this.a;
    }

    @czc(tag = 3)
    public b getReason() {
        return this.b;
    }
}
