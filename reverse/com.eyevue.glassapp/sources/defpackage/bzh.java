package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class bzh extends nq6<bzh, b> implements czh {
    public static final int BASE_WRITES_FIELD_NUMBER = 4;
    public static final int BATCH_ID_FIELD_NUMBER = 1;
    private static final bzh DEFAULT_INSTANCE;
    public static final int LOCAL_WRITE_TIME_FIELD_NUMBER = 3;
    private static volatile y0c<bzh> PARSER = null;
    public static final int WRITES_FIELD_NUMBER = 2;
    private int batchId_;
    private int bitField0_;
    private scg localWriteTime_;
    private cx7.k<zyh> writes_ = nq6.x();
    private cx7.k<zyh> baseWrites_ = nq6.x();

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

    public static final class b extends nq6.b<bzh, b> implements czh {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllBaseWrites(Iterable<? extends zyh> iterable) {
            e();
            ((bzh) this.b).addAllBaseWrites(iterable);
            return this;
        }

        public b addAllWrites(Iterable<? extends zyh> iterable) {
            e();
            ((bzh) this.b).addAllWrites(iterable);
            return this;
        }

        public b addBaseWrites(zyh zyhVar) {
            e();
            ((bzh) this.b).addBaseWrites(zyhVar);
            return this;
        }

        public b addWrites(zyh zyhVar) {
            e();
            ((bzh) this.b).addWrites(zyhVar);
            return this;
        }

        public b clearBaseWrites() {
            e();
            ((bzh) this.b).clearBaseWrites();
            return this;
        }

        public b clearBatchId() {
            e();
            ((bzh) this.b).clearBatchId();
            return this;
        }

        public b clearLocalWriteTime() {
            e();
            ((bzh) this.b).clearLocalWriteTime();
            return this;
        }

        public b clearWrites() {
            e();
            ((bzh) this.b).clearWrites();
            return this;
        }

        @Override // defpackage.czh
        public zyh getBaseWrites(int i) {
            return ((bzh) this.b).getBaseWrites(i);
        }

        @Override // defpackage.czh
        public int getBaseWritesCount() {
            return ((bzh) this.b).getBaseWritesCount();
        }

        @Override // defpackage.czh
        public List<zyh> getBaseWritesList() {
            return Collections.unmodifiableList(((bzh) this.b).getBaseWritesList());
        }

        @Override // defpackage.czh
        public int getBatchId() {
            return ((bzh) this.b).getBatchId();
        }

        @Override // defpackage.czh
        public scg getLocalWriteTime() {
            return ((bzh) this.b).getLocalWriteTime();
        }

        @Override // defpackage.czh
        public zyh getWrites(int i) {
            return ((bzh) this.b).getWrites(i);
        }

        @Override // defpackage.czh
        public int getWritesCount() {
            return ((bzh) this.b).getWritesCount();
        }

        @Override // defpackage.czh
        public List<zyh> getWritesList() {
            return Collections.unmodifiableList(((bzh) this.b).getWritesList());
        }

        @Override // defpackage.czh
        public boolean hasLocalWriteTime() {
            return ((bzh) this.b).hasLocalWriteTime();
        }

        public b mergeLocalWriteTime(scg scgVar) {
            e();
            ((bzh) this.b).mergeLocalWriteTime(scgVar);
            return this;
        }

        public b removeBaseWrites(int i) {
            e();
            ((bzh) this.b).removeBaseWrites(i);
            return this;
        }

        public b removeWrites(int i) {
            e();
            ((bzh) this.b).removeWrites(i);
            return this;
        }

        public b setBaseWrites(int i, zyh zyhVar) {
            e();
            ((bzh) this.b).setBaseWrites(i, zyhVar);
            return this;
        }

        public b setBatchId(int i) {
            e();
            ((bzh) this.b).setBatchId(i);
            return this;
        }

        public b setLocalWriteTime(scg scgVar) {
            e();
            ((bzh) this.b).setLocalWriteTime(scgVar);
            return this;
        }

        public b setWrites(int i, zyh zyhVar) {
            e();
            ((bzh) this.b).setWrites(i, zyhVar);
            return this;
        }

        private b() {
            super(bzh.DEFAULT_INSTANCE);
        }

        public b addBaseWrites(int i, zyh zyhVar) {
            e();
            ((bzh) this.b).addBaseWrites(i, zyhVar);
            return this;
        }

        public b addWrites(int i, zyh zyhVar) {
            e();
            ((bzh) this.b).addWrites(i, zyhVar);
            return this;
        }

        public b setBaseWrites(int i, zyh.b bVar) {
            e();
            ((bzh) this.b).setBaseWrites(i, bVar.build());
            return this;
        }

        public b setLocalWriteTime(scg.b bVar) {
            e();
            ((bzh) this.b).setLocalWriteTime(bVar.build());
            return this;
        }

        public b setWrites(int i, zyh.b bVar) {
            e();
            ((bzh) this.b).setWrites(i, bVar.build());
            return this;
        }

        public b addBaseWrites(zyh.b bVar) {
            e();
            ((bzh) this.b).addBaseWrites(bVar.build());
            return this;
        }

        public b addWrites(zyh.b bVar) {
            e();
            ((bzh) this.b).addWrites(bVar.build());
            return this;
        }

        public b addBaseWrites(int i, zyh.b bVar) {
            e();
            ((bzh) this.b).addBaseWrites(i, bVar.build());
            return this;
        }

        public b addWrites(int i, zyh.b bVar) {
            e();
            ((bzh) this.b).addWrites(i, bVar.build());
            return this;
        }
    }

    static {
        bzh bzhVar = new bzh();
        DEFAULT_INSTANCE = bzhVar;
        nq6.h0(bzh.class, bzhVar);
    }

    private bzh() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllBaseWrites(Iterable<? extends zyh> iterable) {
        ensureBaseWritesIsMutable();
        e3.b(iterable, this.baseWrites_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllWrites(Iterable<? extends zyh> iterable) {
        ensureWritesIsMutable();
        e3.b(iterable, this.writes_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addBaseWrites(zyh zyhVar) {
        zyhVar.getClass();
        ensureBaseWritesIsMutable();
        this.baseWrites_.add(zyhVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWrites(zyh zyhVar) {
        zyhVar.getClass();
        ensureWritesIsMutable();
        this.writes_.add(zyhVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBaseWrites() {
        this.baseWrites_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBatchId() {
        this.batchId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLocalWriteTime() {
        this.localWriteTime_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWrites() {
        this.writes_ = nq6.x();
    }

    private void ensureBaseWritesIsMutable() {
        cx7.k<zyh> kVar = this.baseWrites_;
        if (kVar.isModifiable()) {
            return;
        }
        this.baseWrites_ = nq6.P(kVar);
    }

    private void ensureWritesIsMutable() {
        cx7.k<zyh> kVar = this.writes_;
        if (kVar.isModifiable()) {
            return;
        }
        this.writes_ = nq6.P(kVar);
    }

    public static bzh getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeLocalWriteTime(scg scgVar) {
        scgVar.getClass();
        scg scgVar2 = this.localWriteTime_;
        if (scgVar2 == null || scgVar2 == scg.getDefaultInstance()) {
            this.localWriteTime_ = scgVar;
        } else {
            this.localWriteTime_ = scg.newBuilder(this.localWriteTime_).mergeFrom(scgVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static bzh parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (bzh) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static bzh parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (bzh) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<bzh> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeBaseWrites(int i) {
        ensureBaseWritesIsMutable();
        this.baseWrites_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeWrites(int i) {
        ensureWritesIsMutable();
        this.writes_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBaseWrites(int i, zyh zyhVar) {
        zyhVar.getClass();
        ensureBaseWritesIsMutable();
        this.baseWrites_.set(i, zyhVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBatchId(int i) {
        this.batchId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLocalWriteTime(scg scgVar) {
        scgVar.getClass();
        this.localWriteTime_ = scgVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWrites(int i, zyh zyhVar) {
        zyhVar.getClass();
        ensureWritesIsMutable();
        this.writes_.set(i, zyhVar);
    }

    @Override // defpackage.czh
    public zyh getBaseWrites(int i) {
        return this.baseWrites_.get(i);
    }

    @Override // defpackage.czh
    public int getBaseWritesCount() {
        return this.baseWrites_.size();
    }

    @Override // defpackage.czh
    public List<zyh> getBaseWritesList() {
        return this.baseWrites_;
    }

    public fzh getBaseWritesOrBuilder(int i) {
        return this.baseWrites_.get(i);
    }

    public List<? extends fzh> getBaseWritesOrBuilderList() {
        return this.baseWrites_;
    }

    @Override // defpackage.czh
    public int getBatchId() {
        return this.batchId_;
    }

    @Override // defpackage.czh
    public scg getLocalWriteTime() {
        scg scgVar = this.localWriteTime_;
        return scgVar == null ? scg.getDefaultInstance() : scgVar;
    }

    @Override // defpackage.czh
    public zyh getWrites(int i) {
        return this.writes_.get(i);
    }

    @Override // defpackage.czh
    public int getWritesCount() {
        return this.writes_.size();
    }

    @Override // defpackage.czh
    public List<zyh> getWritesList() {
        return this.writes_;
    }

    public fzh getWritesOrBuilder(int i) {
        return this.writes_.get(i);
    }

    public List<? extends fzh> getWritesOrBuilderList() {
        return this.writes_;
    }

    @Override // defpackage.czh
    public boolean hasLocalWriteTime() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new bzh();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001\u0004\u0002\u001b\u0003ဉ\u0000\u0004\u001b", new Object[]{"bitField0_", "batchId_", "writes_", zyh.class, "localWriteTime_", "baseWrites_", zyh.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<bzh> cVar = PARSER;
                if (cVar == null) {
                    synchronized (bzh.class) {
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

    public static b newBuilder(bzh bzhVar) {
        return DEFAULT_INSTANCE.o(bzhVar);
    }

    public static bzh parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (bzh) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static bzh parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (bzh) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static bzh parseFrom(ui1 ui1Var) throws j18 {
        return (bzh) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addBaseWrites(int i, zyh zyhVar) {
        zyhVar.getClass();
        ensureBaseWritesIsMutable();
        this.baseWrites_.add(i, zyhVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWrites(int i, zyh zyhVar) {
        zyhVar.getClass();
        ensureWritesIsMutable();
        this.writes_.add(i, zyhVar);
    }

    public static bzh parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (bzh) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static bzh parseFrom(byte[] bArr) throws j18 {
        return (bzh) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static bzh parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (bzh) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static bzh parseFrom(InputStream inputStream) throws IOException {
        return (bzh) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static bzh parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (bzh) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static bzh parseFrom(o42 o42Var) throws IOException {
        return (bzh) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static bzh parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (bzh) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
