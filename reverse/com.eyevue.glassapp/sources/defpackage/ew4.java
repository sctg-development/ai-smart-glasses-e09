package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ew4 extends mq6<ew4, b> implements hw4 {
    private static final ew4 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int NUMBER_FIELD_NUMBER = 2;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile z0c<ew4> PARSER;
    private int number_;
    private String name_ = "";
    private bx7.l<xpb> options_ = mq6.w();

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

    public static final class b extends mq6.b<ew4, b> implements hw4 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllOptions(Iterable<? extends xpb> values) {
            e();
            ((ew4) this.b).addAllOptions(values);
            return this;
        }

        public b addOptions(xpb value) {
            e();
            ((ew4) this.b).addOptions(value);
            return this;
        }

        public b clearName() {
            e();
            ((ew4) this.b).clearName();
            return this;
        }

        public b clearNumber() {
            e();
            ((ew4) this.b).clearNumber();
            return this;
        }

        public b clearOptions() {
            e();
            ((ew4) this.b).clearOptions();
            return this;
        }

        @Override // defpackage.hw4
        public String getName() {
            return ((ew4) this.b).getName();
        }

        @Override // defpackage.hw4
        public vi1 getNameBytes() {
            return ((ew4) this.b).getNameBytes();
        }

        @Override // defpackage.hw4
        public int getNumber() {
            return ((ew4) this.b).getNumber();
        }

        @Override // defpackage.hw4
        public xpb getOptions(int index) {
            return ((ew4) this.b).getOptions(index);
        }

        @Override // defpackage.hw4
        public int getOptionsCount() {
            return ((ew4) this.b).getOptionsCount();
        }

        @Override // defpackage.hw4
        public List<xpb> getOptionsList() {
            return Collections.unmodifiableList(((ew4) this.b).getOptionsList());
        }

        public b removeOptions(int index) {
            e();
            ((ew4) this.b).removeOptions(index);
            return this;
        }

        public b setName(String value) {
            e();
            ((ew4) this.b).setName(value);
            return this;
        }

        public b setNameBytes(vi1 value) {
            e();
            ((ew4) this.b).setNameBytes(value);
            return this;
        }

        public b setNumber(int value) {
            e();
            ((ew4) this.b).setNumber(value);
            return this;
        }

        public b setOptions(int index, xpb value) {
            e();
            ((ew4) this.b).setOptions(index, value);
            return this;
        }

        private b() {
            super(ew4.DEFAULT_INSTANCE);
        }

        public b addOptions(int index, xpb value) {
            e();
            ((ew4) this.b).addOptions(index, value);
            return this;
        }

        public b setOptions(int index, xpb.b builderForValue) {
            e();
            ((ew4) this.b).setOptions(index, builderForValue.build());
            return this;
        }

        public b addOptions(xpb.b builderForValue) {
            e();
            ((ew4) this.b).addOptions(builderForValue.build());
            return this;
        }

        public b addOptions(int index, xpb.b builderForValue) {
            e();
            ((ew4) this.b).addOptions(index, builderForValue.build());
            return this;
        }
    }

    static {
        ew4 ew4Var = new ew4();
        DEFAULT_INSTANCE = ew4Var;
        mq6.g0(ew4.class, ew4Var);
    }

    private ew4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllOptions(Iterable<? extends xpb> values) {
        ensureOptionsIsMutable();
        d3.a(values, this.options_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOptions(xpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNumber() {
        this.number_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOptions() {
        this.options_ = mq6.w();
    }

    private void ensureOptionsIsMutable() {
        bx7.l<xpb> lVar = this.options_;
        if (lVar.isModifiable()) {
            return;
        }
        this.options_ = mq6.O(lVar);
    }

    public static ew4 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.m();
    }

    public static ew4 parseDelimitedFrom(InputStream input) throws IOException {
        return (ew4) mq6.R(DEFAULT_INSTANCE, input);
    }

    public static ew4 parseFrom(ByteBuffer data) throws i18 {
        return (ew4) mq6.Z(DEFAULT_INSTANCE, data);
    }

    public static z0c<ew4> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeOptions(int index) {
        ensureOptionsIsMutable();
        this.options_.remove(index);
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
    public void setNumber(int value) {
        this.number_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOptions(int index, xpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.set(index, value);
    }

    @Override // defpackage.hw4
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.hw4
    public vi1 getNameBytes() {
        return vi1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.hw4
    public int getNumber() {
        return this.number_;
    }

    @Override // defpackage.hw4
    public xpb getOptions(int index) {
        return this.options_.get(index);
    }

    @Override // defpackage.hw4
    public int getOptionsCount() {
        return this.options_.size();
    }

    @Override // defpackage.hw4
    public List<xpb> getOptionsList() {
        return this.options_;
    }

    public bqb getOptionsOrBuilder(int index) {
        return this.options_.get(index);
    }

    public List<? extends bqb> getOptionsOrBuilderList() {
        return this.options_;
    }

    @Override // defpackage.mq6
    public final Object q(mq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new ew4();
            case 2:
                return new b(aVar);
            case 3:
                return mq6.P(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u0004\u0003\u001b", new Object[]{"name_", "number_", "options_", xpb.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0c<ew4> cVar = PARSER;
                if (cVar == null) {
                    synchronized (ew4.class) {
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

    public static b newBuilder(ew4 prototype) {
        return DEFAULT_INSTANCE.n(prototype);
    }

    public static ew4 parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (ew4) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static ew4 parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
        return (ew4) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static ew4 parseFrom(vi1 data) throws i18 {
        return (ew4) mq6.T(DEFAULT_INSTANCE, data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOptions(int index, xpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.add(index, value);
    }

    public static ew4 parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
        return (ew4) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static ew4 parseFrom(byte[] data) throws i18 {
        return (ew4) mq6.b0(DEFAULT_INSTANCE, data);
    }

    public static ew4 parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
        return (ew4) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static ew4 parseFrom(InputStream input) throws IOException {
        return (ew4) mq6.X(DEFAULT_INSTANCE, input);
    }

    public static ew4 parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (ew4) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static ew4 parseFrom(n42 input) throws IOException {
        return (ew4) mq6.V(DEFAULT_INSTANCE, input);
    }

    public static ew4 parseFrom(n42 input, q75 extensionRegistry) throws IOException {
        return (ew4) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
