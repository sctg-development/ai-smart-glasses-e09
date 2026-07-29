package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class ir4 extends mq6<ir4, b> implements fs4 {
    private static final ir4 DEFAULT_INSTANCE;
    private static volatile z0c<ir4> PARSER;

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

    public static final class b extends mq6.b<ir4, b> implements fs4 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        private b() {
            super(ir4.DEFAULT_INSTANCE);
        }
    }

    static {
        ir4 ir4Var = new ir4();
        DEFAULT_INSTANCE = ir4Var;
        mq6.g0(ir4.class, ir4Var);
    }

    private ir4() {
    }

    public static ir4 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.m();
    }

    public static ir4 parseDelimitedFrom(InputStream input) throws IOException {
        return (ir4) mq6.R(DEFAULT_INSTANCE, input);
    }

    public static ir4 parseFrom(ByteBuffer data) throws i18 {
        return (ir4) mq6.Z(DEFAULT_INSTANCE, data);
    }

    public static z0c<ir4> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // defpackage.mq6
    public final Object q(mq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new ir4();
            case 2:
                return new b(aVar);
            case 3:
                return mq6.P(DEFAULT_INSTANCE, TarConstants.VERSION_ANT, null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0c<ir4> cVar = PARSER;
                if (cVar == null) {
                    synchronized (ir4.class) {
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

    public static b newBuilder(ir4 prototype) {
        return DEFAULT_INSTANCE.n(prototype);
    }

    public static ir4 parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (ir4) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static ir4 parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
        return (ir4) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static ir4 parseFrom(vi1 data) throws i18 {
        return (ir4) mq6.T(DEFAULT_INSTANCE, data);
    }

    public static ir4 parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
        return (ir4) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static ir4 parseFrom(byte[] data) throws i18 {
        return (ir4) mq6.b0(DEFAULT_INSTANCE, data);
    }

    public static ir4 parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
        return (ir4) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static ir4 parseFrom(InputStream input) throws IOException {
        return (ir4) mq6.X(DEFAULT_INSTANCE, input);
    }

    public static ir4 parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (ir4) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static ir4 parseFrom(n42 input) throws IOException {
        return (ir4) mq6.V(DEFAULT_INSTANCE, input);
    }

    public static ir4 parseFrom(n42 input, q75 extensionRegistry) throws IOException {
        return (ir4) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
