package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class hub extends nq6<hub, b> implements jub {
    public static final int CONTENT_FIELD_NUMBER = 2;
    private static final hub DEFAULT_INSTANCE;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0c<hub> PARSER = null;
    public static final int SUBPAGES_FIELD_NUMBER = 3;
    private String name_ = "";
    private String content_ = "";
    private cx7.k<hub> subpages_ = nq6.x();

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

    public static final class b extends nq6.b<hub, b> implements jub {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllSubpages(Iterable<? extends hub> iterable) {
            e();
            ((hub) this.b).addAllSubpages(iterable);
            return this;
        }

        public b addSubpages(hub hubVar) {
            e();
            ((hub) this.b).addSubpages(hubVar);
            return this;
        }

        public b clearContent() {
            e();
            ((hub) this.b).clearContent();
            return this;
        }

        public b clearName() {
            e();
            ((hub) this.b).clearName();
            return this;
        }

        public b clearSubpages() {
            e();
            ((hub) this.b).clearSubpages();
            return this;
        }

        @Override // defpackage.jub
        public String getContent() {
            return ((hub) this.b).getContent();
        }

        @Override // defpackage.jub
        public ui1 getContentBytes() {
            return ((hub) this.b).getContentBytes();
        }

        @Override // defpackage.jub
        public String getName() {
            return ((hub) this.b).getName();
        }

        @Override // defpackage.jub
        public ui1 getNameBytes() {
            return ((hub) this.b).getNameBytes();
        }

        @Override // defpackage.jub
        public hub getSubpages(int i) {
            return ((hub) this.b).getSubpages(i);
        }

        @Override // defpackage.jub
        public int getSubpagesCount() {
            return ((hub) this.b).getSubpagesCount();
        }

        @Override // defpackage.jub
        public List<hub> getSubpagesList() {
            return Collections.unmodifiableList(((hub) this.b).getSubpagesList());
        }

        public b removeSubpages(int i) {
            e();
            ((hub) this.b).removeSubpages(i);
            return this;
        }

        public b setContent(String str) {
            e();
            ((hub) this.b).setContent(str);
            return this;
        }

        public b setContentBytes(ui1 ui1Var) {
            e();
            ((hub) this.b).setContentBytes(ui1Var);
            return this;
        }

        public b setName(String str) {
            e();
            ((hub) this.b).setName(str);
            return this;
        }

        public b setNameBytes(ui1 ui1Var) {
            e();
            ((hub) this.b).setNameBytes(ui1Var);
            return this;
        }

        public b setSubpages(int i, hub hubVar) {
            e();
            ((hub) this.b).setSubpages(i, hubVar);
            return this;
        }

        private b() {
            super(hub.DEFAULT_INSTANCE);
        }

        public b addSubpages(int i, hub hubVar) {
            e();
            ((hub) this.b).addSubpages(i, hubVar);
            return this;
        }

        public b setSubpages(int i, b bVar) {
            e();
            ((hub) this.b).setSubpages(i, bVar.build());
            return this;
        }

        public b addSubpages(b bVar) {
            e();
            ((hub) this.b).addSubpages(bVar.build());
            return this;
        }

        public b addSubpages(int i, b bVar) {
            e();
            ((hub) this.b).addSubpages(i, bVar.build());
            return this;
        }
    }

    static {
        hub hubVar = new hub();
        DEFAULT_INSTANCE = hubVar;
        nq6.h0(hub.class, hubVar);
    }

    private hub() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllSubpages(Iterable<? extends hub> iterable) {
        ensureSubpagesIsMutable();
        e3.b(iterable, this.subpages_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSubpages(hub hubVar) {
        hubVar.getClass();
        ensureSubpagesIsMutable();
        this.subpages_.add(hubVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearContent() {
        this.content_ = getDefaultInstance().getContent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSubpages() {
        this.subpages_ = nq6.x();
    }

    private void ensureSubpagesIsMutable() {
        cx7.k<hub> kVar = this.subpages_;
        if (kVar.isModifiable()) {
            return;
        }
        this.subpages_ = nq6.P(kVar);
    }

    public static hub getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static hub parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (hub) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static hub parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (hub) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<hub> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeSubpages(int i) {
        ensureSubpagesIsMutable();
        this.subpages_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContent(String str) {
        str.getClass();
        this.content_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContentBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.content_ = ui1Var.toStringUtf8();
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
    public void setSubpages(int i, hub hubVar) {
        hubVar.getClass();
        ensureSubpagesIsMutable();
        this.subpages_.set(i, hubVar);
    }

    @Override // defpackage.jub
    public String getContent() {
        return this.content_;
    }

    @Override // defpackage.jub
    public ui1 getContentBytes() {
        return ui1.copyFromUtf8(this.content_);
    }

    @Override // defpackage.jub
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.jub
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.jub
    public hub getSubpages(int i) {
        return this.subpages_.get(i);
    }

    @Override // defpackage.jub
    public int getSubpagesCount() {
        return this.subpages_.size();
    }

    @Override // defpackage.jub
    public List<hub> getSubpagesList() {
        return this.subpages_;
    }

    public jub getSubpagesOrBuilder(int i) {
        return this.subpages_.get(i);
    }

    public List<? extends jub> getSubpagesOrBuilderList() {
        return this.subpages_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new hub();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0001\u0000\u0001Ȉ\u0002Ȉ\u0003\u001b", new Object[]{"name_", "content_", "subpages_", hub.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<hub> cVar = PARSER;
                if (cVar == null) {
                    synchronized (hub.class) {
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

    public static b newBuilder(hub hubVar) {
        return DEFAULT_INSTANCE.o(hubVar);
    }

    public static hub parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (hub) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static hub parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (hub) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static hub parseFrom(ui1 ui1Var) throws j18 {
        return (hub) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addSubpages(int i, hub hubVar) {
        hubVar.getClass();
        ensureSubpagesIsMutable();
        this.subpages_.add(i, hubVar);
    }

    public static hub parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (hub) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static hub parseFrom(byte[] bArr) throws j18 {
        return (hub) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static hub parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (hub) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static hub parseFrom(InputStream inputStream) throws IOException {
        return (hub) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static hub parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (hub) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static hub parseFrom(o42 o42Var) throws IOException {
        return (hub) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static hub parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (hub) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
