package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class s49 extends nq6<s49, b> implements t49 {
    private static final s49 DEFAULT_INSTANCE;
    public static final int DESCRIPTION_FIELD_NUMBER = 3;
    public static final int DISPLAY_NAME_FIELD_NUMBER = 4;
    public static final int LABELS_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0c<s49> PARSER;
    private String name_ = "";
    private cx7.k<vg8> labels_ = nq6.x();
    private String description_ = "";
    private String displayName_ = "";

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

    public static final class b extends nq6.b<s49, b> implements t49 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllLabels(Iterable<? extends vg8> iterable) {
            e();
            ((s49) this.b).addAllLabels(iterable);
            return this;
        }

        public b addLabels(vg8 vg8Var) {
            e();
            ((s49) this.b).addLabels(vg8Var);
            return this;
        }

        public b clearDescription() {
            e();
            ((s49) this.b).clearDescription();
            return this;
        }

        public b clearDisplayName() {
            e();
            ((s49) this.b).clearDisplayName();
            return this;
        }

        public b clearLabels() {
            e();
            ((s49) this.b).clearLabels();
            return this;
        }

        public b clearName() {
            e();
            ((s49) this.b).clearName();
            return this;
        }

        @Override // defpackage.t49
        public String getDescription() {
            return ((s49) this.b).getDescription();
        }

        @Override // defpackage.t49
        public ui1 getDescriptionBytes() {
            return ((s49) this.b).getDescriptionBytes();
        }

        @Override // defpackage.t49
        public String getDisplayName() {
            return ((s49) this.b).getDisplayName();
        }

        @Override // defpackage.t49
        public ui1 getDisplayNameBytes() {
            return ((s49) this.b).getDisplayNameBytes();
        }

        @Override // defpackage.t49
        public vg8 getLabels(int i) {
            return ((s49) this.b).getLabels(i);
        }

        @Override // defpackage.t49
        public int getLabelsCount() {
            return ((s49) this.b).getLabelsCount();
        }

        @Override // defpackage.t49
        public List<vg8> getLabelsList() {
            return Collections.unmodifiableList(((s49) this.b).getLabelsList());
        }

        @Override // defpackage.t49
        public String getName() {
            return ((s49) this.b).getName();
        }

        @Override // defpackage.t49
        public ui1 getNameBytes() {
            return ((s49) this.b).getNameBytes();
        }

        public b removeLabels(int i) {
            e();
            ((s49) this.b).removeLabels(i);
            return this;
        }

        public b setDescription(String str) {
            e();
            ((s49) this.b).setDescription(str);
            return this;
        }

        public b setDescriptionBytes(ui1 ui1Var) {
            e();
            ((s49) this.b).setDescriptionBytes(ui1Var);
            return this;
        }

        public b setDisplayName(String str) {
            e();
            ((s49) this.b).setDisplayName(str);
            return this;
        }

        public b setDisplayNameBytes(ui1 ui1Var) {
            e();
            ((s49) this.b).setDisplayNameBytes(ui1Var);
            return this;
        }

        public b setLabels(int i, vg8 vg8Var) {
            e();
            ((s49) this.b).setLabels(i, vg8Var);
            return this;
        }

        public b setName(String str) {
            e();
            ((s49) this.b).setName(str);
            return this;
        }

        public b setNameBytes(ui1 ui1Var) {
            e();
            ((s49) this.b).setNameBytes(ui1Var);
            return this;
        }

        private b() {
            super(s49.DEFAULT_INSTANCE);
        }

        public b addLabels(int i, vg8 vg8Var) {
            e();
            ((s49) this.b).addLabels(i, vg8Var);
            return this;
        }

        public b setLabels(int i, vg8.b bVar) {
            e();
            ((s49) this.b).setLabels(i, bVar.build());
            return this;
        }

        public b addLabels(vg8.b bVar) {
            e();
            ((s49) this.b).addLabels(bVar.build());
            return this;
        }

        public b addLabels(int i, vg8.b bVar) {
            e();
            ((s49) this.b).addLabels(i, bVar.build());
            return this;
        }
    }

    static {
        s49 s49Var = new s49();
        DEFAULT_INSTANCE = s49Var;
        nq6.h0(s49.class, s49Var);
    }

    private s49() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllLabels(Iterable<? extends vg8> iterable) {
        ensureLabelsIsMutable();
        e3.b(iterable, this.labels_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLabels(vg8 vg8Var) {
        vg8Var.getClass();
        ensureLabelsIsMutable();
        this.labels_.add(vg8Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDescription() {
        this.description_ = getDefaultInstance().getDescription();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDisplayName() {
        this.displayName_ = getDefaultInstance().getDisplayName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearLabels() {
        this.labels_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    private void ensureLabelsIsMutable() {
        cx7.k<vg8> kVar = this.labels_;
        if (kVar.isModifiable()) {
            return;
        }
        this.labels_ = nq6.P(kVar);
    }

    public static s49 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static s49 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (s49) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static s49 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (s49) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<s49> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeLabels(int i) {
        ensureLabelsIsMutable();
        this.labels_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDescription(String str) {
        str.getClass();
        this.description_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDescriptionBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.description_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplayName(String str) {
        str.getClass();
        this.displayName_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDisplayNameBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.displayName_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLabels(int i, vg8 vg8Var) {
        vg8Var.getClass();
        ensureLabelsIsMutable();
        this.labels_.set(i, vg8Var);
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

    @Override // defpackage.t49
    public String getDescription() {
        return this.description_;
    }

    @Override // defpackage.t49
    public ui1 getDescriptionBytes() {
        return ui1.copyFromUtf8(this.description_);
    }

    @Override // defpackage.t49
    public String getDisplayName() {
        return this.displayName_;
    }

    @Override // defpackage.t49
    public ui1 getDisplayNameBytes() {
        return ui1.copyFromUtf8(this.displayName_);
    }

    @Override // defpackage.t49
    public vg8 getLabels(int i) {
        return this.labels_.get(i);
    }

    @Override // defpackage.t49
    public int getLabelsCount() {
        return this.labels_.size();
    }

    @Override // defpackage.t49
    public List<vg8> getLabelsList() {
        return this.labels_;
    }

    public wg8 getLabelsOrBuilder(int i) {
        return this.labels_.get(i);
    }

    public List<? extends wg8> getLabelsOrBuilderList() {
        return this.labels_;
    }

    @Override // defpackage.t49
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.t49
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new s49();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0001\u0000\u0001Ȉ\u0002\u001b\u0003Ȉ\u0004Ȉ", new Object[]{"name_", "labels_", vg8.class, "description_", "displayName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<s49> cVar = PARSER;
                if (cVar == null) {
                    synchronized (s49.class) {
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

    public static b newBuilder(s49 s49Var) {
        return DEFAULT_INSTANCE.o(s49Var);
    }

    public static s49 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (s49) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static s49 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (s49) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static s49 parseFrom(ui1 ui1Var) throws j18 {
        return (s49) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLabels(int i, vg8 vg8Var) {
        vg8Var.getClass();
        ensureLabelsIsMutable();
        this.labels_.add(i, vg8Var);
    }

    public static s49 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (s49) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static s49 parseFrom(byte[] bArr) throws j18 {
        return (s49) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static s49 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (s49) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static s49 parseFrom(InputStream inputStream) throws IOException {
        return (s49) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static s49 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (s49) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static s49 parseFrom(o42 o42Var) throws IOException {
        return (s49) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static s49 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (s49) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
