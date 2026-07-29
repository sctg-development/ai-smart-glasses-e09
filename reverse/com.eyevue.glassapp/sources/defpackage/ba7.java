package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ba7 extends nq6<ba7, b> implements ob7 {
    private static final ba7 DEFAULT_INSTANCE;
    public static final int FULLY_DECODE_RESERVED_EXPANSION_FIELD_NUMBER = 2;
    private static volatile y0c<ba7> PARSER = null;
    public static final int RULES_FIELD_NUMBER = 1;
    private boolean fullyDecodeReservedExpansion_;
    private cx7.k<vb7> rules_ = nq6.x();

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

    public static final class b extends nq6.b<ba7, b> implements ob7 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllRules(Iterable<? extends vb7> iterable) {
            e();
            ((ba7) this.b).addAllRules(iterable);
            return this;
        }

        public b addRules(vb7 vb7Var) {
            e();
            ((ba7) this.b).addRules(vb7Var);
            return this;
        }

        public b clearFullyDecodeReservedExpansion() {
            e();
            ((ba7) this.b).clearFullyDecodeReservedExpansion();
            return this;
        }

        public b clearRules() {
            e();
            ((ba7) this.b).clearRules();
            return this;
        }

        @Override // defpackage.ob7
        public boolean getFullyDecodeReservedExpansion() {
            return ((ba7) this.b).getFullyDecodeReservedExpansion();
        }

        @Override // defpackage.ob7
        public vb7 getRules(int i) {
            return ((ba7) this.b).getRules(i);
        }

        @Override // defpackage.ob7
        public int getRulesCount() {
            return ((ba7) this.b).getRulesCount();
        }

        @Override // defpackage.ob7
        public List<vb7> getRulesList() {
            return Collections.unmodifiableList(((ba7) this.b).getRulesList());
        }

        public b removeRules(int i) {
            e();
            ((ba7) this.b).removeRules(i);
            return this;
        }

        public b setFullyDecodeReservedExpansion(boolean z) {
            e();
            ((ba7) this.b).setFullyDecodeReservedExpansion(z);
            return this;
        }

        public b setRules(int i, vb7 vb7Var) {
            e();
            ((ba7) this.b).setRules(i, vb7Var);
            return this;
        }

        private b() {
            super(ba7.DEFAULT_INSTANCE);
        }

        public b addRules(int i, vb7 vb7Var) {
            e();
            ((ba7) this.b).addRules(i, vb7Var);
            return this;
        }

        public b setRules(int i, vb7.b bVar) {
            e();
            ((ba7) this.b).setRules(i, bVar.build());
            return this;
        }

        public b addRules(vb7.b bVar) {
            e();
            ((ba7) this.b).addRules(bVar.build());
            return this;
        }

        public b addRules(int i, vb7.b bVar) {
            e();
            ((ba7) this.b).addRules(i, bVar.build());
            return this;
        }
    }

    static {
        ba7 ba7Var = new ba7();
        DEFAULT_INSTANCE = ba7Var;
        nq6.h0(ba7.class, ba7Var);
    }

    private ba7() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllRules(Iterable<? extends vb7> iterable) {
        ensureRulesIsMutable();
        e3.b(iterable, this.rules_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRules(vb7 vb7Var) {
        vb7Var.getClass();
        ensureRulesIsMutable();
        this.rules_.add(vb7Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFullyDecodeReservedExpansion() {
        this.fullyDecodeReservedExpansion_ = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRules() {
        this.rules_ = nq6.x();
    }

    private void ensureRulesIsMutable() {
        cx7.k<vb7> kVar = this.rules_;
        if (kVar.isModifiable()) {
            return;
        }
        this.rules_ = nq6.P(kVar);
    }

    public static ba7 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static ba7 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ba7) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static ba7 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (ba7) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<ba7> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeRules(int i) {
        ensureRulesIsMutable();
        this.rules_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFullyDecodeReservedExpansion(boolean z) {
        this.fullyDecodeReservedExpansion_ = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRules(int i, vb7 vb7Var) {
        vb7Var.getClass();
        ensureRulesIsMutable();
        this.rules_.set(i, vb7Var);
    }

    @Override // defpackage.ob7
    public boolean getFullyDecodeReservedExpansion() {
        return this.fullyDecodeReservedExpansion_;
    }

    @Override // defpackage.ob7
    public vb7 getRules(int i) {
        return this.rules_.get(i);
    }

    @Override // defpackage.ob7
    public int getRulesCount() {
        return this.rules_.size();
    }

    @Override // defpackage.ob7
    public List<vb7> getRulesList() {
        return this.rules_;
    }

    public wb7 getRulesOrBuilder(int i) {
        return this.rules_.get(i);
    }

    public List<? extends wb7> getRulesOrBuilderList() {
        return this.rules_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new ba7();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0007", new Object[]{"rules_", vb7.class, "fullyDecodeReservedExpansion_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<ba7> cVar = PARSER;
                if (cVar == null) {
                    synchronized (ba7.class) {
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

    public static b newBuilder(ba7 ba7Var) {
        return DEFAULT_INSTANCE.o(ba7Var);
    }

    public static ba7 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ba7) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ba7 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (ba7) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static ba7 parseFrom(ui1 ui1Var) throws j18 {
        return (ba7) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addRules(int i, vb7 vb7Var) {
        vb7Var.getClass();
        ensureRulesIsMutable();
        this.rules_.add(i, vb7Var);
    }

    public static ba7 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (ba7) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static ba7 parseFrom(byte[] bArr) throws j18 {
        return (ba7) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static ba7 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (ba7) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static ba7 parseFrom(InputStream inputStream) throws IOException {
        return (ba7) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static ba7 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ba7) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ba7 parseFrom(o42 o42Var) throws IOException {
        return (ba7) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static ba7 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (ba7) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
