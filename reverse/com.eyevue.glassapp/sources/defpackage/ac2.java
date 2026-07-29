package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class ac2 extends nq6<ac2, b> implements bc2 {
    public static final int DATABASE_FIELD_NUMBER = 1;
    private static final ac2 DEFAULT_INSTANCE;
    private static volatile y0c<ac2> PARSER = null;
    public static final int TRANSACTION_FIELD_NUMBER = 3;
    public static final int WRITES_FIELD_NUMBER = 2;
    private String database_ = "";
    private cx7.k<zyh> writes_ = nq6.x();
    private ui1 transaction_ = ui1.e;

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

    public static final class b extends nq6.b<ac2, b> implements bc2 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllWrites(Iterable<? extends zyh> iterable) {
            e();
            ((ac2) this.b).addAllWrites(iterable);
            return this;
        }

        public b addWrites(zyh zyhVar) {
            e();
            ((ac2) this.b).addWrites(zyhVar);
            return this;
        }

        public b clearDatabase() {
            e();
            ((ac2) this.b).clearDatabase();
            return this;
        }

        public b clearTransaction() {
            e();
            ((ac2) this.b).clearTransaction();
            return this;
        }

        public b clearWrites() {
            e();
            ((ac2) this.b).clearWrites();
            return this;
        }

        @Override // defpackage.bc2
        public String getDatabase() {
            return ((ac2) this.b).getDatabase();
        }

        @Override // defpackage.bc2
        public ui1 getDatabaseBytes() {
            return ((ac2) this.b).getDatabaseBytes();
        }

        @Override // defpackage.bc2
        public ui1 getTransaction() {
            return ((ac2) this.b).getTransaction();
        }

        @Override // defpackage.bc2
        public zyh getWrites(int i) {
            return ((ac2) this.b).getWrites(i);
        }

        @Override // defpackage.bc2
        public int getWritesCount() {
            return ((ac2) this.b).getWritesCount();
        }

        @Override // defpackage.bc2
        public List<zyh> getWritesList() {
            return Collections.unmodifiableList(((ac2) this.b).getWritesList());
        }

        public b removeWrites(int i) {
            e();
            ((ac2) this.b).removeWrites(i);
            return this;
        }

        public b setDatabase(String str) {
            e();
            ((ac2) this.b).setDatabase(str);
            return this;
        }

        public b setDatabaseBytes(ui1 ui1Var) {
            e();
            ((ac2) this.b).setDatabaseBytes(ui1Var);
            return this;
        }

        public b setTransaction(ui1 ui1Var) {
            e();
            ((ac2) this.b).setTransaction(ui1Var);
            return this;
        }

        public b setWrites(int i, zyh zyhVar) {
            e();
            ((ac2) this.b).setWrites(i, zyhVar);
            return this;
        }

        private b() {
            super(ac2.DEFAULT_INSTANCE);
        }

        public b addWrites(int i, zyh zyhVar) {
            e();
            ((ac2) this.b).addWrites(i, zyhVar);
            return this;
        }

        public b setWrites(int i, zyh.b bVar) {
            e();
            ((ac2) this.b).setWrites(i, bVar.build());
            return this;
        }

        public b addWrites(zyh.b bVar) {
            e();
            ((ac2) this.b).addWrites(bVar.build());
            return this;
        }

        public b addWrites(int i, zyh.b bVar) {
            e();
            ((ac2) this.b).addWrites(i, bVar.build());
            return this;
        }
    }

    static {
        ac2 ac2Var = new ac2();
        DEFAULT_INSTANCE = ac2Var;
        nq6.h0(ac2.class, ac2Var);
    }

    private ac2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllWrites(Iterable<? extends zyh> iterable) {
        ensureWritesIsMutable();
        e3.b(iterable, this.writes_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWrites(zyh zyhVar) {
        zyhVar.getClass();
        ensureWritesIsMutable();
        this.writes_.add(zyhVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDatabase() {
        this.database_ = getDefaultInstance().getDatabase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTransaction() {
        this.transaction_ = getDefaultInstance().getTransaction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWrites() {
        this.writes_ = nq6.x();
    }

    private void ensureWritesIsMutable() {
        cx7.k<zyh> kVar = this.writes_;
        if (kVar.isModifiable()) {
            return;
        }
        this.writes_ = nq6.P(kVar);
    }

    public static ac2 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static ac2 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ac2) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static ac2 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (ac2) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<ac2> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeWrites(int i) {
        ensureWritesIsMutable();
        this.writes_.remove(i);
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
    public void setTransaction(ui1 ui1Var) {
        ui1Var.getClass();
        this.transaction_ = ui1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWrites(int i, zyh zyhVar) {
        zyhVar.getClass();
        ensureWritesIsMutable();
        this.writes_.set(i, zyhVar);
    }

    @Override // defpackage.bc2
    public String getDatabase() {
        return this.database_;
    }

    @Override // defpackage.bc2
    public ui1 getDatabaseBytes() {
        return ui1.copyFromUtf8(this.database_);
    }

    @Override // defpackage.bc2
    public ui1 getTransaction() {
        return this.transaction_;
    }

    @Override // defpackage.bc2
    public zyh getWrites(int i) {
        return this.writes_.get(i);
    }

    @Override // defpackage.bc2
    public int getWritesCount() {
        return this.writes_.size();
    }

    @Override // defpackage.bc2
    public List<zyh> getWritesList() {
        return this.writes_;
    }

    public fzh getWritesOrBuilder(int i) {
        return this.writes_.get(i);
    }

    public List<? extends fzh> getWritesOrBuilderList() {
        return this.writes_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new ac2();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u001b\u0003\n", new Object[]{"database_", "writes_", zyh.class, "transaction_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<ac2> cVar = PARSER;
                if (cVar == null) {
                    synchronized (ac2.class) {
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

    public static b newBuilder(ac2 ac2Var) {
        return DEFAULT_INSTANCE.o(ac2Var);
    }

    public static ac2 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ac2) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ac2 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (ac2) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static ac2 parseFrom(ui1 ui1Var) throws j18 {
        return (ac2) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWrites(int i, zyh zyhVar) {
        zyhVar.getClass();
        ensureWritesIsMutable();
        this.writes_.add(i, zyhVar);
    }

    public static ac2 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (ac2) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static ac2 parseFrom(byte[] bArr) throws j18 {
        return (ac2) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static ac2 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (ac2) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static ac2 parseFrom(InputStream inputStream) throws IOException {
        return (ac2) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static ac2 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ac2) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ac2 parseFrom(o42 o42Var) throws IOException {
        return (ac2) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static ac2 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (ac2) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
