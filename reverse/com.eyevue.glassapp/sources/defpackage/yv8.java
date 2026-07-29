package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class yv8 extends nq6<yv8, b> implements zv8 {
    private static final yv8 DEFAULT_INSTANCE;
    public static final int DOCUMENTS_FIELD_NUMBER = 1;
    public static final int NEXT_PAGE_TOKEN_FIELD_NUMBER = 2;
    private static volatile y0c<yv8> PARSER;
    private cx7.k<qa4> documents_ = nq6.x();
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

    public static final class b extends nq6.b<yv8, b> implements zv8 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllDocuments(Iterable<? extends qa4> iterable) {
            e();
            ((yv8) this.b).addAllDocuments(iterable);
            return this;
        }

        public b addDocuments(qa4 qa4Var) {
            e();
            ((yv8) this.b).addDocuments(qa4Var);
            return this;
        }

        public b clearDocuments() {
            e();
            ((yv8) this.b).clearDocuments();
            return this;
        }

        public b clearNextPageToken() {
            e();
            ((yv8) this.b).clearNextPageToken();
            return this;
        }

        @Override // defpackage.zv8
        public qa4 getDocuments(int i) {
            return ((yv8) this.b).getDocuments(i);
        }

        @Override // defpackage.zv8
        public int getDocumentsCount() {
            return ((yv8) this.b).getDocumentsCount();
        }

        @Override // defpackage.zv8
        public List<qa4> getDocumentsList() {
            return Collections.unmodifiableList(((yv8) this.b).getDocumentsList());
        }

        @Override // defpackage.zv8
        public String getNextPageToken() {
            return ((yv8) this.b).getNextPageToken();
        }

        @Override // defpackage.zv8
        public ui1 getNextPageTokenBytes() {
            return ((yv8) this.b).getNextPageTokenBytes();
        }

        public b removeDocuments(int i) {
            e();
            ((yv8) this.b).removeDocuments(i);
            return this;
        }

        public b setDocuments(int i, qa4 qa4Var) {
            e();
            ((yv8) this.b).setDocuments(i, qa4Var);
            return this;
        }

        public b setNextPageToken(String str) {
            e();
            ((yv8) this.b).setNextPageToken(str);
            return this;
        }

        public b setNextPageTokenBytes(ui1 ui1Var) {
            e();
            ((yv8) this.b).setNextPageTokenBytes(ui1Var);
            return this;
        }

        private b() {
            super(yv8.DEFAULT_INSTANCE);
        }

        public b addDocuments(int i, qa4 qa4Var) {
            e();
            ((yv8) this.b).addDocuments(i, qa4Var);
            return this;
        }

        public b setDocuments(int i, qa4.b bVar) {
            e();
            ((yv8) this.b).setDocuments(i, bVar.build());
            return this;
        }

        public b addDocuments(qa4.b bVar) {
            e();
            ((yv8) this.b).addDocuments(bVar.build());
            return this;
        }

        public b addDocuments(int i, qa4.b bVar) {
            e();
            ((yv8) this.b).addDocuments(i, bVar.build());
            return this;
        }
    }

    static {
        yv8 yv8Var = new yv8();
        DEFAULT_INSTANCE = yv8Var;
        nq6.h0(yv8.class, yv8Var);
    }

    private yv8() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllDocuments(Iterable<? extends qa4> iterable) {
        ensureDocumentsIsMutable();
        e3.b(iterable, this.documents_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDocuments(qa4 qa4Var) {
        qa4Var.getClass();
        ensureDocumentsIsMutable();
        this.documents_.add(qa4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDocuments() {
        this.documents_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNextPageToken() {
        this.nextPageToken_ = getDefaultInstance().getNextPageToken();
    }

    private void ensureDocumentsIsMutable() {
        cx7.k<qa4> kVar = this.documents_;
        if (kVar.isModifiable()) {
            return;
        }
        this.documents_ = nq6.P(kVar);
    }

    public static yv8 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static yv8 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (yv8) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static yv8 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (yv8) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<yv8> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeDocuments(int i) {
        ensureDocumentsIsMutable();
        this.documents_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocuments(int i, qa4 qa4Var) {
        qa4Var.getClass();
        ensureDocumentsIsMutable();
        this.documents_.set(i, qa4Var);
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

    @Override // defpackage.zv8
    public qa4 getDocuments(int i) {
        return this.documents_.get(i);
    }

    @Override // defpackage.zv8
    public int getDocumentsCount() {
        return this.documents_.size();
    }

    @Override // defpackage.zv8
    public List<qa4> getDocumentsList() {
        return this.documents_;
    }

    public ib4 getDocumentsOrBuilder(int i) {
        return this.documents_.get(i);
    }

    public List<? extends ib4> getDocumentsOrBuilderList() {
        return this.documents_;
    }

    @Override // defpackage.zv8
    public String getNextPageToken() {
        return this.nextPageToken_;
    }

    @Override // defpackage.zv8
    public ui1 getNextPageTokenBytes() {
        return ui1.copyFromUtf8(this.nextPageToken_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new yv8();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002Ȉ", new Object[]{"documents_", qa4.class, "nextPageToken_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<yv8> cVar = PARSER;
                if (cVar == null) {
                    synchronized (yv8.class) {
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

    public static b newBuilder(yv8 yv8Var) {
        return DEFAULT_INSTANCE.o(yv8Var);
    }

    public static yv8 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (yv8) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static yv8 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (yv8) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static yv8 parseFrom(ui1 ui1Var) throws j18 {
        return (yv8) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addDocuments(int i, qa4 qa4Var) {
        qa4Var.getClass();
        ensureDocumentsIsMutable();
        this.documents_.add(i, qa4Var);
    }

    public static yv8 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (yv8) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static yv8 parseFrom(byte[] bArr) throws j18 {
        return (yv8) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static yv8 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (yv8) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static yv8 parseFrom(InputStream inputStream) throws IOException {
        return (yv8) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static yv8 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (yv8) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static yv8 parseFrom(o42 o42Var) throws IOException {
        return (yv8) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static yv8 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (yv8) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
