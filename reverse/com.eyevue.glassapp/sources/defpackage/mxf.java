package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class mxf extends nq6<mxf, b> implements gyf {
    private static final mxf DEFAULT_INSTANCE;
    public static final int DOCUMENTS_FIELD_NUMBER = 6;
    public static final int LAST_LIMBO_FREE_SNAPSHOT_VERSION_FIELD_NUMBER = 7;
    public static final int LAST_LISTEN_SEQUENCE_NUMBER_FIELD_NUMBER = 4;
    private static volatile y0c<mxf> PARSER = null;
    public static final int QUERY_FIELD_NUMBER = 5;
    public static final int RESUME_TOKEN_FIELD_NUMBER = 3;
    public static final int SNAPSHOT_VERSION_FIELD_NUMBER = 2;
    public static final int TARGET_ID_FIELD_NUMBER = 1;
    private int bitField0_;
    private scg lastLimboFreeSnapshotVersion_;
    private long lastListenSequenceNumber_;
    private scg snapshotVersion_;
    private int targetId_;
    private Object targetType_;
    private int targetTypeCase_ = 0;
    private ui1 resumeToken_ = ui1.e;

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

    public static final class b extends nq6.b<mxf, b> implements gyf {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearDocuments() {
            e();
            ((mxf) this.b).clearDocuments();
            return this;
        }

        public b clearLastLimboFreeSnapshotVersion() {
            e();
            ((mxf) this.b).clearLastLimboFreeSnapshotVersion();
            return this;
        }

        public b clearLastListenSequenceNumber() {
            e();
            ((mxf) this.b).clearLastListenSequenceNumber();
            return this;
        }

        public b clearQuery() {
            e();
            ((mxf) this.b).clearQuery();
            return this;
        }

        public b clearResumeToken() {
            e();
            ((mxf) this.b).clearResumeToken();
            return this;
        }

        public b clearSnapshotVersion() {
            e();
            ((mxf) this.b).clearSnapshotVersion();
            return this;
        }

        public b clearTargetId() {
            e();
            ((mxf) this.b).clearTargetId();
            return this;
        }

        public b clearTargetType() {
            e();
            ((mxf) this.b).clearTargetType();
            return this;
        }

        @Override // defpackage.gyf
        public nxf.c getDocuments() {
            return ((mxf) this.b).getDocuments();
        }

        @Override // defpackage.gyf
        public scg getLastLimboFreeSnapshotVersion() {
            return ((mxf) this.b).getLastLimboFreeSnapshotVersion();
        }

        @Override // defpackage.gyf
        public long getLastListenSequenceNumber() {
            return ((mxf) this.b).getLastListenSequenceNumber();
        }

        @Override // defpackage.gyf
        public nxf.e getQuery() {
            return ((mxf) this.b).getQuery();
        }

        @Override // defpackage.gyf
        public ui1 getResumeToken() {
            return ((mxf) this.b).getResumeToken();
        }

        @Override // defpackage.gyf
        public scg getSnapshotVersion() {
            return ((mxf) this.b).getSnapshotVersion();
        }

        @Override // defpackage.gyf
        public int getTargetId() {
            return ((mxf) this.b).getTargetId();
        }

        @Override // defpackage.gyf
        public c getTargetTypeCase() {
            return ((mxf) this.b).getTargetTypeCase();
        }

        @Override // defpackage.gyf
        public boolean hasDocuments() {
            return ((mxf) this.b).hasDocuments();
        }

        @Override // defpackage.gyf
        public boolean hasLastLimboFreeSnapshotVersion() {
            return ((mxf) this.b).hasLastLimboFreeSnapshotVersion();
        }

        @Override // defpackage.gyf
        public boolean hasQuery() {
            return ((mxf) this.b).hasQuery();
        }

        @Override // defpackage.gyf
        public boolean hasSnapshotVersion() {
            return ((mxf) this.b).hasSnapshotVersion();
        }

        public b mergeDocuments(nxf.c cVar) {
            e();
            ((mxf) this.b).mergeDocuments(cVar);
            return this;
        }

        public b mergeLastLimboFreeSnapshotVersion(scg scgVar) {
            e();
            ((mxf) this.b).mergeLastLimboFreeSnapshotVersion(scgVar);
            return this;
        }

        public b mergeQuery(nxf.e eVar) {
            e();
            ((mxf) this.b).mergeQuery(eVar);
            return this;
        }

        public b mergeSnapshotVersion(scg scgVar) {
            e();
            ((mxf) this.b).mergeSnapshotVersion(scgVar);
            return this;
        }

        public b setDocuments(nxf.c cVar) {
            e();
            ((mxf) this.b).setDocuments(cVar);
            return this;
        }

        public b setLastLimboFreeSnapshotVersion(scg scgVar) {
            e();
            ((mxf) this.b).setLastLimboFreeSnapshotVersion(scgVar);
            return this;
        }

        public b setLastListenSequenceNumber(long j) {
            e();
            ((mxf) this.b).setLastListenSequenceNumber(j);
            return this;
        }

        public b setQuery(nxf.e eVar) {
            e();
            ((mxf) this.b).setQuery(eVar);
            return this;
        }

        public b setResumeToken(ui1 ui1Var) {
            e();
            ((mxf) this.b).setResumeToken(ui1Var);
            return this;
        }

        public b setSnapshotVersion(scg scgVar) {
            e();
            ((mxf) this.b).setSnapshotVersion(scgVar);
            return this;
        }

        public b setTargetId(int i) {
            e();
            ((mxf) this.b).setTargetId(i);
            return this;
        }

        private b() {
            super(mxf.DEFAULT_INSTANCE);
        }

        public b setDocuments(nxf.c.a aVar) {
            e();
            ((mxf) this.b).setDocuments(aVar.build());
            return this;
        }

        public b setLastLimboFreeSnapshotVersion(scg.b bVar) {
            e();
            ((mxf) this.b).setLastLimboFreeSnapshotVersion(bVar.build());
            return this;
        }

        public b setQuery(nxf.e.a aVar) {
            e();
            ((mxf) this.b).setQuery(aVar.build());
            return this;
        }

        public b setSnapshotVersion(scg.b bVar) {
            e();
            ((mxf) this.b).setSnapshotVersion(bVar.build());
            return this;
        }
    }

    public enum c {
        QUERY(5),
        DOCUMENTS(6),
        TARGETTYPE_NOT_SET(0);

        public final int a;

        c(int i) {
            this.a = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return TARGETTYPE_NOT_SET;
            }
            if (i == 5) {
                return QUERY;
            }
            if (i != 6) {
                return null;
            }
            return DOCUMENTS;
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
        mxf mxfVar = new mxf();
        DEFAULT_INSTANCE = mxfVar;
        nq6.h0(mxf.class, mxfVar);
    }

    private mxf() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDocuments() {
        if (this.targetTypeCase_ == 6) {
            this.targetTypeCase_ = 0;
            this.targetType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLastLimboFreeSnapshotVersion() {
        this.lastLimboFreeSnapshotVersion_ = null;
        this.bitField0_ &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLastListenSequenceNumber() {
        this.lastListenSequenceNumber_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearQuery() {
        if (this.targetTypeCase_ == 5) {
            this.targetTypeCase_ = 0;
            this.targetType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResumeToken() {
        this.resumeToken_ = getDefaultInstance().getResumeToken();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSnapshotVersion() {
        this.snapshotVersion_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTargetId() {
        this.targetId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTargetType() {
        this.targetTypeCase_ = 0;
        this.targetType_ = null;
    }

    public static mxf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDocuments(nxf.c cVar) {
        cVar.getClass();
        if (this.targetTypeCase_ != 6 || this.targetType_ == nxf.c.getDefaultInstance()) {
            this.targetType_ = cVar;
        } else {
            this.targetType_ = nxf.c.newBuilder((nxf.c) this.targetType_).mergeFrom(cVar).buildPartial();
        }
        this.targetTypeCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeLastLimboFreeSnapshotVersion(scg scgVar) {
        scgVar.getClass();
        scg scgVar2 = this.lastLimboFreeSnapshotVersion_;
        if (scgVar2 == null || scgVar2 == scg.getDefaultInstance()) {
            this.lastLimboFreeSnapshotVersion_ = scgVar;
        } else {
            this.lastLimboFreeSnapshotVersion_ = scg.newBuilder(this.lastLimboFreeSnapshotVersion_).mergeFrom(scgVar).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeQuery(nxf.e eVar) {
        eVar.getClass();
        if (this.targetTypeCase_ != 5 || this.targetType_ == nxf.e.getDefaultInstance()) {
            this.targetType_ = eVar;
        } else {
            this.targetType_ = nxf.e.newBuilder((nxf.e) this.targetType_).mergeFrom(eVar).buildPartial();
        }
        this.targetTypeCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeSnapshotVersion(scg scgVar) {
        scgVar.getClass();
        scg scgVar2 = this.snapshotVersion_;
        if (scgVar2 == null || scgVar2 == scg.getDefaultInstance()) {
            this.snapshotVersion_ = scgVar;
        } else {
            this.snapshotVersion_ = scg.newBuilder(this.snapshotVersion_).mergeFrom(scgVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static mxf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (mxf) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static mxf parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (mxf) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<mxf> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocuments(nxf.c cVar) {
        cVar.getClass();
        this.targetType_ = cVar;
        this.targetTypeCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLastLimboFreeSnapshotVersion(scg scgVar) {
        scgVar.getClass();
        this.lastLimboFreeSnapshotVersion_ = scgVar;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLastListenSequenceNumber(long j) {
        this.lastListenSequenceNumber_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setQuery(nxf.e eVar) {
        eVar.getClass();
        this.targetType_ = eVar;
        this.targetTypeCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResumeToken(ui1 ui1Var) {
        ui1Var.getClass();
        this.resumeToken_ = ui1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSnapshotVersion(scg scgVar) {
        scgVar.getClass();
        this.snapshotVersion_ = scgVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTargetId(int i) {
        this.targetId_ = i;
    }

    @Override // defpackage.gyf
    public nxf.c getDocuments() {
        return this.targetTypeCase_ == 6 ? (nxf.c) this.targetType_ : nxf.c.getDefaultInstance();
    }

    @Override // defpackage.gyf
    public scg getLastLimboFreeSnapshotVersion() {
        scg scgVar = this.lastLimboFreeSnapshotVersion_;
        return scgVar == null ? scg.getDefaultInstance() : scgVar;
    }

    @Override // defpackage.gyf
    public long getLastListenSequenceNumber() {
        return this.lastListenSequenceNumber_;
    }

    @Override // defpackage.gyf
    public nxf.e getQuery() {
        return this.targetTypeCase_ == 5 ? (nxf.e) this.targetType_ : nxf.e.getDefaultInstance();
    }

    @Override // defpackage.gyf
    public ui1 getResumeToken() {
        return this.resumeToken_;
    }

    @Override // defpackage.gyf
    public scg getSnapshotVersion() {
        scg scgVar = this.snapshotVersion_;
        return scgVar == null ? scg.getDefaultInstance() : scgVar;
    }

    @Override // defpackage.gyf
    public int getTargetId() {
        return this.targetId_;
    }

    @Override // defpackage.gyf
    public c getTargetTypeCase() {
        return c.forNumber(this.targetTypeCase_);
    }

    @Override // defpackage.gyf
    public boolean hasDocuments() {
        return this.targetTypeCase_ == 6;
    }

    @Override // defpackage.gyf
    public boolean hasLastLimboFreeSnapshotVersion() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // defpackage.gyf
    public boolean hasQuery() {
        return this.targetTypeCase_ == 5;
    }

    @Override // defpackage.gyf
    public boolean hasSnapshotVersion() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new mxf();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001\u0004\u0002ဉ\u0000\u0003\n\u0004\u0002\u0005<\u0000\u0006<\u0000\u0007ဉ\u0001", new Object[]{"targetType_", "targetTypeCase_", "bitField0_", "targetId_", "snapshotVersion_", "resumeToken_", "lastListenSequenceNumber_", nxf.e.class, nxf.c.class, "lastLimboFreeSnapshotVersion_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<mxf> cVar = PARSER;
                if (cVar == null) {
                    synchronized (mxf.class) {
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

    public static b newBuilder(mxf mxfVar) {
        return DEFAULT_INSTANCE.o(mxfVar);
    }

    public static mxf parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (mxf) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static mxf parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (mxf) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static mxf parseFrom(ui1 ui1Var) throws j18 {
        return (mxf) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static mxf parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (mxf) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static mxf parseFrom(byte[] bArr) throws j18 {
        return (mxf) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static mxf parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (mxf) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static mxf parseFrom(InputStream inputStream) throws IOException {
        return (mxf) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static mxf parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (mxf) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static mxf parseFrom(o42 o42Var) throws IOException {
        return (mxf) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static mxf parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (mxf) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
