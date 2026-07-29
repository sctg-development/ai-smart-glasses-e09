package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class fw4 extends nq6<fw4, b> implements gw4 {
    private static final fw4 DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int NUMBER_FIELD_NUMBER = 2;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile y0c<fw4> PARSER;
    private int number_;
    private String name_ = "";
    private cx7.k<zpb> options_ = nq6.x();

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

    public static final class b extends nq6.b<fw4, b> implements gw4 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllOptions(Iterable<? extends zpb> values) {
            e();
            ((fw4) this.b).addAllOptions(values);
            return this;
        }

        public b addOptions(zpb value) {
            e();
            ((fw4) this.b).addOptions(value);
            return this;
        }

        public b clearName() {
            e();
            ((fw4) this.b).clearName();
            return this;
        }

        public b clearNumber() {
            e();
            ((fw4) this.b).clearNumber();
            return this;
        }

        public b clearOptions() {
            e();
            ((fw4) this.b).clearOptions();
            return this;
        }

        @Override // defpackage.gw4
        public String getName() {
            return ((fw4) this.b).getName();
        }

        @Override // defpackage.gw4
        public ui1 getNameBytes() {
            return ((fw4) this.b).getNameBytes();
        }

        @Override // defpackage.gw4
        public int getNumber() {
            return ((fw4) this.b).getNumber();
        }

        @Override // defpackage.gw4
        public zpb getOptions(int index) {
            return ((fw4) this.b).getOptions(index);
        }

        @Override // defpackage.gw4
        public int getOptionsCount() {
            return ((fw4) this.b).getOptionsCount();
        }

        @Override // defpackage.gw4
        public List<zpb> getOptionsList() {
            return Collections.unmodifiableList(((fw4) this.b).getOptionsList());
        }

        public b removeOptions(int index) {
            e();
            ((fw4) this.b).removeOptions(index);
            return this;
        }

        public b setName(String value) {
            e();
            ((fw4) this.b).setName(value);
            return this;
        }

        public b setNameBytes(ui1 value) {
            e();
            ((fw4) this.b).setNameBytes(value);
            return this;
        }

        public b setNumber(int value) {
            e();
            ((fw4) this.b).setNumber(value);
            return this;
        }

        public b setOptions(int index, zpb value) {
            e();
            ((fw4) this.b).setOptions(index, value);
            return this;
        }

        private b() {
            super(fw4.DEFAULT_INSTANCE);
        }

        public b addOptions(int index, zpb value) {
            e();
            ((fw4) this.b).addOptions(index, value);
            return this;
        }

        public b setOptions(int index, zpb.b builderForValue) {
            e();
            ((fw4) this.b).setOptions(index, builderForValue.build());
            return this;
        }

        public b addOptions(zpb.b builderForValue) {
            e();
            ((fw4) this.b).addOptions(builderForValue.build());
            return this;
        }

        public b addOptions(int index, zpb.b builderForValue) {
            e();
            ((fw4) this.b).addOptions(index, builderForValue.build());
            return this;
        }
    }

    static {
        fw4 fw4Var = new fw4();
        DEFAULT_INSTANCE = fw4Var;
        nq6.h0(fw4.class, fw4Var);
    }

    private fw4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllOptions(Iterable<? extends zpb> values) {
        ensureOptionsIsMutable();
        e3.b(values, this.options_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOptions(zpb value) {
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
        this.options_ = nq6.x();
    }

    private void ensureOptionsIsMutable() {
        cx7.k<zpb> kVar = this.options_;
        if (kVar.isModifiable()) {
            return;
        }
        this.options_ = nq6.P(kVar);
    }

    public static fw4 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static fw4 parseDelimitedFrom(InputStream input) throws IOException {
        return (fw4) nq6.S(DEFAULT_INSTANCE, input);
    }

    public static fw4 parseFrom(ByteBuffer data) throws j18 {
        return (fw4) nq6.a0(DEFAULT_INSTANCE, data);
    }

    public static y0c<fw4> parser() {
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
    public void setNameBytes(ui1 value) {
        e3.c(value);
        this.name_ = value.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNumber(int value) {
        this.number_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOptions(int index, zpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.set(index, value);
    }

    @Override // defpackage.gw4
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.gw4
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.gw4
    public int getNumber() {
        return this.number_;
    }

    @Override // defpackage.gw4
    public zpb getOptions(int index) {
        return this.options_.get(index);
    }

    @Override // defpackage.gw4
    public int getOptionsCount() {
        return this.options_.size();
    }

    @Override // defpackage.gw4
    public List<zpb> getOptionsList() {
        return this.options_;
    }

    public aqb getOptionsOrBuilder(int index) {
        return this.options_.get(index);
    }

    public List<? extends aqb> getOptionsOrBuilderList() {
        return this.options_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new fw4();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002\u0004\u0003\u001b", new Object[]{"name_", "number_", "options_", zpb.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<fw4> cVar = PARSER;
                if (cVar == null) {
                    synchronized (fw4.class) {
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

    public static b newBuilder(fw4 prototype) {
        return DEFAULT_INSTANCE.o(prototype);
    }

    public static fw4 parseDelimitedFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (fw4) nq6.T(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static fw4 parseFrom(ByteBuffer data, r75 extensionRegistry) throws j18 {
        return (fw4) nq6.b0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static fw4 parseFrom(ui1 data) throws j18 {
        return (fw4) nq6.U(DEFAULT_INSTANCE, data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOptions(int index, zpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.add(index, value);
    }

    public static fw4 parseFrom(ui1 data, r75 extensionRegistry) throws j18 {
        return (fw4) nq6.V(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static fw4 parseFrom(byte[] data) throws j18 {
        return (fw4) nq6.c0(DEFAULT_INSTANCE, data);
    }

    public static fw4 parseFrom(byte[] data, r75 extensionRegistry) throws j18 {
        return (fw4) nq6.d0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static fw4 parseFrom(InputStream input) throws IOException {
        return (fw4) nq6.Y(DEFAULT_INSTANCE, input);
    }

    public static fw4 parseFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (fw4) nq6.Z(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static fw4 parseFrom(o42 input) throws IOException {
        return (fw4) nq6.W(DEFAULT_INSTANCE, input);
    }

    public static fw4 parseFrom(o42 input, r75 extensionRegistry) throws IOException {
        return (fw4) nq6.X(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
