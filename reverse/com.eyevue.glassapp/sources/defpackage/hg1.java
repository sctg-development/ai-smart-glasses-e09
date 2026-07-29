package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class hg1 extends nq6<hg1, b> implements jg1 {
    public static final int CREATE_TIME_FIELD_NUMBER = 2;
    private static final hg1 DEFAULT_INSTANCE;
    public static final int ID_FIELD_NUMBER = 1;
    private static volatile y0c<hg1> PARSER = null;
    public static final int TOTAL_BYTES_FIELD_NUMBER = 5;
    public static final int TOTAL_DOCUMENTS_FIELD_NUMBER = 4;
    public static final int VERSION_FIELD_NUMBER = 3;
    private int bitField0_;
    private scg createTime_;
    private String id_ = "";
    private long totalBytes_;
    private int totalDocuments_;
    private int version_;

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

    public static final class b extends nq6.b<hg1, b> implements jg1 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearCreateTime() {
            e();
            ((hg1) this.b).clearCreateTime();
            return this;
        }

        public b clearId() {
            e();
            ((hg1) this.b).clearId();
            return this;
        }

        public b clearTotalBytes() {
            e();
            ((hg1) this.b).clearTotalBytes();
            return this;
        }

        public b clearTotalDocuments() {
            e();
            ((hg1) this.b).clearTotalDocuments();
            return this;
        }

        public b clearVersion() {
            e();
            ((hg1) this.b).clearVersion();
            return this;
        }

        @Override // defpackage.jg1
        public scg getCreateTime() {
            return ((hg1) this.b).getCreateTime();
        }

        @Override // defpackage.jg1
        public String getId() {
            return ((hg1) this.b).getId();
        }

        @Override // defpackage.jg1
        public ui1 getIdBytes() {
            return ((hg1) this.b).getIdBytes();
        }

        @Override // defpackage.jg1
        public long getTotalBytes() {
            return ((hg1) this.b).getTotalBytes();
        }

        @Override // defpackage.jg1
        public int getTotalDocuments() {
            return ((hg1) this.b).getTotalDocuments();
        }

        @Override // defpackage.jg1
        public int getVersion() {
            return ((hg1) this.b).getVersion();
        }

        @Override // defpackage.jg1
        public boolean hasCreateTime() {
            return ((hg1) this.b).hasCreateTime();
        }

        public b mergeCreateTime(scg scgVar) {
            e();
            ((hg1) this.b).mergeCreateTime(scgVar);
            return this;
        }

        public b setCreateTime(scg scgVar) {
            e();
            ((hg1) this.b).setCreateTime(scgVar);
            return this;
        }

        public b setId(String str) {
            e();
            ((hg1) this.b).setId(str);
            return this;
        }

        public b setIdBytes(ui1 ui1Var) {
            e();
            ((hg1) this.b).setIdBytes(ui1Var);
            return this;
        }

        public b setTotalBytes(long j) {
            e();
            ((hg1) this.b).setTotalBytes(j);
            return this;
        }

        public b setTotalDocuments(int i) {
            e();
            ((hg1) this.b).setTotalDocuments(i);
            return this;
        }

        public b setVersion(int i) {
            e();
            ((hg1) this.b).setVersion(i);
            return this;
        }

        private b() {
            super(hg1.DEFAULT_INSTANCE);
        }

        public b setCreateTime(scg.b bVar) {
            e();
            ((hg1) this.b).setCreateTime(bVar.build());
            return this;
        }
    }

    static {
        hg1 hg1Var = new hg1();
        DEFAULT_INSTANCE = hg1Var;
        nq6.h0(hg1.class, hg1Var);
    }

    private hg1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCreateTime() {
        this.createTime_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearId() {
        this.id_ = getDefaultInstance().getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTotalBytes() {
        this.totalBytes_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTotalDocuments() {
        this.totalDocuments_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearVersion() {
        this.version_ = 0;
    }

    public static hg1 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeCreateTime(scg scgVar) {
        scgVar.getClass();
        scg scgVar2 = this.createTime_;
        if (scgVar2 == null || scgVar2 == scg.getDefaultInstance()) {
            this.createTime_ = scgVar;
        } else {
            this.createTime_ = scg.newBuilder(this.createTime_).mergeFrom(scgVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static hg1 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (hg1) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static hg1 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (hg1) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<hg1> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCreateTime(scg scgVar) {
        scgVar.getClass();
        this.createTime_ = scgVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setId(String str) {
        str.getClass();
        this.id_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setIdBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.id_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTotalBytes(long j) {
        this.totalBytes_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTotalDocuments(int i) {
        this.totalDocuments_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVersion(int i) {
        this.version_ = i;
    }

    @Override // defpackage.jg1
    public scg getCreateTime() {
        scg scgVar = this.createTime_;
        return scgVar == null ? scg.getDefaultInstance() : scgVar;
    }

    @Override // defpackage.jg1
    public String getId() {
        return this.id_;
    }

    @Override // defpackage.jg1
    public ui1 getIdBytes() {
        return ui1.copyFromUtf8(this.id_);
    }

    @Override // defpackage.jg1
    public long getTotalBytes() {
        return this.totalBytes_;
    }

    @Override // defpackage.jg1
    public int getTotalDocuments() {
        return this.totalDocuments_;
    }

    @Override // defpackage.jg1
    public int getVersion() {
        return this.version_;
    }

    @Override // defpackage.jg1
    public boolean hasCreateTime() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new hg1();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003\u000b\u0004\u000b\u0005\u0003", new Object[]{"bitField0_", "id_", "createTime_", "version_", "totalDocuments_", "totalBytes_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<hg1> cVar = PARSER;
                if (cVar == null) {
                    synchronized (hg1.class) {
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

    public static b newBuilder(hg1 hg1Var) {
        return DEFAULT_INSTANCE.o(hg1Var);
    }

    public static hg1 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (hg1) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static hg1 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (hg1) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static hg1 parseFrom(ui1 ui1Var) throws j18 {
        return (hg1) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static hg1 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (hg1) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static hg1 parseFrom(byte[] bArr) throws j18 {
        return (hg1) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static hg1 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (hg1) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static hg1 parseFrom(InputStream inputStream) throws IOException {
        return (hg1) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static hg1 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (hg1) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static hg1 parseFrom(o42 o42Var) throws IOException {
        return (hg1) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static hg1 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (hg1) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
