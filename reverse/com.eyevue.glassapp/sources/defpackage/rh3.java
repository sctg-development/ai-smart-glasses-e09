package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class rh3 extends nq6<rh3, b> implements vh3 {
    public static final int DAY_FIELD_NUMBER = 3;
    private static final rh3 DEFAULT_INSTANCE;
    public static final int MONTH_FIELD_NUMBER = 2;
    private static volatile y0c<rh3> PARSER = null;
    public static final int YEAR_FIELD_NUMBER = 1;
    private int day_;
    private int month_;
    private int year_;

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

    public static final class b extends nq6.b<rh3, b> implements vh3 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearDay() {
            e();
            ((rh3) this.b).clearDay();
            return this;
        }

        public b clearMonth() {
            e();
            ((rh3) this.b).clearMonth();
            return this;
        }

        public b clearYear() {
            e();
            ((rh3) this.b).clearYear();
            return this;
        }

        @Override // defpackage.vh3
        public int getDay() {
            return ((rh3) this.b).getDay();
        }

        @Override // defpackage.vh3
        public int getMonth() {
            return ((rh3) this.b).getMonth();
        }

        @Override // defpackage.vh3
        public int getYear() {
            return ((rh3) this.b).getYear();
        }

        public b setDay(int i) {
            e();
            ((rh3) this.b).setDay(i);
            return this;
        }

        public b setMonth(int i) {
            e();
            ((rh3) this.b).setMonth(i);
            return this;
        }

        public b setYear(int i) {
            e();
            ((rh3) this.b).setYear(i);
            return this;
        }

        private b() {
            super(rh3.DEFAULT_INSTANCE);
        }
    }

    static {
        rh3 rh3Var = new rh3();
        DEFAULT_INSTANCE = rh3Var;
        nq6.h0(rh3.class, rh3Var);
    }

    private rh3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDay() {
        this.day_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMonth() {
        this.month_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearYear() {
        this.year_ = 0;
    }

    public static rh3 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static rh3 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (rh3) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static rh3 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (rh3) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<rh3> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDay(int i) {
        this.day_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMonth(int i) {
        this.month_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setYear(int i) {
        this.year_ = i;
    }

    @Override // defpackage.vh3
    public int getDay() {
        return this.day_;
    }

    @Override // defpackage.vh3
    public int getMonth() {
        return this.month_;
    }

    @Override // defpackage.vh3
    public int getYear() {
        return this.year_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new rh3();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004", new Object[]{"year_", "month_", "day_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<rh3> cVar = PARSER;
                if (cVar == null) {
                    synchronized (rh3.class) {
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

    public static b newBuilder(rh3 rh3Var) {
        return DEFAULT_INSTANCE.o(rh3Var);
    }

    public static rh3 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (rh3) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static rh3 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (rh3) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static rh3 parseFrom(ui1 ui1Var) throws j18 {
        return (rh3) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static rh3 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (rh3) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static rh3 parseFrom(byte[] bArr) throws j18 {
        return (rh3) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static rh3 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (rh3) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static rh3 parseFrom(InputStream inputStream) throws IOException {
        return (rh3) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static rh3 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (rh3) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static rh3 parseFrom(o42 o42Var) throws IOException {
        return (rh3) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static rh3 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (rh3) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
