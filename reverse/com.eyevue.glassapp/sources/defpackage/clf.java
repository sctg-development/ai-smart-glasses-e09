package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class clf extends nq6<clf, b> implements dlf {
    private static final clf DEFAULT_INSTANCE;
    private static volatile y0c<clf> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 1;
    private String value_ = "";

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

    public static final class b extends nq6.b<clf, b> implements dlf {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearValue() {
            e();
            ((clf) this.b).clearValue();
            return this;
        }

        @Override // defpackage.dlf
        public String getValue() {
            return ((clf) this.b).getValue();
        }

        @Override // defpackage.dlf
        public ui1 getValueBytes() {
            return ((clf) this.b).getValueBytes();
        }

        public b setValue(String value) {
            e();
            ((clf) this.b).setValue(value);
            return this;
        }

        public b setValueBytes(ui1 value) {
            e();
            ((clf) this.b).setValueBytes(value);
            return this;
        }

        private b() {
            super(clf.DEFAULT_INSTANCE);
        }
    }

    static {
        clf clfVar = new clf();
        DEFAULT_INSTANCE = clfVar;
        nq6.h0(clf.class, clfVar);
    }

    private clf() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = getDefaultInstance().getValue();
    }

    public static clf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static clf of(String value) {
        return newBuilder().setValue(value).build();
    }

    public static clf parseDelimitedFrom(InputStream input) throws IOException {
        return (clf) nq6.S(DEFAULT_INSTANCE, input);
    }

    public static clf parseFrom(ByteBuffer data) throws j18 {
        return (clf) nq6.a0(DEFAULT_INSTANCE, data);
    }

    public static y0c<clf> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValue(String value) {
        value.getClass();
        this.value_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValueBytes(ui1 value) {
        e3.c(value);
        this.value_ = value.toStringUtf8();
    }

    @Override // defpackage.dlf
    public String getValue() {
        return this.value_;
    }

    @Override // defpackage.dlf
    public ui1 getValueBytes() {
        return ui1.copyFromUtf8(this.value_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new clf();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<clf> cVar = PARSER;
                if (cVar == null) {
                    synchronized (clf.class) {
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

    public static b newBuilder(clf prototype) {
        return DEFAULT_INSTANCE.o(prototype);
    }

    public static clf parseDelimitedFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (clf) nq6.T(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static clf parseFrom(ByteBuffer data, r75 extensionRegistry) throws j18 {
        return (clf) nq6.b0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static clf parseFrom(ui1 data) throws j18 {
        return (clf) nq6.U(DEFAULT_INSTANCE, data);
    }

    public static clf parseFrom(ui1 data, r75 extensionRegistry) throws j18 {
        return (clf) nq6.V(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static clf parseFrom(byte[] data) throws j18 {
        return (clf) nq6.c0(DEFAULT_INSTANCE, data);
    }

    public static clf parseFrom(byte[] data, r75 extensionRegistry) throws j18 {
        return (clf) nq6.d0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static clf parseFrom(InputStream input) throws IOException {
        return (clf) nq6.Y(DEFAULT_INSTANCE, input);
    }

    public static clf parseFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (clf) nq6.Z(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static clf parseFrom(o42 input) throws IOException {
        return (clf) nq6.W(DEFAULT_INSTANCE, input);
    }

    public static clf parseFrom(o42 input, r75 extensionRegistry) throws IOException {
        return (clf) nq6.X(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
