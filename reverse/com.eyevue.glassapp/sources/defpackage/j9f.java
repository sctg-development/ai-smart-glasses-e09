package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class j9f extends mq6<j9f, b> implements m9f {
    private static final j9f DEFAULT_INSTANCE;
    public static final int FILE_NAME_FIELD_NUMBER = 1;
    private static volatile z0c<j9f> PARSER;
    private String fileName_ = "";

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

    public static final class b extends mq6.b<j9f, b> implements m9f {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearFileName() {
            e();
            ((j9f) this.b).clearFileName();
            return this;
        }

        @Override // defpackage.m9f
        public String getFileName() {
            return ((j9f) this.b).getFileName();
        }

        @Override // defpackage.m9f
        public vi1 getFileNameBytes() {
            return ((j9f) this.b).getFileNameBytes();
        }

        public b setFileName(String value) {
            e();
            ((j9f) this.b).setFileName(value);
            return this;
        }

        public b setFileNameBytes(vi1 value) {
            e();
            ((j9f) this.b).setFileNameBytes(value);
            return this;
        }

        private b() {
            super(j9f.DEFAULT_INSTANCE);
        }
    }

    static {
        j9f j9fVar = new j9f();
        DEFAULT_INSTANCE = j9fVar;
        mq6.g0(j9f.class, j9fVar);
    }

    private j9f() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFileName() {
        this.fileName_ = getDefaultInstance().getFileName();
    }

    public static j9f getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.m();
    }

    public static j9f parseDelimitedFrom(InputStream input) throws IOException {
        return (j9f) mq6.R(DEFAULT_INSTANCE, input);
    }

    public static j9f parseFrom(ByteBuffer data) throws i18 {
        return (j9f) mq6.Z(DEFAULT_INSTANCE, data);
    }

    public static z0c<j9f> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFileName(String value) {
        value.getClass();
        this.fileName_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFileNameBytes(vi1 value) {
        d3.b(value);
        this.fileName_ = value.toStringUtf8();
    }

    @Override // defpackage.m9f
    public String getFileName() {
        return this.fileName_;
    }

    @Override // defpackage.m9f
    public vi1 getFileNameBytes() {
        return vi1.copyFromUtf8(this.fileName_);
    }

    @Override // defpackage.mq6
    public final Object q(mq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new j9f();
            case 2:
                return new b(aVar);
            case 3:
                return mq6.P(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"fileName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0c<j9f> cVar = PARSER;
                if (cVar == null) {
                    synchronized (j9f.class) {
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

    public static b newBuilder(j9f prototype) {
        return DEFAULT_INSTANCE.n(prototype);
    }

    public static j9f parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (j9f) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static j9f parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
        return (j9f) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static j9f parseFrom(vi1 data) throws i18 {
        return (j9f) mq6.T(DEFAULT_INSTANCE, data);
    }

    public static j9f parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
        return (j9f) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static j9f parseFrom(byte[] data) throws i18 {
        return (j9f) mq6.b0(DEFAULT_INSTANCE, data);
    }

    public static j9f parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
        return (j9f) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static j9f parseFrom(InputStream input) throws IOException {
        return (j9f) mq6.X(DEFAULT_INSTANCE, input);
    }

    public static j9f parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (j9f) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static j9f parseFrom(n42 input) throws IOException {
        return (j9f) mq6.V(DEFAULT_INSTANCE, input);
    }

    public static j9f parseFrom(n42 input, q75 extensionRegistry) throws IOException {
        return (j9f) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
