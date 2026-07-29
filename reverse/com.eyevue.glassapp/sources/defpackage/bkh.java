package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class bkh extends nq6<bkh, b> implements ckh {
    private static final bkh DEFAULT_INSTANCE;
    public static final int HIGH_FIELD_NUMBER = 2;
    public static final int LOW_FIELD_NUMBER = 1;
    private static volatile y0c<bkh> PARSER;
    private int bitField0_;
    private ph8 high_;
    private ph8 low_;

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

    public static final class b extends nq6.b<bkh, b> implements ckh {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearHigh() {
            e();
            ((bkh) this.b).clearHigh();
            return this;
        }

        public b clearLow() {
            e();
            ((bkh) this.b).clearLow();
            return this;
        }

        @Override // defpackage.ckh
        public ph8 getHigh() {
            return ((bkh) this.b).getHigh();
        }

        @Override // defpackage.ckh
        public ph8 getLow() {
            return ((bkh) this.b).getLow();
        }

        @Override // defpackage.ckh
        public boolean hasHigh() {
            return ((bkh) this.b).hasHigh();
        }

        @Override // defpackage.ckh
        public boolean hasLow() {
            return ((bkh) this.b).hasLow();
        }

        public b mergeHigh(ph8 ph8Var) {
            e();
            ((bkh) this.b).mergeHigh(ph8Var);
            return this;
        }

        public b mergeLow(ph8 ph8Var) {
            e();
            ((bkh) this.b).mergeLow(ph8Var);
            return this;
        }

        public b setHigh(ph8 ph8Var) {
            e();
            ((bkh) this.b).setHigh(ph8Var);
            return this;
        }

        public b setLow(ph8 ph8Var) {
            e();
            ((bkh) this.b).setLow(ph8Var);
            return this;
        }

        private b() {
            super(bkh.DEFAULT_INSTANCE);
        }

        public b setHigh(ph8.b bVar) {
            e();
            ((bkh) this.b).setHigh(bVar.build());
            return this;
        }

        public b setLow(ph8.b bVar) {
            e();
            ((bkh) this.b).setLow(bVar.build());
            return this;
        }
    }

    static {
        bkh bkhVar = new bkh();
        DEFAULT_INSTANCE = bkhVar;
        nq6.h0(bkh.class, bkhVar);
    }

    private bkh() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHigh() {
        this.high_ = null;
        this.bitField0_ &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLow() {
        this.low_ = null;
        this.bitField0_ &= -2;
    }

    public static bkh getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeHigh(ph8 ph8Var) {
        ph8Var.getClass();
        ph8 ph8Var2 = this.high_;
        if (ph8Var2 == null || ph8Var2 == ph8.getDefaultInstance()) {
            this.high_ = ph8Var;
        } else {
            this.high_ = ph8.newBuilder(this.high_).mergeFrom(ph8Var).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeLow(ph8 ph8Var) {
        ph8Var.getClass();
        ph8 ph8Var2 = this.low_;
        if (ph8Var2 == null || ph8Var2 == ph8.getDefaultInstance()) {
            this.low_ = ph8Var;
        } else {
            this.low_ = ph8.newBuilder(this.low_).mergeFrom(ph8Var).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static bkh parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (bkh) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static bkh parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (bkh) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<bkh> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHigh(ph8 ph8Var) {
        ph8Var.getClass();
        this.high_ = ph8Var;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLow(ph8 ph8Var) {
        ph8Var.getClass();
        this.low_ = ph8Var;
        this.bitField0_ |= 1;
    }

    @Override // defpackage.ckh
    public ph8 getHigh() {
        ph8 ph8Var = this.high_;
        return ph8Var == null ? ph8.getDefaultInstance() : ph8Var;
    }

    @Override // defpackage.ckh
    public ph8 getLow() {
        ph8 ph8Var = this.low_;
        return ph8Var == null ? ph8.getDefaultInstance() : ph8Var;
    }

    @Override // defpackage.ckh
    public boolean hasHigh() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // defpackage.ckh
    public boolean hasLow() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new bkh();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"bitField0_", "low_", "high_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<bkh> cVar = PARSER;
                if (cVar == null) {
                    synchronized (bkh.class) {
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

    public static b newBuilder(bkh bkhVar) {
        return DEFAULT_INSTANCE.o(bkhVar);
    }

    public static bkh parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (bkh) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static bkh parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (bkh) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static bkh parseFrom(ui1 ui1Var) throws j18 {
        return (bkh) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static bkh parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (bkh) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static bkh parseFrom(byte[] bArr) throws j18 {
        return (bkh) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static bkh parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (bkh) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static bkh parseFrom(InputStream inputStream) throws IOException {
        return (bkh) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static bkh parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (bkh) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static bkh parseFrom(o42 o42Var) throws IOException {
        return (bkh) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static bkh parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (bkh) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
