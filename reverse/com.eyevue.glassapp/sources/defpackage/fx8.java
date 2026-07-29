package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class fx8 extends nq6<fx8, b> implements gx8 {
    public static final int ADD_TARGET_FIELD_NUMBER = 2;
    public static final int DATABASE_FIELD_NUMBER = 1;
    private static final fx8 DEFAULT_INSTANCE;
    public static final int LABELS_FIELD_NUMBER = 4;
    private static volatile y0c<fx8> PARSER = null;
    public static final int REMOVE_TARGET_FIELD_NUMBER = 3;
    private Object targetChange_;
    private int targetChangeCase_ = 0;
    private lf9<String, String> labels_ = lf9.emptyMapField();
    private String database_ = "";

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

    public static final class b extends nq6.b<fx8, b> implements gx8 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearAddTarget() {
            e();
            ((fx8) this.b).clearAddTarget();
            return this;
        }

        public b clearDatabase() {
            e();
            ((fx8) this.b).clearDatabase();
            return this;
        }

        public b clearLabels() {
            e();
            ((fx8) this.b).getMutableLabelsMap().clear();
            return this;
        }

        public b clearRemoveTarget() {
            e();
            ((fx8) this.b).clearRemoveTarget();
            return this;
        }

        public b clearTargetChange() {
            e();
            ((fx8) this.b).clearTargetChange();
            return this;
        }

        @Override // defpackage.gx8
        public boolean containsLabels(String str) {
            str.getClass();
            return ((fx8) this.b).getLabelsMap().containsKey(str);
        }

        @Override // defpackage.gx8
        public nxf getAddTarget() {
            return ((fx8) this.b).getAddTarget();
        }

        @Override // defpackage.gx8
        public String getDatabase() {
            return ((fx8) this.b).getDatabase();
        }

        @Override // defpackage.gx8
        public ui1 getDatabaseBytes() {
            return ((fx8) this.b).getDatabaseBytes();
        }

        @Override // defpackage.gx8
        @Deprecated
        public Map<String, String> getLabels() {
            return getLabelsMap();
        }

        @Override // defpackage.gx8
        public int getLabelsCount() {
            return ((fx8) this.b).getLabelsMap().size();
        }

        @Override // defpackage.gx8
        public Map<String, String> getLabelsMap() {
            return Collections.unmodifiableMap(((fx8) this.b).getLabelsMap());
        }

        @Override // defpackage.gx8
        public String getLabelsOrDefault(String str, String str2) {
            str.getClass();
            Map<String, String> labelsMap = ((fx8) this.b).getLabelsMap();
            return labelsMap.containsKey(str) ? labelsMap.get(str) : str2;
        }

        @Override // defpackage.gx8
        public String getLabelsOrThrow(String str) {
            str.getClass();
            Map<String, String> labelsMap = ((fx8) this.b).getLabelsMap();
            if (labelsMap.containsKey(str)) {
                return labelsMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // defpackage.gx8
        public int getRemoveTarget() {
            return ((fx8) this.b).getRemoveTarget();
        }

        @Override // defpackage.gx8
        public d getTargetChangeCase() {
            return ((fx8) this.b).getTargetChangeCase();
        }

        @Override // defpackage.gx8
        public boolean hasAddTarget() {
            return ((fx8) this.b).hasAddTarget();
        }

        @Override // defpackage.gx8
        public boolean hasRemoveTarget() {
            return ((fx8) this.b).hasRemoveTarget();
        }

        public b mergeAddTarget(nxf nxfVar) {
            e();
            ((fx8) this.b).mergeAddTarget(nxfVar);
            return this;
        }

        public b putAllLabels(Map<String, String> map) {
            e();
            ((fx8) this.b).getMutableLabelsMap().putAll(map);
            return this;
        }

        public b putLabels(String str, String str2) {
            str.getClass();
            str2.getClass();
            e();
            ((fx8) this.b).getMutableLabelsMap().put(str, str2);
            return this;
        }

        public b removeLabels(String str) {
            str.getClass();
            e();
            ((fx8) this.b).getMutableLabelsMap().remove(str);
            return this;
        }

        public b setAddTarget(nxf nxfVar) {
            e();
            ((fx8) this.b).setAddTarget(nxfVar);
            return this;
        }

        public b setDatabase(String str) {
            e();
            ((fx8) this.b).setDatabase(str);
            return this;
        }

        public b setDatabaseBytes(ui1 ui1Var) {
            e();
            ((fx8) this.b).setDatabaseBytes(ui1Var);
            return this;
        }

        public b setRemoveTarget(int i) {
            e();
            ((fx8) this.b).setRemoveTarget(i);
            return this;
        }

        private b() {
            super(fx8.DEFAULT_INSTANCE);
        }

        public b setAddTarget(nxf.b bVar) {
            e();
            ((fx8) this.b).setAddTarget(bVar.build());
            return this;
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

    public enum d {
        ADD_TARGET(2),
        REMOVE_TARGET(3),
        TARGETCHANGE_NOT_SET(0);

        public final int a;

        d(int i) {
            this.a = i;
        }

        public static d forNumber(int i) {
            if (i == 0) {
                return TARGETCHANGE_NOT_SET;
            }
            if (i == 2) {
                return ADD_TARGET;
            }
            if (i != 3) {
                return null;
            }
            return REMOVE_TARGET;
        }

        public int getNumber() {
            return this.a;
        }

        @Deprecated
        public static d valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        fx8 fx8Var = new fx8();
        DEFAULT_INSTANCE = fx8Var;
        nq6.h0(fx8.class, fx8Var);
    }

    private fx8() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAddTarget() {
        if (this.targetChangeCase_ == 2) {
            this.targetChangeCase_ = 0;
            this.targetChange_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDatabase() {
        this.database_ = getDefaultInstance().getDatabase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRemoveTarget() {
        if (this.targetChangeCase_ == 3) {
            this.targetChangeCase_ = 0;
            this.targetChange_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTargetChange() {
        this.targetChangeCase_ = 0;
        this.targetChange_ = null;
    }

    public static fx8 getDefaultInstance() {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeAddTarget(nxf nxfVar) {
        nxfVar.getClass();
        if (this.targetChangeCase_ != 2 || this.targetChange_ == nxf.getDefaultInstance()) {
            this.targetChange_ = nxfVar;
        } else {
            this.targetChange_ = nxf.newBuilder((nxf) this.targetChange_).mergeFrom(nxfVar).buildPartial();
        }
        this.targetChangeCase_ = 2;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static fx8 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (fx8) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static fx8 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (fx8) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<fx8> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAddTarget(nxf nxfVar) {
        nxfVar.getClass();
        this.targetChange_ = nxfVar;
        this.targetChangeCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDatabase(String str) {
        str.getClass();
        this.database_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDatabaseBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.database_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRemoveTarget(int i) {
        this.targetChangeCase_ = 3;
        this.targetChange_ = Integer.valueOf(i);
    }

    @Override // defpackage.gx8
    public boolean containsLabels(String str) {
        str.getClass();
        return internalGetLabels().containsKey(str);
    }

    @Override // defpackage.gx8
    public nxf getAddTarget() {
        return this.targetChangeCase_ == 2 ? (nxf) this.targetChange_ : nxf.getDefaultInstance();
    }

    @Override // defpackage.gx8
    public String getDatabase() {
        return this.database_;
    }

    @Override // defpackage.gx8
    public ui1 getDatabaseBytes() {
        return ui1.copyFromUtf8(this.database_);
    }

    @Override // defpackage.gx8
    @Deprecated
    public Map<String, String> getLabels() {
        return getLabelsMap();
    }

    @Override // defpackage.gx8
    public int getLabelsCount() {
        return internalGetLabels().size();
    }

    @Override // defpackage.gx8
    public Map<String, String> getLabelsMap() {
        return Collections.unmodifiableMap(internalGetLabels());
    }

    @Override // defpackage.gx8
    public String getLabelsOrDefault(String str, String str2) {
        str.getClass();
        lf9<String, String> lf9VarInternalGetLabels = internalGetLabels();
        return lf9VarInternalGetLabels.containsKey(str) ? lf9VarInternalGetLabels.get(str) : str2;
    }

    @Override // defpackage.gx8
    public String getLabelsOrThrow(String str) {
        str.getClass();
        lf9<String, String> lf9VarInternalGetLabels = internalGetLabels();
        if (lf9VarInternalGetLabels.containsKey(str)) {
            return lf9VarInternalGetLabels.get(str);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.gx8
    public int getRemoveTarget() {
        if (this.targetChangeCase_ == 3) {
            return ((Integer) this.targetChange_).intValue();
        }
        return 0;
    }

    @Override // defpackage.gx8
    public d getTargetChangeCase() {
        return d.forNumber(this.targetChangeCase_);
    }

    @Override // defpackage.gx8
    public boolean hasAddTarget() {
        return this.targetChangeCase_ == 2;
    }

    @Override // defpackage.gx8
    public boolean hasRemoveTarget() {
        return this.targetChangeCase_ == 3;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new fx8();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0001\u0000\u0000\u0001Ȉ\u0002<\u0000\u00037\u0000\u00042", new Object[]{"targetChange_", "targetChangeCase_", "database_", nxf.class, "labels_", c.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<fx8> cVar = PARSER;
                if (cVar == null) {
                    synchronized (fx8.class) {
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

    public static b newBuilder(fx8 fx8Var) {
        return DEFAULT_INSTANCE.o(fx8Var);
    }

    public static fx8 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (fx8) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static fx8 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (fx8) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static fx8 parseFrom(ui1 ui1Var) throws j18 {
        return (fx8) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static fx8 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (fx8) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static fx8 parseFrom(byte[] bArr) throws j18 {
        return (fx8) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static fx8 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (fx8) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static fx8 parseFrom(InputStream inputStream) throws IOException {
        return (fx8) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static fx8 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (fx8) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static fx8 parseFrom(o42 o42Var) throws IOException {
        return (fx8) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static fx8 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (fx8) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
