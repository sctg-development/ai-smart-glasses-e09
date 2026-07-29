package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class k9f extends nq6<k9f, b> implements l9f {
    private static final k9f DEFAULT_INSTANCE;
    public static final int FILE_NAME_FIELD_NUMBER = 1;
    private static volatile y0c<k9f> PARSER;
    private String fileName_ = "";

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

    public static final class b extends nq6.b<k9f, b> implements l9f {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearFileName() {
            e();
            ((k9f) this.b).clearFileName();
            return this;
        }

        @Override // defpackage.l9f
        public String getFileName() {
            return ((k9f) this.b).getFileName();
        }

        @Override // defpackage.l9f
        public ui1 getFileNameBytes() {
            return ((k9f) this.b).getFileNameBytes();
        }

        public b setFileName(String value) {
            e();
            ((k9f) this.b).setFileName(value);
            return this;
        }

        public b setFileNameBytes(ui1 value) {
            e();
            ((k9f) this.b).setFileNameBytes(value);
            return this;
        }

        private b() {
            super(k9f.DEFAULT_INSTANCE);
        }
    }

    static {
        k9f k9fVar = new k9f();
        DEFAULT_INSTANCE = k9fVar;
        nq6.h0(k9f.class, k9fVar);
    }

    private k9f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFileName() {
        this.fileName_ = getDefaultInstance().getFileName();
    }

    public static k9f getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static k9f parseDelimitedFrom(InputStream input) throws IOException {
        return (k9f) nq6.S(DEFAULT_INSTANCE, input);
    }

    public static k9f parseFrom(ByteBuffer data) throws j18 {
        return (k9f) nq6.a0(DEFAULT_INSTANCE, data);
    }

    public static y0c<k9f> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFileName(String value) {
        value.getClass();
        this.fileName_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFileNameBytes(ui1 value) {
        e3.c(value);
        this.fileName_ = value.toStringUtf8();
    }

    @Override // defpackage.l9f
    public String getFileName() {
        return this.fileName_;
    }

    @Override // defpackage.l9f
    public ui1 getFileNameBytes() {
        return ui1.copyFromUtf8(this.fileName_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new k9f();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"fileName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<k9f> cVar = PARSER;
                if (cVar == null) {
                    synchronized (k9f.class) {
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

    public static b newBuilder(k9f prototype) {
        return DEFAULT_INSTANCE.o(prototype);
    }

    public static k9f parseDelimitedFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (k9f) nq6.T(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static k9f parseFrom(ByteBuffer data, r75 extensionRegistry) throws j18 {
        return (k9f) nq6.b0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static k9f parseFrom(ui1 data) throws j18 {
        return (k9f) nq6.U(DEFAULT_INSTANCE, data);
    }

    public static k9f parseFrom(ui1 data, r75 extensionRegistry) throws j18 {
        return (k9f) nq6.V(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static k9f parseFrom(byte[] data) throws j18 {
        return (k9f) nq6.c0(DEFAULT_INSTANCE, data);
    }

    public static k9f parseFrom(byte[] data, r75 extensionRegistry) throws j18 {
        return (k9f) nq6.d0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static k9f parseFrom(InputStream input) throws IOException {
        return (k9f) nq6.Y(DEFAULT_INSTANCE, input);
    }

    public static k9f parseFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (k9f) nq6.Z(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static k9f parseFrom(o42 input) throws IOException {
        return (k9f) nq6.W(DEFAULT_INSTANCE, input);
    }

    public static k9f parseFrom(o42 input, r75 extensionRegistry) throws IOException {
        return (k9f) nq6.X(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
