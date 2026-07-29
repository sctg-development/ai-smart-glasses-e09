package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class nxf extends nq6<nxf, b> implements fyf {
    private static final nxf DEFAULT_INSTANCE;
    public static final int DOCUMENTS_FIELD_NUMBER = 3;
    public static final int EXPECTED_COUNT_FIELD_NUMBER = 12;
    public static final int ONCE_FIELD_NUMBER = 6;
    private static volatile y0c<nxf> PARSER = null;
    public static final int QUERY_FIELD_NUMBER = 2;
    public static final int READ_TIME_FIELD_NUMBER = 11;
    public static final int RESUME_TOKEN_FIELD_NUMBER = 4;
    public static final int TARGET_ID_FIELD_NUMBER = 5;
    private int bitField0_;
    private at7 expectedCount_;
    private boolean once_;
    private Object resumeType_;
    private int targetId_;
    private Object targetType_;
    private int targetTypeCase_ = 0;
    private int resumeTypeCase_ = 0;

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

    public static final class b extends nq6.b<nxf, b> implements fyf {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearDocuments() {
            e();
            ((nxf) this.b).clearDocuments();
            return this;
        }

        public b clearExpectedCount() {
            e();
            ((nxf) this.b).clearExpectedCount();
            return this;
        }

        public b clearOnce() {
            e();
            ((nxf) this.b).clearOnce();
            return this;
        }

        public b clearQuery() {
            e();
            ((nxf) this.b).clearQuery();
            return this;
        }

        public b clearReadTime() {
            e();
            ((nxf) this.b).clearReadTime();
            return this;
        }

        public b clearResumeToken() {
            e();
            ((nxf) this.b).clearResumeToken();
            return this;
        }

        public b clearResumeType() {
            e();
            ((nxf) this.b).clearResumeType();
            return this;
        }

        public b clearTargetId() {
            e();
            ((nxf) this.b).clearTargetId();
            return this;
        }

        public b clearTargetType() {
            e();
            ((nxf) this.b).clearTargetType();
            return this;
        }

        @Override // defpackage.fyf
        public c getDocuments() {
            return ((nxf) this.b).getDocuments();
        }

        @Override // defpackage.fyf
        public at7 getExpectedCount() {
            return ((nxf) this.b).getExpectedCount();
        }

        @Override // defpackage.fyf
        public boolean getOnce() {
            return ((nxf) this.b).getOnce();
        }

        @Override // defpackage.fyf
        public e getQuery() {
            return ((nxf) this.b).getQuery();
        }

        @Override // defpackage.fyf
        public scg getReadTime() {
            return ((nxf) this.b).getReadTime();
        }

        @Override // defpackage.fyf
        public ui1 getResumeToken() {
            return ((nxf) this.b).getResumeToken();
        }

        @Override // defpackage.fyf
        public g getResumeTypeCase() {
            return ((nxf) this.b).getResumeTypeCase();
        }

        @Override // defpackage.fyf
        public int getTargetId() {
            return ((nxf) this.b).getTargetId();
        }

        @Override // defpackage.fyf
        public h getTargetTypeCase() {
            return ((nxf) this.b).getTargetTypeCase();
        }

        @Override // defpackage.fyf
        public boolean hasDocuments() {
            return ((nxf) this.b).hasDocuments();
        }

        @Override // defpackage.fyf
        public boolean hasExpectedCount() {
            return ((nxf) this.b).hasExpectedCount();
        }

        @Override // defpackage.fyf
        public boolean hasQuery() {
            return ((nxf) this.b).hasQuery();
        }

        @Override // defpackage.fyf
        public boolean hasReadTime() {
            return ((nxf) this.b).hasReadTime();
        }

        @Override // defpackage.fyf
        public boolean hasResumeToken() {
            return ((nxf) this.b).hasResumeToken();
        }

        public b mergeDocuments(c cVar) {
            e();
            ((nxf) this.b).mergeDocuments(cVar);
            return this;
        }

        public b mergeExpectedCount(at7 at7Var) {
            e();
            ((nxf) this.b).mergeExpectedCount(at7Var);
            return this;
        }

        public b mergeQuery(e eVar) {
            e();
            ((nxf) this.b).mergeQuery(eVar);
            return this;
        }

        public b mergeReadTime(scg scgVar) {
            e();
            ((nxf) this.b).mergeReadTime(scgVar);
            return this;
        }

        public b setDocuments(c cVar) {
            e();
            ((nxf) this.b).setDocuments(cVar);
            return this;
        }

        public b setExpectedCount(at7 at7Var) {
            e();
            ((nxf) this.b).setExpectedCount(at7Var);
            return this;
        }

        public b setOnce(boolean z) {
            e();
            ((nxf) this.b).setOnce(z);
            return this;
        }

        public b setQuery(e eVar) {
            e();
            ((nxf) this.b).setQuery(eVar);
            return this;
        }

        public b setReadTime(scg scgVar) {
            e();
            ((nxf) this.b).setReadTime(scgVar);
            return this;
        }

        public b setResumeToken(ui1 ui1Var) {
            e();
            ((nxf) this.b).setResumeToken(ui1Var);
            return this;
        }

        public b setTargetId(int i) {
            e();
            ((nxf) this.b).setTargetId(i);
            return this;
        }

        private b() {
            super(nxf.DEFAULT_INSTANCE);
        }

        public b setDocuments(c.a aVar) {
            e();
            ((nxf) this.b).setDocuments(aVar.build());
            return this;
        }

        public b setExpectedCount(at7.b bVar) {
            e();
            ((nxf) this.b).setExpectedCount(bVar.build());
            return this;
        }

        public b setQuery(e.a aVar) {
            e();
            ((nxf) this.b).setQuery(aVar.build());
            return this;
        }

        public b setReadTime(scg.b bVar) {
            e();
            ((nxf) this.b).setReadTime(bVar.build());
            return this;
        }
    }

    public static final class c extends nq6<c, a> implements d {
        private static final c DEFAULT_INSTANCE;
        public static final int DOCUMENTS_FIELD_NUMBER = 2;
        private static volatile y0c<c> PARSER;
        private cx7.k<String> documents_ = nq6.x();

        public static final class a extends nq6.b<c, a> implements d {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllDocuments(Iterable<String> iterable) {
                e();
                ((c) this.b).addAllDocuments(iterable);
                return this;
            }

            public a addDocuments(String str) {
                e();
                ((c) this.b).addDocuments(str);
                return this;
            }

            public a addDocumentsBytes(ui1 ui1Var) {
                e();
                ((c) this.b).addDocumentsBytes(ui1Var);
                return this;
            }

            public a clearDocuments() {
                e();
                ((c) this.b).clearDocuments();
                return this;
            }

            @Override // nxf.d
            public String getDocuments(int i) {
                return ((c) this.b).getDocuments(i);
            }

            @Override // nxf.d
            public ui1 getDocumentsBytes(int i) {
                return ((c) this.b).getDocumentsBytes(i);
            }

            @Override // nxf.d
            public int getDocumentsCount() {
                return ((c) this.b).getDocumentsCount();
            }

            @Override // nxf.d
            public List<String> getDocumentsList() {
                return Collections.unmodifiableList(((c) this.b).getDocumentsList());
            }

            public a setDocuments(int i, String str) {
                e();
                ((c) this.b).setDocuments(i, str);
                return this;
            }

            private a() {
                super(c.DEFAULT_INSTANCE);
            }
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            nq6.h0(c.class, cVar);
        }

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllDocuments(Iterable<String> iterable) {
            ensureDocumentsIsMutable();
            e3.b(iterable, this.documents_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addDocuments(String str) {
            str.getClass();
            ensureDocumentsIsMutable();
            this.documents_.add(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addDocumentsBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            ensureDocumentsIsMutable();
            this.documents_.add(ui1Var.toStringUtf8());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDocuments() {
            this.documents_ = nq6.x();
        }

        private void ensureDocumentsIsMutable() {
            cx7.k<String> kVar = this.documents_;
            if (kVar.isModifiable()) {
                return;
            }
            this.documents_ = nq6.P(kVar);
        }

        public static c getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static c parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (c) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static c parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (c) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<c> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setDocuments(int i, String str) {
            str.getClass();
            ensureDocumentsIsMutable();
            this.documents_.set(i, str);
        }

        @Override // nxf.d
        public String getDocuments(int i) {
            return this.documents_.get(i);
        }

        @Override // nxf.d
        public ui1 getDocumentsBytes(int i) {
            return ui1.copyFromUtf8(this.documents_.get(i));
        }

        @Override // nxf.d
        public int getDocumentsCount() {
            return this.documents_.size();
        }

        @Override // nxf.d
        public List<String> getDocumentsList() {
            return this.documents_;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0002\u0002\u0001\u0000\u0001\u0000\u0002Ț", new Object[]{"documents_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<c> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (c.class) {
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

        public static a newBuilder(c cVar) {
            return DEFAULT_INSTANCE.o(cVar);
        }

        public static c parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (c) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static c parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (c) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static c parseFrom(ui1 ui1Var) throws j18 {
            return (c) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        public static c parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (c) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static c parseFrom(byte[] bArr) throws j18 {
            return (c) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static c parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (c) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static c parseFrom(InputStream inputStream) throws IOException {
            return (c) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static c parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (c) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static c parseFrom(o42 o42Var) throws IOException {
            return (c) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static c parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (c) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface d extends nca {
        String getDocuments(int i);

        ui1 getDocumentsBytes(int i);

        int getDocumentsCount();

        List<String> getDocumentsList();
    }

    public static final class e extends nq6<e, a> implements f {
        private static final e DEFAULT_INSTANCE;
        public static final int PARENT_FIELD_NUMBER = 1;
        private static volatile y0c<e> PARSER = null;
        public static final int STRUCTURED_QUERY_FIELD_NUMBER = 2;
        private Object queryType_;
        private int queryTypeCase_ = 0;
        private String parent_ = "";

        public static final class a extends nq6.b<e, a> implements f {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearParent() {
                e();
                ((e) this.b).clearParent();
                return this;
            }

            public a clearQueryType() {
                e();
                ((e) this.b).clearQueryType();
                return this;
            }

            public a clearStructuredQuery() {
                e();
                ((e) this.b).clearStructuredQuery();
                return this;
            }

            @Override // nxf.f
            public String getParent() {
                return ((e) this.b).getParent();
            }

            @Override // nxf.f
            public ui1 getParentBytes() {
                return ((e) this.b).getParentBytes();
            }

            @Override // nxf.f
            public b getQueryTypeCase() {
                return ((e) this.b).getQueryTypeCase();
            }

            @Override // nxf.f
            public nnf getStructuredQuery() {
                return ((e) this.b).getStructuredQuery();
            }

            @Override // nxf.f
            public boolean hasStructuredQuery() {
                return ((e) this.b).hasStructuredQuery();
            }

            public a mergeStructuredQuery(nnf nnfVar) {
                e();
                ((e) this.b).mergeStructuredQuery(nnfVar);
                return this;
            }

            public a setParent(String str) {
                e();
                ((e) this.b).setParent(str);
                return this;
            }

            public a setParentBytes(ui1 ui1Var) {
                e();
                ((e) this.b).setParentBytes(ui1Var);
                return this;
            }

            public a setStructuredQuery(nnf nnfVar) {
                e();
                ((e) this.b).setStructuredQuery(nnfVar);
                return this;
            }

            private a() {
                super(e.DEFAULT_INSTANCE);
            }

            public a setStructuredQuery(nnf.b bVar) {
                e();
                ((e) this.b).setStructuredQuery(bVar.build());
                return this;
            }
        }

        public enum b {
            STRUCTURED_QUERY(2),
            QUERYTYPE_NOT_SET(0);

            public final int a;

            b(int i) {
                this.a = i;
            }

            public static b forNumber(int i) {
                if (i == 0) {
                    return QUERYTYPE_NOT_SET;
                }
                if (i != 2) {
                    return null;
                }
                return STRUCTURED_QUERY;
            }

            public int getNumber() {
                return this.a;
            }

            @Deprecated
            public static b valueOf(int i) {
                return forNumber(i);
            }
        }

        static {
            e eVar = new e();
            DEFAULT_INSTANCE = eVar;
            nq6.h0(e.class, eVar);
        }

        private e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearParent() {
            this.parent_ = getDefaultInstance().getParent();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearQueryType() {
            this.queryTypeCase_ = 0;
            this.queryType_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearStructuredQuery() {
            if (this.queryTypeCase_ == 2) {
                this.queryTypeCase_ = 0;
                this.queryType_ = null;
            }
        }

        public static e getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeStructuredQuery(nnf nnfVar) {
            nnfVar.getClass();
            if (this.queryTypeCase_ != 2 || this.queryType_ == nnf.getDefaultInstance()) {
                this.queryType_ = nnfVar;
            } else {
                this.queryType_ = nnf.newBuilder((nnf) this.queryType_).mergeFrom(nnfVar).buildPartial();
            }
            this.queryTypeCase_ = 2;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static e parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (e) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static e parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (e) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<e> parser() {
            return DEFAULT_INSTANCE.getParserForType();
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

        /* JADX INFO: Access modifiers changed from: private */
        public void setStructuredQuery(nnf nnfVar) {
            nnfVar.getClass();
            this.queryType_ = nnfVar;
            this.queryTypeCase_ = 2;
        }

        @Override // nxf.f
        public String getParent() {
            return this.parent_;
        }

        @Override // nxf.f
        public ui1 getParentBytes() {
            return ui1.copyFromUtf8(this.parent_);
        }

        @Override // nxf.f
        public b getQueryTypeCase() {
            return b.forNumber(this.queryTypeCase_);
        }

        @Override // nxf.f
        public nnf getStructuredQuery() {
            return this.queryTypeCase_ == 2 ? (nnf) this.queryType_ : nnf.getDefaultInstance();
        }

        @Override // nxf.f
        public boolean hasStructuredQuery() {
            return this.queryTypeCase_ == 2;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new e();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002<\u0000", new Object[]{"queryType_", "queryTypeCase_", "parent_", nnf.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<e> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (e.class) {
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

        public static a newBuilder(e eVar) {
            return DEFAULT_INSTANCE.o(eVar);
        }

        public static e parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (e) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static e parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (e) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static e parseFrom(ui1 ui1Var) throws j18 {
            return (e) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        public static e parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (e) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static e parseFrom(byte[] bArr) throws j18 {
            return (e) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static e parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (e) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static e parseFrom(InputStream inputStream) throws IOException {
            return (e) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static e parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (e) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static e parseFrom(o42 o42Var) throws IOException {
            return (e) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static e parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (e) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface f extends nca {
        String getParent();

        ui1 getParentBytes();

        e.b getQueryTypeCase();

        nnf getStructuredQuery();

        boolean hasStructuredQuery();
    }

    public enum g {
        RESUME_TOKEN(4),
        READ_TIME(11),
        RESUMETYPE_NOT_SET(0);

        public final int a;

        g(int i) {
            this.a = i;
        }

        public static g forNumber(int i) {
            if (i == 0) {
                return RESUMETYPE_NOT_SET;
            }
            if (i == 4) {
                return RESUME_TOKEN;
            }
            if (i != 11) {
                return null;
            }
            return READ_TIME;
        }

        public int getNumber() {
            return this.a;
        }

        @Deprecated
        public static g valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum h {
        QUERY(2),
        DOCUMENTS(3),
        TARGETTYPE_NOT_SET(0);

        public final int a;

        h(int i) {
            this.a = i;
        }

        public static h forNumber(int i) {
            if (i == 0) {
                return TARGETTYPE_NOT_SET;
            }
            if (i == 2) {
                return QUERY;
            }
            if (i != 3) {
                return null;
            }
            return DOCUMENTS;
        }

        public int getNumber() {
            return this.a;
        }

        @Deprecated
        public static h valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        nxf nxfVar = new nxf();
        DEFAULT_INSTANCE = nxfVar;
        nq6.h0(nxf.class, nxfVar);
    }

    private nxf() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDocuments() {
        if (this.targetTypeCase_ == 3) {
            this.targetTypeCase_ = 0;
            this.targetType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExpectedCount() {
        this.expectedCount_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOnce() {
        this.once_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearQuery() {
        if (this.targetTypeCase_ == 2) {
            this.targetTypeCase_ = 0;
            this.targetType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReadTime() {
        if (this.resumeTypeCase_ == 11) {
            this.resumeTypeCase_ = 0;
            this.resumeType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResumeToken() {
        if (this.resumeTypeCase_ == 4) {
            this.resumeTypeCase_ = 0;
            this.resumeType_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResumeType() {
        this.resumeTypeCase_ = 0;
        this.resumeType_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTargetId() {
        this.targetId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTargetType() {
        this.targetTypeCase_ = 0;
        this.targetType_ = null;
    }

    public static nxf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeDocuments(c cVar) {
        cVar.getClass();
        if (this.targetTypeCase_ != 3 || this.targetType_ == c.getDefaultInstance()) {
            this.targetType_ = cVar;
        } else {
            this.targetType_ = c.newBuilder((c) this.targetType_).mergeFrom(cVar).buildPartial();
        }
        this.targetTypeCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeExpectedCount(at7 at7Var) {
        at7Var.getClass();
        at7 at7Var2 = this.expectedCount_;
        if (at7Var2 == null || at7Var2 == at7.getDefaultInstance()) {
            this.expectedCount_ = at7Var;
        } else {
            this.expectedCount_ = at7.newBuilder(this.expectedCount_).mergeFrom(at7Var).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeQuery(e eVar) {
        eVar.getClass();
        if (this.targetTypeCase_ != 2 || this.targetType_ == e.getDefaultInstance()) {
            this.targetType_ = eVar;
        } else {
            this.targetType_ = e.newBuilder((e) this.targetType_).mergeFrom(eVar).buildPartial();
        }
        this.targetTypeCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeReadTime(scg scgVar) {
        scgVar.getClass();
        if (this.resumeTypeCase_ != 11 || this.resumeType_ == scg.getDefaultInstance()) {
            this.resumeType_ = scgVar;
        } else {
            this.resumeType_ = scg.newBuilder((scg) this.resumeType_).mergeFrom(scgVar).buildPartial();
        }
        this.resumeTypeCase_ = 11;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static nxf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (nxf) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static nxf parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (nxf) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<nxf> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocuments(c cVar) {
        cVar.getClass();
        this.targetType_ = cVar;
        this.targetTypeCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExpectedCount(at7 at7Var) {
        at7Var.getClass();
        this.expectedCount_ = at7Var;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOnce(boolean z) {
        this.once_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setQuery(e eVar) {
        eVar.getClass();
        this.targetType_ = eVar;
        this.targetTypeCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReadTime(scg scgVar) {
        scgVar.getClass();
        this.resumeType_ = scgVar;
        this.resumeTypeCase_ = 11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResumeToken(ui1 ui1Var) {
        ui1Var.getClass();
        this.resumeTypeCase_ = 4;
        this.resumeType_ = ui1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTargetId(int i) {
        this.targetId_ = i;
    }

    @Override // defpackage.fyf
    public c getDocuments() {
        return this.targetTypeCase_ == 3 ? (c) this.targetType_ : c.getDefaultInstance();
    }

    @Override // defpackage.fyf
    public at7 getExpectedCount() {
        at7 at7Var = this.expectedCount_;
        return at7Var == null ? at7.getDefaultInstance() : at7Var;
    }

    @Override // defpackage.fyf
    public boolean getOnce() {
        return this.once_;
    }

    @Override // defpackage.fyf
    public e getQuery() {
        return this.targetTypeCase_ == 2 ? (e) this.targetType_ : e.getDefaultInstance();
    }

    @Override // defpackage.fyf
    public scg getReadTime() {
        return this.resumeTypeCase_ == 11 ? (scg) this.resumeType_ : scg.getDefaultInstance();
    }

    @Override // defpackage.fyf
    public ui1 getResumeToken() {
        return this.resumeTypeCase_ == 4 ? (ui1) this.resumeType_ : ui1.e;
    }

    @Override // defpackage.fyf
    public g getResumeTypeCase() {
        return g.forNumber(this.resumeTypeCase_);
    }

    @Override // defpackage.fyf
    public int getTargetId() {
        return this.targetId_;
    }

    @Override // defpackage.fyf
    public h getTargetTypeCase() {
        return h.forNumber(this.targetTypeCase_);
    }

    @Override // defpackage.fyf
    public boolean hasDocuments() {
        return this.targetTypeCase_ == 3;
    }

    @Override // defpackage.fyf
    public boolean hasExpectedCount() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.fyf
    public boolean hasQuery() {
        return this.targetTypeCase_ == 2;
    }

    @Override // defpackage.fyf
    public boolean hasReadTime() {
        return this.resumeTypeCase_ == 11;
    }

    @Override // defpackage.fyf
    public boolean hasResumeToken() {
        return this.resumeTypeCase_ == 4;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new nxf();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0007\u0002\u0001\u0002\f\u0007\u0000\u0000\u0000\u0002<\u0000\u0003<\u0000\u0004=\u0001\u0005\u0004\u0006\u0007\u000b<\u0001\fဉ\u0000", new Object[]{"targetType_", "targetTypeCase_", "resumeType_", "resumeTypeCase_", "bitField0_", e.class, c.class, "targetId_", "once_", scg.class, "expectedCount_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<nxf> cVar = PARSER;
                if (cVar == null) {
                    synchronized (nxf.class) {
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

    public static b newBuilder(nxf nxfVar) {
        return DEFAULT_INSTANCE.o(nxfVar);
    }

    public static nxf parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (nxf) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static nxf parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (nxf) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static nxf parseFrom(ui1 ui1Var) throws j18 {
        return (nxf) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static nxf parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (nxf) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static nxf parseFrom(byte[] bArr) throws j18 {
        return (nxf) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static nxf parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (nxf) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static nxf parseFrom(InputStream inputStream) throws IOException {
        return (nxf) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static nxf parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (nxf) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static nxf parseFrom(o42 o42Var) throws IOException {
        return (nxf) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static nxf parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (nxf) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
