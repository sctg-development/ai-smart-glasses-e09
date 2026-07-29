package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class sha extends nq6<sha, b> implements tha {
    private static final sha DEFAULT_INSTANCE;
    public static final int DESCRIPTION_FIELD_NUMBER = 3;
    public static final int DISPLAY_NAME_FIELD_NUMBER = 2;
    public static final int LABELS_FIELD_NUMBER = 4;
    public static final int LAUNCH_STAGE_FIELD_NUMBER = 7;
    public static final int NAME_FIELD_NUMBER = 5;
    private static volatile y0c<sha> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 1;
    private int launchStage_;
    private String name_ = "";
    private String type_ = "";
    private String displayName_ = "";
    private String description_ = "";
    private cx7.k<vg8> labels_ = nq6.x();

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

    public static final class b extends nq6.b<sha, b> implements tha {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllLabels(Iterable<? extends vg8> iterable) {
            e();
            ((sha) this.b).addAllLabels(iterable);
            return this;
        }

        public b addLabels(vg8 vg8Var) {
            e();
            ((sha) this.b).addLabels(vg8Var);
            return this;
        }

        public b clearDescription() {
            e();
            ((sha) this.b).clearDescription();
            return this;
        }

        public b clearDisplayName() {
            e();
            ((sha) this.b).clearDisplayName();
            return this;
        }

        public b clearLabels() {
            e();
            ((sha) this.b).clearLabels();
            return this;
        }

        public b clearLaunchStage() {
            e();
            ((sha) this.b).clearLaunchStage();
            return this;
        }

        public b clearName() {
            e();
            ((sha) this.b).clearName();
            return this;
        }

        public b clearType() {
            e();
            ((sha) this.b).clearType();
            return this;
        }

        @Override // defpackage.tha
        public String getDescription() {
            return ((sha) this.b).getDescription();
        }

        @Override // defpackage.tha
        public ui1 getDescriptionBytes() {
            return ((sha) this.b).getDescriptionBytes();
        }

        @Override // defpackage.tha
        public String getDisplayName() {
            return ((sha) this.b).getDisplayName();
        }

        @Override // defpackage.tha
        public ui1 getDisplayNameBytes() {
            return ((sha) this.b).getDisplayNameBytes();
        }

        @Override // defpackage.tha
        public vg8 getLabels(int i) {
            return ((sha) this.b).getLabels(i);
        }

        @Override // defpackage.tha
        public int getLabelsCount() {
            return ((sha) this.b).getLabelsCount();
        }

        @Override // defpackage.tha
        public List<vg8> getLabelsList() {
            return Collections.unmodifiableList(((sha) this.b).getLabelsList());
        }

        @Override // defpackage.tha
        public vh8 getLaunchStage() {
            return ((sha) this.b).getLaunchStage();
        }

        @Override // defpackage.tha
        public int getLaunchStageValue() {
            return ((sha) this.b).getLaunchStageValue();
        }

        @Override // defpackage.tha
        public String getName() {
            return ((sha) this.b).getName();
        }

        @Override // defpackage.tha
        public ui1 getNameBytes() {
            return ((sha) this.b).getNameBytes();
        }

        @Override // defpackage.tha
        public String getType() {
            return ((sha) this.b).getType();
        }

        @Override // defpackage.tha
        public ui1 getTypeBytes() {
            return ((sha) this.b).getTypeBytes();
        }

        public b removeLabels(int i) {
            e();
            ((sha) this.b).removeLabels(i);
            return this;
        }

        public b setDescription(String str) {
            e();
            ((sha) this.b).setDescription(str);
            return this;
        }

        public b setDescriptionBytes(ui1 ui1Var) {
            e();
            ((sha) this.b).setDescriptionBytes(ui1Var);
            return this;
        }

        public b setDisplayName(String str) {
            e();
            ((sha) this.b).setDisplayName(str);
            return this;
        }

        public b setDisplayNameBytes(ui1 ui1Var) {
            e();
            ((sha) this.b).setDisplayNameBytes(ui1Var);
            return this;
        }

        public b setLabels(int i, vg8 vg8Var) {
            e();
            ((sha) this.b).setLabels(i, vg8Var);
            return this;
        }

        public b setLaunchStage(vh8 vh8Var) {
            e();
            ((sha) this.b).setLaunchStage(vh8Var);
            return this;
        }

        public b setLaunchStageValue(int i) {
            e();
            ((sha) this.b).setLaunchStageValue(i);
            return this;
        }

        public b setName(String str) {
            e();
            ((sha) this.b).setName(str);
            return this;
        }

        public b setNameBytes(ui1 ui1Var) {
            e();
            ((sha) this.b).setNameBytes(ui1Var);
            return this;
        }

        public b setType(String str) {
            e();
            ((sha) this.b).setType(str);
            return this;
        }

        public b setTypeBytes(ui1 ui1Var) {
            e();
            ((sha) this.b).setTypeBytes(ui1Var);
            return this;
        }

        private b() {
            super(sha.DEFAULT_INSTANCE);
        }

        public b addLabels(int i, vg8 vg8Var) {
            e();
            ((sha) this.b).addLabels(i, vg8Var);
            return this;
        }

        public b setLabels(int i, vg8.b bVar) {
            e();
            ((sha) this.b).setLabels(i, bVar.build());
            return this;
        }

        public b addLabels(vg8.b bVar) {
            e();
            ((sha) this.b).addLabels(bVar.build());
            return this;
        }

        public b addLabels(int i, vg8.b bVar) {
            e();
            ((sha) this.b).addLabels(i, bVar.build());
            return this;
        }
    }

    static {
        sha shaVar = new sha();
        DEFAULT_INSTANCE = shaVar;
        nq6.h0(sha.class, shaVar);
    }

    private sha() {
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
    public void clearLaunchStage() {
        this.launchStage_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = getDefaultInstance().getType();
    }

    private void ensureLabelsIsMutable() {
        cx7.k<vg8> kVar = this.labels_;
        if (kVar.isModifiable()) {
            return;
        }
        this.labels_ = nq6.P(kVar);
    }

    public static sha getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static sha parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (sha) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static sha parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (sha) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<sha> parser() {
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
    public void setLaunchStage(vh8 vh8Var) {
        this.launchStage_ = vh8Var.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLaunchStageValue(int i) {
        this.launchStage_ = i;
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
    public void setType(String str) {
        str.getClass();
        this.type_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.type_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.tha
    public String getDescription() {
        return this.description_;
    }

    @Override // defpackage.tha
    public ui1 getDescriptionBytes() {
        return ui1.copyFromUtf8(this.description_);
    }

    @Override // defpackage.tha
    public String getDisplayName() {
        return this.displayName_;
    }

    @Override // defpackage.tha
    public ui1 getDisplayNameBytes() {
        return ui1.copyFromUtf8(this.displayName_);
    }

    @Override // defpackage.tha
    public vg8 getLabels(int i) {
        return this.labels_.get(i);
    }

    @Override // defpackage.tha
    public int getLabelsCount() {
        return this.labels_.size();
    }

    @Override // defpackage.tha
    public List<vg8> getLabelsList() {
        return this.labels_;
    }

    public wg8 getLabelsOrBuilder(int i) {
        return this.labels_.get(i);
    }

    public List<? extends wg8> getLabelsOrBuilderList() {
        return this.labels_;
    }

    @Override // defpackage.tha
    public vh8 getLaunchStage() {
        vh8 vh8VarForNumber = vh8.forNumber(this.launchStage_);
        return vh8VarForNumber == null ? vh8.UNRECOGNIZED : vh8VarForNumber;
    }

    @Override // defpackage.tha
    public int getLaunchStageValue() {
        return this.launchStage_;
    }

    @Override // defpackage.tha
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.tha
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.tha
    public String getType() {
        return this.type_;
    }

    @Override // defpackage.tha
    public ui1 getTypeBytes() {
        return ui1.copyFromUtf8(this.type_);
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new sha();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0007\u0006\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ\u0004\u001b\u0005Ȉ\u0007\f", new Object[]{"type_", "displayName_", "description_", "labels_", vg8.class, "name_", "launchStage_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<sha> cVar = PARSER;
                if (cVar == null) {
                    synchronized (sha.class) {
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

    public static b newBuilder(sha shaVar) {
        return DEFAULT_INSTANCE.o(shaVar);
    }

    public static sha parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (sha) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static sha parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (sha) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static sha parseFrom(ui1 ui1Var) throws j18 {
        return (sha) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLabels(int i, vg8 vg8Var) {
        vg8Var.getClass();
        ensureLabelsIsMutable();
        this.labels_.add(i, vg8Var);
    }

    public static sha parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (sha) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static sha parseFrom(byte[] bArr) throws j18 {
        return (sha) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static sha parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (sha) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static sha parseFrom(InputStream inputStream) throws IOException {
        return (sha) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static sha parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (sha) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static sha parseFrom(o42 o42Var) throws IOException {
        return (sha) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static sha parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (sha) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
