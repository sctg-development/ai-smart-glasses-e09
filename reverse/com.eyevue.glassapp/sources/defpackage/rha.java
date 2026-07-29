package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class rha extends nq6<rha, b> implements wha {
    private static final rha DEFAULT_INSTANCE;
    public static final int LABELS_FIELD_NUMBER = 2;
    private static volatile y0c<rha> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    private lf9<String, String> labels_ = lf9.emptyMapField();
    private String type_ = "";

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

    public static final class b extends nq6.b<rha, b> implements wha {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearLabels() {
            e();
            ((rha) this.b).getMutableLabelsMap().clear();
            return this;
        }

        public b clearType() {
            e();
            ((rha) this.b).clearType();
            return this;
        }

        @Override // defpackage.wha
        public boolean containsLabels(String str) {
            str.getClass();
            return ((rha) this.b).getLabelsMap().containsKey(str);
        }

        @Override // defpackage.wha
        @Deprecated
        public Map<String, String> getLabels() {
            return getLabelsMap();
        }

        @Override // defpackage.wha
        public int getLabelsCount() {
            return ((rha) this.b).getLabelsMap().size();
        }

        @Override // defpackage.wha
        public Map<String, String> getLabelsMap() {
            return Collections.unmodifiableMap(((rha) this.b).getLabelsMap());
        }

        @Override // defpackage.wha
        public String getLabelsOrDefault(String str, String str2) {
            str.getClass();
            Map<String, String> labelsMap = ((rha) this.b).getLabelsMap();
            return labelsMap.containsKey(str) ? labelsMap.get(str) : str2;
        }

        @Override // defpackage.wha
        public String getLabelsOrThrow(String str) {
            str.getClass();
            Map<String, String> labelsMap = ((rha) this.b).getLabelsMap();
            if (labelsMap.containsKey(str)) {
                return labelsMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // defpackage.wha
        public String getType() {
            return ((rha) this.b).getType();
        }

        @Override // defpackage.wha
        public ui1 getTypeBytes() {
            return ((rha) this.b).getTypeBytes();
        }

        public b putAllLabels(Map<String, String> map) {
            e();
            ((rha) this.b).getMutableLabelsMap().putAll(map);
            return this;
        }

        public b putLabels(String str, String str2) {
            str.getClass();
            str2.getClass();
            e();
            ((rha) this.b).getMutableLabelsMap().put(str, str2);
            return this;
        }

        public b removeLabels(String str) {
            str.getClass();
            e();
            ((rha) this.b).getMutableLabelsMap().remove(str);
            return this;
        }

        public b setType(String str) {
            e();
            ((rha) this.b).setType(str);
            return this;
        }

        public b setTypeBytes(ui1 ui1Var) {
            e();
            ((rha) this.b).setTypeBytes(ui1Var);
            return this;
        }

        private b() {
            super(rha.DEFAULT_INSTANCE);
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
        rha rhaVar = new rha();
        DEFAULT_INSTANCE = rhaVar;
        nq6.h0(rha.class, rhaVar);
    }

    private rha() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = getDefaultInstance().getType();
    }

    public static rha getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> getMutableLabelsMap() {
        return internalGetMutableLabels();
    }

    private lf9<String, String> internalGetLabels() {
        return this.labels_;
    }

    private lf9<String, String> internalGetMutableLabels() {
        if (!this.labels_.isMutable()) {
            this.labels_ = this.labels_.mutableCopy();
        }
        return this.labels_;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static rha parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (rha) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static rha parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (rha) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<rha> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(String str) {
        str.getClass();
        this.type_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.type_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.wha
    public boolean containsLabels(String str) {
        str.getClass();
        return internalGetLabels().containsKey(str);
    }

    @Override // defpackage.wha
    @Deprecated
    public Map<String, String> getLabels() {
        return getLabelsMap();
    }

    @Override // defpackage.wha
    public int getLabelsCount() {
        return internalGetLabels().size();
    }

    @Override // defpackage.wha
    public Map<String, String> getLabelsMap() {
        return Collections.unmodifiableMap(internalGetLabels());
    }

    @Override // defpackage.wha
    public String getLabelsOrDefault(String str, String str2) {
        str.getClass();
        lf9<String, String> lf9VarInternalGetLabels = internalGetLabels();
        return lf9VarInternalGetLabels.containsKey(str) ? lf9VarInternalGetLabels.get(str) : str2;
    }

    @Override // defpackage.wha
    public String getLabelsOrThrow(String str) {
        str.getClass();
        lf9<String, String> lf9VarInternalGetLabels = internalGetLabels();
        if (lf9VarInternalGetLabels.containsKey(str)) {
            return lf9VarInternalGetLabels.get(str);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.wha
    public String getType() {
        return this.type_;
    }

    @Override // defpackage.wha
    public ui1 getTypeBytes() {
        return ui1.copyFromUtf8(this.type_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new rha();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0001\u0000\u0000\u0001Ȉ\u00022", new Object[]{"type_", "labels_", c.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<rha> cVar = PARSER;
                if (cVar == null) {
                    synchronized (rha.class) {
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

    public static b newBuilder(rha rhaVar) {
        return DEFAULT_INSTANCE.o(rhaVar);
    }

    public static rha parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (rha) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static rha parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (rha) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static rha parseFrom(ui1 ui1Var) throws j18 {
        return (rha) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static rha parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (rha) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static rha parseFrom(byte[] bArr) throws j18 {
        return (rha) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static rha parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (rha) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static rha parseFrom(InputStream inputStream) throws IOException {
        return (rha) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static rha parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (rha) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static rha parseFrom(o42 o42Var) throws IOException {
        return (rha) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static rha parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (rha) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
