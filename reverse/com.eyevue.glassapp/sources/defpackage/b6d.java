package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class b6d extends nq6<b6d, b> implements c6d {
    private static final b6d DEFAULT_INSTANCE;
    public static final int DEFAULT_LIMIT_FIELD_NUMBER = 3;
    public static final int DESCRIPTION_FIELD_NUMBER = 2;
    public static final int DISPLAY_NAME_FIELD_NUMBER = 12;
    public static final int DURATION_FIELD_NUMBER = 5;
    public static final int FREE_TIER_FIELD_NUMBER = 7;
    public static final int MAX_LIMIT_FIELD_NUMBER = 4;
    public static final int METRIC_FIELD_NUMBER = 8;
    public static final int NAME_FIELD_NUMBER = 6;
    private static volatile y0c<b6d> PARSER = null;
    public static final int UNIT_FIELD_NUMBER = 9;
    public static final int VALUES_FIELD_NUMBER = 10;
    private long defaultLimit_;
    private long freeTier_;
    private long maxLimit_;
    private lf9<String, Long> values_ = lf9.emptyMapField();
    private String name_ = "";
    private String description_ = "";
    private String duration_ = "";
    private String metric_ = "";
    private String unit_ = "";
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

    public static final class b extends nq6.b<b6d, b> implements c6d {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearDefaultLimit() {
            e();
            ((b6d) this.b).clearDefaultLimit();
            return this;
        }

        public b clearDescription() {
            e();
            ((b6d) this.b).clearDescription();
            return this;
        }

        public b clearDisplayName() {
            e();
            ((b6d) this.b).clearDisplayName();
            return this;
        }

        public b clearDuration() {
            e();
            ((b6d) this.b).clearDuration();
            return this;
        }

        public b clearFreeTier() {
            e();
            ((b6d) this.b).clearFreeTier();
            return this;
        }

        public b clearMaxLimit() {
            e();
            ((b6d) this.b).clearMaxLimit();
            return this;
        }

        public b clearMetric() {
            e();
            ((b6d) this.b).clearMetric();
            return this;
        }

        public b clearName() {
            e();
            ((b6d) this.b).clearName();
            return this;
        }

        public b clearUnit() {
            e();
            ((b6d) this.b).clearUnit();
            return this;
        }

        public b clearValues() {
            e();
            ((b6d) this.b).getMutableValuesMap().clear();
            return this;
        }

        @Override // defpackage.c6d
        public boolean containsValues(String str) {
            str.getClass();
            return ((b6d) this.b).getValuesMap().containsKey(str);
        }

        @Override // defpackage.c6d
        public long getDefaultLimit() {
            return ((b6d) this.b).getDefaultLimit();
        }

        @Override // defpackage.c6d
        public String getDescription() {
            return ((b6d) this.b).getDescription();
        }

        @Override // defpackage.c6d
        public ui1 getDescriptionBytes() {
            return ((b6d) this.b).getDescriptionBytes();
        }

        @Override // defpackage.c6d
        public String getDisplayName() {
            return ((b6d) this.b).getDisplayName();
        }

        @Override // defpackage.c6d
        public ui1 getDisplayNameBytes() {
            return ((b6d) this.b).getDisplayNameBytes();
        }

        @Override // defpackage.c6d
        public String getDuration() {
            return ((b6d) this.b).getDuration();
        }

        @Override // defpackage.c6d
        public ui1 getDurationBytes() {
            return ((b6d) this.b).getDurationBytes();
        }

        @Override // defpackage.c6d
        public long getFreeTier() {
            return ((b6d) this.b).getFreeTier();
        }

        @Override // defpackage.c6d
        public long getMaxLimit() {
            return ((b6d) this.b).getMaxLimit();
        }

        @Override // defpackage.c6d
        public String getMetric() {
            return ((b6d) this.b).getMetric();
        }

        @Override // defpackage.c6d
        public ui1 getMetricBytes() {
            return ((b6d) this.b).getMetricBytes();
        }

        @Override // defpackage.c6d
        public String getName() {
            return ((b6d) this.b).getName();
        }

        @Override // defpackage.c6d
        public ui1 getNameBytes() {
            return ((b6d) this.b).getNameBytes();
        }

        @Override // defpackage.c6d
        public String getUnit() {
            return ((b6d) this.b).getUnit();
        }

        @Override // defpackage.c6d
        public ui1 getUnitBytes() {
            return ((b6d) this.b).getUnitBytes();
        }

        @Override // defpackage.c6d
        @Deprecated
        public Map<String, Long> getValues() {
            return getValuesMap();
        }

        @Override // defpackage.c6d
        public int getValuesCount() {
            return ((b6d) this.b).getValuesMap().size();
        }

        @Override // defpackage.c6d
        public Map<String, Long> getValuesMap() {
            return Collections.unmodifiableMap(((b6d) this.b).getValuesMap());
        }

        @Override // defpackage.c6d
        public long getValuesOrDefault(String str, long j) {
            str.getClass();
            Map<String, Long> valuesMap = ((b6d) this.b).getValuesMap();
            return valuesMap.containsKey(str) ? valuesMap.get(str).longValue() : j;
        }

        @Override // defpackage.c6d
        public long getValuesOrThrow(String str) {
            str.getClass();
            Map<String, Long> valuesMap = ((b6d) this.b).getValuesMap();
            if (valuesMap.containsKey(str)) {
                return valuesMap.get(str).longValue();
            }
            throw new IllegalArgumentException();
        }

        public b putAllValues(Map<String, Long> map) {
            e();
            ((b6d) this.b).getMutableValuesMap().putAll(map);
            return this;
        }

        public b putValues(String str, long j) {
            str.getClass();
            e();
            ((b6d) this.b).getMutableValuesMap().put(str, Long.valueOf(j));
            return this;
        }

        public b removeValues(String str) {
            str.getClass();
            e();
            ((b6d) this.b).getMutableValuesMap().remove(str);
            return this;
        }

        public b setDefaultLimit(long j) {
            e();
            ((b6d) this.b).setDefaultLimit(j);
            return this;
        }

        public b setDescription(String str) {
            e();
            ((b6d) this.b).setDescription(str);
            return this;
        }

        public b setDescriptionBytes(ui1 ui1Var) {
            e();
            ((b6d) this.b).setDescriptionBytes(ui1Var);
            return this;
        }

        public b setDisplayName(String str) {
            e();
            ((b6d) this.b).setDisplayName(str);
            return this;
        }

        public b setDisplayNameBytes(ui1 ui1Var) {
            e();
            ((b6d) this.b).setDisplayNameBytes(ui1Var);
            return this;
        }

        public b setDuration(String str) {
            e();
            ((b6d) this.b).setDuration(str);
            return this;
        }

        public b setDurationBytes(ui1 ui1Var) {
            e();
            ((b6d) this.b).setDurationBytes(ui1Var);
            return this;
        }

        public b setFreeTier(long j) {
            e();
            ((b6d) this.b).setFreeTier(j);
            return this;
        }

        public b setMaxLimit(long j) {
            e();
            ((b6d) this.b).setMaxLimit(j);
            return this;
        }

        public b setMetric(String str) {
            e();
            ((b6d) this.b).setMetric(str);
            return this;
        }

        public b setMetricBytes(ui1 ui1Var) {
            e();
            ((b6d) this.b).setMetricBytes(ui1Var);
            return this;
        }

        public b setName(String str) {
            e();
            ((b6d) this.b).setName(str);
            return this;
        }

        public b setNameBytes(ui1 ui1Var) {
            e();
            ((b6d) this.b).setNameBytes(ui1Var);
            return this;
        }

        public b setUnit(String str) {
            e();
            ((b6d) this.b).setUnit(str);
            return this;
        }

        public b setUnitBytes(ui1 ui1Var) {
            e();
            ((b6d) this.b).setUnitBytes(ui1Var);
            return this;
        }

        private b() {
            super(b6d.DEFAULT_INSTANCE);
        }
    }

    public static final class c {
        public static final hf9<String, Long> a = hf9.newDefaultInstance(kwh.b.L, "", kwh.b.e, 0L);

        private c() {
        }
    }

    static {
        b6d b6dVar = new b6d();
        DEFAULT_INSTANCE = b6dVar;
        nq6.h0(b6d.class, b6dVar);
    }

    private b6d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDefaultLimit() {
        this.defaultLimit_ = 0L;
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
    public void clearDuration() {
        this.duration_ = getDefaultInstance().getDuration();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFreeTier() {
        this.freeTier_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMaxLimit() {
        this.maxLimit_ = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMetric() {
        this.metric_ = getDefaultInstance().getMetric();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearName() {
        this.name_ = getDefaultInstance().getName();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUnit() {
        this.unit_ = getDefaultInstance().getUnit();
    }

    public static b6d getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Long> getMutableValuesMap() {
        return internalGetMutableValues();
    }

    private lf9<String, Long> internalGetMutableValues() {
        if (!this.values_.isMutable()) {
            this.values_ = this.values_.mutableCopy();
        }
        return this.values_;
    }

    private lf9<String, Long> internalGetValues() {
        return this.values_;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static b6d parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (b6d) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static b6d parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (b6d) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<b6d> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDefaultLimit(long j) {
        this.defaultLimit_ = j;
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
    public void setDuration(String str) {
        str.getClass();
        this.duration_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDurationBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.duration_ = ui1Var.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFreeTier(long j) {
        this.freeTier_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMaxLimit(long j) {
        this.maxLimit_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMetric(String str) {
        str.getClass();
        this.metric_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMetricBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.metric_ = ui1Var.toStringUtf8();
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
    public void setUnit(String str) {
        str.getClass();
        this.unit_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUnitBytes(ui1 ui1Var) {
        e3.c(ui1Var);
        this.unit_ = ui1Var.toStringUtf8();
    }

    @Override // defpackage.c6d
    public boolean containsValues(String str) {
        str.getClass();
        return internalGetValues().containsKey(str);
    }

    @Override // defpackage.c6d
    public long getDefaultLimit() {
        return this.defaultLimit_;
    }

    @Override // defpackage.c6d
    public String getDescription() {
        return this.description_;
    }

    @Override // defpackage.c6d
    public ui1 getDescriptionBytes() {
        return ui1.copyFromUtf8(this.description_);
    }

    @Override // defpackage.c6d
    public String getDisplayName() {
        return this.displayName_;
    }

    @Override // defpackage.c6d
    public ui1 getDisplayNameBytes() {
        return ui1.copyFromUtf8(this.displayName_);
    }

    @Override // defpackage.c6d
    public String getDuration() {
        return this.duration_;
    }

    @Override // defpackage.c6d
    public ui1 getDurationBytes() {
        return ui1.copyFromUtf8(this.duration_);
    }

    @Override // defpackage.c6d
    public long getFreeTier() {
        return this.freeTier_;
    }

    @Override // defpackage.c6d
    public long getMaxLimit() {
        return this.maxLimit_;
    }

    @Override // defpackage.c6d
    public String getMetric() {
        return this.metric_;
    }

    @Override // defpackage.c6d
    public ui1 getMetricBytes() {
        return ui1.copyFromUtf8(this.metric_);
    }

    @Override // defpackage.c6d
    public String getName() {
        return this.name_;
    }

    @Override // defpackage.c6d
    public ui1 getNameBytes() {
        return ui1.copyFromUtf8(this.name_);
    }

    @Override // defpackage.c6d
    public String getUnit() {
        return this.unit_;
    }

    @Override // defpackage.c6d
    public ui1 getUnitBytes() {
        return ui1.copyFromUtf8(this.unit_);
    }

    @Override // defpackage.c6d
    @Deprecated
    public Map<String, Long> getValues() {
        return getValuesMap();
    }

    @Override // defpackage.c6d
    public int getValuesCount() {
        return internalGetValues().size();
    }

    @Override // defpackage.c6d
    public Map<String, Long> getValuesMap() {
        return Collections.unmodifiableMap(internalGetValues());
    }

    @Override // defpackage.c6d
    public long getValuesOrDefault(String str, long j) {
        str.getClass();
        lf9<String, Long> lf9VarInternalGetValues = internalGetValues();
        return lf9VarInternalGetValues.containsKey(str) ? lf9VarInternalGetValues.get(str).longValue() : j;
    }

    @Override // defpackage.c6d
    public long getValuesOrThrow(String str) {
        str.getClass();
        lf9<String, Long> lf9VarInternalGetValues = internalGetValues();
        if (lf9VarInternalGetValues.containsKey(str)) {
            return lf9VarInternalGetValues.get(str).longValue();
        }
        throw new IllegalArgumentException();
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new b6d();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\n\u0000\u0000\u0002\f\n\u0001\u0000\u0000\u0002Ȉ\u0003\u0002\u0004\u0002\u0005Ȉ\u0006Ȉ\u0007\u0002\bȈ\tȈ\n2\fȈ", new Object[]{"description_", "defaultLimit_", "maxLimit_", "duration_", "name_", "freeTier_", "metric_", "unit_", "values_", c.a, "displayName_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<b6d> cVar = PARSER;
                if (cVar == null) {
                    synchronized (b6d.class) {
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

    public static b newBuilder(b6d b6dVar) {
        return DEFAULT_INSTANCE.o(b6dVar);
    }

    public static b6d parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (b6d) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static b6d parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (b6d) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static b6d parseFrom(ui1 ui1Var) throws j18 {
        return (b6d) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static b6d parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (b6d) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static b6d parseFrom(byte[] bArr) throws j18 {
        return (b6d) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static b6d parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (b6d) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static b6d parseFrom(InputStream inputStream) throws IOException {
        return (b6d) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static b6d parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (b6d) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static b6d parseFrom(o42 o42Var) throws IOException {
        return (b6d) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static b6d parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (b6d) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
