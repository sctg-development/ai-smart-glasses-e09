package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class jv4 extends mq6<jv4, b> implements yv4 {
    private static final jv4 DEFAULT_INSTANCE;
    public static final int EDITION_FIELD_NUMBER = 6;
    public static final int ENUMVALUE_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 3;
    private static volatile z0c<jv4> PARSER = null;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 4;
    public static final int SYNTAX_FIELD_NUMBER = 5;
    private int bitField0_;
    private j9f sourceContext_;
    private int syntax_;
    private String name_ = "";
    private bx7.l<ew4> enumvalue_ = mq6.w();
    private bx7.l<xpb> options_ = mq6.w();
    private String edition_ = "";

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

    public static final class b extends mq6.b<jv4, b> implements yv4 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllEnumvalue(Iterable<? extends ew4> values) {
            e();
            ((jv4) this.b).addAllEnumvalue(values);
            return this;
        }

        public b addAllOptions(Iterable<? extends xpb> values) {
            e();
            ((jv4) this.b).addAllOptions(values);
            return this;
        }

        public b addEnumvalue(ew4 value) {
            e();
            ((jv4) this.b).addEnumvalue(value);
            return this;
        }

        public b addOptions(xpb value) {
            e();
            ((jv4) this.b).addOptions(value);
            return this;
        }

        public b clearEdition() {
            e();
            ((jv4) this.b).clearEdition();
            return this;
        }

        public b clearEnumvalue() {
            e();
            ((jv4) this.b).clearEnumvalue();
            return this;
        }

        public b clearName() {
            e();
            ((jv4) this.b).clearName();
            return this;
        }

        public b clearOptions() {
            e();
            ((jv4) this.b).clearOptions();
            return this;
        }

        public b clearSourceContext() {
            e();
            ((jv4) this.b).clearSourceContext();
            return this;
        }

        public b clearSyntax() {
            e();
            ((jv4) this.b).clearSyntax();
            return this;
        }

        @Override // defpackage.yv4
        public String getEdition() {
            return ((jv4) this.b).getEdition();
        }

        @Override // defpackage.yv4
        public vi1 getEditionBytes() {
            return ((jv4) this.b).getEditionBytes();
        }

        @Override // defpackage.yv4
        public ew4 getEnumvalue(int index) {
            return ((jv4) this.b).getEnumvalue(index);
        }

        @Override // defpackage.yv4
        public int getEnumvalueCount() {
            return ((jv4) this.b).getEnumvalueCount();
        }

        @Override // defpackage.yv4
        public List<ew4> getEnumvalueList() {
            return Collections.unmodifiableList(((jv4) this.b).getEnumvalueList());
        }

        @Override // defpackage.yv4
        public String getName() {
            return ((jv4) this.b).getName();
        }

        @Override // defpackage.yv4
        public vi1 getNameBytes() {
            return ((jv4) this.b).getNameBytes();
        }

        @Override // defpackage.yv4
        public xpb getOptions(int index) {
            return ((jv4) this.b).getOptions(index);
        }

        @Override // defpackage.yv4
        public int getOptionsCount() {
            return ((jv4) this.b).getOptionsCount();
        }

        @Override // defpackage.yv4
        public List<xpb> getOptionsList() {
            return Collections.unmodifiableList(((jv4) this.b).getOptionsList());
        }

        @Override // defpackage.yv4
        public j9f getSourceContext() {
            return ((jv4) this.b).getSourceContext();
        }

        @Override // defpackage.yv4
        public rtf getSyntax() {
            return ((jv4) this.b).getSyntax();
        }

        @Override // defpackage.yv4
        public int getSyntaxValue() {
            return ((jv4) this.b).getSyntaxValue();
        }

        @Override // defpackage.yv4
        public boolean hasSourceContext() {
            return ((jv4) this.b).hasSourceContext();
        }

        public b mergeSourceContext(j9f value) {
            e();
            ((jv4) this.b).mergeSourceContext(value);
            return this;
        }

        public b removeEnumvalue(int index) {
            e();
            ((jv4) this.b).removeEnumvalue(index);
            return this;
        }

        public b removeOptions(int index) {
            e();
            ((jv4) this.b).removeOptions(index);
            return this;
        }

        public b setEdition(String value) {
            e();
            ((jv4) this.b).setEdition(value);
            return this;
        }

        public b setEditionBytes(vi1 value) {
            e();
            ((jv4) this.b).setEditionBytes(value);
            return this;
        }

        public b setEnumvalue(int index, ew4 value) {
            e();
            ((jv4) this.b).setEnumvalue(index, value);
            return this;
        }

        public b setName(String value) {
            e();
            ((jv4) this.b).setName(value);
            return this;
        }

        public b setNameBytes(vi1 value) {
            e();
            ((jv4) this.b).setNameBytes(value);
            return this;
        }

        public b setOptions(int index, xpb value) {
            e();
            ((jv4) this.b).setOptions(index, value);
            return this;
        }

        public b setSourceContext(j9f value) {
            e();
            ((jv4) this.b).setSourceContext(value);
            return this;
        }

        public b setSyntax(rtf value) {
            e();
            ((jv4) this.b).setSyntax(value);
            return this;
        }

        public b setSyntaxValue(int value) {
            e();
            ((jv4) this.b).setSyntaxValue(value);
            return this;
        }

        private b() {
            super(jv4.DEFAULT_INSTANCE);
        }

        public b addEnumvalue(int index, ew4 value) {
            e();
            ((jv4) this.b).addEnumvalue(index, value);
            return this;
        }

        public b addOptions(int index, xpb value) {
            e();
            ((jv4) this.b).addOptions(index, value);
            return this;
        }

        public b setEnumvalue(int index, ew4.b builderForValue) {
            e();
            ((jv4) this.b).setEnumvalue(index, builderForValue.build());
            return this;
        }

        public b setOptions(int index, xpb.b builderForValue) {
            e();
            ((jv4) this.b).setOptions(index, builderForValue.build());
            return this;
        }

        public b setSourceContext(j9f.b builderForValue) {
            e();
            ((jv4) this.b).setSourceContext(builderForValue.build());
            return this;
        }

        public b addEnumvalue(ew4.b builderForValue) {
            e();
            ((jv4) this.b).addEnumvalue(builderForValue.build());
            return this;
        }

        public b addOptions(xpb.b builderForValue) {
            e();
            ((jv4) this.b).addOptions(builderForValue.build());
            return this;
        }

        public b addEnumvalue(int index, ew4.b builderForValue) {
            e();
            ((jv4) this.b).addEnumvalue(index, builderForValue.build());
            return this;
        }

        public b addOptions(int index, xpb.b builderForValue) {
            e();
            ((jv4) this.b).addOptions(index, builderForValue.build());
            return this;
        }
    }

    static {
        jv4 jv4Var = new jv4();
        DEFAULT_INSTANCE = jv4Var;
        mq6.g0(jv4.class, jv4Var);
    }

    private jv4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllEnumvalue(Iterable<? extends ew4> values) {
        ensureEnumvalueIsMutable();
        d3.a(values, this.enumvalue_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllOptions(Iterable<? extends xpb> values) {
        ensureOptionsIsMutable();
        d3.a(values, this.options_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEnumvalue(ew4 value) {
        value.getClass();
        ensureEnumvalueIsMutable();
        this.enumvalue_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOptions(xpb value) {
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
        this.enumvalue_ = mq6.w();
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

    private void ensureEnumvalueIsMutable() {
        bx7.l<ew4> lVar = this.enumvalue_;
        if (lVar.isModifiable()) {
            return;
        }
        this.enumvalue_ = mq6.O(lVar);
    }

    private void ensureOptionsIsMutable() {
        bx7.l<xpb> lVar = this.options_;
        if (lVar.isModifiable()) {
            return;
        }
        this.options_ = mq6.O(lVar);
    }

    public static jv4 getDefaultInstance() {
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

    public static jv4 parseDelimitedFrom(InputStream input) throws IOException {
        return (jv4) mq6.R(DEFAULT_INSTANCE, input);
    }

    public static jv4 parseFrom(ByteBuffer data) throws i18 {
        return (jv4) mq6.Z(DEFAULT_INSTANCE, data);
    }

    public static z0c<jv4> parser() {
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
    public void setEditionBytes(vi1 value) {
        d3.b(value);
        this.edition_ = value.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEnumvalue(int index, ew4 value) {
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

    @Override // defpackage.yv4
    public String getEdition() {
        return this.edition_;
    }

    @Override // defpackage.yv4
    public vi1 getEditionBytes() {
        return vi1.copyFromUtf8(this.edition_);
    }

    @Override // defpackage.yv4
    public ew4 getEnumvalue(int index) {
        return this.enumvalue_.get(index);
    }

    @Override // defpackage.yv4
    public int getEnumvalueCount() {
        return this.enumvalue_.size();
    }

    @Override // defpackage.yv4
    public List<ew4> getEnumvalueList() {
        return this.enumvalue_;
    }

    public hw4 getEnumvalueOrBuilder(int index) {
        return this.enumvalue_.get(index);
    }

    public List<? extends hw4> getEnumvalueOrBuilderList() {
        return this.enumvalue_;
    }

    @Override // defpackage.yv4
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.yv4
    public vi1 getNameBytes() {
        return vi1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.yv4
    public xpb getOptions(int index) {
        return this.options_.get(index);
    }

    @Override // defpackage.yv4
    public int getOptionsCount() {
        return this.options_.size();
    }

    @Override // defpackage.yv4
    public List<xpb> getOptionsList() {
        return this.options_;
    }

    public bqb getOptionsOrBuilder(int index) {
        return this.options_.get(index);
    }

    public List<? extends bqb> getOptionsOrBuilderList() {
        return this.options_;
    }

    @Override // defpackage.yv4
    public j9f getSourceContext() {
        j9f j9fVar = this.sourceContext_;
        return j9fVar == null ? j9f.getDefaultInstance() : j9fVar;
    }

    @Override // defpackage.yv4
    public rtf getSyntax() {
        rtf rtfVarForNumber = rtf.forNumber(this.syntax_);
        return rtfVarForNumber == null ? rtf.UNRECOGNIZED : rtfVarForNumber;
    }

    @Override // defpackage.yv4
    public int getSyntaxValue() {
        return this.syntax_;
    }

    @Override // defpackage.yv4
    public boolean hasSourceContext() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.mq6
    public final Object q(mq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new jv4();
            case 2:
                return new b(aVar);
            case 3:
                return mq6.P(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001Ȉ\u0002\u001b\u0003\u001b\u0004ဉ\u0000\u0005\f\u0006Ȉ", new Object[]{"bitField0_", "name_", "enumvalue_", ew4.class, "options_", xpb.class, "sourceContext_", "syntax_", "edition_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0c<jv4> cVar = PARSER;
                if (cVar == null) {
                    synchronized (jv4.class) {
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

    public static b newBuilder(jv4 prototype) {
        return DEFAULT_INSTANCE.n(prototype);
    }

    public static jv4 parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (jv4) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static jv4 parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
        return (jv4) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static jv4 parseFrom(vi1 data) throws i18 {
        return (jv4) mq6.T(DEFAULT_INSTANCE, data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addEnumvalue(int index, ew4 value) {
        value.getClass();
        ensureEnumvalueIsMutable();
        this.enumvalue_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOptions(int index, xpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.add(index, value);
    }

    public static jv4 parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
        return (jv4) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static jv4 parseFrom(byte[] data) throws i18 {
        return (jv4) mq6.b0(DEFAULT_INSTANCE, data);
    }

    public static jv4 parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
        return (jv4) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static jv4 parseFrom(InputStream input) throws IOException {
        return (jv4) mq6.X(DEFAULT_INSTANCE, input);
    }

    public static jv4 parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (jv4) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static jv4 parseFrom(n42 input) throws IOException {
        return (jv4) mq6.V(DEFAULT_INSTANCE, input);
    }

    public static jv4 parseFrom(n42 input, q75 extensionRegistry) throws IOException {
        return (jv4) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
