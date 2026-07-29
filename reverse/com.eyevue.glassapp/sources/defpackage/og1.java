package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class og1 extends nq6<og1, b> implements qg1 {
    private static final og1 DEFAULT_INSTANCE;
    public static final int EXISTS_FIELD_NUMBER = 3;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0c<og1> PARSER = null;
    public static final int QUERIES_FIELD_NUMBER = 4;
    public static final int READ_TIME_FIELD_NUMBER = 2;
    private int bitField0_;
    private boolean exists_;
    private String name_ = "";
    private cx7.k<String> queries_ = nq6.x();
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

    public static final class b extends nq6.b<og1, b> implements qg1 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllQueries(Iterable<String> iterable) {
            e();
            ((og1) this.b).addAllQueries(iterable);
            return this;
        }

        public b addQueries(String str) {
            e();
            ((og1) this.b).addQueries(str);
            return this;
        }

        public b addQueriesBytes(ui1 ui1Var) {
            e();
            ((og1) this.b).addQueriesBytes(ui1Var);
            return this;
        }

        public b clearExists() {
            e();
            ((og1) this.b).clearExists();
            return this;
        }

        public b clearName() {
            e();
            ((og1) this.b).clearName();
            return this;
        }

        public b clearQueries() {
            e();
            ((og1) this.b).clearQueries();
            return this;
        }

        public b clearReadTime() {
            e();
            ((og1) this.b).clearReadTime();
            return this;
        }

        @Override // defpackage.qg1
        public boolean getExists() {
            return ((og1) this.b).getExists();
        }

        @Override // defpackage.qg1
        public String getName() {
            return ((og1) this.b).getName();
        }

        @Override // defpackage.qg1
        public ui1 getNameBytes() {
            return ((og1) this.b).getNameBytes();
        }

        @Override // defpackage.qg1
        public String getQueries(int i) {
            return ((og1) this.b).getQueries(i);
        }

        @Override // defpackage.qg1
        public ui1 getQueriesBytes(int i) {
            return ((og1) this.b).getQueriesBytes(i);
        }

        @Override // defpackage.qg1
        public int getQueriesCount() {
            return ((og1) this.b).getQueriesCount();
        }

        @Override // defpackage.qg1
        public List<String> getQueriesList() {
            return Collections.unmodifiableList(((og1) this.b).getQueriesList());
        }

        @Override // defpackage.qg1
        public scg getReadTime() {
            return ((og1) this.b).getReadTime();
        }

        @Override // defpackage.qg1
        public boolean hasReadTime() {
            return ((og1) this.b).hasReadTime();
        }

        public b mergeReadTime(scg scgVar) {
            e();
            ((og1) this.b).mergeReadTime(scgVar);
            return this;
        }

        public b setExists(boolean z) {
            e();
            ((og1) this.b).setExists(z);
            return this;
        }

        public b setName(String str) {
            e();
            ((og1) this.b).setName(str);
            return this;
        }

        public b setNameBytes(ui1 ui1Var) {
            e();
            ((og1) this.b).setNameBytes(ui1Var);
            return this;
        }

        public b setQueries(int i, String str) {
            e();
            ((og1) this.b).setQueries(i, str);
            return this;
        }

        public b setReadTime(scg scgVar) {
            e();
            ((og1) this.b).setReadTime(scgVar);
            return this;
        }

        private b() {
            super(og1.DEFAULT_INSTANCE);
        }

        public b setReadTime(scg.b bVar) {
            e();
            ((og1) this.b).setReadTime(bVar.build());
            return this;
        }
    }

    static {
        og1 og1Var = new og1();
        DEFAULT_INSTANCE = og1Var;
        nq6.h0(og1.class, og1Var);
    }

    private og1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllQueries(Iterable<String> iterable) {
        ensureQueriesIsMutable();
        e3.b(iterable, this.queries_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addQueries(String str) {
        str.getClass();
        ensureQueriesIsMutable();
        this.queries_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addQueriesBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        ensureQueriesIsMutable();
        this.queries_.add(ui1Var.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExists() {
        this.exists_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearQueries() {
        this.queries_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReadTime() {
        this.readTime_ = null;
        this.bitField0_ &= -2;
    }

    private void ensureQueriesIsMutable() {
        cx7.k<String> kVar = this.queries_;
        if (kVar.isModifiable()) {
            return;
        }
        this.queries_ = nq6.P(kVar);
    }

    public static og1 getDefaultInstance() {
        return DEFAULT_INSTANCE;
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
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static og1 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (og1) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static og1 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (og1) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<og1> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExists(boolean z) {
        this.exists_ = z;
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
    public void setQueries(int i, String str) {
        str.getClass();
        ensureQueriesIsMutable();
        this.queries_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReadTime(scg scgVar) {
        scgVar.getClass();
        this.readTime_ = scgVar;
        this.bitField0_ |= 1;
    }

    @Override // defpackage.qg1
    public boolean getExists() {
        return this.exists_;
    }

    @Override // defpackage.qg1
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.qg1
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.qg1
    public String getQueries(int i) {
        return this.queries_.get(i);
    }

    @Override // defpackage.qg1
    public ui1 getQueriesBytes(int i) {
        return ui1.copyFromUtf8(this.queries_.get(i));
    }

    @Override // defpackage.qg1
    public int getQueriesCount() {
        return this.queries_.size();
    }

    @Override // defpackage.qg1
    public List<String> getQueriesList() {
        return this.queries_;
    }

    @Override // defpackage.qg1
    public scg getReadTime() {
        scg scgVar = this.readTime_;
        return scgVar == null ? scg.getDefaultInstance() : scgVar;
    }

    @Override // defpackage.qg1
    public boolean hasReadTime() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new og1();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002ဉ\u0000\u0003\u0007\u0004Ț", new Object[]{"bitField0_", "name_", "readTime_", "exists_", "queries_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<og1> cVar = PARSER;
                if (cVar == null) {
                    synchronized (og1.class) {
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

    public static b newBuilder(og1 og1Var) {
        return DEFAULT_INSTANCE.o(og1Var);
    }

    public static og1 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (og1) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static og1 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (og1) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static og1 parseFrom(ui1 ui1Var) throws j18 {
        return (og1) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static og1 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (og1) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static og1 parseFrom(byte[] bArr) throws j18 {
        return (og1) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static og1 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (og1) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static og1 parseFrom(InputStream inputStream) throws IOException {
        return (og1) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static og1 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (og1) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static og1 parseFrom(o42 o42Var) throws IOException {
        return (og1) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static og1 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (og1) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
