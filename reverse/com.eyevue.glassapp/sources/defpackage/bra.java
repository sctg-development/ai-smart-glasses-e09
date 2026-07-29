package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class bra extends nq6<bra, b> implements dra {
    private static final bra DEFAULT_INSTANCE;
    public static final int LAST_ACKNOWLEDGED_BATCH_ID_FIELD_NUMBER = 1;
    public static final int LAST_STREAM_TOKEN_FIELD_NUMBER = 2;
    private static volatile y0c<bra> PARSER;
    private int lastAcknowledgedBatchId_;
    private ui1 lastStreamToken_ = ui1.e;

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

    public static final class b extends nq6.b<bra, b> implements dra {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearLastAcknowledgedBatchId() {
            e();
            ((bra) this.b).clearLastAcknowledgedBatchId();
            return this;
        }

        public b clearLastStreamToken() {
            e();
            ((bra) this.b).clearLastStreamToken();
            return this;
        }

        @Override // defpackage.dra
        public int getLastAcknowledgedBatchId() {
            return ((bra) this.b).getLastAcknowledgedBatchId();
        }

        @Override // defpackage.dra
        public ui1 getLastStreamToken() {
            return ((bra) this.b).getLastStreamToken();
        }

        public b setLastAcknowledgedBatchId(int i) {
            e();
            ((bra) this.b).setLastAcknowledgedBatchId(i);
            return this;
        }

        public b setLastStreamToken(ui1 ui1Var) {
            e();
            ((bra) this.b).setLastStreamToken(ui1Var);
            return this;
        }

        private b() {
            super(bra.DEFAULT_INSTANCE);
        }
    }

    static {
        bra braVar = new bra();
        DEFAULT_INSTANCE = braVar;
        nq6.h0(bra.class, braVar);
    }

    private bra() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLastAcknowledgedBatchId() {
        this.lastAcknowledgedBatchId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLastStreamToken() {
        this.lastStreamToken_ = getDefaultInstance().getLastStreamToken();
    }

    public static bra getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static bra parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (bra) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static bra parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (bra) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<bra> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLastAcknowledgedBatchId(int i) {
        this.lastAcknowledgedBatchId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLastStreamToken(ui1 ui1Var) {
        ui1Var.getClass();
        this.lastStreamToken_ = ui1Var;
    }

    @Override // defpackage.dra
    public int getLastAcknowledgedBatchId() {
        return this.lastAcknowledgedBatchId_;
    }

    @Override // defpackage.dra
    public ui1 getLastStreamToken() {
        return this.lastStreamToken_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new bra();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0004\u0002\n", new Object[]{"lastAcknowledgedBatchId_", "lastStreamToken_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<bra> cVar = PARSER;
                if (cVar == null) {
                    synchronized (bra.class) {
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

    public static b newBuilder(bra braVar) {
        return DEFAULT_INSTANCE.o(braVar);
    }

    public static bra parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (bra) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static bra parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (bra) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static bra parseFrom(ui1 ui1Var) throws j18 {
        return (bra) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static bra parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (bra) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static bra parseFrom(byte[] bArr) throws j18 {
        return (bra) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static bra parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (bra) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static bra parseFrom(InputStream inputStream) throws IOException {
        return (bra) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static bra parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (bra) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static bra parseFrom(o42 o42Var) throws IOException {
        return (bra) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static bra parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (bra) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
