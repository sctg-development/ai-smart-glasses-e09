package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class ehf extends nq6<ehf, b> implements khf {
    public static final int CODE_FIELD_NUMBER = 1;
    private static final ehf DEFAULT_INSTANCE;
    public static final int DETAILS_FIELD_NUMBER = 3;
    public static final int MESSAGE_FIELD_NUMBER = 2;
    private static volatile y0c<ehf> PARSER;
    private int code_;
    private String message_ = "";
    private cx7.k<vz> details_ = nq6.x();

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

    public static final class b extends nq6.b<ehf, b> implements khf {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllDetails(Iterable<? extends vz> iterable) {
            e();
            ((ehf) this.b).addAllDetails(iterable);
            return this;
        }

        public b addDetails(vz vzVar) {
            e();
            ((ehf) this.b).addDetails(vzVar);
            return this;
        }

        public b clearCode() {
            e();
            ((ehf) this.b).clearCode();
            return this;
        }

        public b clearDetails() {
            e();
            ((ehf) this.b).clearDetails();
            return this;
        }

        public b clearMessage() {
            e();
            ((ehf) this.b).clearMessage();
            return this;
        }

        @Override // defpackage.khf
        public int getCode() {
            return ((ehf) this.b).getCode();
        }

        @Override // defpackage.khf
        public vz getDetails(int i) {
            return ((ehf) this.b).getDetails(i);
        }

        @Override // defpackage.khf
        public int getDetailsCount() {
            return ((ehf) this.b).getDetailsCount();
        }

        @Override // defpackage.khf
        public List<vz> getDetailsList() {
            return Collections.unmodifiableList(((ehf) this.b).getDetailsList());
        }

        @Override // defpackage.khf
        public String getMessage() {
            return ((ehf) this.b).getMessage();
        }

        @Override // defpackage.khf
        public ui1 getMessageBytes() {
            return ((ehf) this.b).getMessageBytes();
        }

        public b removeDetails(int i) {
            e();
            ((ehf) this.b).removeDetails(i);
            return this;
        }

        public b setCode(int i) {
            e();
            ((ehf) this.b).setCode(i);
            return this;
        }

        public b setDetails(int i, vz vzVar) {
            e();
            ((ehf) this.b).setDetails(i, vzVar);
            return this;
        }

        public b setMessage(String str) {
            e();
            ((ehf) this.b).setMessage(str);
            return this;
        }

        public b setMessageBytes(ui1 ui1Var) {
            e();
            ((ehf) this.b).setMessageBytes(ui1Var);
            return this;
        }

        private b() {
            super(ehf.DEFAULT_INSTANCE);
        }

        public b addDetails(int i, vz vzVar) {
            e();
            ((ehf) this.b).addDetails(i, vzVar);
            return this;
        }

        public b setDetails(int i, vz.b bVar) {
            e();
            ((ehf) this.b).setDetails(i, bVar.build());
            return this;
        }

        public b addDetails(vz.b bVar) {
            e();
            ((ehf) this.b).addDetails(bVar.build());
            return this;
        }

        public b addDetails(int i, vz.b bVar) {
            e();
            ((ehf) this.b).addDetails(i, bVar.build());
            return this;
        }
    }

    static {
        ehf ehfVar = new ehf();
        DEFAULT_INSTANCE = ehfVar;
        nq6.h0(ehf.class, ehfVar);
    }

    private ehf() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllDetails(Iterable<? extends vz> iterable) {
        ensureDetailsIsMutable();
        e3.b(iterable, this.details_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDetails(vz vzVar) {
        vzVar.getClass();
        ensureDetailsIsMutable();
        this.details_.add(vzVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCode() {
        this.code_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDetails() {
        this.details_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMessage() {
        this.message_ = getDefaultInstance().getMessage();
    }

    private void ensureDetailsIsMutable() {
        cx7.k<vz> kVar = this.details_;
        if (kVar.isModifiable()) {
            return;
        }
        this.details_ = nq6.P(kVar);
    }

    public static ehf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static ehf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ehf) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static ehf parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (ehf) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<ehf> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeDetails(int i) {
        ensureDetailsIsMutable();
        this.details_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCode(int i) {
        this.code_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDetails(int i, vz vzVar) {
        vzVar.getClass();
        ensureDetailsIsMutable();
        this.details_.set(i, vzVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMessage(String str) {
        str.getClass();
        this.message_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMessageBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.message_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.khf
    public int getCode() {
        return this.code_;
    }

    @Override // defpackage.khf
    public vz getDetails(int i) {
        return this.details_.get(i);
    }

    @Override // defpackage.khf
    public int getDetailsCount() {
        return this.details_.size();
    }

    @Override // defpackage.khf
    public List<vz> getDetailsList() {
        return this.details_;
    }

    public xz getDetailsOrBuilder(int i) {
        return this.details_.get(i);
    }

    public List<? extends xz> getDetailsOrBuilderList() {
        return this.details_;
    }

    @Override // defpackage.khf
    public String getMessage() {
        return this.message_;
    }

    @Override // defpackage.khf
    public ui1 getMessageBytes() {
        return ui1.copyFromUtf8(this.message_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new ehf();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u0004\u0002Ȉ\u0003\u001b", new Object[]{"code_", "message_", "details_", vz.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<ehf> cVar = PARSER;
                if (cVar == null) {
                    synchronized (ehf.class) {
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

    public static b newBuilder(ehf ehfVar) {
        return DEFAULT_INSTANCE.o(ehfVar);
    }

    public static ehf parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ehf) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ehf parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (ehf) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static ehf parseFrom(ui1 ui1Var) throws j18 {
        return (ehf) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDetails(int i, vz vzVar) {
        vzVar.getClass();
        ensureDetailsIsMutable();
        this.details_.add(i, vzVar);
    }

    public static ehf parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (ehf) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static ehf parseFrom(byte[] bArr) throws j18 {
        return (ehf) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static ehf parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (ehf) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static ehf parseFrom(InputStream inputStream) throws IOException {
        return (ehf) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static ehf parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ehf) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ehf parseFrom(o42 o42Var) throws IOException {
        return (ehf) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static ehf parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (ehf) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
