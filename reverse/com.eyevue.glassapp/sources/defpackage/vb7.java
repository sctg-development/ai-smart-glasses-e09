package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class vb7 extends nq6<vb7, b> implements wb7 {
    public static final int ADDITIONAL_BINDINGS_FIELD_NUMBER = 11;
    public static final int BODY_FIELD_NUMBER = 7;
    public static final int CUSTOM_FIELD_NUMBER = 8;
    private static final vb7 DEFAULT_INSTANCE;
    public static final int DELETE_FIELD_NUMBER = 5;
    public static final int GET_FIELD_NUMBER = 2;
    private static volatile y0c<vb7> PARSER = null;
    public static final int PATCH_FIELD_NUMBER = 6;
    public static final int POST_FIELD_NUMBER = 4;
    public static final int PUT_FIELD_NUMBER = 3;
    public static final int RESPONSE_BODY_FIELD_NUMBER = 12;
    public static final int SELECTOR_FIELD_NUMBER = 1;
    private Object pattern_;
    private int patternCase_ = 0;
    private String selector_ = "";
    private String body_ = "";
    private String responseBody_ = "";
    private cx7.k<vb7> additionalBindings_ = nq6.x();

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

    public static final class b extends nq6.b<vb7, b> implements wb7 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAdditionalBindings(vb7 vb7Var) {
            e();
            ((vb7) this.b).addAdditionalBindings(vb7Var);
            return this;
        }

        public b addAllAdditionalBindings(Iterable<? extends vb7> iterable) {
            e();
            ((vb7) this.b).addAllAdditionalBindings(iterable);
            return this;
        }

        public b clearAdditionalBindings() {
            e();
            ((vb7) this.b).clearAdditionalBindings();
            return this;
        }

        public b clearBody() {
            e();
            ((vb7) this.b).clearBody();
            return this;
        }

        public b clearCustom() {
            e();
            ((vb7) this.b).clearCustom();
            return this;
        }

        public b clearDelete() {
            e();
            ((vb7) this.b).clearDelete();
            return this;
        }

        public b clearGet() {
            e();
            ((vb7) this.b).clearGet();
            return this;
        }

        public b clearPatch() {
            e();
            ((vb7) this.b).clearPatch();
            return this;
        }

        public b clearPattern() {
            e();
            ((vb7) this.b).clearPattern();
            return this;
        }

        public b clearPost() {
            e();
            ((vb7) this.b).clearPost();
            return this;
        }

        public b clearPut() {
            e();
            ((vb7) this.b).clearPut();
            return this;
        }

        public b clearResponseBody() {
            e();
            ((vb7) this.b).clearResponseBody();
            return this;
        }

        public b clearSelector() {
            e();
            ((vb7) this.b).clearSelector();
            return this;
        }

        @Override // defpackage.wb7
        public vb7 getAdditionalBindings(int i) {
            return ((vb7) this.b).getAdditionalBindings(i);
        }

        @Override // defpackage.wb7
        public int getAdditionalBindingsCount() {
            return ((vb7) this.b).getAdditionalBindingsCount();
        }

        @Override // defpackage.wb7
        public List<vb7> getAdditionalBindingsList() {
            return Collections.unmodifiableList(((vb7) this.b).getAdditionalBindingsList());
        }

        @Override // defpackage.wb7
        public String getBody() {
            return ((vb7) this.b).getBody();
        }

        @Override // defpackage.wb7
        public ui1 getBodyBytes() {
            return ((vb7) this.b).getBodyBytes();
        }

        @Override // defpackage.wb7
        public mc3 getCustom() {
            return ((vb7) this.b).getCustom();
        }

        @Override // defpackage.wb7
        public String getDelete() {
            return ((vb7) this.b).getDelete();
        }

        @Override // defpackage.wb7
        public ui1 getDeleteBytes() {
            return ((vb7) this.b).getDeleteBytes();
        }

        @Override // defpackage.wb7
        public String getGet() {
            return ((vb7) this.b).getGet();
        }

        @Override // defpackage.wb7
        public ui1 getGetBytes() {
            return ((vb7) this.b).getGetBytes();
        }

        @Override // defpackage.wb7
        public String getPatch() {
            return ((vb7) this.b).getPatch();
        }

        @Override // defpackage.wb7
        public ui1 getPatchBytes() {
            return ((vb7) this.b).getPatchBytes();
        }

        @Override // defpackage.wb7
        public c getPatternCase() {
            return ((vb7) this.b).getPatternCase();
        }

        @Override // defpackage.wb7
        public String getPost() {
            return ((vb7) this.b).getPost();
        }

        @Override // defpackage.wb7
        public ui1 getPostBytes() {
            return ((vb7) this.b).getPostBytes();
        }

        @Override // defpackage.wb7
        public String getPut() {
            return ((vb7) this.b).getPut();
        }

        @Override // defpackage.wb7
        public ui1 getPutBytes() {
            return ((vb7) this.b).getPutBytes();
        }

        @Override // defpackage.wb7
        public String getResponseBody() {
            return ((vb7) this.b).getResponseBody();
        }

        @Override // defpackage.wb7
        public ui1 getResponseBodyBytes() {
            return ((vb7) this.b).getResponseBodyBytes();
        }

        @Override // defpackage.wb7
        public String getSelector() {
            return ((vb7) this.b).getSelector();
        }

        @Override // defpackage.wb7
        public ui1 getSelectorBytes() {
            return ((vb7) this.b).getSelectorBytes();
        }

        @Override // defpackage.wb7
        public boolean hasCustom() {
            return ((vb7) this.b).hasCustom();
        }

        @Override // defpackage.wb7
        public boolean hasDelete() {
            return ((vb7) this.b).hasDelete();
        }

        @Override // defpackage.wb7
        public boolean hasGet() {
            return ((vb7) this.b).hasGet();
        }

        @Override // defpackage.wb7
        public boolean hasPatch() {
            return ((vb7) this.b).hasPatch();
        }

        @Override // defpackage.wb7
        public boolean hasPost() {
            return ((vb7) this.b).hasPost();
        }

        @Override // defpackage.wb7
        public boolean hasPut() {
            return ((vb7) this.b).hasPut();
        }

        public b mergeCustom(mc3 mc3Var) {
            e();
            ((vb7) this.b).mergeCustom(mc3Var);
            return this;
        }

        public b removeAdditionalBindings(int i) {
            e();
            ((vb7) this.b).removeAdditionalBindings(i);
            return this;
        }

        public b setAdditionalBindings(int i, vb7 vb7Var) {
            e();
            ((vb7) this.b).setAdditionalBindings(i, vb7Var);
            return this;
        }

        public b setBody(String str) {
            e();
            ((vb7) this.b).setBody(str);
            return this;
        }

        public b setBodyBytes(ui1 ui1Var) {
            e();
            ((vb7) this.b).setBodyBytes(ui1Var);
            return this;
        }

        public b setCustom(mc3 mc3Var) {
            e();
            ((vb7) this.b).setCustom(mc3Var);
            return this;
        }

        public b setDelete(String str) {
            e();
            ((vb7) this.b).setDelete(str);
            return this;
        }

        public b setDeleteBytes(ui1 ui1Var) {
            e();
            ((vb7) this.b).setDeleteBytes(ui1Var);
            return this;
        }

        public b setGet(String str) {
            e();
            ((vb7) this.b).setGet(str);
            return this;
        }

        public b setGetBytes(ui1 ui1Var) {
            e();
            ((vb7) this.b).setGetBytes(ui1Var);
            return this;
        }

        public b setPatch(String str) {
            e();
            ((vb7) this.b).setPatch(str);
            return this;
        }

        public b setPatchBytes(ui1 ui1Var) {
            e();
            ((vb7) this.b).setPatchBytes(ui1Var);
            return this;
        }

        public b setPost(String str) {
            e();
            ((vb7) this.b).setPost(str);
            return this;
        }

        public b setPostBytes(ui1 ui1Var) {
            e();
            ((vb7) this.b).setPostBytes(ui1Var);
            return this;
        }

        public b setPut(String str) {
            e();
            ((vb7) this.b).setPut(str);
            return this;
        }

        public b setPutBytes(ui1 ui1Var) {
            e();
            ((vb7) this.b).setPutBytes(ui1Var);
            return this;
        }

        public b setResponseBody(String str) {
            e();
            ((vb7) this.b).setResponseBody(str);
            return this;
        }

        public b setResponseBodyBytes(ui1 ui1Var) {
            e();
            ((vb7) this.b).setResponseBodyBytes(ui1Var);
            return this;
        }

        public b setSelector(String str) {
            e();
            ((vb7) this.b).setSelector(str);
            return this;
        }

        public b setSelectorBytes(ui1 ui1Var) {
            e();
            ((vb7) this.b).setSelectorBytes(ui1Var);
            return this;
        }

        private b() {
            super(vb7.DEFAULT_INSTANCE);
        }

        public b addAdditionalBindings(int i, vb7 vb7Var) {
            e();
            ((vb7) this.b).addAdditionalBindings(i, vb7Var);
            return this;
        }

        public b setAdditionalBindings(int i, b bVar) {
            e();
            ((vb7) this.b).setAdditionalBindings(i, bVar.build());
            return this;
        }

        public b setCustom(mc3.b bVar) {
            e();
            ((vb7) this.b).setCustom(bVar.build());
            return this;
        }

        public b addAdditionalBindings(b bVar) {
            e();
            ((vb7) this.b).addAdditionalBindings(bVar.build());
            return this;
        }

        public b addAdditionalBindings(int i, b bVar) {
            e();
            ((vb7) this.b).addAdditionalBindings(i, bVar.build());
            return this;
        }
    }

    public enum c {
        GET(2),
        PUT(3),
        POST(4),
        DELETE(5),
        PATCH(6),
        CUSTOM(8),
        PATTERN_NOT_SET(0);

        public final int a;

        c(int i) {
            this.a = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return PATTERN_NOT_SET;
            }
            if (i == 8) {
                return CUSTOM;
            }
            if (i == 2) {
                return GET;
            }
            if (i == 3) {
                return PUT;
            }
            if (i == 4) {
                return POST;
            }
            if (i == 5) {
                return DELETE;
            }
            if (i != 6) {
                return null;
            }
            return PATCH;
        }

        public int getNumber() {
            return this.a;
        }

        @Deprecated
        public static c valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        vb7 vb7Var = new vb7();
        DEFAULT_INSTANCE = vb7Var;
        nq6.h0(vb7.class, vb7Var);
    }

    private vb7() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAdditionalBindings(vb7 vb7Var) {
        vb7Var.getClass();
        ensureAdditionalBindingsIsMutable();
        this.additionalBindings_.add(vb7Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllAdditionalBindings(Iterable<? extends vb7> iterable) {
        ensureAdditionalBindingsIsMutable();
        e3.b(iterable, this.additionalBindings_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAdditionalBindings() {
        this.additionalBindings_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBody() {
        this.body_ = getDefaultInstance().getBody();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCustom() {
        if (this.patternCase_ == 8) {
            this.patternCase_ = 0;
            this.pattern_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDelete() {
        if (this.patternCase_ == 5) {
            this.patternCase_ = 0;
            this.pattern_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGet() {
        if (this.patternCase_ == 2) {
            this.patternCase_ = 0;
            this.pattern_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPatch() {
        if (this.patternCase_ == 6) {
            this.patternCase_ = 0;
            this.pattern_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPattern() {
        this.patternCase_ = 0;
        this.pattern_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPost() {
        if (this.patternCase_ == 4) {
            this.patternCase_ = 0;
            this.pattern_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPut() {
        if (this.patternCase_ == 3) {
            this.patternCase_ = 0;
            this.pattern_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearResponseBody() {
        this.responseBody_ = getDefaultInstance().getResponseBody();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSelector() {
        this.selector_ = getDefaultInstance().getSelector();
    }

    private void ensureAdditionalBindingsIsMutable() {
        cx7.k<vb7> kVar = this.additionalBindings_;
        if (kVar.isModifiable()) {
            return;
        }
        this.additionalBindings_ = nq6.P(kVar);
    }

    public static vb7 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeCustom(mc3 mc3Var) {
        mc3Var.getClass();
        if (this.patternCase_ != 8 || this.pattern_ == mc3.getDefaultInstance()) {
            this.pattern_ = mc3Var;
        } else {
            this.pattern_ = mc3.newBuilder((mc3) this.pattern_).mergeFrom(mc3Var).buildPartial();
        }
        this.patternCase_ = 8;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static vb7 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (vb7) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static vb7 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (vb7) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<vb7> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAdditionalBindings(int i) {
        ensureAdditionalBindingsIsMutable();
        this.additionalBindings_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAdditionalBindings(int i, vb7 vb7Var) {
        vb7Var.getClass();
        ensureAdditionalBindingsIsMutable();
        this.additionalBindings_.set(i, vb7Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBody(String str) {
        str.getClass();
        this.body_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBodyBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.body_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCustom(mc3 mc3Var) {
        mc3Var.getClass();
        this.pattern_ = mc3Var;
        this.patternCase_ = 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDelete(String str) {
        str.getClass();
        this.patternCase_ = 5;
        this.pattern_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDeleteBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.pattern_ = ui1Var.toStringUtf8();
        this.patternCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGet(String str) {
        str.getClass();
        this.patternCase_ = 2;
        this.pattern_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGetBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.pattern_ = ui1Var.toStringUtf8();
        this.patternCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPatch(String str) {
        str.getClass();
        this.patternCase_ = 6;
        this.pattern_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPatchBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.pattern_ = ui1Var.toStringUtf8();
        this.patternCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPost(String str) {
        str.getClass();
        this.patternCase_ = 4;
        this.pattern_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPostBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.pattern_ = ui1Var.toStringUtf8();
        this.patternCase_ = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPut(String str) {
        str.getClass();
        this.patternCase_ = 3;
        this.pattern_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPutBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.pattern_ = ui1Var.toStringUtf8();
        this.patternCase_ = 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResponseBody(String str) {
        str.getClass();
        this.responseBody_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResponseBodyBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.responseBody_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelector(String str) {
        str.getClass();
        this.selector_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSelectorBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.selector_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.wb7
    public vb7 getAdditionalBindings(int i) {
        return this.additionalBindings_.get(i);
    }

    @Override // defpackage.wb7
    public int getAdditionalBindingsCount() {
        return this.additionalBindings_.size();
    }

    @Override // defpackage.wb7
    public List<vb7> getAdditionalBindingsList() {
        return this.additionalBindings_;
    }

    public wb7 getAdditionalBindingsOrBuilder(int i) {
        return this.additionalBindings_.get(i);
    }

    public List<? extends wb7> getAdditionalBindingsOrBuilderList() {
        return this.additionalBindings_;
    }

    @Override // defpackage.wb7
    public String getBody() {
        return this.body_;
    }

    @Override // defpackage.wb7
    public ui1 getBodyBytes() {
        return ui1.copyFromUtf8(this.body_);
    }

    @Override // defpackage.wb7
    public mc3 getCustom() {
        return this.patternCase_ == 8 ? (mc3) this.pattern_ : mc3.getDefaultInstance();
    }

    @Override // defpackage.wb7
    public String getDelete() {
        return this.patternCase_ == 5 ? (String) this.pattern_ : "";
    }

    @Override // defpackage.wb7
    public ui1 getDeleteBytes() {
        return ui1.copyFromUtf8(this.patternCase_ == 5 ? (String) this.pattern_ : "");
    }

    @Override // defpackage.wb7
    public String getGet() {
        return this.patternCase_ == 2 ? (String) this.pattern_ : "";
    }

    @Override // defpackage.wb7
    public ui1 getGetBytes() {
        return ui1.copyFromUtf8(this.patternCase_ == 2 ? (String) this.pattern_ : "");
    }

    @Override // defpackage.wb7
    public String getPatch() {
        return this.patternCase_ == 6 ? (String) this.pattern_ : "";
    }

    @Override // defpackage.wb7
    public ui1 getPatchBytes() {
        return ui1.copyFromUtf8(this.patternCase_ == 6 ? (String) this.pattern_ : "");
    }

    @Override // defpackage.wb7
    public c getPatternCase() {
        return c.forNumber(this.patternCase_);
    }

    @Override // defpackage.wb7
    public String getPost() {
        return this.patternCase_ == 4 ? (String) this.pattern_ : "";
    }

    @Override // defpackage.wb7
    public ui1 getPostBytes() {
        return ui1.copyFromUtf8(this.patternCase_ == 4 ? (String) this.pattern_ : "");
    }

    @Override // defpackage.wb7
    public String getPut() {
        return this.patternCase_ == 3 ? (String) this.pattern_ : "";
    }

    @Override // defpackage.wb7
    public ui1 getPutBytes() {
        return ui1.copyFromUtf8(this.patternCase_ == 3 ? (String) this.pattern_ : "");
    }

    @Override // defpackage.wb7
    public String getResponseBody() {
        return this.responseBody_;
    }

    @Override // defpackage.wb7
    public ui1 getResponseBodyBytes() {
        return ui1.copyFromUtf8(this.responseBody_);
    }

    @Override // defpackage.wb7
    public String getSelector() {
        return this.selector_;
    }

    @Override // defpackage.wb7
    public ui1 getSelectorBytes() {
        return ui1.copyFromUtf8(this.selector_);
    }

    @Override // defpackage.wb7
    public boolean hasCustom() {
        return this.patternCase_ == 8;
    }

    @Override // defpackage.wb7
    public boolean hasDelete() {
        return this.patternCase_ == 5;
    }

    @Override // defpackage.wb7
    public boolean hasGet() {
        return this.patternCase_ == 2;
    }

    @Override // defpackage.wb7
    public boolean hasPatch() {
        return this.patternCase_ == 6;
    }

    @Override // defpackage.wb7
    public boolean hasPost() {
        return this.patternCase_ == 4;
    }

    @Override // defpackage.wb7
    public boolean hasPut() {
        return this.patternCase_ == 3;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new vb7();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\n\u0001\u0000\u0001\f\n\u0000\u0001\u0000\u0001Ȉ\u0002Ȼ\u0000\u0003Ȼ\u0000\u0004Ȼ\u0000\u0005Ȼ\u0000\u0006Ȼ\u0000\u0007Ȉ\b<\u0000\u000b\u001b\fȈ", new Object[]{"pattern_", "patternCase_", "selector_", "body_", mc3.class, "additionalBindings_", vb7.class, "responseBody_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<vb7> cVar = PARSER;
                if (cVar == null) {
                    synchronized (vb7.class) {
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

    public static b newBuilder(vb7 vb7Var) {
        return DEFAULT_INSTANCE.o(vb7Var);
    }

    public static vb7 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (vb7) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static vb7 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (vb7) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static vb7 parseFrom(ui1 ui1Var) throws j18 {
        return (vb7) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAdditionalBindings(int i, vb7 vb7Var) {
        vb7Var.getClass();
        ensureAdditionalBindingsIsMutable();
        this.additionalBindings_.add(i, vb7Var);
    }

    public static vb7 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (vb7) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static vb7 parseFrom(byte[] bArr) throws j18 {
        return (vb7) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static vb7 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (vb7) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static vb7 parseFrom(InputStream inputStream) throws IOException {
        return (vb7) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static vb7 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (vb7) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static vb7 parseFrom(o42 o42Var) throws IOException {
        return (vb7) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static vb7 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (vb7) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
