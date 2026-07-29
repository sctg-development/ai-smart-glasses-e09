package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class mg0 extends nq6<mg0, b> implements ng0 {
    private static final mg0 DEFAULT_INSTANCE;
    private static volatile y0c<mg0> PARSER = null;
    public static final int PRINCIPAL_EMAIL_FIELD_NUMBER = 1;
    private String principalEmail_ = "";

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

    public static final class b extends nq6.b<mg0, b> implements ng0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearPrincipalEmail() {
            e();
            ((mg0) this.b).clearPrincipalEmail();
            return this;
        }

        @Override // defpackage.ng0
        public String getPrincipalEmail() {
            return ((mg0) this.b).getPrincipalEmail();
        }

        @Override // defpackage.ng0
        public ui1 getPrincipalEmailBytes() {
            return ((mg0) this.b).getPrincipalEmailBytes();
        }

        public b setPrincipalEmail(String str) {
            e();
            ((mg0) this.b).setPrincipalEmail(str);
            return this;
        }

        public b setPrincipalEmailBytes(ui1 ui1Var) {
            e();
            ((mg0) this.b).setPrincipalEmailBytes(ui1Var);
            return this;
        }

        private b() {
            super(mg0.DEFAULT_INSTANCE);
        }
    }

    static {
        mg0 mg0Var = new mg0();
        DEFAULT_INSTANCE = mg0Var;
        nq6.h0(mg0.class, mg0Var);
    }

    private mg0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPrincipalEmail() {
        this.principalEmail_ = getDefaultInstance().getPrincipalEmail();
    }

    public static mg0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static mg0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (mg0) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static mg0 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (mg0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<mg0> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPrincipalEmail(String str) {
        str.getClass();
        this.principalEmail_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPrincipalEmailBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.principalEmail_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.ng0
    public String getPrincipalEmail() {
        return this.principalEmail_;
    }

    @Override // defpackage.ng0
    public ui1 getPrincipalEmailBytes() {
        return ui1.copyFromUtf8(this.principalEmail_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new mg0();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"principalEmail_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<mg0> cVar = PARSER;
                if (cVar == null) {
                    synchronized (mg0.class) {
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

    public static b newBuilder(mg0 mg0Var) {
        return DEFAULT_INSTANCE.o(mg0Var);
    }

    public static mg0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (mg0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static mg0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (mg0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static mg0 parseFrom(ui1 ui1Var) throws j18 {
        return (mg0) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static mg0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (mg0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static mg0 parseFrom(byte[] bArr) throws j18 {
        return (mg0) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static mg0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (mg0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static mg0 parseFrom(InputStream inputStream) throws IOException {
        return (mg0) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static mg0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (mg0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static mg0 parseFrom(o42 o42Var) throws IOException {
        return (mg0) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static mg0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (mg0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
