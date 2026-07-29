package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class rcg extends mq6<rcg, b> implements xcg {
    private static final rcg DEFAULT_INSTANCE;
    public static final int NANOS_FIELD_NUMBER = 2;
    private static volatile z0c<rcg> PARSER = null;
    public static final int SECONDS_FIELD_NUMBER = 1;
    private int nanos_;
    private long seconds_;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[mq6.i.values().length];
            a = iArr;
            try {
                iArr[mq6.i.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[mq6.i.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[mq6.i.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[mq6.i.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[mq6.i.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[mq6.i.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[mq6.i.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public static final class b extends mq6.b<rcg, b> implements xcg {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearNanos() {
            e();
            ((rcg) this.b).clearNanos();
            return this;
        }

        public b clearSeconds() {
            e();
            ((rcg) this.b).clearSeconds();
            return this;
        }

        @Override // defpackage.xcg
        public int getNanos() {
            return ((rcg) this.b).getNanos();
        }

        @Override // defpackage.xcg
        public long getSeconds() {
            return ((rcg) this.b).getSeconds();
        }

        public b setNanos(int value) {
            e();
            ((rcg) this.b).setNanos(value);
            return this;
        }

        public b setSeconds(long value) {
            e();
            ((rcg) this.b).setSeconds(value);
            return this;
        }

        private b() {
            super(rcg.DEFAULT_INSTANCE);
        }
    }

    static {
        rcg rcgVar = new rcg();
        DEFAULT_INSTANCE = rcgVar;
        mq6.g0(rcg.class, rcgVar);
    }

    private rcg() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNanos() {
        this.nanos_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSeconds() {
        this.seconds_ = 0L;
    }

    public static rcg getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.m();
    }

    public static rcg parseDelimitedFrom(InputStream input) throws IOException {
        return (rcg) mq6.R(DEFAULT_INSTANCE, input);
    }

    public static rcg parseFrom(ByteBuffer data) throws i18 {
        return (rcg) mq6.Z(DEFAULT_INSTANCE, data);
    }

    public static z0c<rcg> parser() {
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

    @Override // defpackage.xcg
    public int getNanos() {
        return this.nanos_;
    }

    @Override // defpackage.xcg
    public long getSeconds() {
        return this.seconds_;
    }

    @Override // defpackage.mq6
    public final Object q(mq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new rcg();
            case 2:
                return new b(aVar);
            case 3:
                return mq6.P(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0004", new Object[]{"seconds_", "nanos_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0c<rcg> cVar = PARSER;
                if (cVar == null) {
                    synchronized (rcg.class) {
                        try {
                            cVar = PARSER;
                            if (cVar == null) {
                                cVar = new mq6.c<>(DEFAULT_INSTANCE);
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

    public static b newBuilder(rcg prototype) {
        return DEFAULT_INSTANCE.n(prototype);
    }

    public static rcg parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (rcg) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static rcg parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
        return (rcg) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static rcg parseFrom(vi1 data) throws i18 {
        return (rcg) mq6.T(DEFAULT_INSTANCE, data);
    }

    public static rcg parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
        return (rcg) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static rcg parseFrom(byte[] data) throws i18 {
        return (rcg) mq6.b0(DEFAULT_INSTANCE, data);
    }

    public static rcg parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
        return (rcg) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static rcg parseFrom(InputStream input) throws IOException {
        return (rcg) mq6.X(DEFAULT_INSTANCE, input);
    }

    public static rcg parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (rcg) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static rcg parseFrom(n42 input) throws IOException {
        return (rcg) mq6.V(DEFAULT_INSTANCE, input);
    }

    public static rcg parseFrom(n42 input, q75 extensionRegistry) throws IOException {
        return (rcg) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
