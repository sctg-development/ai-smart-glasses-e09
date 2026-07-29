package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class tea extends nq6<tea, b> implements uea {
    private static final tea DEFAULT_INSTANCE;
    public static final int DESCRIPTION_FIELD_NUMBER = 6;
    public static final int DISPLAY_NAME_FIELD_NUMBER = 7;
    public static final int LABELS_FIELD_NUMBER = 2;
    public static final int LAUNCH_STAGE_FIELD_NUMBER = 12;
    public static final int METADATA_FIELD_NUMBER = 10;
    public static final int METRIC_KIND_FIELD_NUMBER = 3;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile y0c<tea> PARSER = null;
    public static final int TYPE_FIELD_NUMBER = 8;
    public static final int UNIT_FIELD_NUMBER = 5;
    public static final int VALUE_TYPE_FIELD_NUMBER = 4;
    private int bitField0_;
    private int launchStage_;
    private c metadata_;
    private int metricKind_;
    private int valueType_;
    private String name_ = "";
    private String type_ = "";
    private cx7.k<vg8> labels_ = nq6.x();
    private String unit_ = "";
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

    public static final class b extends nq6.b<tea, b> implements uea {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b addAllLabels(Iterable<? extends vg8> iterable) {
            e();
            ((tea) this.b).addAllLabels(iterable);
            return this;
        }

        public b addLabels(vg8 vg8Var) {
            e();
            ((tea) this.b).addLabels(vg8Var);
            return this;
        }

        public b clearDescription() {
            e();
            ((tea) this.b).clearDescription();
            return this;
        }

        public b clearDisplayName() {
            e();
            ((tea) this.b).clearDisplayName();
            return this;
        }

        public b clearLabels() {
            e();
            ((tea) this.b).clearLabels();
            return this;
        }

        public b clearLaunchStage() {
            e();
            ((tea) this.b).clearLaunchStage();
            return this;
        }

        public b clearMetadata() {
            e();
            ((tea) this.b).clearMetadata();
            return this;
        }

        public b clearMetricKind() {
            e();
            ((tea) this.b).clearMetricKind();
            return this;
        }

        public b clearName() {
            e();
            ((tea) this.b).clearName();
            return this;
        }

        public b clearType() {
            e();
            ((tea) this.b).clearType();
            return this;
        }

        public b clearUnit() {
            e();
            ((tea) this.b).clearUnit();
            return this;
        }

        public b clearValueType() {
            e();
            ((tea) this.b).clearValueType();
            return this;
        }

        @Override // defpackage.uea
        public String getDescription() {
            return ((tea) this.b).getDescription();
        }

        @Override // defpackage.uea
        public ui1 getDescriptionBytes() {
            return ((tea) this.b).getDescriptionBytes();
        }

        @Override // defpackage.uea
        public String getDisplayName() {
            return ((tea) this.b).getDisplayName();
        }

        @Override // defpackage.uea
        public ui1 getDisplayNameBytes() {
            return ((tea) this.b).getDisplayNameBytes();
        }

        @Override // defpackage.uea
        public vg8 getLabels(int i) {
            return ((tea) this.b).getLabels(i);
        }

        @Override // defpackage.uea
        public int getLabelsCount() {
            return ((tea) this.b).getLabelsCount();
        }

        @Override // defpackage.uea
        public List<vg8> getLabelsList() {
            return Collections.unmodifiableList(((tea) this.b).getLabelsList());
        }

        @Override // defpackage.uea
        public vh8 getLaunchStage() {
            return ((tea) this.b).getLaunchStage();
        }

        @Override // defpackage.uea
        public int getLaunchStageValue() {
            return ((tea) this.b).getLaunchStageValue();
        }

        @Override // defpackage.uea
        public c getMetadata() {
            return ((tea) this.b).getMetadata();
        }

        @Override // defpackage.uea
        public e getMetricKind() {
            return ((tea) this.b).getMetricKind();
        }

        @Override // defpackage.uea
        public int getMetricKindValue() {
            return ((tea) this.b).getMetricKindValue();
        }

        @Override // defpackage.uea
        public String getName() {
            return ((tea) this.b).getName();
        }

        @Override // defpackage.uea
        public ui1 getNameBytes() {
            return ((tea) this.b).getNameBytes();
        }

        @Override // defpackage.uea
        public String getType() {
            return ((tea) this.b).getType();
        }

        @Override // defpackage.uea
        public ui1 getTypeBytes() {
            return ((tea) this.b).getTypeBytes();
        }

        @Override // defpackage.uea
        public String getUnit() {
            return ((tea) this.b).getUnit();
        }

        @Override // defpackage.uea
        public ui1 getUnitBytes() {
            return ((tea) this.b).getUnitBytes();
        }

        @Override // defpackage.uea
        public f getValueType() {
            return ((tea) this.b).getValueType();
        }

        @Override // defpackage.uea
        public int getValueTypeValue() {
            return ((tea) this.b).getValueTypeValue();
        }

        @Override // defpackage.uea
        public boolean hasMetadata() {
            return ((tea) this.b).hasMetadata();
        }

        public b mergeMetadata(c cVar) {
            e();
            ((tea) this.b).mergeMetadata(cVar);
            return this;
        }

        public b removeLabels(int i) {
            e();
            ((tea) this.b).removeLabels(i);
            return this;
        }

        public b setDescription(String str) {
            e();
            ((tea) this.b).setDescription(str);
            return this;
        }

        public b setDescriptionBytes(ui1 ui1Var) {
            e();
            ((tea) this.b).setDescriptionBytes(ui1Var);
            return this;
        }

        public b setDisplayName(String str) {
            e();
            ((tea) this.b).setDisplayName(str);
            return this;
        }

        public b setDisplayNameBytes(ui1 ui1Var) {
            e();
            ((tea) this.b).setDisplayNameBytes(ui1Var);
            return this;
        }

        public b setLabels(int i, vg8 vg8Var) {
            e();
            ((tea) this.b).setLabels(i, vg8Var);
            return this;
        }

        public b setLaunchStage(vh8 vh8Var) {
            e();
            ((tea) this.b).setLaunchStage(vh8Var);
            return this;
        }

        public b setLaunchStageValue(int i) {
            e();
            ((tea) this.b).setLaunchStageValue(i);
            return this;
        }

        public b setMetadata(c cVar) {
            e();
            ((tea) this.b).setMetadata(cVar);
            return this;
        }

        public b setMetricKind(e eVar) {
            e();
            ((tea) this.b).setMetricKind(eVar);
            return this;
        }

        public b setMetricKindValue(int i) {
            e();
            ((tea) this.b).setMetricKindValue(i);
            return this;
        }

        public b setName(String str) {
            e();
            ((tea) this.b).setName(str);
            return this;
        }

        public b setNameBytes(ui1 ui1Var) {
            e();
            ((tea) this.b).setNameBytes(ui1Var);
            return this;
        }

        public b setType(String str) {
            e();
            ((tea) this.b).setType(str);
            return this;
        }

        public b setTypeBytes(ui1 ui1Var) {
            e();
            ((tea) this.b).setTypeBytes(ui1Var);
            return this;
        }

        public b setUnit(String str) {
            e();
            ((tea) this.b).setUnit(str);
            return this;
        }

        public b setUnitBytes(ui1 ui1Var) {
            e();
            ((tea) this.b).setUnitBytes(ui1Var);
            return this;
        }

        public b setValueType(f fVar) {
            e();
            ((tea) this.b).setValueType(fVar);
            return this;
        }

        public b setValueTypeValue(int i) {
            e();
            ((tea) this.b).setValueTypeValue(i);
            return this;
        }

        private b() {
            super(tea.DEFAULT_INSTANCE);
        }

        public b addLabels(int i, vg8 vg8Var) {
            e();
            ((tea) this.b).addLabels(i, vg8Var);
            return this;
        }

        public b setLabels(int i, vg8.b bVar) {
            e();
            ((tea) this.b).setLabels(i, bVar.build());
            return this;
        }

        public b setMetadata(c.a aVar) {
            e();
            ((tea) this.b).setMetadata(aVar.build());
            return this;
        }

        public b addLabels(vg8.b bVar) {
            e();
            ((tea) this.b).addLabels(bVar.build());
            return this;
        }

        public b addLabels(int i, vg8.b bVar) {
            e();
            ((tea) this.b).addLabels(i, bVar.build());
            return this;
        }
    }

    public static final class c extends nq6<c, a> implements d {
        private static final c DEFAULT_INSTANCE;
        public static final int INGEST_DELAY_FIELD_NUMBER = 3;
        public static final int LAUNCH_STAGE_FIELD_NUMBER = 1;
        private static volatile y0c<c> PARSER = null;
        public static final int SAMPLE_PERIOD_FIELD_NUMBER = 2;
        private int bitField0_;
        private cl4 ingestDelay_;
        private int launchStage_;
        private cl4 samplePeriod_;

        public static final class a extends nq6.b<c, a> implements d {
            public /* synthetic */ a(a aVar) {
                this();
            }

            public a clearIngestDelay() {
                e();
                ((c) this.b).clearIngestDelay();
                return this;
            }

            @Deprecated
            public a clearLaunchStage() {
                e();
                ((c) this.b).clearLaunchStage();
                return this;
            }

            public a clearSamplePeriod() {
                e();
                ((c) this.b).clearSamplePeriod();
                return this;
            }

            @Override // tea.d
            public cl4 getIngestDelay() {
                return ((c) this.b).getIngestDelay();
            }

            @Override // tea.d
            @Deprecated
            public vh8 getLaunchStage() {
                return ((c) this.b).getLaunchStage();
            }

            @Override // tea.d
            @Deprecated
            public int getLaunchStageValue() {
                return ((c) this.b).getLaunchStageValue();
            }

            @Override // tea.d
            public cl4 getSamplePeriod() {
                return ((c) this.b).getSamplePeriod();
            }

            @Override // tea.d
            public boolean hasIngestDelay() {
                return ((c) this.b).hasIngestDelay();
            }

            @Override // tea.d
            public boolean hasSamplePeriod() {
                return ((c) this.b).hasSamplePeriod();
            }

            public a mergeIngestDelay(cl4 cl4Var) {
                e();
                ((c) this.b).mergeIngestDelay(cl4Var);
                return this;
            }

            public a mergeSamplePeriod(cl4 cl4Var) {
                e();
                ((c) this.b).mergeSamplePeriod(cl4Var);
                return this;
            }

            public a setIngestDelay(cl4 cl4Var) {
                e();
                ((c) this.b).setIngestDelay(cl4Var);
                return this;
            }

            @Deprecated
            public a setLaunchStage(vh8 vh8Var) {
                e();
                ((c) this.b).setLaunchStage(vh8Var);
                return this;
            }

            @Deprecated
            public a setLaunchStageValue(int i) {
                e();
                ((c) this.b).setLaunchStageValue(i);
                return this;
            }

            public a setSamplePeriod(cl4 cl4Var) {
                e();
                ((c) this.b).setSamplePeriod(cl4Var);
                return this;
            }

            private a() {
                super(c.DEFAULT_INSTANCE);
            }

            public a setIngestDelay(cl4.b bVar) {
                e();
                ((c) this.b).setIngestDelay(bVar.build());
                return this;
            }

            public a setSamplePeriod(cl4.b bVar) {
                e();
                ((c) this.b).setSamplePeriod(bVar.build());
                return this;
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
        public void clearIngestDelay() {
            this.ingestDelay_ = null;
            this.bitField0_ &= -3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearLaunchStage() {
            this.launchStage_ = 0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSamplePeriod() {
            this.samplePeriod_ = null;
            this.bitField0_ &= -2;
        }

        public static c getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeIngestDelay(cl4 cl4Var) {
            cl4Var.getClass();
            cl4 cl4Var2 = this.ingestDelay_;
            if (cl4Var2 == null || cl4Var2 == cl4.getDefaultInstance()) {
                this.ingestDelay_ = cl4Var;
            } else {
                this.ingestDelay_ = cl4.newBuilder(this.ingestDelay_).mergeFrom(cl4Var).buildPartial();
            }
            this.bitField0_ |= 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void mergeSamplePeriod(cl4 cl4Var) {
            cl4Var.getClass();
            cl4 cl4Var2 = this.samplePeriod_;
            if (cl4Var2 == null || cl4Var2 == cl4.getDefaultInstance()) {
                this.samplePeriod_ = cl4Var;
            } else {
                this.samplePeriod_ = cl4.newBuilder(this.samplePeriod_).mergeFrom(cl4Var).buildPartial();
            }
            this.bitField0_ |= 1;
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
        public void setIngestDelay(cl4 cl4Var) {
            cl4Var.getClass();
            this.ingestDelay_ = cl4Var;
            this.bitField0_ |= 2;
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
        public void setSamplePeriod(cl4 cl4Var) {
            cl4Var.getClass();
            this.samplePeriod_ = cl4Var;
            this.bitField0_ |= 1;
        }

        @Override // tea.d
        public cl4 getIngestDelay() {
            cl4 cl4Var = this.ingestDelay_;
            return cl4Var == null ? cl4.getDefaultInstance() : cl4Var;
        }

        @Override // tea.d
        @Deprecated
        public vh8 getLaunchStage() {
            vh8 vh8VarForNumber = vh8.forNumber(this.launchStage_);
            return vh8VarForNumber == null ? vh8.UNRECOGNIZED : vh8VarForNumber;
        }

        @Override // tea.d
        @Deprecated
        public int getLaunchStageValue() {
            return this.launchStage_;
        }

        @Override // tea.d
        public cl4 getSamplePeriod() {
            cl4 cl4Var = this.samplePeriod_;
            return cl4Var == null ? cl4.getDefaultInstance() : cl4Var;
        }

        @Override // tea.d
        public boolean hasIngestDelay() {
            return (this.bitField0_ & 2) != 0;
        }

        @Override // tea.d
        public boolean hasSamplePeriod() {
            return (this.bitField0_ & 1) != 0;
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
                    return nq6.Q(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"bitField0_", "launchStage_", "samplePeriod_", "ingestDelay_"});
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
        cl4 getIngestDelay();

        @Deprecated
        vh8 getLaunchStage();

        @Deprecated
        int getLaunchStageValue();

        cl4 getSamplePeriod();

        boolean hasIngestDelay();

        boolean hasSamplePeriod();
    }

    public enum e implements cx7.d {
        METRIC_KIND_UNSPECIFIED(0),
        GAUGE(1),
        DELTA(2),
        CUMULATIVE(3),
        UNRECOGNIZED(-1);

        public static final int C = 1;
        public static final int F = 2;
        public static final int H = 3;
        public static final cx7.e<e> L = new a();
        public static final int m = 0;
        public final int a;

        public class a implements cx7.e<e> {
            @Override // cx7.e
            public e findValueByNumber(int i) {
                return e.forNumber(i);
            }
        }

        public static final class b implements cx7.f {
            public static final cx7.f a = new b();

            private b() {
            }

            @Override // cx7.f
            public boolean isInRange(int i) {
                return e.forNumber(i) != null;
            }
        }

        e(int i) {
            this.a = i;
        }

        public static e forNumber(int i) {
            if (i == 0) {
                return METRIC_KIND_UNSPECIFIED;
            }
            if (i == 1) {
                return GAUGE;
            }
            if (i == 2) {
                return DELTA;
            }
            if (i != 3) {
                return null;
            }
            return CUMULATIVE;
        }

        public static cx7.e<e> internalGetValueMap() {
            return L;
        }

        public static cx7.f internalGetVerifier() {
            return b.a;
        }

        @Override // cx7.d
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static e valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum f implements cx7.d {
        VALUE_TYPE_UNSPECIFIED(0),
        BOOL(1),
        INT64(2),
        DOUBLE(3),
        STRING(4),
        DISTRIBUTION(5),
        MONEY(6),
        UNRECOGNIZED(-1);

        public static final int H = 0;
        public static final int L = 1;
        public static final int M = 2;
        public static final int N = 3;
        public static final int Q = 4;
        public static final int X = 5;
        public static final int Y = 6;
        public static final cx7.e<f> Z = new a();
        public final int a;

        public class a implements cx7.e<f> {
            @Override // cx7.e
            public f findValueByNumber(int i) {
                return f.forNumber(i);
            }
        }

        public static final class b implements cx7.f {
            public static final cx7.f a = new b();

            private b() {
            }

            @Override // cx7.f
            public boolean isInRange(int i) {
                return f.forNumber(i) != null;
            }
        }

        f(int i) {
            this.a = i;
        }

        public static f forNumber(int i) {
            switch (i) {
                case 0:
                    return VALUE_TYPE_UNSPECIFIED;
                case 1:
                    return BOOL;
                case 2:
                    return INT64;
                case 3:
                    return DOUBLE;
                case 4:
                    return STRING;
                case 5:
                    return DISTRIBUTION;
                case 6:
                    return MONEY;
                default:
                    return null;
            }
        }

        public static cx7.e<f> internalGetValueMap() {
            return Z;
        }

        public static cx7.f internalGetVerifier() {
            return b.a;
        }

        @Override // cx7.d
        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.a;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        @Deprecated
        public static f valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        tea teaVar = new tea();
        DEFAULT_INSTANCE = teaVar;
        nq6.h0(tea.class, teaVar);
    }

    private tea() {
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
    public void clearMetadata() {
        this.metadata_ = null;
        this.bitField0_ &= -2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMetricKind() {
        this.metricKind_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = getDefaultInstance().getType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUnit() {
        this.unit_ = getDefaultInstance().getUnit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearValueType() {
        this.valueType_ = 0;
    }

    private void ensureLabelsIsMutable() {
        cx7.k<vg8> kVar = this.labels_;
        if (kVar.isModifiable()) {
            return;
        }
        this.labels_ = nq6.P(kVar);
    }

    public static tea getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeMetadata(c cVar) {
        cVar.getClass();
        c cVar2 = this.metadata_;
        if (cVar2 == null || cVar2 == c.getDefaultInstance()) {
            this.metadata_ = cVar;
        } else {
            this.metadata_ = c.newBuilder(this.metadata_).mergeFrom(cVar).buildPartial();
        }
        this.bitField0_ |= 1;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static tea parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (tea) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static tea parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (tea) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<tea> parser() {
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
    public void setMetadata(c cVar) {
        cVar.getClass();
        this.metadata_ = cVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMetricKind(e eVar) {
        this.metricKind_ = eVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMetricKindValue(int i) {
        this.metricKind_ = i;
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

    /* JADX INFO: Access modifiers changed from: private */
    public void setUnit(String str) {
        str.getClass();
        this.unit_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUnitBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.unit_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValueType(f fVar) {
        this.valueType_ = fVar.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setValueTypeValue(int i) {
        this.valueType_ = i;
    }

    @Override // defpackage.uea
    public String getDescription() {
        return this.description_;
    }

    @Override // defpackage.uea
    public ui1 getDescriptionBytes() {
        return ui1.copyFromUtf8(this.description_);
    }

    @Override // defpackage.uea
    public String getDisplayName() {
        return this.displayName_;
    }

    @Override // defpackage.uea
    public ui1 getDisplayNameBytes() {
        return ui1.copyFromUtf8(this.displayName_);
    }

    @Override // defpackage.uea
    public vg8 getLabels(int i) {
        return this.labels_.get(i);
    }

    @Override // defpackage.uea
    public int getLabelsCount() {
        return this.labels_.size();
    }

    @Override // defpackage.uea
    public List<vg8> getLabelsList() {
        return this.labels_;
    }

    public wg8 getLabelsOrBuilder(int i) {
        return this.labels_.get(i);
    }

    public List<? extends wg8> getLabelsOrBuilderList() {
        return this.labels_;
    }

    @Override // defpackage.uea
    public vh8 getLaunchStage() {
        vh8 vh8VarForNumber = vh8.forNumber(this.launchStage_);
        return vh8VarForNumber == null ? vh8.UNRECOGNIZED : vh8VarForNumber;
    }

    @Override // defpackage.uea
    public int getLaunchStageValue() {
        return this.launchStage_;
    }

    @Override // defpackage.uea
    public c getMetadata() {
        c cVar = this.metadata_;
        return cVar == null ? c.getDefaultInstance() : cVar;
    }

    @Override // defpackage.uea
    public e getMetricKind() {
        e eVarForNumber = e.forNumber(this.metricKind_);
        return eVarForNumber == null ? e.UNRECOGNIZED : eVarForNumber;
    }

    @Override // defpackage.uea
    public int getMetricKindValue() {
        return this.metricKind_;
    }

    @Override // defpackage.uea
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.uea
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.uea
    public String getType() {
        return this.type_;
    }

    @Override // defpackage.uea
    public ui1 getTypeBytes() {
        return ui1.copyFromUtf8(this.type_);
    }

    @Override // defpackage.uea
    public String getUnit() {
        return this.unit_;
    }

    @Override // defpackage.uea
    public ui1 getUnitBytes() {
        return ui1.copyFromUtf8(this.unit_);
    }

    @Override // defpackage.uea
    public f getValueType() {
        f fVarForNumber = f.forNumber(this.valueType_);
        return fVarForNumber == null ? f.UNRECOGNIZED : fVarForNumber;
    }

    @Override // defpackage.uea
    public int getValueTypeValue() {
        return this.valueType_;
    }

    @Override // defpackage.uea
    public boolean hasMetadata() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new tea();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\n\u0000\u0001\u0001\f\n\u0000\u0001\u0000\u0001Ȉ\u0002\u001b\u0003\f\u0004\f\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ\nဉ\u0000\f\f", new Object[]{"bitField0_", "name_", "labels_", vg8.class, "metricKind_", "valueType_", "unit_", "description_", "displayName_", "type_", "metadata_", "launchStage_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<tea> cVar = PARSER;
                if (cVar == null) {
                    synchronized (tea.class) {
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

    public static b newBuilder(tea teaVar) {
        return DEFAULT_INSTANCE.o(teaVar);
    }

    public static tea parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (tea) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static tea parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (tea) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static tea parseFrom(ui1 ui1Var) throws j18 {
        return (tea) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addLabels(int i, vg8 vg8Var) {
        vg8Var.getClass();
        ensureLabelsIsMutable();
        this.labels_.add(i, vg8Var);
    }

    public static tea parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (tea) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static tea parseFrom(byte[] bArr) throws j18 {
        return (tea) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static tea parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (tea) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static tea parseFrom(InputStream inputStream) throws IOException {
        return (tea) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static tea parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (tea) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static tea parseFrom(o42 o42Var) throws IOException {
        return (tea) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static tea parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (tea) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
