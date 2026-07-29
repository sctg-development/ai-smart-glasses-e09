package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class aga extends nq6<aga, b> implements bga {
    private static final aga DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0c<aga> PARSER = null;
    public static final int ROOT_FIELD_NUMBER = 2;
    private String name_ = "";
    private String root_ = "";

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

    public static final class b extends nq6.b<aga, b> implements bga {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearName() {
            e();
            ((aga) this.b).clearName();
            return this;
        }

        public b clearRoot() {
            e();
            ((aga) this.b).clearRoot();
            return this;
        }

        @Override // defpackage.bga
        public String getName() {
            return ((aga) this.b).getName();
        }

        @Override // defpackage.bga
        public ui1 getNameBytes() {
            return ((aga) this.b).getNameBytes();
        }

        @Override // defpackage.bga
        public String getRoot() {
            return ((aga) this.b).getRoot();
        }

        @Override // defpackage.bga
        public ui1 getRootBytes() {
            return ((aga) this.b).getRootBytes();
        }

        public b setName(String value) {
            e();
            ((aga) this.b).setName(value);
            return this;
        }

        public b setNameBytes(ui1 value) {
            e();
            ((aga) this.b).setNameBytes(value);
            return this;
        }

        public b setRoot(String value) {
            e();
            ((aga) this.b).setRoot(value);
            return this;
        }

        public b setRootBytes(ui1 value) {
            e();
            ((aga) this.b).setRootBytes(value);
            return this;
        }

        private b() {
            super(aga.DEFAULT_INSTANCE);
        }
    }

    static {
        aga agaVar = new aga();
        DEFAULT_INSTANCE = agaVar;
        nq6.h0(aga.class, agaVar);
    }

    private aga() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRoot() {
        this.root_ = getDefaultInstance().getRoot();
    }

    public static aga getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static aga parseDelimitedFrom(InputStream input) throws IOException {
        return (aga) nq6.S(DEFAULT_INSTANCE, input);
    }

    public static aga parseFrom(ByteBuffer data) throws j18 {
        return (aga) nq6.a0(DEFAULT_INSTANCE, data);
    }

    public static y0c<aga> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String value) {
        value.getClass();
        this.name_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(ui1 value) {
        e3.c(value);
        this.name_ = value.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRoot(String value) {
        value.getClass();
        this.root_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRootBytes(ui1 value) {
        e3.c(value);
        this.root_ = value.toStringUtf8();
    }

    @Override // defpackage.bga
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.bga
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.bga
    public String getRoot() {
        return this.root_;
    }

    @Override // defpackage.bga
    public ui1 getRootBytes() {
        return ui1.copyFromUtf8(this.root_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new aga();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"name_", "root_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<aga> cVar = PARSER;
                if (cVar == null) {
                    synchronized (aga.class) {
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

    public static b newBuilder(aga prototype) {
        return DEFAULT_INSTANCE.o(prototype);
    }

    public static aga parseDelimitedFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (aga) nq6.T(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static aga parseFrom(ByteBuffer data, r75 extensionRegistry) throws j18 {
        return (aga) nq6.b0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static aga parseFrom(ui1 data) throws j18 {
        return (aga) nq6.U(DEFAULT_INSTANCE, data);
    }

    public static aga parseFrom(ui1 data, r75 extensionRegistry) throws j18 {
        return (aga) nq6.V(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static aga parseFrom(byte[] data) throws j18 {
        return (aga) nq6.c0(DEFAULT_INSTANCE, data);
    }

    public static aga parseFrom(byte[] data, r75 extensionRegistry) throws j18 {
        return (aga) nq6.d0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static aga parseFrom(InputStream input) throws IOException {
        return (aga) nq6.Y(DEFAULT_INSTANCE, input);
    }

    public static aga parseFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (aga) nq6.Z(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static aga parseFrom(o42 input) throws IOException {
        return (aga) nq6.W(DEFAULT_INSTANCE, input);
    }

    public static aga parseFrom(o42 input, r75 extensionRegistry) throws IOException {
        return (aga) nq6.X(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
