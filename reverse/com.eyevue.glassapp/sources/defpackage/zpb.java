package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class zpb extends nq6<zpb, b> implements aqb {
    private static final zpb DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0c<zpb> PARSER = null;
    public static final int VALUE_FIELD_NUMBER = 2;
    private int bitField0_;
    private String name_ = "";
    private vz value_;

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

    public static final class b extends nq6.b<zpb, b> implements aqb {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearName() {
            e();
            ((zpb) this.b).clearName();
            return this;
        }

        public b clearValue() {
            e();
            ((zpb) this.b).clearValue();
            return this;
        }

        @Override // defpackage.aqb
        public String getName() {
            return ((zpb) this.b).getName();
        }

        @Override // defpackage.aqb
        public ui1 getNameBytes() {
            return ((zpb) this.b).getNameBytes();
        }

        @Override // defpackage.aqb
        public vz getValue() {
            return ((zpb) this.b).getValue();
        }

        @Override // defpackage.aqb
        public boolean hasValue() {
            return ((zpb) this.b).hasValue();
        }

        public b mergeValue(vz value) {
            e();
            ((zpb) this.b).mergeValue(value);
            return this;
        }

        public b setName(String value) {
            e();
            ((zpb) this.b).setName(value);
            return this;
        }

        public b setNameBytes(ui1 value) {
            e();
            ((zpb) this.b).setNameBytes(value);
            return this;
        }

        public b setValue(vz value) {
            e();
            ((zpb) this.b).setValue(value);
            return this;
        }

        private b() {
            super(zpb.DEFAULT_INSTANCE);
        }

        public b setValue(vz.b builderForValue) {
            e();
            ((zpb) this.b).setValue(builderForValue.build());
            return this;
        }
    }

    static {
        zpb zpbVar = new zpb();
        DEFAULT_INSTANCE = zpbVar;
        nq6.h0(zpb.class, zpbVar);
    }

    private zpb() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValue() {
        this.value_ = null;
        this.bitField0_ &= -2;
    }

    public static zpb getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeValue(vz value) {
        value.getClass();
        vz vzVar = this.value_;
        if (vzVar == null || vzVar == vz.getDefaultInstance()) {
            this.value_ = value;
        } else {
            this.value_ = vz.newBuilder(this.value_).mergeFrom(value).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static zpb parseDelimitedFrom(InputStream input) throws IOException {
        return (zpb) nq6.S(DEFAULT_INSTANCE, input);
    }

    public static zpb parseFrom(ByteBuffer data) throws j18 {
        return (zpb) nq6.a0(DEFAULT_INSTANCE, data);
    }

    public static y0c<zpb> parser() {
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
    public void setValue(vz value) {
        value.getClass();
        this.value_ = value;
        this.bitField0_ |= 1;
    }

    @Override // defpackage.aqb
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.aqb
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.aqb
    public vz getValue() {
        vz vzVar = this.value_;
        return vzVar == null ? vz.getDefaultInstance() : vzVar;
    }

    @Override // defpackage.aqb
    public boolean hasValue() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new zpb();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002ဉ\u0000", new Object[]{"bitField0_", "name_", "value_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<zpb> cVar = PARSER;
                if (cVar == null) {
                    synchronized (zpb.class) {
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

    public static b newBuilder(zpb prototype) {
        return DEFAULT_INSTANCE.o(prototype);
    }

    public static zpb parseDelimitedFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (zpb) nq6.T(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static zpb parseFrom(ByteBuffer data, r75 extensionRegistry) throws j18 {
        return (zpb) nq6.b0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static zpb parseFrom(ui1 data) throws j18 {
        return (zpb) nq6.U(DEFAULT_INSTANCE, data);
    }

    public static zpb parseFrom(ui1 data, r75 extensionRegistry) throws j18 {
        return (zpb) nq6.V(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static zpb parseFrom(byte[] data) throws j18 {
        return (zpb) nq6.c0(DEFAULT_INSTANCE, data);
    }

    public static zpb parseFrom(byte[] data, r75 extensionRegistry) throws j18 {
        return (zpb) nq6.d0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static zpb parseFrom(InputStream input) throws IOException {
        return (zpb) nq6.Y(DEFAULT_INSTANCE, input);
    }

    public static zpb parseFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (zpb) nq6.Z(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static zpb parseFrom(o42 input) throws IOException {
        return (zpb) nq6.W(DEFAULT_INSTANCE, input);
    }

    public static zpb parseFrom(o42 input, r75 extensionRegistry) throws IOException {
        return (zpb) nq6.X(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
