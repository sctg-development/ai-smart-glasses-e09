package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class yx2 extends nq6<yx2, b> implements zx2 {
    public static final int ALLOWED_REQUEST_EXTENSIONS_FIELD_NUMBER = 4;
    public static final int ALLOWED_RESPONSE_EXTENSIONS_FIELD_NUMBER = 5;
    private static final yx2 DEFAULT_INSTANCE;
    private static volatile y0c<yx2> PARSER = null;
    public static final int PROVIDED_FIELD_NUMBER = 3;
    public static final int REQUESTED_FIELD_NUMBER = 2;
    public static final int SELECTOR_FIELD_NUMBER = 1;
    private String selector_ = "";
    private cx7.k<String> requested_ = nq6.x();
    private cx7.k<String> provided_ = nq6.x();
    private cx7.k<String> allowedRequestExtensions_ = nq6.x();
    private cx7.k<String> allowedResponseExtensions_ = nq6.x();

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

    public static final class b extends nq6.b<yx2, b> implements zx2 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllAllowedRequestExtensions(Iterable<String> iterable) {
            e();
            ((yx2) this.b).addAllAllowedRequestExtensions(iterable);
            return this;
        }

        public b addAllAllowedResponseExtensions(Iterable<String> iterable) {
            e();
            ((yx2) this.b).addAllAllowedResponseExtensions(iterable);
            return this;
        }

        public b addAllProvided(Iterable<String> iterable) {
            e();
            ((yx2) this.b).addAllProvided(iterable);
            return this;
        }

        public b addAllRequested(Iterable<String> iterable) {
            e();
            ((yx2) this.b).addAllRequested(iterable);
            return this;
        }

        public b addAllowedRequestExtensions(String str) {
            e();
            ((yx2) this.b).addAllowedRequestExtensions(str);
            return this;
        }

        public b addAllowedRequestExtensionsBytes(ui1 ui1Var) {
            e();
            ((yx2) this.b).addAllowedRequestExtensionsBytes(ui1Var);
            return this;
        }

        public b addAllowedResponseExtensions(String str) {
            e();
            ((yx2) this.b).addAllowedResponseExtensions(str);
            return this;
        }

        public b addAllowedResponseExtensionsBytes(ui1 ui1Var) {
            e();
            ((yx2) this.b).addAllowedResponseExtensionsBytes(ui1Var);
            return this;
        }

        public b addProvided(String str) {
            e();
            ((yx2) this.b).addProvided(str);
            return this;
        }

        public b addProvidedBytes(ui1 ui1Var) {
            e();
            ((yx2) this.b).addProvidedBytes(ui1Var);
            return this;
        }

        public b addRequested(String str) {
            e();
            ((yx2) this.b).addRequested(str);
            return this;
        }

        public b addRequestedBytes(ui1 ui1Var) {
            e();
            ((yx2) this.b).addRequestedBytes(ui1Var);
            return this;
        }

        public b clearAllowedRequestExtensions() {
            e();
            ((yx2) this.b).clearAllowedRequestExtensions();
            return this;
        }

        public b clearAllowedResponseExtensions() {
            e();
            ((yx2) this.b).clearAllowedResponseExtensions();
            return this;
        }

        public b clearProvided() {
            e();
            ((yx2) this.b).clearProvided();
            return this;
        }

        public b clearRequested() {
            e();
            ((yx2) this.b).clearRequested();
            return this;
        }

        public b clearSelector() {
            e();
            ((yx2) this.b).clearSelector();
            return this;
        }

        @Override // defpackage.zx2
        public String getAllowedRequestExtensions(int i) {
            return ((yx2) this.b).getAllowedRequestExtensions(i);
        }

        @Override // defpackage.zx2
        public ui1 getAllowedRequestExtensionsBytes(int i) {
            return ((yx2) this.b).getAllowedRequestExtensionsBytes(i);
        }

        @Override // defpackage.zx2
        public int getAllowedRequestExtensionsCount() {
            return ((yx2) this.b).getAllowedRequestExtensionsCount();
        }

        @Override // defpackage.zx2
        public List<String> getAllowedRequestExtensionsList() {
            return Collections.unmodifiableList(((yx2) this.b).getAllowedRequestExtensionsList());
        }

        @Override // defpackage.zx2
        public String getAllowedResponseExtensions(int i) {
            return ((yx2) this.b).getAllowedResponseExtensions(i);
        }

        @Override // defpackage.zx2
        public ui1 getAllowedResponseExtensionsBytes(int i) {
            return ((yx2) this.b).getAllowedResponseExtensionsBytes(i);
        }

        @Override // defpackage.zx2
        public int getAllowedResponseExtensionsCount() {
            return ((yx2) this.b).getAllowedResponseExtensionsCount();
        }

        @Override // defpackage.zx2
        public List<String> getAllowedResponseExtensionsList() {
            return Collections.unmodifiableList(((yx2) this.b).getAllowedResponseExtensionsList());
        }

        @Override // defpackage.zx2
        public String getProvided(int i) {
            return ((yx2) this.b).getProvided(i);
        }

        @Override // defpackage.zx2
        public ui1 getProvidedBytes(int i) {
            return ((yx2) this.b).getProvidedBytes(i);
        }

        @Override // defpackage.zx2
        public int getProvidedCount() {
            return ((yx2) this.b).getProvidedCount();
        }

        @Override // defpackage.zx2
        public List<String> getProvidedList() {
            return Collections.unmodifiableList(((yx2) this.b).getProvidedList());
        }

        @Override // defpackage.zx2
        public String getRequested(int i) {
            return ((yx2) this.b).getRequested(i);
        }

        @Override // defpackage.zx2
        public ui1 getRequestedBytes(int i) {
            return ((yx2) this.b).getRequestedBytes(i);
        }

        @Override // defpackage.zx2
        public int getRequestedCount() {
            return ((yx2) this.b).getRequestedCount();
        }

        @Override // defpackage.zx2
        public List<String> getRequestedList() {
            return Collections.unmodifiableList(((yx2) this.b).getRequestedList());
        }

        @Override // defpackage.zx2
        public String getSelector() {
            return ((yx2) this.b).getSelector();
        }

        @Override // defpackage.zx2
        public ui1 getSelectorBytes() {
            return ((yx2) this.b).getSelectorBytes();
        }

        public b setAllowedRequestExtensions(int i, String str) {
            e();
            ((yx2) this.b).setAllowedRequestExtensions(i, str);
            return this;
        }

        public b setAllowedResponseExtensions(int i, String str) {
            e();
            ((yx2) this.b).setAllowedResponseExtensions(i, str);
            return this;
        }

        public b setProvided(int i, String str) {
            e();
            ((yx2) this.b).setProvided(i, str);
            return this;
        }

        public b setRequested(int i, String str) {
            e();
            ((yx2) this.b).setRequested(i, str);
            return this;
        }

        public b setSelector(String str) {
            e();
            ((yx2) this.b).setSelector(str);
            return this;
        }

        public b setSelectorBytes(ui1 ui1Var) {
            e();
            ((yx2) this.b).setSelectorBytes(ui1Var);
            return this;
        }

        private b() {
            super(yx2.DEFAULT_INSTANCE);
        }
    }

    static {
        yx2 yx2Var = new yx2();
        DEFAULT_INSTANCE = yx2Var;
        nq6.h0(yx2.class, yx2Var);
    }

    private yx2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllAllowedRequestExtensions(Iterable<String> iterable) {
        ensureAllowedRequestExtensionsIsMutable();
        e3.b(iterable, this.allowedRequestExtensions_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllAllowedResponseExtensions(Iterable<String> iterable) {
        ensureAllowedResponseExtensionsIsMutable();
        e3.b(iterable, this.allowedResponseExtensions_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllProvided(Iterable<String> iterable) {
        ensureProvidedIsMutable();
        e3.b(iterable, this.provided_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRequested(Iterable<String> iterable) {
        ensureRequestedIsMutable();
        e3.b(iterable, this.requested_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllowedRequestExtensions(String str) {
        str.getClass();
        ensureAllowedRequestExtensionsIsMutable();
        this.allowedRequestExtensions_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllowedRequestExtensionsBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        ensureAllowedRequestExtensionsIsMutable();
        this.allowedRequestExtensions_.add(ui1Var.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllowedResponseExtensions(String str) {
        str.getClass();
        ensureAllowedResponseExtensionsIsMutable();
        this.allowedResponseExtensions_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllowedResponseExtensionsBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        ensureAllowedResponseExtensionsIsMutable();
        this.allowedResponseExtensions_.add(ui1Var.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addProvided(String str) {
        str.getClass();
        ensureProvidedIsMutable();
        this.provided_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addProvidedBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        ensureProvidedIsMutable();
        this.provided_.add(ui1Var.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRequested(String str) {
        str.getClass();
        ensureRequestedIsMutable();
        this.requested_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRequestedBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        ensureRequestedIsMutable();
        this.requested_.add(ui1Var.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAllowedRequestExtensions() {
        this.allowedRequestExtensions_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAllowedResponseExtensions() {
        this.allowedResponseExtensions_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProvided() {
        this.provided_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequested() {
        this.requested_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSelector() {
        this.selector_ = getDefaultInstance().getSelector();
    }

    private void ensureAllowedRequestExtensionsIsMutable() {
        cx7.k<String> kVar = this.allowedRequestExtensions_;
        if (kVar.isModifiable()) {
            return;
        }
        this.allowedRequestExtensions_ = nq6.P(kVar);
    }

    private void ensureAllowedResponseExtensionsIsMutable() {
        cx7.k<String> kVar = this.allowedResponseExtensions_;
        if (kVar.isModifiable()) {
            return;
        }
        this.allowedResponseExtensions_ = nq6.P(kVar);
    }

    private void ensureProvidedIsMutable() {
        cx7.k<String> kVar = this.provided_;
        if (kVar.isModifiable()) {
            return;
        }
        this.provided_ = nq6.P(kVar);
    }

    private void ensureRequestedIsMutable() {
        cx7.k<String> kVar = this.requested_;
        if (kVar.isModifiable()) {
            return;
        }
        this.requested_ = nq6.P(kVar);
    }

    public static yx2 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static yx2 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (yx2) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static yx2 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (yx2) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<yx2> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAllowedRequestExtensions(int i, String str) {
        str.getClass();
        ensureAllowedRequestExtensionsIsMutable();
        this.allowedRequestExtensions_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAllowedResponseExtensions(int i, String str) {
        str.getClass();
        ensureAllowedResponseExtensionsIsMutable();
        this.allowedResponseExtensions_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProvided(int i, String str) {
        str.getClass();
        ensureProvidedIsMutable();
        this.provided_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequested(int i, String str) {
        str.getClass();
        ensureRequestedIsMutable();
        this.requested_.set(i, str);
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

    @Override // defpackage.zx2
    public String getAllowedRequestExtensions(int i) {
        return this.allowedRequestExtensions_.get(i);
    }

    @Override // defpackage.zx2
    public ui1 getAllowedRequestExtensionsBytes(int i) {
        return ui1.copyFromUtf8(this.allowedRequestExtensions_.get(i));
    }

    @Override // defpackage.zx2
    public int getAllowedRequestExtensionsCount() {
        return this.allowedRequestExtensions_.size();
    }

    @Override // defpackage.zx2
    public List<String> getAllowedRequestExtensionsList() {
        return this.allowedRequestExtensions_;
    }

    @Override // defpackage.zx2
    public String getAllowedResponseExtensions(int i) {
        return this.allowedResponseExtensions_.get(i);
    }

    @Override // defpackage.zx2
    public ui1 getAllowedResponseExtensionsBytes(int i) {
        return ui1.copyFromUtf8(this.allowedResponseExtensions_.get(i));
    }

    @Override // defpackage.zx2
    public int getAllowedResponseExtensionsCount() {
        return this.allowedResponseExtensions_.size();
    }

    @Override // defpackage.zx2
    public List<String> getAllowedResponseExtensionsList() {
        return this.allowedResponseExtensions_;
    }

    @Override // defpackage.zx2
    public String getProvided(int i) {
        return this.provided_.get(i);
    }

    @Override // defpackage.zx2
    public ui1 getProvidedBytes(int i) {
        return ui1.copyFromUtf8(this.provided_.get(i));
    }

    @Override // defpackage.zx2
    public int getProvidedCount() {
        return this.provided_.size();
    }

    @Override // defpackage.zx2
    public List<String> getProvidedList() {
        return this.provided_;
    }

    @Override // defpackage.zx2
    public String getRequested(int i) {
        return this.requested_.get(i);
    }

    @Override // defpackage.zx2
    public ui1 getRequestedBytes(int i) {
        return ui1.copyFromUtf8(this.requested_.get(i));
    }

    @Override // defpackage.zx2
    public int getRequestedCount() {
        return this.requested_.size();
    }

    @Override // defpackage.zx2
    public List<String> getRequestedList() {
        return this.requested_;
    }

    @Override // defpackage.zx2
    public String getSelector() {
        return this.selector_;
    }

    @Override // defpackage.zx2
    public ui1 getSelectorBytes() {
        return ui1.copyFromUtf8(this.selector_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new yx2();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0004\u0000\u0001Ȉ\u0002Ț\u0003Ț\u0004Ț\u0005Ț", new Object[]{"selector_", "requested_", "provided_", "allowedRequestExtensions_", "allowedResponseExtensions_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<yx2> cVar = PARSER;
                if (cVar == null) {
                    synchronized (yx2.class) {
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

    public static b newBuilder(yx2 yx2Var) {
        return DEFAULT_INSTANCE.o(yx2Var);
    }

    public static yx2 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (yx2) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static yx2 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (yx2) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static yx2 parseFrom(ui1 ui1Var) throws j18 {
        return (yx2) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static yx2 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (yx2) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static yx2 parseFrom(byte[] bArr) throws j18 {
        return (yx2) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static yx2 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (yx2) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static yx2 parseFrom(InputStream inputStream) throws IOException {
        return (yx2) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static yx2 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (yx2) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static yx2 parseFrom(o42 o42Var) throws IOException {
        return (yx2) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static yx2 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (yx2) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
