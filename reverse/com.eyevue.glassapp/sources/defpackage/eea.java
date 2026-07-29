package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class eea extends mq6<eea, b> implements kea {
    private static final eea DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    public static final int OPTIONS_FIELD_NUMBER = 6;
    private static volatile z0c<eea> PARSER = null;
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

    public static final class b extends mq6.b<eea, b> implements kea {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllOptions(Iterable<? extends xpb> values) {
            e();
            ((eea) this.b).addAllOptions(values);
            return this;
        }

        public b addOptions(xpb value) {
            e();
            ((eea) this.b).addOptions(value);
            return this;
        }

        public b clearName() {
            e();
            ((eea) this.b).clearName();
            return this;
        }

        public b clearOptions() {
            e();
            ((eea) this.b).clearOptions();
            return this;
        }

        public b clearRequestStreaming() {
            e();
            ((eea) this.b).clearRequestStreaming();
            return this;
        }

        public b clearRequestTypeUrl() {
            e();
            ((eea) this.b).clearRequestTypeUrl();
            return this;
        }

        public b clearResponseStreaming() {
            e();
            ((eea) this.b).clearResponseStreaming();
            return this;
        }

        public b clearResponseTypeUrl() {
            e();
            ((eea) this.b).clearResponseTypeUrl();
            return this;
        }

        public b clearSyntax() {
            e();
            ((eea) this.b).clearSyntax();
            return this;
        }

        @Override // defpackage.kea
        public String getName() {
            return ((eea) this.b).getName();
        }

        @Override // defpackage.kea
        public vi1 getNameBytes() {
            return ((eea) this.b).getNameBytes();
        }

        @Override // defpackage.kea
        public xpb getOptions(int index) {
            return ((eea) this.b).getOptions(index);
        }

        @Override // defpackage.kea
        public int getOptionsCount() {
            return ((eea) this.b).getOptionsCount();
        }

        @Override // defpackage.kea
        public List<xpb> getOptionsList() {
            return Collections.unmodifiableList(((eea) this.b).getOptionsList());
        }

        @Override // defpackage.kea
        public boolean getRequestStreaming() {
            return ((eea) this.b).getRequestStreaming();
        }

        @Override // defpackage.kea
        public String getRequestTypeUrl() {
            return ((eea) this.b).getRequestTypeUrl();
        }

        @Override // defpackage.kea
        public vi1 getRequestTypeUrlBytes() {
            return ((eea) this.b).getRequestTypeUrlBytes();
        }

        @Override // defpackage.kea
        public boolean getResponseStreaming() {
            return ((eea) this.b).getResponseStreaming();
        }

        @Override // defpackage.kea
        public String getResponseTypeUrl() {
            return ((eea) this.b).getResponseTypeUrl();
        }

        @Override // defpackage.kea
        public vi1 getResponseTypeUrlBytes() {
            return ((eea) this.b).getResponseTypeUrlBytes();
        }

        @Override // defpackage.kea
        public rtf getSyntax() {
            return ((eea) this.b).getSyntax();
        }

        @Override // defpackage.kea
        public int getSyntaxValue() {
            return ((eea) this.b).getSyntaxValue();
        }

        public b removeOptions(int index) {
            e();
            ((eea) this.b).removeOptions(index);
            return this;
        }

        public b setName(String value) {
            e();
            ((eea) this.b).setName(value);
            return this;
        }

        public b setNameBytes(vi1 value) {
            e();
            ((eea) this.b).setNameBytes(value);
            return this;
        }

        public b setOptions(int index, xpb value) {
            e();
            ((eea) this.b).setOptions(index, value);
            return this;
        }

        public b setRequestStreaming(boolean value) {
            e();
            ((eea) this.b).setRequestStreaming(value);
            return this;
        }

        public b setRequestTypeUrl(String value) {
            e();
            ((eea) this.b).setRequestTypeUrl(value);
            return this;
        }

        public b setRequestTypeUrlBytes(vi1 value) {
            e();
            ((eea) this.b).setRequestTypeUrlBytes(value);
            return this;
        }

        public b setResponseStreaming(boolean value) {
            e();
            ((eea) this.b).setResponseStreaming(value);
            return this;
        }

        public b setResponseTypeUrl(String value) {
            e();
            ((eea) this.b).setResponseTypeUrl(value);
            return this;
        }

        public b setResponseTypeUrlBytes(vi1 value) {
            e();
            ((eea) this.b).setResponseTypeUrlBytes(value);
            return this;
        }

        public b setSyntax(rtf value) {
            e();
            ((eea) this.b).setSyntax(value);
            return this;
        }

        public b setSyntaxValue(int value) {
            e();
            ((eea) this.b).setSyntaxValue(value);
            return this;
        }

        private b() {
            super(eea.DEFAULT_INSTANCE);
        }

        public b addOptions(int index, xpb value) {
            e();
            ((eea) this.b).addOptions(index, value);
            return this;
        }

        public b setOptions(int index, xpb.b builderForValue) {
            e();
            ((eea) this.b).setOptions(index, builderForValue.build());
            return this;
        }

        public b addOptions(xpb.b builderForValue) {
            e();
            ((eea) this.b).addOptions(builderForValue.build());
            return this;
        }

        public b addOptions(int index, xpb.b builderForValue) {
            e();
            ((eea) this.b).addOptions(index, builderForValue.build());
            return this;
        }
    }

    static {
        eea eeaVar = new eea();
        DEFAULT_INSTANCE = eeaVar;
        mq6.g0(eea.class, eeaVar);
    }

    private eea() {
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
    public void clearOptions() {
        this.options_ = mq6.w();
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
        bx7.l<xpb> lVar = this.options_;
        if (lVar.isModifiable()) {
            return;
        }
        this.options_ = mq6.O(lVar);
    }

    public static eea getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.m();
    }

    public static eea parseDelimitedFrom(InputStream input) throws IOException {
        return (eea) mq6.R(DEFAULT_INSTANCE, input);
    }

    public static eea parseFrom(ByteBuffer data) throws i18 {
        return (eea) mq6.Z(DEFAULT_INSTANCE, data);
    }

    public static z0c<eea> parser() {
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
    public void setOptions(int index, xpb value) {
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
    public void setRequestTypeUrlBytes(vi1 value) {
        d3.b(value);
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
    public void setResponseTypeUrlBytes(vi1 value) {
        d3.b(value);
        this.responseTypeUrl_ = value.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSyntax(rtf value) {
        this.syntax_ = value.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSyntaxValue(int value) {
        this.syntax_ = value;
    }

    @Override // defpackage.kea
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.kea
    public vi1 getNameBytes() {
        return vi1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.kea
    public xpb getOptions(int index) {
        return this.options_.get(index);
    }

    @Override // defpackage.kea
    public int getOptionsCount() {
        return this.options_.size();
    }

    @Override // defpackage.kea
    public List<xpb> getOptionsList() {
        return this.options_;
    }

    public bqb getOptionsOrBuilder(int index) {
        return this.options_.get(index);
    }

    public List<? extends bqb> getOptionsOrBuilderList() {
        return this.options_;
    }

    @Override // defpackage.kea
    public boolean getRequestStreaming() {
        return this.requestStreaming_;
    }

    @Override // defpackage.kea
    public String getRequestTypeUrl() {
        return this.requestTypeUrl_;
    }

    @Override // defpackage.kea
    public vi1 getRequestTypeUrlBytes() {
        return vi1.copyFromUtf8(this.requestTypeUrl_);
    }

    @Override // defpackage.kea
    public boolean getResponseStreaming() {
        return this.responseStreaming_;
    }

    @Override // defpackage.kea
    public String getResponseTypeUrl() {
        return this.responseTypeUrl_;
    }

    @Override // defpackage.kea
    public vi1 getResponseTypeUrlBytes() {
        return vi1.copyFromUtf8(this.responseTypeUrl_);
    }

    @Override // defpackage.kea
    public rtf getSyntax() {
        rtf rtfVarForNumber = rtf.forNumber(this.syntax_);
        return rtfVarForNumber == null ? rtf.UNRECOGNIZED : rtfVarForNumber;
    }

    @Override // defpackage.kea
    public int getSyntaxValue() {
        return this.syntax_;
    }

    @Override // defpackage.mq6
    public final Object q(mq6.i method, Object arg0, Object arg1) {
        a aVar = null;
        switch (a.a[method.ordinal()]) {
            case 1:
                return new eea();
            case 2:
                return new b(aVar);
            case 3:
                return mq6.P(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0000\u0001\u0007\u0007\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\u0007\u0004Ȉ\u0005\u0007\u0006\u001b\u0007\f", new Object[]{"name_", "requestTypeUrl_", "requestStreaming_", "responseTypeUrl_", "responseStreaming_", "options_", xpb.class, "syntax_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                z0c<eea> cVar = PARSER;
                if (cVar == null) {
                    synchronized (eea.class) {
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

    public static b newBuilder(eea prototype) {
        return DEFAULT_INSTANCE.n(prototype);
    }

    public static eea parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (eea) mq6.S(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static eea parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18 {
        return (eea) mq6.a0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static eea parseFrom(vi1 data) throws i18 {
        return (eea) mq6.T(DEFAULT_INSTANCE, data);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOptions(int index, xpb value) {
        value.getClass();
        ensureOptionsIsMutable();
        this.options_.add(index, value);
    }

    public static eea parseFrom(vi1 data, q75 extensionRegistry) throws i18 {
        return (eea) mq6.U(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static eea parseFrom(byte[] data) throws i18 {
        return (eea) mq6.b0(DEFAULT_INSTANCE, data);
    }

    public static eea parseFrom(byte[] data, q75 extensionRegistry) throws i18 {
        return (eea) mq6.c0(DEFAULT_INSTANCE, data, extensionRegistry);
    }

    public static eea parseFrom(InputStream input) throws IOException {
        return (eea) mq6.X(DEFAULT_INSTANCE, input);
    }

    public static eea parseFrom(InputStream input, q75 extensionRegistry) throws IOException {
        return (eea) mq6.Y(DEFAULT_INSTANCE, input, extensionRegistry);
    }

    public static eea parseFrom(n42 input) throws IOException {
        return (eea) mq6.V(DEFAULT_INSTANCE, input);
    }

    public static eea parseFrom(n42 input, q75 extensionRegistry) throws IOException {
        return (eea) mq6.W(DEFAULT_INSTANCE, input, extensionRegistry);
    }
}
