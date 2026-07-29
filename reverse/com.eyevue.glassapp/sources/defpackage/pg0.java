package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class pg0 extends nq6<pg0, b> implements qg0 {
    public static final int ALLOW_WITHOUT_CREDENTIAL_FIELD_NUMBER = 5;
    private static final pg0 DEFAULT_INSTANCE;
    public static final int OAUTH_FIELD_NUMBER = 2;
    private static volatile y0c<pg0> PARSER = null;
    public static final int REQUIREMENTS_FIELD_NUMBER = 7;
    public static final int SELECTOR_FIELD_NUMBER = 1;
    private boolean allowWithoutCredential_;
    private int bitField0_;
    private o2b oauth_;
    private String selector_ = "";
    private cx7.k<ig0> requirements_ = nq6.x();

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

    public static final class b extends nq6.b<pg0, b> implements qg0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllRequirements(Iterable<? extends ig0> iterable) {
            e();
            ((pg0) this.b).addAllRequirements(iterable);
            return this;
        }

        public b addRequirements(ig0 ig0Var) {
            e();
            ((pg0) this.b).addRequirements(ig0Var);
            return this;
        }

        public b clearAllowWithoutCredential() {
            e();
            ((pg0) this.b).clearAllowWithoutCredential();
            return this;
        }

        public b clearOauth() {
            e();
            ((pg0) this.b).clearOauth();
            return this;
        }

        public b clearRequirements() {
            e();
            ((pg0) this.b).clearRequirements();
            return this;
        }

        public b clearSelector() {
            e();
            ((pg0) this.b).clearSelector();
            return this;
        }

        @Override // defpackage.qg0
        public boolean getAllowWithoutCredential() {
            return ((pg0) this.b).getAllowWithoutCredential();
        }

        @Override // defpackage.qg0
        public o2b getOauth() {
            return ((pg0) this.b).getOauth();
        }

        @Override // defpackage.qg0
        public ig0 getRequirements(int i) {
            return ((pg0) this.b).getRequirements(i);
        }

        @Override // defpackage.qg0
        public int getRequirementsCount() {
            return ((pg0) this.b).getRequirementsCount();
        }

        @Override // defpackage.qg0
        public List<ig0> getRequirementsList() {
            return Collections.unmodifiableList(((pg0) this.b).getRequirementsList());
        }

        @Override // defpackage.qg0
        public String getSelector() {
            return ((pg0) this.b).getSelector();
        }

        @Override // defpackage.qg0
        public ui1 getSelectorBytes() {
            return ((pg0) this.b).getSelectorBytes();
        }

        @Override // defpackage.qg0
        public boolean hasOauth() {
            return ((pg0) this.b).hasOauth();
        }

        public b mergeOauth(o2b o2bVar) {
            e();
            ((pg0) this.b).mergeOauth(o2bVar);
            return this;
        }

        public b removeRequirements(int i) {
            e();
            ((pg0) this.b).removeRequirements(i);
            return this;
        }

        public b setAllowWithoutCredential(boolean z) {
            e();
            ((pg0) this.b).setAllowWithoutCredential(z);
            return this;
        }

        public b setOauth(o2b o2bVar) {
            e();
            ((pg0) this.b).setOauth(o2bVar);
            return this;
        }

        public b setRequirements(int i, ig0 ig0Var) {
            e();
            ((pg0) this.b).setRequirements(i, ig0Var);
            return this;
        }

        public b setSelector(String str) {
            e();
            ((pg0) this.b).setSelector(str);
            return this;
        }

        public b setSelectorBytes(ui1 ui1Var) {
            e();
            ((pg0) this.b).setSelectorBytes(ui1Var);
            return this;
        }

        private b() {
            super(pg0.DEFAULT_INSTANCE);
        }

        public b addRequirements(int i, ig0 ig0Var) {
            e();
            ((pg0) this.b).addRequirements(i, ig0Var);
            return this;
        }

        public b setOauth(o2b.b bVar) {
            e();
            ((pg0) this.b).setOauth(bVar.build());
            return this;
        }

        public b setRequirements(int i, ig0.b bVar) {
            e();
            ((pg0) this.b).setRequirements(i, bVar.build());
            return this;
        }

        public b addRequirements(ig0.b bVar) {
            e();
            ((pg0) this.b).addRequirements(bVar.build());
            return this;
        }

        public b addRequirements(int i, ig0.b bVar) {
            e();
            ((pg0) this.b).addRequirements(i, bVar.build());
            return this;
        }
    }

    static {
        pg0 pg0Var = new pg0();
        DEFAULT_INSTANCE = pg0Var;
        nq6.h0(pg0.class, pg0Var);
    }

    private pg0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRequirements(Iterable<? extends ig0> iterable) {
        ensureRequirementsIsMutable();
        e3.b(iterable, this.requirements_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRequirements(ig0 ig0Var) {
        ig0Var.getClass();
        ensureRequirementsIsMutable();
        this.requirements_.add(ig0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAllowWithoutCredential() {
        this.allowWithoutCredential_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearOauth() {
        this.oauth_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequirements() {
        this.requirements_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSelector() {
        this.selector_ = getDefaultInstance().getSelector();
    }

    private void ensureRequirementsIsMutable() {
        cx7.k<ig0> kVar = this.requirements_;
        if (kVar.isModifiable()) {
            return;
        }
        this.requirements_ = nq6.P(kVar);
    }

    public static pg0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeOauth(o2b o2bVar) {
        o2bVar.getClass();
        o2b o2bVar2 = this.oauth_;
        if (o2bVar2 == null || o2bVar2 == o2b.getDefaultInstance()) {
            this.oauth_ = o2bVar;
        } else {
            this.oauth_ = o2b.newBuilder(this.oauth_).mergeFrom(o2bVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static pg0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (pg0) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static pg0 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (pg0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<pg0> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRequirements(int i) {
        ensureRequirementsIsMutable();
        this.requirements_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAllowWithoutCredential(boolean z) {
        this.allowWithoutCredential_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setOauth(o2b o2bVar) {
        o2bVar.getClass();
        this.oauth_ = o2bVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequirements(int i, ig0 ig0Var) {
        ig0Var.getClass();
        ensureRequirementsIsMutable();
        this.requirements_.set(i, ig0Var);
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

    @Override // defpackage.qg0
    public boolean getAllowWithoutCredential() {
        return this.allowWithoutCredential_;
    }

    @Override // defpackage.qg0
    public o2b getOauth() {
        o2b o2bVar = this.oauth_;
        return o2bVar == null ? o2b.getDefaultInstance() : o2bVar;
    }

    @Override // defpackage.qg0
    public ig0 getRequirements(int i) {
        return this.requirements_.get(i);
    }

    @Override // defpackage.qg0
    public int getRequirementsCount() {
        return this.requirements_.size();
    }

    @Override // defpackage.qg0
    public List<ig0> getRequirementsList() {
        return this.requirements_;
    }

    public jg0 getRequirementsOrBuilder(int i) {
        return this.requirements_.get(i);
    }

    public List<? extends jg0> getRequirementsOrBuilderList() {
        return this.requirements_;
    }

    @Override // defpackage.qg0
    public String getSelector() {
        return this.selector_;
    }

    @Override // defpackage.qg0
    public ui1 getSelectorBytes() {
        return ui1.copyFromUtf8(this.selector_);
    }

    @Override // defpackage.qg0
    public boolean hasOauth() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new pg0();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0007\u0004\u0000\u0001\u0000\u0001Ȉ\u0002ဉ\u0000\u0005\u0007\u0007\u001b", new Object[]{"bitField0_", "selector_", "oauth_", "allowWithoutCredential_", "requirements_", ig0.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<pg0> cVar = PARSER;
                if (cVar == null) {
                    synchronized (pg0.class) {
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

    public static b newBuilder(pg0 pg0Var) {
        return DEFAULT_INSTANCE.o(pg0Var);
    }

    public static pg0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (pg0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static pg0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (pg0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static pg0 parseFrom(ui1 ui1Var) throws j18 {
        return (pg0) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRequirements(int i, ig0 ig0Var) {
        ig0Var.getClass();
        ensureRequirementsIsMutable();
        this.requirements_.add(i, ig0Var);
    }

    public static pg0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (pg0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static pg0 parseFrom(byte[] bArr) throws j18 {
        return (pg0) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static pg0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (pg0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static pg0 parseFrom(InputStream inputStream) throws IOException {
        return (pg0) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static pg0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (pg0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static pg0 parseFrom(o42 o42Var) throws IOException {
        return (pg0) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static pg0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (pg0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
