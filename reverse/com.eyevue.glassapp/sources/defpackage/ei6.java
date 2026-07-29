package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class ei6 extends nq6<ei6, b> implements fi6 {
    private static final ei6 DEFAULT_INSTANCE;
    public static final int DENOMINATOR_FIELD_NUMBER = 2;
    public static final int NUMERATOR_FIELD_NUMBER = 1;
    private static volatile y0c<ei6> PARSER;
    private long denominator_;
    private long numerator_;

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

    public static final class b extends nq6.b<ei6, b> implements fi6 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearDenominator() {
            e();
            ((ei6) this.b).clearDenominator();
            return this;
        }

        public b clearNumerator() {
            e();
            ((ei6) this.b).clearNumerator();
            return this;
        }

        @Override // defpackage.fi6
        public long getDenominator() {
            return ((ei6) this.b).getDenominator();
        }

        @Override // defpackage.fi6
        public long getNumerator() {
            return ((ei6) this.b).getNumerator();
        }

        public b setDenominator(long j) {
            e();
            ((ei6) this.b).setDenominator(j);
            return this;
        }

        public b setNumerator(long j) {
            e();
            ((ei6) this.b).setNumerator(j);
            return this;
        }

        private b() {
            super(ei6.DEFAULT_INSTANCE);
        }
    }

    static {
        ei6 ei6Var = new ei6();
        DEFAULT_INSTANCE = ei6Var;
        nq6.h0(ei6.class, ei6Var);
    }

    private ei6() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDenominator() {
        this.denominator_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNumerator() {
        this.numerator_ = 0L;
    }

    public static ei6 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static ei6 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ei6) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static ei6 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (ei6) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<ei6> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDenominator(long j) {
        this.denominator_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNumerator(long j) {
        this.numerator_ = j;
    }

    @Override // defpackage.fi6
    public long getDenominator() {
        return this.denominator_;
    }

    @Override // defpackage.fi6
    public long getNumerator() {
        return this.numerator_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new ei6();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0002", new Object[]{"numerator_", "denominator_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<ei6> cVar = PARSER;
                if (cVar == null) {
                    synchronized (ei6.class) {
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

    public static b newBuilder(ei6 ei6Var) {
        return DEFAULT_INSTANCE.o(ei6Var);
    }

    public static ei6 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ei6) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ei6 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (ei6) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static ei6 parseFrom(ui1 ui1Var) throws j18 {
        return (ei6) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static ei6 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (ei6) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static ei6 parseFrom(byte[] bArr) throws j18 {
        return (ei6) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static ei6 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (ei6) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static ei6 parseFrom(InputStream inputStream) throws IOException {
        return (ei6) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static ei6 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ei6) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ei6 parseFrom(o42 o42Var) throws IOException {
        return (ei6) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static ei6 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (ei6) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
