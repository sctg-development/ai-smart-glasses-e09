package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class apb extends nq6<apb, b> implements jpb {
    private static final apb DEFAULT_INSTANCE;
    public static final int DONE_FIELD_NUMBER = 3;
    public static final int ERROR_FIELD_NUMBER = 4;
    public static final int METADATA_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0c<apb> PARSER = null;
    public static final int RESPONSE_FIELD_NUMBER = 5;
    private int bitField0_;
    private boolean done_;
    private vz metadata_;
    private Object result_;
    private int resultCase_ = 0;
    private String name_ = "";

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

    public static final class b extends nq6.b<apb, b> implements jpb {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearDone() {
            e();
            ((apb) this.b).clearDone();
            return this;
        }

        public b clearError() {
            e();
            ((apb) this.b).clearError();
            return this;
        }

        public b clearMetadata() {
            e();
            ((apb) this.b).clearMetadata();
            return this;
        }

        public b clearName() {
            e();
            ((apb) this.b).clearName();
            return this;
        }

        public b clearResponse() {
            e();
            ((apb) this.b).clearResponse();
            return this;
        }

        public b clearResult() {
            e();
            ((apb) this.b).clearResult();
            return this;
        }

        @Override // defpackage.jpb
        public boolean getDone() {
            return ((apb) this.b).getDone();
        }

        @Override // defpackage.jpb
        public ehf getError() {
            return ((apb) this.b).getError();
        }

        @Override // defpackage.jpb
        public vz getMetadata() {
            return ((apb) this.b).getMetadata();
        }

        @Override // defpackage.jpb
        public String getName() {
            return ((apb) this.b).getName();
        }

        @Override // defpackage.jpb
        public ui1 getNameBytes() {
            return ((apb) this.b).getNameBytes();
        }

        @Override // defpackage.jpb
        public vz getResponse() {
            return ((apb) this.b).getResponse();
        }

        @Override // defpackage.jpb
        public c getResultCase() {
            return ((apb) this.b).getResultCase();
        }

        @Override // defpackage.jpb
        public boolean hasError() {
            return ((apb) this.b).hasError();
        }

        @Override // defpackage.jpb
        public boolean hasMetadata() {
            return ((apb) this.b).hasMetadata();
        }

        @Override // defpackage.jpb
        public boolean hasResponse() {
            return ((apb) this.b).hasResponse();
        }

        public b mergeError(ehf ehfVar) {
            e();
            ((apb) this.b).mergeError(ehfVar);
            return this;
        }

        public b mergeMetadata(vz vzVar) {
            e();
            ((apb) this.b).mergeMetadata(vzVar);
            return this;
        }

        public b mergeResponse(vz vzVar) {
            e();
            ((apb) this.b).mergeResponse(vzVar);
            return this;
        }

        public b setDone(boolean z) {
            e();
            ((apb) this.b).setDone(z);
            return this;
        }

        public b setError(ehf ehfVar) {
            e();
            ((apb) this.b).setError(ehfVar);
            return this;
        }

        public b setMetadata(vz vzVar) {
            e();
            ((apb) this.b).setMetadata(vzVar);
            return this;
        }

        public b setName(String str) {
            e();
            ((apb) this.b).setName(str);
            return this;
        }

        public b setNameBytes(ui1 ui1Var) {
            e();
            ((apb) this.b).setNameBytes(ui1Var);
            return this;
        }

        public b setResponse(vz vzVar) {
            e();
            ((apb) this.b).setResponse(vzVar);
            return this;
        }

        private b() {
            super(apb.DEFAULT_INSTANCE);
        }

        public b setError(ehf.b bVar) {
            e();
            ((apb) this.b).setError(bVar.build());
            return this;
        }

        public b setMetadata(vz.b bVar) {
            e();
            ((apb) this.b).setMetadata(bVar.build());
            return this;
        }

        public b setResponse(vz.b bVar) {
            e();
            ((apb) this.b).setResponse(bVar.build());
            return this;
        }
    }

    public enum c {
        ERROR(4),
        RESPONSE(5),
        RESULT_NOT_SET(0);

        public final int a;

        c(int i) {
            this.a = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return RESULT_NOT_SET;
            }
            if (i == 4) {
                return ERROR;
            }
            if (i != 5) {
                return null;
            }
            return RESPONSE;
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
        apb apbVar = new apb();
        DEFAULT_INSTANCE = apbVar;
        nq6.h0(apb.class, apbVar);
    }

    private apb() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDone() {
        this.done_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearError() {
        if (this.resultCase_ == 4) {
            this.resultCase_ = 0;
            this.result_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMetadata() {
        this.metadata_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResponse() {
        if (this.resultCase_ == 5) {
            this.resultCase_ = 0;
            this.result_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResult() {
        this.resultCase_ = 0;
        this.result_ = null;
    }

    public static apb getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeError(ehf ehfVar) {
        ehfVar.getClass();
        if (this.resultCase_ != 4 || this.result_ == ehf.getDefaultInstance()) {
            this.result_ = ehfVar;
        } else {
            this.result_ = ehf.newBuilder((ehf) this.result_).mergeFrom(ehfVar).buildPartial();
        }
        this.resultCase_ = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeMetadata(vz vzVar) {
        vzVar.getClass();
        vz vzVar2 = this.metadata_;
        if (vzVar2 == null || vzVar2 == vz.getDefaultInstance()) {
            this.metadata_ = vzVar;
        } else {
            this.metadata_ = vz.newBuilder(this.metadata_).mergeFrom(vzVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeResponse(vz vzVar) {
        vzVar.getClass();
        if (this.resultCase_ != 5 || this.result_ == vz.getDefaultInstance()) {
            this.result_ = vzVar;
        } else {
            this.result_ = vz.newBuilder((vz) this.result_).mergeFrom(vzVar).buildPartial();
        }
        this.resultCase_ = 5;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static apb parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (apb) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static apb parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (apb) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<apb> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDone(boolean z) {
        this.done_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setError(ehf ehfVar) {
        ehfVar.getClass();
        this.result_ = ehfVar;
        this.resultCase_ = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMetadata(vz vzVar) {
        vzVar.getClass();
        this.metadata_ = vzVar;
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
    public void setResponse(vz vzVar) {
        vzVar.getClass();
        this.result_ = vzVar;
        this.resultCase_ = 5;
    }

    @Override // defpackage.jpb
    public boolean getDone() {
        return this.done_;
    }

    @Override // defpackage.jpb
    public ehf getError() {
        return this.resultCase_ == 4 ? (ehf) this.result_ : ehf.getDefaultInstance();
    }

    @Override // defpackage.jpb
    public vz getMetadata() {
        vz vzVar = this.metadata_;
        return vzVar == null ? vz.getDefaultInstance() : vzVar;
    }

    @Override // defpackage.jpb
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.jpb
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.jpb
    public vz getResponse() {
        return this.resultCase_ == 5 ? (vz) this.result_ : vz.getDefaultInstance();
    }

    @Override // defpackage.jpb
    public c getResultCase() {
        return c.forNumber(this.resultCase_);
    }

    @Override // defpackage.jpb
    public boolean hasError() {
        return this.resultCase_ == 4;
    }

    @Override // defpackage.jpb
    public boolean hasMetadata() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.jpb
    public boolean hasResponse() {
        return this.resultCase_ == 5;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new apb();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000\u0003\u0007\u0004<\u0000\u0005<\u0000", new Object[]{"result_", "resultCase_", "bitField0_", "name_", "metadata_", "done_", ehf.class, vz.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<apb> cVar = PARSER;
                if (cVar == null) {
                    synchronized (apb.class) {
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

    public static b newBuilder(apb apbVar) {
        return DEFAULT_INSTANCE.o(apbVar);
    }

    public static apb parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (apb) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static apb parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (apb) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static apb parseFrom(ui1 ui1Var) throws j18 {
        return (apb) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static apb parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (apb) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static apb parseFrom(byte[] bArr) throws j18 {
        return (apb) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static apb parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (apb) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static apb parseFrom(InputStream inputStream) throws IOException {
        return (apb) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static apb parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (apb) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static apb parseFrom(o42 o42Var) throws IOException {
        return (apb) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static apb parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (apb) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
