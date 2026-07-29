package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class zr6 extends nq6<zr6, b> implements as6 {
    private static final zr6 DEFAULT_INSTANCE;
    public static final int MASK_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0c<zr6> PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 5;
    public static final int TRANSACTION_FIELD_NUMBER = 3;
    private int bitField0_;
    private Object consistencySelector_;
    private gb4 mask_;
    private int consistencySelectorCase_ = 0;
    private String name_ = "";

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

    public static final class b extends nq6.b<zr6, b> implements as6 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearConsistencySelector() {
            e();
            ((zr6) this.b).clearConsistencySelector();
            return this;
        }

        public b clearMask() {
            e();
            ((zr6) this.b).clearMask();
            return this;
        }

        public b clearName() {
            e();
            ((zr6) this.b).clearName();
            return this;
        }

        public b clearReadTime() {
            e();
            ((zr6) this.b).clearReadTime();
            return this;
        }

        public b clearTransaction() {
            e();
            ((zr6) this.b).clearTransaction();
            return this;
        }

        @Override // defpackage.as6
        public c getConsistencySelectorCase() {
            return ((zr6) this.b).getConsistencySelectorCase();
        }

        @Override // defpackage.as6
        public gb4 getMask() {
            return ((zr6) this.b).getMask();
        }

        @Override // defpackage.as6
        public String getName() {
            return ((zr6) this.b).getName();
        }

        @Override // defpackage.as6
        public ui1 getNameBytes() {
            return ((zr6) this.b).getNameBytes();
        }

        @Override // defpackage.as6
        public scg getReadTime() {
            return ((zr6) this.b).getReadTime();
        }

        @Override // defpackage.as6
        public ui1 getTransaction() {
            return ((zr6) this.b).getTransaction();
        }

        @Override // defpackage.as6
        public boolean hasMask() {
            return ((zr6) this.b).hasMask();
        }

        @Override // defpackage.as6
        public boolean hasReadTime() {
            return ((zr6) this.b).hasReadTime();
        }

        @Override // defpackage.as6
        public boolean hasTransaction() {
            return ((zr6) this.b).hasTransaction();
        }

        public b mergeMask(gb4 gb4Var) {
            e();
            ((zr6) this.b).mergeMask(gb4Var);
            return this;
        }

        public b mergeReadTime(scg scgVar) {
            e();
            ((zr6) this.b).mergeReadTime(scgVar);
            return this;
        }

        public b setMask(gb4 gb4Var) {
            e();
            ((zr6) this.b).setMask(gb4Var);
            return this;
        }

        public b setName(String str) {
            e();
            ((zr6) this.b).setName(str);
            return this;
        }

        public b setNameBytes(ui1 ui1Var) {
            e();
            ((zr6) this.b).setNameBytes(ui1Var);
            return this;
        }

        public b setReadTime(scg scgVar) {
            e();
            ((zr6) this.b).setReadTime(scgVar);
            return this;
        }

        public b setTransaction(ui1 ui1Var) {
            e();
            ((zr6) this.b).setTransaction(ui1Var);
            return this;
        }

        private b() {
            super(zr6.DEFAULT_INSTANCE);
        }

        public b setMask(gb4.b bVar) {
            e();
            ((zr6) this.b).setMask(bVar.build());
            return this;
        }

        public b setReadTime(scg.b bVar) {
            e();
            ((zr6) this.b).setReadTime(bVar.build());
            return this;
        }
    }

    public enum c {
        TRANSACTION(3),
        READ_TIME(5),
        CONSISTENCYSELECTOR_NOT_SET(0);

        public final int a;

        c(int i) {
            this.a = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return CONSISTENCYSELECTOR_NOT_SET;
            }
            if (i == 3) {
                return TRANSACTION;
            }
            if (i != 5) {
                return null;
            }
            return READ_TIME;
        }

        public int getNumber() {
            return this.a;
        }

        @Deprecated
        public static c valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        zr6 zr6Var = new zr6();
        DEFAULT_INSTANCE = zr6Var;
        nq6.h0(zr6.class, zr6Var);
    }

    private zr6() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearConsistencySelector() {
        this.consistencySelectorCase_ = 0;
        this.consistencySelector_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMask() {
        this.mask_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReadTime() {
        if (this.consistencySelectorCase_ == 5) {
            this.consistencySelectorCase_ = 0;
            this.consistencySelector_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTransaction() {
        if (this.consistencySelectorCase_ == 3) {
            this.consistencySelectorCase_ = 0;
            this.consistencySelector_ = null;
        }
    }

    public static zr6 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeMask(gb4 gb4Var) {
        gb4Var.getClass();
        gb4 gb4Var2 = this.mask_;
        if (gb4Var2 == null || gb4Var2 == gb4.getDefaultInstance()) {
            this.mask_ = gb4Var;
        } else {
            this.mask_ = gb4.newBuilder(this.mask_).mergeFrom(gb4Var).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeReadTime(scg scgVar) {
        scgVar.getClass();
        if (this.consistencySelectorCase_ != 5 || this.consistencySelector_ == scg.getDefaultInstance()) {
            this.consistencySelector_ = scgVar;
        } else {
            this.consistencySelector_ = scg.newBuilder((scg) this.consistencySelector_).mergeFrom(scgVar).buildPartial();
        }
        this.consistencySelectorCase_ = 5;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static zr6 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (zr6) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static zr6 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (zr6) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<zr6> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMask(gb4 gb4Var) {
        gb4Var.getClass();
        this.mask_ = gb4Var;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.name_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReadTime(scg scgVar) {
        scgVar.getClass();
        this.consistencySelector_ = scgVar;
        this.consistencySelectorCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTransaction(ui1 ui1Var) {
        ui1Var.getClass();
        this.consistencySelectorCase_ = 3;
        this.consistencySelector_ = ui1Var;
    }

    @Override // defpackage.as6
    public c getConsistencySelectorCase() {
        return c.forNumber(this.consistencySelectorCase_);
    }

    @Override // defpackage.as6
    public gb4 getMask() {
        gb4 gb4Var = this.mask_;
        return gb4Var == null ? gb4.getDefaultInstance() : gb4Var;
    }

    @Override // defpackage.as6
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.as6
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.as6
    public scg getReadTime() {
        return this.consistencySelectorCase_ == 5 ? (scg) this.consistencySelector_ : scg.getDefaultInstance();
    }

    @Override // defpackage.as6
    public ui1 getTransaction() {
        return this.consistencySelectorCase_ == 3 ? (ui1) this.consistencySelector_ : ui1.e;
    }

    @Override // defpackage.as6
    public boolean hasMask() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.as6
    public boolean hasReadTime() {
        return this.consistencySelectorCase_ == 5;
    }

    @Override // defpackage.as6
    public boolean hasTransaction() {
        return this.consistencySelectorCase_ == 3;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new zr6();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003=\u0000\u0005<\u0000", new Object[]{"consistencySelector_", "consistencySelectorCase_", "bitField0_", "name_", "mask_", scg.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<zr6> cVar = PARSER;
                if (cVar == null) {
                    synchronized (zr6.class) {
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

    public static b newBuilder(zr6 zr6Var) {
        return DEFAULT_INSTANCE.o(zr6Var);
    }

    public static zr6 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (zr6) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static zr6 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (zr6) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static zr6 parseFrom(ui1 ui1Var) throws j18 {
        return (zr6) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static zr6 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (zr6) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static zr6 parseFrom(byte[] bArr) throws j18 {
        return (zr6) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static zr6 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (zr6) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static zr6 parseFrom(InputStream inputStream) throws IOException {
        return (zr6) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static zr6 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (zr6) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static zr6 parseFrom(o42 o42Var) throws IOException {
        return (zr6) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static zr6 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (zr6) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
