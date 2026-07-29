package defpackage;

import java.io.InputStream;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes6.dex */
@ak7
public final class hea<ReqT, RespT> {
    public static final /* synthetic */ boolean k = false;
    public final d a;
    public final String b;

    @i1b
    public final String c;
    public final c<ReqT> d;
    public final c<RespT> e;

    @i1b
    public final Object f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final AtomicReferenceArray<Object> j;

    public static final class b<ReqT, RespT> {
        public c<ReqT> a;
        public c<RespT> b;
        public d c;
        public String d;
        public boolean e;
        public boolean f;
        public Object g;
        public boolean h;

        @aw1
        public hea<ReqT, RespT> build() {
            return new hea<>(this.c, this.d, this.a, this.b, this.g, this.e, this.f, this.h);
        }

        public b<ReqT, RespT> setFullMethodName(String str) {
            this.d = str;
            return this;
        }

        public b<ReqT, RespT> setIdempotent(boolean z) {
            this.e = z;
            if (!z) {
                this.f = false;
            }
            return this;
        }

        public b<ReqT, RespT> setRequestMarshaller(c<ReqT> cVar) {
            this.a = cVar;
            return this;
        }

        public b<ReqT, RespT> setResponseMarshaller(c<RespT> cVar) {
            this.b = cVar;
            return this;
        }

        public b<ReqT, RespT> setSafe(boolean z) {
            this.f = z;
            if (z) {
                this.e = true;
            }
            return this;
        }

        public b<ReqT, RespT> setSampledToLocalTracing(boolean z) {
            this.h = z;
            return this;
        }

        public b<ReqT, RespT> setSchemaDescriptor(@i1b Object obj) {
            this.g = obj;
            return this;
        }

        public b<ReqT, RespT> setType(d dVar) {
            this.c = dVar;
            return this;
        }

        private b() {
        }
    }

    public interface c<T> {
        T parse(InputStream inputStream);

        InputStream stream(T t);
    }

    public enum d {
        UNARY,
        CLIENT_STREAMING,
        SERVER_STREAMING,
        BIDI_STREAMING,
        UNKNOWN;

        public final boolean clientSendsOneMessage() {
            return this == UNARY || this == SERVER_STREAMING;
        }

        public final boolean serverSendsOneMessage() {
            return this == UNARY || this == CLIENT_STREAMING;
        }
    }

    @h55("https://github.com/grpc/grpc-java/issues/2222")
    public interface e<T> extends f<T> {
        @i1b
        T getMessagePrototype();
    }

    @h55("https://github.com/grpc/grpc-java/issues/2222")
    public interface f<T> extends c<T> {
        Class<T> getMessageClass();
    }

    @Deprecated
    public static <RequestT, ResponseT> hea<RequestT, ResponseT> create(d dVar, String str, c<RequestT> cVar, c<ResponseT> cVar2) {
        return new hea<>(dVar, str, cVar, cVar2, null, false, false, false);
    }

    @h55("https://github.com/grpc/grpc-java/issues/5635")
    @i1b
    public static String extractBareMethodName(String str) {
        int iLastIndexOf = ((String) bqc.checkNotNull(str, "fullMethodName")).lastIndexOf(47);
        if (iLastIndexOf == -1) {
            return null;
        }
        return str.substring(iLastIndexOf + 1);
    }

    @i1b
    public static String extractFullServiceName(String str) {
        int iLastIndexOf = ((String) bqc.checkNotNull(str, "fullMethodName")).lastIndexOf(47);
        if (iLastIndexOf == -1) {
            return null;
        }
        return str.substring(0, iLastIndexOf);
    }

    public static String generateFullMethodName(String str, String str2) {
        return ((String) bqc.checkNotNull(str, "fullServiceName")) + rc4.b + ((String) bqc.checkNotNull(str2, "methodName"));
    }

    @aw1
    public static <ReqT, RespT> b<ReqT, RespT> newBuilder() {
        return newBuilder(null, null);
    }

    public final Object a(int i) {
        return this.j.get(i);
    }

    public final void b(int i, Object obj) {
        this.j.lazySet(i, obj);
    }

    @h55("https://github.com/grpc/grpc-java/issues/5635")
    @i1b
    public String getBareMethodName() {
        return extractBareMethodName(this.b);
    }

    public String getFullMethodName() {
        return this.b;
    }

    public c<ReqT> getRequestMarshaller() {
        return this.d;
    }

    public c<RespT> getResponseMarshaller() {
        return this.e;
    }

    @i1b
    public Object getSchemaDescriptor() {
        return this.f;
    }

    @h55("https://github.com/grpc/grpc-java/issues/5635")
    @i1b
    public String getServiceName() {
        return this.c;
    }

    public d getType() {
        return this.a;
    }

    public boolean isIdempotent() {
        return this.g;
    }

    public boolean isSafe() {
        return this.h;
    }

    public boolean isSampledToLocalTracing() {
        return this.i;
    }

    public ReqT parseRequest(InputStream inputStream) {
        return this.d.parse(inputStream);
    }

    public RespT parseResponse(InputStream inputStream) {
        return this.e.parse(inputStream);
    }

    public InputStream streamRequest(ReqT reqt) {
        return this.d.stream(reqt);
    }

    public InputStream streamResponse(RespT respt) {
        return this.e.stream(respt);
    }

    @aw1
    public b<ReqT, RespT> toBuilder() {
        return (b<ReqT, RespT>) toBuilder(this.d, this.e);
    }

    public String toString() {
        return tia.toStringHelper(this).add("fullMethodName", this.b).add("type", this.a).add("idempotent", this.g).add("safe", this.h).add("sampledToLocalTracing", this.i).add("requestMarshaller", this.d).add("responseMarshaller", this.e).add("schemaDescriptor", this.f).omitNullValues().toString();
    }

    private hea(d dVar, String str, c<ReqT> cVar, c<RespT> cVar2, Object obj, boolean z, boolean z2, boolean z3) {
        this.j = new AtomicReferenceArray<>(2);
        this.a = (d) bqc.checkNotNull(dVar, "type");
        this.b = (String) bqc.checkNotNull(str, "fullMethodName");
        this.c = extractFullServiceName(str);
        this.d = (c) bqc.checkNotNull(cVar, "requestMarshaller");
        this.e = (c) bqc.checkNotNull(cVar2, "responseMarshaller");
        this.f = obj;
        this.g = z;
        this.h = z2;
        this.i = z3;
    }

    @aw1
    public static <ReqT, RespT> b<ReqT, RespT> newBuilder(c<ReqT> cVar, c<RespT> cVar2) {
        return new b().setRequestMarshaller(cVar).setResponseMarshaller(cVar2);
    }

    @aw1
    public <NewReqT, NewRespT> b<NewReqT, NewRespT> toBuilder(c<NewReqT> cVar, c<NewRespT> cVar2) {
        return newBuilder().setRequestMarshaller(cVar).setResponseMarshaller(cVar2).setType(this.a).setFullMethodName(this.b).setIdempotent(this.g).setSafe(this.h).setSampledToLocalTracing(this.i).setSchemaDescriptor(this.f);
    }
}
