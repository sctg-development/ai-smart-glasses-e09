package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class scg extends nq6<scg, b> implements wcg {
    private static final scg DEFAULT_INSTANCE;
    public static final int NANOS_FIELD_NUMBER = 2;
    private static volatile y0c<scg> PARSER = null;
    public static final int SECONDS_FIELD_NUMBER = 1;
    private int nanos_;
    private long seconds_;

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

    public static final class b extends nq6.b<scg, b> implements wcg {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearNanos() {
            e();
            ((scg) this.b).clearNanos();
            return this;
        }

        public b clearSeconds() {
            e();
            ((scg) this.b).clearSeconds();
            return this;
        }

        @Override // defpackage.wcg
        public int getNanos() {
            return ((scg) this.b).getNanos();
        }

        @Override // defpackage.wcg
        public long getSeconds() {
            return ((scg) this.b).getSeconds();
        }

        public b setNanos(int value) {
            e();
            ((scg) this.b).setNanos(value);
            return this;
        }

        public b setSeconds(long value) {
            e();
            ((scg) this.b).setSeconds(value);
            return this;
        }

        private b() {
            super(scg.DEFAULT_INSTANCE);
        }
    }

    static {
        scg scgVar = new scg();
        DEFAULT_INSTANCE = scgVar;
        nq6.h0(scg.class, scgVar);
    }

    private scg() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNanos() {
        this.nanos_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSeconds() {
        this.seconds_ = 0L;
    }

    public static scg getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static scg parseDelimitedFrom(InputStream input) throws IOException {
        return (scg) nq6.S(DEFAULT_INSTANCE, input);
    }

    public static scg parseFrom(ByteBuffer data) throws j18 {
        return (scg) nq6.a0(DEFAULT_INSTANCE, data);
    }

    public static y0c<scg> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNanos(int value) {
        this.nanos_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSeconds(long value) {
        this.seconds_ = value;
    }

    @Override // defpackage.wcg
    public int getNanos() {
        return this.nanos_;
    }

    @Override // defpackage.wcg
    public long getSeconds() {
        return this.seconds_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new scg();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"seconds_", "nanos_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<scg> cVar = PARSER;
                if (cVar == null) {
                    synchronized (scg.class) {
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

    public static b newBuilder(scg prototype) {
        return DEFAULT_INSTANCE.o(prototype);
    }

    public static scg parseDelimitedFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (scg) nq6.T(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static scg parseFrom(ByteBuffer data, r75 extensionRegistry) throws j18 {
        return (scg) nq6.b0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static scg parseFrom(ui1 data) throws j18 {
        return (scg) nq6.U(DEFAULT_INSTANCE, data);
    }

    public static scg parseFrom(ui1 data, r75 extensionRegistry) throws j18 {
        return (scg) nq6.V(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static scg parseFrom(byte[] data) throws j18 {
        return (scg) nq6.c0(DEFAULT_INSTANCE, data);
    }

    public static scg parseFrom(byte[] data, r75 extensionRegistry) throws j18 {
        return (scg) nq6.d0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static scg parseFrom(InputStream input) throws IOException {
        return (scg) nq6.Y(DEFAULT_INSTANCE, input);
    }

    public static scg parseFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (scg) nq6.Z(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static scg parseFrom(o42 input) throws IOException {
        return (scg) nq6.W(DEFAULT_INSTANCE, input);
    }

    public static scg parseFrom(o42 input, r75 extensionRegistry) throws IOException {
        return (scg) nq6.X(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
