package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class nu0 extends nq6<nu0, b> implements ou0 {
    private static final nu0 DEFAULT_INSTANCE;
    public static final int FOUND_FIELD_NUMBER = 1;
    public static final int MISSING_FIELD_NUMBER = 2;
    private static volatile y0c<nu0> PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 4;
    public static final int TRANSACTION_FIELD_NUMBER = 3;
    private int bitField0_;
    private scg readTime_;
    private Object result_;
    private int resultCase_ = 0;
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

    public static final class b extends nq6.b<nu0, b> implements ou0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearFound() {
            e();
            ((nu0) this.b).clearFound();
            return this;
        }

        public b clearMissing() {
            e();
            ((nu0) this.b).clearMissing();
            return this;
        }

        public b clearReadTime() {
            e();
            ((nu0) this.b).clearReadTime();
            return this;
        }

        public b clearResult() {
            e();
            ((nu0) this.b).clearResult();
            return this;
        }

        public b clearTransaction() {
            e();
            ((nu0) this.b).clearTransaction();
            return this;
        }

        @Override // defpackage.ou0
        public qa4 getFound() {
            return ((nu0) this.b).getFound();
        }

        @Override // defpackage.ou0
        public String getMissing() {
            return ((nu0) this.b).getMissing();
        }

        @Override // defpackage.ou0
        public ui1 getMissingBytes() {
            return ((nu0) this.b).getMissingBytes();
        }

        @Override // defpackage.ou0
        public scg getReadTime() {
            return ((nu0) this.b).getReadTime();
        }

        @Override // defpackage.ou0
        public c getResultCase() {
            return ((nu0) this.b).getResultCase();
        }

        @Override // defpackage.ou0
        public ui1 getTransaction() {
            return ((nu0) this.b).getTransaction();
        }

        @Override // defpackage.ou0
        public boolean hasFound() {
            return ((nu0) this.b).hasFound();
        }

        @Override // defpackage.ou0
        public boolean hasMissing() {
            return ((nu0) this.b).hasMissing();
        }

        @Override // defpackage.ou0
        public boolean hasReadTime() {
            return ((nu0) this.b).hasReadTime();
        }

        public b mergeFound(qa4 qa4Var) {
            e();
            ((nu0) this.b).mergeFound(qa4Var);
            return this;
        }

        public b mergeReadTime(scg scgVar) {
            e();
            ((nu0) this.b).mergeReadTime(scgVar);
            return this;
        }

        public b setFound(qa4 qa4Var) {
            e();
            ((nu0) this.b).setFound(qa4Var);
            return this;
        }

        public b setMissing(String str) {
            e();
            ((nu0) this.b).setMissing(str);
            return this;
        }

        public b setMissingBytes(ui1 ui1Var) {
            e();
            ((nu0) this.b).setMissingBytes(ui1Var);
            return this;
        }

        public b setReadTime(scg scgVar) {
            e();
            ((nu0) this.b).setReadTime(scgVar);
            return this;
        }

        public b setTransaction(ui1 ui1Var) {
            e();
            ((nu0) this.b).setTransaction(ui1Var);
            return this;
        }

        private b() {
            super(nu0.DEFAULT_INSTANCE);
        }

        public b setFound(qa4.b bVar) {
            e();
            ((nu0) this.b).setFound(bVar.build());
            return this;
        }

        public b setReadTime(scg.b bVar) {
            e();
            ((nu0) this.b).setReadTime(bVar.build());
            return this;
        }
    }

    public enum c {
        FOUND(1),
        MISSING(2),
        RESULT_NOT_SET(0);

        public final int a;

        c(int i) {
            this.a = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return RESULT_NOT_SET;
            }
            if (i == 1) {
                return FOUND;
            }
            if (i != 2) {
                return null;
            }
            return MISSING;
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
        nu0 nu0Var = new nu0();
        DEFAULT_INSTANCE = nu0Var;
        nq6.h0(nu0.class, nu0Var);
    }

    private nu0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFound() {
        if (this.resultCase_ == 1) {
            this.resultCase_ = 0;
            this.result_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMissing() {
        if (this.resultCase_ == 2) {
            this.resultCase_ = 0;
            this.result_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReadTime() {
        this.readTime_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResult() {
        this.resultCase_ = 0;
        this.result_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTransaction() {
        this.transaction_ = getDefaultInstance().getTransaction();
    }

    public static nu0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeFound(qa4 qa4Var) {
        qa4Var.getClass();
        if (this.resultCase_ != 1 || this.result_ == qa4.getDefaultInstance()) {
            this.result_ = qa4Var;
        } else {
            this.result_ = qa4.newBuilder((qa4) this.result_).mergeFrom(qa4Var).buildPartial();
        }
        this.resultCase_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeReadTime(scg scgVar) {
        scgVar.getClass();
        scg scgVar2 = this.readTime_;
        if (scgVar2 == null || scgVar2 == scg.getDefaultInstance()) {
            this.readTime_ = scgVar;
        } else {
            this.readTime_ = scg.newBuilder(this.readTime_).mergeFrom(scgVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static nu0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (nu0) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static nu0 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (nu0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<nu0> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFound(qa4 qa4Var) {
        qa4Var.getClass();
        this.result_ = qa4Var;
        this.resultCase_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMissing(String str) {
        str.getClass();
        this.resultCase_ = 2;
        this.result_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMissingBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.result_ = ui1Var.toStringUtf8();
        this.resultCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReadTime(scg scgVar) {
        scgVar.getClass();
        this.readTime_ = scgVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTransaction(ui1 ui1Var) {
        ui1Var.getClass();
        this.transaction_ = ui1Var;
    }

    @Override // defpackage.ou0
    public qa4 getFound() {
        return this.resultCase_ == 1 ? (qa4) this.result_ : qa4.getDefaultInstance();
    }

    @Override // defpackage.ou0
    public String getMissing() {
        return this.resultCase_ == 2 ? (String) this.result_ : "";
    }

    @Override // defpackage.ou0
    public ui1 getMissingBytes() {
        return ui1.copyFromUtf8(this.resultCase_ == 2 ? (String) this.result_ : "");
    }

    @Override // defpackage.ou0
    public scg getReadTime() {
        scg scgVar = this.readTime_;
        return scgVar == null ? scg.getDefaultInstance() : scgVar;
    }

    @Override // defpackage.ou0
    public c getResultCase() {
        return c.forNumber(this.resultCase_);
    }

    @Override // defpackage.ou0
    public ui1 getTransaction() {
        return this.transaction_;
    }

    @Override // defpackage.ou0
    public boolean hasFound() {
        return this.resultCase_ == 1;
    }

    @Override // defpackage.ou0
    public boolean hasMissing() {
        return this.resultCase_ == 2;
    }

    @Override // defpackage.ou0
    public boolean hasReadTime() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new nu0();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002Ȼ\u0000\u0003\n\u0004ဉ\u0000", new Object[]{"result_", "resultCase_", "bitField0_", qa4.class, "transaction_", "readTime_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<nu0> cVar = PARSER;
                if (cVar == null) {
                    synchronized (nu0.class) {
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

    public static b newBuilder(nu0 nu0Var) {
        return DEFAULT_INSTANCE.o(nu0Var);
    }

    public static nu0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (nu0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static nu0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (nu0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static nu0 parseFrom(ui1 ui1Var) throws j18 {
        return (nu0) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static nu0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (nu0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static nu0 parseFrom(byte[] bArr) throws j18 {
        return (nu0) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static nu0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (nu0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static nu0 parseFrom(InputStream inputStream) throws IOException {
        return (nu0) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static nu0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (nu0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static nu0 parseFrom(o42 o42Var) throws IOException {
        return (nu0) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static nu0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (nu0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
