package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zw8 extends mq6<zw8, b> implements cx8 {
    private static final zw8 DEFAULT_INSTANCE;
    private static volatile z0c<zw8> PARSER = null;
    public static final int VALUES_FIELD_NUMBER = 1;
    private bx7.l<eah> values_ = mq6.w();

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

    public static final class b extends mq6.b<zw8, b> implements cx8 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllValues(Iterable<? extends eah> values) {
            e();
            ((zw8) this.b).addAllValues(values);
            return this;
        }

        public b addValues(eah value) {
            e();
            ((zw8) this.b).addValues(value);
            return this;
        }

        public b clearValues() {
            e();
            ((zw8) this.b).clearValues();
            return this;
        }

        @Override // defpackage.cx8
        public eah getValues(int index) {
            return ((zw8) this.b).getValues(index);
        }

        @Override // defpackage.cx8
        public int getValuesCount() {
            return ((zw8) this.b).getValuesCount();
        }

        @Override // defpackage.cx8
        public List<eah> getValuesList() {
            return Collections.unmodifiableList(((zw8) this.b).getValuesList());
        }

        public b removeValues(int index) {
            e();
            ((zw8) this.b).removeValues(index);
            return this;
        }

        public b setValues(int index, eah value) {
            e();
            ((zw8) this.b).setValues(index, value);
            return this;
        }

        private b() {
            super(zw8.DEFAULT_INSTANCE);
        }

        public b addValues(int index, eah value) {
            e();
            ((zw8) this.b).addValues(index, value);
            return this;
        }

        public b setValues(int index, eah.b builderForValue) {
            e();
            ((zw8) this.b).setValues(index, builderForValue.build());
            return this;
        }

        public b addValues(eah.b builderForValue) {
            e();
            ((zw8) this.b).addValues(builderForValue.build());
            return this;
        }

        public b addValues(int index, eah.b builderForValue) {
            e();
            ((zw8) this.b).addValues(index, builderForValue.build());
            return this;
        }
    }

    static {
        zw8 zw8Var = new zw8();
        DEFAULT_INSTANCE = zw8Var;
        mq6.g0(zw8.class, zw8Var);
    }

    private zw8() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllValues(Iterable<? extends eah> values) {
        ensureValuesIsMutable();
        d3.a(values, this.values_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addValues(eah value) {
        value.getClass();
        ensureValuesIsMutable();
        this.values_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValues() {
        this.values_ = mq6.w();
    }

    private void ensureValuesIsMutable() {
        bx7.l<eah> lVar = this.values_;
        if (lVar.isModifiable()) {
            return;
        }
        this.values_ = mq6.O(lVar);
    }

    public static zw8 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.m();
    }

    public static zw8 parseDelimitedFrom(InputStream input) throws IOException {
        return (zw8) mq6.R(DEFAULT_INSTANCE, input);
    }

    public static zw8 parseFrom(ByteBuffer data) throws i18 {
        return (zw8) mq6.Z(DEFAULT_INSTANCE, data);
    }

    public static z0c<zw8> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeValues(int index) {
        ensureValuesIsMutable();
        this.values_.remove(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValues(int index, eah value) {
        value.getClass();
        ensureValuesIsMutable();
        this.values_.set(index, value);
    }

    @Override // defpackage.cx8
    public eah getValues(int index) {
        return this.values_.get(index);
    }

    @Override // defpackage.cx8
    public int getValuesCount() {
        return this.values_.size();
    }

    @Override // defpackage.cx8
    public List<eah> getValuesList() {
        return this.values_;
    }

    public uah getValuesOrBuilder(int index) {
        return this.values_.get(index);
    }

    public List<? extends uah> getValuesOrBuilderList() {
        return this.values_;
    }

    @Override // defpackage.mq6
    public final Object q(mq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new zw8();
            case 2:
                return new b(aVar);
            case 3:
                return mq6.P(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"values_", eah.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0c<zw8> cVar = PARSER;
                if (cVar == null) {
                    synchronized (zw8.class) {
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

    public static b newBuilder(zw8 prototype) {
        return DEFAULT_INSTANCE.n(prototype);
    }

    public static zw8 parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (zw8) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static zw8 parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
        return (zw8) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static zw8 parseFrom(vi1 data) throws i18 {
        return (zw8) mq6.T(DEFAULT_INSTANCE, data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addValues(int index, eah value) {
        value.getClass();
        ensureValuesIsMutable();
        this.values_.add(index, value);
    }

    public static zw8 parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
        return (zw8) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static zw8 parseFrom(byte[] data) throws i18 {
        return (zw8) mq6.b0(DEFAULT_INSTANCE, data);
    }

    public static zw8 parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
        return (zw8) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static zw8 parseFrom(InputStream input) throws IOException {
        return (zw8) mq6.X(DEFAULT_INSTANCE, input);
    }

    public static zw8 parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (zw8) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static zw8 parseFrom(n42 input) throws IOException {
        return (zw8) mq6.V(DEFAULT_INSTANCE, input);
    }

    public static zw8 parseFrom(n42 input, q75 extensionRegistry) throws IOException {
        return (zw8) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
