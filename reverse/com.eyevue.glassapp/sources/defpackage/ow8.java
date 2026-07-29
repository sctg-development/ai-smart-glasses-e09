package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class ow8 extends nq6<ow8, b> implements pw8 {
    private static final ow8 DEFAULT_INSTANCE;
    public static final int NEXT_PAGE_TOKEN_FIELD_NUMBER = 2;
    public static final int OPERATIONS_FIELD_NUMBER = 1;
    private static volatile y0c<ow8> PARSER;
    private cx7.k<apb> operations_ = nq6.x();
    private String nextPageToken_ = "";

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

    public static final class b extends nq6.b<ow8, b> implements pw8 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllOperations(Iterable<? extends apb> iterable) {
            e();
            ((ow8) this.b).addAllOperations(iterable);
            return this;
        }

        public b addOperations(apb apbVar) {
            e();
            ((ow8) this.b).addOperations(apbVar);
            return this;
        }

        public b clearNextPageToken() {
            e();
            ((ow8) this.b).clearNextPageToken();
            return this;
        }

        public b clearOperations() {
            e();
            ((ow8) this.b).clearOperations();
            return this;
        }

        @Override // defpackage.pw8
        public String getNextPageToken() {
            return ((ow8) this.b).getNextPageToken();
        }

        @Override // defpackage.pw8
        public ui1 getNextPageTokenBytes() {
            return ((ow8) this.b).getNextPageTokenBytes();
        }

        @Override // defpackage.pw8
        public apb getOperations(int i) {
            return ((ow8) this.b).getOperations(i);
        }

        @Override // defpackage.pw8
        public int getOperationsCount() {
            return ((ow8) this.b).getOperationsCount();
        }

        @Override // defpackage.pw8
        public List<apb> getOperationsList() {
            return Collections.unmodifiableList(((ow8) this.b).getOperationsList());
        }

        public b removeOperations(int i) {
            e();
            ((ow8) this.b).removeOperations(i);
            return this;
        }

        public b setNextPageToken(String str) {
            e();
            ((ow8) this.b).setNextPageToken(str);
            return this;
        }

        public b setNextPageTokenBytes(ui1 ui1Var) {
            e();
            ((ow8) this.b).setNextPageTokenBytes(ui1Var);
            return this;
        }

        public b setOperations(int i, apb apbVar) {
            e();
            ((ow8) this.b).setOperations(i, apbVar);
            return this;
        }

        private b() {
            super(ow8.DEFAULT_INSTANCE);
        }

        public b addOperations(int i, apb apbVar) {
            e();
            ((ow8) this.b).addOperations(i, apbVar);
            return this;
        }

        public b setOperations(int i, apb.b bVar) {
            e();
            ((ow8) this.b).setOperations(i, bVar.build());
            return this;
        }

        public b addOperations(apb.b bVar) {
            e();
            ((ow8) this.b).addOperations(bVar.build());
            return this;
        }

        public b addOperations(int i, apb.b bVar) {
            e();
            ((ow8) this.b).addOperations(i, bVar.build());
            return this;
        }
    }

    static {
        ow8 ow8Var = new ow8();
        DEFAULT_INSTANCE = ow8Var;
        nq6.h0(ow8.class, ow8Var);
    }

    private ow8() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllOperations(Iterable<? extends apb> iterable) {
        ensureOperationsIsMutable();
        e3.b(iterable, this.operations_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOperations(apb apbVar) {
        apbVar.getClass();
        ensureOperationsIsMutable();
        this.operations_.add(apbVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNextPageToken() {
        this.nextPageToken_ = getDefaultInstance().getNextPageToken();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOperations() {
        this.operations_ = nq6.x();
    }

    private void ensureOperationsIsMutable() {
        cx7.k<apb> kVar = this.operations_;
        if (kVar.isModifiable()) {
            return;
        }
        this.operations_ = nq6.P(kVar);
    }

    public static ow8 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static ow8 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ow8) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static ow8 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (ow8) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<ow8> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeOperations(int i) {
        ensureOperationsIsMutable();
        this.operations_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNextPageToken(String str) {
        str.getClass();
        this.nextPageToken_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNextPageTokenBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.nextPageToken_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOperations(int i, apb apbVar) {
        apbVar.getClass();
        ensureOperationsIsMutable();
        this.operations_.set(i, apbVar);
    }

    @Override // defpackage.pw8
    public String getNextPageToken() {
        return this.nextPageToken_;
    }

    @Override // defpackage.pw8
    public ui1 getNextPageTokenBytes() {
        return ui1.copyFromUtf8(this.nextPageToken_);
    }

    @Override // defpackage.pw8
    public apb getOperations(int i) {
        return this.operations_.get(i);
    }

    @Override // defpackage.pw8
    public int getOperationsCount() {
        return this.operations_.size();
    }

    @Override // defpackage.pw8
    public List<apb> getOperationsList() {
        return this.operations_;
    }

    public jpb getOperationsOrBuilder(int i) {
        return this.operations_.get(i);
    }

    public List<? extends jpb> getOperationsOrBuilderList() {
        return this.operations_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new ow8();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002Ȉ", new Object[]{"operations_", apb.class, "nextPageToken_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<ow8> cVar = PARSER;
                if (cVar == null) {
                    synchronized (ow8.class) {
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

    public static b newBuilder(ow8 ow8Var) {
        return DEFAULT_INSTANCE.o(ow8Var);
    }

    public static ow8 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ow8) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ow8 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (ow8) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static ow8 parseFrom(ui1 ui1Var) throws j18 {
        return (ow8) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOperations(int i, apb apbVar) {
        apbVar.getClass();
        ensureOperationsIsMutable();
        this.operations_.add(i, apbVar);
    }

    public static ow8 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (ow8) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static ow8 parseFrom(byte[] bArr) throws j18 {
        return (ow8) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static ow8 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (ow8) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static ow8 parseFrom(InputStream inputStream) throws IOException {
        return (ow8) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static ow8 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ow8) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ow8 parseFrom(o42 o42Var) throws IOException {
        return (ow8) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static ow8 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (ow8) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
