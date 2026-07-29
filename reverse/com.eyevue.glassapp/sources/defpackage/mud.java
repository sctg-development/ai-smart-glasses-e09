package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class mud extends nq6<mud, b> implements nud {
    private static final mud DEFAULT_INSTANCE;
    private static volatile y0c<mud> PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 3;
    public static final int RESULT_FIELD_NUMBER = 1;
    public static final int TRANSACTION_FIELD_NUMBER = 2;
    private int bitField0_;
    private scg readTime_;
    private aj result_;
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

    public static final class b extends nq6.b<mud, b> implements nud {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearReadTime() {
            e();
            ((mud) this.b).clearReadTime();
            return this;
        }

        public b clearResult() {
            e();
            ((mud) this.b).clearResult();
            return this;
        }

        public b clearTransaction() {
            e();
            ((mud) this.b).clearTransaction();
            return this;
        }

        @Override // defpackage.nud
        public scg getReadTime() {
            return ((mud) this.b).getReadTime();
        }

        @Override // defpackage.nud
        public aj getResult() {
            return ((mud) this.b).getResult();
        }

        @Override // defpackage.nud
        public ui1 getTransaction() {
            return ((mud) this.b).getTransaction();
        }

        @Override // defpackage.nud
        public boolean hasReadTime() {
            return ((mud) this.b).hasReadTime();
        }

        @Override // defpackage.nud
        public boolean hasResult() {
            return ((mud) this.b).hasResult();
        }

        public b mergeReadTime(scg scgVar) {
            e();
            ((mud) this.b).mergeReadTime(scgVar);
            return this;
        }

        public b mergeResult(aj ajVar) {
            e();
            ((mud) this.b).mergeResult(ajVar);
            return this;
        }

        public b setReadTime(scg scgVar) {
            e();
            ((mud) this.b).setReadTime(scgVar);
            return this;
        }

        public b setResult(aj ajVar) {
            e();
            ((mud) this.b).setResult(ajVar);
            return this;
        }

        public b setTransaction(ui1 ui1Var) {
            e();
            ((mud) this.b).setTransaction(ui1Var);
            return this;
        }

        private b() {
            super(mud.DEFAULT_INSTANCE);
        }

        public b setReadTime(scg.b bVar) {
            e();
            ((mud) this.b).setReadTime(bVar.build());
            return this;
        }

        public b setResult(aj.c cVar) {
            e();
            ((mud) this.b).setResult(cVar.build());
            return this;
        }
    }

    static {
        mud mudVar = new mud();
        DEFAULT_INSTANCE = mudVar;
        nq6.h0(mud.class, mudVar);
    }

    private mud() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReadTime() {
        this.readTime_ = null;
        this.bitField0_ &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResult() {
        this.result_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTransaction() {
        this.transaction_ = getDefaultInstance().getTransaction();
    }

    public static mud getDefaultInstance() {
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
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeResult(aj ajVar) {
        ajVar.getClass();
        aj ajVar2 = this.result_;
        if (ajVar2 == null || ajVar2 == aj.getDefaultInstance()) {
            this.result_ = ajVar;
        } else {
            this.result_ = aj.newBuilder(this.result_).mergeFrom(ajVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static mud parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (mud) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static mud parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (mud) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<mud> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReadTime(scg scgVar) {
        scgVar.getClass();
        this.readTime_ = scgVar;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResult(aj ajVar) {
        ajVar.getClass();
        this.result_ = ajVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTransaction(ui1 ui1Var) {
        ui1Var.getClass();
        this.transaction_ = ui1Var;
    }

    @Override // defpackage.nud
    public scg getReadTime() {
        scg scgVar = this.readTime_;
        return scgVar == null ? scg.getDefaultInstance() : scgVar;
    }

    @Override // defpackage.nud
    public aj getResult() {
        aj ajVar = this.result_;
        return ajVar == null ? aj.getDefaultInstance() : ajVar;
    }

    @Override // defpackage.nud
    public ui1 getTransaction() {
        return this.transaction_;
    }

    @Override // defpackage.nud
    public boolean hasReadTime() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // defpackage.nud
    public boolean hasResult() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new mud();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002\n\u0003ဉ\u0001", new Object[]{"bitField0_", "result_", "transaction_", "readTime_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<mud> cVar = PARSER;
                if (cVar == null) {
                    synchronized (mud.class) {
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

    public static b newBuilder(mud mudVar) {
        return DEFAULT_INSTANCE.o(mudVar);
    }

    public static mud parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (mud) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static mud parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (mud) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static mud parseFrom(ui1 ui1Var) throws j18 {
        return (mud) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static mud parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (mud) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static mud parseFrom(byte[] bArr) throws j18 {
        return (mud) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static mud parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (mud) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static mud parseFrom(InputStream inputStream) throws IOException {
        return (mud) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static mud parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (mud) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static mud parseFrom(o42 o42Var) throws IOException {
        return (mud) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static mud parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (mud) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
