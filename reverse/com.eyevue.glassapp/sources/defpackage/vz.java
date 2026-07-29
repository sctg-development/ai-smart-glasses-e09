package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class vz extends nq6<vz, b> implements xz {
    private static final vz DEFAULT_INSTANCE;
    private static volatile y0c<vz> PARSER = null;
    public static final int TYPE_URL_FIELD_NUMBER = 1;
    public static final int VALUE_FIELD_NUMBER = 2;
    private String typeUrl_ = "";
    private ui1 value_ = ui1.e;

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

    public static final class b extends nq6.b<vz, b> implements xz {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearTypeUrl() {
            e();
            ((vz) this.b).clearTypeUrl();
            return this;
        }

        public b clearValue() {
            e();
            ((vz) this.b).clearValue();
            return this;
        }

        @Override // defpackage.xz
        public String getTypeUrl() {
            return ((vz) this.b).getTypeUrl();
        }

        @Override // defpackage.xz
        public ui1 getTypeUrlBytes() {
            return ((vz) this.b).getTypeUrlBytes();
        }

        @Override // defpackage.xz
        public ui1 getValue() {
            return ((vz) this.b).getValue();
        }

        public b setTypeUrl(String value) {
            e();
            ((vz) this.b).setTypeUrl(value);
            return this;
        }

        public b setTypeUrlBytes(ui1 value) {
            e();
            ((vz) this.b).setTypeUrlBytes(value);
            return this;
        }

        public b setValue(ui1 value) {
            e();
            ((vz) this.b).setValue(value);
            return this;
        }

        private b() {
            super(vz.DEFAULT_INSTANCE);
        }
    }

    static {
        vz vzVar = new vz();
        DEFAULT_INSTANCE = vzVar;
        nq6.h0(vz.class, vzVar);
    }

    private vz() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTypeUrl() {
        this.typeUrl_ = getDefaultInstance().getTypeUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = getDefaultInstance().getValue();
    }

    public static vz getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static vz parseDelimitedFrom(InputStream input) throws IOException {
        return (vz) nq6.S(DEFAULT_INSTANCE, input);
    }

    public static vz parseFrom(ByteBuffer data) throws j18 {
        return (vz) nq6.a0(DEFAULT_INSTANCE, data);
    }

    public static y0c<vz> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeUrl(String value) {
        value.getClass();
        this.typeUrl_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeUrlBytes(ui1 value) {
        e3.c(value);
        this.typeUrl_ = value.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(ui1 value) {
        value.getClass();
        this.value_ = value;
    }

    @Override // defpackage.xz
    public String getTypeUrl() {
        return this.typeUrl_;
    }

    @Override // defpackage.xz
    public ui1 getTypeUrlBytes() {
        return ui1.copyFromUtf8(this.typeUrl_);
    }

    @Override // defpackage.xz
    public ui1 getValue() {
        return this.value_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new vz();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002\n", new Object[]{"typeUrl_", "value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<vz> cVar = PARSER;
                if (cVar == null) {
                    synchronized (vz.class) {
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

    public static b newBuilder(vz prototype) {
        return DEFAULT_INSTANCE.o(prototype);
    }

    public static vz parseDelimitedFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (vz) nq6.T(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static vz parseFrom(ByteBuffer data, r75 extensionRegistry) throws j18 {
        return (vz) nq6.b0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static vz parseFrom(ui1 data) throws j18 {
        return (vz) nq6.U(DEFAULT_INSTANCE, data);
    }

    public static vz parseFrom(ui1 data, r75 extensionRegistry) throws j18 {
        return (vz) nq6.V(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static vz parseFrom(byte[] data) throws j18 {
        return (vz) nq6.c0(DEFAULT_INSTANCE, data);
    }

    public static vz parseFrom(byte[] data, r75 extensionRegistry) throws j18 {
        return (vz) nq6.d0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static vz parseFrom(InputStream input) throws IOException {
        return (vz) nq6.Y(DEFAULT_INSTANCE, input);
    }

    public static vz parseFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (vz) nq6.Z(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static vz parseFrom(o42 input) throws IOException {
        return (vz) nq6.W(DEFAULT_INSTANCE, input);
    }

    public static vz parseFrom(o42 input, r75 extensionRegistry) throws IOException {
        return (vz) nq6.X(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
