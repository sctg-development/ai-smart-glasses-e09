package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class lnf extends nq6<lnf, d> implements mnf {
    public static final int AGGREGATIONS_FIELD_NUMBER = 3;
    private static final lnf DEFAULT_INSTANCE;
    private static volatile y0c<lnf> PARSER = null;
    public static final int STRUCTURED_QUERY_FIELD_NUMBER = 1;
    private Object queryType_;
    private int queryTypeCase_ = 0;
    private cx7.k<b> aggregations_ = nq6.x();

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

    public static final class b extends nq6<b, c> implements c {
        public static final int ALIAS_FIELD_NUMBER = 7;
        public static final int AVG_FIELD_NUMBER = 3;
        public static final int COUNT_FIELD_NUMBER = 1;
        private static final b DEFAULT_INSTANCE;
        private static volatile y0c<b> PARSER = null;
        public static final int SUM_FIELD_NUMBER = 2;
        private Object operator_;
        private int operatorCase_ = 0;
        private String alias_ = "";

        public static final class a extends nq6<a, C0509a> implements InterfaceC0510b {
            private static final a DEFAULT_INSTANCE;
            public static final int FIELD_FIELD_NUMBER = 1;
            private static volatile y0c<a> PARSER;
            private int bitField0_;
            private nnf.j field_;

            /* JADX INFO: renamed from: lnf$b$a$a, reason: collision with other inner class name */
            public static final class C0509a extends nq6.b<a, C0509a> implements InterfaceC0510b {
                public /* synthetic */ C0509a(a aVar) {
                    this();
                }

                public C0509a clearField() {
                    e();
                    ((a) this.b).clearField();
                    return this;
                }

                @Override // lnf.b.InterfaceC0510b
                public nnf.j getField() {
                    return ((a) this.b).getField();
                }

                @Override // lnf.b.InterfaceC0510b
                public boolean hasField() {
                    return ((a) this.b).hasField();
                }

                public C0509a mergeField(nnf.j jVar) {
                    e();
                    ((a) this.b).mergeField(jVar);
                    return this;
                }

                public C0509a setField(nnf.j jVar) {
                    e();
                    ((a) this.b).setField(jVar);
                    return this;
                }

                private C0509a() {
                    super(a.DEFAULT_INSTANCE);
                }

                public C0509a setField(nnf.j.a aVar) {
                    e();
                    ((a) this.b).setField(aVar.build());
                    return this;
                }
            }

            static {
                a aVar = new a();
                DEFAULT_INSTANCE = aVar;
                nq6.h0(a.class, aVar);
            }

            private a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearField() {
                this.field_ = null;
                this.bitField0_ &= -2;
            }

            public static a getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeField(nnf.j jVar) {
                jVar.getClass();
                nnf.j jVar2 = this.field_;
                if (jVar2 == null || jVar2 == nnf.j.getDefaultInstance()) {
                    this.field_ = jVar;
                } else {
                    this.field_ = nnf.j.newBuilder(this.field_).mergeFrom(jVar).buildPartial();
                }
                this.bitField0_ |= 1;
            }

            public static C0509a newBuilder() {
                return DEFAULT_INSTANCE.n();
            }

            public static a parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (a) nq6.S(DEFAULT_INSTANCE, inputStream);
            }

            public static a parseFrom(ByteBuffer byteBuffer) throws j18 {
                return (a) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
            }

            public static y0c<a> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setField(nnf.j jVar) {
                jVar.getClass();
                this.field_ = jVar;
                this.bitField0_ |= 1;
            }

            @Override // lnf.b.InterfaceC0510b
            public nnf.j getField() {
                nnf.j jVar = this.field_;
                return jVar == null ? nnf.j.getDefaultInstance() : jVar;
            }

            @Override // lnf.b.InterfaceC0510b
            public boolean hasField() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // defpackage.nq6
            public final Object r(nq6.i iVar, Object obj, Object obj2) {
                a aVar = null;
                switch (a.a[iVar.ordinal()]) {
                    case 1:
                        return new a();
                    case 2:
                        return new C0509a(aVar);
                    case 3:
                        return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "field_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        y0c<a> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (a.class) {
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

            public static C0509a newBuilder(a aVar) {
                return DEFAULT_INSTANCE.o(aVar);
            }

            public static a parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (a) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static a parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
                return (a) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
            }

            public static a parseFrom(ui1 ui1Var) throws j18 {
                return (a) nq6.U(DEFAULT_INSTANCE, ui1Var);
            }

            public static a parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
                return (a) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
            }

            public static a parseFrom(byte[] bArr) throws j18 {
                return (a) nq6.c0(DEFAULT_INSTANCE, bArr);
            }

            public static a parseFrom(byte[] bArr, r75 r75Var) throws j18 {
                return (a) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
            }

            public static a parseFrom(InputStream inputStream) throws IOException {
                return (a) nq6.Y(DEFAULT_INSTANCE, inputStream);
            }

            public static a parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (a) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static a parseFrom(o42 o42Var) throws IOException {
                return (a) nq6.W(DEFAULT_INSTANCE, o42Var);
            }

            public static a parseFrom(o42 o42Var, r75 r75Var) throws IOException {
                return (a) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
            }
        }

        /* JADX INFO: renamed from: lnf$b$b, reason: collision with other inner class name */
        public interface InterfaceC0510b extends nca {
            nnf.j getField();

            boolean hasField();
        }

        public static final class c extends nq6.b<b, c> implements c {
            public /* synthetic */ c(a aVar) {
                this();
            }

            public c clearAlias() {
                e();
                ((b) this.b).clearAlias();
                return this;
            }

            public c clearAvg() {
                e();
                ((b) this.b).clearAvg();
                return this;
            }

            public c clearCount() {
                e();
                ((b) this.b).clearCount();
                return this;
            }

            public c clearOperator() {
                e();
                ((b) this.b).clearOperator();
                return this;
            }

            public c clearSum() {
                e();
                ((b) this.b).clearSum();
                return this;
            }

            @Override // lnf.c
            public String getAlias() {
                return ((b) this.b).getAlias();
            }

            @Override // lnf.c
            public ui1 getAliasBytes() {
                return ((b) this.b).getAliasBytes();
            }

            @Override // lnf.c
            public a getAvg() {
                return ((b) this.b).getAvg();
            }

            @Override // lnf.c
            public d getCount() {
                return ((b) this.b).getCount();
            }

            @Override // lnf.c
            public f getOperatorCase() {
                return ((b) this.b).getOperatorCase();
            }

            @Override // lnf.c
            public g getSum() {
                return ((b) this.b).getSum();
            }

            @Override // lnf.c
            public boolean hasAvg() {
                return ((b) this.b).hasAvg();
            }

            @Override // lnf.c
            public boolean hasCount() {
                return ((b) this.b).hasCount();
            }

            @Override // lnf.c
            public boolean hasSum() {
                return ((b) this.b).hasSum();
            }

            public c mergeAvg(a aVar) {
                e();
                ((b) this.b).mergeAvg(aVar);
                return this;
            }

            public c mergeCount(d dVar) {
                e();
                ((b) this.b).mergeCount(dVar);
                return this;
            }

            public c mergeSum(g gVar) {
                e();
                ((b) this.b).mergeSum(gVar);
                return this;
            }

            public c setAlias(String str) {
                e();
                ((b) this.b).setAlias(str);
                return this;
            }

            public c setAliasBytes(ui1 ui1Var) {
                e();
                ((b) this.b).setAliasBytes(ui1Var);
                return this;
            }

            public c setAvg(a aVar) {
                e();
                ((b) this.b).setAvg(aVar);
                return this;
            }

            public c setCount(d dVar) {
                e();
                ((b) this.b).setCount(dVar);
                return this;
            }

            public c setSum(g gVar) {
                e();
                ((b) this.b).setSum(gVar);
                return this;
            }

            private c() {
                super(b.DEFAULT_INSTANCE);
            }

            public c setAvg(a.C0509a c0509a) {
                e();
                ((b) this.b).setAvg(c0509a.build());
                return this;
            }

            public c setCount(d.a aVar) {
                e();
                ((b) this.b).setCount(aVar.build());
                return this;
            }

            public c setSum(g.a aVar) {
                e();
                ((b) this.b).setSum(aVar.build());
                return this;
            }
        }

        public static final class d extends nq6<d, a> implements e {
            private static final d DEFAULT_INSTANCE;
            private static volatile y0c<d> PARSER = null;
            public static final int UP_TO_FIELD_NUMBER = 1;
            private int bitField0_;
            private et7 upTo_;

            public static final class a extends nq6.b<d, a> implements e {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearUpTo() {
                    e();
                    ((d) this.b).clearUpTo();
                    return this;
                }

                @Override // lnf.b.e
                public et7 getUpTo() {
                    return ((d) this.b).getUpTo();
                }

                @Override // lnf.b.e
                public boolean hasUpTo() {
                    return ((d) this.b).hasUpTo();
                }

                public a mergeUpTo(et7 et7Var) {
                    e();
                    ((d) this.b).mergeUpTo(et7Var);
                    return this;
                }

                public a setUpTo(et7 et7Var) {
                    e();
                    ((d) this.b).setUpTo(et7Var);
                    return this;
                }

                private a() {
                    super(d.DEFAULT_INSTANCE);
                }

                public a setUpTo(et7.b bVar) {
                    e();
                    ((d) this.b).setUpTo(bVar.build());
                    return this;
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
            public void clearUpTo() {
                this.upTo_ = null;
                this.bitField0_ &= -2;
            }

            public static d getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeUpTo(et7 et7Var) {
                et7Var.getClass();
                et7 et7Var2 = this.upTo_;
                if (et7Var2 == null || et7Var2 == et7.getDefaultInstance()) {
                    this.upTo_ = et7Var;
                } else {
                    this.upTo_ = et7.newBuilder(this.upTo_).mergeFrom(et7Var).buildPartial();
                }
                this.bitField0_ |= 1;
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
            public void setUpTo(et7 et7Var) {
                et7Var.getClass();
                this.upTo_ = et7Var;
                this.bitField0_ |= 1;
            }

            @Override // lnf.b.e
            public et7 getUpTo() {
                et7 et7Var = this.upTo_;
                return et7Var == null ? et7.getDefaultInstance() : et7Var;
            }

            @Override // lnf.b.e
            public boolean hasUpTo() {
                return (this.bitField0_ & 1) != 0;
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
                        return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "upTo_"});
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
            et7 getUpTo();

            boolean hasUpTo();
        }

        public enum f {
            COUNT(1),
            SUM(2),
            AVG(3),
            OPERATOR_NOT_SET(0);

            public final int a;

            f(int i) {
                this.a = i;
            }

            public static f forNumber(int i) {
                if (i == 0) {
                    return OPERATOR_NOT_SET;
                }
                if (i == 1) {
                    return COUNT;
                }
                if (i == 2) {
                    return SUM;
                }
                if (i != 3) {
                    return null;
                }
                return AVG;
            }

            public int getNumber() {
                return this.a;
            }

            @Deprecated
            public static f valueOf(int i) {
                return forNumber(i);
            }
        }

        public static final class g extends nq6<g, a> implements h {
            private static final g DEFAULT_INSTANCE;
            public static final int FIELD_FIELD_NUMBER = 1;
            private static volatile y0c<g> PARSER;
            private int bitField0_;
            private nnf.j field_;

            public static final class a extends nq6.b<g, a> implements h {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearField() {
                    e();
                    ((g) this.b).clearField();
                    return this;
                }

                @Override // lnf.b.h
                public nnf.j getField() {
                    return ((g) this.b).getField();
                }

                @Override // lnf.b.h
                public boolean hasField() {
                    return ((g) this.b).hasField();
                }

                public a mergeField(nnf.j jVar) {
                    e();
                    ((g) this.b).mergeField(jVar);
                    return this;
                }

                public a setField(nnf.j jVar) {
                    e();
                    ((g) this.b).setField(jVar);
                    return this;
                }

                private a() {
                    super(g.DEFAULT_INSTANCE);
                }

                public a setField(nnf.j.a aVar) {
                    e();
                    ((g) this.b).setField(aVar.build());
                    return this;
                }
            }

            static {
                g gVar = new g();
                DEFAULT_INSTANCE = gVar;
                nq6.h0(g.class, gVar);
            }

            private g() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearField() {
                this.field_ = null;
                this.bitField0_ &= -2;
            }

            public static g getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void mergeField(nnf.j jVar) {
                jVar.getClass();
                nnf.j jVar2 = this.field_;
                if (jVar2 == null || jVar2 == nnf.j.getDefaultInstance()) {
                    this.field_ = jVar;
                } else {
                    this.field_ = nnf.j.newBuilder(this.field_).mergeFrom(jVar).buildPartial();
                }
                this.bitField0_ |= 1;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.n();
            }

            public static g parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (g) nq6.S(DEFAULT_INSTANCE, inputStream);
            }

            public static g parseFrom(ByteBuffer byteBuffer) throws j18 {
                return (g) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
            }

            public static y0c<g> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setField(nnf.j jVar) {
                jVar.getClass();
                this.field_ = jVar;
                this.bitField0_ |= 1;
            }

            @Override // lnf.b.h
            public nnf.j getField() {
                nnf.j jVar = this.field_;
                return jVar == null ? nnf.j.getDefaultInstance() : jVar;
            }

            @Override // lnf.b.h
            public boolean hasField() {
                return (this.bitField0_ & 1) != 0;
            }

            @Override // defpackage.nq6
            public final Object r(nq6.i iVar, Object obj, Object obj2) {
                a aVar = null;
                switch (a.a[iVar.ordinal()]) {
                    case 1:
                        return new g();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဉ\u0000", new Object[]{"bitField0_", "field_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        y0c<g> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (g.class) {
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

            public static a newBuilder(g gVar) {
                return DEFAULT_INSTANCE.o(gVar);
            }

            public static g parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (g) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static g parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
                return (g) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
            }

            public static g parseFrom(ui1 ui1Var) throws j18 {
                return (g) nq6.U(DEFAULT_INSTANCE, ui1Var);
            }

            public static g parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
                return (g) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
            }

            public static g parseFrom(byte[] bArr) throws j18 {
                return (g) nq6.c0(DEFAULT_INSTANCE, bArr);
            }

            public static g parseFrom(byte[] bArr, r75 r75Var) throws j18 {
                return (g) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
            }

            public static g parseFrom(InputStream inputStream) throws IOException {
                return (g) nq6.Y(DEFAULT_INSTANCE, inputStream);
            }

            public static g parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (g) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static g parseFrom(o42 o42Var) throws IOException {
                return (g) nq6.W(DEFAULT_INSTANCE, o42Var);
            }

            public static g parseFrom(o42 o42Var, r75 r75Var) throws IOException {
                return (g) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
            }
        }

        public interface h extends nca {
            nnf.j getField();

            boolean hasField();
        }

        static {
            b bVar = new b();
            DEFAULT_INSTANCE = bVar;
            nq6.h0(b.class, bVar);
        }

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAlias() {
            this.alias_ = getDefaultInstance().getAlias();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAvg() {
            if (this.operatorCase_ == 3) {
                this.operatorCase_ = 0;
                this.operator_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearCount() {
            if (this.operatorCase_ == 1) {
                this.operatorCase_ = 0;
                this.operator_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOperator() {
            this.operatorCase_ = 0;
            this.operator_ = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSum() {
            if (this.operatorCase_ == 2) {
                this.operatorCase_ = 0;
                this.operator_ = null;
            }
        }

        public static b getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeAvg(a aVar) {
            aVar.getClass();
            if (this.operatorCase_ != 3 || this.operator_ == a.getDefaultInstance()) {
                this.operator_ = aVar;
            } else {
                this.operator_ = a.newBuilder((a) this.operator_).mergeFrom(aVar).buildPartial();
            }
            this.operatorCase_ = 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeCount(d dVar) {
            dVar.getClass();
            if (this.operatorCase_ != 1 || this.operator_ == d.getDefaultInstance()) {
                this.operator_ = dVar;
            } else {
                this.operator_ = d.newBuilder((d) this.operator_).mergeFrom(dVar).buildPartial();
            }
            this.operatorCase_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSum(g gVar) {
            gVar.getClass();
            if (this.operatorCase_ != 2 || this.operator_ == g.getDefaultInstance()) {
                this.operator_ = gVar;
            } else {
                this.operator_ = g.newBuilder((g) this.operator_).mergeFrom(gVar).buildPartial();
            }
            this.operatorCase_ = 2;
        }

        public static c newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static b parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (b) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static b parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (b) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<b> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAlias(String str) {
            str.getClass();
            this.alias_ = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAliasBytes(ui1 ui1Var) {
            e3.c(ui1Var);
            this.alias_ = ui1Var.toStringUtf8();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAvg(a aVar) {
            aVar.getClass();
            this.operator_ = aVar;
            this.operatorCase_ = 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setCount(d dVar) {
            dVar.getClass();
            this.operator_ = dVar;
            this.operatorCase_ = 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setSum(g gVar) {
            gVar.getClass();
            this.operator_ = gVar;
            this.operatorCase_ = 2;
        }

        @Override // lnf.c
        public String getAlias() {
            return this.alias_;
        }

        @Override // lnf.c
        public ui1 getAliasBytes() {
            return ui1.copyFromUtf8(this.alias_);
        }

        @Override // lnf.c
        public a getAvg() {
            return this.operatorCase_ == 3 ? (a) this.operator_ : a.getDefaultInstance();
        }

        @Override // lnf.c
        public d getCount() {
            return this.operatorCase_ == 1 ? (d) this.operator_ : d.getDefaultInstance();
        }

        @Override // lnf.c
        public f getOperatorCase() {
            return f.forNumber(this.operatorCase_);
        }

        @Override // lnf.c
        public g getSum() {
            return this.operatorCase_ == 2 ? (g) this.operator_ : g.getDefaultInstance();
        }

        @Override // lnf.c
        public boolean hasAvg() {
            return this.operatorCase_ == 3;
        }

        @Override // lnf.c
        public boolean hasCount() {
            return this.operatorCase_ == 1;
        }

        @Override // lnf.c
        public boolean hasSum() {
            return this.operatorCase_ == 2;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new b();
                case 2:
                    return new c(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0007\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0007Ȉ", new Object[]{"operator_", "operatorCase_", d.class, g.class, a.class, "alias_"});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<b> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (b.class) {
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

        public static c newBuilder(b bVar) {
            return DEFAULT_INSTANCE.o(bVar);
        }

        public static b parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (b) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static b parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (b) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static b parseFrom(ui1 ui1Var) throws j18 {
            return (b) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        public static b parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (b) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static b parseFrom(byte[] bArr) throws j18 {
            return (b) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static b parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (b) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static b parseFrom(InputStream inputStream) throws IOException {
            return (b) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static b parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (b) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static b parseFrom(o42 o42Var) throws IOException {
            return (b) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static b parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (b) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface c extends nca {
        String getAlias();

        ui1 getAliasBytes();

        b.a getAvg();

        b.d getCount();

        b.f getOperatorCase();

        b.g getSum();

        boolean hasAvg();

        boolean hasCount();

        boolean hasSum();
    }

    public static final class d extends nq6.b<lnf, d> implements mnf {
        public /* synthetic */ d(a aVar) {
            this();
        }

        public d addAggregations(b bVar) {
            e();
            ((lnf) this.b).addAggregations(bVar);
            return this;
        }

        public d addAllAggregations(Iterable<? extends b> iterable) {
            e();
            ((lnf) this.b).addAllAggregations(iterable);
            return this;
        }

        public d clearAggregations() {
            e();
            ((lnf) this.b).clearAggregations();
            return this;
        }

        public d clearQueryType() {
            e();
            ((lnf) this.b).clearQueryType();
            return this;
        }

        public d clearStructuredQuery() {
            e();
            ((lnf) this.b).clearStructuredQuery();
            return this;
        }

        @Override // defpackage.mnf
        public b getAggregations(int i) {
            return ((lnf) this.b).getAggregations(i);
        }

        @Override // defpackage.mnf
        public int getAggregationsCount() {
            return ((lnf) this.b).getAggregationsCount();
        }

        @Override // defpackage.mnf
        public List<b> getAggregationsList() {
            return Collections.unmodifiableList(((lnf) this.b).getAggregationsList());
        }

        @Override // defpackage.mnf
        public e getQueryTypeCase() {
            return ((lnf) this.b).getQueryTypeCase();
        }

        @Override // defpackage.mnf
        public nnf getStructuredQuery() {
            return ((lnf) this.b).getStructuredQuery();
        }

        @Override // defpackage.mnf
        public boolean hasStructuredQuery() {
            return ((lnf) this.b).hasStructuredQuery();
        }

        public d mergeStructuredQuery(nnf nnfVar) {
            e();
            ((lnf) this.b).mergeStructuredQuery(nnfVar);
            return this;
        }

        public d removeAggregations(int i) {
            e();
            ((lnf) this.b).removeAggregations(i);
            return this;
        }

        public d setAggregations(int i, b bVar) {
            e();
            ((lnf) this.b).setAggregations(i, bVar);
            return this;
        }

        public d setStructuredQuery(nnf nnfVar) {
            e();
            ((lnf) this.b).setStructuredQuery(nnfVar);
            return this;
        }

        private d() {
            super(lnf.DEFAULT_INSTANCE);
        }

        public d addAggregations(int i, b bVar) {
            e();
            ((lnf) this.b).addAggregations(i, bVar);
            return this;
        }

        public d setAggregations(int i, b.c cVar) {
            e();
            ((lnf) this.b).setAggregations(i, cVar.build());
            return this;
        }

        public d setStructuredQuery(nnf.b bVar) {
            e();
            ((lnf) this.b).setStructuredQuery(bVar.build());
            return this;
        }

        public d addAggregations(b.c cVar) {
            e();
            ((lnf) this.b).addAggregations(cVar.build());
            return this;
        }

        public d addAggregations(int i, b.c cVar) {
            e();
            ((lnf) this.b).addAggregations(i, cVar.build());
            return this;
        }
    }

    public enum e {
        STRUCTURED_QUERY(1),
        QUERYTYPE_NOT_SET(0);

        public final int a;

        e(int i) {
            this.a = i;
        }

        public static e forNumber(int i) {
            if (i == 0) {
                return QUERYTYPE_NOT_SET;
            }
            if (i != 1) {
                return null;
            }
            return STRUCTURED_QUERY;
        }

        public int getNumber() {
            return this.a;
        }

        @Deprecated
        public static e valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        lnf lnfVar = new lnf();
        DEFAULT_INSTANCE = lnfVar;
        nq6.h0(lnf.class, lnfVar);
    }

    private lnf() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAggregations(b bVar) {
        bVar.getClass();
        ensureAggregationsIsMutable();
        this.aggregations_.add(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllAggregations(Iterable<? extends b> iterable) {
        ensureAggregationsIsMutable();
        e3.b(iterable, this.aggregations_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAggregations() {
        this.aggregations_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearQueryType() {
        this.queryTypeCase_ = 0;
        this.queryType_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearStructuredQuery() {
        if (this.queryTypeCase_ == 1) {
            this.queryTypeCase_ = 0;
            this.queryType_ = null;
        }
    }

    private void ensureAggregationsIsMutable() {
        cx7.k<b> kVar = this.aggregations_;
        if (kVar.isModifiable()) {
            return;
        }
        this.aggregations_ = nq6.P(kVar);
    }

    public static lnf getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeStructuredQuery(nnf nnfVar) {
        nnfVar.getClass();
        if (this.queryTypeCase_ != 1 || this.queryType_ == nnf.getDefaultInstance()) {
            this.queryType_ = nnfVar;
        } else {
            this.queryType_ = nnf.newBuilder((nnf) this.queryType_).mergeFrom(nnfVar).buildPartial();
        }
        this.queryTypeCase_ = 1;
    }

    public static d newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static lnf parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (lnf) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static lnf parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (lnf) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<lnf> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeAggregations(int i) {
        ensureAggregationsIsMutable();
        this.aggregations_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAggregations(int i, b bVar) {
        bVar.getClass();
        ensureAggregationsIsMutable();
        this.aggregations_.set(i, bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStructuredQuery(nnf nnfVar) {
        nnfVar.getClass();
        this.queryType_ = nnfVar;
        this.queryTypeCase_ = 1;
    }

    @Override // defpackage.mnf
    public b getAggregations(int i) {
        return this.aggregations_.get(i);
    }

    @Override // defpackage.mnf
    public int getAggregationsCount() {
        return this.aggregations_.size();
    }

    @Override // defpackage.mnf
    public List<b> getAggregationsList() {
        return this.aggregations_;
    }

    public c getAggregationsOrBuilder(int i) {
        return this.aggregations_.get(i);
    }

    public List<? extends c> getAggregationsOrBuilderList() {
        return this.aggregations_;
    }

    @Override // defpackage.mnf
    public e getQueryTypeCase() {
        return e.forNumber(this.queryTypeCase_);
    }

    @Override // defpackage.mnf
    public nnf getStructuredQuery() {
        return this.queryTypeCase_ == 1 ? (nnf) this.queryType_ : nnf.getDefaultInstance();
    }

    @Override // defpackage.mnf
    public boolean hasStructuredQuery() {
        return this.queryTypeCase_ == 1;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new lnf();
            case 2:
                return new d(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0003\u0002\u0000\u0001\u0000\u0001<\u0000\u0003\u001b", new Object[]{"queryType_", "queryTypeCase_", nnf.class, "aggregations_", b.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<lnf> cVar = PARSER;
                if (cVar == null) {
                    synchronized (lnf.class) {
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

    public static d newBuilder(lnf lnfVar) {
        return DEFAULT_INSTANCE.o(lnfVar);
    }

    public static lnf parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (lnf) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static lnf parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (lnf) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static lnf parseFrom(ui1 ui1Var) throws j18 {
        return (lnf) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAggregations(int i, b bVar) {
        bVar.getClass();
        ensureAggregationsIsMutable();
        this.aggregations_.add(i, bVar);
    }

    public static lnf parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (lnf) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static lnf parseFrom(byte[] bArr) throws j18 {
        return (lnf) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static lnf parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (lnf) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static lnf parseFrom(InputStream inputStream) throws IOException {
        return (lnf) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static lnf parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (lnf) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static lnf parseFrom(o42 o42Var) throws IOException {
        return (lnf) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static lnf parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (lnf) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
