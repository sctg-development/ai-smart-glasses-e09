package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class kn0 extends nq6<kn0, b> implements ln0 {
    private static final kn0 DEFAULT_INSTANCE;
    public static final int FIELD_VIOLATIONS_FIELD_NUMBER = 1;
    private static volatile y0c<kn0> PARSER;
    private cx7.k<c> fieldViolations_ = nq6.x();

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

    public static final class b extends nq6.b<kn0, b> implements ln0 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllFieldViolations(Iterable<? extends c> iterable) {
            e();
            ((kn0) this.b).addAllFieldViolations(iterable);
            return this;
        }

        public b addFieldViolations(c cVar) {
            e();
            ((kn0) this.b).addFieldViolations(cVar);
            return this;
        }

        public b clearFieldViolations() {
            e();
            ((kn0) this.b).clearFieldViolations();
            return this;
        }

        @Override // defpackage.ln0
        public c getFieldViolations(int i) {
            return ((kn0) this.b).getFieldViolations(i);
        }

        @Override // defpackage.ln0
        public int getFieldViolationsCount() {
            return ((kn0) this.b).getFieldViolationsCount();
        }

        @Override // defpackage.ln0
        public List<c> getFieldViolationsList() {
            return Collections.unmodifiableList(((kn0) this.b).getFieldViolationsList());
        }

        public b removeFieldViolations(int i) {
            e();
            ((kn0) this.b).removeFieldViolations(i);
            return this;
        }

        public b setFieldViolations(int i, c cVar) {
            e();
            ((kn0) this.b).setFieldViolations(i, cVar);
            return this;
        }

        private b() {
            super(kn0.DEFAULT_INSTANCE);
        }

        public b addFieldViolations(int i, c cVar) {
            e();
            ((kn0) this.b).addFieldViolations(i, cVar);
            return this;
        }

        public b setFieldViolations(int i, c.a aVar) {
            e();
            ((kn0) this.b).setFieldViolations(i, aVar.build());
            return this;
        }

        public b addFieldViolations(c.a aVar) {
            e();
            ((kn0) this.b).addFieldViolations(aVar.build());
            return this;
        }

        public b addFieldViolations(int i, c.a aVar) {
            e();
            ((kn0) this.b).addFieldViolations(i, aVar.build());
            return this;
        }
    }

    public static final class c extends nq6<c, a> implements d {
        private static final c DEFAULT_INSTANCE;
        public static final int DESCRIPTION_FIELD_NUMBER = 2;
        public static final int FIELD_FIELD_NUMBER = 1;
        private static volatile y0c<c> PARSER;
        private String field_ = "";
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

            public a clearField() {
                e();
                ((c) this.b).clearField();
                return this;
            }

            @Override // kn0.d
            public String getDescription() {
                return ((c) this.b).getDescription();
            }

            @Override // kn0.d
            public ui1 getDescriptionBytes() {
                return ((c) this.b).getDescriptionBytes();
            }

            @Override // kn0.d
            public String getField() {
                return ((c) this.b).getField();
            }

            @Override // kn0.d
            public ui1 getFieldBytes() {
                return ((c) this.b).getFieldBytes();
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

            public a setField(String str) {
                e();
                ((c) this.b).setField(str);
                return this;
            }

            public a setFieldBytes(ui1 ui1Var) {
                e();
                ((c) this.b).setFieldBytes(ui1Var);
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
        public void clearField() {
            this.field_ = getDefaultInstance().getField();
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
        public void setField(String str) {
            str.getClass();
            this.field_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setFieldBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.field_ = ui1Var.toStringUtf8();
        }

        @Override // kn0.d
        public String getDescription() {
            return this.description_;
        }

        @Override // kn0.d
        public ui1 getDescriptionBytes() {
            return ui1.copyFromUtf8(this.description_);
        }

        @Override // kn0.d
        public String getField() {
            return this.field_;
        }

        @Override // kn0.d
        public ui1 getFieldBytes() {
            return ui1.copyFromUtf8(this.field_);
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
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001Ȉ\u0002Ȉ", new Object[]{"field_", "description_"});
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

        String getField();

        ui1 getFieldBytes();
    }

    static {
        kn0 kn0Var = new kn0();
        DEFAULT_INSTANCE = kn0Var;
        nq6.h0(kn0.class, kn0Var);
    }

    private kn0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllFieldViolations(Iterable<? extends c> iterable) {
        ensureFieldViolationsIsMutable();
        e3.b(iterable, this.fieldViolations_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFieldViolations(c cVar) {
        cVar.getClass();
        ensureFieldViolationsIsMutable();
        this.fieldViolations_.add(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFieldViolations() {
        this.fieldViolations_ = nq6.x();
    }

    private void ensureFieldViolationsIsMutable() {
        cx7.k<c> kVar = this.fieldViolations_;
        if (kVar.isModifiable()) {
            return;
        }
        this.fieldViolations_ = nq6.P(kVar);
    }

    public static kn0 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static kn0 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (kn0) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static kn0 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (kn0) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<kn0> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeFieldViolations(int i) {
        ensureFieldViolationsIsMutable();
        this.fieldViolations_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFieldViolations(int i, c cVar) {
        cVar.getClass();
        ensureFieldViolationsIsMutable();
        this.fieldViolations_.set(i, cVar);
    }

    @Override // defpackage.ln0
    public c getFieldViolations(int i) {
        return this.fieldViolations_.get(i);
    }

    @Override // defpackage.ln0
    public int getFieldViolationsCount() {
        return this.fieldViolations_.size();
    }

    @Override // defpackage.ln0
    public List<c> getFieldViolationsList() {
        return this.fieldViolations_;
    }

    public d getFieldViolationsOrBuilder(int i) {
        return this.fieldViolations_.get(i);
    }

    public List<? extends d> getFieldViolationsOrBuilderList() {
        return this.fieldViolations_;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new kn0();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"fieldViolations_", c.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<kn0> cVar = PARSER;
                if (cVar == null) {
                    synchronized (kn0.class) {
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

    public static b newBuilder(kn0 kn0Var) {
        return DEFAULT_INSTANCE.o(kn0Var);
    }

    public static kn0 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (kn0) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static kn0 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (kn0) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static kn0 parseFrom(ui1 ui1Var) throws j18 {
        return (kn0) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFieldViolations(int i, c cVar) {
        cVar.getClass();
        ensureFieldViolationsIsMutable();
        this.fieldViolations_.add(i, cVar);
    }

    public static kn0 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (kn0) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static kn0 parseFrom(byte[] bArr) throws j18 {
        return (kn0) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static kn0 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (kn0) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static kn0 parseFrom(InputStream inputStream) throws IOException {
        return (kn0) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static kn0 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (kn0) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static kn0 parseFrom(o42 o42Var) throws IOException {
        return (kn0) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static kn0 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (kn0) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
