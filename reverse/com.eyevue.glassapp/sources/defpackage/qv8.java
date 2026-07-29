package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class qv8 extends nq6<qv8, b> implements rv8 {
    private static final qv8 DEFAULT_INSTANCE;
    public static final int PAGE_SIZE_FIELD_NUMBER = 2;
    public static final int PAGE_TOKEN_FIELD_NUMBER = 3;
    public static final int PARENT_FIELD_NUMBER = 1;
    private static volatile y0c<qv8> PARSER;
    private int pageSize_;
    private String parent_ = "";
    private String pageToken_ = "";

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

    public static final class b extends nq6.b<qv8, b> implements rv8 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearPageSize() {
            e();
            ((qv8) this.b).clearPageSize();
            return this;
        }

        public b clearPageToken() {
            e();
            ((qv8) this.b).clearPageToken();
            return this;
        }

        public b clearParent() {
            e();
            ((qv8) this.b).clearParent();
            return this;
        }

        @Override // defpackage.rv8
        public int getPageSize() {
            return ((qv8) this.b).getPageSize();
        }

        @Override // defpackage.rv8
        public String getPageToken() {
            return ((qv8) this.b).getPageToken();
        }

        @Override // defpackage.rv8
        public ui1 getPageTokenBytes() {
            return ((qv8) this.b).getPageTokenBytes();
        }

        @Override // defpackage.rv8
        public String getParent() {
            return ((qv8) this.b).getParent();
        }

        @Override // defpackage.rv8
        public ui1 getParentBytes() {
            return ((qv8) this.b).getParentBytes();
        }

        public b setPageSize(int i) {
            e();
            ((qv8) this.b).setPageSize(i);
            return this;
        }

        public b setPageToken(String str) {
            e();
            ((qv8) this.b).setPageToken(str);
            return this;
        }

        public b setPageTokenBytes(ui1 ui1Var) {
            e();
            ((qv8) this.b).setPageTokenBytes(ui1Var);
            return this;
        }

        public b setParent(String str) {
            e();
            ((qv8) this.b).setParent(str);
            return this;
        }

        public b setParentBytes(ui1 ui1Var) {
            e();
            ((qv8) this.b).setParentBytes(ui1Var);
            return this;
        }

        private b() {
            super(qv8.DEFAULT_INSTANCE);
        }
    }

    static {
        qv8 qv8Var = new qv8();
        DEFAULT_INSTANCE = qv8Var;
        nq6.h0(qv8.class, qv8Var);
    }

    private qv8() {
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

    public static qv8 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static qv8 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (qv8) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static qv8 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (qv8) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<qv8> parser() {
        return DEFAULT_INSTANCE.getParserForType();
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

    @Override // defpackage.rv8
    public int getPageSize() {
        return this.pageSize_;
    }

    @Override // defpackage.rv8
    public String getPageToken() {
        return this.pageToken_;
    }

    @Override // defpackage.rv8
    public ui1 getPageTokenBytes() {
        return ui1.copyFromUtf8(this.pageToken_);
    }

    @Override // defpackage.rv8
    public String getParent() {
        return this.parent_;
    }

    @Override // defpackage.rv8
    public ui1 getParentBytes() {
        return ui1.copyFromUtf8(this.parent_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new qv8();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003Ȉ", new Object[]{"parent_", "pageSize_", "pageToken_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<qv8> cVar = PARSER;
                if (cVar == null) {
                    synchronized (qv8.class) {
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

    public static b newBuilder(qv8 qv8Var) {
        return DEFAULT_INSTANCE.o(qv8Var);
    }

    public static qv8 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (qv8) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static qv8 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (qv8) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static qv8 parseFrom(ui1 ui1Var) throws j18 {
        return (qv8) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static qv8 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (qv8) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static qv8 parseFrom(byte[] bArr) throws j18 {
        return (qv8) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static qv8 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (qv8) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static qv8 parseFrom(InputStream inputStream) throws IOException {
        return (qv8) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static qv8 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (qv8) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static qv8 parseFrom(o42 o42Var) throws IOException {
        return (qv8) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static qv8 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (qv8) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
