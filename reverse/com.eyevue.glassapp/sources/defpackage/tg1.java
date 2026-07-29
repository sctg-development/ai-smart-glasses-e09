package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class tg1 extends nq6<tg1, b> implements vg1 {
    private static final tg1 DEFAULT_INSTANCE;
    public static final int LIMIT_TYPE_FIELD_NUMBER = 3;
    public static final int PARENT_FIELD_NUMBER = 1;
    private static volatile y0c<tg1> PARSER = null;
    public static final int STRUCTURED_QUERY_FIELD_NUMBER = 2;
    private int limitType_;
    private Object queryType_;
    private int queryTypeCase_ = 0;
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

    public static final class b extends nq6.b<tg1, b> implements vg1 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearLimitType() {
            e();
            ((tg1) this.b).clearLimitType();
            return this;
        }

        public b clearParent() {
            e();
            ((tg1) this.b).clearParent();
            return this;
        }

        public b clearQueryType() {
            e();
            ((tg1) this.b).clearQueryType();
            return this;
        }

        public b clearStructuredQuery() {
            e();
            ((tg1) this.b).clearStructuredQuery();
            return this;
        }

        @Override // defpackage.vg1
        public c getLimitType() {
            return ((tg1) this.b).getLimitType();
        }

        @Override // defpackage.vg1
        public int getLimitTypeValue() {
            return ((tg1) this.b).getLimitTypeValue();
        }

        @Override // defpackage.vg1
        public String getParent() {
            return ((tg1) this.b).getParent();
        }

        @Override // defpackage.vg1
        public ui1 getParentBytes() {
            return ((tg1) this.b).getParentBytes();
        }

        @Override // defpackage.vg1
        public d getQueryTypeCase() {
            return ((tg1) this.b).getQueryTypeCase();
        }

        @Override // defpackage.vg1
        public nnf getStructuredQuery() {
            return ((tg1) this.b).getStructuredQuery();
        }

        @Override // defpackage.vg1
        public boolean hasStructuredQuery() {
            return ((tg1) this.b).hasStructuredQuery();
        }

        public b mergeStructuredQuery(nnf nnfVar) {
            e();
            ((tg1) this.b).mergeStructuredQuery(nnfVar);
            return this;
        }

        public b setLimitType(c cVar) {
            e();
            ((tg1) this.b).setLimitType(cVar);
            return this;
        }

        public b setLimitTypeValue(int i) {
            e();
            ((tg1) this.b).setLimitTypeValue(i);
            return this;
        }

        public b setParent(String str) {
            e();
            ((tg1) this.b).setParent(str);
            return this;
        }

        public b setParentBytes(ui1 ui1Var) {
            e();
            ((tg1) this.b).setParentBytes(ui1Var);
            return this;
        }

        public b setStructuredQuery(nnf nnfVar) {
            e();
            ((tg1) this.b).setStructuredQuery(nnfVar);
            return this;
        }

        private b() {
            super(tg1.DEFAULT_INSTANCE);
        }

        public b setStructuredQuery(nnf.b bVar) {
            e();
            ((tg1) this.b).setStructuredQuery(bVar.build());
            return this;
        }
    }

    public enum c implements cx7.d {
        FIRST(0),
        LAST(1),
        UNRECOGNIZED(-1);

        public static final int e = 0;
        public static final int f = 1;
        public static final cx7.e<c> m = new a();
        public final int a;

        public class a implements cx7.e<c> {
            @Override // cx7.e
            public c findValueByNumber(int i) {
                return c.forNumber(i);
            }
        }

        public static final class b implements cx7.f {
            public static final cx7.f a = new b();

            private b() {
            }

            @Override // cx7.f
            public boolean isInRange(int i) {
                return c.forNumber(i) != null;
            }
        }

        c(int i) {
            this.a = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return FIRST;
            }
            if (i != 1) {
                return null;
            }
            return LAST;
        }

        public static cx7.e<c> internalGetValueMap() {
            return m;
        }

        public static cx7.f internalGetVerifier() {
            return b.a;
        }

        @Override // cx7.d
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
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
        tg1 tg1Var = new tg1();
        DEFAULT_INSTANCE = tg1Var;
        nq6.h0(tg1.class, tg1Var);
    }

    private tg1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLimitType() {
        this.limitType_ = 0;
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
    public void clearStructuredQuery() {
        if (this.queryTypeCase_ == 2) {
            this.queryTypeCase_ = 0;
            this.queryType_ = null;
        }
    }

    public static tg1 getDefaultInstance() {
        return DEFAULT_INSTANCE;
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

    public static tg1 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (tg1) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static tg1 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (tg1) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<tg1> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLimitType(c cVar) {
        this.limitType_ = cVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLimitTypeValue(int i) {
        this.limitType_ = i;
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
    public void setStructuredQuery(nnf nnfVar) {
        nnfVar.getClass();
        this.queryType_ = nnfVar;
        this.queryTypeCase_ = 2;
    }

    @Override // defpackage.vg1
    public c getLimitType() {
        c cVarForNumber = c.forNumber(this.limitType_);
        return cVarForNumber == null ? c.UNRECOGNIZED : cVarForNumber;
    }

    @Override // defpackage.vg1
    public int getLimitTypeValue() {
        return this.limitType_;
    }

    @Override // defpackage.vg1
    public String getParent() {
        return this.parent_;
    }

    @Override // defpackage.vg1
    public ui1 getParentBytes() {
        return ui1.copyFromUtf8(this.parent_);
    }

    @Override // defpackage.vg1
    public d getQueryTypeCase() {
        return d.forNumber(this.queryTypeCase_);
    }

    @Override // defpackage.vg1
    public nnf getStructuredQuery() {
        return this.queryTypeCase_ == 2 ? (nnf) this.queryType_ : nnf.getDefaultInstance();
    }

    @Override // defpackage.vg1
    public boolean hasStructuredQuery() {
        return this.queryTypeCase_ == 2;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new tg1();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002<\u0000\u0003\f", new Object[]{"queryType_", "queryTypeCase_", "parent_", nnf.class, "limitType_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<tg1> cVar = PARSER;
                if (cVar == null) {
                    synchronized (tg1.class) {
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

    public static b newBuilder(tg1 tg1Var) {
        return DEFAULT_INSTANCE.o(tg1Var);
    }

    public static tg1 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (tg1) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static tg1 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (tg1) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static tg1 parseFrom(ui1 ui1Var) throws j18 {
        return (tg1) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static tg1 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (tg1) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static tg1 parseFrom(byte[] bArr) throws j18 {
        return (tg1) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static tg1 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (tg1) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static tg1 parseFrom(InputStream inputStream) throws IOException {
        return (tg1) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static tg1 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (tg1) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static tg1 parseFrom(o42 o42Var) throws IOException {
        return (tg1) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static tg1 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (tg1) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
