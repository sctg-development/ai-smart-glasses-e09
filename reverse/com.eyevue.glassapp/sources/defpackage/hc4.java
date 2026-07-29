package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class hc4 extends nq6<hc4, b> implements ic4 {
    private static final hc4 DEFAULT_INSTANCE;
    public static final int DOCUMENTATION_ROOT_URL_FIELD_NUMBER = 4;
    public static final int OVERVIEW_FIELD_NUMBER = 2;
    public static final int PAGES_FIELD_NUMBER = 5;
    private static volatile y0c<hc4> PARSER = null;
    public static final int RULES_FIELD_NUMBER = 3;
    public static final int SUMMARY_FIELD_NUMBER = 1;
    private String summary_ = "";
    private cx7.k<hub> pages_ = nq6.x();
    private cx7.k<kc4> rules_ = nq6.x();
    private String documentationRootUrl_ = "";
    private String overview_ = "";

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

    public static final class b extends nq6.b<hc4, b> implements ic4 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllPages(Iterable<? extends hub> iterable) {
            e();
            ((hc4) this.b).addAllPages(iterable);
            return this;
        }

        public b addAllRules(Iterable<? extends kc4> iterable) {
            e();
            ((hc4) this.b).addAllRules(iterable);
            return this;
        }

        public b addPages(hub hubVar) {
            e();
            ((hc4) this.b).addPages(hubVar);
            return this;
        }

        public b addRules(kc4 kc4Var) {
            e();
            ((hc4) this.b).addRules(kc4Var);
            return this;
        }

        public b clearDocumentationRootUrl() {
            e();
            ((hc4) this.b).clearDocumentationRootUrl();
            return this;
        }

        public b clearOverview() {
            e();
            ((hc4) this.b).clearOverview();
            return this;
        }

        public b clearPages() {
            e();
            ((hc4) this.b).clearPages();
            return this;
        }

        public b clearRules() {
            e();
            ((hc4) this.b).clearRules();
            return this;
        }

        public b clearSummary() {
            e();
            ((hc4) this.b).clearSummary();
            return this;
        }

        @Override // defpackage.ic4
        public String getDocumentationRootUrl() {
            return ((hc4) this.b).getDocumentationRootUrl();
        }

        @Override // defpackage.ic4
        public ui1 getDocumentationRootUrlBytes() {
            return ((hc4) this.b).getDocumentationRootUrlBytes();
        }

        @Override // defpackage.ic4
        public String getOverview() {
            return ((hc4) this.b).getOverview();
        }

        @Override // defpackage.ic4
        public ui1 getOverviewBytes() {
            return ((hc4) this.b).getOverviewBytes();
        }

        @Override // defpackage.ic4
        public hub getPages(int i) {
            return ((hc4) this.b).getPages(i);
        }

        @Override // defpackage.ic4
        public int getPagesCount() {
            return ((hc4) this.b).getPagesCount();
        }

        @Override // defpackage.ic4
        public List<hub> getPagesList() {
            return Collections.unmodifiableList(((hc4) this.b).getPagesList());
        }

        @Override // defpackage.ic4
        public kc4 getRules(int i) {
            return ((hc4) this.b).getRules(i);
        }

        @Override // defpackage.ic4
        public int getRulesCount() {
            return ((hc4) this.b).getRulesCount();
        }

        @Override // defpackage.ic4
        public List<kc4> getRulesList() {
            return Collections.unmodifiableList(((hc4) this.b).getRulesList());
        }

        @Override // defpackage.ic4
        public String getSummary() {
            return ((hc4) this.b).getSummary();
        }

        @Override // defpackage.ic4
        public ui1 getSummaryBytes() {
            return ((hc4) this.b).getSummaryBytes();
        }

        public b removePages(int i) {
            e();
            ((hc4) this.b).removePages(i);
            return this;
        }

        public b removeRules(int i) {
            e();
            ((hc4) this.b).removeRules(i);
            return this;
        }

        public b setDocumentationRootUrl(String str) {
            e();
            ((hc4) this.b).setDocumentationRootUrl(str);
            return this;
        }

        public b setDocumentationRootUrlBytes(ui1 ui1Var) {
            e();
            ((hc4) this.b).setDocumentationRootUrlBytes(ui1Var);
            return this;
        }

        public b setOverview(String str) {
            e();
            ((hc4) this.b).setOverview(str);
            return this;
        }

        public b setOverviewBytes(ui1 ui1Var) {
            e();
            ((hc4) this.b).setOverviewBytes(ui1Var);
            return this;
        }

        public b setPages(int i, hub hubVar) {
            e();
            ((hc4) this.b).setPages(i, hubVar);
            return this;
        }

        public b setRules(int i, kc4 kc4Var) {
            e();
            ((hc4) this.b).setRules(i, kc4Var);
            return this;
        }

        public b setSummary(String str) {
            e();
            ((hc4) this.b).setSummary(str);
            return this;
        }

        public b setSummaryBytes(ui1 ui1Var) {
            e();
            ((hc4) this.b).setSummaryBytes(ui1Var);
            return this;
        }

        private b() {
            super(hc4.DEFAULT_INSTANCE);
        }

        public b addPages(int i, hub hubVar) {
            e();
            ((hc4) this.b).addPages(i, hubVar);
            return this;
        }

        public b addRules(int i, kc4 kc4Var) {
            e();
            ((hc4) this.b).addRules(i, kc4Var);
            return this;
        }

        public b setPages(int i, hub.b bVar) {
            e();
            ((hc4) this.b).setPages(i, bVar.build());
            return this;
        }

        public b setRules(int i, kc4.b bVar) {
            e();
            ((hc4) this.b).setRules(i, bVar.build());
            return this;
        }

        public b addPages(hub.b bVar) {
            e();
            ((hc4) this.b).addPages(bVar.build());
            return this;
        }

        public b addRules(kc4.b bVar) {
            e();
            ((hc4) this.b).addRules(bVar.build());
            return this;
        }

        public b addPages(int i, hub.b bVar) {
            e();
            ((hc4) this.b).addPages(i, bVar.build());
            return this;
        }

        public b addRules(int i, kc4.b bVar) {
            e();
            ((hc4) this.b).addRules(i, bVar.build());
            return this;
        }
    }

    static {
        hc4 hc4Var = new hc4();
        DEFAULT_INSTANCE = hc4Var;
        nq6.h0(hc4.class, hc4Var);
    }

    private hc4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllPages(Iterable<? extends hub> iterable) {
        ensurePagesIsMutable();
        e3.b(iterable, this.pages_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRules(Iterable<? extends kc4> iterable) {
        ensureRulesIsMutable();
        e3.b(iterable, this.rules_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPages(hub hubVar) {
        hubVar.getClass();
        ensurePagesIsMutable();
        this.pages_.add(hubVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRules(kc4 kc4Var) {
        kc4Var.getClass();
        ensureRulesIsMutable();
        this.rules_.add(kc4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDocumentationRootUrl() {
        this.documentationRootUrl_ = getDefaultInstance().getDocumentationRootUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOverview() {
        this.overview_ = getDefaultInstance().getOverview();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPages() {
        this.pages_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRules() {
        this.rules_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSummary() {
        this.summary_ = getDefaultInstance().getSummary();
    }

    private void ensurePagesIsMutable() {
        cx7.k<hub> kVar = this.pages_;
        if (kVar.isModifiable()) {
            return;
        }
        this.pages_ = nq6.P(kVar);
    }

    private void ensureRulesIsMutable() {
        cx7.k<kc4> kVar = this.rules_;
        if (kVar.isModifiable()) {
            return;
        }
        this.rules_ = nq6.P(kVar);
    }

    public static hc4 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static hc4 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (hc4) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static hc4 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (hc4) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<hc4> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removePages(int i) {
        ensurePagesIsMutable();
        this.pages_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRules(int i) {
        ensureRulesIsMutable();
        this.rules_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocumentationRootUrl(String str) {
        str.getClass();
        this.documentationRootUrl_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDocumentationRootUrlBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.documentationRootUrl_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOverview(String str) {
        str.getClass();
        this.overview_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOverviewBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.overview_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPages(int i, hub hubVar) {
        hubVar.getClass();
        ensurePagesIsMutable();
        this.pages_.set(i, hubVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRules(int i, kc4 kc4Var) {
        kc4Var.getClass();
        ensureRulesIsMutable();
        this.rules_.set(i, kc4Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSummary(String str) {
        str.getClass();
        this.summary_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSummaryBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.summary_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.ic4
    public String getDocumentationRootUrl() {
        return this.documentationRootUrl_;
    }

    @Override // defpackage.ic4
    public ui1 getDocumentationRootUrlBytes() {
        return ui1.copyFromUtf8(this.documentationRootUrl_);
    }

    @Override // defpackage.ic4
    public String getOverview() {
        return this.overview_;
    }

    @Override // defpackage.ic4
    public ui1 getOverviewBytes() {
        return ui1.copyFromUtf8(this.overview_);
    }

    @Override // defpackage.ic4
    public hub getPages(int i) {
        return this.pages_.get(i);
    }

    @Override // defpackage.ic4
    public int getPagesCount() {
        return this.pages_.size();
    }

    @Override // defpackage.ic4
    public List<hub> getPagesList() {
        return this.pages_;
    }

    public jub getPagesOrBuilder(int i) {
        return this.pages_.get(i);
    }

    public List<? extends jub> getPagesOrBuilderList() {
        return this.pages_;
    }

    @Override // defpackage.ic4
    public kc4 getRules(int i) {
        return this.rules_.get(i);
    }

    @Override // defpackage.ic4
    public int getRulesCount() {
        return this.rules_.size();
    }

    @Override // defpackage.ic4
    public List<kc4> getRulesList() {
        return this.rules_;
    }

    public lc4 getRulesOrBuilder(int i) {
        return this.rules_.get(i);
    }

    public List<? extends lc4> getRulesOrBuilderList() {
        return this.rules_;
    }

    @Override // defpackage.ic4
    public String getSummary() {
        return this.summary_;
    }

    @Override // defpackage.ic4
    public ui1 getSummaryBytes() {
        return ui1.copyFromUtf8(this.summary_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new hc4();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0002\u0000\u0001Ȉ\u0002Ȉ\u0003\u001b\u0004Ȉ\u0005\u001b", new Object[]{"summary_", "overview_", "rules_", kc4.class, "documentationRootUrl_", "pages_", hub.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<hc4> cVar = PARSER;
                if (cVar == null) {
                    synchronized (hc4.class) {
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

    public static b newBuilder(hc4 hc4Var) {
        return DEFAULT_INSTANCE.o(hc4Var);
    }

    public static hc4 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (hc4) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static hc4 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (hc4) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static hc4 parseFrom(ui1 ui1Var) throws j18 {
        return (hc4) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPages(int i, hub hubVar) {
        hubVar.getClass();
        ensurePagesIsMutable();
        this.pages_.add(i, hubVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRules(int i, kc4 kc4Var) {
        kc4Var.getClass();
        ensureRulesIsMutable();
        this.rules_.add(i, kc4Var);
    }

    public static hc4 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (hc4) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static hc4 parseFrom(byte[] bArr) throws j18 {
        return (hc4) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static hc4 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (hc4) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static hc4 parseFrom(InputStream inputStream) throws IOException {
        return (hc4) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static hc4 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (hc4) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static hc4 parseFrom(o42 o42Var) throws IOException {
        return (hc4) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static hc4 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (hc4) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
