package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class jsa extends nq6<jsa, b> implements lsa {
    public static final int BUNDLED_QUERY_FIELD_NUMBER = 2;
    private static final jsa DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0c<jsa> PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 3;
    private int bitField0_;
    private tg1 bundledQuery_;
    private String name_ = "";
    private scg readTime_;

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

    public static final class b extends nq6.b<jsa, b> implements lsa {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearBundledQuery() {
            e();
            ((jsa) this.b).clearBundledQuery();
            return this;
        }

        public b clearName() {
            e();
            ((jsa) this.b).clearName();
            return this;
        }

        public b clearReadTime() {
            e();
            ((jsa) this.b).clearReadTime();
            return this;
        }

        @Override // defpackage.lsa
        public tg1 getBundledQuery() {
            return ((jsa) this.b).getBundledQuery();
        }

        @Override // defpackage.lsa
        public String getName() {
            return ((jsa) this.b).getName();
        }

        @Override // defpackage.lsa
        public ui1 getNameBytes() {
            return ((jsa) this.b).getNameBytes();
        }

        @Override // defpackage.lsa
        public scg getReadTime() {
            return ((jsa) this.b).getReadTime();
        }

        @Override // defpackage.lsa
        public boolean hasBundledQuery() {
            return ((jsa) this.b).hasBundledQuery();
        }

        @Override // defpackage.lsa
        public boolean hasReadTime() {
            return ((jsa) this.b).hasReadTime();
        }

        public b mergeBundledQuery(tg1 tg1Var) {
            e();
            ((jsa) this.b).mergeBundledQuery(tg1Var);
            return this;
        }

        public b mergeReadTime(scg scgVar) {
            e();
            ((jsa) this.b).mergeReadTime(scgVar);
            return this;
        }

        public b setBundledQuery(tg1 tg1Var) {
            e();
            ((jsa) this.b).setBundledQuery(tg1Var);
            return this;
        }

        public b setName(String str) {
            e();
            ((jsa) this.b).setName(str);
            return this;
        }

        public b setNameBytes(ui1 ui1Var) {
            e();
            ((jsa) this.b).setNameBytes(ui1Var);
            return this;
        }

        public b setReadTime(scg scgVar) {
            e();
            ((jsa) this.b).setReadTime(scgVar);
            return this;
        }

        private b() {
            super(jsa.DEFAULT_INSTANCE);
        }

        public b setBundledQuery(tg1.b bVar) {
            e();
            ((jsa) this.b).setBundledQuery(bVar.build());
            return this;
        }

        public b setReadTime(scg.b bVar) {
            e();
            ((jsa) this.b).setReadTime(bVar.build());
            return this;
        }
    }

    static {
        jsa jsaVar = new jsa();
        DEFAULT_INSTANCE = jsaVar;
        nq6.h0(jsa.class, jsaVar);
    }

    private jsa() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBundledQuery() {
        this.bundledQuery_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReadTime() {
        this.readTime_ = null;
        this.bitField0_ &= -3;
    }

    public static jsa getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeBundledQuery(tg1 tg1Var) {
        tg1Var.getClass();
        tg1 tg1Var2 = this.bundledQuery_;
        if (tg1Var2 == null || tg1Var2 == tg1.getDefaultInstance()) {
            this.bundledQuery_ = tg1Var;
        } else {
            this.bundledQuery_ = tg1.newBuilder(this.bundledQuery_).mergeFrom(tg1Var).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeReadTime(scg scgVar) {
        scgVar.getClass();
        scg scgVar2 = this.readTime_;
        if (scgVar2 == null || scgVar2 == scg.getDefaultInstance()) {
            this.readTime_ = scgVar;
        } else {
            this.readTime_ = scg.newBuilder(this.readTime_).mergeFrom(scgVar).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static jsa parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (jsa) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static jsa parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (jsa) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<jsa> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBundledQuery(tg1 tg1Var) {
        tg1Var.getClass();
        this.bundledQuery_ = tg1Var;
        this.bitField0_ |= 1;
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
    public void setReadTime(scg scgVar) {
        scgVar.getClass();
        this.readTime_ = scgVar;
        this.bitField0_ |= 2;
    }

    @Override // defpackage.lsa
    public tg1 getBundledQuery() {
        tg1 tg1Var = this.bundledQuery_;
        return tg1Var == null ? tg1.getDefaultInstance() : tg1Var;
    }

    @Override // defpackage.lsa
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.lsa
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.lsa
    public scg getReadTime() {
        scg scgVar = this.readTime_;
        return scgVar == null ? scg.getDefaultInstance() : scgVar;
    }

    @Override // defpackage.lsa
    public boolean hasBundledQuery() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.lsa
    public boolean hasReadTime() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new jsa();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"bitField0_", "name_", "bundledQuery_", "readTime_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<jsa> cVar = PARSER;
                if (cVar == null) {
                    synchronized (jsa.class) {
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

    public static b newBuilder(jsa jsaVar) {
        return DEFAULT_INSTANCE.o(jsaVar);
    }

    public static jsa parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (jsa) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static jsa parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (jsa) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static jsa parseFrom(ui1 ui1Var) throws j18 {
        return (jsa) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static jsa parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (jsa) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static jsa parseFrom(byte[] bArr) throws j18 {
        return (jsa) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static jsa parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (jsa) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static jsa parseFrom(InputStream inputStream) throws IOException {
        return (jsa) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static jsa parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (jsa) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static jsa parseFrom(o42 o42Var) throws IOException {
        return (jsa) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static jsa parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (jsa) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
