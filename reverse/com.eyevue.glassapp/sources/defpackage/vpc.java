package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class vpc extends nq6<vpc, b> implements wpc {
    private static final vpc DEFAULT_INSTANCE;
    private static volatile y0c<vpc> PARSER = null;
    public static final int VIOLATIONS_FIELD_NUMBER = 1;
    private cx7.k<c> violations_ = nq6.x();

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

    public static final class b extends nq6.b<vpc, b> implements wpc {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllViolations(Iterable<? extends c> iterable) {
            e();
            ((vpc) this.b).addAllViolations(iterable);
            return this;
        }

        public b addViolations(c cVar) {
            e();
            ((vpc) this.b).addViolations(cVar);
            return this;
        }

        public b clearViolations() {
            e();
            ((vpc) this.b).clearViolations();
            return this;
        }

        @Override // defpackage.wpc
        public c getViolations(int i) {
            return ((vpc) this.b).getViolations(i);
        }

        @Override // defpackage.wpc
        public int getViolationsCount() {
            return ((vpc) this.b).getViolationsCount();
        }

        @Override // defpackage.wpc
        public List<c> getViolationsList() {
            return Collections.unmodifiableList(((vpc) this.b).getViolationsList());
        }

        public b removeViolations(int i) {
            e();
            ((vpc) this.b).removeViolations(i);
            return this;
        }

        public b setViolations(int i, c cVar) {
            e();
            ((vpc) this.b).setViolations(i, cVar);
            return this;
        }

        private b() {
            super(vpc.DEFAULT_INSTANCE);
        }

        public b addViolations(int i, c cVar) {
            e();
            ((vpc) this.b).addViolations(i, cVar);
            return this;
        }

        public b setViolations(int i, c.a aVar) {
            e();
            ((vpc) this.b).setViolations(i, aVar.build());
            return this;
        }

        public b addViolations(c.a aVar) {
            e();
            ((vpc) this.b).addViolations(aVar.build());
            return this;
        }

        public b addViolations(int i, c.a aVar) {
            e();
            ((vpc) this.b).addViolations(i, aVar.build());
            return this;
        }
    }

    public static final class c extends nq6<c, a> implements d {
        private static final c DEFAULT_INSTANCE;
        public static final int DESCRIPTION_FIELD_NUMBER = 3;
        private static volatile y0c<c> PARSER = null;
        public static final int SUBJECT_FIELD_NUMBER = 2;
        public static final int TYPE_FIELD_NUMBER = 1;
        private String type_ = "";
        private String subject_ = "";
        private String description_ = "";

        public static final class a extends nq6.b<c, a> implements d {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearDescription() {
                e();
                ((c) this.b).clearDescription();
                return this;
            }

            public a clearSubject() {
                e();
                ((c) this.b).clearSubject();
                return this;
            }

            public a clearType() {
                e();
                ((c) this.b).clearType();
                return this;
            }

            @Override // vpc.d
            public String getDescription() {
                return ((c) this.b).getDescription();
            }

            @Override // vpc.d
            public ui1 getDescriptionBytes() {
                return ((c) this.b).getDescriptionBytes();
            }

            @Override // vpc.d
            public String getSubject() {
                return ((c) this.b).getSubject();
            }

            @Override // vpc.d
            public ui1 getSubjectBytes() {
                return ((c) this.b).getSubjectBytes();
            }

            @Override // vpc.d
            public String getType() {
                return ((c) this.b).getType();
            }

            @Override // vpc.d
            public ui1 getTypeBytes() {
                return ((c) this.b).getTypeBytes();
            }

            public a setDescription(String str) {
                e();
                ((c) this.b).setDescription(str);
                return this;
            }

            public a setDescriptionBytes(ui1 ui1Var) {
                e();
                ((c) this.b).setDescriptionBytes(ui1Var);
                return this;
            }

            public a setSubject(String str) {
                e();
                ((c) this.b).setSubject(str);
                return this;
            }

            public a setSubjectBytes(ui1 ui1Var) {
                e();
                ((c) this.b).setSubjectBytes(ui1Var);
                return this;
            }

            public a setType(String str) {
                e();
                ((c) this.b).setType(str);
                return this;
            }

            public a setTypeBytes(ui1 ui1Var) {
                e();
                ((c) this.b).setTypeBytes(ui1Var);
                return this;
            }

            private a() {
                super(c.DEFAULT_INSTANCE);
            }
        }

        static {
            c cVar = new c();
            DEFAULT_INSTANCE = cVar;
            nq6.h0(c.class, cVar);
        }

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearDescription() {
            this.description_ = getDefaultInstance().getDescription();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSubject() {
            this.subject_ = getDefaultInstance().getSubject();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearType() {
            this.type_ = getDefaultInstance().getType();
        }

        public static c getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static c parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (c) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static c parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (c) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<c> parser() {
            return DEFAULT_INSTANCE.getParserForType();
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
        public void setSubject(String str) {
            str.getClass();
            this.subject_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSubjectBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.subject_ = ui1Var.toStringUtf8();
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

        @Override // vpc.d
        public String getDescription() {
            return this.description_;
        }

        @Override // vpc.d
        public ui1 getDescriptionBytes() {
            return ui1.copyFromUtf8(this.description_);
        }

        @Override // vpc.d
        public String getSubject() {
            return this.subject_;
        }

        @Override // vpc.d
        public ui1 getSubjectBytes() {
            return ui1.copyFromUtf8(this.subject_);
        }

        @Override // vpc.d
        public String getType() {
            return this.type_;
        }

        @Override // vpc.d
        public ui1 getTypeBytes() {
            return ui1.copyFromUtf8(this.type_);
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new c();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ\u0003Ȉ", new Object[]{"type_", "subject_", "description_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<c> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (c.class) {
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

        public static a newBuilder(c cVar) {
            return DEFAULT_INSTANCE.o(cVar);
        }

        public static c parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (c) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static c parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (c) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static c parseFrom(ui1 ui1Var) throws j18 {
            return (c) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        public static c parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (c) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static c parseFrom(byte[] bArr) throws j18 {
            return (c) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static c parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (c) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static c parseFrom(InputStream inputStream) throws IOException {
            return (c) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static c parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (c) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static c parseFrom(o42 o42Var) throws IOException {
            return (c) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static c parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (c) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface d extends nca {
        String getDescription();

        ui1 getDescriptionBytes();

        String getSubject();

        ui1 getSubjectBytes();

        String getType();

        ui1 getTypeBytes();
    }

    static {
        vpc vpcVar = new vpc();
        DEFAULT_INSTANCE = vpcVar;
        nq6.h0(vpc.class, vpcVar);
    }

    private vpc() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllViolations(Iterable<? extends c> iterable) {
        ensureViolationsIsMutable();
        e3.b(iterable, this.violations_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addViolations(c cVar) {
        cVar.getClass();
        ensureViolationsIsMutable();
        this.violations_.add(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearViolations() {
        this.violations_ = nq6.x();
    }

    private void ensureViolationsIsMutable() {
        cx7.k<c> kVar = this.violations_;
        if (kVar.isModifiable()) {
            return;
        }
        this.violations_ = nq6.P(kVar);
    }

    public static vpc getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static vpc parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (vpc) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static vpc parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (vpc) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<vpc> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeViolations(int i) {
        ensureViolationsIsMutable();
        this.violations_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setViolations(int i, c cVar) {
        cVar.getClass();
        ensureViolationsIsMutable();
        this.violations_.set(i, cVar);
    }

    @Override // defpackage.wpc
    public c getViolations(int i) {
        return this.violations_.get(i);
    }

    @Override // defpackage.wpc
    public int getViolationsCount() {
        return this.violations_.size();
    }

    @Override // defpackage.wpc
    public List<c> getViolationsList() {
        return this.violations_;
    }

    public d getViolationsOrBuilder(int i) {
        return this.violations_.get(i);
    }

    public List<? extends d> getViolationsOrBuilderList() {
        return this.violations_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new vpc();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"violations_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<vpc> cVar = PARSER;
                if (cVar == null) {
                    synchronized (vpc.class) {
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

    public static b newBuilder(vpc vpcVar) {
        return DEFAULT_INSTANCE.o(vpcVar);
    }

    public static vpc parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (vpc) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static vpc parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (vpc) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static vpc parseFrom(ui1 ui1Var) throws j18 {
        return (vpc) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addViolations(int i, c cVar) {
        cVar.getClass();
        ensureViolationsIsMutable();
        this.violations_.add(i, cVar);
    }

    public static vpc parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (vpc) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static vpc parseFrom(byte[] bArr) throws j18 {
        return (vpc) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static vpc parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (vpc) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static vpc parseFrom(InputStream inputStream) throws IOException {
        return (vpc) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static vpc parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (vpc) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static vpc parseFrom(o42 o42Var) throws IOException {
        return (vpc) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static vpc parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (vpc) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
