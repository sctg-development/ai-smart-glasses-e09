package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class v61 extends nq6<v61, b> implements w61 {
    public static final int BITS_FIELD_NUMBER = 1;
    private static final v61 DEFAULT_INSTANCE;
    public static final int HASH_COUNT_FIELD_NUMBER = 2;
    private static volatile y0c<v61> PARSER;
    private int bitField0_;
    private a11 bits_;
    private int hashCount_;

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

    public static final class b extends nq6.b<v61, b> implements w61 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearBits() {
            e();
            ((v61) this.b).clearBits();
            return this;
        }

        public b clearHashCount() {
            e();
            ((v61) this.b).clearHashCount();
            return this;
        }

        @Override // defpackage.w61
        public a11 getBits() {
            return ((v61) this.b).getBits();
        }

        @Override // defpackage.w61
        public int getHashCount() {
            return ((v61) this.b).getHashCount();
        }

        @Override // defpackage.w61
        public boolean hasBits() {
            return ((v61) this.b).hasBits();
        }

        public b mergeBits(a11 a11Var) {
            e();
            ((v61) this.b).mergeBits(a11Var);
            return this;
        }

        public b setBits(a11 a11Var) {
            e();
            ((v61) this.b).setBits(a11Var);
            return this;
        }

        public b setHashCount(int i) {
            e();
            ((v61) this.b).setHashCount(i);
            return this;
        }

        private b() {
            super(v61.DEFAULT_INSTANCE);
        }

        public b setBits(a11.b bVar) {
            e();
            ((v61) this.b).setBits(bVar.build());
            return this;
        }
    }

    static {
        v61 v61Var = new v61();
        DEFAULT_INSTANCE = v61Var;
        nq6.h0(v61.class, v61Var);
    }

    private v61() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBits() {
        this.bits_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHashCount() {
        this.hashCount_ = 0;
    }

    public static v61 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeBits(a11 a11Var) {
        a11Var.getClass();
        a11 a11Var2 = this.bits_;
        if (a11Var2 == null || a11Var2 == a11.getDefaultInstance()) {
            this.bits_ = a11Var;
        } else {
            this.bits_ = a11.newBuilder(this.bits_).mergeFrom(a11Var).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static v61 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (v61) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static v61 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (v61) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<v61> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBits(a11 a11Var) {
        a11Var.getClass();
        this.bits_ = a11Var;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHashCount(int i) {
        this.hashCount_ = i;
    }

    @Override // defpackage.w61
    public a11 getBits() {
        a11 a11Var = this.bits_;
        return a11Var == null ? a11.getDefaultInstance() : a11Var;
    }

    @Override // defpackage.w61
    public int getHashCount() {
        return this.hashCount_;
    }

    @Override // defpackage.w61
    public boolean hasBits() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new v61();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002\u0004", new Object[]{"bitField0_", "bits_", "hashCount_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<v61> cVar = PARSER;
                if (cVar == null) {
                    synchronized (v61.class) {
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

    public static b newBuilder(v61 v61Var) {
        return DEFAULT_INSTANCE.o(v61Var);
    }

    public static v61 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (v61) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static v61 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (v61) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static v61 parseFrom(ui1 ui1Var) throws j18 {
        return (v61) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static v61 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (v61) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static v61 parseFrom(byte[] bArr) throws j18 {
        return (v61) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static v61 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (v61) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static v61 parseFrom(InputStream inputStream) throws IOException {
        return (v61) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static v61 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (v61) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static v61 parseFrom(o42 o42Var) throws IOException {
        return (v61) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static v61 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (v61) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
