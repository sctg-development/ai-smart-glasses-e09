package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class kud extends nq6<kud, b> implements lud {
    private static final kud DEFAULT_INSTANCE;
    public static final int NEW_TRANSACTION_FIELD_NUMBER = 5;
    public static final int PARENT_FIELD_NUMBER = 1;
    private static volatile y0c<kud> PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 6;
    public static final int STRUCTURED_AGGREGATION_QUERY_FIELD_NUMBER = 2;
    public static final int TRANSACTION_FIELD_NUMBER = 4;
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

    public static final class b extends nq6.b<kud, b> implements lud {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearConsistencySelector() {
            e();
            ((kud) this.b).clearConsistencySelector();
            return this;
        }

        public b clearNewTransaction() {
            e();
            ((kud) this.b).clearNewTransaction();
            return this;
        }

        public b clearParent() {
            e();
            ((kud) this.b).clearParent();
            return this;
        }

        public b clearQueryType() {
            e();
            ((kud) this.b).clearQueryType();
            return this;
        }

        public b clearReadTime() {
            e();
            ((kud) this.b).clearReadTime();
            return this;
        }

        public b clearStructuredAggregationQuery() {
            e();
            ((kud) this.b).clearStructuredAggregationQuery();
            return this;
        }

        public b clearTransaction() {
            e();
            ((kud) this.b).clearTransaction();
            return this;
        }

        @Override // defpackage.lud
        public c getConsistencySelectorCase() {
            return ((kud) this.b).getConsistencySelectorCase();
        }

        @Override // defpackage.lud
        public smg getNewTransaction() {
            return ((kud) this.b).getNewTransaction();
        }

        @Override // defpackage.lud
        public String getParent() {
            return ((kud) this.b).getParent();
        }

        @Override // defpackage.lud
        public ui1 getParentBytes() {
            return ((kud) this.b).getParentBytes();
        }

        @Override // defpackage.lud
        public d getQueryTypeCase() {
            return ((kud) this.b).getQueryTypeCase();
        }

        @Override // defpackage.lud
        public scg getReadTime() {
            return ((kud) this.b).getReadTime();
        }

        @Override // defpackage.lud
        public lnf getStructuredAggregationQuery() {
            return ((kud) this.b).getStructuredAggregationQuery();
        }

        @Override // defpackage.lud
        public ui1 getTransaction() {
            return ((kud) this.b).getTransaction();
        }

        @Override // defpackage.lud
        public boolean hasNewTransaction() {
            return ((kud) this.b).hasNewTransaction();
        }

        @Override // defpackage.lud
        public boolean hasReadTime() {
            return ((kud) this.b).hasReadTime();
        }

        @Override // defpackage.lud
        public boolean hasStructuredAggregationQuery() {
            return ((kud) this.b).hasStructuredAggregationQuery();
        }

        @Override // defpackage.lud
        public boolean hasTransaction() {
            return ((kud) this.b).hasTransaction();
        }

        public b mergeNewTransaction(smg smgVar) {
            e();
            ((kud) this.b).mergeNewTransaction(smgVar);
            return this;
        }

        public b mergeReadTime(scg scgVar) {
            e();
            ((kud) this.b).mergeReadTime(scgVar);
            return this;
        }

        public b mergeStructuredAggregationQuery(lnf lnfVar) {
            e();
            ((kud) this.b).mergeStructuredAggregationQuery(lnfVar);
            return this;
        }

        public b setNewTransaction(smg smgVar) {
            e();
            ((kud) this.b).setNewTransaction(smgVar);
            return this;
        }

        public b setParent(String str) {
            e();
            ((kud) this.b).setParent(str);
            return this;
        }

        public b setParentBytes(ui1 ui1Var) {
            e();
            ((kud) this.b).setParentBytes(ui1Var);
            return this;
        }

        public b setReadTime(scg scgVar) {
            e();
            ((kud) this.b).setReadTime(scgVar);
            return this;
        }

        public b setStructuredAggregationQuery(lnf lnfVar) {
            e();
            ((kud) this.b).setStructuredAggregationQuery(lnfVar);
            return this;
        }

        public b setTransaction(ui1 ui1Var) {
            e();
            ((kud) this.b).setTransaction(ui1Var);
            return this;
        }

        private b() {
            super(kud.DEFAULT_INSTANCE);
        }

        public b setNewTransaction(smg.b bVar) {
            e();
            ((kud) this.b).setNewTransaction(bVar.build());
            return this;
        }

        public b setReadTime(scg.b bVar) {
            e();
            ((kud) this.b).setReadTime(bVar.build());
            return this;
        }

        public b setStructuredAggregationQuery(lnf.d dVar) {
            e();
            ((kud) this.b).setStructuredAggregationQuery(dVar.build());
            return this;
        }
    }

    public enum c {
        TRANSACTION(4),
        NEW_TRANSACTION(5),
        READ_TIME(6),
        CONSISTENCYSELECTOR_NOT_SET(0);

        public final int a;

        c(int i) {
            this.a = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return CONSISTENCYSELECTOR_NOT_SET;
            }
            if (i == 4) {
                return TRANSACTION;
            }
            if (i == 5) {
                return NEW_TRANSACTION;
            }
            if (i != 6) {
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
        STRUCTURED_AGGREGATION_QUERY(2),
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
            return STRUCTURED_AGGREGATION_QUERY;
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
        kud kudVar = new kud();
        DEFAULT_INSTANCE = kudVar;
        nq6.h0(kud.class, kudVar);
    }

    private kud() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearConsistencySelector() {
        this.consistencySelectorCase_ = 0;
        this.consistencySelector_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNewTransaction() {
        if (this.consistencySelectorCase_ == 5) {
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
        if (this.consistencySelectorCase_ == 6) {
            this.consistencySelectorCase_ = 0;
            this.consistencySelector_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStructuredAggregationQuery() {
        if (this.queryTypeCase_ == 2) {
            this.queryTypeCase_ = 0;
            this.queryType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTransaction() {
        if (this.consistencySelectorCase_ == 4) {
            this.consistencySelectorCase_ = 0;
            this.consistencySelector_ = null;
        }
    }

    public static kud getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeNewTransaction(smg smgVar) {
        smgVar.getClass();
        if (this.consistencySelectorCase_ != 5 || this.consistencySelector_ == smg.getDefaultInstance()) {
            this.consistencySelector_ = smgVar;
        } else {
            this.consistencySelector_ = smg.newBuilder((smg) this.consistencySelector_).mergeFrom(smgVar).buildPartial();
        }
        this.consistencySelectorCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeReadTime(scg scgVar) {
        scgVar.getClass();
        if (this.consistencySelectorCase_ != 6 || this.consistencySelector_ == scg.getDefaultInstance()) {
            this.consistencySelector_ = scgVar;
        } else {
            this.consistencySelector_ = scg.newBuilder((scg) this.consistencySelector_).mergeFrom(scgVar).buildPartial();
        }
        this.consistencySelectorCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeStructuredAggregationQuery(lnf lnfVar) {
        lnfVar.getClass();
        if (this.queryTypeCase_ != 2 || this.queryType_ == lnf.getDefaultInstance()) {
            this.queryType_ = lnfVar;
        } else {
            this.queryType_ = lnf.newBuilder((lnf) this.queryType_).mergeFrom(lnfVar).buildPartial();
        }
        this.queryTypeCase_ = 2;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static kud parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (kud) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static kud parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (kud) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<kud> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNewTransaction(smg smgVar) {
        smgVar.getClass();
        this.consistencySelector_ = smgVar;
        this.consistencySelectorCase_ = 5;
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
        this.consistencySelectorCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStructuredAggregationQuery(lnf lnfVar) {
        lnfVar.getClass();
        this.queryType_ = lnfVar;
        this.queryTypeCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTransaction(ui1 ui1Var) {
        ui1Var.getClass();
        this.consistencySelectorCase_ = 4;
        this.consistencySelector_ = ui1Var;
    }

    @Override // defpackage.lud
    public c getConsistencySelectorCase() {
        return c.forNumber(this.consistencySelectorCase_);
    }

    @Override // defpackage.lud
    public smg getNewTransaction() {
        return this.consistencySelectorCase_ == 5 ? (smg) this.consistencySelector_ : smg.getDefaultInstance();
    }

    @Override // defpackage.lud
    public String getParent() {
        return this.parent_;
    }

    @Override // defpackage.lud
    public ui1 getParentBytes() {
        return ui1.copyFromUtf8(this.parent_);
    }

    @Override // defpackage.lud
    public d getQueryTypeCase() {
        return d.forNumber(this.queryTypeCase_);
    }

    @Override // defpackage.lud
    public scg getReadTime() {
        return this.consistencySelectorCase_ == 6 ? (scg) this.consistencySelector_ : scg.getDefaultInstance();
    }

    @Override // defpackage.lud
    public lnf getStructuredAggregationQuery() {
        return this.queryTypeCase_ == 2 ? (lnf) this.queryType_ : lnf.getDefaultInstance();
    }

    @Override // defpackage.lud
    public ui1 getTransaction() {
        return this.consistencySelectorCase_ == 4 ? (ui1) this.consistencySelector_ : ui1.e;
    }

    @Override // defpackage.lud
    public boolean hasNewTransaction() {
        return this.consistencySelectorCase_ == 5;
    }

    @Override // defpackage.lud
    public boolean hasReadTime() {
        return this.consistencySelectorCase_ == 6;
    }

    @Override // defpackage.lud
    public boolean hasStructuredAggregationQuery() {
        return this.queryTypeCase_ == 2;
    }

    @Override // defpackage.lud
    public boolean hasTransaction() {
        return this.consistencySelectorCase_ == 4;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new kud();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0005\u0002\u0000\u0001\u0006\u0005\u0000\u0000\u0000\u0001Ȉ\u0002<\u0000\u0004=\u0001\u0005<\u0001\u0006<\u0001", new Object[]{"queryType_", "queryTypeCase_", "consistencySelector_", "consistencySelectorCase_", "parent_", lnf.class, smg.class, scg.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<kud> cVar = PARSER;
                if (cVar == null) {
                    synchronized (kud.class) {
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

    public static b newBuilder(kud kudVar) {
        return DEFAULT_INSTANCE.o(kudVar);
    }

    public static kud parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (kud) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static kud parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (kud) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static kud parseFrom(ui1 ui1Var) throws j18 {
        return (kud) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static kud parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (kud) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static kud parseFrom(byte[] bArr) throws j18 {
        return (kud) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static kud parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (kud) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static kud parseFrom(InputStream inputStream) throws IOException {
        return (kud) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static kud parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (kud) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static kud parseFrom(o42 o42Var) throws IOException {
        return (kud) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static kud parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (kud) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
