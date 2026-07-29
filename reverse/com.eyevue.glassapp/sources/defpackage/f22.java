package defpackage;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/2861")
@e9g
public abstract class f22 extends vif {
    public static final bm1.c<Long> a = bm1.c.create("io.grpc.ClientStreamTracer.NAME_RESOLUTION_DELAYED");

    public static abstract class a {
        public f22 newClientStreamTracer(b bVar, bda bdaVar) {
            throw new UnsupportedOperationException("Not implemented");
        }
    }

    @h55("https://github.com/grpc/grpc-java/issues/2861")
    public static final class b {
        public final bm1 a;
        public final int b;
        public final boolean c;

        public static final class a {
            public bm1 a = bm1.k;
            public int b;
            public boolean c;

            public b build() {
                return new b(this.a, this.b, this.c);
            }

            public a setCallOptions(bm1 bm1Var) {
                this.a = (bm1) bqc.checkNotNull(bm1Var, "callOptions cannot be null");
                return this;
            }

            public a setIsTransparentRetry(boolean z) {
                this.c = z;
                return this;
            }

            public a setPreviousAttempts(int i) {
                this.b = i;
                return this;
            }
        }

        public b(bm1 bm1Var, int i, boolean z) {
            this.a = (bm1) bqc.checkNotNull(bm1Var, "callOptions");
            this.b = i;
            this.c = z;
        }

        public static a newBuilder() {
            return new a();
        }

        public bm1 getCallOptions() {
            return this.a;
        }

        public int getPreviousAttempts() {
            return this.b;
        }

        public boolean isTransparentRetry() {
            return this.c;
        }

        public a toBuilder() {
            return new a().setCallOptions(this.a).setPreviousAttempts(this.b).setIsTransparentRetry(this.c);
        }

        public String toString() {
            return tia.toStringHelper(this).add("callOptions", this.a).add("previousAttempts", this.b).add("isTransparentRetry", this.c).toString();
        }
    }

    public void createPendingStream() {
    }

    public void inboundHeaders() {
    }

    public void inboundTrailers(bda bdaVar) {
    }

    public void outboundHeaders() {
    }

    public void streamCreated(cc0 cc0Var, bda bdaVar) {
    }
}
