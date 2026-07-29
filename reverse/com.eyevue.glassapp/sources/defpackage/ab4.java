package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class ab4 extends nq6<ab4, b> implements bb4 {
    private static final ab4 DEFAULT_INSTANCE;
    public static final int DOCUMENT_FIELD_NUMBER = 1;
    private static volatile y0c<ab4> PARSER = null;
    public static final int READ_TIME_FIELD_NUMBER = 4;
    public static final int REMOVED_TARGET_IDS_FIELD_NUMBER = 6;
    private int bitField0_;
    private scg readTime_;
    private int removedTargetIdsMemoizedSerializedSize = -1;
    private String document_ = "";
    private cx7.h removedTargetIds_ = nq6.v();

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

    public static final class b extends nq6.b<ab4, b> implements bb4 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllRemovedTargetIds(Iterable<? extends Integer> iterable) {
            e();
            ((ab4) this.b).addAllRemovedTargetIds(iterable);
            return this;
        }

        public b addRemovedTargetIds(int i) {
            e();
            ((ab4) this.b).addRemovedTargetIds(i);
            return this;
        }

        public b clearDocument() {
            e();
            ((ab4) this.b).clearDocument();
            return this;
        }

        public b clearReadTime() {
            e();
            ((ab4) this.b).clearReadTime();
            return this;
        }

        public b clearRemovedTargetIds() {
            e();
            ((ab4) this.b).clearRemovedTargetIds();
            return this;
        }

        @Override // defpackage.bb4
        public String getDocument() {
            return ((ab4) this.b).getDocument();
        }

        @Override // defpackage.bb4
        public ui1 getDocumentBytes() {
            return ((ab4) this.b).getDocumentBytes();
        }

        @Override // defpackage.bb4
        public scg getReadTime() {
            return ((ab4) this.b).getReadTime();
        }

        @Override // defpackage.bb4
        public int getRemovedTargetIds(int i) {
            return ((ab4) this.b).getRemovedTargetIds(i);
        }

        @Override // defpackage.bb4
        public int getRemovedTargetIdsCount() {
            return ((ab4) this.b).getRemovedTargetIdsCount();
        }

        @Override // defpackage.bb4
        public List<Integer> getRemovedTargetIdsList() {
            return Collections.unmodifiableList(((ab4) this.b).getRemovedTargetIdsList());
        }

        @Override // defpackage.bb4
        public boolean hasReadTime() {
            return ((ab4) this.b).hasReadTime();
        }

        public b mergeReadTime(scg scgVar) {
            e();
            ((ab4) this.b).mergeReadTime(scgVar);
            return this;
        }

        public b setDocument(String str) {
            e();
            ((ab4) this.b).setDocument(str);
            return this;
        }

        public b setDocumentBytes(ui1 ui1Var) {
            e();
            ((ab4) this.b).setDocumentBytes(ui1Var);
            return this;
        }

        public b setReadTime(scg scgVar) {
            e();
            ((ab4) this.b).setReadTime(scgVar);
            return this;
        }

        public b setRemovedTargetIds(int i, int i2) {
            e();
            ((ab4) this.b).setRemovedTargetIds(i, i2);
            return this;
        }

        private b() {
            super(ab4.DEFAULT_INSTANCE);
        }

        public b setReadTime(scg.b bVar) {
            e();
            ((ab4) this.b).setReadTime(bVar.build());
            return this;
        }
    }

    static {
        ab4 ab4Var = new ab4();
        DEFAULT_INSTANCE = ab4Var;
        nq6.h0(ab4.class, ab4Var);
    }

    private ab4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRemovedTargetIds(Iterable<? extends Integer> iterable) {
        ensureRemovedTargetIdsIsMutable();
        e3.b(iterable, this.removedTargetIds_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRemovedTargetIds(int i) {
        ensureRemovedTargetIdsIsMutable();
        this.removedTargetIds_.addInt(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDocument() {
        this.document_ = getDefaultInstance().getDocument();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReadTime() {
        this.readTime_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRemovedTargetIds() {
        this.removedTargetIds_ = nq6.v();
    }

    private void ensureRemovedTargetIdsIsMutable() {
        cx7.h hVar = this.removedTargetIds_;
        if (hVar.isModifiable()) {
            return;
        }
        this.removedTargetIds_ = nq6.N(hVar);
    }

    public static ab4 getDefaultInstance() {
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
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static ab4 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ab4) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static ab4 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (ab4) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<ab4> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocument(String str) {
        str.getClass();
        this.document_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocumentBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.document_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReadTime(scg scgVar) {
        scgVar.getClass();
        this.readTime_ = scgVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRemovedTargetIds(int i, int i2) {
        ensureRemovedTargetIdsIsMutable();
        this.removedTargetIds_.setInt(i, i2);
    }

    @Override // defpackage.bb4
    public String getDocument() {
        return this.document_;
    }

    @Override // defpackage.bb4
    public ui1 getDocumentBytes() {
        return ui1.copyFromUtf8(this.document_);
    }

    @Override // defpackage.bb4
    public scg getReadTime() {
        scg scgVar = this.readTime_;
        return scgVar == null ? scg.getDefaultInstance() : scgVar;
    }

    @Override // defpackage.bb4
    public int getRemovedTargetIds(int i) {
        return this.removedTargetIds_.getInt(i);
    }

    @Override // defpackage.bb4
    public int getRemovedTargetIdsCount() {
        return this.removedTargetIds_.size();
    }

    @Override // defpackage.bb4
    public List<Integer> getRemovedTargetIdsList() {
        return this.removedTargetIds_;
    }

    @Override // defpackage.bb4
    public boolean hasReadTime() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new ab4();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0006\u0003\u0000\u0001\u0000\u0001Ȉ\u0004ဉ\u0000\u0006'", new Object[]{"bitField0_", "document_", "readTime_", "removedTargetIds_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<ab4> cVar = PARSER;
                if (cVar == null) {
                    synchronized (ab4.class) {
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

    public static b newBuilder(ab4 ab4Var) {
        return DEFAULT_INSTANCE.o(ab4Var);
    }

    public static ab4 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ab4) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ab4 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (ab4) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static ab4 parseFrom(ui1 ui1Var) throws j18 {
        return (ab4) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static ab4 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (ab4) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static ab4 parseFrom(byte[] bArr) throws j18 {
        return (ab4) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static ab4 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (ab4) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static ab4 parseFrom(InputStream inputStream) throws IOException {
        return (ab4) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static ab4 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ab4) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ab4 parseFrom(o42 o42Var) throws IOException {
        return (ab4) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static ab4 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (ab4) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
