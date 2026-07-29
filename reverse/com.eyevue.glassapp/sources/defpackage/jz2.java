package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class jz2 extends nq6<jz2, b> implements lz2 {
    private static final jz2 DEFAULT_INSTANCE;
    public static final int ENVIRONMENT_FIELD_NUMBER = 1;
    private static volatile y0c<jz2> PARSER;
    private String environment_ = "";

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

    public static final class b extends nq6.b<jz2, b> implements lz2 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearEnvironment() {
            e();
            ((jz2) this.b).clearEnvironment();
            return this;
        }

        @Override // defpackage.lz2
        public String getEnvironment() {
            return ((jz2) this.b).getEnvironment();
        }

        @Override // defpackage.lz2
        public ui1 getEnvironmentBytes() {
            return ((jz2) this.b).getEnvironmentBytes();
        }

        public b setEnvironment(String str) {
            e();
            ((jz2) this.b).setEnvironment(str);
            return this;
        }

        public b setEnvironmentBytes(ui1 ui1Var) {
            e();
            ((jz2) this.b).setEnvironmentBytes(ui1Var);
            return this;
        }

        private b() {
            super(jz2.DEFAULT_INSTANCE);
        }
    }

    static {
        jz2 jz2Var = new jz2();
        DEFAULT_INSTANCE = jz2Var;
        nq6.h0(jz2.class, jz2Var);
    }

    private jz2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEnvironment() {
        this.environment_ = getDefaultInstance().getEnvironment();
    }

    public static jz2 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static jz2 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (jz2) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static jz2 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (jz2) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<jz2> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEnvironment(String str) {
        str.getClass();
        this.environment_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEnvironmentBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.environment_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.lz2
    public String getEnvironment() {
        return this.environment_;
    }

    @Override // defpackage.lz2
    public ui1 getEnvironmentBytes() {
        return ui1.copyFromUtf8(this.environment_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new jz2();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"environment_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<jz2> cVar = PARSER;
                if (cVar == null) {
                    synchronized (jz2.class) {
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

    public static b newBuilder(jz2 jz2Var) {
        return DEFAULT_INSTANCE.o(jz2Var);
    }

    public static jz2 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (jz2) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static jz2 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (jz2) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static jz2 parseFrom(ui1 ui1Var) throws j18 {
        return (jz2) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static jz2 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (jz2) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static jz2 parseFrom(byte[] bArr) throws j18 {
        return (jz2) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static jz2 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (jz2) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static jz2 parseFrom(InputStream inputStream) throws IOException {
        return (jz2) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static jz2 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (jz2) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static jz2 parseFrom(o42 o42Var) throws IOException {
        return (jz2) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static jz2 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (jz2) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
