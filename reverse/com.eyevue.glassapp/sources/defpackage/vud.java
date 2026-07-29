package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class vud extends nq6<vud, b> implements wud {
    private static final vud DEFAULT_INSTANCE;
    public static final int DOCUMENT_FIELD_NUMBER = 1;
    private static volatile y0c<vud> PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 3;
    public static final int SKIPPED_RESULTS_FIELD_NUMBER = 4;
    public static final int TRANSACTION_FIELD_NUMBER = 2;
    private int bitField0_;
    private qa4 document_;
    private scg readTime_;
    private int skippedResults_;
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

    public static final class b extends nq6.b<vud, b> implements wud {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearDocument() {
            e();
            ((vud) this.b).clearDocument();
            return this;
        }

        public b clearReadTime() {
            e();
            ((vud) this.b).clearReadTime();
            return this;
        }

        public b clearSkippedResults() {
            e();
            ((vud) this.b).clearSkippedResults();
            return this;
        }

        public b clearTransaction() {
            e();
            ((vud) this.b).clearTransaction();
            return this;
        }

        @Override // defpackage.wud
        public qa4 getDocument() {
            return ((vud) this.b).getDocument();
        }

        @Override // defpackage.wud
        public scg getReadTime() {
            return ((vud) this.b).getReadTime();
        }

        @Override // defpackage.wud
        public int getSkippedResults() {
            return ((vud) this.b).getSkippedResults();
        }

        @Override // defpackage.wud
        public ui1 getTransaction() {
            return ((vud) this.b).getTransaction();
        }

        @Override // defpackage.wud
        public boolean hasDocument() {
            return ((vud) this.b).hasDocument();
        }

        @Override // defpackage.wud
        public boolean hasReadTime() {
            return ((vud) this.b).hasReadTime();
        }

        public b mergeDocument(qa4 qa4Var) {
            e();
            ((vud) this.b).mergeDocument(qa4Var);
            return this;
        }

        public b mergeReadTime(scg scgVar) {
            e();
            ((vud) this.b).mergeReadTime(scgVar);
            return this;
        }

        public b setDocument(qa4 qa4Var) {
            e();
            ((vud) this.b).setDocument(qa4Var);
            return this;
        }

        public b setReadTime(scg scgVar) {
            e();
            ((vud) this.b).setReadTime(scgVar);
            return this;
        }

        public b setSkippedResults(int i) {
            e();
            ((vud) this.b).setSkippedResults(i);
            return this;
        }

        public b setTransaction(ui1 ui1Var) {
            e();
            ((vud) this.b).setTransaction(ui1Var);
            return this;
        }

        private b() {
            super(vud.DEFAULT_INSTANCE);
        }

        public b setDocument(qa4.b bVar) {
            e();
            ((vud) this.b).setDocument(bVar.build());
            return this;
        }

        public b setReadTime(scg.b bVar) {
            e();
            ((vud) this.b).setReadTime(bVar.build());
            return this;
        }
    }

    static {
        vud vudVar = new vud();
        DEFAULT_INSTANCE = vudVar;
        nq6.h0(vud.class, vudVar);
    }

    private vud() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDocument() {
        this.document_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReadTime() {
        this.readTime_ = null;
        this.bitField0_ &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSkippedResults() {
        this.skippedResults_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTransaction() {
        this.transaction_ = getDefaultInstance().getTransaction();
    }

    public static vud getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDocument(qa4 qa4Var) {
        qa4Var.getClass();
        qa4 qa4Var2 = this.document_;
        if (qa4Var2 == null || qa4Var2 == qa4.getDefaultInstance()) {
            this.document_ = qa4Var;
        } else {
            this.document_ = qa4.newBuilder(this.document_).mergeFrom(qa4Var).buildPartial();
        }
        this.bitField0_ |= 1;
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
        this.bitField0_ |= 2;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static vud parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (vud) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static vud parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (vud) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<vud> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocument(qa4 qa4Var) {
        qa4Var.getClass();
        this.document_ = qa4Var;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReadTime(scg scgVar) {
        scgVar.getClass();
        this.readTime_ = scgVar;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSkippedResults(int i) {
        this.skippedResults_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTransaction(ui1 ui1Var) {
        ui1Var.getClass();
        this.transaction_ = ui1Var;
    }

    @Override // defpackage.wud
    public qa4 getDocument() {
        qa4 qa4Var = this.document_;
        return qa4Var == null ? qa4.getDefaultInstance() : qa4Var;
    }

    @Override // defpackage.wud
    public scg getReadTime() {
        scg scgVar = this.readTime_;
        return scgVar == null ? scg.getDefaultInstance() : scgVar;
    }

    @Override // defpackage.wud
    public int getSkippedResults() {
        return this.skippedResults_;
    }

    @Override // defpackage.wud
    public ui1 getTransaction() {
        return this.transaction_;
    }

    @Override // defpackage.wud
    public boolean hasDocument() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.wud
    public boolean hasReadTime() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new vud();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002\n\u0003ဉ\u0001\u0004\u0004", new Object[]{"bitField0_", "document_", "transaction_", "readTime_", "skippedResults_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<vud> cVar = PARSER;
                if (cVar == null) {
                    synchronized (vud.class) {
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

    public static b newBuilder(vud vudVar) {
        return DEFAULT_INSTANCE.o(vudVar);
    }

    public static vud parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (vud) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static vud parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (vud) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static vud parseFrom(ui1 ui1Var) throws j18 {
        return (vud) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static vud parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (vud) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static vud parseFrom(byte[] bArr) throws j18 {
        return (vud) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static vud parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (vud) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static vud parseFrom(InputStream inputStream) throws IOException {
        return (vud) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static vud parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (vud) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static vud parseFrom(o42 o42Var) throws IOException {
        return (vud) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static vud parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (vud) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
