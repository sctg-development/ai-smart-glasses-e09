package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class d00 extends mq6<d00, b> implements d10 {
    private static final d00 DEFAULT_INSTANCE;
    public static final int METHODS_FIELD_NUMBER = 2;
    public static final int MIXINS_FIELD_NUMBER = 6;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile z0c<d00> PARSER = null;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    public static final int SYNTAX_FIELD_NUMBER = 7;
    public static final int VERSION_FIELD_NUMBER = 4;
    private int bitField0_;
    private j9f sourceContext_;
    private int syntax_;
    private String name_ = "";
    private bx7.l<eea> methods_ = mq6.w();
    private bx7.l<xpb> options_ = mq6.w();
    private String version_ = "";
    private bx7.l<zfa> mixins_ = mq6.w();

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

    public static final class b extends mq6.b<d00, b> implements d10 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllMethods(Iterable<? extends eea> values) {
            e();
            ((d00) this.b).addAllMethods(values);
            return this;
        }

        public b addAllMixins(Iterable<? extends zfa> values) {
            e();
            ((d00) this.b).addAllMixins(values);
            return this;
        }

        public b addAllOptions(Iterable<? extends xpb> values) {
            e();
            ((d00) this.b).addAllOptions(values);
            return this;
        }

        public b addMethods(eea value) {
            e();
            ((d00) this.b).addMethods(value);
            return this;
        }

        public b addMixins(zfa value) {
            e();
            ((d00) this.b).addMixins(value);
            return this;
        }

        public b addOptions(xpb value) {
            e();
            ((d00) this.b).addOptions(value);
            return this;
        }

        public b clearMethods() {
            e();
            ((d00) this.b).clearMethods();
            return this;
        }

        public b clearMixins() {
            e();
            ((d00) this.b).clearMixins();
            return this;
        }

        public b clearName() {
            e();
            ((d00) this.b).clearName();
            return this;
        }

        public b clearOptions() {
            e();
            ((d00) this.b).clearOptions();
            return this;
        }

        public b clearSourceContext() {
            e();
            ((d00) this.b).clearSourceContext();
            return this;
        }

        public b clearSyntax() {
            e();
            ((d00) this.b).clearSyntax();
            return this;
        }

        public b clearVersion() {
            e();
            ((d00) this.b).clearVersion();
            return this;
        }

        @Override // defpackage.d10
        public eea getMethods(int index) {
            return ((d00) this.b).getMethods(index);
        }

        @Override // defpackage.d10
        public int getMethodsCount() {
            return ((d00) this.b).getMethodsCount();
        }

        @Override // defpackage.d10
        public List<eea> getMethodsList() {
            return Collections.unmodifiableList(((d00) this.b).getMethodsList());
        }

        @Override // defpackage.d10
        public zfa getMixins(int index) {
            return ((d00) this.b).getMixins(index);
        }

        @Override // defpackage.d10
        public int getMixinsCount() {
            return ((d00) this.b).getMixinsCount();
        }

        @Override // defpackage.d10
        public List<zfa> getMixinsList() {
            return Collections.unmodifiableList(((d00) this.b).getMixinsList());
        }

        @Override // defpackage.d10
        public String getName() {
            return ((d00) this.b).getName();
        }

        @Override // defpackage.d10
        public vi1 getNameBytes() {
            return ((d00) this.b).getNameBytes();
        }

        @Override // defpackage.d10
        public xpb getOptions(int index) {
            return ((d00) this.b).getOptions(index);
        }

        @Override // defpackage.d10
        public int getOptionsCount() {
            return ((d00) this.b).getOptionsCount();
        }

        @Override // defpackage.d10
        public List<xpb> getOptionsList() {
            return Collections.unmodifiableList(((d00) this.b).getOptionsList());
        }

        @Override // defpackage.d10
        public j9f getSourceContext() {
            return ((d00) this.b).getSourceContext();
        }

        @Override // defpackage.d10
        public rtf getSyntax() {
            return ((d00) this.b).getSyntax();
        }

        @Override // defpackage.d10
        public int getSyntaxValue() {
            return ((d00) this.b).getSyntaxValue();
        }

        @Override // defpackage.d10
        public String getVersion() {
            return ((d00) this.b).getVersion();
        }

        @Override // defpackage.d10
        public vi1 getVersionBytes() {
            return ((d00) this.b).getVersionBytes();
        }

        @Override // defpackage.d10
        public boolean hasSourceContext() {
            return ((d00) this.b).hasSourceContext();
        }

        public b mergeSourceContext(j9f value) {
            e();
            ((d00) this.b).mergeSourceContext(value);
            return this;
        }

        public b removeMethods(int index) {
            e();
            ((d00) this.b).removeMethods(index);
            return this;
        }

        public b removeMixins(int index) {
            e();
            ((d00) this.b).removeMixins(index);
            return this;
        }

        public b removeOptions(int index) {
            e();
            ((d00) this.b).removeOptions(index);
            return this;
        }

        public b setMethods(int index, eea value) {
            e();
            ((d00) this.b).setMethods(index, value);
            return this;
        }

        public b setMixins(int index, zfa value) {
            e();
            ((d00) this.b).setMixins(index, value);
            return this;
        }

        public b setName(String value) {
            e();
            ((d00) this.b).setName(value);
            return this;
        }

        public b setNameBytes(vi1 value) {
            e();
            ((d00) this.b).setNameBytes(value);
            return this;
        }

        public b setOptions(int index, xpb value) {
            e();
            ((d00) this.b).setOptions(index, value);
            return this;
        }

        public b setSourceContext(j9f value) {
            e();
            ((d00) this.b).setSourceContext(value);
            return this;
        }

        public b setSyntax(rtf value) {
            e();
            ((d00) this.b).setSyntax(value);
            return this;
        }

        public b setSyntaxValue(int value) {
            e();
            ((d00) this.b).setSyntaxValue(value);
            return this;
        }

        public b setVersion(String value) {
            e();
            ((d00) this.b).setVersion(value);
            return this;
        }

        public b setVersionBytes(vi1 value) {
            e();
            ((d00) this.b).setVersionBytes(value);
            return this;
        }

        private b() {
            super(d00.DEFAULT_INSTANCE);
        }

        public b addMethods(int index, eea value) {
            e();
            ((d00) this.b).addMethods(index, value);
            return this;
        }

        public b addMixins(int index, zfa value) {
            e();
            ((d00) this.b).addMixins(index, value);
            return this;
        }

        public b addOptions(int index, xpb value) {
            e();
            ((d00) this.b).addOptions(index, value);
            return this;
        }

        public b setMethods(int index, eea.b builderForValue) {
            e();
            ((d00) this.b).setMethods(index, builderForValue.build());
            return this;
        }

        public b setMixins(int index, zfa.b builderForValue) {
            e();
            ((d00) this.b).setMixins(index, builderForValue.build());
            return this;
        }

        public b setOptions(int index, xpb.b builderForValue) {
            e();
            ((d00) this.b).setOptions(index, builderForValue.build());
            return this;
        }

        public b setSourceContext(j9f.b builderForValue) {
            e();
            ((d00) this.b).setSourceContext(builderForValue.build());
            return this;
        }

        public b addMethods(eea.b builderForValue) {
            e();
            ((d00) this.b).addMethods(builderForValue.build());
            return this;
        }

        public b addMixins(zfa.b builderForValue) {
            e();
            ((d00) this.b).addMixins(builderForValue.build());
            return this;
        }

        public b addOptions(xpb.b builderForValue) {
            e();
            ((d00) this.b).addOptions(builderForValue.build());
            return this;
        }

        public b addMethods(int index, eea.b builderForValue) {
            e();
            ((d00) this.b).addMethods(index, builderForValue.build());
            return this;
        }

        public b addMixins(int index, zfa.b builderForValue) {
            e();
            ((d00) this.b).addMixins(index, builderForValue.build());
            return this;
        }

        public b addOptions(int index, xpb.b builderForValue) {
            e();
            ((d00) this.b).addOptions(index, builderForValue.build());
            return this;
        }
    }

    static {
        d00 d00Var = new d00();
        DEFAULT_INSTANCE = d00Var;
        mq6.g0(d00.class, d00Var);
    }

    private d00() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllMethods(Iterable<? extends eea> values) {
        ensureMethodsIsMutable();
        d3.a(values, this.methods_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllMixins(Iterable<? extends zfa> values) {
        ensureMixinsIsMutable();
        d3.a(values, this.mixins_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllOptions(Iterable<? extends xpb> values) {
        ensureOptionsIsMutable();
        d3.a(values, this.options_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMethods(eea value) {
        value.getClass();
        ensureMethodsIsMutable();
        this.methods_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMixins(zfa value) {
        value.getClass();
        ensureMixinsIsMutable();
        this.mixins_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOptions(xpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMethods() {
        this.methods_ = mq6.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMixins() {
        this.mixins_ = mq6.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOptions() {
        this.options_ = mq6.w();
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
        bx7.l<eea> lVar = this.methods_;
        if (lVar.isModifiable()) {
            return;
        }
        this.methods_ = mq6.O(lVar);
    }

    private void ensureMixinsIsMutable() {
        bx7.l<zfa> lVar = this.mixins_;
        if (lVar.isModifiable()) {
            return;
        }
        this.mixins_ = mq6.O(lVar);
    }

    private void ensureOptionsIsMutable() {
        bx7.l<xpb> lVar = this.options_;
        if (lVar.isModifiable()) {
            return;
        }
        this.options_ = mq6.O(lVar);
    }

    public static d00 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeSourceContext(j9f value) {
        value.getClass();
        j9f j9fVar = this.sourceContext_;
        if (j9fVar == null || j9fVar == j9f.getDefaultInstance()) {
            this.sourceContext_ = value;
        } else {
            this.sourceContext_ = j9f.newBuilder(this.sourceContext_).mergeFrom(value).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.m();
    }

    public static d00 parseDelimitedFrom(InputStream input) throws IOException {
        return (d00) mq6.R(DEFAULT_INSTANCE, input);
    }

    public static d00 parseFrom(ByteBuffer data) throws i18 {
        return (d00) mq6.Z(DEFAULT_INSTANCE, data);
    }

    public static z0c<d00> parser() {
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
    public void setMethods(int index, eea value) {
        value.getClass();
        ensureMethodsIsMutable();
        this.methods_.set(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMixins(int index, zfa value) {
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
    public void setNameBytes(vi1 value) {
        d3.b(value);
        this.name_ = value.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOptions(int index, xpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.set(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSourceContext(j9f value) {
        value.getClass();
        this.sourceContext_ = value;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSyntax(rtf value) {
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
    public void setVersionBytes(vi1 value) {
        d3.b(value);
        this.version_ = value.toStringUtf8();
    }

    @Override // defpackage.d10
    public eea getMethods(int index) {
        return this.methods_.get(index);
    }

    @Override // defpackage.d10
    public int getMethodsCount() {
        return this.methods_.size();
    }

    @Override // defpackage.d10
    public List<eea> getMethodsList() {
        return this.methods_;
    }

    public kea getMethodsOrBuilder(int index) {
        return this.methods_.get(index);
    }

    public List<? extends kea> getMethodsOrBuilderList() {
        return this.methods_;
    }

    @Override // defpackage.d10
    public zfa getMixins(int index) {
        return this.mixins_.get(index);
    }

    @Override // defpackage.d10
    public int getMixinsCount() {
        return this.mixins_.size();
    }

    @Override // defpackage.d10
    public List<zfa> getMixinsList() {
        return this.mixins_;
    }

    public cga getMixinsOrBuilder(int index) {
        return this.mixins_.get(index);
    }

    public List<? extends cga> getMixinsOrBuilderList() {
        return this.mixins_;
    }

    @Override // defpackage.d10
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.d10
    public vi1 getNameBytes() {
        return vi1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.d10
    public xpb getOptions(int index) {
        return this.options_.get(index);
    }

    @Override // defpackage.d10
    public int getOptionsCount() {
        return this.options_.size();
    }

    @Override // defpackage.d10
    public List<xpb> getOptionsList() {
        return this.options_;
    }

    public bqb getOptionsOrBuilder(int index) {
        return this.options_.get(index);
    }

    public List<? extends bqb> getOptionsOrBuilderList() {
        return this.options_;
    }

    @Override // defpackage.d10
    public j9f getSourceContext() {
        j9f j9fVar = this.sourceContext_;
        return j9fVar == null ? j9f.getDefaultInstance() : j9fVar;
    }

    @Override // defpackage.d10
    public rtf getSyntax() {
        rtf rtfVarForNumber = rtf.forNumber(this.syntax_);
        return rtfVarForNumber == null ? rtf.UNRECOGNIZED : rtfVarForNumber;
    }

    @Override // defpackage.d10
    public int getSyntaxValue() {
        return this.syntax_;
    }

    @Override // defpackage.d10
    public String getVersion() {
        return this.version_;
    }

    @Override // defpackage.d10
    public vi1 getVersionBytes() {
        return vi1.copyFromUtf8(this.version_);
    }

    @Override // defpackage.d10
    public boolean hasSourceContext() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.mq6
    public final Object q(mq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new d00();
            case 2:
                return new b(aVar);
            case 3:
                return mq6.P(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0003\u0000\u0001Ȉ\u0002\u001b\u0003\u001b\u0004Ȉ\u0005ဉ\u0000\u0006\u001b\u0007\f", new Object[]{"bitField0_", "name_", "methods_", eea.class, "options_", xpb.class, "version_", "sourceContext_", "mixins_", zfa.class, "syntax_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0c<d00> cVar = PARSER;
                if (cVar == null) {
                    synchronized (d00.class) {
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

    public static b newBuilder(d00 prototype) {
        return DEFAULT_INSTANCE.n(prototype);
    }

    public static d00 parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (d00) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static d00 parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
        return (d00) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static d00 parseFrom(vi1 data) throws i18 {
        return (d00) mq6.T(DEFAULT_INSTANCE, data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMethods(int index, eea value) {
        value.getClass();
        ensureMethodsIsMutable();
        this.methods_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMixins(int index, zfa value) {
        value.getClass();
        ensureMixinsIsMutable();
        this.mixins_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOptions(int index, xpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.add(index, value);
    }

    public static d00 parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
        return (d00) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static d00 parseFrom(byte[] data) throws i18 {
        return (d00) mq6.b0(DEFAULT_INSTANCE, data);
    }

    public static d00 parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
        return (d00) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static d00 parseFrom(InputStream input) throws IOException {
        return (d00) mq6.X(DEFAULT_INSTANCE, input);
    }

    public static d00 parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (d00) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static d00 parseFrom(n42 input) throws IOException {
        return (d00) mq6.V(DEFAULT_INSTANCE, input);
    }

    public static d00 parseFrom(n42 input, q75 extensionRegistry) throws IOException {
        return (d00) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
