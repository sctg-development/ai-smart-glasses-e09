package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class sv8 extends nq6<sv8, b> implements tv8 {
    public static final int COLLECTION_IDS_FIELD_NUMBER = 1;
    private static final sv8 DEFAULT_INSTANCE;
    public static final int NEXT_PAGE_TOKEN_FIELD_NUMBER = 2;
    private static volatile y0c<sv8> PARSER;
    private cx7.k<String> collectionIds_ = nq6.x();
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

    public static final class b extends nq6.b<sv8, b> implements tv8 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllCollectionIds(Iterable<String> iterable) {
            e();
            ((sv8) this.b).addAllCollectionIds(iterable);
            return this;
        }

        public b addCollectionIds(String str) {
            e();
            ((sv8) this.b).addCollectionIds(str);
            return this;
        }

        public b addCollectionIdsBytes(ui1 ui1Var) {
            e();
            ((sv8) this.b).addCollectionIdsBytes(ui1Var);
            return this;
        }

        public b clearCollectionIds() {
            e();
            ((sv8) this.b).clearCollectionIds();
            return this;
        }

        public b clearNextPageToken() {
            e();
            ((sv8) this.b).clearNextPageToken();
            return this;
        }

        @Override // defpackage.tv8
        public String getCollectionIds(int i) {
            return ((sv8) this.b).getCollectionIds(i);
        }

        @Override // defpackage.tv8
        public ui1 getCollectionIdsBytes(int i) {
            return ((sv8) this.b).getCollectionIdsBytes(i);
        }

        @Override // defpackage.tv8
        public int getCollectionIdsCount() {
            return ((sv8) this.b).getCollectionIdsCount();
        }

        @Override // defpackage.tv8
        public List<String> getCollectionIdsList() {
            return Collections.unmodifiableList(((sv8) this.b).getCollectionIdsList());
        }

        @Override // defpackage.tv8
        public String getNextPageToken() {
            return ((sv8) this.b).getNextPageToken();
        }

        @Override // defpackage.tv8
        public ui1 getNextPageTokenBytes() {
            return ((sv8) this.b).getNextPageTokenBytes();
        }

        public b setCollectionIds(int i, String str) {
            e();
            ((sv8) this.b).setCollectionIds(i, str);
            return this;
        }

        public b setNextPageToken(String str) {
            e();
            ((sv8) this.b).setNextPageToken(str);
            return this;
        }

        public b setNextPageTokenBytes(ui1 ui1Var) {
            e();
            ((sv8) this.b).setNextPageTokenBytes(ui1Var);
            return this;
        }

        private b() {
            super(sv8.DEFAULT_INSTANCE);
        }
    }

    static {
        sv8 sv8Var = new sv8();
        DEFAULT_INSTANCE = sv8Var;
        nq6.h0(sv8.class, sv8Var);
    }

    private sv8() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllCollectionIds(Iterable<String> iterable) {
        ensureCollectionIdsIsMutable();
        e3.b(iterable, this.collectionIds_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCollectionIds(String str) {
        str.getClass();
        ensureCollectionIdsIsMutable();
        this.collectionIds_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addCollectionIdsBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        ensureCollectionIdsIsMutable();
        this.collectionIds_.add(ui1Var.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCollectionIds() {
        this.collectionIds_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNextPageToken() {
        this.nextPageToken_ = getDefaultInstance().getNextPageToken();
    }

    private void ensureCollectionIdsIsMutable() {
        cx7.k<String> kVar = this.collectionIds_;
        if (kVar.isModifiable()) {
            return;
        }
        this.collectionIds_ = nq6.P(kVar);
    }

    public static sv8 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static sv8 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (sv8) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static sv8 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (sv8) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<sv8> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCollectionIds(int i, String str) {
        str.getClass();
        ensureCollectionIdsIsMutable();
        this.collectionIds_.set(i, str);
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

    @Override // defpackage.tv8
    public String getCollectionIds(int i) {
        return this.collectionIds_.get(i);
    }

    @Override // defpackage.tv8
    public ui1 getCollectionIdsBytes(int i) {
        return ui1.copyFromUtf8(this.collectionIds_.get(i));
    }

    @Override // defpackage.tv8
    public int getCollectionIdsCount() {
        return this.collectionIds_.size();
    }

    @Override // defpackage.tv8
    public List<String> getCollectionIdsList() {
        return this.collectionIds_;
    }

    @Override // defpackage.tv8
    public String getNextPageToken() {
        return this.nextPageToken_;
    }

    @Override // defpackage.tv8
    public ui1 getNextPageTokenBytes() {
        return ui1.copyFromUtf8(this.nextPageToken_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new sv8();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ț\u0002Ȉ", new Object[]{"collectionIds_", "nextPageToken_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<sv8> cVar = PARSER;
                if (cVar == null) {
                    synchronized (sv8.class) {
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

    public static b newBuilder(sv8 sv8Var) {
        return DEFAULT_INSTANCE.o(sv8Var);
    }

    public static sv8 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (sv8) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static sv8 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (sv8) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static sv8 parseFrom(ui1 ui1Var) throws j18 {
        return (sv8) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static sv8 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (sv8) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static sv8 parseFrom(byte[] bArr) throws j18 {
        return (sv8) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static sv8 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (sv8) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static sv8 parseFrom(InputStream inputStream) throws IOException {
        return (sv8) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static sv8 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (sv8) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static sv8 parseFrom(o42 o42Var) throws IOException {
        return (sv8) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static sv8 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (sv8) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
