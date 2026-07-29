package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class kv4 extends nq6<kv4, b> implements xv4 {
    private static final kv4 DEFAULT_INSTANCE;
    public static final int EDITION_FIELD_NUMBER = 6;
    public static final int ENUMVALUE_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile y0c<kv4> PARSER = null;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 4;
    public static final int SYNTAX_FIELD_NUMBER = 5;
    private int bitField0_;
    private k9f sourceContext_;
    private int syntax_;
    private String name_ = "";
    private cx7.k<fw4> enumvalue_ = nq6.x();
    private cx7.k<zpb> options_ = nq6.x();
    private String edition_ = "";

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

    public static final class b extends nq6.b<kv4, b> implements xv4 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllEnumvalue(Iterable<? extends fw4> values) {
            e();
            ((kv4) this.b).addAllEnumvalue(values);
            return this;
        }

        public b addAllOptions(Iterable<? extends zpb> values) {
            e();
            ((kv4) this.b).addAllOptions(values);
            return this;
        }

        public b addEnumvalue(fw4 value) {
            e();
            ((kv4) this.b).addEnumvalue(value);
            return this;
        }

        public b addOptions(zpb value) {
            e();
            ((kv4) this.b).addOptions(value);
            return this;
        }

        public b clearEdition() {
            e();
            ((kv4) this.b).clearEdition();
            return this;
        }

        public b clearEnumvalue() {
            e();
            ((kv4) this.b).clearEnumvalue();
            return this;
        }

        public b clearName() {
            e();
            ((kv4) this.b).clearName();
            return this;
        }

        public b clearOptions() {
            e();
            ((kv4) this.b).clearOptions();
            return this;
        }

        public b clearSourceContext() {
            e();
            ((kv4) this.b).clearSourceContext();
            return this;
        }

        public b clearSyntax() {
            e();
            ((kv4) this.b).clearSyntax();
            return this;
        }

        @Override // defpackage.xv4
        public String getEdition() {
            return ((kv4) this.b).getEdition();
        }

        @Override // defpackage.xv4
        public ui1 getEditionBytes() {
            return ((kv4) this.b).getEditionBytes();
        }

        @Override // defpackage.xv4
        public fw4 getEnumvalue(int index) {
            return ((kv4) this.b).getEnumvalue(index);
        }

        @Override // defpackage.xv4
        public int getEnumvalueCount() {
            return ((kv4) this.b).getEnumvalueCount();
        }

        @Override // defpackage.xv4
        public List<fw4> getEnumvalueList() {
            return Collections.unmodifiableList(((kv4) this.b).getEnumvalueList());
        }

        @Override // defpackage.xv4
        public String getName() {
            return ((kv4) this.b).getName();
        }

        @Override // defpackage.xv4
        public ui1 getNameBytes() {
            return ((kv4) this.b).getNameBytes();
        }

        @Override // defpackage.xv4
        public zpb getOptions(int index) {
            return ((kv4) this.b).getOptions(index);
        }

        @Override // defpackage.xv4
        public int getOptionsCount() {
            return ((kv4) this.b).getOptionsCount();
        }

        @Override // defpackage.xv4
        public List<zpb> getOptionsList() {
            return Collections.unmodifiableList(((kv4) this.b).getOptionsList());
        }

        @Override // defpackage.xv4
        public k9f getSourceContext() {
            return ((kv4) this.b).getSourceContext();
        }

        @Override // defpackage.xv4
        public stf getSyntax() {
            return ((kv4) this.b).getSyntax();
        }

        @Override // defpackage.xv4
        public int getSyntaxValue() {
            return ((kv4) this.b).getSyntaxValue();
        }

        @Override // defpackage.xv4
        public boolean hasSourceContext() {
            return ((kv4) this.b).hasSourceContext();
        }

        public b mergeSourceContext(k9f value) {
            e();
            ((kv4) this.b).mergeSourceContext(value);
            return this;
        }

        public b removeEnumvalue(int index) {
            e();
            ((kv4) this.b).removeEnumvalue(index);
            return this;
        }

        public b removeOptions(int index) {
            e();
            ((kv4) this.b).removeOptions(index);
            return this;
        }

        public b setEdition(String value) {
            e();
            ((kv4) this.b).setEdition(value);
            return this;
        }

        public b setEditionBytes(ui1 value) {
            e();
            ((kv4) this.b).setEditionBytes(value);
            return this;
        }

        public b setEnumvalue(int index, fw4 value) {
            e();
            ((kv4) this.b).setEnumvalue(index, value);
            return this;
        }

        public b setName(String value) {
            e();
            ((kv4) this.b).setName(value);
            return this;
        }

        public b setNameBytes(ui1 value) {
            e();
            ((kv4) this.b).setNameBytes(value);
            return this;
        }

        public b setOptions(int index, zpb value) {
            e();
            ((kv4) this.b).setOptions(index, value);
            return this;
        }

        public b setSourceContext(k9f value) {
            e();
            ((kv4) this.b).setSourceContext(value);
            return this;
        }

        public b setSyntax(stf value) {
            e();
            ((kv4) this.b).setSyntax(value);
            return this;
        }

        public b setSyntaxValue(int value) {
            e();
            ((kv4) this.b).setSyntaxValue(value);
            return this;
        }

        private b() {
            super(kv4.DEFAULT_INSTANCE);
        }

        public b addEnumvalue(int index, fw4 value) {
            e();
            ((kv4) this.b).addEnumvalue(index, value);
            return this;
        }

        public b addOptions(int index, zpb value) {
            e();
            ((kv4) this.b).addOptions(index, value);
            return this;
        }

        public b setEnumvalue(int index, fw4.b builderForValue) {
            e();
            ((kv4) this.b).setEnumvalue(index, builderForValue.build());
            return this;
        }

        public b setOptions(int index, zpb.b builderForValue) {
            e();
            ((kv4) this.b).setOptions(index, builderForValue.build());
            return this;
        }

        public b setSourceContext(k9f.b builderForValue) {
            e();
            ((kv4) this.b).setSourceContext(builderForValue.build());
            return this;
        }

        public b addEnumvalue(fw4.b builderForValue) {
            e();
            ((kv4) this.b).addEnumvalue(builderForValue.build());
            return this;
        }

        public b addOptions(zpb.b builderForValue) {
            e();
            ((kv4) this.b).addOptions(builderForValue.build());
            return this;
        }

        public b addEnumvalue(int index, fw4.b builderForValue) {
            e();
            ((kv4) this.b).addEnumvalue(index, builderForValue.build());
            return this;
        }

        public b addOptions(int index, zpb.b builderForValue) {
            e();
            ((kv4) this.b).addOptions(index, builderForValue.build());
            return this;
        }
    }

    static {
        kv4 kv4Var = new kv4();
        DEFAULT_INSTANCE = kv4Var;
        nq6.h0(kv4.class, kv4Var);
    }

    private kv4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllEnumvalue(Iterable<? extends fw4> values) {
        ensureEnumvalueIsMutable();
        e3.b(values, this.enumvalue_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllOptions(Iterable<? extends zpb> values) {
        ensureOptionsIsMutable();
        e3.b(values, this.options_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEnumvalue(fw4 value) {
        value.getClass();
        ensureEnumvalueIsMutable();
        this.enumvalue_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOptions(zpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEdition() {
        this.edition_ = getDefaultInstance().getEdition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEnumvalue() {
        this.enumvalue_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOptions() {
        this.options_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSourceContext() {
        this.sourceContext_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSyntax() {
        this.syntax_ = 0;
    }

    private void ensureEnumvalueIsMutable() {
        cx7.k<fw4> kVar = this.enumvalue_;
        if (kVar.isModifiable()) {
            return;
        }
        this.enumvalue_ = nq6.P(kVar);
    }

    private void ensureOptionsIsMutable() {
        cx7.k<zpb> kVar = this.options_;
        if (kVar.isModifiable()) {
            return;
        }
        this.options_ = nq6.P(kVar);
    }

    public static kv4 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeSourceContext(k9f value) {
        value.getClass();
        k9f k9fVar = this.sourceContext_;
        if (k9fVar == null || k9fVar == k9f.getDefaultInstance()) {
            this.sourceContext_ = value;
        } else {
            this.sourceContext_ = k9f.newBuilder(this.sourceContext_).mergeFrom(value).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static kv4 parseDelimitedFrom(InputStream input) throws IOException {
        return (kv4) nq6.S(DEFAULT_INSTANCE, input);
    }

    public static kv4 parseFrom(ByteBuffer data) throws j18 {
        return (kv4) nq6.a0(DEFAULT_INSTANCE, data);
    }

    public static y0c<kv4> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeEnumvalue(int index) {
        ensureEnumvalueIsMutable();
        this.enumvalue_.remove(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeOptions(int index) {
        ensureOptionsIsMutable();
        this.options_.remove(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEdition(String value) {
        value.getClass();
        this.edition_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEditionBytes(ui1 value) {
        e3.c(value);
        this.edition_ = value.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEnumvalue(int index, fw4 value) {
        value.getClass();
        ensureEnumvalueIsMutable();
        this.enumvalue_.set(index, value);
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
    public void setOptions(int index, zpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.set(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSourceContext(k9f value) {
        value.getClass();
        this.sourceContext_ = value;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSyntax(stf value) {
        this.syntax_ = value.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSyntaxValue(int value) {
        this.syntax_ = value;
    }

    @Override // defpackage.xv4
    public String getEdition() {
        return this.edition_;
    }

    @Override // defpackage.xv4
    public ui1 getEditionBytes() {
        return ui1.copyFromUtf8(this.edition_);
    }

    @Override // defpackage.xv4
    public fw4 getEnumvalue(int index) {
        return this.enumvalue_.get(index);
    }

    @Override // defpackage.xv4
    public int getEnumvalueCount() {
        return this.enumvalue_.size();
    }

    @Override // defpackage.xv4
    public List<fw4> getEnumvalueList() {
        return this.enumvalue_;
    }

    public gw4 getEnumvalueOrBuilder(int index) {
        return this.enumvalue_.get(index);
    }

    public List<? extends gw4> getEnumvalueOrBuilderList() {
        return this.enumvalue_;
    }

    @Override // defpackage.xv4
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.xv4
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.xv4
    public zpb getOptions(int index) {
        return this.options_.get(index);
    }

    @Override // defpackage.xv4
    public int getOptionsCount() {
        return this.options_.size();
    }

    @Override // defpackage.xv4
    public List<zpb> getOptionsList() {
        return this.options_;
    }

    public aqb getOptionsOrBuilder(int index) {
        return this.options_.get(index);
    }

    public List<? extends aqb> getOptionsOrBuilderList() {
        return this.options_;
    }

    @Override // defpackage.xv4
    public k9f getSourceContext() {
        k9f k9fVar = this.sourceContext_;
        return k9fVar == null ? k9f.getDefaultInstance() : k9fVar;
    }

    @Override // defpackage.xv4
    public stf getSyntax() {
        stf stfVarForNumber = stf.forNumber(this.syntax_);
        return stfVarForNumber == null ? stf.UNRECOGNIZED : stfVarForNumber;
    }

    @Override // defpackage.xv4
    public int getSyntaxValue() {
        return this.syntax_;
    }

    @Override // defpackage.xv4
    public boolean hasSourceContext() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new kv4();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001Ȉ\u0002\u001b\u0003\u001b\u0004ဉ\u0000\u0005\f\u0006Ȉ", new Object[]{"bitField0_", "name_", "enumvalue_", fw4.class, "options_", zpb.class, "sourceContext_", "syntax_", "edition_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<kv4> cVar = PARSER;
                if (cVar == null) {
                    synchronized (kv4.class) {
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

    public static b newBuilder(kv4 prototype) {
        return DEFAULT_INSTANCE.o(prototype);
    }

    public static kv4 parseDelimitedFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (kv4) nq6.T(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static kv4 parseFrom(ByteBuffer data, r75 extensionRegistry) throws j18 {
        return (kv4) nq6.b0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static kv4 parseFrom(ui1 data) throws j18 {
        return (kv4) nq6.U(DEFAULT_INSTANCE, data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEnumvalue(int index, fw4 value) {
        value.getClass();
        ensureEnumvalueIsMutable();
        this.enumvalue_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOptions(int index, zpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.add(index, value);
    }

    public static kv4 parseFrom(ui1 data, r75 extensionRegistry) throws j18 {
        return (kv4) nq6.V(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static kv4 parseFrom(byte[] data) throws j18 {
        return (kv4) nq6.c0(DEFAULT_INSTANCE, data);
    }

    public static kv4 parseFrom(byte[] data, r75 extensionRegistry) throws j18 {
        return (kv4) nq6.d0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static kv4 parseFrom(InputStream input) throws IOException {
        return (kv4) nq6.Y(DEFAULT_INSTANCE, input);
    }

    public static kv4 parseFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (kv4) nq6.Z(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static kv4 parseFrom(o42 input) throws IOException {
        return (kv4) nq6.W(DEFAULT_INSTANCE, input);
    }

    public static kv4 parseFrom(o42 input, r75 extensionRegistry) throws IOException {
        return (kv4) nq6.X(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
