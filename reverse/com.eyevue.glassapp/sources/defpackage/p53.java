package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class p53 extends nq6<p53, b> implements q53 {
    public static final int COLLECTION_ID_FIELD_NUMBER = 2;
    private static final p53 DEFAULT_INSTANCE;
    public static final int DOCUMENT_FIELD_NUMBER = 4;
    public static final int DOCUMENT_ID_FIELD_NUMBER = 3;
    public static final int MASK_FIELD_NUMBER = 5;
    public static final int PARENT_FIELD_NUMBER = 1;
    private static volatile y0c<p53> PARSER;
    private int bitField0_;
    private qa4 document_;
    private gb4 mask_;
    private String parent_ = "";
    private String collectionId_ = "";
    private String documentId_ = "";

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

    public static final class b extends nq6.b<p53, b> implements q53 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearCollectionId() {
            e();
            ((p53) this.b).clearCollectionId();
            return this;
        }

        public b clearDocument() {
            e();
            ((p53) this.b).clearDocument();
            return this;
        }

        public b clearDocumentId() {
            e();
            ((p53) this.b).clearDocumentId();
            return this;
        }

        public b clearMask() {
            e();
            ((p53) this.b).clearMask();
            return this;
        }

        public b clearParent() {
            e();
            ((p53) this.b).clearParent();
            return this;
        }

        @Override // defpackage.q53
        public String getCollectionId() {
            return ((p53) this.b).getCollectionId();
        }

        @Override // defpackage.q53
        public ui1 getCollectionIdBytes() {
            return ((p53) this.b).getCollectionIdBytes();
        }

        @Override // defpackage.q53
        public qa4 getDocument() {
            return ((p53) this.b).getDocument();
        }

        @Override // defpackage.q53
        public String getDocumentId() {
            return ((p53) this.b).getDocumentId();
        }

        @Override // defpackage.q53
        public ui1 getDocumentIdBytes() {
            return ((p53) this.b).getDocumentIdBytes();
        }

        @Override // defpackage.q53
        public gb4 getMask() {
            return ((p53) this.b).getMask();
        }

        @Override // defpackage.q53
        public String getParent() {
            return ((p53) this.b).getParent();
        }

        @Override // defpackage.q53
        public ui1 getParentBytes() {
            return ((p53) this.b).getParentBytes();
        }

        @Override // defpackage.q53
        public boolean hasDocument() {
            return ((p53) this.b).hasDocument();
        }

        @Override // defpackage.q53
        public boolean hasMask() {
            return ((p53) this.b).hasMask();
        }

        public b mergeDocument(qa4 qa4Var) {
            e();
            ((p53) this.b).mergeDocument(qa4Var);
            return this;
        }

        public b mergeMask(gb4 gb4Var) {
            e();
            ((p53) this.b).mergeMask(gb4Var);
            return this;
        }

        public b setCollectionId(String str) {
            e();
            ((p53) this.b).setCollectionId(str);
            return this;
        }

        public b setCollectionIdBytes(ui1 ui1Var) {
            e();
            ((p53) this.b).setCollectionIdBytes(ui1Var);
            return this;
        }

        public b setDocument(qa4 qa4Var) {
            e();
            ((p53) this.b).setDocument(qa4Var);
            return this;
        }

        public b setDocumentId(String str) {
            e();
            ((p53) this.b).setDocumentId(str);
            return this;
        }

        public b setDocumentIdBytes(ui1 ui1Var) {
            e();
            ((p53) this.b).setDocumentIdBytes(ui1Var);
            return this;
        }

        public b setMask(gb4 gb4Var) {
            e();
            ((p53) this.b).setMask(gb4Var);
            return this;
        }

        public b setParent(String str) {
            e();
            ((p53) this.b).setParent(str);
            return this;
        }

        public b setParentBytes(ui1 ui1Var) {
            e();
            ((p53) this.b).setParentBytes(ui1Var);
            return this;
        }

        private b() {
            super(p53.DEFAULT_INSTANCE);
        }

        public b setDocument(qa4.b bVar) {
            e();
            ((p53) this.b).setDocument(bVar.build());
            return this;
        }

        public b setMask(gb4.b bVar) {
            e();
            ((p53) this.b).setMask(bVar.build());
            return this;
        }
    }

    static {
        p53 p53Var = new p53();
        DEFAULT_INSTANCE = p53Var;
        nq6.h0(p53.class, p53Var);
    }

    private p53() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCollectionId() {
        this.collectionId_ = getDefaultInstance().getCollectionId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDocument() {
        this.document_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDocumentId() {
        this.documentId_ = getDefaultInstance().getDocumentId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMask() {
        this.mask_ = null;
        this.bitField0_ &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearParent() {
        this.parent_ = getDefaultInstance().getParent();
    }

    public static p53 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDocument(qa4 qa4Var) {
        qa4Var.getClass();
        qa4 qa4Var2 = this.document_;
        if (qa4Var2 == null || qa4Var2 == qa4.getDefaultInstance()) {
            this.document_ = qa4Var;
        } else {
            this.document_ = qa4.newBuilder(this.document_).mergeFrom(qa4Var).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeMask(gb4 gb4Var) {
        gb4Var.getClass();
        gb4 gb4Var2 = this.mask_;
        if (gb4Var2 == null || gb4Var2 == gb4.getDefaultInstance()) {
            this.mask_ = gb4Var;
        } else {
            this.mask_ = gb4.newBuilder(this.mask_).mergeFrom(gb4Var).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static p53 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (p53) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static p53 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (p53) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<p53> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCollectionId(String str) {
        str.getClass();
        this.collectionId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCollectionIdBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.collectionId_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocument(qa4 qa4Var) {
        qa4Var.getClass();
        this.document_ = qa4Var;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocumentId(String str) {
        str.getClass();
        this.documentId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocumentIdBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.documentId_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMask(gb4 gb4Var) {
        gb4Var.getClass();
        this.mask_ = gb4Var;
        this.bitField0_ |= 2;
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

    @Override // defpackage.q53
    public String getCollectionId() {
        return this.collectionId_;
    }

    @Override // defpackage.q53
    public ui1 getCollectionIdBytes() {
        return ui1.copyFromUtf8(this.collectionId_);
    }

    @Override // defpackage.q53
    public qa4 getDocument() {
        qa4 qa4Var = this.document_;
        return qa4Var == null ? qa4.getDefaultInstance() : qa4Var;
    }

    @Override // defpackage.q53
    public String getDocumentId() {
        return this.documentId_;
    }

    @Override // defpackage.q53
    public ui1 getDocumentIdBytes() {
        return ui1.copyFromUtf8(this.documentId_);
    }

    @Override // defpackage.q53
    public gb4 getMask() {
        gb4 gb4Var = this.mask_;
        return gb4Var == null ? gb4.getDefaultInstance() : gb4Var;
    }

    @Override // defpackage.q53
    public String getParent() {
        return this.parent_;
    }

    @Override // defpackage.q53
    public ui1 getParentBytes() {
        return ui1.copyFromUtf8(this.parent_);
    }

    @Override // defpackage.q53
    public boolean hasDocument() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.q53
    public boolean hasMask() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new p53();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004ဉ\u0000\u0005ဉ\u0001", new Object[]{"bitField0_", "parent_", "collectionId_", "documentId_", "document_", "mask_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<p53> cVar = PARSER;
                if (cVar == null) {
                    synchronized (p53.class) {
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

    public static b newBuilder(p53 p53Var) {
        return DEFAULT_INSTANCE.o(p53Var);
    }

    public static p53 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (p53) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static p53 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (p53) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static p53 parseFrom(ui1 ui1Var) throws j18 {
        return (p53) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static p53 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (p53) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static p53 parseFrom(byte[] bArr) throws j18 {
        return (p53) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static p53 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (p53) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static p53 parseFrom(InputStream inputStream) throws IOException {
        return (p53) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static p53 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (p53) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static p53 parseFrom(o42 o42Var) throws IOException {
        return (p53) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static p53 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (p53) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
