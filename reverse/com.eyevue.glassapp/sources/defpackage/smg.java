package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class smg extends nq6<smg, b> implements tmg {
    private static final smg DEFAULT_INSTANCE;
    private static volatile y0c<smg> PARSER = null;
    public static final int READ_ONLY_FIELD_NUMBER = 2;
    public static final int READ_WRITE_FIELD_NUMBER = 3;
    private int modeCase_ = 0;
    private Object mode_;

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

    public static final class b extends nq6.b<smg, b> implements tmg {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearMode() {
            e();
            ((smg) this.b).clearMode();
            return this;
        }

        public b clearReadOnly() {
            e();
            ((smg) this.b).clearReadOnly();
            return this;
        }

        public b clearReadWrite() {
            e();
            ((smg) this.b).clearReadWrite();
            return this;
        }

        @Override // defpackage.tmg
        public c getModeCase() {
            return ((smg) this.b).getModeCase();
        }

        @Override // defpackage.tmg
        public d getReadOnly() {
            return ((smg) this.b).getReadOnly();
        }

        @Override // defpackage.tmg
        public f getReadWrite() {
            return ((smg) this.b).getReadWrite();
        }

        @Override // defpackage.tmg
        public boolean hasReadOnly() {
            return ((smg) this.b).hasReadOnly();
        }

        @Override // defpackage.tmg
        public boolean hasReadWrite() {
            return ((smg) this.b).hasReadWrite();
        }

        public b mergeReadOnly(d dVar) {
            e();
            ((smg) this.b).mergeReadOnly(dVar);
            return this;
        }

        public b mergeReadWrite(f fVar) {
            e();
            ((smg) this.b).mergeReadWrite(fVar);
            return this;
        }

        public b setReadOnly(d dVar) {
            e();
            ((smg) this.b).setReadOnly(dVar);
            return this;
        }

        public b setReadWrite(f fVar) {
            e();
            ((smg) this.b).setReadWrite(fVar);
            return this;
        }

        private b() {
            super(smg.DEFAULT_INSTANCE);
        }

        public b setReadOnly(d.a aVar) {
            e();
            ((smg) this.b).setReadOnly(aVar.build());
            return this;
        }

        public b setReadWrite(f.a aVar) {
            e();
            ((smg) this.b).setReadWrite(aVar.build());
            return this;
        }
    }

    public enum c {
        READ_ONLY(2),
        READ_WRITE(3),
        MODE_NOT_SET(0);

        public final int a;

        c(int i) {
            this.a = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return MODE_NOT_SET;
            }
            if (i == 2) {
                return READ_ONLY;
            }
            if (i != 3) {
                return null;
            }
            return READ_WRITE;
        }

        public int getNumber() {
            return this.a;
        }

        @Deprecated
        public static c valueOf(int i) {
            return forNumber(i);
        }
    }

    public static final class d extends nq6<d, a> implements e {
        private static final d DEFAULT_INSTANCE;
        private static volatile y0c<d> PARSER = null;
        public static final int READ_TIME_FIELD_NUMBER = 2;
        private int consistencySelectorCase_ = 0;
        private Object consistencySelector_;

        public static final class a extends nq6.b<d, a> implements e {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearConsistencySelector() {
                e();
                ((d) this.b).clearConsistencySelector();
                return this;
            }

            public a clearReadTime() {
                e();
                ((d) this.b).clearReadTime();
                return this;
            }

            @Override // smg.e
            public b getConsistencySelectorCase() {
                return ((d) this.b).getConsistencySelectorCase();
            }

            @Override // smg.e
            public scg getReadTime() {
                return ((d) this.b).getReadTime();
            }

            @Override // smg.e
            public boolean hasReadTime() {
                return ((d) this.b).hasReadTime();
            }

            public a mergeReadTime(scg scgVar) {
                e();
                ((d) this.b).mergeReadTime(scgVar);
                return this;
            }

            public a setReadTime(scg scgVar) {
                e();
                ((d) this.b).setReadTime(scgVar);
                return this;
            }

            private a() {
                super(d.DEFAULT_INSTANCE);
            }

            public a setReadTime(scg.b bVar) {
                e();
                ((d) this.b).setReadTime(bVar.build());
                return this;
            }
        }

        public enum b {
            READ_TIME(2),
            CONSISTENCYSELECTOR_NOT_SET(0);

            public final int a;

            b(int i) {
                this.a = i;
            }

            public static b forNumber(int i) {
                if (i == 0) {
                    return CONSISTENCYSELECTOR_NOT_SET;
                }
                if (i != 2) {
                    return null;
                }
                return READ_TIME;
            }

            public int getNumber() {
                return this.a;
            }

            @Deprecated
            public static b valueOf(int i) {
                return forNumber(i);
            }
        }

        static {
            d dVar = new d();
            DEFAULT_INSTANCE = dVar;
            nq6.h0(d.class, dVar);
        }

        private d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearConsistencySelector() {
            this.consistencySelectorCase_ = 0;
            this.consistencySelector_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearReadTime() {
            if (this.consistencySelectorCase_ == 2) {
                this.consistencySelectorCase_ = 0;
                this.consistencySelector_ = null;
            }
        }

        public static d getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeReadTime(scg scgVar) {
            scgVar.getClass();
            if (this.consistencySelectorCase_ != 2 || this.consistencySelector_ == scg.getDefaultInstance()) {
                this.consistencySelector_ = scgVar;
            } else {
                this.consistencySelector_ = scg.newBuilder((scg) this.consistencySelector_).mergeFrom(scgVar).buildPartial();
            }
            this.consistencySelectorCase_ = 2;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static d parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (d) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static d parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (d) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<d> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setReadTime(scg scgVar) {
            scgVar.getClass();
            this.consistencySelector_ = scgVar;
            this.consistencySelectorCase_ = 2;
        }

        @Override // smg.e
        public b getConsistencySelectorCase() {
            return b.forNumber(this.consistencySelectorCase_);
        }

        @Override // smg.e
        public scg getReadTime() {
            return this.consistencySelectorCase_ == 2 ? (scg) this.consistencySelector_ : scg.getDefaultInstance();
        }

        @Override // smg.e
        public boolean hasReadTime() {
            return this.consistencySelectorCase_ == 2;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new d();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0001\u0000\u0002\u0002\u0001\u0000\u0000\u0000\u0002<\u0000", new Object[]{"consistencySelector_", "consistencySelectorCase_", scg.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<d> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (d.class) {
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

        public static a newBuilder(d dVar) {
            return DEFAULT_INSTANCE.o(dVar);
        }

        public static d parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (d) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static d parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (d) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static d parseFrom(ui1 ui1Var) throws j18 {
            return (d) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        public static d parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (d) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static d parseFrom(byte[] bArr) throws j18 {
            return (d) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static d parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (d) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static d parseFrom(InputStream inputStream) throws IOException {
            return (d) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static d parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (d) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static d parseFrom(o42 o42Var) throws IOException {
            return (d) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static d parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (d) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface e extends nca {
        d.b getConsistencySelectorCase();

        scg getReadTime();

        boolean hasReadTime();
    }

    public static final class f extends nq6<f, a> implements g {
        private static final f DEFAULT_INSTANCE;
        private static volatile y0c<f> PARSER = null;
        public static final int RETRY_TRANSACTION_FIELD_NUMBER = 1;
        private ui1 retryTransaction_ = ui1.e;

        public static final class a extends nq6.b<f, a> implements g {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearRetryTransaction() {
                e();
                ((f) this.b).clearRetryTransaction();
                return this;
            }

            @Override // smg.g
            public ui1 getRetryTransaction() {
                return ((f) this.b).getRetryTransaction();
            }

            public a setRetryTransaction(ui1 ui1Var) {
                e();
                ((f) this.b).setRetryTransaction(ui1Var);
                return this;
            }

            private a() {
                super(f.DEFAULT_INSTANCE);
            }
        }

        static {
            f fVar = new f();
            DEFAULT_INSTANCE = fVar;
            nq6.h0(f.class, fVar);
        }

        private f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearRetryTransaction() {
            this.retryTransaction_ = getDefaultInstance().getRetryTransaction();
        }

        public static f getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static f parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (f) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static f parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (f) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<f> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setRetryTransaction(ui1 ui1Var) {
            ui1Var.getClass();
            this.retryTransaction_ = ui1Var;
        }

        @Override // smg.g
        public ui1 getRetryTransaction() {
            return this.retryTransaction_;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new f();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\n", new Object[]{"retryTransaction_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<f> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (f.class) {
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

        public static a newBuilder(f fVar) {
            return DEFAULT_INSTANCE.o(fVar);
        }

        public static f parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (f) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static f parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (f) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static f parseFrom(ui1 ui1Var) throws j18 {
            return (f) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        public static f parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (f) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static f parseFrom(byte[] bArr) throws j18 {
            return (f) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static f parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (f) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static f parseFrom(InputStream inputStream) throws IOException {
            return (f) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static f parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (f) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static f parseFrom(o42 o42Var) throws IOException {
            return (f) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static f parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (f) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface g extends nca {
        ui1 getRetryTransaction();
    }

    static {
        smg smgVar = new smg();
        DEFAULT_INSTANCE = smgVar;
        nq6.h0(smg.class, smgVar);
    }

    private smg() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMode() {
        this.modeCase_ = 0;
        this.mode_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReadOnly() {
        if (this.modeCase_ == 2) {
            this.modeCase_ = 0;
            this.mode_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearReadWrite() {
        if (this.modeCase_ == 3) {
            this.modeCase_ = 0;
            this.mode_ = null;
        }
    }

    public static smg getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeReadOnly(d dVar) {
        dVar.getClass();
        if (this.modeCase_ != 2 || this.mode_ == d.getDefaultInstance()) {
            this.mode_ = dVar;
        } else {
            this.mode_ = d.newBuilder((d) this.mode_).mergeFrom(dVar).buildPartial();
        }
        this.modeCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeReadWrite(f fVar) {
        fVar.getClass();
        if (this.modeCase_ != 3 || this.mode_ == f.getDefaultInstance()) {
            this.mode_ = fVar;
        } else {
            this.mode_ = f.newBuilder((f) this.mode_).mergeFrom(fVar).buildPartial();
        }
        this.modeCase_ = 3;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static smg parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (smg) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static smg parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (smg) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<smg> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReadOnly(d dVar) {
        dVar.getClass();
        this.mode_ = dVar;
        this.modeCase_ = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setReadWrite(f fVar) {
        fVar.getClass();
        this.mode_ = fVar;
        this.modeCase_ = 3;
    }

    @Override // defpackage.tmg
    public c getModeCase() {
        return c.forNumber(this.modeCase_);
    }

    @Override // defpackage.tmg
    public d getReadOnly() {
        return this.modeCase_ == 2 ? (d) this.mode_ : d.getDefaultInstance();
    }

    @Override // defpackage.tmg
    public f getReadWrite() {
        return this.modeCase_ == 3 ? (f) this.mode_ : f.getDefaultInstance();
    }

    @Override // defpackage.tmg
    public boolean hasReadOnly() {
        return this.modeCase_ == 2;
    }

    @Override // defpackage.tmg
    public boolean hasReadWrite() {
        return this.modeCase_ == 3;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new smg();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"mode_", "modeCase_", d.class, f.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<smg> cVar = PARSER;
                if (cVar == null) {
                    synchronized (smg.class) {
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

    public static b newBuilder(smg smgVar) {
        return DEFAULT_INSTANCE.o(smgVar);
    }

    public static smg parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (smg) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static smg parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (smg) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static smg parseFrom(ui1 ui1Var) throws j18 {
        return (smg) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static smg parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (smg) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static smg parseFrom(byte[] bArr) throws j18 {
        return (smg) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static smg parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (smg) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static smg parseFrom(InputStream inputStream) throws IOException {
        return (smg) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static smg parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (smg) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static smg parseFrom(o42 o42Var) throws IOException {
        return (smg) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static smg parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (smg) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
