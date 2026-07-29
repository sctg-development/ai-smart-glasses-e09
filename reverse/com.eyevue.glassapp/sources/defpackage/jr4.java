package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: loaded from: classes5.dex */
public final class jr4 extends nq6<jr4, b> implements es4 {
    private static final jr4 DEFAULT_INSTANCE;
    private static volatile y0c<jr4> PARSER;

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

    public static final class b extends nq6.b<jr4, b> implements es4 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        private b() {
            super(jr4.DEFAULT_INSTANCE);
        }
    }

    static {
        jr4 jr4Var = new jr4();
        DEFAULT_INSTANCE = jr4Var;
        nq6.h0(jr4.class, jr4Var);
    }

    private jr4() {
    }

    public static jr4 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static jr4 parseDelimitedFrom(InputStream input) throws IOException {
        return (jr4) nq6.S(DEFAULT_INSTANCE, input);
    }

    public static jr4 parseFrom(ByteBuffer data) throws j18 {
        return (jr4) nq6.a0(DEFAULT_INSTANCE, data);
    }

    public static y0c<jr4> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new jr4();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, TarConstants.VERSION_ANT, null);
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<jr4> cVar = PARSER;
                if (cVar == null) {
                    synchronized (jr4.class) {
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

    public static b newBuilder(jr4 prototype) {
        return DEFAULT_INSTANCE.o(prototype);
    }

    public static jr4 parseDelimitedFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (jr4) nq6.T(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static jr4 parseFrom(ByteBuffer data, r75 extensionRegistry) throws j18 {
        return (jr4) nq6.b0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static jr4 parseFrom(ui1 data) throws j18 {
        return (jr4) nq6.U(DEFAULT_INSTANCE, data);
    }

    public static jr4 parseFrom(ui1 data, r75 extensionRegistry) throws j18 {
        return (jr4) nq6.V(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static jr4 parseFrom(byte[] data) throws j18 {
        return (jr4) nq6.c0(DEFAULT_INSTANCE, data);
    }

    public static jr4 parseFrom(byte[] data, r75 extensionRegistry) throws j18 {
        return (jr4) nq6.d0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static jr4 parseFrom(InputStream input) throws IOException {
        return (jr4) nq6.Y(DEFAULT_INSTANCE, input);
    }

    public static jr4 parseFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (jr4) nq6.Z(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static jr4 parseFrom(o42 input) throws IOException {
        return (jr4) nq6.W(DEFAULT_INSTANCE, input);
    }

    public static jr4 parseFrom(o42 input, r75 extensionRegistry) throws IOException {
        return (jr4) nq6.X(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
