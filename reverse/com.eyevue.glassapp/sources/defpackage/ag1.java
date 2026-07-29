package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class ag1 extends nq6<ag1, b> implements cg1 {
    private static final ag1 DEFAULT_INSTANCE;
    public static final int DOCUMENT_FIELD_NUMBER = 4;
    public static final int DOCUMENT_METADATA_FIELD_NUMBER = 3;
    public static final int METADATA_FIELD_NUMBER = 1;
    public static final int NAMED_QUERY_FIELD_NUMBER = 2;
    private static volatile y0c<ag1> PARSER;
    private int elementTypeCase_ = 0;
    private Object elementType_;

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

    public static final class b extends nq6.b<ag1, b> implements cg1 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearDocument() {
            e();
            ((ag1) this.b).clearDocument();
            return this;
        }

        public b clearDocumentMetadata() {
            e();
            ((ag1) this.b).clearDocumentMetadata();
            return this;
        }

        public b clearElementType() {
            e();
            ((ag1) this.b).clearElementType();
            return this;
        }

        public b clearMetadata() {
            e();
            ((ag1) this.b).clearMetadata();
            return this;
        }

        public b clearNamedQuery() {
            e();
            ((ag1) this.b).clearNamedQuery();
            return this;
        }

        @Override // defpackage.cg1
        public qa4 getDocument() {
            return ((ag1) this.b).getDocument();
        }

        @Override // defpackage.cg1
        public og1 getDocumentMetadata() {
            return ((ag1) this.b).getDocumentMetadata();
        }

        @Override // defpackage.cg1
        public c getElementTypeCase() {
            return ((ag1) this.b).getElementTypeCase();
        }

        @Override // defpackage.cg1
        public hg1 getMetadata() {
            return ((ag1) this.b).getMetadata();
        }

        @Override // defpackage.cg1
        public jsa getNamedQuery() {
            return ((ag1) this.b).getNamedQuery();
        }

        @Override // defpackage.cg1
        public boolean hasDocument() {
            return ((ag1) this.b).hasDocument();
        }

        @Override // defpackage.cg1
        public boolean hasDocumentMetadata() {
            return ((ag1) this.b).hasDocumentMetadata();
        }

        @Override // defpackage.cg1
        public boolean hasMetadata() {
            return ((ag1) this.b).hasMetadata();
        }

        @Override // defpackage.cg1
        public boolean hasNamedQuery() {
            return ((ag1) this.b).hasNamedQuery();
        }

        public b mergeDocument(qa4 qa4Var) {
            e();
            ((ag1) this.b).mergeDocument(qa4Var);
            return this;
        }

        public b mergeDocumentMetadata(og1 og1Var) {
            e();
            ((ag1) this.b).mergeDocumentMetadata(og1Var);
            return this;
        }

        public b mergeMetadata(hg1 hg1Var) {
            e();
            ((ag1) this.b).mergeMetadata(hg1Var);
            return this;
        }

        public b mergeNamedQuery(jsa jsaVar) {
            e();
            ((ag1) this.b).mergeNamedQuery(jsaVar);
            return this;
        }

        public b setDocument(qa4 qa4Var) {
            e();
            ((ag1) this.b).setDocument(qa4Var);
            return this;
        }

        public b setDocumentMetadata(og1 og1Var) {
            e();
            ((ag1) this.b).setDocumentMetadata(og1Var);
            return this;
        }

        public b setMetadata(hg1 hg1Var) {
            e();
            ((ag1) this.b).setMetadata(hg1Var);
            return this;
        }

        public b setNamedQuery(jsa jsaVar) {
            e();
            ((ag1) this.b).setNamedQuery(jsaVar);
            return this;
        }

        private b() {
            super(ag1.DEFAULT_INSTANCE);
        }

        public b setDocument(qa4.b bVar) {
            e();
            ((ag1) this.b).setDocument(bVar.build());
            return this;
        }

        public b setDocumentMetadata(og1.b bVar) {
            e();
            ((ag1) this.b).setDocumentMetadata(bVar.build());
            return this;
        }

        public b setMetadata(hg1.b bVar) {
            e();
            ((ag1) this.b).setMetadata(bVar.build());
            return this;
        }

        public b setNamedQuery(jsa.b bVar) {
            e();
            ((ag1) this.b).setNamedQuery(bVar.build());
            return this;
        }
    }

    public enum c {
        METADATA(1),
        NAMED_QUERY(2),
        DOCUMENT_METADATA(3),
        DOCUMENT(4),
        ELEMENTTYPE_NOT_SET(0);

        public final int a;

        c(int i) {
            this.a = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return ELEMENTTYPE_NOT_SET;
            }
            if (i == 1) {
                return METADATA;
            }
            if (i == 2) {
                return NAMED_QUERY;
            }
            if (i == 3) {
                return DOCUMENT_METADATA;
            }
            if (i != 4) {
                return null;
            }
            return DOCUMENT;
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
        ag1 ag1Var = new ag1();
        DEFAULT_INSTANCE = ag1Var;
        nq6.h0(ag1.class, ag1Var);
    }

    private ag1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDocument() {
        if (this.elementTypeCase_ == 4) {
            this.elementTypeCase_ = 0;
            this.elementType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDocumentMetadata() {
        if (this.elementTypeCase_ == 3) {
            this.elementTypeCase_ = 0;
            this.elementType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearElementType() {
        this.elementTypeCase_ = 0;
        this.elementType_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMetadata() {
        if (this.elementTypeCase_ == 1) {
            this.elementTypeCase_ = 0;
            this.elementType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNamedQuery() {
        if (this.elementTypeCase_ == 2) {
            this.elementTypeCase_ = 0;
            this.elementType_ = null;
        }
    }

    public static ag1 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDocument(qa4 qa4Var) {
        qa4Var.getClass();
        if (this.elementTypeCase_ != 4 || this.elementType_ == qa4.getDefaultInstance()) {
            this.elementType_ = qa4Var;
        } else {
            this.elementType_ = qa4.newBuilder((qa4) this.elementType_).mergeFrom(qa4Var).buildPartial();
        }
        this.elementTypeCase_ = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDocumentMetadata(og1 og1Var) {
        og1Var.getClass();
        if (this.elementTypeCase_ != 3 || this.elementType_ == og1.getDefaultInstance()) {
            this.elementType_ = og1Var;
        } else {
            this.elementType_ = og1.newBuilder((og1) this.elementType_).mergeFrom(og1Var).buildPartial();
        }
        this.elementTypeCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeMetadata(hg1 hg1Var) {
        hg1Var.getClass();
        if (this.elementTypeCase_ != 1 || this.elementType_ == hg1.getDefaultInstance()) {
            this.elementType_ = hg1Var;
        } else {
            this.elementType_ = hg1.newBuilder((hg1) this.elementType_).mergeFrom(hg1Var).buildPartial();
        }
        this.elementTypeCase_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeNamedQuery(jsa jsaVar) {
        jsaVar.getClass();
        if (this.elementTypeCase_ != 2 || this.elementType_ == jsa.getDefaultInstance()) {
            this.elementType_ = jsaVar;
        } else {
            this.elementType_ = jsa.newBuilder((jsa) this.elementType_).mergeFrom(jsaVar).buildPartial();
        }
        this.elementTypeCase_ = 2;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static ag1 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ag1) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static ag1 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (ag1) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<ag1> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocument(qa4 qa4Var) {
        qa4Var.getClass();
        this.elementType_ = qa4Var;
        this.elementTypeCase_ = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocumentMetadata(og1 og1Var) {
        og1Var.getClass();
        this.elementType_ = og1Var;
        this.elementTypeCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMetadata(hg1 hg1Var) {
        hg1Var.getClass();
        this.elementType_ = hg1Var;
        this.elementTypeCase_ = 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNamedQuery(jsa jsaVar) {
        jsaVar.getClass();
        this.elementType_ = jsaVar;
        this.elementTypeCase_ = 2;
    }

    @Override // defpackage.cg1
    public qa4 getDocument() {
        return this.elementTypeCase_ == 4 ? (qa4) this.elementType_ : qa4.getDefaultInstance();
    }

    @Override // defpackage.cg1
    public og1 getDocumentMetadata() {
        return this.elementTypeCase_ == 3 ? (og1) this.elementType_ : og1.getDefaultInstance();
    }

    @Override // defpackage.cg1
    public c getElementTypeCase() {
        return c.forNumber(this.elementTypeCase_);
    }

    @Override // defpackage.cg1
    public hg1 getMetadata() {
        return this.elementTypeCase_ == 1 ? (hg1) this.elementType_ : hg1.getDefaultInstance();
    }

    @Override // defpackage.cg1
    public jsa getNamedQuery() {
        return this.elementTypeCase_ == 2 ? (jsa) this.elementType_ : jsa.getDefaultInstance();
    }

    @Override // defpackage.cg1
    public boolean hasDocument() {
        return this.elementTypeCase_ == 4;
    }

    @Override // defpackage.cg1
    public boolean hasDocumentMetadata() {
        return this.elementTypeCase_ == 3;
    }

    @Override // defpackage.cg1
    public boolean hasMetadata() {
        return this.elementTypeCase_ == 1;
    }

    @Override // defpackage.cg1
    public boolean hasNamedQuery() {
        return this.elementTypeCase_ == 2;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new ag1();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"elementType_", "elementTypeCase_", hg1.class, jsa.class, og1.class, qa4.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<ag1> cVar = PARSER;
                if (cVar == null) {
                    synchronized (ag1.class) {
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

    public static b newBuilder(ag1 ag1Var) {
        return DEFAULT_INSTANCE.o(ag1Var);
    }

    public static ag1 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ag1) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ag1 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (ag1) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static ag1 parseFrom(ui1 ui1Var) throws j18 {
        return (ag1) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static ag1 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (ag1) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static ag1 parseFrom(byte[] bArr) throws j18 {
        return (ag1) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static ag1 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (ag1) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static ag1 parseFrom(InputStream inputStream) throws IOException {
        return (ag1) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static ag1 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ag1) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ag1 parseFrom(o42 o42Var) throws IOException {
        return (ag1) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static ag1 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (ag1) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
