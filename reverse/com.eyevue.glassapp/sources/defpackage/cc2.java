package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class cc2 extends nq6<cc2, b> implements dc2 {
    public static final int COMMIT_TIME_FIELD_NUMBER = 2;
    private static final cc2 DEFAULT_INSTANCE;
    private static volatile y0c<cc2> PARSER = null;
    public static final int WRITE_RESULTS_FIELD_NUMBER = 1;
    private int bitField0_;
    private scg commitTime_;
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

    public static final class b extends nq6.b<cc2, b> implements dc2 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllWriteResults(Iterable<? extends lzh> iterable) {
            e();
            ((cc2) this.b).addAllWriteResults(iterable);
            return this;
        }

        public b addWriteResults(lzh lzhVar) {
            e();
            ((cc2) this.b).addWriteResults(lzhVar);
            return this;
        }

        public b clearCommitTime() {
            e();
            ((cc2) this.b).clearCommitTime();
            return this;
        }

        public b clearWriteResults() {
            e();
            ((cc2) this.b).clearWriteResults();
            return this;
        }

        @Override // defpackage.dc2
        public scg getCommitTime() {
            return ((cc2) this.b).getCommitTime();
        }

        @Override // defpackage.dc2
        public lzh getWriteResults(int i) {
            return ((cc2) this.b).getWriteResults(i);
        }

        @Override // defpackage.dc2
        public int getWriteResultsCount() {
            return ((cc2) this.b).getWriteResultsCount();
        }

        @Override // defpackage.dc2
        public List<lzh> getWriteResultsList() {
            return Collections.unmodifiableList(((cc2) this.b).getWriteResultsList());
        }

        @Override // defpackage.dc2
        public boolean hasCommitTime() {
            return ((cc2) this.b).hasCommitTime();
        }

        public b mergeCommitTime(scg scgVar) {
            e();
            ((cc2) this.b).mergeCommitTime(scgVar);
            return this;
        }

        public b removeWriteResults(int i) {
            e();
            ((cc2) this.b).removeWriteResults(i);
            return this;
        }

        public b setCommitTime(scg scgVar) {
            e();
            ((cc2) this.b).setCommitTime(scgVar);
            return this;
        }

        public b setWriteResults(int i, lzh lzhVar) {
            e();
            ((cc2) this.b).setWriteResults(i, lzhVar);
            return this;
        }

        private b() {
            super(cc2.DEFAULT_INSTANCE);
        }

        public b addWriteResults(int i, lzh lzhVar) {
            e();
            ((cc2) this.b).addWriteResults(i, lzhVar);
            return this;
        }

        public b setCommitTime(scg.b bVar) {
            e();
            ((cc2) this.b).setCommitTime(bVar.build());
            return this;
        }

        public b setWriteResults(int i, lzh.b bVar) {
            e();
            ((cc2) this.b).setWriteResults(i, bVar.build());
            return this;
        }

        public b addWriteResults(lzh.b bVar) {
            e();
            ((cc2) this.b).addWriteResults(bVar.build());
            return this;
        }

        public b addWriteResults(int i, lzh.b bVar) {
            e();
            ((cc2) this.b).addWriteResults(i, bVar.build());
            return this;
        }
    }

    static {
        cc2 cc2Var = new cc2();
        DEFAULT_INSTANCE = cc2Var;
        nq6.h0(cc2.class, cc2Var);
    }

    private cc2() {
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

    public static cc2 getDefaultInstance() {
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

    public static cc2 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (cc2) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static cc2 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (cc2) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<cc2> parser() {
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
    public void setWriteResults(int i, lzh lzhVar) {
        lzhVar.getClass();
        ensureWriteResultsIsMutable();
        this.writeResults_.set(i, lzhVar);
    }

    @Override // defpackage.dc2
    public scg getCommitTime() {
        scg scgVar = this.commitTime_;
        return scgVar == null ? scg.getDefaultInstance() : scgVar;
    }

    @Override // defpackage.dc2
    public lzh getWriteResults(int i) {
        return this.writeResults_.get(i);
    }

    @Override // defpackage.dc2
    public int getWriteResultsCount() {
        return this.writeResults_.size();
    }

    @Override // defpackage.dc2
    public List<lzh> getWriteResultsList() {
        return this.writeResults_;
    }

    public mzh getWriteResultsOrBuilder(int i) {
        return this.writeResults_.get(i);
    }

    public List<? extends mzh> getWriteResultsOrBuilderList() {
        return this.writeResults_;
    }

    @Override // defpackage.dc2
    public boolean hasCommitTime() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new cc2();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"bitField0_", "writeResults_", lzh.class, "commitTime_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<cc2> cVar = PARSER;
                if (cVar == null) {
                    synchronized (cc2.class) {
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

    public static b newBuilder(cc2 cc2Var) {
        return DEFAULT_INSTANCE.o(cc2Var);
    }

    public static cc2 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (cc2) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static cc2 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (cc2) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static cc2 parseFrom(ui1 ui1Var) throws j18 {
        return (cc2) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWriteResults(int i, lzh lzhVar) {
        lzhVar.getClass();
        ensureWriteResultsIsMutable();
        this.writeResults_.add(i, lzhVar);
    }

    public static cc2 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (cc2) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static cc2 parseFrom(byte[] bArr) throws j18 {
        return (cc2) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static cc2 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (cc2) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static cc2 parseFrom(InputStream inputStream) throws IOException {
        return (cc2) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static cc2 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (cc2) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static cc2 parseFrom(o42 o42Var) throws IOException {
        return (cc2) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static cc2 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (cc2) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
