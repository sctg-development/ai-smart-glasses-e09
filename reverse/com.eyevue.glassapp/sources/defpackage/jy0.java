package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class jy0 extends nq6<jy0, b> implements ky0 {
    private static final jy0 DEFAULT_INSTANCE;
    private static volatile y0c<jy0> PARSER = null;
    public static final int TRANSACTION_FIELD_NUMBER = 1;
    private ui1 transaction_ = ui1.e;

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

    public static final class b extends nq6.b<jy0, b> implements ky0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearTransaction() {
            e();
            ((jy0) this.b).clearTransaction();
            return this;
        }

        @Override // defpackage.ky0
        public ui1 getTransaction() {
            return ((jy0) this.b).getTransaction();
        }

        public b setTransaction(ui1 ui1Var) {
            e();
            ((jy0) this.b).setTransaction(ui1Var);
            return this;
        }

        private b() {
            super(jy0.DEFAULT_INSTANCE);
        }
    }

    static {
        jy0 jy0Var = new jy0();
        DEFAULT_INSTANCE = jy0Var;
        nq6.h0(jy0.class, jy0Var);
    }

    private jy0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTransaction() {
        this.transaction_ = getDefaultInstance().getTransaction();
    }

    public static jy0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static jy0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (jy0) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static jy0 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (jy0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<jy0> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTransaction(ui1 ui1Var) {
        ui1Var.getClass();
        this.transaction_ = ui1Var;
    }

    @Override // defpackage.ky0
    public ui1 getTransaction() {
        return this.transaction_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new jy0();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\n", new Object[]{"transaction_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<jy0> cVar = PARSER;
                if (cVar == null) {
                    synchronized (jy0.class) {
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

    public static b newBuilder(jy0 jy0Var) {
        return DEFAULT_INSTANCE.o(jy0Var);
    }

    public static jy0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (jy0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static jy0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (jy0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static jy0 parseFrom(ui1 ui1Var) throws j18 {
        return (jy0) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static jy0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (jy0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static jy0 parseFrom(byte[] bArr) throws j18 {
        return (jy0) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static jy0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (jy0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static jy0 parseFrom(InputStream inputStream) throws IOException {
        return (jy0) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static jy0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (jy0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static jy0 parseFrom(o42 o42Var) throws IOException {
        return (jy0) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static jy0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (jy0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
