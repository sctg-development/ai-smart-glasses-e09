package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class bug extends nq6<bug, b> implements nug {
    private static final bug DEFAULT_INSTANCE;
    public static final int EDITION_FIELD_NUMBER = 7;
    public static final int FIELDS_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int ONEOFS_FIELD_NUMBER = 3;
    public static final int OPTIONS_FIELD_NUMBER = 4;
    private static volatile y0c<bug> PARSER = null;
    public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
    public static final int SYNTAX_FIELD_NUMBER = 6;
    private int bitField0_;
    private k9f sourceContext_;
    private int syntax_;
    private String name_ = "";
    private cx7.k<zf5> fields_ = nq6.x();
    private cx7.k<String> oneofs_ = nq6.x();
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

    public static final class b extends nq6.b<bug, b> implements nug {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllFields(Iterable<? extends zf5> values) {
            e();
            ((bug) this.b).addAllFields(values);
            return this;
        }

        public b addAllOneofs(Iterable<String> values) {
            e();
            ((bug) this.b).addAllOneofs(values);
            return this;
        }

        public b addAllOptions(Iterable<? extends zpb> values) {
            e();
            ((bug) this.b).addAllOptions(values);
            return this;
        }

        public b addFields(zf5 value) {
            e();
            ((bug) this.b).addFields(value);
            return this;
        }

        public b addOneofs(String value) {
            e();
            ((bug) this.b).addOneofs(value);
            return this;
        }

        public b addOneofsBytes(ui1 value) {
            e();
            ((bug) this.b).addOneofsBytes(value);
            return this;
        }

        public b addOptions(zpb value) {
            e();
            ((bug) this.b).addOptions(value);
            return this;
        }

        public b clearEdition() {
            e();
            ((bug) this.b).clearEdition();
            return this;
        }

        public b clearFields() {
            e();
            ((bug) this.b).clearFields();
            return this;
        }

        public b clearName() {
            e();
            ((bug) this.b).clearName();
            return this;
        }

        public b clearOneofs() {
            e();
            ((bug) this.b).clearOneofs();
            return this;
        }

        public b clearOptions() {
            e();
            ((bug) this.b).clearOptions();
            return this;
        }

        public b clearSourceContext() {
            e();
            ((bug) this.b).clearSourceContext();
            return this;
        }

        public b clearSyntax() {
            e();
            ((bug) this.b).clearSyntax();
            return this;
        }

        @Override // defpackage.nug
        public String getEdition() {
            return ((bug) this.b).getEdition();
        }

        @Override // defpackage.nug
        public ui1 getEditionBytes() {
            return ((bug) this.b).getEditionBytes();
        }

        @Override // defpackage.nug
        public zf5 getFields(int index) {
            return ((bug) this.b).getFields(index);
        }

        @Override // defpackage.nug
        public int getFieldsCount() {
            return ((bug) this.b).getFieldsCount();
        }

        @Override // defpackage.nug
        public List<zf5> getFieldsList() {
            return Collections.unmodifiableList(((bug) this.b).getFieldsList());
        }

        @Override // defpackage.nug
        public String getName() {
            return ((bug) this.b).getName();
        }

        @Override // defpackage.nug
        public ui1 getNameBytes() {
            return ((bug) this.b).getNameBytes();
        }

        @Override // defpackage.nug
        public String getOneofs(int index) {
            return ((bug) this.b).getOneofs(index);
        }

        @Override // defpackage.nug
        public ui1 getOneofsBytes(int index) {
            return ((bug) this.b).getOneofsBytes(index);
        }

        @Override // defpackage.nug
        public int getOneofsCount() {
            return ((bug) this.b).getOneofsCount();
        }

        @Override // defpackage.nug
        public List<String> getOneofsList() {
            return Collections.unmodifiableList(((bug) this.b).getOneofsList());
        }

        @Override // defpackage.nug
        public zpb getOptions(int index) {
            return ((bug) this.b).getOptions(index);
        }

        @Override // defpackage.nug
        public int getOptionsCount() {
            return ((bug) this.b).getOptionsCount();
        }

        @Override // defpackage.nug
        public List<zpb> getOptionsList() {
            return Collections.unmodifiableList(((bug) this.b).getOptionsList());
        }

        @Override // defpackage.nug
        public k9f getSourceContext() {
            return ((bug) this.b).getSourceContext();
        }

        @Override // defpackage.nug
        public stf getSyntax() {
            return ((bug) this.b).getSyntax();
        }

        @Override // defpackage.nug
        public int getSyntaxValue() {
            return ((bug) this.b).getSyntaxValue();
        }

        @Override // defpackage.nug
        public boolean hasSourceContext() {
            return ((bug) this.b).hasSourceContext();
        }

        public b mergeSourceContext(k9f value) {
            e();
            ((bug) this.b).mergeSourceContext(value);
            return this;
        }

        public b removeFields(int index) {
            e();
            ((bug) this.b).removeFields(index);
            return this;
        }

        public b removeOptions(int index) {
            e();
            ((bug) this.b).removeOptions(index);
            return this;
        }

        public b setEdition(String value) {
            e();
            ((bug) this.b).setEdition(value);
            return this;
        }

        public b setEditionBytes(ui1 value) {
            e();
            ((bug) this.b).setEditionBytes(value);
            return this;
        }

        public b setFields(int index, zf5 value) {
            e();
            ((bug) this.b).setFields(index, value);
            return this;
        }

        public b setName(String value) {
            e();
            ((bug) this.b).setName(value);
            return this;
        }

        public b setNameBytes(ui1 value) {
            e();
            ((bug) this.b).setNameBytes(value);
            return this;
        }

        public b setOneofs(int index, String value) {
            e();
            ((bug) this.b).setOneofs(index, value);
            return this;
        }

        public b setOptions(int index, zpb value) {
            e();
            ((bug) this.b).setOptions(index, value);
            return this;
        }

        public b setSourceContext(k9f value) {
            e();
            ((bug) this.b).setSourceContext(value);
            return this;
        }

        public b setSyntax(stf value) {
            e();
            ((bug) this.b).setSyntax(value);
            return this;
        }

        public b setSyntaxValue(int value) {
            e();
            ((bug) this.b).setSyntaxValue(value);
            return this;
        }

        private b() {
            super(bug.DEFAULT_INSTANCE);
        }

        public b addFields(int index, zf5 value) {
            e();
            ((bug) this.b).addFields(index, value);
            return this;
        }

        public b addOptions(int index, zpb value) {
            e();
            ((bug) this.b).addOptions(index, value);
            return this;
        }

        public b setFields(int index, zf5.b builderForValue) {
            e();
            ((bug) this.b).setFields(index, builderForValue.build());
            return this;
        }

        public b setOptions(int index, zpb.b builderForValue) {
            e();
            ((bug) this.b).setOptions(index, builderForValue.build());
            return this;
        }

        public b setSourceContext(k9f.b builderForValue) {
            e();
            ((bug) this.b).setSourceContext(builderForValue.build());
            return this;
        }

        public b addFields(zf5.b builderForValue) {
            e();
            ((bug) this.b).addFields(builderForValue.build());
            return this;
        }

        public b addOptions(zpb.b builderForValue) {
            e();
            ((bug) this.b).addOptions(builderForValue.build());
            return this;
        }

        public b addFields(int index, zf5.b builderForValue) {
            e();
            ((bug) this.b).addFields(index, builderForValue.build());
            return this;
        }

        public b addOptions(int index, zpb.b builderForValue) {
            e();
            ((bug) this.b).addOptions(index, builderForValue.build());
            return this;
        }
    }

    static {
        bug bugVar = new bug();
        DEFAULT_INSTANCE = bugVar;
        nq6.h0(bug.class, bugVar);
    }

    private bug() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllFields(Iterable<? extends zf5> values) {
        ensureFieldsIsMutable();
        e3.b(values, this.fields_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllOneofs(Iterable<String> values) {
        ensureOneofsIsMutable();
        e3.b(values, this.oneofs_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllOptions(Iterable<? extends zpb> values) {
        ensureOptionsIsMutable();
        e3.b(values, this.options_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFields(zf5 value) {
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
    public void addOneofsBytes(ui1 value) {
        e3.c(value);
        ensureOneofsIsMutable();
        this.oneofs_.add(value.toStringUtf8());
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
    public void clearFields() {
        this.fields_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOneofs() {
        this.oneofs_ = nq6.x();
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

    private void ensureFieldsIsMutable() {
        cx7.k<zf5> kVar = this.fields_;
        if (kVar.isModifiable()) {
            return;
        }
        this.fields_ = nq6.P(kVar);
    }

    private void ensureOneofsIsMutable() {
        cx7.k<String> kVar = this.oneofs_;
        if (kVar.isModifiable()) {
            return;
        }
        this.oneofs_ = nq6.P(kVar);
    }

    private void ensureOptionsIsMutable() {
        cx7.k<zpb> kVar = this.options_;
        if (kVar.isModifiable()) {
            return;
        }
        this.options_ = nq6.P(kVar);
    }

    public static bug getDefaultInstance() {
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

    public static bug parseDelimitedFrom(InputStream input) throws IOException {
        return (bug) nq6.S(DEFAULT_INSTANCE, input);
    }

    public static bug parseFrom(ByteBuffer data) throws j18 {
        return (bug) nq6.a0(DEFAULT_INSTANCE, data);
    }

    public static y0c<bug> parser() {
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
    public void setEditionBytes(ui1 value) {
        e3.c(value);
        this.edition_ = value.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFields(int index, zf5 value) {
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
    public void setNameBytes(ui1 value) {
        e3.c(value);
        this.name_ = value.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOneofs(int index, String value) {
        value.getClass();
        ensureOneofsIsMutable();
        this.oneofs_.set(index, value);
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

    @Override // defpackage.nug
    public String getEdition() {
        return this.edition_;
    }

    @Override // defpackage.nug
    public ui1 getEditionBytes() {
        return ui1.copyFromUtf8(this.edition_);
    }

    @Override // defpackage.nug
    public zf5 getFields(int index) {
        return this.fields_.get(index);
    }

    @Override // defpackage.nug
    public int getFieldsCount() {
        return this.fields_.size();
    }

    @Override // defpackage.nug
    public List<zf5> getFieldsList() {
        return this.fields_;
    }

    public wg5 getFieldsOrBuilder(int index) {
        return this.fields_.get(index);
    }

    public List<? extends wg5> getFieldsOrBuilderList() {
        return this.fields_;
    }

    @Override // defpackage.nug
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.nug
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.nug
    public String getOneofs(int index) {
        return this.oneofs_.get(index);
    }

    @Override // defpackage.nug
    public ui1 getOneofsBytes(int index) {
        return ui1.copyFromUtf8(this.oneofs_.get(index));
    }

    @Override // defpackage.nug
    public int getOneofsCount() {
        return this.oneofs_.size();
    }

    @Override // defpackage.nug
    public List<String> getOneofsList() {
        return this.oneofs_;
    }

    @Override // defpackage.nug
    public zpb getOptions(int index) {
        return this.options_.get(index);
    }

    @Override // defpackage.nug
    public int getOptionsCount() {
        return this.options_.size();
    }

    @Override // defpackage.nug
    public List<zpb> getOptionsList() {
        return this.options_;
    }

    public aqb getOptionsOrBuilder(int index) {
        return this.options_.get(index);
    }

    public List<? extends aqb> getOptionsOrBuilderList() {
        return this.options_;
    }

    @Override // defpackage.nug
    public k9f getSourceContext() {
        k9f k9fVar = this.sourceContext_;
        return k9fVar == null ? k9f.getDefaultInstance() : k9fVar;
    }

    @Override // defpackage.nug
    public stf getSyntax() {
        stf stfVarForNumber = stf.forNumber(this.syntax_);
        return stfVarForNumber == null ? stf.UNRECOGNIZED : stfVarForNumber;
    }

    @Override // defpackage.nug
    public int getSyntaxValue() {
        return this.syntax_;
    }

    @Override // defpackage.nug
    public boolean hasSourceContext() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new bug();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0003\u0000\u0001Ȉ\u0002\u001b\u0003Ț\u0004\u001b\u0005ဉ\u0000\u0006\f\u0007Ȉ", new Object[]{"bitField0_", "name_", "fields_", zf5.class, "oneofs_", "options_", zpb.class, "sourceContext_", "syntax_", "edition_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<bug> cVar = PARSER;
                if (cVar == null) {
                    synchronized (bug.class) {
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

    public static b newBuilder(bug prototype) {
        return DEFAULT_INSTANCE.o(prototype);
    }

    public static bug parseDelimitedFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (bug) nq6.T(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static bug parseFrom(ByteBuffer data, r75 extensionRegistry) throws j18 {
        return (bug) nq6.b0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static bug parseFrom(ui1 data) throws j18 {
        return (bug) nq6.U(DEFAULT_INSTANCE, data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFields(int index, zf5 value) {
        value.getClass();
        ensureFieldsIsMutable();
        this.fields_.add(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOptions(int index, zpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.add(index, value);
    }

    public static bug parseFrom(ui1 data, r75 extensionRegistry) throws j18 {
        return (bug) nq6.V(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static bug parseFrom(byte[] data) throws j18 {
        return (bug) nq6.c0(DEFAULT_INSTANCE, data);
    }

    public static bug parseFrom(byte[] data, r75 extensionRegistry) throws j18 {
        return (bug) nq6.d0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static bug parseFrom(InputStream input) throws IOException {
        return (bug) nq6.Y(DEFAULT_INSTANCE, input);
    }

    public static bug parseFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (bug) nq6.Z(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static bug parseFrom(o42 input) throws IOException {
        return (bug) nq6.W(DEFAULT_INSTANCE, input);
    }

    public static bug parseFrom(o42 input, r75 extensionRegistry) throws IOException {
        return (bug) nq6.X(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
