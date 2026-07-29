package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ca4 extends nq6<ca4, d> implements da4 {
    public static final int BUCKET_COUNTS_FIELD_NUMBER = 7;
    public static final int BUCKET_OPTIONS_FIELD_NUMBER = 6;
    public static final int COUNT_FIELD_NUMBER = 1;
    private static final ca4 DEFAULT_INSTANCE;
    public static final int EXEMPLARS_FIELD_NUMBER = 10;
    public static final int MEAN_FIELD_NUMBER = 2;
    private static volatile y0c<ca4> PARSER = null;
    public static final int RANGE_FIELD_NUMBER = 4;
    public static final int SUM_OF_SQUARED_DEVIATION_FIELD_NUMBER = 3;
    private int bitField0_;
    private b bucketOptions_;
    private long count_;
    private double mean_;
    private g range_;
    private double sumOfSquaredDeviation_;
    private int bucketCountsMemoizedSerializedSize = -1;
    private cx7.j bucketCounts_ = nq6.w();
    private cx7.k<e> exemplars_ = nq6.x();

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

    public static final class b extends nq6<b, a> implements c {
        private static final b DEFAULT_INSTANCE;
        public static final int EXPLICIT_BUCKETS_FIELD_NUMBER = 3;
        public static final int EXPONENTIAL_BUCKETS_FIELD_NUMBER = 2;
        public static final int LINEAR_BUCKETS_FIELD_NUMBER = 1;
        private static volatile y0c<b> PARSER;
        private int optionsCase_ = 0;
        private Object options_;

        public static final class a extends nq6.b<b, a> implements c {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearExplicitBuckets() {
                e();
                ((b) this.b).clearExplicitBuckets();
                return this;
            }

            public a clearExponentialBuckets() {
                e();
                ((b) this.b).clearExponentialBuckets();
                return this;
            }

            public a clearLinearBuckets() {
                e();
                ((b) this.b).clearLinearBuckets();
                return this;
            }

            public a clearOptions() {
                e();
                ((b) this.b).clearOptions();
                return this;
            }

            @Override // ca4.c
            public C0217b getExplicitBuckets() {
                return ((b) this.b).getExplicitBuckets();
            }

            @Override // ca4.c
            public d getExponentialBuckets() {
                return ((b) this.b).getExponentialBuckets();
            }

            @Override // ca4.c
            public f getLinearBuckets() {
                return ((b) this.b).getLinearBuckets();
            }

            @Override // ca4.c
            public h getOptionsCase() {
                return ((b) this.b).getOptionsCase();
            }

            @Override // ca4.c
            public boolean hasExplicitBuckets() {
                return ((b) this.b).hasExplicitBuckets();
            }

            @Override // ca4.c
            public boolean hasExponentialBuckets() {
                return ((b) this.b).hasExponentialBuckets();
            }

            @Override // ca4.c
            public boolean hasLinearBuckets() {
                return ((b) this.b).hasLinearBuckets();
            }

            public a mergeExplicitBuckets(C0217b c0217b) {
                e();
                ((b) this.b).mergeExplicitBuckets(c0217b);
                return this;
            }

            public a mergeExponentialBuckets(d dVar) {
                e();
                ((b) this.b).mergeExponentialBuckets(dVar);
                return this;
            }

            public a mergeLinearBuckets(f fVar) {
                e();
                ((b) this.b).mergeLinearBuckets(fVar);
                return this;
            }

            public a setExplicitBuckets(C0217b c0217b) {
                e();
                ((b) this.b).setExplicitBuckets(c0217b);
                return this;
            }

            public a setExponentialBuckets(d dVar) {
                e();
                ((b) this.b).setExponentialBuckets(dVar);
                return this;
            }

            public a setLinearBuckets(f fVar) {
                e();
                ((b) this.b).setLinearBuckets(fVar);
                return this;
            }

            private a() {
                super(b.DEFAULT_INSTANCE);
            }

            public a setExplicitBuckets(C0217b.a aVar) {
                e();
                ((b) this.b).setExplicitBuckets(aVar.build());
                return this;
            }

            public a setExponentialBuckets(d.a aVar) {
                e();
                ((b) this.b).setExponentialBuckets(aVar.build());
                return this;
            }

            public a setLinearBuckets(f.a aVar) {
                e();
                ((b) this.b).setLinearBuckets(aVar.build());
                return this;
            }
        }

        /* JADX INFO: renamed from: ca4$b$b, reason: collision with other inner class name */
        public static final class C0217b extends nq6<C0217b, a> implements c {
            public static final int BOUNDS_FIELD_NUMBER = 1;
            private static final C0217b DEFAULT_INSTANCE;
            private static volatile y0c<C0217b> PARSER;
            private int boundsMemoizedSerializedSize = -1;
            private cx7.c bounds_ = nq6.t();

            /* JADX INFO: renamed from: ca4$b$b$a */
            public static final class a extends nq6.b<C0217b, a> implements c {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a addAllBounds(Iterable<? extends Double> iterable) {
                    e();
                    ((C0217b) this.b).addAllBounds(iterable);
                    return this;
                }

                public a addBounds(double d) {
                    e();
                    ((C0217b) this.b).addBounds(d);
                    return this;
                }

                public a clearBounds() {
                    e();
                    ((C0217b) this.b).clearBounds();
                    return this;
                }

                @Override // ca4.b.c
                public double getBounds(int i) {
                    return ((C0217b) this.b).getBounds(i);
                }

                @Override // ca4.b.c
                public int getBoundsCount() {
                    return ((C0217b) this.b).getBoundsCount();
                }

                @Override // ca4.b.c
                public List<Double> getBoundsList() {
                    return Collections.unmodifiableList(((C0217b) this.b).getBoundsList());
                }

                public a setBounds(int i, double d) {
                    e();
                    ((C0217b) this.b).setBounds(i, d);
                    return this;
                }

                private a() {
                    super(C0217b.DEFAULT_INSTANCE);
                }
            }

            static {
                C0217b c0217b = new C0217b();
                DEFAULT_INSTANCE = c0217b;
                nq6.h0(C0217b.class, c0217b);
            }

            private C0217b() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addAllBounds(Iterable<? extends Double> iterable) {
                ensureBoundsIsMutable();
                e3.b(iterable, this.bounds_);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void addBounds(double d) {
                ensureBoundsIsMutable();
                this.bounds_.addDouble(d);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearBounds() {
                this.bounds_ = nq6.t();
            }

            private void ensureBoundsIsMutable() {
                cx7.c cVar = this.bounds_;
                if (cVar.isModifiable()) {
                    return;
                }
                this.bounds_ = nq6.L(cVar);
            }

            public static C0217b getDefaultInstance() {
                return DEFAULT_INSTANCE;
            }

            public static a newBuilder() {
                return DEFAULT_INSTANCE.n();
            }

            public static C0217b parseDelimitedFrom(InputStream inputStream) throws IOException {
                return (C0217b) nq6.S(DEFAULT_INSTANCE, inputStream);
            }

            public static C0217b parseFrom(ByteBuffer byteBuffer) throws j18 {
                return (C0217b) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
            }

            public static y0c<C0217b> parser() {
                return DEFAULT_INSTANCE.getParserForType();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setBounds(int i, double d) {
                ensureBoundsIsMutable();
                this.bounds_.setDouble(i, d);
            }

            @Override // ca4.b.c
            public double getBounds(int i) {
                return this.bounds_.getDouble(i);
            }

            @Override // ca4.b.c
            public int getBoundsCount() {
                return this.bounds_.size();
            }

            @Override // ca4.b.c
            public List<Double> getBoundsList() {
                return this.bounds_;
            }

            @Override // defpackage.nq6
            public final Object r(nq6.i iVar, Object obj, Object obj2) {
                a aVar = null;
                switch (a.a[iVar.ordinal()]) {
                    case 1:
                        return new C0217b();
                    case 2:
                        return new a(aVar);
                    case 3:
                        return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001#", new Object[]{"bounds_"});
                    case 4:
                        return DEFAULT_INSTANCE;
                    case 5:
                        y0c<C0217b> cVar = PARSER;
                        if (cVar == null) {
                            synchronized (C0217b.class) {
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

            public static a newBuilder(C0217b c0217b) {
                return DEFAULT_INSTANCE.o(c0217b);
            }

            public static C0217b parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (C0217b) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static C0217b parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
                return (C0217b) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
            }

            public static C0217b parseFrom(ui1 ui1Var) throws j18 {
                return (C0217b) nq6.U(DEFAULT_INSTANCE, ui1Var);
            }

            public static C0217b parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
                return (C0217b) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
            }

            public static C0217b parseFrom(byte[] bArr) throws j18 {
                return (C0217b) nq6.c0(DEFAULT_INSTANCE, bArr);
            }

            public static C0217b parseFrom(byte[] bArr, r75 r75Var) throws j18 {
                return (C0217b) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
            }

            public static C0217b parseFrom(InputStream inputStream) throws IOException {
                return (C0217b) nq6.Y(DEFAULT_INSTANCE, inputStream);
            }

            public static C0217b parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
                return (C0217b) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
            }

            public static C0217b parseFrom(o42 o42Var) throws IOException {
                return (C0217b) nq6.W(DEFAULT_INSTANCE, o42Var);
            }

            public static C0217b parseFrom(o42 o42Var, r75 r75Var) throws IOException {
                return (C0217b) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
            }
        }

        public interface c extends nca {
            double getBounds(int i);

            int getBoundsCount();

            List<Double> getBoundsList();
        }

        public static final class d extends nq6<d, a> implements e {
            private static final d DEFAULT_INSTANCE;
            public static final int GROWTH_FACTOR_FIELD_NUMBER = 2;
            public static final int NUM_FINITE_BUCKETS_FIELD_NUMBER = 1;
            private static volatile y0c<d> PARSER = null;
            public static final int SCALE_FIELD_NUMBER = 3;
            private double growthFactor_;
            private int numFiniteBuckets_;
            private double scale_;

            public static final class a extends nq6.b<d, a> implements e {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearGrowthFactor() {
                    e();
                    ((d) this.b).clearGrowthFactor();
                    return this;
                }

                public a clearNumFiniteBuckets() {
                    e();
                    ((d) this.b).clearNumFiniteBuckets();
                    return this;
                }

                public a clearScale() {
                    e();
                    ((d) this.b).clearScale();
                    return this;
                }

                @Override // ca4.b.e
                public double getGrowthFactor() {
                    return ((d) this.b).getGrowthFactor();
                }

                @Override // ca4.b.e
                public int getNumFiniteBuckets() {
                    return ((d) this.b).getNumFiniteBuckets();
                }

                @Override // ca4.b.e
                public double getScale() {
                    return ((d) this.b).getScale();
                }

                public a setGrowthFactor(double d) {
                    e();
                    ((d) this.b).setGrowthFactor(d);
                    return this;
                }

                public a setNumFiniteBuckets(int i) {
                    e();
                    ((d) this.b).setNumFiniteBuckets(i);
                    return this;
                }

                public a setScale(double d) {
                    e();
                    ((d) this.b).setScale(d);
                    return this;
                }

                private a() {
                    super(d.DEFAULT_INSTANCE);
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
            public void clearGrowthFactor() {
                this.growthFactor_ = 0.0d;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearNumFiniteBuckets() {
                this.numFiniteBuckets_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearScale() {
                this.scale_ = 0.0d;
            }

            public static d getDefaultInstance() {
                return DEFAULT_INSTANCE;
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
            public void setGrowthFactor(double d) {
                this.growthFactor_ = d;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setNumFiniteBuckets(int i) {
                this.numFiniteBuckets_ = i;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setScale(double d) {
                this.scale_ = d;
            }

            @Override // ca4.b.e
            public double getGrowthFactor() {
                return this.growthFactor_;
            }

            @Override // ca4.b.e
            public int getNumFiniteBuckets() {
                return this.numFiniteBuckets_;
            }

            @Override // ca4.b.e
            public double getScale() {
                return this.scale_;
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
                        return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0000\u0003\u0000", new Object[]{"numFiniteBuckets_", "growthFactor_", "scale_"});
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
            double getGrowthFactor();

            int getNumFiniteBuckets();

            double getScale();
        }

        public static final class f extends nq6<f, a> implements g {
            private static final f DEFAULT_INSTANCE;
            public static final int NUM_FINITE_BUCKETS_FIELD_NUMBER = 1;
            public static final int OFFSET_FIELD_NUMBER = 3;
            private static volatile y0c<f> PARSER = null;
            public static final int WIDTH_FIELD_NUMBER = 2;
            private int numFiniteBuckets_;
            private double offset_;
            private double width_;

            public static final class a extends nq6.b<f, a> implements g {
                public /* synthetic */ a(a aVar) {
                    this();
                }

                public a clearNumFiniteBuckets() {
                    e();
                    ((f) this.b).clearNumFiniteBuckets();
                    return this;
                }

                public a clearOffset() {
                    e();
                    ((f) this.b).clearOffset();
                    return this;
                }

                public a clearWidth() {
                    e();
                    ((f) this.b).clearWidth();
                    return this;
                }

                @Override // ca4.b.g
                public int getNumFiniteBuckets() {
                    return ((f) this.b).getNumFiniteBuckets();
                }

                @Override // ca4.b.g
                public double getOffset() {
                    return ((f) this.b).getOffset();
                }

                @Override // ca4.b.g
                public double getWidth() {
                    return ((f) this.b).getWidth();
                }

                public a setNumFiniteBuckets(int i) {
                    e();
                    ((f) this.b).setNumFiniteBuckets(i);
                    return this;
                }

                public a setOffset(double d) {
                    e();
                    ((f) this.b).setOffset(d);
                    return this;
                }

                public a setWidth(double d) {
                    e();
                    ((f) this.b).setWidth(d);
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
            public void clearNumFiniteBuckets() {
                this.numFiniteBuckets_ = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearOffset() {
                this.offset_ = 0.0d;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void clearWidth() {
                this.width_ = 0.0d;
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
            public void setNumFiniteBuckets(int i) {
                this.numFiniteBuckets_ = i;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setOffset(double d) {
                this.offset_ = d;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void setWidth(double d) {
                this.width_ = d;
            }

            @Override // ca4.b.g
            public int getNumFiniteBuckets() {
                return this.numFiniteBuckets_;
            }

            @Override // ca4.b.g
            public double getOffset() {
                return this.offset_;
            }

            @Override // ca4.b.g
            public double getWidth() {
                return this.width_;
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
                        return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0000\u0003\u0000", new Object[]{"numFiniteBuckets_", "width_", "offset_"});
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
            int getNumFiniteBuckets();

            double getOffset();

            double getWidth();
        }

        public enum h {
            LINEAR_BUCKETS(1),
            EXPONENTIAL_BUCKETS(2),
            EXPLICIT_BUCKETS(3),
            OPTIONS_NOT_SET(0);

            public final int a;

            h(int i) {
                this.a = i;
            }

            public static h forNumber(int i) {
                if (i == 0) {
                    return OPTIONS_NOT_SET;
                }
                if (i == 1) {
                    return LINEAR_BUCKETS;
                }
                if (i == 2) {
                    return EXPONENTIAL_BUCKETS;
                }
                if (i != 3) {
                    return null;
                }
                return EXPLICIT_BUCKETS;
            }

            public int getNumber() {
                return this.a;
            }

            @Deprecated
            public static h valueOf(int i) {
                return forNumber(i);
            }
        }

        static {
            b bVar = new b();
            DEFAULT_INSTANCE = bVar;
            nq6.h0(b.class, bVar);
        }

        private b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExplicitBuckets() {
            if (this.optionsCase_ == 3) {
                this.optionsCase_ = 0;
                this.options_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearExponentialBuckets() {
            if (this.optionsCase_ == 2) {
                this.optionsCase_ = 0;
                this.options_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLinearBuckets() {
            if (this.optionsCase_ == 1) {
                this.optionsCase_ = 0;
                this.options_ = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearOptions() {
            this.optionsCase_ = 0;
            this.options_ = null;
        }

        public static b getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeExplicitBuckets(C0217b c0217b) {
            c0217b.getClass();
            if (this.optionsCase_ != 3 || this.options_ == C0217b.getDefaultInstance()) {
                this.options_ = c0217b;
            } else {
                this.options_ = C0217b.newBuilder((C0217b) this.options_).mergeFrom(c0217b).buildPartial();
            }
            this.optionsCase_ = 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeExponentialBuckets(d dVar) {
            dVar.getClass();
            if (this.optionsCase_ != 2 || this.options_ == d.getDefaultInstance()) {
                this.options_ = dVar;
            } else {
                this.options_ = d.newBuilder((d) this.options_).mergeFrom(dVar).buildPartial();
            }
            this.optionsCase_ = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeLinearBuckets(f fVar) {
            fVar.getClass();
            if (this.optionsCase_ != 1 || this.options_ == f.getDefaultInstance()) {
                this.options_ = fVar;
            } else {
                this.options_ = f.newBuilder((f) this.options_).mergeFrom(fVar).buildPartial();
            }
            this.optionsCase_ = 1;
        }

        public static a newBuilder() {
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
        public void setExplicitBuckets(C0217b c0217b) {
            c0217b.getClass();
            this.options_ = c0217b;
            this.optionsCase_ = 3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setExponentialBuckets(d dVar) {
            dVar.getClass();
            this.options_ = dVar;
            this.optionsCase_ = 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setLinearBuckets(f fVar) {
            fVar.getClass();
            this.options_ = fVar;
            this.optionsCase_ = 1;
        }

        @Override // ca4.c
        public C0217b getExplicitBuckets() {
            return this.optionsCase_ == 3 ? (C0217b) this.options_ : C0217b.getDefaultInstance();
        }

        @Override // ca4.c
        public d getExponentialBuckets() {
            return this.optionsCase_ == 2 ? (d) this.options_ : d.getDefaultInstance();
        }

        @Override // ca4.c
        public f getLinearBuckets() {
            return this.optionsCase_ == 1 ? (f) this.options_ : f.getDefaultInstance();
        }

        @Override // ca4.c
        public h getOptionsCase() {
            return h.forNumber(this.optionsCase_);
        }

        @Override // ca4.c
        public boolean hasExplicitBuckets() {
            return this.optionsCase_ == 3;
        }

        @Override // ca4.c
        public boolean hasExponentialBuckets() {
            return this.optionsCase_ == 2;
        }

        @Override // ca4.c
        public boolean hasLinearBuckets() {
            return this.optionsCase_ == 1;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new b();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0001\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"options_", "optionsCase_", f.class, d.class, C0217b.class});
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

        public static a newBuilder(b bVar) {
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
        b.C0217b getExplicitBuckets();

        b.d getExponentialBuckets();

        b.f getLinearBuckets();

        b.h getOptionsCase();

        boolean hasExplicitBuckets();

        boolean hasExponentialBuckets();

        boolean hasLinearBuckets();
    }

    public static final class d extends nq6.b<ca4, d> implements da4 {
        public /* synthetic */ d(a aVar) {
            this();
        }

        public d addAllBucketCounts(Iterable<? extends Long> iterable) {
            e();
            ((ca4) this.b).addAllBucketCounts(iterable);
            return this;
        }

        public d addAllExemplars(Iterable<? extends e> iterable) {
            e();
            ((ca4) this.b).addAllExemplars(iterable);
            return this;
        }

        public d addBucketCounts(long j) {
            e();
            ((ca4) this.b).addBucketCounts(j);
            return this;
        }

        public d addExemplars(e eVar) {
            e();
            ((ca4) this.b).addExemplars(eVar);
            return this;
        }

        public d clearBucketCounts() {
            e();
            ((ca4) this.b).clearBucketCounts();
            return this;
        }

        public d clearBucketOptions() {
            e();
            ((ca4) this.b).clearBucketOptions();
            return this;
        }

        public d clearCount() {
            e();
            ((ca4) this.b).clearCount();
            return this;
        }

        public d clearExemplars() {
            e();
            ((ca4) this.b).clearExemplars();
            return this;
        }

        public d clearMean() {
            e();
            ((ca4) this.b).clearMean();
            return this;
        }

        public d clearRange() {
            e();
            ((ca4) this.b).clearRange();
            return this;
        }

        public d clearSumOfSquaredDeviation() {
            e();
            ((ca4) this.b).clearSumOfSquaredDeviation();
            return this;
        }

        @Override // defpackage.da4
        public long getBucketCounts(int i) {
            return ((ca4) this.b).getBucketCounts(i);
        }

        @Override // defpackage.da4
        public int getBucketCountsCount() {
            return ((ca4) this.b).getBucketCountsCount();
        }

        @Override // defpackage.da4
        public List<Long> getBucketCountsList() {
            return Collections.unmodifiableList(((ca4) this.b).getBucketCountsList());
        }

        @Override // defpackage.da4
        public b getBucketOptions() {
            return ((ca4) this.b).getBucketOptions();
        }

        @Override // defpackage.da4
        public long getCount() {
            return ((ca4) this.b).getCount();
        }

        @Override // defpackage.da4
        public e getExemplars(int i) {
            return ((ca4) this.b).getExemplars(i);
        }

        @Override // defpackage.da4
        public int getExemplarsCount() {
            return ((ca4) this.b).getExemplarsCount();
        }

        @Override // defpackage.da4
        public List<e> getExemplarsList() {
            return Collections.unmodifiableList(((ca4) this.b).getExemplarsList());
        }

        @Override // defpackage.da4
        public double getMean() {
            return ((ca4) this.b).getMean();
        }

        @Override // defpackage.da4
        public g getRange() {
            return ((ca4) this.b).getRange();
        }

        @Override // defpackage.da4
        public double getSumOfSquaredDeviation() {
            return ((ca4) this.b).getSumOfSquaredDeviation();
        }

        @Override // defpackage.da4
        public boolean hasBucketOptions() {
            return ((ca4) this.b).hasBucketOptions();
        }

        @Override // defpackage.da4
        public boolean hasRange() {
            return ((ca4) this.b).hasRange();
        }

        public d mergeBucketOptions(b bVar) {
            e();
            ((ca4) this.b).mergeBucketOptions(bVar);
            return this;
        }

        public d mergeRange(g gVar) {
            e();
            ((ca4) this.b).mergeRange(gVar);
            return this;
        }

        public d removeExemplars(int i) {
            e();
            ((ca4) this.b).removeExemplars(i);
            return this;
        }

        public d setBucketCounts(int i, long j) {
            e();
            ((ca4) this.b).setBucketCounts(i, j);
            return this;
        }

        public d setBucketOptions(b bVar) {
            e();
            ((ca4) this.b).setBucketOptions(bVar);
            return this;
        }

        public d setCount(long j) {
            e();
            ((ca4) this.b).setCount(j);
            return this;
        }

        public d setExemplars(int i, e eVar) {
            e();
            ((ca4) this.b).setExemplars(i, eVar);
            return this;
        }

        public d setMean(double d) {
            e();
            ((ca4) this.b).setMean(d);
            return this;
        }

        public d setRange(g gVar) {
            e();
            ((ca4) this.b).setRange(gVar);
            return this;
        }

        public d setSumOfSquaredDeviation(double d) {
            e();
            ((ca4) this.b).setSumOfSquaredDeviation(d);
            return this;
        }

        private d() {
            super(ca4.DEFAULT_INSTANCE);
        }

        public d addExemplars(int i, e eVar) {
            e();
            ((ca4) this.b).addExemplars(i, eVar);
            return this;
        }

        public d setBucketOptions(b.a aVar) {
            e();
            ((ca4) this.b).setBucketOptions(aVar.build());
            return this;
        }

        public d setExemplars(int i, e.a aVar) {
            e();
            ((ca4) this.b).setExemplars(i, aVar.build());
            return this;
        }

        public d setRange(g.a aVar) {
            e();
            ((ca4) this.b).setRange(aVar.build());
            return this;
        }

        public d addExemplars(e.a aVar) {
            e();
            ((ca4) this.b).addExemplars(aVar.build());
            return this;
        }

        public d addExemplars(int i, e.a aVar) {
            e();
            ((ca4) this.b).addExemplars(i, aVar.build());
            return this;
        }
    }

    public static final class e extends nq6<e, a> implements f {
        public static final int ATTACHMENTS_FIELD_NUMBER = 3;
        private static final e DEFAULT_INSTANCE;
        private static volatile y0c<e> PARSER = null;
        public static final int TIMESTAMP_FIELD_NUMBER = 2;
        public static final int VALUE_FIELD_NUMBER = 1;
        private cx7.k<vz> attachments_ = nq6.x();
        private int bitField0_;
        private scg timestamp_;
        private double value_;

        public static final class a extends nq6.b<e, a> implements f {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a addAllAttachments(Iterable<? extends vz> iterable) {
                e();
                ((e) this.b).addAllAttachments(iterable);
                return this;
            }

            public a addAttachments(vz vzVar) {
                e();
                ((e) this.b).addAttachments(vzVar);
                return this;
            }

            public a clearAttachments() {
                e();
                ((e) this.b).clearAttachments();
                return this;
            }

            public a clearTimestamp() {
                e();
                ((e) this.b).clearTimestamp();
                return this;
            }

            public a clearValue() {
                e();
                ((e) this.b).clearValue();
                return this;
            }

            @Override // ca4.f
            public vz getAttachments(int i) {
                return ((e) this.b).getAttachments(i);
            }

            @Override // ca4.f
            public int getAttachmentsCount() {
                return ((e) this.b).getAttachmentsCount();
            }

            @Override // ca4.f
            public List<vz> getAttachmentsList() {
                return Collections.unmodifiableList(((e) this.b).getAttachmentsList());
            }

            @Override // ca4.f
            public scg getTimestamp() {
                return ((e) this.b).getTimestamp();
            }

            @Override // ca4.f
            public double getValue() {
                return ((e) this.b).getValue();
            }

            @Override // ca4.f
            public boolean hasTimestamp() {
                return ((e) this.b).hasTimestamp();
            }

            public a mergeTimestamp(scg scgVar) {
                e();
                ((e) this.b).mergeTimestamp(scgVar);
                return this;
            }

            public a removeAttachments(int i) {
                e();
                ((e) this.b).removeAttachments(i);
                return this;
            }

            public a setAttachments(int i, vz vzVar) {
                e();
                ((e) this.b).setAttachments(i, vzVar);
                return this;
            }

            public a setTimestamp(scg scgVar) {
                e();
                ((e) this.b).setTimestamp(scgVar);
                return this;
            }

            public a setValue(double d) {
                e();
                ((e) this.b).setValue(d);
                return this;
            }

            private a() {
                super(e.DEFAULT_INSTANCE);
            }

            public a addAttachments(int i, vz vzVar) {
                e();
                ((e) this.b).addAttachments(i, vzVar);
                return this;
            }

            public a setAttachments(int i, vz.b bVar) {
                e();
                ((e) this.b).setAttachments(i, bVar.build());
                return this;
            }

            public a setTimestamp(scg.b bVar) {
                e();
                ((e) this.b).setTimestamp(bVar.build());
                return this;
            }

            public a addAttachments(vz.b bVar) {
                e();
                ((e) this.b).addAttachments(bVar.build());
                return this;
            }

            public a addAttachments(int i, vz.b bVar) {
                e();
                ((e) this.b).addAttachments(i, bVar.build());
                return this;
            }
        }

        static {
            e eVar = new e();
            DEFAULT_INSTANCE = eVar;
            nq6.h0(e.class, eVar);
        }

        private e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAllAttachments(Iterable<? extends vz> iterable) {
            ensureAttachmentsIsMutable();
            e3.b(iterable, this.attachments_);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAttachments(vz vzVar) {
            vzVar.getClass();
            ensureAttachmentsIsMutable();
            this.attachments_.add(vzVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearAttachments() {
            this.attachments_ = nq6.x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearTimestamp() {
            this.timestamp_ = null;
            this.bitField0_ &= -2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearValue() {
            this.value_ = 0.0d;
        }

        private void ensureAttachmentsIsMutable() {
            cx7.k<vz> kVar = this.attachments_;
            if (kVar.isModifiable()) {
                return;
            }
            this.attachments_ = nq6.P(kVar);
        }

        public static e getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeTimestamp(scg scgVar) {
            scgVar.getClass();
            scg scgVar2 = this.timestamp_;
            if (scgVar2 == null || scgVar2 == scg.getDefaultInstance()) {
                this.timestamp_ = scgVar;
            } else {
                this.timestamp_ = scg.newBuilder(this.timestamp_).mergeFrom(scgVar).buildPartial();
            }
            this.bitField0_ |= 1;
        }

        public static a newBuilder() {
            return DEFAULT_INSTANCE.n();
        }

        public static e parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (e) nq6.S(DEFAULT_INSTANCE, inputStream);
        }

        public static e parseFrom(ByteBuffer byteBuffer) throws j18 {
            return (e) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
        }

        public static y0c<e> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void removeAttachments(int i) {
            ensureAttachmentsIsMutable();
            this.attachments_.remove(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setAttachments(int i, vz vzVar) {
            vzVar.getClass();
            ensureAttachmentsIsMutable();
            this.attachments_.set(i, vzVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setTimestamp(scg scgVar) {
            scgVar.getClass();
            this.timestamp_ = scgVar;
            this.bitField0_ |= 1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setValue(double d) {
            this.value_ = d;
        }

        @Override // ca4.f
        public vz getAttachments(int i) {
            return this.attachments_.get(i);
        }

        @Override // ca4.f
        public int getAttachmentsCount() {
            return this.attachments_.size();
        }

        @Override // ca4.f
        public List<vz> getAttachmentsList() {
            return this.attachments_;
        }

        public xz getAttachmentsOrBuilder(int i) {
            return this.attachments_.get(i);
        }

        public List<? extends xz> getAttachmentsOrBuilderList() {
            return this.attachments_;
        }

        @Override // ca4.f
        public scg getTimestamp() {
            scg scgVar = this.timestamp_;
            return scgVar == null ? scg.getDefaultInstance() : scgVar;
        }

        @Override // ca4.f
        public double getValue() {
            return this.value_;
        }

        @Override // ca4.f
        public boolean hasTimestamp() {
            return (this.bitField0_ & 1) != 0;
        }

        @Override // defpackage.nq6
        public final Object r(nq6.i iVar, Object obj, Object obj2) {
            a aVar = null;
            switch (a.a[iVar.ordinal()]) {
                case 1:
                    return new e();
                case 2:
                    return new a(aVar);
                case 3:
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u0000\u0002ဉ\u0000\u0003\u001b", new Object[]{"bitField0_", "value_", "timestamp_", "attachments_", vz.class});
                case 4:
                    return DEFAULT_INSTANCE;
                case 5:
                    y0c<e> cVar = PARSER;
                    if (cVar == null) {
                        synchronized (e.class) {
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

        public static a newBuilder(e eVar) {
            return DEFAULT_INSTANCE.o(eVar);
        }

        public static e parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (e) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static e parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
            return (e) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
        }

        public static e parseFrom(ui1 ui1Var) throws j18 {
            return (e) nq6.U(DEFAULT_INSTANCE, ui1Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addAttachments(int i, vz vzVar) {
            vzVar.getClass();
            ensureAttachmentsIsMutable();
            this.attachments_.add(i, vzVar);
        }

        public static e parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
            return (e) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
        }

        public static e parseFrom(byte[] bArr) throws j18 {
            return (e) nq6.c0(DEFAULT_INSTANCE, bArr);
        }

        public static e parseFrom(byte[] bArr, r75 r75Var) throws j18 {
            return (e) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
        }

        public static e parseFrom(InputStream inputStream) throws IOException {
            return (e) nq6.Y(DEFAULT_INSTANCE, inputStream);
        }

        public static e parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
            return (e) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
        }

        public static e parseFrom(o42 o42Var) throws IOException {
            return (e) nq6.W(DEFAULT_INSTANCE, o42Var);
        }

        public static e parseFrom(o42 o42Var, r75 r75Var) throws IOException {
            return (e) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
        }
    }

    public interface f extends nca {
        vz getAttachments(int i);

        int getAttachmentsCount();

        List<vz> getAttachmentsList();

        scg getTimestamp();

        double getValue();

        boolean hasTimestamp();
    }

    public static final class g extends nq6<g, a> implements h {
        private static final g DEFAULT_INSTANCE;
        public static final int MAX_FIELD_NUMBER = 2;
        public static final int MIN_FIELD_NUMBER = 1;
        private static volatile y0c<g> PARSER;
        private double max_;
        private double min_;

        public static final class a extends nq6.b<g, a> implements h {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearMax() {
                e();
                ((g) this.b).clearMax();
                return this;
            }

            public a clearMin() {
                e();
                ((g) this.b).clearMin();
                return this;
            }

            @Override // ca4.h
            public double getMax() {
                return ((g) this.b).getMax();
            }

            @Override // ca4.h
            public double getMin() {
                return ((g) this.b).getMin();
            }

            public a setMax(double d) {
                e();
                ((g) this.b).setMax(d);
                return this;
            }

            public a setMin(double d) {
                e();
                ((g) this.b).setMin(d);
                return this;
            }

            private a() {
                super(g.DEFAULT_INSTANCE);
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
        public void clearMax() {
            this.max_ = 0.0d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearMin() {
            this.min_ = 0.0d;
        }

        public static g getDefaultInstance() {
            return DEFAULT_INSTANCE;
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
        public void setMax(double d) {
            this.max_ = d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setMin(double d) {
            this.min_ = d;
        }

        @Override // ca4.h
        public double getMax() {
            return this.max_;
        }

        @Override // ca4.h
        public double getMin() {
            return this.min_;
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
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0000\u0002\u0000", new Object[]{"min_", "max_"});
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
        double getMax();

        double getMin();
    }

    static {
        ca4 ca4Var = new ca4();
        DEFAULT_INSTANCE = ca4Var;
        nq6.h0(ca4.class, ca4Var);
    }

    private ca4() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllBucketCounts(Iterable<? extends Long> iterable) {
        ensureBucketCountsIsMutable();
        e3.b(iterable, this.bucketCounts_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addAllExemplars(Iterable<? extends e> iterable) {
        ensureExemplarsIsMutable();
        e3.b(iterable, this.exemplars_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addBucketCounts(long j) {
        ensureBucketCountsIsMutable();
        this.bucketCounts_.addLong(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addExemplars(e eVar) {
        eVar.getClass();
        ensureExemplarsIsMutable();
        this.exemplars_.add(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBucketCounts() {
        this.bucketCounts_ = nq6.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearBucketOptions() {
        this.bucketOptions_ = null;
        this.bitField0_ &= -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearCount() {
        this.count_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearExemplars() {
        this.exemplars_ = nq6.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMean() {
        this.mean_ = 0.0d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearRange() {
        this.range_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSumOfSquaredDeviation() {
        this.sumOfSquaredDeviation_ = 0.0d;
    }

    private void ensureBucketCountsIsMutable() {
        cx7.j jVar = this.bucketCounts_;
        if (jVar.isModifiable()) {
            return;
        }
        this.bucketCounts_ = nq6.O(jVar);
    }

    private void ensureExemplarsIsMutable() {
        cx7.k<e> kVar = this.exemplars_;
        if (kVar.isModifiable()) {
            return;
        }
        this.exemplars_ = nq6.P(kVar);
    }

    public static ca4 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeBucketOptions(b bVar) {
        bVar.getClass();
        b bVar2 = this.bucketOptions_;
        if (bVar2 == null || bVar2 == b.getDefaultInstance()) {
            this.bucketOptions_ = bVar;
        } else {
            this.bucketOptions_ = b.newBuilder(this.bucketOptions_).mergeFrom(bVar).buildPartial();
        }
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeRange(g gVar) {
        gVar.getClass();
        g gVar2 = this.range_;
        if (gVar2 == null || gVar2 == g.getDefaultInstance()) {
            this.range_ = gVar;
        } else {
            this.range_ = g.newBuilder(this.range_).mergeFrom(gVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static d newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static ca4 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ca4) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static ca4 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (ca4) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<ca4> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeExemplars(int i) {
        ensureExemplarsIsMutable();
        this.exemplars_.remove(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBucketCounts(int i, long j) {
        ensureBucketCountsIsMutable();
        this.bucketCounts_.setLong(i, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBucketOptions(b bVar) {
        bVar.getClass();
        this.bucketOptions_ = bVar;
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCount(long j) {
        this.count_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setExemplars(int i, e eVar) {
        eVar.getClass();
        ensureExemplarsIsMutable();
        this.exemplars_.set(i, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMean(double d2) {
        this.mean_ = d2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRange(g gVar) {
        gVar.getClass();
        this.range_ = gVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSumOfSquaredDeviation(double d2) {
        this.sumOfSquaredDeviation_ = d2;
    }

    @Override // defpackage.da4
    public long getBucketCounts(int i) {
        return this.bucketCounts_.getLong(i);
    }

    @Override // defpackage.da4
    public int getBucketCountsCount() {
        return this.bucketCounts_.size();
    }

    @Override // defpackage.da4
    public List<Long> getBucketCountsList() {
        return this.bucketCounts_;
    }

    @Override // defpackage.da4
    public b getBucketOptions() {
        b bVar = this.bucketOptions_;
        return bVar == null ? b.getDefaultInstance() : bVar;
    }

    @Override // defpackage.da4
    public long getCount() {
        return this.count_;
    }

    @Override // defpackage.da4
    public e getExemplars(int i) {
        return this.exemplars_.get(i);
    }

    @Override // defpackage.da4
    public int getExemplarsCount() {
        return this.exemplars_.size();
    }

    @Override // defpackage.da4
    public List<e> getExemplarsList() {
        return this.exemplars_;
    }

    public f getExemplarsOrBuilder(int i) {
        return this.exemplars_.get(i);
    }

    public List<? extends f> getExemplarsOrBuilderList() {
        return this.exemplars_;
    }

    @Override // defpackage.da4
    public double getMean() {
        return this.mean_;
    }

    @Override // defpackage.da4
    public g getRange() {
        g gVar = this.range_;
        return gVar == null ? g.getDefaultInstance() : gVar;
    }

    @Override // defpackage.da4
    public double getSumOfSquaredDeviation() {
        return this.sumOfSquaredDeviation_;
    }

    @Override // defpackage.da4
    public boolean hasBucketOptions() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // defpackage.da4
    public boolean hasRange() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new ca4();
            case 2:
                return new d(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0007\u0000\u0001\u0001\n\u0007\u0000\u0002\u0000\u0001\u0002\u0002\u0000\u0003\u0000\u0004ဉ\u0000\u0006ဉ\u0001\u0007%\n\u001b", new Object[]{"bitField0_", "count_", "mean_", "sumOfSquaredDeviation_", "range_", "bucketOptions_", "bucketCounts_", "exemplars_", e.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<ca4> cVar = PARSER;
                if (cVar == null) {
                    synchronized (ca4.class) {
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

    public static d newBuilder(ca4 ca4Var) {
        return DEFAULT_INSTANCE.o(ca4Var);
    }

    public static ca4 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ca4) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ca4 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (ca4) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static ca4 parseFrom(ui1 ui1Var) throws j18 {
        return (ca4) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addExemplars(int i, e eVar) {
        eVar.getClass();
        ensureExemplarsIsMutable();
        this.exemplars_.add(i, eVar);
    }

    public static ca4 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (ca4) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static ca4 parseFrom(byte[] bArr) throws j18 {
        return (ca4) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static ca4 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (ca4) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static ca4 parseFrom(InputStream inputStream) throws IOException {
        return (ca4) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static ca4 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ca4) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ca4 parseFrom(o42 o42Var) throws IOException {
        return (ca4) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static ca4 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (ca4) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
