package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class sea extends nq6<sea, b> implements vea {
    private static final sea DEFAULT_INSTANCE;
    public static final int LABELS_FIELD_NUMBER = 2;
    private static volatile y0c<sea> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 3;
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

    public static final class b extends nq6.b<sea, b> implements vea {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearLabels() {
            e();
            ((sea) this.b).getMutableLabelsMap().clear();
            return this;
        }

        public b clearType() {
            e();
            ((sea) this.b).clearType();
            return this;
        }

        @Override // defpackage.vea
        public boolean containsLabels(String str) {
            str.getClass();
            return ((sea) this.b).getLabelsMap().containsKey(str);
        }

        @Override // defpackage.vea
        @Deprecated
        public Map<String, String> getLabels() {
            return getLabelsMap();
        }

        @Override // defpackage.vea
        public int getLabelsCount() {
            return ((sea) this.b).getLabelsMap().size();
        }

        @Override // defpackage.vea
        public Map<String, String> getLabelsMap() {
            return Collections.unmodifiableMap(((sea) this.b).getLabelsMap());
        }

        @Override // defpackage.vea
        public String getLabelsOrDefault(String str, String str2) {
            str.getClass();
            Map<String, String> labelsMap = ((sea) this.b).getLabelsMap();
            return labelsMap.containsKey(str) ? labelsMap.get(str) : str2;
        }

        @Override // defpackage.vea
        public String getLabelsOrThrow(String str) {
            str.getClass();
            Map<String, String> labelsMap = ((sea) this.b).getLabelsMap();
            if (labelsMap.containsKey(str)) {
                return labelsMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // defpackage.vea
        public String getType() {
            return ((sea) this.b).getType();
        }

        @Override // defpackage.vea
        public ui1 getTypeBytes() {
            return ((sea) this.b).getTypeBytes();
        }

        public b putAllLabels(Map<String, String> map) {
            e();
            ((sea) this.b).getMutableLabelsMap().putAll(map);
            return this;
        }

        public b putLabels(String str, String str2) {
            str.getClass();
            str2.getClass();
            e();
            ((sea) this.b).getMutableLabelsMap().put(str, str2);
            return this;
        }

        public b removeLabels(String str) {
            str.getClass();
            e();
            ((sea) this.b).getMutableLabelsMap().remove(str);
            return this;
        }

        public b setType(String str) {
            e();
            ((sea) this.b).setType(str);
            return this;
        }

        public b setTypeBytes(ui1 ui1Var) {
            e();
            ((sea) this.b).setTypeBytes(ui1Var);
            return this;
        }

        private b() {
            super(sea.DEFAULT_INSTANCE);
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
        sea seaVar = new sea();
        DEFAULT_INSTANCE = seaVar;
        nq6.h0(sea.class, seaVar);
    }

    private sea() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = getDefaultInstance().getType();
    }

    public static sea getDefaultInstance() {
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

    public static sea parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (sea) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static sea parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (sea) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<sea> parser() {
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

    @Override // defpackage.vea
    public boolean containsLabels(String str) {
        str.getClass();
        return internalGetLabels().containsKey(str);
    }

    @Override // defpackage.vea
    @Deprecated
    public Map<String, String> getLabels() {
        return getLabelsMap();
    }

    @Override // defpackage.vea
    public int getLabelsCount() {
        return internalGetLabels().size();
    }

    @Override // defpackage.vea
    public Map<String, String> getLabelsMap() {
        return Collections.unmodifiableMap(internalGetLabels());
    }

    @Override // defpackage.vea
    public String getLabelsOrDefault(String str, String str2) {
        str.getClass();
        lf9<String, String> lf9VarInternalGetLabels = internalGetLabels();
        return lf9VarInternalGetLabels.containsKey(str) ? lf9VarInternalGetLabels.get(str) : str2;
    }

    @Override // defpackage.vea
    public String getLabelsOrThrow(String str) {
        str.getClass();
        lf9<String, String> lf9VarInternalGetLabels = internalGetLabels();
        if (lf9VarInternalGetLabels.containsKey(str)) {
            return lf9VarInternalGetLabels.get(str);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.vea
    public String getType() {
        return this.type_;
    }

    @Override // defpackage.vea
    public ui1 getTypeBytes() {
        return ui1.copyFromUtf8(this.type_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new sea();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0001\u0000\u0000\u00022\u0003Ȉ", new Object[]{"labels_", c.a, "type_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<sea> cVar = PARSER;
                if (cVar == null) {
                    synchronized (sea.class) {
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

    public static b newBuilder(sea seaVar) {
        return DEFAULT_INSTANCE.o(seaVar);
    }

    public static sea parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (sea) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static sea parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (sea) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static sea parseFrom(ui1 ui1Var) throws j18 {
        return (sea) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static sea parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (sea) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static sea parseFrom(byte[] bArr) throws j18 {
        return (sea) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static sea parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (sea) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static sea parseFrom(InputStream inputStream) throws IOException {
        return (sea) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static sea parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (sea) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static sea parseFrom(o42 o42Var) throws IOException {
        return (sea) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static sea parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (sea) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
