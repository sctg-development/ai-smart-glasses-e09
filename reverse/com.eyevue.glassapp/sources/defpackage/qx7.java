package defpackage;

/* JADX INFO: loaded from: classes6.dex */
@ex7
public abstract class qx7 {
    public static final cc0.c<qx7> a = cc0.c.create("internal:io.grpc.config-selector");

    public static final class b {
        public final fhf a;
        public final Object b;

        @i1b
        public s12 c;

        public static final class a {
            public Object a;
            public s12 b;

            public b build() {
                bqc.checkState(this.a != null, "config is not set");
                return new b(fhf.e, this.a, this.b);
            }

            public a setConfig(Object obj) {
                this.a = bqc.checkNotNull(obj, "config");
                return this;
            }

            public a setInterceptor(s12 s12Var) {
                this.b = (s12) bqc.checkNotNull(s12Var, "interceptor");
                return this;
            }

            private a() {
            }
        }

        public static b forError(fhf fhfVar) {
            bqc.checkArgument(!fhfVar.isOk(), "status is OK");
            return new b(fhfVar, null, null);
        }

        public static a newBuilder() {
            return new a();
        }

        public Object getConfig() {
            return this.b;
        }

        @i1b
        public s12 getInterceptor() {
            return this.c;
        }

        public fhf getStatus() {
            return this.a;
        }

        private b(fhf fhfVar, Object obj, s12 s12Var) {
            this.a = (fhf) bqc.checkNotNull(fhfVar, "status");
            this.b = obj;
            this.c = s12Var;
        }
    }

    public abstract b selectConfig(xy8.h hVar);
}
