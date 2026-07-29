package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class o2b extends nq6<o2b, b> implements p2b {
    public static final int CANONICAL_SCOPES_FIELD_NUMBER = 1;
    private static final o2b DEFAULT_INSTANCE;
    private static volatile y0c<o2b> PARSER;
    private String canonicalScopes_ = "";

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[nq6.i.values().length];
            a = iArr;
            try {
                iArr[nq6.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[nq6.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[nq6.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[nq6.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[nq6.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[nq6.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[nq6.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class b extends nq6.b<o2b, b> implements p2b {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearCanonicalScopes() {
            e();
            ((o2b) this.b).clearCanonicalScopes();
            return this;
        }

        @Override // defpackage.p2b
        public String getCanonicalScopes() {
            return ((o2b) this.b).getCanonicalScopes();
        }

        @Override // defpackage.p2b
        public ui1 getCanonicalScopesBytes() {
            return ((o2b) this.b).getCanonicalScopesBytes();
        }

        public b setCanonicalScopes(String str) {
            e();
            ((o2b) this.b).setCanonicalScopes(str);
            return this;
        }

        public b setCanonicalScopesBytes(ui1 ui1Var) {
            e();
            ((o2b) this.b).setCanonicalScopesBytes(ui1Var);
            return this;
        }

        private b() {
            super(o2b.DEFAULT_INSTANCE);
        }
    }

    static {
        o2b o2bVar = new o2b();
        DEFAULT_INSTANCE = o2bVar;
        nq6.h0(o2b.class, o2bVar);
    }

    private o2b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCanonicalScopes() {
        this.canonicalScopes_ = getDefaultInstance().getCanonicalScopes();
    }

    public static o2b getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static o2b parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (o2b) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static o2b parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (o2b) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<o2b> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCanonicalScopes(String str) {
        str.getClass();
        this.canonicalScopes_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCanonicalScopesBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.canonicalScopes_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.p2b
    public String getCanonicalScopes() {
        return this.canonicalScopes_;
    }

    @Override // defpackage.p2b
    public ui1 getCanonicalScopesBytes() {
        return ui1.copyFromUtf8(this.canonicalScopes_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new o2b();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"canonicalScopes_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<o2b> cVar = PARSER;
                if (cVar == null) {
                    synchronized (o2b.class) {
                        try {
                            cVar = PARSER;
                            if (cVar == null) {
                                cVar = new nq6.c<>(DEFAULT_INSTANCE);
                                PARSER = cVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return cVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public static b newBuilder(o2b o2bVar) {
        return DEFAULT_INSTANCE.o(o2bVar);
    }

    public static o2b parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (o2b) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static o2b parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (o2b) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static o2b parseFrom(ui1 ui1Var) throws j18 {
        return (o2b) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static o2b parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (o2b) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static o2b parseFrom(byte[] bArr) throws j18 {
        return (o2b) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static o2b parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (o2b) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static o2b parseFrom(InputStream inputStream) throws IOException {
        return (o2b) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static o2b parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (o2b) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static o2b parseFrom(o42 o42Var) throws IOException {
        return (o2b) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static o2b parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (o2b) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
