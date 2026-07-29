package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class bbg extends nq6<bbg, b> implements cbg {
    private static final bbg DEFAULT_INSTANCE;
    public static final int HOURS_FIELD_NUMBER = 1;
    public static final int MINUTES_FIELD_NUMBER = 2;
    public static final int NANOS_FIELD_NUMBER = 4;
    private static volatile y0c<bbg> PARSER = null;
    public static final int SECONDS_FIELD_NUMBER = 3;
    private int hours_;
    private int minutes_;
    private int nanos_;
    private int seconds_;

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

    public static final class b extends nq6.b<bbg, b> implements cbg {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearHours() {
            e();
            ((bbg) this.b).clearHours();
            return this;
        }

        public b clearMinutes() {
            e();
            ((bbg) this.b).clearMinutes();
            return this;
        }

        public b clearNanos() {
            e();
            ((bbg) this.b).clearNanos();
            return this;
        }

        public b clearSeconds() {
            e();
            ((bbg) this.b).clearSeconds();
            return this;
        }

        @Override // defpackage.cbg
        public int getHours() {
            return ((bbg) this.b).getHours();
        }

        @Override // defpackage.cbg
        public int getMinutes() {
            return ((bbg) this.b).getMinutes();
        }

        @Override // defpackage.cbg
        public int getNanos() {
            return ((bbg) this.b).getNanos();
        }

        @Override // defpackage.cbg
        public int getSeconds() {
            return ((bbg) this.b).getSeconds();
        }

        public b setHours(int i) {
            e();
            ((bbg) this.b).setHours(i);
            return this;
        }

        public b setMinutes(int i) {
            e();
            ((bbg) this.b).setMinutes(i);
            return this;
        }

        public b setNanos(int i) {
            e();
            ((bbg) this.b).setNanos(i);
            return this;
        }

        public b setSeconds(int i) {
            e();
            ((bbg) this.b).setSeconds(i);
            return this;
        }

        private b() {
            super(bbg.DEFAULT_INSTANCE);
        }
    }

    static {
        bbg bbgVar = new bbg();
        DEFAULT_INSTANCE = bbgVar;
        nq6.h0(bbg.class, bbgVar);
    }

    private bbg() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHours() {
        this.hours_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMinutes() {
        this.minutes_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNanos() {
        this.nanos_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSeconds() {
        this.seconds_ = 0;
    }

    public static bbg getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static bbg parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (bbg) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static bbg parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (bbg) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<bbg> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHours(int i) {
        this.hours_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMinutes(int i) {
        this.minutes_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNanos(int i) {
        this.nanos_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSeconds(int i) {
        this.seconds_ = i;
    }

    @Override // defpackage.cbg
    public int getHours() {
        return this.hours_;
    }

    @Override // defpackage.cbg
    public int getMinutes() {
        return this.minutes_;
    }

    @Override // defpackage.cbg
    public int getNanos() {
        return this.nanos_;
    }

    @Override // defpackage.cbg
    public int getSeconds() {
        return this.seconds_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new bbg();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004\u0004\u0004", new Object[]{"hours_", "minutes_", "seconds_", "nanos_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<bbg> cVar = PARSER;
                if (cVar == null) {
                    synchronized (bbg.class) {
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

    public static b newBuilder(bbg bbgVar) {
        return DEFAULT_INSTANCE.o(bbgVar);
    }

    public static bbg parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (bbg) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static bbg parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (bbg) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static bbg parseFrom(ui1 ui1Var) throws j18 {
        return (bbg) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static bbg parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (bbg) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static bbg parseFrom(byte[] bArr) throws j18 {
        return (bbg) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static bbg parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (bbg) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static bbg parseFrom(InputStream inputStream) throws IOException {
        return (bbg) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static bbg parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (bbg) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static bbg parseFrom(o42 o42Var) throws IOException {
        return (bbg) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static bbg parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (bbg) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
