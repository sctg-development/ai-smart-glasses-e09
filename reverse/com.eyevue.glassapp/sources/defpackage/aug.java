package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class aug extends mq6<aug, b> implements oug {
    private static final aug DEFAULT_INSTANCE;
    public static final int EDITION_FIELD_NUMBER = 7;
    public static final int FIELDS_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int ONEOFS_FIELD_NUMBER = 3;
    public static final int OPTIONS_FIELD_NUMBER = 4;
    private static volatile z0c<aug> PARSER = null;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    public static final int SYNTAX_FIELD_NUMBER = 6;
    private int bitField0_;
    private j9f sourceContext_;
    private int syntax_;
    private String name_ = "";
    private bx7.l<yf5> fields_ = mq6.w();
    private bx7.l<String> oneofs_ = mq6.w();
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

    public static final class b extends mq6.b<aug, b> implements oug {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllFields(Iterable<? extends yf5> values) {
            e();
            ((aug) this.b).addAllFields(values);
            return this;
        }

        public b addAllOneofs(Iterable<String> values) {
            e();
            ((aug) this.b).addAllOneofs(values);
            return this;
        }

        public b addAllOptions(Iterable<? extends xpb> values) {
            e();
            ((aug) this.b).addAllOptions(values);
            return this;
        }

        public b addFields(yf5 value) {
            e();
            ((aug) this.b).addFields(value);
            return this;
        }

        public b addOneofs(String value) {
            e();
            ((aug) this.b).addOneofs(value);
            return this;
        }

        public b addOneofsBytes(vi1 value) {
            e();
            ((aug) this.b).addOneofsBytes(value);
            return this;
        }

        public b addOptions(xpb value) {
            e();
            ((aug) this.b).addOptions(value);
            return this;
        }

        public b clearEdition() {
            e();
            ((aug) this.b).clearEdition();
            return this;
        }

        public b clearFields() {
            e();
            ((aug) this.b).clearFields();
            return this;
        }

        public b clearName() {
            e();
            ((aug) this.b).clearName();
            return this;
        }

        public b clearOneofs() {
            e();
            ((aug) this.b).clearOneofs();
            return this;
        }

        public b clearOptions() {
            e();
            ((aug) this.b).clearOptions();
            return this;
        }

        public b clearSourceContext() {
            e();
            ((aug) this.b).clearSourceContext();
            return this;
        }

        public b clearSyntax() {
            e();
            ((aug) this.b).clearSyntax();
            return this;
        }

        @Override // defpackage.oug
        public String getEdition() {
            return ((aug) this.b).getEdition();
        }

        @Override // defpackage.oug
        public vi1 getEditionBytes() {
            return ((aug) this.b).getEditionBytes();
        }

        @Override // defpackage.oug
        public yf5 getFields(int index) {
            return ((aug) this.b).getFields(index);
        }

        @Override // defpackage.oug
        public int getFieldsCount() {
            return ((aug) this.b).getFieldsCount();
        }

        @Override // defpackage.oug
        public List<yf5> getFieldsList() {
            return Collections.unmodifiableList(((aug) this.b).getFieldsList());
        }

        @Override // defpackage.oug
        public String getName() {
            return ((aug) this.b).getName();
        }

        @Override // defpackage.oug
        public vi1 getNameBytes() {
            return ((aug) this.b).getNameBytes();
        }

        @Override // defpackage.oug
        public String getOneofs(int index) {
            return ((aug) this.b).getOneofs(index);
        }

        @Override // defpackage.oug
        public vi1 getOneofsBytes(int index) {
            return ((aug) this.b).getOneofsBytes(index);
        }

        @Override // defpackage.oug
        public int getOneofsCount() {
            return ((aug) this.b).getOneofsCount();
        }

        @Override // defpackage.oug
        public List<String> getOneofsList() {
            return Collections.unmodifiableList(((aug) this.b).getOneofsList());
        }

        @Override // defpackage.oug
        public xpb getOptions(int index) {
            return ((aug) this.b).getOptions(index);
        }

        @Override // defpackage.oug
        public int getOptionsCount() {
            return ((aug) this.b).getOptionsCount();
        }

        @Override // defpackage.oug
        public List<xpb> getOptionsList() {
            return Collections.unmodifiableList(((aug) this.b).getOptionsList());
        }

        @Override // defpackage.oug
        public j9f getSourceContext() {
            return ((aug) this.b).getSourceContext();
        }

        @Override // defpackage.oug
        public rtf getSyntax() {
            return ((aug) this.b).getSyntax();
        }

        @Override // defpackage.oug
        public int getSyntaxValue() {
            return ((aug) this.b).getSyntaxValue();
        }

        @Override // defpackage.oug
        public boolean hasSourceContext() {
            return ((aug) this.b).hasSourceContext();
        }

        public b mergeSourceContext(j9f value) {
            e();
            ((aug) this.b).mergeSourceContext(value);
            return this;
        }

        public b removeFields(int index) {
            e();
            ((aug) this.b).removeFields(index);
            return this;
        }

        public b removeOptions(int index) {
            e();
            ((aug) this.b).removeOptions(index);
            return this;
        }

        public b setEdition(String value) {
            e();
            ((aug) this.b).setEdition(value);
            return this;
        }

        public b setEditionBytes(vi1 value) {
            e();
            ((aug) this.b).setEditionBytes(value);
            return this;
        }

        public b setFields(int index, yf5 value) {
            e();
            ((aug) this.b).setFields(index, value);
            return this;
        }

        public b setName(String value) {
            e();
            ((aug) this.b).setName(value);
            return this;
        }

        public b setNameBytes(vi1 value) {
            e();
            ((aug) this.b).setNameBytes(value);
            return this;
        }

        public b setOneofs(int index, String value) {
            e();
            ((aug) this.b).setOneofs(index, value);
            return this;
        }

        public b setOptions(int index, xpb value) {
            e();
            ((aug) this.b).setOptions(index, value);
            return this;
        }

        public b setSourceContext(j9f value) {
            e();
            ((aug) this.b).setSourceContext(value);
            return this;
        }

        public b setSyntax(rtf value) {
            e();
            ((aug) this.b).setSyntax(value);
            return this;
        }

        public b setSyntaxValue(int value) {
            e();
            ((aug) this.b).setSyntaxValue(value);
            return this;
        }

        private b() {
            super(aug.DEFAULT_INSTANCE);
        }

        public b addFields(int index, yf5 value) {
            e();
            ((aug) this.b).addFields(index, value);
            return this;
        }

        public b addOptions(int index, xpb value) {
            e();
            ((aug) this.b).addOptions(index, value);
            return this;
        }

        public b setFields(int index, yf5.b builderForValue) {
            e();
            ((aug) this.b).setFields(index, builderForValue.build());
            return this;
        }

        public b setOptions(int index, xpb.b builderForValue) {
            e();
            ((aug) this.b).setOptions(index, builderForValue.build());
            return this;
        }

        public b setSourceContext(j9f.b builderForValue) {
            e();
            ((aug) this.b).setSourceContext(builderForValue.build());
            return this;
        }

        public b addFields(yf5.b builderForValue) {
            e();
            ((aug) this.b).addFields(builderForValue.build());
            return this;
        }

        public b addOptions(xpb.b builderForValue) {
            e();
            ((aug) this.b).addOptions(builderForValue.build());
            return this;
        }

        public b addFields(int index, yf5.b builderForValue) {
            e();
            ((aug) this.b).addFields(index, builderForValue.build());
            return this;
        }

        public b addOptions(int index, xpb.b builderForValue) {
            e();
            ((aug) this.b).addOptions(index, builderForValue.build());
            return this;
        }
    }

    static {
        aug augVar = new aug();
        DEFAULT_INSTANCE = augVar;
        mq6.g0(aug.class, augVar);
    }

    private aug() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllFields(Iterable<? extends yf5> values) {
        ensureFieldsIsMutable();
        d3.a(values, this.fields_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllOneofs(Iterable<String> values) {
        ensureOneofsIsMutable();
        d3.a(values, this.oneofs_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllOptions(Iterable<? extends xpb> values) {
        ensureOptionsIsMutable();
        d3.a(values, this.options_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFields(yf5 value) {
        value.getClass();
        ensureFieldsIsMutable();
        this.fields_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOneofs(String value) {
        value.getClass();
        ensureOneofsIsMutable();
        this.oneofs_.add(value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOneofsBytes(vi1 value) {
        d3.b(value);
        ensureOneofsIsMutable();
        this.oneofs_.add(value.toStringUtf8());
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
    public void clearFields() {
        this.fields_ = mq6.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOneofs() {
        this.oneofs_ = mq6.w();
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

    private void ensureFieldsIsMutable() {
        bx7.l<yf5> lVar = this.fields_;
        if (lVar.isModifiable()) {
            return;
        }
        this.fields_ = mq6.O(lVar);
    }

    private void ensureOneofsIsMutable() {
        bx7.l<String> lVar = this.oneofs_;
        if (lVar.isModifiable()) {
            return;
        }
        this.oneofs_ = mq6.O(lVar);
    }

    private void ensureOptionsIsMutable() {
        bx7.l<xpb> lVar = this.options_;
        if (lVar.isModifiable()) {
            return;
        }
        this.options_ = mq6.O(lVar);
    }

    public static aug getDefaultInstance() {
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

    public static aug parseDelimitedFrom(InputStream input) throws IOException {
        return (aug) mq6.R(DEFAULT_INSTANCE, input);
    }

    public static aug parseFrom(ByteBuffer data) throws i18 {
        return (aug) mq6.Z(DEFAULT_INSTANCE, data);
    }

    public static z0c<aug> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeFields(int index) {
        ensureFieldsIsMutable();
        this.fields_.remove(index);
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
    public void setFields(int index, yf5 value) {
        value.getClass();
        ensureFieldsIsMutable();
        this.fields_.set(index, value);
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
    public void setOneofs(int index, String value) {
        value.getClass();
        ensureOneofsIsMutable();
        this.oneofs_.set(index, value);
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

    @Override // defpackage.oug
    public String getEdition() {
        return this.edition_;
    }

    @Override // defpackage.oug
    public vi1 getEditionBytes() {
        return vi1.copyFromUtf8(this.edition_);
    }

    @Override // defpackage.oug
    public yf5 getFields(int index) {
        return this.fields_.get(index);
    }

    @Override // defpackage.oug
    public int getFieldsCount() {
        return this.fields_.size();
    }

    @Override // defpackage.oug
    public List<yf5> getFieldsList() {
        return this.fields_;
    }

    public xg5 getFieldsOrBuilder(int index) {
        return this.fields_.get(index);
    }

    public List<? extends xg5> getFieldsOrBuilderList() {
        return this.fields_;
    }

    @Override // defpackage.oug
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.oug
    public vi1 getNameBytes() {
        return vi1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.oug
    public String getOneofs(int index) {
        return this.oneofs_.get(index);
    }

    @Override // defpackage.oug
    public vi1 getOneofsBytes(int index) {
        return vi1.copyFromUtf8(this.oneofs_.get(index));
    }

    @Override // defpackage.oug
    public int getOneofsCount() {
        return this.oneofs_.size();
    }

    @Override // defpackage.oug
    public List<String> getOneofsList() {
        return this.oneofs_;
    }

    @Override // defpackage.oug
    public xpb getOptions(int index) {
        return this.options_.get(index);
    }

    @Override // defpackage.oug
    public int getOptionsCount() {
        return this.options_.size();
    }

    @Override // defpackage.oug
    public List<xpb> getOptionsList() {
        return this.options_;
    }

    public bqb getOptionsOrBuilder(int index) {
        return this.options_.get(index);
    }

    public List<? extends bqb> getOptionsOrBuilderList() {
        return this.options_;
    }

    @Override // defpackage.oug
    public j9f getSourceContext() {
        j9f j9fVar = this.sourceContext_;
        return j9fVar == null ? j9f.getDefaultInstance() : j9fVar;
    }

    @Override // defpackage.oug
    public rtf getSyntax() {
        rtf rtfVarForNumber = rtf.forNumber(this.syntax_);
        return rtfVarForNumber == null ? rtf.UNRECOGNIZED : rtfVarForNumber;
    }

    @Override // defpackage.oug
    public int getSyntaxValue() {
        return this.syntax_;
    }

    @Override // defpackage.oug
    public boolean hasSourceContext() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.mq6
    public final Object q(mq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new aug();
            case 2:
                return new b(aVar);
            case 3:
                return mq6.P(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0003\u0000\u0001Ȉ\u0002\u001b\u0003Ț\u0004\u001b\u0005ဉ\u0000\u0006\f\u0007Ȉ", new Object[]{"bitField0_", "name_", "fields_", yf5.class, "oneofs_", "options_", xpb.class, "sourceContext_", "syntax_", "edition_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0c<aug> cVar = PARSER;
                if (cVar == null) {
                    synchronized (aug.class) {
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

    public static b newBuilder(aug prototype) {
        return DEFAULT_INSTANCE.n(prototype);
    }

    public static aug parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (aug) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static aug parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
        return (aug) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static aug parseFrom(vi1 data) throws i18 {
        return (aug) mq6.T(DEFAULT_INSTANCE, data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFields(int index, yf5 value) {
        value.getClass();
        ensureFieldsIsMutable();
        this.fields_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOptions(int index, xpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.add(index, value);
    }

    public static aug parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
        return (aug) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static aug parseFrom(byte[] data) throws i18 {
        return (aug) mq6.b0(DEFAULT_INSTANCE, data);
    }

    public static aug parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
        return (aug) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static aug parseFrom(InputStream input) throws IOException {
        return (aug) mq6.X(DEFAULT_INSTANCE, input);
    }

    public static aug parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (aug) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static aug parseFrom(n42 input) throws IOException {
        return (aug) mq6.V(DEFAULT_INSTANCE, input);
    }

    public static aug parseFrom(n42 input, q75 extensionRegistry) throws IOException {
        return (aug) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
