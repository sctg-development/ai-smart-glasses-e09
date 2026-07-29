package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class jzh extends nq6<jzh, b> implements kzh {
    public static final int COMMIT_TIME_FIELD_NUMBER = 4;
    private static final jzh DEFAULT_INSTANCE;
    private static volatile y0c<jzh> PARSER = null;
    public static final int STREAM_ID_FIELD_NUMBER = 1;
    public static final int STREAM_TOKEN_FIELD_NUMBER = 2;
    public static final int WRITE_RESULTS_FIELD_NUMBER = 3;
    private int bitField0_;
    private scg commitTime_;
    private String streamId_ = "";
    private ui1 streamToken_ = ui1.e;
    private cx7.k<lzh> writeResults_ = nq6.x();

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

    public static final class b extends nq6.b<jzh, b> implements kzh {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllWriteResults(Iterable<? extends lzh> iterable) {
            e();
            ((jzh) this.b).addAllWriteResults(iterable);
            return this;
        }

        public b addWriteResults(lzh lzhVar) {
            e();
            ((jzh) this.b).addWriteResults(lzhVar);
            return this;
        }

        public b clearCommitTime() {
            e();
            ((jzh) this.b).clearCommitTime();
            return this;
        }

        public b clearStreamId() {
            e();
            ((jzh) this.b).clearStreamId();
            return this;
        }

        public b clearStreamToken() {
            e();
            ((jzh) this.b).clearStreamToken();
            return this;
        }

        public b clearWriteResults() {
            e();
            ((jzh) this.b).clearWriteResults();
            return this;
        }

        @Override // defpackage.kzh
        public scg getCommitTime() {
            return ((jzh) this.b).getCommitTime();
        }

        @Override // defpackage.kzh
        public String getStreamId() {
            return ((jzh) this.b).getStreamId();
        }

        @Override // defpackage.kzh
        public ui1 getStreamIdBytes() {
            return ((jzh) this.b).getStreamIdBytes();
        }

        @Override // defpackage.kzh
        public ui1 getStreamToken() {
            return ((jzh) this.b).getStreamToken();
        }

        @Override // defpackage.kzh
        public lzh getWriteResults(int i) {
            return ((jzh) this.b).getWriteResults(i);
        }

        @Override // defpackage.kzh
        public int getWriteResultsCount() {
            return ((jzh) this.b).getWriteResultsCount();
        }

        @Override // defpackage.kzh
        public List<lzh> getWriteResultsList() {
            return Collections.unmodifiableList(((jzh) this.b).getWriteResultsList());
        }

        @Override // defpackage.kzh
        public boolean hasCommitTime() {
            return ((jzh) this.b).hasCommitTime();
        }

        public b mergeCommitTime(scg scgVar) {
            e();
            ((jzh) this.b).mergeCommitTime(scgVar);
            return this;
        }

        public b removeWriteResults(int i) {
            e();
            ((jzh) this.b).removeWriteResults(i);
            return this;
        }

        public b setCommitTime(scg scgVar) {
            e();
            ((jzh) this.b).setCommitTime(scgVar);
            return this;
        }

        public b setStreamId(String str) {
            e();
            ((jzh) this.b).setStreamId(str);
            return this;
        }

        public b setStreamIdBytes(ui1 ui1Var) {
            e();
            ((jzh) this.b).setStreamIdBytes(ui1Var);
            return this;
        }

        public b setStreamToken(ui1 ui1Var) {
            e();
            ((jzh) this.b).setStreamToken(ui1Var);
            return this;
        }

        public b setWriteResults(int i, lzh lzhVar) {
            e();
            ((jzh) this.b).setWriteResults(i, lzhVar);
            return this;
        }

        private b() {
            super(jzh.DEFAULT_INSTANCE);
        }

        public b addWriteResults(int i, lzh lzhVar) {
            e();
            ((jzh) this.b).addWriteResults(i, lzhVar);
            return this;
        }

        public b setCommitTime(scg.b bVar) {
            e();
            ((jzh) this.b).setCommitTime(bVar.build());
            return this;
        }

        public b setWriteResults(int i, lzh.b bVar) {
            e();
            ((jzh) this.b).setWriteResults(i, bVar.build());
            return this;
        }

        public b addWriteResults(lzh.b bVar) {
            e();
            ((jzh) this.b).addWriteResults(bVar.build());
            return this;
        }

        public b addWriteResults(int i, lzh.b bVar) {
            e();
            ((jzh) this.b).addWriteResults(i, bVar.build());
            return this;
        }
    }

    static {
        jzh jzhVar = new jzh();
        DEFAULT_INSTANCE = jzhVar;
        nq6.h0(jzh.class, jzhVar);
    }

    private jzh() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllWriteResults(Iterable<? extends lzh> iterable) {
        ensureWriteResultsIsMutable();
        e3.b(iterable, this.writeResults_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWriteResults(lzh lzhVar) {
        lzhVar.getClass();
        ensureWriteResultsIsMutable();
        this.writeResults_.add(lzhVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCommitTime() {
        this.commitTime_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStreamId() {
        this.streamId_ = getDefaultInstance().getStreamId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStreamToken() {
        this.streamToken_ = getDefaultInstance().getStreamToken();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWriteResults() {
        this.writeResults_ = nq6.x();
    }

    private void ensureWriteResultsIsMutable() {
        cx7.k<lzh> kVar = this.writeResults_;
        if (kVar.isModifiable()) {
            return;
        }
        this.writeResults_ = nq6.P(kVar);
    }

    public static jzh getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeCommitTime(scg scgVar) {
        scgVar.getClass();
        scg scgVar2 = this.commitTime_;
        if (scgVar2 == null || scgVar2 == scg.getDefaultInstance()) {
            this.commitTime_ = scgVar;
        } else {
            this.commitTime_ = scg.newBuilder(this.commitTime_).mergeFrom(scgVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static jzh parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (jzh) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static jzh parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (jzh) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<jzh> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeWriteResults(int i) {
        ensureWriteResultsIsMutable();
        this.writeResults_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCommitTime(scg scgVar) {
        scgVar.getClass();
        this.commitTime_ = scgVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStreamId(String str) {
        str.getClass();
        this.streamId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStreamIdBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.streamId_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStreamToken(ui1 ui1Var) {
        ui1Var.getClass();
        this.streamToken_ = ui1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWriteResults(int i, lzh lzhVar) {
        lzhVar.getClass();
        ensureWriteResultsIsMutable();
        this.writeResults_.set(i, lzhVar);
    }

    @Override // defpackage.kzh
    public scg getCommitTime() {
        scg scgVar = this.commitTime_;
        return scgVar == null ? scg.getDefaultInstance() : scgVar;
    }

    @Override // defpackage.kzh
    public String getStreamId() {
        return this.streamId_;
    }

    @Override // defpackage.kzh
    public ui1 getStreamIdBytes() {
        return ui1.copyFromUtf8(this.streamId_);
    }

    @Override // defpackage.kzh
    public ui1 getStreamToken() {
        return this.streamToken_;
    }

    @Override // defpackage.kzh
    public lzh getWriteResults(int i) {
        return this.writeResults_.get(i);
    }

    @Override // defpackage.kzh
    public int getWriteResultsCount() {
        return this.writeResults_.size();
    }

    @Override // defpackage.kzh
    public List<lzh> getWriteResultsList() {
        return this.writeResults_;
    }

    public mzh getWriteResultsOrBuilder(int i) {
        return this.writeResults_.get(i);
    }

    public List<? extends mzh> getWriteResultsOrBuilderList() {
        return this.writeResults_;
    }

    @Override // defpackage.kzh
    public boolean hasCommitTime() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new jzh();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002\n\u0003\u001b\u0004ဉ\u0000", new Object[]{"bitField0_", "streamId_", "streamToken_", "writeResults_", lzh.class, "commitTime_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<jzh> cVar = PARSER;
                if (cVar == null) {
                    synchronized (jzh.class) {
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

    public static b newBuilder(jzh jzhVar) {
        return DEFAULT_INSTANCE.o(jzhVar);
    }

    public static jzh parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (jzh) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static jzh parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (jzh) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static jzh parseFrom(ui1 ui1Var) throws j18 {
        return (jzh) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWriteResults(int i, lzh lzhVar) {
        lzhVar.getClass();
        ensureWriteResultsIsMutable();
        this.writeResults_.add(i, lzhVar);
    }

    public static jzh parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (jzh) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static jzh parseFrom(byte[] bArr) throws j18 {
        return (jzh) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static jzh parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (jzh) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static jzh parseFrom(InputStream inputStream) throws IOException {
        return (jzh) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static jzh parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (jzh) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static jzh parseFrom(o42 o42Var) throws IOException {
        return (jzh) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static jzh parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (jzh) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
