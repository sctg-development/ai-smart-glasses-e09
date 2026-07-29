package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class lu0 extends nq6<lu0, b> implements mu0 {
    public static final int DATABASE_FIELD_NUMBER = 1;
    private static final lu0 DEFAULT_INSTANCE;
    public static final int DOCUMENTS_FIELD_NUMBER = 2;
    public static final int MASK_FIELD_NUMBER = 3;
    public static final int NEW_TRANSACTION_FIELD_NUMBER = 5;
    private static volatile y0c<lu0> PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 7;
    public static final int TRANSACTION_FIELD_NUMBER = 4;
    private int bitField0_;
    private Object consistencySelector_;
    private gb4 mask_;
    private int consistencySelectorCase_ = 0;
    private String database_ = "";
    private cx7.k<String> documents_ = nq6.x();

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

    public static final class b extends nq6.b<lu0, b> implements mu0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllDocuments(Iterable<String> iterable) {
            e();
            ((lu0) this.b).addAllDocuments(iterable);
            return this;
        }

        public b addDocuments(String str) {
            e();
            ((lu0) this.b).addDocuments(str);
            return this;
        }

        public b addDocumentsBytes(ui1 ui1Var) {
            e();
            ((lu0) this.b).addDocumentsBytes(ui1Var);
            return this;
        }

        public b clearConsistencySelector() {
            e();
            ((lu0) this.b).clearConsistencySelector();
            return this;
        }

        public b clearDatabase() {
            e();
            ((lu0) this.b).clearDatabase();
            return this;
        }

        public b clearDocuments() {
            e();
            ((lu0) this.b).clearDocuments();
            return this;
        }

        public b clearMask() {
            e();
            ((lu0) this.b).clearMask();
            return this;
        }

        public b clearNewTransaction() {
            e();
            ((lu0) this.b).clearNewTransaction();
            return this;
        }

        public b clearReadTime() {
            e();
            ((lu0) this.b).clearReadTime();
            return this;
        }

        public b clearTransaction() {
            e();
            ((lu0) this.b).clearTransaction();
            return this;
        }

        @Override // defpackage.mu0
        public c getConsistencySelectorCase() {
            return ((lu0) this.b).getConsistencySelectorCase();
        }

        @Override // defpackage.mu0
        public String getDatabase() {
            return ((lu0) this.b).getDatabase();
        }

        @Override // defpackage.mu0
        public ui1 getDatabaseBytes() {
            return ((lu0) this.b).getDatabaseBytes();
        }

        @Override // defpackage.mu0
        public String getDocuments(int i) {
            return ((lu0) this.b).getDocuments(i);
        }

        @Override // defpackage.mu0
        public ui1 getDocumentsBytes(int i) {
            return ((lu0) this.b).getDocumentsBytes(i);
        }

        @Override // defpackage.mu0
        public int getDocumentsCount() {
            return ((lu0) this.b).getDocumentsCount();
        }

        @Override // defpackage.mu0
        public List<String> getDocumentsList() {
            return Collections.unmodifiableList(((lu0) this.b).getDocumentsList());
        }

        @Override // defpackage.mu0
        public gb4 getMask() {
            return ((lu0) this.b).getMask();
        }

        @Override // defpackage.mu0
        public smg getNewTransaction() {
            return ((lu0) this.b).getNewTransaction();
        }

        @Override // defpackage.mu0
        public scg getReadTime() {
            return ((lu0) this.b).getReadTime();
        }

        @Override // defpackage.mu0
        public ui1 getTransaction() {
            return ((lu0) this.b).getTransaction();
        }

        @Override // defpackage.mu0
        public boolean hasMask() {
            return ((lu0) this.b).hasMask();
        }

        @Override // defpackage.mu0
        public boolean hasNewTransaction() {
            return ((lu0) this.b).hasNewTransaction();
        }

        @Override // defpackage.mu0
        public boolean hasReadTime() {
            return ((lu0) this.b).hasReadTime();
        }

        @Override // defpackage.mu0
        public boolean hasTransaction() {
            return ((lu0) this.b).hasTransaction();
        }

        public b mergeMask(gb4 gb4Var) {
            e();
            ((lu0) this.b).mergeMask(gb4Var);
            return this;
        }

        public b mergeNewTransaction(smg smgVar) {
            e();
            ((lu0) this.b).mergeNewTransaction(smgVar);
            return this;
        }

        public b mergeReadTime(scg scgVar) {
            e();
            ((lu0) this.b).mergeReadTime(scgVar);
            return this;
        }

        public b setDatabase(String str) {
            e();
            ((lu0) this.b).setDatabase(str);
            return this;
        }

        public b setDatabaseBytes(ui1 ui1Var) {
            e();
            ((lu0) this.b).setDatabaseBytes(ui1Var);
            return this;
        }

        public b setDocuments(int i, String str) {
            e();
            ((lu0) this.b).setDocuments(i, str);
            return this;
        }

        public b setMask(gb4 gb4Var) {
            e();
            ((lu0) this.b).setMask(gb4Var);
            return this;
        }

        public b setNewTransaction(smg smgVar) {
            e();
            ((lu0) this.b).setNewTransaction(smgVar);
            return this;
        }

        public b setReadTime(scg scgVar) {
            e();
            ((lu0) this.b).setReadTime(scgVar);
            return this;
        }

        public b setTransaction(ui1 ui1Var) {
            e();
            ((lu0) this.b).setTransaction(ui1Var);
            return this;
        }

        private b() {
            super(lu0.DEFAULT_INSTANCE);
        }

        public b setMask(gb4.b bVar) {
            e();
            ((lu0) this.b).setMask(bVar.build());
            return this;
        }

        public b setNewTransaction(smg.b bVar) {
            e();
            ((lu0) this.b).setNewTransaction(bVar.build());
            return this;
        }

        public b setReadTime(scg.b bVar) {
            e();
            ((lu0) this.b).setReadTime(bVar.build());
            return this;
        }
    }

    public enum c {
        TRANSACTION(4),
        NEW_TRANSACTION(5),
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
            if (i == 7) {
                return READ_TIME;
            }
            if (i == 4) {
                return TRANSACTION;
            }
            if (i != 5) {
                return null;
            }
            return NEW_TRANSACTION;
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
        lu0 lu0Var = new lu0();
        DEFAULT_INSTANCE = lu0Var;
        nq6.h0(lu0.class, lu0Var);
    }

    private lu0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllDocuments(Iterable<String> iterable) {
        ensureDocumentsIsMutable();
        e3.b(iterable, this.documents_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDocuments(String str) {
        str.getClass();
        ensureDocumentsIsMutable();
        this.documents_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDocumentsBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        ensureDocumentsIsMutable();
        this.documents_.add(ui1Var.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearConsistencySelector() {
        this.consistencySelectorCase_ = 0;
        this.consistencySelector_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDatabase() {
        this.database_ = getDefaultInstance().getDatabase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDocuments() {
        this.documents_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMask() {
        this.mask_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNewTransaction() {
        if (this.consistencySelectorCase_ == 5) {
            this.consistencySelectorCase_ = 0;
            this.consistencySelector_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReadTime() {
        if (this.consistencySelectorCase_ == 7) {
            this.consistencySelectorCase_ = 0;
            this.consistencySelector_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTransaction() {
        if (this.consistencySelectorCase_ == 4) {
            this.consistencySelectorCase_ = 0;
            this.consistencySelector_ = null;
        }
    }

    private void ensureDocumentsIsMutable() {
        cx7.k<String> kVar = this.documents_;
        if (kVar.isModifiable()) {
            return;
        }
        this.documents_ = nq6.P(kVar);
    }

    public static lu0 getDefaultInstance() {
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
        if (this.consistencySelectorCase_ != 7 || this.consistencySelector_ == scg.getDefaultInstance()) {
            this.consistencySelector_ = scgVar;
        } else {
            this.consistencySelector_ = scg.newBuilder((scg) this.consistencySelector_).mergeFrom(scgVar).buildPartial();
        }
        this.consistencySelectorCase_ = 7;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static lu0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (lu0) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static lu0 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (lu0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<lu0> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDatabase(String str) {
        str.getClass();
        this.database_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDatabaseBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.database_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocuments(int i, String str) {
        str.getClass();
        ensureDocumentsIsMutable();
        this.documents_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMask(gb4 gb4Var) {
        gb4Var.getClass();
        this.mask_ = gb4Var;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNewTransaction(smg smgVar) {
        smgVar.getClass();
        this.consistencySelector_ = smgVar;
        this.consistencySelectorCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReadTime(scg scgVar) {
        scgVar.getClass();
        this.consistencySelector_ = scgVar;
        this.consistencySelectorCase_ = 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTransaction(ui1 ui1Var) {
        ui1Var.getClass();
        this.consistencySelectorCase_ = 4;
        this.consistencySelector_ = ui1Var;
    }

    @Override // defpackage.mu0
    public c getConsistencySelectorCase() {
        return c.forNumber(this.consistencySelectorCase_);
    }

    @Override // defpackage.mu0
    public String getDatabase() {
        return this.database_;
    }

    @Override // defpackage.mu0
    public ui1 getDatabaseBytes() {
        return ui1.copyFromUtf8(this.database_);
    }

    @Override // defpackage.mu0
    public String getDocuments(int i) {
        return this.documents_.get(i);
    }

    @Override // defpackage.mu0
    public ui1 getDocumentsBytes(int i) {
        return ui1.copyFromUtf8(this.documents_.get(i));
    }

    @Override // defpackage.mu0
    public int getDocumentsCount() {
        return this.documents_.size();
    }

    @Override // defpackage.mu0
    public List<String> getDocumentsList() {
        return this.documents_;
    }

    @Override // defpackage.mu0
    public gb4 getMask() {
        gb4 gb4Var = this.mask_;
        return gb4Var == null ? gb4.getDefaultInstance() : gb4Var;
    }

    @Override // defpackage.mu0
    public smg getNewTransaction() {
        return this.consistencySelectorCase_ == 5 ? (smg) this.consistencySelector_ : smg.getDefaultInstance();
    }

    @Override // defpackage.mu0
    public scg getReadTime() {
        return this.consistencySelectorCase_ == 7 ? (scg) this.consistencySelector_ : scg.getDefaultInstance();
    }

    @Override // defpackage.mu0
    public ui1 getTransaction() {
        return this.consistencySelectorCase_ == 4 ? (ui1) this.consistencySelector_ : ui1.e;
    }

    @Override // defpackage.mu0
    public boolean hasMask() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.mu0
    public boolean hasNewTransaction() {
        return this.consistencySelectorCase_ == 5;
    }

    @Override // defpackage.mu0
    public boolean hasReadTime() {
        return this.consistencySelectorCase_ == 7;
    }

    @Override // defpackage.mu0
    public boolean hasTransaction() {
        return this.consistencySelectorCase_ == 4;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new lu0();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0001\u0000\u0001Ȉ\u0002Ț\u0003ဉ\u0000\u0004=\u0000\u0005<\u0000\u0007<\u0000", new Object[]{"consistencySelector_", "consistencySelectorCase_", "bitField0_", "database_", "documents_", "mask_", smg.class, scg.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<lu0> cVar = PARSER;
                if (cVar == null) {
                    synchronized (lu0.class) {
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

    public static b newBuilder(lu0 lu0Var) {
        return DEFAULT_INSTANCE.o(lu0Var);
    }

    public static lu0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (lu0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static lu0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (lu0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static lu0 parseFrom(ui1 ui1Var) throws j18 {
        return (lu0) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static lu0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (lu0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static lu0 parseFrom(byte[] bArr) throws j18 {
        return (lu0) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static lu0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (lu0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static lu0 parseFrom(InputStream inputStream) throws IOException {
        return (lu0) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static lu0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (lu0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static lu0 parseFrom(o42 o42Var) throws IOException {
        return (lu0) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static lu0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (lu0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
