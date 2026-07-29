package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public final class zfa extends mq6<zfa, b> implements cga {
    private static final zfa DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile z0c<zfa> PARSER = null;
    public static final int ROOT_FIELD_NUMBER = 2;
    private String name_ = "";
    private String root_ = "";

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

    public static final class b extends mq6.b<zfa, b> implements cga {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearName() {
            e();
            ((zfa) this.b).clearName();
            return this;
        }

        public b clearRoot() {
            e();
            ((zfa) this.b).clearRoot();
            return this;
        }

        @Override // defpackage.cga
        public String getName() {
            return ((zfa) this.b).getName();
        }

        @Override // defpackage.cga
        public vi1 getNameBytes() {
            return ((zfa) this.b).getNameBytes();
        }

        @Override // defpackage.cga
        public String getRoot() {
            return ((zfa) this.b).getRoot();
        }

        @Override // defpackage.cga
        public vi1 getRootBytes() {
            return ((zfa) this.b).getRootBytes();
        }

        public b setName(String value) {
            e();
            ((zfa) this.b).setName(value);
            return this;
        }

        public b setNameBytes(vi1 value) {
            e();
            ((zfa) this.b).setNameBytes(value);
            return this;
        }

        public b setRoot(String value) {
            e();
            ((zfa) this.b).setRoot(value);
            return this;
        }

        public b setRootBytes(vi1 value) {
            e();
            ((zfa) this.b).setRootBytes(value);
            return this;
        }

        private b() {
            super(zfa.DEFAULT_INSTANCE);
        }
    }

    static {
        zfa zfaVar = new zfa();
        DEFAULT_INSTANCE = zfaVar;
        mq6.g0(zfa.class, zfaVar);
    }

    private zfa() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRoot() {
        this.root_ = getDefaultInstance().getRoot();
    }

    public static zfa getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.m();
    }

    public static zfa parseDelimitedFrom(InputStream input) throws IOException {
        return (zfa) mq6.R(DEFAULT_INSTANCE, input);
    }

    public static zfa parseFrom(ByteBuffer data) throws i18 {
        return (zfa) mq6.Z(DEFAULT_INSTANCE, data);
    }

    public static z0c<zfa> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String value) {
        value.getClass();
        this.name_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(vi1 value) {
        d3.b(value);
        this.name_ = value.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRoot(String value) {
        value.getClass();
        this.root_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRootBytes(vi1 value) {
        d3.b(value);
        this.root_ = value.toStringUtf8();
    }

    @Override // defpackage.cga
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.cga
    public vi1 getNameBytes() {
        return vi1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.cga
    public String getRoot() {
        return this.root_;
    }

    @Override // defpackage.cga
    public vi1 getRootBytes() {
        return vi1.copyFromUtf8(this.root_);
    }

    @Override // defpackage.mq6
    public final Object q(mq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new zfa();
            case 2:
                return new b(aVar);
            case 3:
                return mq6.P(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"name_", "root_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0c<zfa> cVar = PARSER;
                if (cVar == null) {
                    synchronized (zfa.class) {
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

    public static b newBuilder(zfa prototype) {
        return DEFAULT_INSTANCE.n(prototype);
    }

    public static zfa parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (zfa) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static zfa parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
        return (zfa) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static zfa parseFrom(vi1 data) throws i18 {
        return (zfa) mq6.T(DEFAULT_INSTANCE, data);
    }

    public static zfa parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
        return (zfa) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static zfa parseFrom(byte[] data) throws i18 {
        return (zfa) mq6.b0(DEFAULT_INSTANCE, data);
    }

    public static zfa parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
        return (zfa) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static zfa parseFrom(InputStream input) throws IOException {
        return (zfa) mq6.X(DEFAULT_INSTANCE, input);
    }

    public static zfa parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (zfa) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static zfa parseFrom(n42 input) throws IOException {
        return (zfa) mq6.V(DEFAULT_INSTANCE, input);
    }

    public static zfa parseFrom(n42 input, q75 extensionRegistry) throws IOException {
        return (zfa) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
