package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class tud extends nq6<tud, b> implements uud {
    private static final tud DEFAULT_INSTANCE;
    public static final int NEW_TRANSACTION_FIELD_NUMBER = 6;
    public static final int PARENT_FIELD_NUMBER = 1;
    private static volatile y0c<tud> PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 7;
    public static final int STRUCTURED_QUERY_FIELD_NUMBER = 2;
    public static final int TRANSACTION_FIELD_NUMBER = 5;
    private Object consistencySelector_;
    private Object queryType_;
    private int queryTypeCase_ = 0;
    private int consistencySelectorCase_ = 0;
    private String parent_ = "";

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

    public static final class b extends nq6.b<tud, b> implements uud {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearConsistencySelector() {
            e();
            ((tud) this.b).clearConsistencySelector();
            return this;
        }

        public b clearNewTransaction() {
            e();
            ((tud) this.b).clearNewTransaction();
            return this;
        }

        public b clearParent() {
            e();
            ((tud) this.b).clearParent();
            return this;
        }

        public b clearQueryType() {
            e();
            ((tud) this.b).clearQueryType();
            return this;
        }

        public b clearReadTime() {
            e();
            ((tud) this.b).clearReadTime();
            return this;
        }

        public b clearStructuredQuery() {
            e();
            ((tud) this.b).clearStructuredQuery();
            return this;
        }

        public b clearTransaction() {
            e();
            ((tud) this.b).clearTransaction();
            return this;
        }

        @Override // defpackage.uud
        public c getConsistencySelectorCase() {
            return ((tud) this.b).getConsistencySelectorCase();
        }

        @Override // defpackage.uud
        public smg getNewTransaction() {
            return ((tud) this.b).getNewTransaction();
        }

        @Override // defpackage.uud
        public String getParent() {
            return ((tud) this.b).getParent();
        }

        @Override // defpackage.uud
        public ui1 getParentBytes() {
            return ((tud) this.b).getParentBytes();
        }

        @Override // defpackage.uud
        public d getQueryTypeCase() {
            return ((tud) this.b).getQueryTypeCase();
        }

        @Override // defpackage.uud
        public scg getReadTime() {
            return ((tud) this.b).getReadTime();
        }

        @Override // defpackage.uud
        public nnf getStructuredQuery() {
            return ((tud) this.b).getStructuredQuery();
        }

        @Override // defpackage.uud
        public ui1 getTransaction() {
            return ((tud) this.b).getTransaction();
        }

        @Override // defpackage.uud
        public boolean hasNewTransaction() {
            return ((tud) this.b).hasNewTransaction();
        }

        @Override // defpackage.uud
        public boolean hasReadTime() {
            return ((tud) this.b).hasReadTime();
        }

        @Override // defpackage.uud
        public boolean hasStructuredQuery() {
            return ((tud) this.b).hasStructuredQuery();
        }

        @Override // defpackage.uud
        public boolean hasTransaction() {
            return ((tud) this.b).hasTransaction();
        }

        public b mergeNewTransaction(smg smgVar) {
            e();
            ((tud) this.b).mergeNewTransaction(smgVar);
            return this;
        }

        public b mergeReadTime(scg scgVar) {
            e();
            ((tud) this.b).mergeReadTime(scgVar);
            return this;
        }

        public b mergeStructuredQuery(nnf nnfVar) {
            e();
            ((tud) this.b).mergeStructuredQuery(nnfVar);
            return this;
        }

        public b setNewTransaction(smg smgVar) {
            e();
            ((tud) this.b).setNewTransaction(smgVar);
            return this;
        }

        public b setParent(String str) {
            e();
            ((tud) this.b).setParent(str);
            return this;
        }

        public b setParentBytes(ui1 ui1Var) {
            e();
            ((tud) this.b).setParentBytes(ui1Var);
            return this;
        }

        public b setReadTime(scg scgVar) {
            e();
            ((tud) this.b).setReadTime(scgVar);
            return this;
        }

        public b setStructuredQuery(nnf nnfVar) {
            e();
            ((tud) this.b).setStructuredQuery(nnfVar);
            return this;
        }

        public b setTransaction(ui1 ui1Var) {
            e();
            ((tud) this.b).setTransaction(ui1Var);
            return this;
        }

        private b() {
            super(tud.DEFAULT_INSTANCE);
        }

        public b setNewTransaction(smg.b bVar) {
            e();
            ((tud) this.b).setNewTransaction(bVar.build());
            return this;
        }

        public b setReadTime(scg.b bVar) {
            e();
            ((tud) this.b).setReadTime(bVar.build());
            return this;
        }

        public b setStructuredQuery(nnf.b bVar) {
            e();
            ((tud) this.b).setStructuredQuery(bVar.build());
            return this;
        }
    }

    public enum c {
        TRANSACTION(5),
        NEW_TRANSACTION(6),
        READ_TIME(7),
        CONSISTENCYSELECTOR_NOT_SET(0);

        public final int a;

        c(int i) {
            this.a = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return CONSISTENCYSELECTOR_NOT_SET;
            }
            if (i == 5) {
                return TRANSACTION;
            }
            if (i == 6) {
                return NEW_TRANSACTION;
            }
            if (i != 7) {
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

    public enum d {
        STRUCTURED_QUERY(2),
        QUERYTYPE_NOT_SET(0);

        public final int a;

        d(int i) {
            this.a = i;
        }

        public static d forNumber(int i) {
            if (i == 0) {
                return QUERYTYPE_NOT_SET;
            }
            if (i != 2) {
                return null;
            }
            return STRUCTURED_QUERY;
        }

        public int getNumber() {
            return this.a;
        }

        @Deprecated
        public static d valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        tud tudVar = new tud();
        DEFAULT_INSTANCE = tudVar;
        nq6.h0(tud.class, tudVar);
    }

    private tud() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearConsistencySelector() {
        this.consistencySelectorCase_ = 0;
        this.consistencySelector_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNewTransaction() {
        if (this.consistencySelectorCase_ == 6) {
            this.consistencySelectorCase_ = 0;
            this.consistencySelector_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearParent() {
        this.parent_ = getDefaultInstance().getParent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearQueryType() {
        this.queryTypeCase_ = 0;
        this.queryType_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReadTime() {
        if (this.consistencySelectorCase_ == 7) {
            this.consistencySelectorCase_ = 0;
            this.consistencySelector_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStructuredQuery() {
        if (this.queryTypeCase_ == 2) {
            this.queryTypeCase_ = 0;
            this.queryType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTransaction() {
        if (this.consistencySelectorCase_ == 5) {
            this.consistencySelectorCase_ = 0;
            this.consistencySelector_ = null;
        }
    }

    public static tud getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeNewTransaction(smg smgVar) {
        smgVar.getClass();
        if (this.consistencySelectorCase_ != 6 || this.consistencySelector_ == smg.getDefaultInstance()) {
            this.consistencySelector_ = smgVar;
        } else {
            this.consistencySelector_ = smg.newBuilder((smg) this.consistencySelector_).mergeFrom(smgVar).buildPartial();
        }
        this.consistencySelectorCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeReadTime(scg scgVar) {
        scgVar.getClass();
        if (this.consistencySelectorCase_ != 7 || this.consistencySelector_ == scg.getDefaultInstance()) {
            this.consistencySelector_ = scgVar;
        } else {
            this.consistencySelector_ = scg.newBuilder((scg) this.consistencySelector_).mergeFrom(scgVar).buildPartial();
        }
        this.consistencySelectorCase_ = 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeStructuredQuery(nnf nnfVar) {
        nnfVar.getClass();
        if (this.queryTypeCase_ != 2 || this.queryType_ == nnf.getDefaultInstance()) {
            this.queryType_ = nnfVar;
        } else {
            this.queryType_ = nnf.newBuilder((nnf) this.queryType_).mergeFrom(nnfVar).buildPartial();
        }
        this.queryTypeCase_ = 2;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static tud parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (tud) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static tud parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (tud) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<tud> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNewTransaction(smg smgVar) {
        smgVar.getClass();
        this.consistencySelector_ = smgVar;
        this.consistencySelectorCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setParent(String str) {
        str.getClass();
        this.parent_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setParentBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.parent_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReadTime(scg scgVar) {
        scgVar.getClass();
        this.consistencySelector_ = scgVar;
        this.consistencySelectorCase_ = 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStructuredQuery(nnf nnfVar) {
        nnfVar.getClass();
        this.queryType_ = nnfVar;
        this.queryTypeCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTransaction(ui1 ui1Var) {
        ui1Var.getClass();
        this.consistencySelectorCase_ = 5;
        this.consistencySelector_ = ui1Var;
    }

    @Override // defpackage.uud
    public c getConsistencySelectorCase() {
        return c.forNumber(this.consistencySelectorCase_);
    }

    @Override // defpackage.uud
    public smg getNewTransaction() {
        return this.consistencySelectorCase_ == 6 ? (smg) this.consistencySelector_ : smg.getDefaultInstance();
    }

    @Override // defpackage.uud
    public String getParent() {
        return this.parent_;
    }

    @Override // defpackage.uud
    public ui1 getParentBytes() {
        return ui1.copyFromUtf8(this.parent_);
    }

    @Override // defpackage.uud
    public d getQueryTypeCase() {
        return d.forNumber(this.queryTypeCase_);
    }

    @Override // defpackage.uud
    public scg getReadTime() {
        return this.consistencySelectorCase_ == 7 ? (scg) this.consistencySelector_ : scg.getDefaultInstance();
    }

    @Override // defpackage.uud
    public nnf getStructuredQuery() {
        return this.queryTypeCase_ == 2 ? (nnf) this.queryType_ : nnf.getDefaultInstance();
    }

    @Override // defpackage.uud
    public ui1 getTransaction() {
        return this.consistencySelectorCase_ == 5 ? (ui1) this.consistencySelector_ : ui1.e;
    }

    @Override // defpackage.uud
    public boolean hasNewTransaction() {
        return this.consistencySelectorCase_ == 6;
    }

    @Override // defpackage.uud
    public boolean hasReadTime() {
        return this.consistencySelectorCase_ == 7;
    }

    @Override // defpackage.uud
    public boolean hasStructuredQuery() {
        return this.queryTypeCase_ == 2;
    }

    @Override // defpackage.uud
    public boolean hasTransaction() {
        return this.consistencySelectorCase_ == 5;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new tud();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0005\u0002\u0000\u0001\u0007\u0005\u0000\u0000\u0000\u0001Ȉ\u0002<\u0000\u0005=\u0001\u0006<\u0001\u0007<\u0001", new Object[]{"queryType_", "queryTypeCase_", "consistencySelector_", "consistencySelectorCase_", "parent_", nnf.class, smg.class, scg.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<tud> cVar = PARSER;
                if (cVar == null) {
                    synchronized (tud.class) {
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

    public static b newBuilder(tud tudVar) {
        return DEFAULT_INSTANCE.o(tudVar);
    }

    public static tud parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (tud) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static tud parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (tud) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static tud parseFrom(ui1 ui1Var) throws j18 {
        return (tud) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static tud parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (tud) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static tud parseFrom(byte[] bArr) throws j18 {
        return (tud) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static tud parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (tud) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static tud parseFrom(InputStream inputStream) throws IOException {
        return (tud) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static tud parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (tud) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static tud parseFrom(o42 o42Var) throws IOException {
        return (tud) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static tud parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (tud) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
