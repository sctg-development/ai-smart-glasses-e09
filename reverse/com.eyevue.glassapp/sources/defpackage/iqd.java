package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class iqd extends nq6<iqd, b> implements jqd {
    private static final iqd DEFAULT_INSTANCE;
    private static volatile y0c<iqd> PARSER = null;
    public static final int RETRY_DELAY_FIELD_NUMBER = 1;
    private int bitField0_;
    private cl4 retryDelay_;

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

    public static final class b extends nq6.b<iqd, b> implements jqd {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearRetryDelay() {
            e();
            ((iqd) this.b).clearRetryDelay();
            return this;
        }

        @Override // defpackage.jqd
        public cl4 getRetryDelay() {
            return ((iqd) this.b).getRetryDelay();
        }

        @Override // defpackage.jqd
        public boolean hasRetryDelay() {
            return ((iqd) this.b).hasRetryDelay();
        }

        public b mergeRetryDelay(cl4 cl4Var) {
            e();
            ((iqd) this.b).mergeRetryDelay(cl4Var);
            return this;
        }

        public b setRetryDelay(cl4 cl4Var) {
            e();
            ((iqd) this.b).setRetryDelay(cl4Var);
            return this;
        }

        private b() {
            super(iqd.DEFAULT_INSTANCE);
        }

        public b setRetryDelay(cl4.b bVar) {
            e();
            ((iqd) this.b).setRetryDelay(bVar.build());
            return this;
        }
    }

    static {
        iqd iqdVar = new iqd();
        DEFAULT_INSTANCE = iqdVar;
        nq6.h0(iqd.class, iqdVar);
    }

    private iqd() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRetryDelay() {
        this.retryDelay_ = null;
        this.bitField0_ &= -2;
    }

    public static iqd getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeRetryDelay(cl4 cl4Var) {
        cl4Var.getClass();
        cl4 cl4Var2 = this.retryDelay_;
        if (cl4Var2 == null || cl4Var2 == cl4.getDefaultInstance()) {
            this.retryDelay_ = cl4Var;
        } else {
            this.retryDelay_ = cl4.newBuilder(this.retryDelay_).mergeFrom(cl4Var).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static iqd parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (iqd) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static iqd parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (iqd) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<iqd> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRetryDelay(cl4 cl4Var) {
        cl4Var.getClass();
        this.retryDelay_ = cl4Var;
        this.bitField0_ |= 1;
    }

    @Override // defpackage.jqd
    public cl4 getRetryDelay() {
        cl4 cl4Var = this.retryDelay_;
        return cl4Var == null ? cl4.getDefaultInstance() : cl4Var;
    }

    @Override // defpackage.jqd
    public boolean hasRetryDelay() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new iqd();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "retryDelay_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<iqd> cVar = PARSER;
                if (cVar == null) {
                    synchronized (iqd.class) {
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

    public static b newBuilder(iqd iqdVar) {
        return DEFAULT_INSTANCE.o(iqdVar);
    }

    public static iqd parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (iqd) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static iqd parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (iqd) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static iqd parseFrom(ui1 ui1Var) throws j18 {
        return (iqd) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static iqd parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (iqd) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static iqd parseFrom(byte[] bArr) throws j18 {
        return (iqd) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static iqd parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (iqd) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static iqd parseFrom(InputStream inputStream) throws IOException {
        return (iqd) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static iqd parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (iqd) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static iqd parseFrom(o42 o42Var) throws IOException {
        return (iqd) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static iqd parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (iqd) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
