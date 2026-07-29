package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class yxf extends nq6<yxf, b> implements zxf {
    private static final yxf DEFAULT_INSTANCE;
    public static final int HIGHEST_LISTEN_SEQUENCE_NUMBER_FIELD_NUMBER = 2;
    public static final int HIGHEST_TARGET_ID_FIELD_NUMBER = 1;
    public static final int LAST_REMOTE_SNAPSHOT_VERSION_FIELD_NUMBER = 3;
    private static volatile y0c<yxf> PARSER = null;
    public static final int TARGET_COUNT_FIELD_NUMBER = 4;
    private int bitField0_;
    private long highestListenSequenceNumber_;
    private int highestTargetId_;
    private scg lastRemoteSnapshotVersion_;
    private int targetCount_;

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

    public static final class b extends nq6.b<yxf, b> implements zxf {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearHighestListenSequenceNumber() {
            e();
            ((yxf) this.b).clearHighestListenSequenceNumber();
            return this;
        }

        public b clearHighestTargetId() {
            e();
            ((yxf) this.b).clearHighestTargetId();
            return this;
        }

        public b clearLastRemoteSnapshotVersion() {
            e();
            ((yxf) this.b).clearLastRemoteSnapshotVersion();
            return this;
        }

        public b clearTargetCount() {
            e();
            ((yxf) this.b).clearTargetCount();
            return this;
        }

        @Override // defpackage.zxf
        public long getHighestListenSequenceNumber() {
            return ((yxf) this.b).getHighestListenSequenceNumber();
        }

        @Override // defpackage.zxf
        public int getHighestTargetId() {
            return ((yxf) this.b).getHighestTargetId();
        }

        @Override // defpackage.zxf
        public scg getLastRemoteSnapshotVersion() {
            return ((yxf) this.b).getLastRemoteSnapshotVersion();
        }

        @Override // defpackage.zxf
        public int getTargetCount() {
            return ((yxf) this.b).getTargetCount();
        }

        @Override // defpackage.zxf
        public boolean hasLastRemoteSnapshotVersion() {
            return ((yxf) this.b).hasLastRemoteSnapshotVersion();
        }

        public b mergeLastRemoteSnapshotVersion(scg scgVar) {
            e();
            ((yxf) this.b).mergeLastRemoteSnapshotVersion(scgVar);
            return this;
        }

        public b setHighestListenSequenceNumber(long j) {
            e();
            ((yxf) this.b).setHighestListenSequenceNumber(j);
            return this;
        }

        public b setHighestTargetId(int i) {
            e();
            ((yxf) this.b).setHighestTargetId(i);
            return this;
        }

        public b setLastRemoteSnapshotVersion(scg scgVar) {
            e();
            ((yxf) this.b).setLastRemoteSnapshotVersion(scgVar);
            return this;
        }

        public b setTargetCount(int i) {
            e();
            ((yxf) this.b).setTargetCount(i);
            return this;
        }

        private b() {
            super(yxf.DEFAULT_INSTANCE);
        }

        public b setLastRemoteSnapshotVersion(scg.b bVar) {
            e();
            ((yxf) this.b).setLastRemoteSnapshotVersion(bVar.build());
            return this;
        }
    }

    static {
        yxf yxfVar = new yxf();
        DEFAULT_INSTANCE = yxfVar;
        nq6.h0(yxf.class, yxfVar);
    }

    private yxf() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHighestListenSequenceNumber() {
        this.highestListenSequenceNumber_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHighestTargetId() {
        this.highestTargetId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLastRemoteSnapshotVersion() {
        this.lastRemoteSnapshotVersion_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTargetCount() {
        this.targetCount_ = 0;
    }

    public static yxf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeLastRemoteSnapshotVersion(scg scgVar) {
        scgVar.getClass();
        scg scgVar2 = this.lastRemoteSnapshotVersion_;
        if (scgVar2 == null || scgVar2 == scg.getDefaultInstance()) {
            this.lastRemoteSnapshotVersion_ = scgVar;
        } else {
            this.lastRemoteSnapshotVersion_ = scg.newBuilder(this.lastRemoteSnapshotVersion_).mergeFrom(scgVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static yxf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (yxf) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static yxf parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (yxf) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<yxf> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHighestListenSequenceNumber(long j) {
        this.highestListenSequenceNumber_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHighestTargetId(int i) {
        this.highestTargetId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLastRemoteSnapshotVersion(scg scgVar) {
        scgVar.getClass();
        this.lastRemoteSnapshotVersion_ = scgVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTargetCount(int i) {
        this.targetCount_ = i;
    }

    @Override // defpackage.zxf
    public long getHighestListenSequenceNumber() {
        return this.highestListenSequenceNumber_;
    }

    @Override // defpackage.zxf
    public int getHighestTargetId() {
        return this.highestTargetId_;
    }

    @Override // defpackage.zxf
    public scg getLastRemoteSnapshotVersion() {
        scg scgVar = this.lastRemoteSnapshotVersion_;
        return scgVar == null ? scg.getDefaultInstance() : scgVar;
    }

    @Override // defpackage.zxf
    public int getTargetCount() {
        return this.targetCount_;
    }

    @Override // defpackage.zxf
    public boolean hasLastRemoteSnapshotVersion() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new yxf();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0002\u0002\u0003ဉ\u0000\u0004\u0004", new Object[]{"bitField0_", "highestTargetId_", "highestListenSequenceNumber_", "lastRemoteSnapshotVersion_", "targetCount_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<yxf> cVar = PARSER;
                if (cVar == null) {
                    synchronized (yxf.class) {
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

    public static b newBuilder(yxf yxfVar) {
        return DEFAULT_INSTANCE.o(yxfVar);
    }

    public static yxf parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (yxf) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static yxf parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (yxf) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static yxf parseFrom(ui1 ui1Var) throws j18 {
        return (yxf) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static yxf parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (yxf) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static yxf parseFrom(byte[] bArr) throws j18 {
        return (yxf) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static yxf parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (yxf) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static yxf parseFrom(InputStream inputStream) throws IOException {
        return (yxf) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static yxf parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (yxf) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static yxf parseFrom(o42 o42Var) throws IOException {
        return (yxf) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static yxf parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (yxf) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
