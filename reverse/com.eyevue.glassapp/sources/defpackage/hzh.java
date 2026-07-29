package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class hzh extends nq6<hzh, b> implements izh {
    public static final int DATABASE_FIELD_NUMBER = 1;
    private static final hzh DEFAULT_INSTANCE;
    public static final int LABELS_FIELD_NUMBER = 5;
    private static volatile y0c<hzh> PARSER = null;
    public static final int STREAM_ID_FIELD_NUMBER = 2;
    public static final int STREAM_TOKEN_FIELD_NUMBER = 4;
    public static final int WRITES_FIELD_NUMBER = 3;
    private lf9<String, String> labels_ = lf9.emptyMapField();
    private String database_ = "";
    private String streamId_ = "";
    private cx7.k<zyh> writes_ = nq6.x();
    private ui1 streamToken_ = ui1.e;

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

    public static final class b extends nq6.b<hzh, b> implements izh {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllWrites(Iterable<? extends zyh> iterable) {
            e();
            ((hzh) this.b).addAllWrites(iterable);
            return this;
        }

        public b addWrites(zyh zyhVar) {
            e();
            ((hzh) this.b).addWrites(zyhVar);
            return this;
        }

        public b clearDatabase() {
            e();
            ((hzh) this.b).clearDatabase();
            return this;
        }

        public b clearLabels() {
            e();
            ((hzh) this.b).getMutableLabelsMap().clear();
            return this;
        }

        public b clearStreamId() {
            e();
            ((hzh) this.b).clearStreamId();
            return this;
        }

        public b clearStreamToken() {
            e();
            ((hzh) this.b).clearStreamToken();
            return this;
        }

        public b clearWrites() {
            e();
            ((hzh) this.b).clearWrites();
            return this;
        }

        @Override // defpackage.izh
        public boolean containsLabels(String str) {
            str.getClass();
            return ((hzh) this.b).getLabelsMap().containsKey(str);
        }

        @Override // defpackage.izh
        public String getDatabase() {
            return ((hzh) this.b).getDatabase();
        }

        @Override // defpackage.izh
        public ui1 getDatabaseBytes() {
            return ((hzh) this.b).getDatabaseBytes();
        }

        @Override // defpackage.izh
        @Deprecated
        public Map<String, String> getLabels() {
            return getLabelsMap();
        }

        @Override // defpackage.izh
        public int getLabelsCount() {
            return ((hzh) this.b).getLabelsMap().size();
        }

        @Override // defpackage.izh
        public Map<String, String> getLabelsMap() {
            return Collections.unmodifiableMap(((hzh) this.b).getLabelsMap());
        }

        @Override // defpackage.izh
        public String getLabelsOrDefault(String str, String str2) {
            str.getClass();
            Map<String, String> labelsMap = ((hzh) this.b).getLabelsMap();
            return labelsMap.containsKey(str) ? labelsMap.get(str) : str2;
        }

        @Override // defpackage.izh
        public String getLabelsOrThrow(String str) {
            str.getClass();
            Map<String, String> labelsMap = ((hzh) this.b).getLabelsMap();
            if (labelsMap.containsKey(str)) {
                return labelsMap.get(str);
            }
            throw new IllegalArgumentException();
        }

        @Override // defpackage.izh
        public String getStreamId() {
            return ((hzh) this.b).getStreamId();
        }

        @Override // defpackage.izh
        public ui1 getStreamIdBytes() {
            return ((hzh) this.b).getStreamIdBytes();
        }

        @Override // defpackage.izh
        public ui1 getStreamToken() {
            return ((hzh) this.b).getStreamToken();
        }

        @Override // defpackage.izh
        public zyh getWrites(int i) {
            return ((hzh) this.b).getWrites(i);
        }

        @Override // defpackage.izh
        public int getWritesCount() {
            return ((hzh) this.b).getWritesCount();
        }

        @Override // defpackage.izh
        public List<zyh> getWritesList() {
            return Collections.unmodifiableList(((hzh) this.b).getWritesList());
        }

        public b putAllLabels(Map<String, String> map) {
            e();
            ((hzh) this.b).getMutableLabelsMap().putAll(map);
            return this;
        }

        public b putLabels(String str, String str2) {
            str.getClass();
            str2.getClass();
            e();
            ((hzh) this.b).getMutableLabelsMap().put(str, str2);
            return this;
        }

        public b removeLabels(String str) {
            str.getClass();
            e();
            ((hzh) this.b).getMutableLabelsMap().remove(str);
            return this;
        }

        public b removeWrites(int i) {
            e();
            ((hzh) this.b).removeWrites(i);
            return this;
        }

        public b setDatabase(String str) {
            e();
            ((hzh) this.b).setDatabase(str);
            return this;
        }

        public b setDatabaseBytes(ui1 ui1Var) {
            e();
            ((hzh) this.b).setDatabaseBytes(ui1Var);
            return this;
        }

        public b setStreamId(String str) {
            e();
            ((hzh) this.b).setStreamId(str);
            return this;
        }

        public b setStreamIdBytes(ui1 ui1Var) {
            e();
            ((hzh) this.b).setStreamIdBytes(ui1Var);
            return this;
        }

        public b setStreamToken(ui1 ui1Var) {
            e();
            ((hzh) this.b).setStreamToken(ui1Var);
            return this;
        }

        public b setWrites(int i, zyh zyhVar) {
            e();
            ((hzh) this.b).setWrites(i, zyhVar);
            return this;
        }

        private b() {
            super(hzh.DEFAULT_INSTANCE);
        }

        public b addWrites(int i, zyh zyhVar) {
            e();
            ((hzh) this.b).addWrites(i, zyhVar);
            return this;
        }

        public b setWrites(int i, zyh.b bVar) {
            e();
            ((hzh) this.b).setWrites(i, bVar.build());
            return this;
        }

        public b addWrites(zyh.b bVar) {
            e();
            ((hzh) this.b).addWrites(bVar.build());
            return this;
        }

        public b addWrites(int i, zyh.b bVar) {
            e();
            ((hzh) this.b).addWrites(i, bVar.build());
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

    static {
        hzh hzhVar = new hzh();
        DEFAULT_INSTANCE = hzhVar;
        nq6.h0(hzh.class, hzhVar);
    }

    private hzh() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllWrites(Iterable<? extends zyh> iterable) {
        ensureWritesIsMutable();
        e3.b(iterable, this.writes_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWrites(zyh zyhVar) {
        zyhVar.getClass();
        ensureWritesIsMutable();
        this.writes_.add(zyhVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDatabase() {
        this.database_ = getDefaultInstance().getDatabase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStreamId() {
        this.streamId_ = getDefaultInstance().getStreamId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStreamToken() {
        this.streamToken_ = getDefaultInstance().getStreamToken();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWrites() {
        this.writes_ = nq6.x();
    }

    private void ensureWritesIsMutable() {
        cx7.k<zyh> kVar = this.writes_;
        if (kVar.isModifiable()) {
            return;
        }
        this.writes_ = nq6.P(kVar);
    }

    public static hzh getDefaultInstance() {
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

    public static hzh parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (hzh) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static hzh parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (hzh) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<hzh> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeWrites(int i) {
        ensureWritesIsMutable();
        this.writes_.remove(i);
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
    public void setStreamId(String str) {
        str.getClass();
        this.streamId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStreamIdBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.streamId_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStreamToken(ui1 ui1Var) {
        ui1Var.getClass();
        this.streamToken_ = ui1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWrites(int i, zyh zyhVar) {
        zyhVar.getClass();
        ensureWritesIsMutable();
        this.writes_.set(i, zyhVar);
    }

    @Override // defpackage.izh
    public boolean containsLabels(String str) {
        str.getClass();
        return internalGetLabels().containsKey(str);
    }

    @Override // defpackage.izh
    public String getDatabase() {
        return this.database_;
    }

    @Override // defpackage.izh
    public ui1 getDatabaseBytes() {
        return ui1.copyFromUtf8(this.database_);
    }

    @Override // defpackage.izh
    @Deprecated
    public Map<String, String> getLabels() {
        return getLabelsMap();
    }

    @Override // defpackage.izh
    public int getLabelsCount() {
        return internalGetLabels().size();
    }

    @Override // defpackage.izh
    public Map<String, String> getLabelsMap() {
        return Collections.unmodifiableMap(internalGetLabels());
    }

    @Override // defpackage.izh
    public String getLabelsOrDefault(String str, String str2) {
        str.getClass();
        lf9<String, String> lf9VarInternalGetLabels = internalGetLabels();
        return lf9VarInternalGetLabels.containsKey(str) ? lf9VarInternalGetLabels.get(str) : str2;
    }

    @Override // defpackage.izh
    public String getLabelsOrThrow(String str) {
        str.getClass();
        lf9<String, String> lf9VarInternalGetLabels = internalGetLabels();
        if (lf9VarInternalGetLabels.containsKey(str)) {
            return lf9VarInternalGetLabels.get(str);
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.izh
    public String getStreamId() {
        return this.streamId_;
    }

    @Override // defpackage.izh
    public ui1 getStreamIdBytes() {
        return ui1.copyFromUtf8(this.streamId_);
    }

    @Override // defpackage.izh
    public ui1 getStreamToken() {
        return this.streamToken_;
    }

    @Override // defpackage.izh
    public zyh getWrites(int i) {
        return this.writes_.get(i);
    }

    @Override // defpackage.izh
    public int getWritesCount() {
        return this.writes_.size();
    }

    @Override // defpackage.izh
    public List<zyh> getWritesList() {
        return this.writes_;
    }

    public fzh getWritesOrBuilder(int i) {
        return this.writes_.get(i);
    }

    public List<? extends fzh> getWritesOrBuilderList() {
        return this.writes_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new hzh();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0001\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\u001b\u0004\n\u00052", new Object[]{"database_", "streamId_", "writes_", zyh.class, "streamToken_", "labels_", c.a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<hzh> cVar = PARSER;
                if (cVar == null) {
                    synchronized (hzh.class) {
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

    public static b newBuilder(hzh hzhVar) {
        return DEFAULT_INSTANCE.o(hzhVar);
    }

    public static hzh parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (hzh) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static hzh parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (hzh) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static hzh parseFrom(ui1 ui1Var) throws j18 {
        return (hzh) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addWrites(int i, zyh zyhVar) {
        zyhVar.getClass();
        ensureWritesIsMutable();
        this.writes_.add(i, zyhVar);
    }

    public static hzh parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (hzh) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static hzh parseFrom(byte[] bArr) throws j18 {
        return (hzh) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static hzh parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (hzh) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static hzh parseFrom(InputStream inputStream) throws IOException {
        return (hzh) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static hzh parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (hzh) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static hzh parseFrom(o42 o42Var) throws IOException {
        return (hzh) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static hzh parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (hzh) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
