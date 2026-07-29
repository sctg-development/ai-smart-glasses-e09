package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class g00 extends nq6<g00, b> implements c10 {
    private static final g00 DEFAULT_INSTANCE;
    public static final int METHODS_FIELD_NUMBER = 2;
    public static final int MIXINS_FIELD_NUMBER = 6;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile y0c<g00> PARSER = null;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    public static final int SYNTAX_FIELD_NUMBER = 7;
    public static final int VERSION_FIELD_NUMBER = 4;
    private int bitField0_;
    private k9f sourceContext_;
    private int syntax_;
    private String name_ = "";
    private cx7.k<fea> methods_ = nq6.x();
    private cx7.k<zpb> options_ = nq6.x();
    private String version_ = "";
    private cx7.k<aga> mixins_ = nq6.x();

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

    public static final class b extends nq6.b<g00, b> implements c10 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllMethods(Iterable<? extends fea> values) {
            e();
            ((g00) this.b).addAllMethods(values);
            return this;
        }

        public b addAllMixins(Iterable<? extends aga> values) {
            e();
            ((g00) this.b).addAllMixins(values);
            return this;
        }

        public b addAllOptions(Iterable<? extends zpb> values) {
            e();
            ((g00) this.b).addAllOptions(values);
            return this;
        }

        public b addMethods(fea value) {
            e();
            ((g00) this.b).addMethods(value);
            return this;
        }

        public b addMixins(aga value) {
            e();
            ((g00) this.b).addMixins(value);
            return this;
        }

        public b addOptions(zpb value) {
            e();
            ((g00) this.b).addOptions(value);
            return this;
        }

        public b clearMethods() {
            e();
            ((g00) this.b).clearMethods();
            return this;
        }

        public b clearMixins() {
            e();
            ((g00) this.b).clearMixins();
            return this;
        }

        public b clearName() {
            e();
            ((g00) this.b).clearName();
            return this;
        }

        public b clearOptions() {
            e();
            ((g00) this.b).clearOptions();
            return this;
        }

        public b clearSourceContext() {
            e();
            ((g00) this.b).clearSourceContext();
            return this;
        }

        public b clearSyntax() {
            e();
            ((g00) this.b).clearSyntax();
            return this;
        }

        public b clearVersion() {
            e();
            ((g00) this.b).clearVersion();
            return this;
        }

        @Override // defpackage.c10
        public fea getMethods(int index) {
            return ((g00) this.b).getMethods(index);
        }

        @Override // defpackage.c10
        public int getMethodsCount() {
            return ((g00) this.b).getMethodsCount();
        }

        @Override // defpackage.c10
        public List<fea> getMethodsList() {
            return Collections.unmodifiableList(((g00) this.b).getMethodsList());
        }

        @Override // defpackage.c10
        public aga getMixins(int index) {
            return ((g00) this.b).getMixins(index);
        }

        @Override // defpackage.c10
        public int getMixinsCount() {
            return ((g00) this.b).getMixinsCount();
        }

        @Override // defpackage.c10
        public List<aga> getMixinsList() {
            return Collections.unmodifiableList(((g00) this.b).getMixinsList());
        }

        @Override // defpackage.c10
        public String getName() {
            return ((g00) this.b).getName();
        }

        @Override // defpackage.c10
        public ui1 getNameBytes() {
            return ((g00) this.b).getNameBytes();
        }

        @Override // defpackage.c10
        public zpb getOptions(int index) {
            return ((g00) this.b).getOptions(index);
        }

        @Override // defpackage.c10
        public int getOptionsCount() {
            return ((g00) this.b).getOptionsCount();
        }

        @Override // defpackage.c10
        public List<zpb> getOptionsList() {
            return Collections.unmodifiableList(((g00) this.b).getOptionsList());
        }

        @Override // defpackage.c10
        public k9f getSourceContext() {
            return ((g00) this.b).getSourceContext();
        }

        @Override // defpackage.c10
        public stf getSyntax() {
            return ((g00) this.b).getSyntax();
        }

        @Override // defpackage.c10
        public int getSyntaxValue() {
            return ((g00) this.b).getSyntaxValue();
        }

        @Override // defpackage.c10
        public String getVersion() {
            return ((g00) this.b).getVersion();
        }

        @Override // defpackage.c10
        public ui1 getVersionBytes() {
            return ((g00) this.b).getVersionBytes();
        }

        @Override // defpackage.c10
        public boolean hasSourceContext() {
            return ((g00) this.b).hasSourceContext();
        }

        public b mergeSourceContext(k9f value) {
            e();
            ((g00) this.b).mergeSourceContext(value);
            return this;
        }

        public b removeMethods(int index) {
            e();
            ((g00) this.b).removeMethods(index);
            return this;
        }

        public b removeMixins(int index) {
            e();
            ((g00) this.b).removeMixins(index);
            return this;
        }

        public b removeOptions(int index) {
            e();
            ((g00) this.b).removeOptions(index);
            return this;
        }

        public b setMethods(int index, fea value) {
            e();
            ((g00) this.b).setMethods(index, value);
            return this;
        }

        public b setMixins(int index, aga value) {
            e();
            ((g00) this.b).setMixins(index, value);
            return this;
        }

        public b setName(String value) {
            e();
            ((g00) this.b).setName(value);
            return this;
        }

        public b setNameBytes(ui1 value) {
            e();
            ((g00) this.b).setNameBytes(value);
            return this;
        }

        public b setOptions(int index, zpb value) {
            e();
            ((g00) this.b).setOptions(index, value);
            return this;
        }

        public b setSourceContext(k9f value) {
            e();
            ((g00) this.b).setSourceContext(value);
            return this;
        }

        public b setSyntax(stf value) {
            e();
            ((g00) this.b).setSyntax(value);
            return this;
        }

        public b setSyntaxValue(int value) {
            e();
            ((g00) this.b).setSyntaxValue(value);
            return this;
        }

        public b setVersion(String value) {
            e();
            ((g00) this.b).setVersion(value);
            return this;
        }

        public b setVersionBytes(ui1 value) {
            e();
            ((g00) this.b).setVersionBytes(value);
            return this;
        }

        private b() {
            super(g00.DEFAULT_INSTANCE);
        }

        public b addMethods(int index, fea value) {
            e();
            ((g00) this.b).addMethods(index, value);
            return this;
        }

        public b addMixins(int index, aga value) {
            e();
            ((g00) this.b).addMixins(index, value);
            return this;
        }

        public b addOptions(int index, zpb value) {
            e();
            ((g00) this.b).addOptions(index, value);
            return this;
        }

        public b setMethods(int index, fea.b builderForValue) {
            e();
            ((g00) this.b).setMethods(index, builderForValue.build());
            return this;
        }

        public b setMixins(int index, aga.b builderForValue) {
            e();
            ((g00) this.b).setMixins(index, builderForValue.build());
            return this;
        }

        public b setOptions(int index, zpb.b builderForValue) {
            e();
            ((g00) this.b).setOptions(index, builderForValue.build());
            return this;
        }

        public b setSourceContext(k9f.b builderForValue) {
            e();
            ((g00) this.b).setSourceContext(builderForValue.build());
            return this;
        }

        public b addMethods(fea.b builderForValue) {
            e();
            ((g00) this.b).addMethods(builderForValue.build());
            return this;
        }

        public b addMixins(aga.b builderForValue) {
            e();
            ((g00) this.b).addMixins(builderForValue.build());
            return this;
        }

        public b addOptions(zpb.b builderForValue) {
            e();
            ((g00) this.b).addOptions(builderForValue.build());
            return this;
        }

        public b addMethods(int index, fea.b builderForValue) {
            e();
            ((g00) this.b).addMethods(index, builderForValue.build());
            return this;
        }

        public b addMixins(int index, aga.b builderForValue) {
            e();
            ((g00) this.b).addMixins(index, builderForValue.build());
            return this;
        }

        public b addOptions(int index, zpb.b builderForValue) {
            e();
            ((g00) this.b).addOptions(index, builderForValue.build());
            return this;
        }
    }

    static {
        g00 g00Var = new g00();
        DEFAULT_INSTANCE = g00Var;
        nq6.h0(g00.class, g00Var);
    }

    private g00() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllMethods(Iterable<? extends fea> values) {
        ensureMethodsIsMutable();
        e3.b(values, this.methods_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllMixins(Iterable<? extends aga> values) {
        ensureMixinsIsMutable();
        e3.b(values, this.mixins_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllOptions(Iterable<? extends zpb> values) {
        ensureOptionsIsMutable();
        e3.b(values, this.options_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMethods(fea value) {
        value.getClass();
        ensureMethodsIsMutable();
        this.methods_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMixins(aga value) {
        value.getClass();
        ensureMixinsIsMutable();
        this.mixins_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOptions(zpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMethods() {
        this.methods_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMixins() {
        this.mixins_ = nq6.x();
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

    /* JADX INFO: Access modifiers changed from: private */
    public void clearVersion() {
        this.version_ = getDefaultInstance().getVersion();
    }

    private void ensureMethodsIsMutable() {
        cx7.k<fea> kVar = this.methods_;
        if (kVar.isModifiable()) {
            return;
        }
        this.methods_ = nq6.P(kVar);
    }

    private void ensureMixinsIsMutable() {
        cx7.k<aga> kVar = this.mixins_;
        if (kVar.isModifiable()) {
            return;
        }
        this.mixins_ = nq6.P(kVar);
    }

    private void ensureOptionsIsMutable() {
        cx7.k<zpb> kVar = this.options_;
        if (kVar.isModifiable()) {
            return;
        }
        this.options_ = nq6.P(kVar);
    }

    public static g00 getDefaultInstance() {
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

    public static g00 parseDelimitedFrom(InputStream input) throws IOException {
        return (g00) nq6.S(DEFAULT_INSTANCE, input);
    }

    public static g00 parseFrom(ByteBuffer data) throws j18 {
        return (g00) nq6.a0(DEFAULT_INSTANCE, data);
    }

    public static y0c<g00> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeMethods(int index) {
        ensureMethodsIsMutable();
        this.methods_.remove(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeMixins(int index) {
        ensureMixinsIsMutable();
        this.mixins_.remove(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeOptions(int index) {
        ensureOptionsIsMutable();
        this.options_.remove(index);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMethods(int index, fea value) {
        value.getClass();
        ensureMethodsIsMutable();
        this.methods_.set(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMixins(int index, aga value) {
        value.getClass();
        ensureMixinsIsMutable();
        this.mixins_.set(index, value);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void setVersion(String value) {
        value.getClass();
        this.version_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setVersionBytes(ui1 value) {
        e3.c(value);
        this.version_ = value.toStringUtf8();
    }

    @Override // defpackage.c10
    public fea getMethods(int index) {
        return this.methods_.get(index);
    }

    @Override // defpackage.c10
    public int getMethodsCount() {
        return this.methods_.size();
    }

    @Override // defpackage.c10
    public List<fea> getMethodsList() {
        return this.methods_;
    }

    public jea getMethodsOrBuilder(int index) {
        return this.methods_.get(index);
    }

    public List<? extends jea> getMethodsOrBuilderList() {
        return this.methods_;
    }

    @Override // defpackage.c10
    public aga getMixins(int index) {
        return this.mixins_.get(index);
    }

    @Override // defpackage.c10
    public int getMixinsCount() {
        return this.mixins_.size();
    }

    @Override // defpackage.c10
    public List<aga> getMixinsList() {
        return this.mixins_;
    }

    public bga getMixinsOrBuilder(int index) {
        return this.mixins_.get(index);
    }

    public List<? extends bga> getMixinsOrBuilderList() {
        return this.mixins_;
    }

    @Override // defpackage.c10
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.c10
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.c10
    public zpb getOptions(int index) {
        return this.options_.get(index);
    }

    @Override // defpackage.c10
    public int getOptionsCount() {
        return this.options_.size();
    }

    @Override // defpackage.c10
    public List<zpb> getOptionsList() {
        return this.options_;
    }

    public aqb getOptionsOrBuilder(int index) {
        return this.options_.get(index);
    }

    public List<? extends aqb> getOptionsOrBuilderList() {
        return this.options_;
    }

    @Override // defpackage.c10
    public k9f getSourceContext() {
        k9f k9fVar = this.sourceContext_;
        return k9fVar == null ? k9f.getDefaultInstance() : k9fVar;
    }

    @Override // defpackage.c10
    public stf getSyntax() {
        stf stfVarForNumber = stf.forNumber(this.syntax_);
        return stfVarForNumber == null ? stf.UNRECOGNIZED : stfVarForNumber;
    }

    @Override // defpackage.c10
    public int getSyntaxValue() {
        return this.syntax_;
    }

    @Override // defpackage.c10
    public String getVersion() {
        return this.version_;
    }

    @Override // defpackage.c10
    public ui1 getVersionBytes() {
        return ui1.copyFromUtf8(this.version_);
    }

    @Override // defpackage.c10
    public boolean hasSourceContext() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new g00();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0003\u0000\u0001Ȉ\u0002\u001b\u0003\u001b\u0004Ȉ\u0005ဉ\u0000\u0006\u001b\u0007\f", new Object[]{"bitField0_", "name_", "methods_", fea.class, "options_", zpb.class, "version_", "sourceContext_", "mixins_", aga.class, "syntax_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<g00> cVar = PARSER;
                if (cVar == null) {
                    synchronized (g00.class) {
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

    public static b newBuilder(g00 prototype) {
        return DEFAULT_INSTANCE.o(prototype);
    }

    public static g00 parseDelimitedFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (g00) nq6.T(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static g00 parseFrom(ByteBuffer data, r75 extensionRegistry) throws j18 {
        return (g00) nq6.b0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static g00 parseFrom(ui1 data) throws j18 {
        return (g00) nq6.U(DEFAULT_INSTANCE, data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMethods(int index, fea value) {
        value.getClass();
        ensureMethodsIsMutable();
        this.methods_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMixins(int index, aga value) {
        value.getClass();
        ensureMixinsIsMutable();
        this.mixins_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOptions(int index, zpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.add(index, value);
    }

    public static g00 parseFrom(ui1 data, r75 extensionRegistry) throws j18 {
        return (g00) nq6.V(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static g00 parseFrom(byte[] data) throws j18 {
        return (g00) nq6.c0(DEFAULT_INSTANCE, data);
    }

    public static g00 parseFrom(byte[] data, r75 extensionRegistry) throws j18 {
        return (g00) nq6.d0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static g00 parseFrom(InputStream input) throws IOException {
        return (g00) nq6.Y(DEFAULT_INSTANCE, input);
    }

    public static g00 parseFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (g00) nq6.Z(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static g00 parseFrom(o42 input) throws IOException {
        return (g00) nq6.W(DEFAULT_INSTANCE, input);
    }

    public static g00 parseFrom(o42 input, r75 extensionRegistry) throws IOException {
        return (g00) nq6.X(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
