package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ut4 extends nq6<ut4, b> implements vt4 {
    public static final int ALIASES_FIELD_NUMBER = 2;
    public static final int ALLOW_CORS_FIELD_NUMBER = 5;
    private static final ut4 DEFAULT_INSTANCE;
    public static final int FEATURES_FIELD_NUMBER = 4;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0c<ut4> PARSER = null;
    public static final int TARGET_FIELD_NUMBER = 101;
    private boolean allowCors_;
    private String name_ = "";
    private cx7.k<String> aliases_ = nq6.x();
    private cx7.k<String> features_ = nq6.x();
    private String target_ = "";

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

    public static final class b extends nq6.b<ut4, b> implements vt4 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        @Deprecated
        public b addAliases(String str) {
            e();
            ((ut4) this.b).addAliases(str);
            return this;
        }

        @Deprecated
        public b addAliasesBytes(ui1 ui1Var) {
            e();
            ((ut4) this.b).addAliasesBytes(ui1Var);
            return this;
        }

        @Deprecated
        public b addAllAliases(Iterable<String> iterable) {
            e();
            ((ut4) this.b).addAllAliases(iterable);
            return this;
        }

        public b addAllFeatures(Iterable<String> iterable) {
            e();
            ((ut4) this.b).addAllFeatures(iterable);
            return this;
        }

        public b addFeatures(String str) {
            e();
            ((ut4) this.b).addFeatures(str);
            return this;
        }

        public b addFeaturesBytes(ui1 ui1Var) {
            e();
            ((ut4) this.b).addFeaturesBytes(ui1Var);
            return this;
        }

        @Deprecated
        public b clearAliases() {
            e();
            ((ut4) this.b).clearAliases();
            return this;
        }

        public b clearAllowCors() {
            e();
            ((ut4) this.b).clearAllowCors();
            return this;
        }

        public b clearFeatures() {
            e();
            ((ut4) this.b).clearFeatures();
            return this;
        }

        public b clearName() {
            e();
            ((ut4) this.b).clearName();
            return this;
        }

        public b clearTarget() {
            e();
            ((ut4) this.b).clearTarget();
            return this;
        }

        @Override // defpackage.vt4
        @Deprecated
        public String getAliases(int i) {
            return ((ut4) this.b).getAliases(i);
        }

        @Override // defpackage.vt4
        @Deprecated
        public ui1 getAliasesBytes(int i) {
            return ((ut4) this.b).getAliasesBytes(i);
        }

        @Override // defpackage.vt4
        @Deprecated
        public int getAliasesCount() {
            return ((ut4) this.b).getAliasesCount();
        }

        @Override // defpackage.vt4
        @Deprecated
        public List<String> getAliasesList() {
            return Collections.unmodifiableList(((ut4) this.b).getAliasesList());
        }

        @Override // defpackage.vt4
        public boolean getAllowCors() {
            return ((ut4) this.b).getAllowCors();
        }

        @Override // defpackage.vt4
        public String getFeatures(int i) {
            return ((ut4) this.b).getFeatures(i);
        }

        @Override // defpackage.vt4
        public ui1 getFeaturesBytes(int i) {
            return ((ut4) this.b).getFeaturesBytes(i);
        }

        @Override // defpackage.vt4
        public int getFeaturesCount() {
            return ((ut4) this.b).getFeaturesCount();
        }

        @Override // defpackage.vt4
        public List<String> getFeaturesList() {
            return Collections.unmodifiableList(((ut4) this.b).getFeaturesList());
        }

        @Override // defpackage.vt4
        public String getName() {
            return ((ut4) this.b).getName();
        }

        @Override // defpackage.vt4
        public ui1 getNameBytes() {
            return ((ut4) this.b).getNameBytes();
        }

        @Override // defpackage.vt4
        public String getTarget() {
            return ((ut4) this.b).getTarget();
        }

        @Override // defpackage.vt4
        public ui1 getTargetBytes() {
            return ((ut4) this.b).getTargetBytes();
        }

        @Deprecated
        public b setAliases(int i, String str) {
            e();
            ((ut4) this.b).setAliases(i, str);
            return this;
        }

        public b setAllowCors(boolean z) {
            e();
            ((ut4) this.b).setAllowCors(z);
            return this;
        }

        public b setFeatures(int i, String str) {
            e();
            ((ut4) this.b).setFeatures(i, str);
            return this;
        }

        public b setName(String str) {
            e();
            ((ut4) this.b).setName(str);
            return this;
        }

        public b setNameBytes(ui1 ui1Var) {
            e();
            ((ut4) this.b).setNameBytes(ui1Var);
            return this;
        }

        public b setTarget(String str) {
            e();
            ((ut4) this.b).setTarget(str);
            return this;
        }

        public b setTargetBytes(ui1 ui1Var) {
            e();
            ((ut4) this.b).setTargetBytes(ui1Var);
            return this;
        }

        private b() {
            super(ut4.DEFAULT_INSTANCE);
        }
    }

    static {
        ut4 ut4Var = new ut4();
        DEFAULT_INSTANCE = ut4Var;
        nq6.h0(ut4.class, ut4Var);
    }

    private ut4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAliases(String str) {
        str.getClass();
        ensureAliasesIsMutable();
        this.aliases_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAliasesBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        ensureAliasesIsMutable();
        this.aliases_.add(ui1Var.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllAliases(Iterable<String> iterable) {
        ensureAliasesIsMutable();
        e3.b(iterable, this.aliases_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllFeatures(Iterable<String> iterable) {
        ensureFeaturesIsMutable();
        e3.b(iterable, this.features_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFeatures(String str) {
        str.getClass();
        ensureFeaturesIsMutable();
        this.features_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFeaturesBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        ensureFeaturesIsMutable();
        this.features_.add(ui1Var.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAliases() {
        this.aliases_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAllowCors() {
        this.allowCors_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFeatures() {
        this.features_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTarget() {
        this.target_ = getDefaultInstance().getTarget();
    }

    private void ensureAliasesIsMutable() {
        cx7.k<String> kVar = this.aliases_;
        if (kVar.isModifiable()) {
            return;
        }
        this.aliases_ = nq6.P(kVar);
    }

    private void ensureFeaturesIsMutable() {
        cx7.k<String> kVar = this.features_;
        if (kVar.isModifiable()) {
            return;
        }
        this.features_ = nq6.P(kVar);
    }

    public static ut4 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static ut4 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ut4) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static ut4 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (ut4) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<ut4> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAliases(int i, String str) {
        str.getClass();
        ensureAliasesIsMutable();
        this.aliases_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAllowCors(boolean z) {
        this.allowCors_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFeatures(int i, String str) {
        str.getClass();
        ensureFeaturesIsMutable();
        this.features_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setName(String str) {
        str.getClass();
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNameBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.name_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTarget(String str) {
        str.getClass();
        this.target_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTargetBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.target_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.vt4
    @Deprecated
    public String getAliases(int i) {
        return this.aliases_.get(i);
    }

    @Override // defpackage.vt4
    @Deprecated
    public ui1 getAliasesBytes(int i) {
        return ui1.copyFromUtf8(this.aliases_.get(i));
    }

    @Override // defpackage.vt4
    @Deprecated
    public int getAliasesCount() {
        return this.aliases_.size();
    }

    @Override // defpackage.vt4
    @Deprecated
    public List<String> getAliasesList() {
        return this.aliases_;
    }

    @Override // defpackage.vt4
    public boolean getAllowCors() {
        return this.allowCors_;
    }

    @Override // defpackage.vt4
    public String getFeatures(int i) {
        return this.features_.get(i);
    }

    @Override // defpackage.vt4
    public ui1 getFeaturesBytes(int i) {
        return ui1.copyFromUtf8(this.features_.get(i));
    }

    @Override // defpackage.vt4
    public int getFeaturesCount() {
        return this.features_.size();
    }

    @Override // defpackage.vt4
    public List<String> getFeaturesList() {
        return this.features_;
    }

    @Override // defpackage.vt4
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.vt4
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.vt4
    public String getTarget() {
        return this.target_;
    }

    @Override // defpackage.vt4
    public ui1 getTargetBytes() {
        return ui1.copyFromUtf8(this.target_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new ut4();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001e\u0005\u0000\u0002\u0000\u0001Ȉ\u0002Ț\u0004Ț\u0005\u0007eȈ", new Object[]{"name_", "aliases_", "features_", "allowCors_", "target_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<ut4> cVar = PARSER;
                if (cVar == null) {
                    synchronized (ut4.class) {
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

    public static b newBuilder(ut4 ut4Var) {
        return DEFAULT_INSTANCE.o(ut4Var);
    }

    public static ut4 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ut4) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ut4 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (ut4) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static ut4 parseFrom(ui1 ui1Var) throws j18 {
        return (ut4) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static ut4 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (ut4) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static ut4 parseFrom(byte[] bArr) throws j18 {
        return (ut4) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static ut4 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (ut4) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static ut4 parseFrom(InputStream inputStream) throws IOException {
        return (ut4) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static ut4 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ut4) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ut4 parseFrom(o42 o42Var) throws IOException {
        return (ut4) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static ut4 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (ut4) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
