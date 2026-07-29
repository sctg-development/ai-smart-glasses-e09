package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public final class rb8 extends nq6<rb8, b> implements sb8 {
    private static final rb8 DEFAULT_INSTANCE;
    public static final int HEADER_FIELD_NUMBER = 1;
    private static volatile y0c<rb8> PARSER = null;
    public static final int QUERY_FIELD_NUMBER = 2;
    public static final int VALUE_PREFIX_FIELD_NUMBER = 3;
    private Object in_;
    private int inCase_ = 0;
    private String valuePrefix_ = "";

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

    public static final class b extends nq6.b<rb8, b> implements sb8 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearHeader() {
            e();
            ((rb8) this.b).clearHeader();
            return this;
        }

        public b clearIn() {
            e();
            ((rb8) this.b).clearIn();
            return this;
        }

        public b clearQuery() {
            e();
            ((rb8) this.b).clearQuery();
            return this;
        }

        public b clearValuePrefix() {
            e();
            ((rb8) this.b).clearValuePrefix();
            return this;
        }

        @Override // defpackage.sb8
        public String getHeader() {
            return ((rb8) this.b).getHeader();
        }

        @Override // defpackage.sb8
        public ui1 getHeaderBytes() {
            return ((rb8) this.b).getHeaderBytes();
        }

        @Override // defpackage.sb8
        public c getInCase() {
            return ((rb8) this.b).getInCase();
        }

        @Override // defpackage.sb8
        public String getQuery() {
            return ((rb8) this.b).getQuery();
        }

        @Override // defpackage.sb8
        public ui1 getQueryBytes() {
            return ((rb8) this.b).getQueryBytes();
        }

        @Override // defpackage.sb8
        public String getValuePrefix() {
            return ((rb8) this.b).getValuePrefix();
        }

        @Override // defpackage.sb8
        public ui1 getValuePrefixBytes() {
            return ((rb8) this.b).getValuePrefixBytes();
        }

        @Override // defpackage.sb8
        public boolean hasHeader() {
            return ((rb8) this.b).hasHeader();
        }

        @Override // defpackage.sb8
        public boolean hasQuery() {
            return ((rb8) this.b).hasQuery();
        }

        public b setHeader(String str) {
            e();
            ((rb8) this.b).setHeader(str);
            return this;
        }

        public b setHeaderBytes(ui1 ui1Var) {
            e();
            ((rb8) this.b).setHeaderBytes(ui1Var);
            return this;
        }

        public b setQuery(String str) {
            e();
            ((rb8) this.b).setQuery(str);
            return this;
        }

        public b setQueryBytes(ui1 ui1Var) {
            e();
            ((rb8) this.b).setQueryBytes(ui1Var);
            return this;
        }

        public b setValuePrefix(String str) {
            e();
            ((rb8) this.b).setValuePrefix(str);
            return this;
        }

        public b setValuePrefixBytes(ui1 ui1Var) {
            e();
            ((rb8) this.b).setValuePrefixBytes(ui1Var);
            return this;
        }

        private b() {
            super(rb8.DEFAULT_INSTANCE);
        }
    }

    public enum c {
        HEADER(1),
        QUERY(2),
        IN_NOT_SET(0);

        public final int a;

        c(int i) {
            this.a = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return IN_NOT_SET;
            }
            if (i == 1) {
                return HEADER;
            }
            if (i != 2) {
                return null;
            }
            return QUERY;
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
        rb8 rb8Var = new rb8();
        DEFAULT_INSTANCE = rb8Var;
        nq6.h0(rb8.class, rb8Var);
    }

    private rb8() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHeader() {
        if (this.inCase_ == 1) {
            this.inCase_ = 0;
            this.in_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearIn() {
        this.inCase_ = 0;
        this.in_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearQuery() {
        if (this.inCase_ == 2) {
            this.inCase_ = 0;
            this.in_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValuePrefix() {
        this.valuePrefix_ = getDefaultInstance().getValuePrefix();
    }

    public static rb8 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static rb8 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (rb8) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static rb8 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (rb8) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<rb8> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeader(String str) {
        str.getClass();
        this.inCase_ = 1;
        this.in_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeaderBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.in_ = ui1Var.toStringUtf8();
        this.inCase_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setQuery(String str) {
        str.getClass();
        this.inCase_ = 2;
        this.in_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setQueryBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.in_ = ui1Var.toStringUtf8();
        this.inCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValuePrefix(String str) {
        str.getClass();
        this.valuePrefix_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValuePrefixBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.valuePrefix_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.sb8
    public String getHeader() {
        return this.inCase_ == 1 ? (String) this.in_ : "";
    }

    @Override // defpackage.sb8
    public ui1 getHeaderBytes() {
        return ui1.copyFromUtf8(this.inCase_ == 1 ? (String) this.in_ : "");
    }

    @Override // defpackage.sb8
    public c getInCase() {
        return c.forNumber(this.inCase_);
    }

    @Override // defpackage.sb8
    public String getQuery() {
        return this.inCase_ == 2 ? (String) this.in_ : "";
    }

    @Override // defpackage.sb8
    public ui1 getQueryBytes() {
        return ui1.copyFromUtf8(this.inCase_ == 2 ? (String) this.in_ : "");
    }

    @Override // defpackage.sb8
    public String getValuePrefix() {
        return this.valuePrefix_;
    }

    @Override // defpackage.sb8
    public ui1 getValuePrefixBytes() {
        return ui1.copyFromUtf8(this.valuePrefix_);
    }

    @Override // defpackage.sb8
    public boolean hasHeader() {
        return this.inCase_ == 1;
    }

    @Override // defpackage.sb8
    public boolean hasQuery() {
        return this.inCase_ == 2;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new rb8();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȼ\u0000\u0002Ȼ\u0000\u0003Ȉ", new Object[]{"in_", "inCase_", "valuePrefix_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<rb8> cVar = PARSER;
                if (cVar == null) {
                    synchronized (rb8.class) {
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

    public static b newBuilder(rb8 rb8Var) {
        return DEFAULT_INSTANCE.o(rb8Var);
    }

    public static rb8 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (rb8) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static rb8 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (rb8) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static rb8 parseFrom(ui1 ui1Var) throws j18 {
        return (rb8) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static rb8 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (rb8) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static rb8 parseFrom(byte[] bArr) throws j18 {
        return (rb8) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static rb8 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (rb8) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static rb8 parseFrom(InputStream inputStream) throws IOException {
        return (rb8) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static rb8 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (rb8) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static rb8 parseFrom(o42 o42Var) throws IOException {
        return (rb8) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static rb8 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (rb8) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
