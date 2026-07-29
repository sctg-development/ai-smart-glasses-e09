package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class ax8 extends nq6<ax8, b> implements bx8 {
    private static final ax8 DEFAULT_INSTANCE;
    private static volatile y0c<ax8> PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private cx7.k<gah> values_ = nq6.x();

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

    public static final class b extends nq6.b<ax8, b> implements bx8 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllValues(Iterable<? extends gah> values) {
            e();
            ((ax8) this.b).addAllValues(values);
            return this;
        }

        public b addValues(gah value) {
            e();
            ((ax8) this.b).addValues(value);
            return this;
        }

        public b clearValues() {
            e();
            ((ax8) this.b).clearValues();
            return this;
        }

        @Override // defpackage.bx8
        public gah getValues(int index) {
            return ((ax8) this.b).getValues(index);
        }

        @Override // defpackage.bx8
        public int getValuesCount() {
            return ((ax8) this.b).getValuesCount();
        }

        @Override // defpackage.bx8
        public List<gah> getValuesList() {
            return Collections.unmodifiableList(((ax8) this.b).getValuesList());
        }

        public b removeValues(int index) {
            e();
            ((ax8) this.b).removeValues(index);
            return this;
        }

        public b setValues(int index, gah value) {
            e();
            ((ax8) this.b).setValues(index, value);
            return this;
        }

        private b() {
            super(ax8.DEFAULT_INSTANCE);
        }

        public b addValues(int index, gah value) {
            e();
            ((ax8) this.b).addValues(index, value);
            return this;
        }

        public b setValues(int index, gah.b builderForValue) {
            e();
            ((ax8) this.b).setValues(index, builderForValue.build());
            return this;
        }

        public b addValues(gah.b builderForValue) {
            e();
            ((ax8) this.b).addValues(builderForValue.build());
            return this;
        }

        public b addValues(int index, gah.b builderForValue) {
            e();
            ((ax8) this.b).addValues(index, builderForValue.build());
            return this;
        }
    }

    static {
        ax8 ax8Var = new ax8();
        DEFAULT_INSTANCE = ax8Var;
        nq6.h0(ax8.class, ax8Var);
    }

    private ax8() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllValues(Iterable<? extends gah> values) {
        ensureValuesIsMutable();
        e3.b(values, this.values_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addValues(gah value) {
        value.getClass();
        ensureValuesIsMutable();
        this.values_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValues() {
        this.values_ = nq6.x();
    }

    private void ensureValuesIsMutable() {
        cx7.k<gah> kVar = this.values_;
        if (kVar.isModifiable()) {
            return;
        }
        this.values_ = nq6.P(kVar);
    }

    public static ax8 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static ax8 parseDelimitedFrom(InputStream input) throws IOException {
        return (ax8) nq6.S(DEFAULT_INSTANCE, input);
    }

    public static ax8 parseFrom(ByteBuffer data) throws j18 {
        return (ax8) nq6.a0(DEFAULT_INSTANCE, data);
    }

    public static y0c<ax8> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeValues(int index) {
        ensureValuesIsMutable();
        this.values_.remove(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValues(int index, gah value) {
        value.getClass();
        ensureValuesIsMutable();
        this.values_.set(index, value);
    }

    @Override // defpackage.bx8
    public gah getValues(int index) {
        return this.values_.get(index);
    }

    @Override // defpackage.bx8
    public int getValuesCount() {
        return this.values_.size();
    }

    @Override // defpackage.bx8
    public List<gah> getValuesList() {
        return this.values_;
    }

    public tah getValuesOrBuilder(int index) {
        return this.values_.get(index);
    }

    public List<? extends tah> getValuesOrBuilderList() {
        return this.values_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new ax8();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"values_", gah.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<ax8> cVar = PARSER;
                if (cVar == null) {
                    synchronized (ax8.class) {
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

    public static b newBuilder(ax8 prototype) {
        return DEFAULT_INSTANCE.o(prototype);
    }

    public static ax8 parseDelimitedFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (ax8) nq6.T(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static ax8 parseFrom(ByteBuffer data, r75 extensionRegistry) throws j18 {
        return (ax8) nq6.b0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static ax8 parseFrom(ui1 data) throws j18 {
        return (ax8) nq6.U(DEFAULT_INSTANCE, data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addValues(int index, gah value) {
        value.getClass();
        ensureValuesIsMutable();
        this.values_.add(index, value);
    }

    public static ax8 parseFrom(ui1 data, r75 extensionRegistry) throws j18 {
        return (ax8) nq6.V(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static ax8 parseFrom(byte[] data) throws j18 {
        return (ax8) nq6.c0(DEFAULT_INSTANCE, data);
    }

    public static ax8 parseFrom(byte[] data, r75 extensionRegistry) throws j18 {
        return (ax8) nq6.d0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static ax8 parseFrom(InputStream input) throws IOException {
        return (ax8) nq6.Y(DEFAULT_INSTANCE, input);
    }

    public static ax8 parseFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (ax8) nq6.Z(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static ax8 parseFrom(o42 input) throws IOException {
        return (ax8) nq6.W(DEFAULT_INSTANCE, input);
    }

    public static ax8 parseFrom(o42 input, r75 extensionRegistry) throws IOException {
        return (ax8) nq6.X(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
