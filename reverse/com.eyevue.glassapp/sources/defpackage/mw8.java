package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class mw8 extends nq6<mw8, b> implements nw8 {
    private static final mw8 DEFAULT_INSTANCE;
    public static final int FILTER_FIELD_NUMBER = 1;
    public static final int NAME_FIELD_NUMBER = 4;
    public static final int PAGE_SIZE_FIELD_NUMBER = 2;
    public static final int PAGE_TOKEN_FIELD_NUMBER = 3;
    private static volatile y0c<mw8> PARSER;
    private int pageSize_;
    private String name_ = "";
    private String filter_ = "";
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

    public static final class b extends nq6.b<mw8, b> implements nw8 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearFilter() {
            e();
            ((mw8) this.b).clearFilter();
            return this;
        }

        public b clearName() {
            e();
            ((mw8) this.b).clearName();
            return this;
        }

        public b clearPageSize() {
            e();
            ((mw8) this.b).clearPageSize();
            return this;
        }

        public b clearPageToken() {
            e();
            ((mw8) this.b).clearPageToken();
            return this;
        }

        @Override // defpackage.nw8
        public String getFilter() {
            return ((mw8) this.b).getFilter();
        }

        @Override // defpackage.nw8
        public ui1 getFilterBytes() {
            return ((mw8) this.b).getFilterBytes();
        }

        @Override // defpackage.nw8
        public String getName() {
            return ((mw8) this.b).getName();
        }

        @Override // defpackage.nw8
        public ui1 getNameBytes() {
            return ((mw8) this.b).getNameBytes();
        }

        @Override // defpackage.nw8
        public int getPageSize() {
            return ((mw8) this.b).getPageSize();
        }

        @Override // defpackage.nw8
        public String getPageToken() {
            return ((mw8) this.b).getPageToken();
        }

        @Override // defpackage.nw8
        public ui1 getPageTokenBytes() {
            return ((mw8) this.b).getPageTokenBytes();
        }

        public b setFilter(String str) {
            e();
            ((mw8) this.b).setFilter(str);
            return this;
        }

        public b setFilterBytes(ui1 ui1Var) {
            e();
            ((mw8) this.b).setFilterBytes(ui1Var);
            return this;
        }

        public b setName(String str) {
            e();
            ((mw8) this.b).setName(str);
            return this;
        }

        public b setNameBytes(ui1 ui1Var) {
            e();
            ((mw8) this.b).setNameBytes(ui1Var);
            return this;
        }

        public b setPageSize(int i) {
            e();
            ((mw8) this.b).setPageSize(i);
            return this;
        }

        public b setPageToken(String str) {
            e();
            ((mw8) this.b).setPageToken(str);
            return this;
        }

        public b setPageTokenBytes(ui1 ui1Var) {
            e();
            ((mw8) this.b).setPageTokenBytes(ui1Var);
            return this;
        }

        private b() {
            super(mw8.DEFAULT_INSTANCE);
        }
    }

    static {
        mw8 mw8Var = new mw8();
        DEFAULT_INSTANCE = mw8Var;
        nq6.h0(mw8.class, mw8Var);
    }

    private mw8() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFilter() {
        this.filter_ = getDefaultInstance().getFilter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPageSize() {
        this.pageSize_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPageToken() {
        this.pageToken_ = getDefaultInstance().getPageToken();
    }

    public static mw8 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static mw8 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (mw8) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static mw8 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (mw8) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<mw8> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFilter(String str) {
        str.getClass();
        this.filter_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFilterBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.filter_ = ui1Var.toStringUtf8();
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

    @Override // defpackage.nw8
    public String getFilter() {
        return this.filter_;
    }

    @Override // defpackage.nw8
    public ui1 getFilterBytes() {
        return ui1.copyFromUtf8(this.filter_);
    }

    @Override // defpackage.nw8
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.nw8
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.nw8
    public int getPageSize() {
        return this.pageSize_;
    }

    @Override // defpackage.nw8
    public String getPageToken() {
        return this.pageToken_;
    }

    @Override // defpackage.nw8
    public ui1 getPageTokenBytes() {
        return ui1.copyFromUtf8(this.pageToken_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new mw8();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\u0004\u0003Ȉ\u0004Ȉ", new Object[]{"filter_", "pageSize_", "pageToken_", "name_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<mw8> cVar = PARSER;
                if (cVar == null) {
                    synchronized (mw8.class) {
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

    public static b newBuilder(mw8 mw8Var) {
        return DEFAULT_INSTANCE.o(mw8Var);
    }

    public static mw8 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (mw8) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static mw8 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (mw8) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static mw8 parseFrom(ui1 ui1Var) throws j18 {
        return (mw8) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static mw8 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (mw8) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static mw8 parseFrom(byte[] bArr) throws j18 {
        return (mw8) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static mw8 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (mw8) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static mw8 parseFrom(InputStream inputStream) throws IOException {
        return (mw8) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static mw8 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (mw8) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static mw8 parseFrom(o42 o42Var) throws IOException {
        return (mw8) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static mw8 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (mw8) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
