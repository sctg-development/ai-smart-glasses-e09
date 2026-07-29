package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class wv8 extends nq6<wv8, b> implements xv8 {
    public static final int COLLECTION_ID_FIELD_NUMBER = 2;
    private static final wv8 DEFAULT_INSTANCE;
    public static final int MASK_FIELD_NUMBER = 7;
    public static final int ORDER_BY_FIELD_NUMBER = 6;
    public static final int PAGE_SIZE_FIELD_NUMBER = 3;
    public static final int PAGE_TOKEN_FIELD_NUMBER = 4;
    public static final int PARENT_FIELD_NUMBER = 1;
    private static volatile y0c<wv8> PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 10;
    public static final int SHOW_MISSING_FIELD_NUMBER = 12;
    public static final int TRANSACTION_FIELD_NUMBER = 8;
    private int bitField0_;
    private Object consistencySelector_;
    private gb4 mask_;
    private int pageSize_;
    private boolean showMissing_;
    private int consistencySelectorCase_ = 0;
    private String parent_ = "";
    private String collectionId_ = "";
    private String pageToken_ = "";
    private String orderBy_ = "";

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

    public static final class b extends nq6.b<wv8, b> implements xv8 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearCollectionId() {
            e();
            ((wv8) this.b).clearCollectionId();
            return this;
        }

        public b clearConsistencySelector() {
            e();
            ((wv8) this.b).clearConsistencySelector();
            return this;
        }

        public b clearMask() {
            e();
            ((wv8) this.b).clearMask();
            return this;
        }

        public b clearOrderBy() {
            e();
            ((wv8) this.b).clearOrderBy();
            return this;
        }

        public b clearPageSize() {
            e();
            ((wv8) this.b).clearPageSize();
            return this;
        }

        public b clearPageToken() {
            e();
            ((wv8) this.b).clearPageToken();
            return this;
        }

        public b clearParent() {
            e();
            ((wv8) this.b).clearParent();
            return this;
        }

        public b clearReadTime() {
            e();
            ((wv8) this.b).clearReadTime();
            return this;
        }

        public b clearShowMissing() {
            e();
            ((wv8) this.b).clearShowMissing();
            return this;
        }

        public b clearTransaction() {
            e();
            ((wv8) this.b).clearTransaction();
            return this;
        }

        @Override // defpackage.xv8
        public String getCollectionId() {
            return ((wv8) this.b).getCollectionId();
        }

        @Override // defpackage.xv8
        public ui1 getCollectionIdBytes() {
            return ((wv8) this.b).getCollectionIdBytes();
        }

        @Override // defpackage.xv8
        public c getConsistencySelectorCase() {
            return ((wv8) this.b).getConsistencySelectorCase();
        }

        @Override // defpackage.xv8
        public gb4 getMask() {
            return ((wv8) this.b).getMask();
        }

        @Override // defpackage.xv8
        public String getOrderBy() {
            return ((wv8) this.b).getOrderBy();
        }

        @Override // defpackage.xv8
        public ui1 getOrderByBytes() {
            return ((wv8) this.b).getOrderByBytes();
        }

        @Override // defpackage.xv8
        public int getPageSize() {
            return ((wv8) this.b).getPageSize();
        }

        @Override // defpackage.xv8
        public String getPageToken() {
            return ((wv8) this.b).getPageToken();
        }

        @Override // defpackage.xv8
        public ui1 getPageTokenBytes() {
            return ((wv8) this.b).getPageTokenBytes();
        }

        @Override // defpackage.xv8
        public String getParent() {
            return ((wv8) this.b).getParent();
        }

        @Override // defpackage.xv8
        public ui1 getParentBytes() {
            return ((wv8) this.b).getParentBytes();
        }

        @Override // defpackage.xv8
        public scg getReadTime() {
            return ((wv8) this.b).getReadTime();
        }

        @Override // defpackage.xv8
        public boolean getShowMissing() {
            return ((wv8) this.b).getShowMissing();
        }

        @Override // defpackage.xv8
        public ui1 getTransaction() {
            return ((wv8) this.b).getTransaction();
        }

        @Override // defpackage.xv8
        public boolean hasMask() {
            return ((wv8) this.b).hasMask();
        }

        @Override // defpackage.xv8
        public boolean hasReadTime() {
            return ((wv8) this.b).hasReadTime();
        }

        @Override // defpackage.xv8
        public boolean hasTransaction() {
            return ((wv8) this.b).hasTransaction();
        }

        public b mergeMask(gb4 gb4Var) {
            e();
            ((wv8) this.b).mergeMask(gb4Var);
            return this;
        }

        public b mergeReadTime(scg scgVar) {
            e();
            ((wv8) this.b).mergeReadTime(scgVar);
            return this;
        }

        public b setCollectionId(String str) {
            e();
            ((wv8) this.b).setCollectionId(str);
            return this;
        }

        public b setCollectionIdBytes(ui1 ui1Var) {
            e();
            ((wv8) this.b).setCollectionIdBytes(ui1Var);
            return this;
        }

        public b setMask(gb4 gb4Var) {
            e();
            ((wv8) this.b).setMask(gb4Var);
            return this;
        }

        public b setOrderBy(String str) {
            e();
            ((wv8) this.b).setOrderBy(str);
            return this;
        }

        public b setOrderByBytes(ui1 ui1Var) {
            e();
            ((wv8) this.b).setOrderByBytes(ui1Var);
            return this;
        }

        public b setPageSize(int i) {
            e();
            ((wv8) this.b).setPageSize(i);
            return this;
        }

        public b setPageToken(String str) {
            e();
            ((wv8) this.b).setPageToken(str);
            return this;
        }

        public b setPageTokenBytes(ui1 ui1Var) {
            e();
            ((wv8) this.b).setPageTokenBytes(ui1Var);
            return this;
        }

        public b setParent(String str) {
            e();
            ((wv8) this.b).setParent(str);
            return this;
        }

        public b setParentBytes(ui1 ui1Var) {
            e();
            ((wv8) this.b).setParentBytes(ui1Var);
            return this;
        }

        public b setReadTime(scg scgVar) {
            e();
            ((wv8) this.b).setReadTime(scgVar);
            return this;
        }

        public b setShowMissing(boolean z) {
            e();
            ((wv8) this.b).setShowMissing(z);
            return this;
        }

        public b setTransaction(ui1 ui1Var) {
            e();
            ((wv8) this.b).setTransaction(ui1Var);
            return this;
        }

        private b() {
            super(wv8.DEFAULT_INSTANCE);
        }

        public b setMask(gb4.b bVar) {
            e();
            ((wv8) this.b).setMask(bVar.build());
            return this;
        }

        public b setReadTime(scg.b bVar) {
            e();
            ((wv8) this.b).setReadTime(bVar.build());
            return this;
        }
    }

    public enum c {
        TRANSACTION(8),
        READ_TIME(10),
        CONSISTENCYSELECTOR_NOT_SET(0);

        public final int a;

        c(int i) {
            this.a = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return CONSISTENCYSELECTOR_NOT_SET;
            }
            if (i == 8) {
                return TRANSACTION;
            }
            if (i != 10) {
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
        wv8 wv8Var = new wv8();
        DEFAULT_INSTANCE = wv8Var;
        nq6.h0(wv8.class, wv8Var);
    }

    private wv8() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCollectionId() {
        this.collectionId_ = getDefaultInstance().getCollectionId();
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
    public void clearOrderBy() {
        this.orderBy_ = getDefaultInstance().getOrderBy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPageSize() {
        this.pageSize_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPageToken() {
        this.pageToken_ = getDefaultInstance().getPageToken();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearParent() {
        this.parent_ = getDefaultInstance().getParent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReadTime() {
        if (this.consistencySelectorCase_ == 10) {
            this.consistencySelectorCase_ = 0;
            this.consistencySelector_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearShowMissing() {
        this.showMissing_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTransaction() {
        if (this.consistencySelectorCase_ == 8) {
            this.consistencySelectorCase_ = 0;
            this.consistencySelector_ = null;
        }
    }

    public static wv8 getDefaultInstance() {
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
        if (this.consistencySelectorCase_ != 10 || this.consistencySelector_ == scg.getDefaultInstance()) {
            this.consistencySelector_ = scgVar;
        } else {
            this.consistencySelector_ = scg.newBuilder((scg) this.consistencySelector_).mergeFrom(scgVar).buildPartial();
        }
        this.consistencySelectorCase_ = 10;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static wv8 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (wv8) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static wv8 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (wv8) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<wv8> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCollectionId(String str) {
        str.getClass();
        this.collectionId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCollectionIdBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.collectionId_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMask(gb4 gb4Var) {
        gb4Var.getClass();
        this.mask_ = gb4Var;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOrderBy(String str) {
        str.getClass();
        this.orderBy_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOrderByBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.orderBy_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageSize(int i) {
        this.pageSize_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageToken(String str) {
        str.getClass();
        this.pageToken_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPageTokenBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.pageToken_ = ui1Var.toStringUtf8();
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
        this.consistencySelectorCase_ = 10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShowMissing(boolean z) {
        this.showMissing_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTransaction(ui1 ui1Var) {
        ui1Var.getClass();
        this.consistencySelectorCase_ = 8;
        this.consistencySelector_ = ui1Var;
    }

    @Override // defpackage.xv8
    public String getCollectionId() {
        return this.collectionId_;
    }

    @Override // defpackage.xv8
    public ui1 getCollectionIdBytes() {
        return ui1.copyFromUtf8(this.collectionId_);
    }

    @Override // defpackage.xv8
    public c getConsistencySelectorCase() {
        return c.forNumber(this.consistencySelectorCase_);
    }

    @Override // defpackage.xv8
    public gb4 getMask() {
        gb4 gb4Var = this.mask_;
        return gb4Var == null ? gb4.getDefaultInstance() : gb4Var;
    }

    @Override // defpackage.xv8
    public String getOrderBy() {
        return this.orderBy_;
    }

    @Override // defpackage.xv8
    public ui1 getOrderByBytes() {
        return ui1.copyFromUtf8(this.orderBy_);
    }

    @Override // defpackage.xv8
    public int getPageSize() {
        return this.pageSize_;
    }

    @Override // defpackage.xv8
    public String getPageToken() {
        return this.pageToken_;
    }

    @Override // defpackage.xv8
    public ui1 getPageTokenBytes() {
        return ui1.copyFromUtf8(this.pageToken_);
    }

    @Override // defpackage.xv8
    public String getParent() {
        return this.parent_;
    }

    @Override // defpackage.xv8
    public ui1 getParentBytes() {
        return ui1.copyFromUtf8(this.parent_);
    }

    @Override // defpackage.xv8
    public scg getReadTime() {
        return this.consistencySelectorCase_ == 10 ? (scg) this.consistencySelector_ : scg.getDefaultInstance();
    }

    @Override // defpackage.xv8
    public boolean getShowMissing() {
        return this.showMissing_;
    }

    @Override // defpackage.xv8
    public ui1 getTransaction() {
        return this.consistencySelectorCase_ == 8 ? (ui1) this.consistencySelector_ : ui1.e;
    }

    @Override // defpackage.xv8
    public boolean hasMask() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.xv8
    public boolean hasReadTime() {
        return this.consistencySelectorCase_ == 10;
    }

    @Override // defpackage.xv8
    public boolean hasTransaction() {
        return this.consistencySelectorCase_ == 8;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new wv8();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\t\u0001\u0001\u0001\f\t\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003\u0004\u0004Ȉ\u0006Ȉ\u0007ဉ\u0000\b=\u0000\n<\u0000\f\u0007", new Object[]{"consistencySelector_", "consistencySelectorCase_", "bitField0_", "parent_", "collectionId_", "pageSize_", "pageToken_", "orderBy_", "mask_", scg.class, "showMissing_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<wv8> cVar = PARSER;
                if (cVar == null) {
                    synchronized (wv8.class) {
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

    public static b newBuilder(wv8 wv8Var) {
        return DEFAULT_INSTANCE.o(wv8Var);
    }

    public static wv8 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (wv8) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static wv8 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (wv8) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static wv8 parseFrom(ui1 ui1Var) throws j18 {
        return (wv8) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static wv8 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (wv8) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static wv8 parseFrom(byte[] bArr) throws j18 {
        return (wv8) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static wv8 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (wv8) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static wv8 parseFrom(InputStream inputStream) throws IOException {
        return (wv8) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static wv8 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (wv8) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static wv8 parseFrom(o42 o42Var) throws IOException {
        return (wv8) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static wv8 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (wv8) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
