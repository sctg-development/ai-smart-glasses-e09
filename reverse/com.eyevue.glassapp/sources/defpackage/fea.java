package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class fea extends nq6<fea, b> implements jea {
    private static final fea DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 6;
    private static volatile y0c<fea> PARSER = null;
    public static final int REQUEST_STREAMING_FIELD_NUMBER = 3;
    public static final int REQUEST_TYPE_URL_FIELD_NUMBER = 2;
    public static final int RESPONSE_STREAMING_FIELD_NUMBER = 5;
    public static final int RESPONSE_TYPE_URL_FIELD_NUMBER = 4;
    public static final int SYNTAX_FIELD_NUMBER = 7;
    private boolean requestStreaming_;
    private boolean responseStreaming_;
    private int syntax_;
    private String name_ = "";
    private String requestTypeUrl_ = "";
    private String responseTypeUrl_ = "";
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

    public static final class b extends nq6.b<fea, b> implements jea {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllOptions(Iterable<? extends zpb> values) {
            e();
            ((fea) this.b).addAllOptions(values);
            return this;
        }

        public b addOptions(zpb value) {
            e();
            ((fea) this.b).addOptions(value);
            return this;
        }

        public b clearName() {
            e();
            ((fea) this.b).clearName();
            return this;
        }

        public b clearOptions() {
            e();
            ((fea) this.b).clearOptions();
            return this;
        }

        public b clearRequestStreaming() {
            e();
            ((fea) this.b).clearRequestStreaming();
            return this;
        }

        public b clearRequestTypeUrl() {
            e();
            ((fea) this.b).clearRequestTypeUrl();
            return this;
        }

        public b clearResponseStreaming() {
            e();
            ((fea) this.b).clearResponseStreaming();
            return this;
        }

        public b clearResponseTypeUrl() {
            e();
            ((fea) this.b).clearResponseTypeUrl();
            return this;
        }

        public b clearSyntax() {
            e();
            ((fea) this.b).clearSyntax();
            return this;
        }

        @Override // defpackage.jea
        public String getName() {
            return ((fea) this.b).getName();
        }

        @Override // defpackage.jea
        public ui1 getNameBytes() {
            return ((fea) this.b).getNameBytes();
        }

        @Override // defpackage.jea
        public zpb getOptions(int index) {
            return ((fea) this.b).getOptions(index);
        }

        @Override // defpackage.jea
        public int getOptionsCount() {
            return ((fea) this.b).getOptionsCount();
        }

        @Override // defpackage.jea
        public List<zpb> getOptionsList() {
            return Collections.unmodifiableList(((fea) this.b).getOptionsList());
        }

        @Override // defpackage.jea
        public boolean getRequestStreaming() {
            return ((fea) this.b).getRequestStreaming();
        }

        @Override // defpackage.jea
        public String getRequestTypeUrl() {
            return ((fea) this.b).getRequestTypeUrl();
        }

        @Override // defpackage.jea
        public ui1 getRequestTypeUrlBytes() {
            return ((fea) this.b).getRequestTypeUrlBytes();
        }

        @Override // defpackage.jea
        public boolean getResponseStreaming() {
            return ((fea) this.b).getResponseStreaming();
        }

        @Override // defpackage.jea
        public String getResponseTypeUrl() {
            return ((fea) this.b).getResponseTypeUrl();
        }

        @Override // defpackage.jea
        public ui1 getResponseTypeUrlBytes() {
            return ((fea) this.b).getResponseTypeUrlBytes();
        }

        @Override // defpackage.jea
        public stf getSyntax() {
            return ((fea) this.b).getSyntax();
        }

        @Override // defpackage.jea
        public int getSyntaxValue() {
            return ((fea) this.b).getSyntaxValue();
        }

        public b removeOptions(int index) {
            e();
            ((fea) this.b).removeOptions(index);
            return this;
        }

        public b setName(String value) {
            e();
            ((fea) this.b).setName(value);
            return this;
        }

        public b setNameBytes(ui1 value) {
            e();
            ((fea) this.b).setNameBytes(value);
            return this;
        }

        public b setOptions(int index, zpb value) {
            e();
            ((fea) this.b).setOptions(index, value);
            return this;
        }

        public b setRequestStreaming(boolean value) {
            e();
            ((fea) this.b).setRequestStreaming(value);
            return this;
        }

        public b setRequestTypeUrl(String value) {
            e();
            ((fea) this.b).setRequestTypeUrl(value);
            return this;
        }

        public b setRequestTypeUrlBytes(ui1 value) {
            e();
            ((fea) this.b).setRequestTypeUrlBytes(value);
            return this;
        }

        public b setResponseStreaming(boolean value) {
            e();
            ((fea) this.b).setResponseStreaming(value);
            return this;
        }

        public b setResponseTypeUrl(String value) {
            e();
            ((fea) this.b).setResponseTypeUrl(value);
            return this;
        }

        public b setResponseTypeUrlBytes(ui1 value) {
            e();
            ((fea) this.b).setResponseTypeUrlBytes(value);
            return this;
        }

        public b setSyntax(stf value) {
            e();
            ((fea) this.b).setSyntax(value);
            return this;
        }

        public b setSyntaxValue(int value) {
            e();
            ((fea) this.b).setSyntaxValue(value);
            return this;
        }

        private b() {
            super(fea.DEFAULT_INSTANCE);
        }

        public b addOptions(int index, zpb value) {
            e();
            ((fea) this.b).addOptions(index, value);
            return this;
        }

        public b setOptions(int index, zpb.b builderForValue) {
            e();
            ((fea) this.b).setOptions(index, builderForValue.build());
            return this;
        }

        public b addOptions(zpb.b builderForValue) {
            e();
            ((fea) this.b).addOptions(builderForValue.build());
            return this;
        }

        public b addOptions(int index, zpb.b builderForValue) {
            e();
            ((fea) this.b).addOptions(index, builderForValue.build());
            return this;
        }
    }

    static {
        fea feaVar = new fea();
        DEFAULT_INSTANCE = feaVar;
        nq6.h0(fea.class, feaVar);
    }

    private fea() {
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
    public void clearOptions() {
        this.options_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequestStreaming() {
        this.requestStreaming_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequestTypeUrl() {
        this.requestTypeUrl_ = getDefaultInstance().getRequestTypeUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResponseStreaming() {
        this.responseStreaming_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResponseTypeUrl() {
        this.responseTypeUrl_ = getDefaultInstance().getResponseTypeUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSyntax() {
        this.syntax_ = 0;
    }

    private void ensureOptionsIsMutable() {
        cx7.k<zpb> kVar = this.options_;
        if (kVar.isModifiable()) {
            return;
        }
        this.options_ = nq6.P(kVar);
    }

    public static fea getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static fea parseDelimitedFrom(InputStream input) throws IOException {
        return (fea) nq6.S(DEFAULT_INSTANCE, input);
    }

    public static fea parseFrom(ByteBuffer data) throws j18 {
        return (fea) nq6.a0(DEFAULT_INSTANCE, data);
    }

    public static y0c<fea> parser() {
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
    public void setOptions(int index, zpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.set(index, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestStreaming(boolean value) {
        this.requestStreaming_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestTypeUrl(String value) {
        value.getClass();
        this.requestTypeUrl_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequestTypeUrlBytes(ui1 value) {
        e3.c(value);
        this.requestTypeUrl_ = value.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResponseStreaming(boolean value) {
        this.responseStreaming_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResponseTypeUrl(String value) {
        value.getClass();
        this.responseTypeUrl_ = value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResponseTypeUrlBytes(ui1 value) {
        e3.c(value);
        this.responseTypeUrl_ = value.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSyntax(stf value) {
        this.syntax_ = value.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSyntaxValue(int value) {
        this.syntax_ = value;
    }

    @Override // defpackage.jea
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.jea
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.jea
    public zpb getOptions(int index) {
        return this.options_.get(index);
    }

    @Override // defpackage.jea
    public int getOptionsCount() {
        return this.options_.size();
    }

    @Override // defpackage.jea
    public List<zpb> getOptionsList() {
        return this.options_;
    }

    public aqb getOptionsOrBuilder(int index) {
        return this.options_.get(index);
    }

    public List<? extends aqb> getOptionsOrBuilderList() {
        return this.options_;
    }

    @Override // defpackage.jea
    public boolean getRequestStreaming() {
        return this.requestStreaming_;
    }

    @Override // defpackage.jea
    public String getRequestTypeUrl() {
        return this.requestTypeUrl_;
    }

    @Override // defpackage.jea
    public ui1 getRequestTypeUrlBytes() {
        return ui1.copyFromUtf8(this.requestTypeUrl_);
    }

    @Override // defpackage.jea
    public boolean getResponseStreaming() {
        return this.responseStreaming_;
    }

    @Override // defpackage.jea
    public String getResponseTypeUrl() {
        return this.responseTypeUrl_;
    }

    @Override // defpackage.jea
    public ui1 getResponseTypeUrlBytes() {
        return ui1.copyFromUtf8(this.responseTypeUrl_);
    }

    @Override // defpackage.jea
    public stf getSyntax() {
        stf stfVarForNumber = stf.forNumber(this.syntax_);
        return stfVarForNumber == null ? stf.UNRECOGNIZED : stfVarForNumber;
    }

    @Override // defpackage.jea
    public int getSyntaxValue() {
        return this.syntax_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new fea();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\u0007\u0004Ȉ\u0005\u0007\u0006\u001b\u0007\f", new Object[]{"name_", "requestTypeUrl_", "requestStreaming_", "responseTypeUrl_", "responseStreaming_", "options_", zpb.class, "syntax_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<fea> cVar = PARSER;
                if (cVar == null) {
                    synchronized (fea.class) {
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

    public static b newBuilder(fea prototype) {
        return DEFAULT_INSTANCE.o(prototype);
    }

    public static fea parseDelimitedFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (fea) nq6.T(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static fea parseFrom(ByteBuffer data, r75 extensionRegistry) throws j18 {
        return (fea) nq6.b0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static fea parseFrom(ui1 data) throws j18 {
        return (fea) nq6.U(DEFAULT_INSTANCE, data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOptions(int index, zpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.add(index, value);
    }

    public static fea parseFrom(ui1 data, r75 extensionRegistry) throws j18 {
        return (fea) nq6.V(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static fea parseFrom(byte[] data) throws j18 {
        return (fea) nq6.c0(DEFAULT_INSTANCE, data);
    }

    public static fea parseFrom(byte[] data, r75 extensionRegistry) throws j18 {
        return (fea) nq6.d0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static fea parseFrom(InputStream input) throws IOException {
        return (fea) nq6.Y(DEFAULT_INSTANCE, input);
    }

    public static fea parseFrom(InputStream input, r75 extensionRegistry) throws IOException {
        return (fea) nq6.Z(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static fea parseFrom(o42 input) throws IOException {
        return (fea) nq6.W(DEFAULT_INSTANCE, input);
    }

    public static fea parseFrom(o42 input, r75 extensionRegistry) throws IOException {
        return (fea) nq6.X(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
