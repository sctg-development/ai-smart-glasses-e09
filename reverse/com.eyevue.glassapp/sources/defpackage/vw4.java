package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class vw4 extends nq6<vw4, b> implements ww4 {
    private static final vw4 DEFAULT_INSTANCE;
    public static final int DOMAIN_FIELD_NUMBER = 2;
    public static final int METADATA_FIELD_NUMBER = 3;
    private static volatile y0c<vw4> PARSER = null;
    public static final int REASON_FIELD_NUMBER = 1;
    private lf9<String, String> metadata_ = lf9.emptyMapField();
    private String reason_ = "";
    private String domain_ = "";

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

    public static final class b extends nq6.b<vw4, b> implements ww4 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearDomain() {
            e();
            ((vw4) this.b).clearDomain();
            return this;
        }

        public b clearMetadata() {
            e();
            ((vw4) this.b).getMutableMetadataMap().clear();
            return this;
        }

        public b clearReason() {
            e();
            ((vw4) this.b).clearReason();
            return this;
        }

        @Override // defpackage.ww4
        public boolean containsMetadata(String str) {
            str.getClass();
            return ((vw4) this.b).getMetadataMap().containsKey(str);
        }

        @Override // defpackage.ww4
        public String getDomain() {
            return ((vw4) this.b).getDomain();
        }

        @Override // defpackage.ww4
        public ui1 getDomainBytes() {
            return ((vw4) this.b).getDomainBytes();
        }

        @Override // defpackage.ww4
        @Deprecated
        public Map<String, String> getMetadata() {
            return getMetadataMap();
        }

        @Override // defpackage.ww4
        public int getMetadataCount() {
            return ((vw4) this.b).getMetadataMap().size();
        }

        @Override // defpackage.ww4
        public Map<String, String> getMetadataMap() {
            return Collections.unmodifiableMap(((vw4) this.b).getMetadataMap());
        }

        @Override // defpackage.ww4
        public String getMetadataOrDefault(String str, String str2) {
            str.getClass();
            Map<String, String> metadataMap = ((vw4) this.b).getMetadataMap();
            return metadataMap.containsKey(str) ? metadataMap.get(str) : str2;
        }

        @Override // defpackage.ww4
        public String getMetadataOrThrow(String str) {
            str.getClass();
            Map<String, String> metadataMap = ((vw4) this.b).getMetadataMap();
            if (metadataMap.containsKey(str)) {
                return metadataMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // defpackage.ww4
        public String getReason() {
            return ((vw4) this.b).getReason();
        }

        @Override // defpackage.ww4
        public ui1 getReasonBytes() {
            return ((vw4) this.b).getReasonBytes();
        }

        public b putAllMetadata(Map<String, String> map) {
            e();
            ((vw4) this.b).getMutableMetadataMap().putAll(map);
            return this;
        }

        public b putMetadata(String str, String str2) {
            str.getClass();
            str2.getClass();
            e();
            ((vw4) this.b).getMutableMetadataMap().put(str, str2);
            return this;
        }

        public b removeMetadata(String str) {
            str.getClass();
            e();
            ((vw4) this.b).getMutableMetadataMap().remove(str);
            return this;
        }

        public b setDomain(String str) {
            e();
            ((vw4) this.b).setDomain(str);
            return this;
        }

        public b setDomainBytes(ui1 ui1Var) {
            e();
            ((vw4) this.b).setDomainBytes(ui1Var);
            return this;
        }

        public b setReason(String str) {
            e();
            ((vw4) this.b).setReason(str);
            return this;
        }

        public b setReasonBytes(ui1 ui1Var) {
            e();
            ((vw4) this.b).setReasonBytes(ui1Var);
            return this;
        }

        private b() {
            super(vw4.DEFAULT_INSTANCE);
        }
    }

    public static final class c {
        public static final hf9<String, String> a;

        static {
            kwh.b bVar = kwh.b.L;
            a = hf9.newDefaultInstance(bVar, "", bVar, "");
        }

        private c() {
        }
    }

    static {
        vw4 vw4Var = new vw4();
        DEFAULT_INSTANCE = vw4Var;
        nq6.h0(vw4.class, vw4Var);
    }

    private vw4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDomain() {
        this.domain_ = getDefaultInstance().getDomain();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReason() {
        this.reason_ = getDefaultInstance().getReason();
    }

    public static vw4 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> getMutableMetadataMap() {
        return internalGetMutableMetadata();
    }

    private lf9<String, String> internalGetMetadata() {
        return this.metadata_;
    }

    private lf9<String, String> internalGetMutableMetadata() {
        if (!this.metadata_.isMutable()) {
            this.metadata_ = this.metadata_.mutableCopy();
        }
        return this.metadata_;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static vw4 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (vw4) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static vw4 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (vw4) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<vw4> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDomain(String str) {
        str.getClass();
        this.domain_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDomainBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.domain_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReason(String str) {
        str.getClass();
        this.reason_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReasonBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.reason_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.ww4
    public boolean containsMetadata(String str) {
        str.getClass();
        return internalGetMetadata().containsKey(str);
    }

    @Override // defpackage.ww4
    public String getDomain() {
        return this.domain_;
    }

    @Override // defpackage.ww4
    public ui1 getDomainBytes() {
        return ui1.copyFromUtf8(this.domain_);
    }

    @Override // defpackage.ww4
    @Deprecated
    public Map<String, String> getMetadata() {
        return getMetadataMap();
    }

    @Override // defpackage.ww4
    public int getMetadataCount() {
        return internalGetMetadata().size();
    }

    @Override // defpackage.ww4
    public Map<String, String> getMetadataMap() {
        return Collections.unmodifiableMap(internalGetMetadata());
    }

    @Override // defpackage.ww4
    public String getMetadataOrDefault(String str, String str2) {
        str.getClass();
        lf9<String, String> lf9VarInternalGetMetadata = internalGetMetadata();
        return lf9VarInternalGetMetadata.containsKey(str) ? lf9VarInternalGetMetadata.get(str) : str2;
    }

    @Override // defpackage.ww4
    public String getMetadataOrThrow(String str) {
        str.getClass();
        lf9<String, String> lf9VarInternalGetMetadata = internalGetMetadata();
        if (lf9VarInternalGetMetadata.containsKey(str)) {
            return lf9VarInternalGetMetadata.get(str);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.ww4
    public String getReason() {
        return this.reason_;
    }

    @Override // defpackage.ww4
    public ui1 getReasonBytes() {
        return ui1.copyFromUtf8(this.reason_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new vw4();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0001\u0000\u0000\u0001Ȉ\u0002Ȉ\u00032", new Object[]{"reason_", "domain_", "metadata_", c.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<vw4> cVar = PARSER;
                if (cVar == null) {
                    synchronized (vw4.class) {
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

    public static b newBuilder(vw4 vw4Var) {
        return DEFAULT_INSTANCE.o(vw4Var);
    }

    public static vw4 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (vw4) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static vw4 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (vw4) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static vw4 parseFrom(ui1 ui1Var) throws j18 {
        return (vw4) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static vw4 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (vw4) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static vw4 parseFrom(byte[] bArr) throws j18 {
        return (vw4) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static vw4 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (vw4) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static vw4 parseFrom(InputStream inputStream) throws IOException {
        return (vw4) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static vw4 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (vw4) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static vw4 parseFrom(o42 o42Var) throws IOException {
        return (vw4) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static vw4 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (vw4) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
