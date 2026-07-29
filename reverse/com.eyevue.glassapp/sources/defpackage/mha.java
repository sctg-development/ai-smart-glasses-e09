package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class mha extends nq6<mha, b> implements nha {
    public static final int CURRENCY_CODE_FIELD_NUMBER = 1;
    private static final mha DEFAULT_INSTANCE;
    public static final int NANOS_FIELD_NUMBER = 3;
    private static volatile y0c<mha> PARSER = null;
    public static final int UNITS_FIELD_NUMBER = 2;
    private String currencyCode_ = "";
    private int nanos_;
    private long units_;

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

    public static final class b extends nq6.b<mha, b> implements nha {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearCurrencyCode() {
            e();
            ((mha) this.b).clearCurrencyCode();
            return this;
        }

        public b clearNanos() {
            e();
            ((mha) this.b).clearNanos();
            return this;
        }

        public b clearUnits() {
            e();
            ((mha) this.b).clearUnits();
            return this;
        }

        @Override // defpackage.nha
        public String getCurrencyCode() {
            return ((mha) this.b).getCurrencyCode();
        }

        @Override // defpackage.nha
        public ui1 getCurrencyCodeBytes() {
            return ((mha) this.b).getCurrencyCodeBytes();
        }

        @Override // defpackage.nha
        public int getNanos() {
            return ((mha) this.b).getNanos();
        }

        @Override // defpackage.nha
        public long getUnits() {
            return ((mha) this.b).getUnits();
        }

        public b setCurrencyCode(String str) {
            e();
            ((mha) this.b).setCurrencyCode(str);
            return this;
        }

        public b setCurrencyCodeBytes(ui1 ui1Var) {
            e();
            ((mha) this.b).setCurrencyCodeBytes(ui1Var);
            return this;
        }

        public b setNanos(int i) {
            e();
            ((mha) this.b).setNanos(i);
            return this;
        }

        public b setUnits(long j) {
            e();
            ((mha) this.b).setUnits(j);
            return this;
        }

        private b() {
            super(mha.DEFAULT_INSTANCE);
        }
    }

    static {
        mha mhaVar = new mha();
        DEFAULT_INSTANCE = mhaVar;
        nq6.h0(mha.class, mhaVar);
    }

    private mha() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCurrencyCode() {
        this.currencyCode_ = getDefaultInstance().getCurrencyCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNanos() {
        this.nanos_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUnits() {
        this.units_ = 0L;
    }

    public static mha getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static mha parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (mha) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static mha parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (mha) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<mha> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurrencyCode(String str) {
        str.getClass();
        this.currencyCode_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCurrencyCodeBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.currencyCode_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNanos(int i) {
        this.nanos_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUnits(long j) {
        this.units_ = j;
    }

    @Override // defpackage.nha
    public String getCurrencyCode() {
        return this.currencyCode_;
    }

    @Override // defpackage.nha
    public ui1 getCurrencyCodeBytes() {
        return ui1.copyFromUtf8(this.currencyCode_);
    }

    @Override // defpackage.nha
    public int getNanos() {
        return this.nanos_;
    }

    @Override // defpackage.nha
    public long getUnits() {
        return this.units_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new mha();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0002\u0003\u0004", new Object[]{"currencyCode_", "units_", "nanos_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<mha> cVar = PARSER;
                if (cVar == null) {
                    synchronized (mha.class) {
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

    public static b newBuilder(mha mhaVar) {
        return DEFAULT_INSTANCE.o(mhaVar);
    }

    public static mha parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (mha) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static mha parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (mha) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static mha parseFrom(ui1 ui1Var) throws j18 {
        return (mha) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static mha parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (mha) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static mha parseFrom(byte[] bArr) throws j18 {
        return (mha) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static mha parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (mha) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static mha parseFrom(InputStream inputStream) throws IOException {
        return (mha) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static mha parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (mha) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static mha parseFrom(o42 o42Var) throws IOException {
        return (mha) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static mha parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (mha) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
