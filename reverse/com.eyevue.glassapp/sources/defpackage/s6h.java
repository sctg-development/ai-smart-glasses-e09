package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class s6h extends nq6<s6h, b> implements t6h {
    private static final s6h DEFAULT_INSTANCE;
    private static volatile y0c<s6h> PARSER = null;
    public static final int PRODUCER_NOTIFICATION_CHANNEL_FIELD_NUMBER = 7;
    public static final int REQUIREMENTS_FIELD_NUMBER = 1;
    public static final int RULES_FIELD_NUMBER = 6;
    private cx7.k<String> requirements_ = nq6.x();
    private cx7.k<v6h> rules_ = nq6.x();
    private String producerNotificationChannel_ = "";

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

    public static final class b extends nq6.b<s6h, b> implements t6h {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllRequirements(Iterable<String> iterable) {
            e();
            ((s6h) this.b).addAllRequirements(iterable);
            return this;
        }

        public b addAllRules(Iterable<? extends v6h> iterable) {
            e();
            ((s6h) this.b).addAllRules(iterable);
            return this;
        }

        public b addRequirements(String str) {
            e();
            ((s6h) this.b).addRequirements(str);
            return this;
        }

        public b addRequirementsBytes(ui1 ui1Var) {
            e();
            ((s6h) this.b).addRequirementsBytes(ui1Var);
            return this;
        }

        public b addRules(v6h v6hVar) {
            e();
            ((s6h) this.b).addRules(v6hVar);
            return this;
        }

        public b clearProducerNotificationChannel() {
            e();
            ((s6h) this.b).clearProducerNotificationChannel();
            return this;
        }

        public b clearRequirements() {
            e();
            ((s6h) this.b).clearRequirements();
            return this;
        }

        public b clearRules() {
            e();
            ((s6h) this.b).clearRules();
            return this;
        }

        @Override // defpackage.t6h
        public String getProducerNotificationChannel() {
            return ((s6h) this.b).getProducerNotificationChannel();
        }

        @Override // defpackage.t6h
        public ui1 getProducerNotificationChannelBytes() {
            return ((s6h) this.b).getProducerNotificationChannelBytes();
        }

        @Override // defpackage.t6h
        public String getRequirements(int i) {
            return ((s6h) this.b).getRequirements(i);
        }

        @Override // defpackage.t6h
        public ui1 getRequirementsBytes(int i) {
            return ((s6h) this.b).getRequirementsBytes(i);
        }

        @Override // defpackage.t6h
        public int getRequirementsCount() {
            return ((s6h) this.b).getRequirementsCount();
        }

        @Override // defpackage.t6h
        public List<String> getRequirementsList() {
            return Collections.unmodifiableList(((s6h) this.b).getRequirementsList());
        }

        @Override // defpackage.t6h
        public v6h getRules(int i) {
            return ((s6h) this.b).getRules(i);
        }

        @Override // defpackage.t6h
        public int getRulesCount() {
            return ((s6h) this.b).getRulesCount();
        }

        @Override // defpackage.t6h
        public List<v6h> getRulesList() {
            return Collections.unmodifiableList(((s6h) this.b).getRulesList());
        }

        public b removeRules(int i) {
            e();
            ((s6h) this.b).removeRules(i);
            return this;
        }

        public b setProducerNotificationChannel(String str) {
            e();
            ((s6h) this.b).setProducerNotificationChannel(str);
            return this;
        }

        public b setProducerNotificationChannelBytes(ui1 ui1Var) {
            e();
            ((s6h) this.b).setProducerNotificationChannelBytes(ui1Var);
            return this;
        }

        public b setRequirements(int i, String str) {
            e();
            ((s6h) this.b).setRequirements(i, str);
            return this;
        }

        public b setRules(int i, v6h v6hVar) {
            e();
            ((s6h) this.b).setRules(i, v6hVar);
            return this;
        }

        private b() {
            super(s6h.DEFAULT_INSTANCE);
        }

        public b addRules(int i, v6h v6hVar) {
            e();
            ((s6h) this.b).addRules(i, v6hVar);
            return this;
        }

        public b setRules(int i, v6h.b bVar) {
            e();
            ((s6h) this.b).setRules(i, bVar.build());
            return this;
        }

        public b addRules(v6h.b bVar) {
            e();
            ((s6h) this.b).addRules(bVar.build());
            return this;
        }

        public b addRules(int i, v6h.b bVar) {
            e();
            ((s6h) this.b).addRules(i, bVar.build());
            return this;
        }
    }

    static {
        s6h s6hVar = new s6h();
        DEFAULT_INSTANCE = s6hVar;
        nq6.h0(s6h.class, s6hVar);
    }

    private s6h() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRequirements(Iterable<String> iterable) {
        ensureRequirementsIsMutable();
        e3.b(iterable, this.requirements_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRules(Iterable<? extends v6h> iterable) {
        ensureRulesIsMutable();
        e3.b(iterable, this.rules_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRequirements(String str) {
        str.getClass();
        ensureRequirementsIsMutable();
        this.requirements_.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRequirementsBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        ensureRequirementsIsMutable();
        this.requirements_.add(ui1Var.toStringUtf8());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRules(v6h v6hVar) {
        v6hVar.getClass();
        ensureRulesIsMutable();
        this.rules_.add(v6hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearProducerNotificationChannel() {
        this.producerNotificationChannel_ = getDefaultInstance().getProducerNotificationChannel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRequirements() {
        this.requirements_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRules() {
        this.rules_ = nq6.x();
    }

    private void ensureRequirementsIsMutable() {
        cx7.k<String> kVar = this.requirements_;
        if (kVar.isModifiable()) {
            return;
        }
        this.requirements_ = nq6.P(kVar);
    }

    private void ensureRulesIsMutable() {
        cx7.k<v6h> kVar = this.rules_;
        if (kVar.isModifiable()) {
            return;
        }
        this.rules_ = nq6.P(kVar);
    }

    public static s6h getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static s6h parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (s6h) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static s6h parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (s6h) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<s6h> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRules(int i) {
        ensureRulesIsMutable();
        this.rules_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProducerNotificationChannel(String str) {
        str.getClass();
        this.producerNotificationChannel_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProducerNotificationChannelBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.producerNotificationChannel_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRequirements(int i, String str) {
        str.getClass();
        ensureRequirementsIsMutable();
        this.requirements_.set(i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRules(int i, v6h v6hVar) {
        v6hVar.getClass();
        ensureRulesIsMutable();
        this.rules_.set(i, v6hVar);
    }

    @Override // defpackage.t6h
    public String getProducerNotificationChannel() {
        return this.producerNotificationChannel_;
    }

    @Override // defpackage.t6h
    public ui1 getProducerNotificationChannelBytes() {
        return ui1.copyFromUtf8(this.producerNotificationChannel_);
    }

    @Override // defpackage.t6h
    public String getRequirements(int i) {
        return this.requirements_.get(i);
    }

    @Override // defpackage.t6h
    public ui1 getRequirementsBytes(int i) {
        return ui1.copyFromUtf8(this.requirements_.get(i));
    }

    @Override // defpackage.t6h
    public int getRequirementsCount() {
        return this.requirements_.size();
    }

    @Override // defpackage.t6h
    public List<String> getRequirementsList() {
        return this.requirements_;
    }

    @Override // defpackage.t6h
    public v6h getRules(int i) {
        return this.rules_.get(i);
    }

    @Override // defpackage.t6h
    public int getRulesCount() {
        return this.rules_.size();
    }

    @Override // defpackage.t6h
    public List<v6h> getRulesList() {
        return this.rules_;
    }

    public w6h getRulesOrBuilder(int i) {
        return this.rules_.get(i);
    }

    public List<? extends w6h> getRulesOrBuilderList() {
        return this.rules_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new s6h();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0007\u0003\u0000\u0002\u0000\u0001Ț\u0006\u001b\u0007Ȉ", new Object[]{"requirements_", "rules_", v6h.class, "producerNotificationChannel_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<s6h> cVar = PARSER;
                if (cVar == null) {
                    synchronized (s6h.class) {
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

    public static b newBuilder(s6h s6hVar) {
        return DEFAULT_INSTANCE.o(s6hVar);
    }

    public static s6h parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (s6h) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static s6h parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (s6h) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static s6h parseFrom(ui1 ui1Var) throws j18 {
        return (s6h) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRules(int i, v6h v6hVar) {
        v6hVar.getClass();
        ensureRulesIsMutable();
        this.rules_.add(i, v6hVar);
    }

    public static s6h parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (s6h) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static s6h parseFrom(byte[] bArr) throws j18 {
        return (s6h) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static s6h parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (s6h) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static s6h parseFrom(InputStream inputStream) throws IOException {
        return (s6h) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static s6h parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (s6h) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static s6h parseFrom(o42 o42Var) throws IOException {
        return (s6h) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static s6h parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (s6h) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
