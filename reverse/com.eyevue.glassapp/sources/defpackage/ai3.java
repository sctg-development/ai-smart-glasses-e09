package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public final class ai3 extends nq6<ai3, b> implements bi3 {
    public static final int DAY_FIELD_NUMBER = 3;
    private static final ai3 DEFAULT_INSTANCE;
    public static final int HOURS_FIELD_NUMBER = 4;
    public static final int MINUTES_FIELD_NUMBER = 5;
    public static final int MONTH_FIELD_NUMBER = 2;
    public static final int NANOS_FIELD_NUMBER = 7;
    private static volatile y0c<ai3> PARSER = null;
    public static final int SECONDS_FIELD_NUMBER = 6;
    public static final int TIME_ZONE_FIELD_NUMBER = 9;
    public static final int UTC_OFFSET_FIELD_NUMBER = 8;
    public static final int YEAR_FIELD_NUMBER = 1;
    private int day_;
    private int hours_;
    private int minutes_;
    private int month_;
    private int nanos_;
    private int seconds_;
    private int timeOffsetCase_ = 0;
    private Object timeOffset_;
    private int year_;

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

    public static final class b extends nq6.b<ai3, b> implements bi3 {
        public /* synthetic */ b(a aVar) {
            this();
        }

        public b clearDay() {
            e();
            ((ai3) this.b).clearDay();
            return this;
        }

        public b clearHours() {
            e();
            ((ai3) this.b).clearHours();
            return this;
        }

        public b clearMinutes() {
            e();
            ((ai3) this.b).clearMinutes();
            return this;
        }

        public b clearMonth() {
            e();
            ((ai3) this.b).clearMonth();
            return this;
        }

        public b clearNanos() {
            e();
            ((ai3) this.b).clearNanos();
            return this;
        }

        public b clearSeconds() {
            e();
            ((ai3) this.b).clearSeconds();
            return this;
        }

        public b clearTimeOffset() {
            e();
            ((ai3) this.b).clearTimeOffset();
            return this;
        }

        public b clearTimeZone() {
            e();
            ((ai3) this.b).clearTimeZone();
            return this;
        }

        public b clearUtcOffset() {
            e();
            ((ai3) this.b).clearUtcOffset();
            return this;
        }

        public b clearYear() {
            e();
            ((ai3) this.b).clearYear();
            return this;
        }

        @Override // defpackage.bi3
        public int getDay() {
            return ((ai3) this.b).getDay();
        }

        @Override // defpackage.bi3
        public int getHours() {
            return ((ai3) this.b).getHours();
        }

        @Override // defpackage.bi3
        public int getMinutes() {
            return ((ai3) this.b).getMinutes();
        }

        @Override // defpackage.bi3
        public int getMonth() {
            return ((ai3) this.b).getMonth();
        }

        @Override // defpackage.bi3
        public int getNanos() {
            return ((ai3) this.b).getNanos();
        }

        @Override // defpackage.bi3
        public int getSeconds() {
            return ((ai3) this.b).getSeconds();
        }

        @Override // defpackage.bi3
        public c getTimeOffsetCase() {
            return ((ai3) this.b).getTimeOffsetCase();
        }

        @Override // defpackage.bi3
        public ybg getTimeZone() {
            return ((ai3) this.b).getTimeZone();
        }

        @Override // defpackage.bi3
        public cl4 getUtcOffset() {
            return ((ai3) this.b).getUtcOffset();
        }

        @Override // defpackage.bi3
        public int getYear() {
            return ((ai3) this.b).getYear();
        }

        @Override // defpackage.bi3
        public boolean hasTimeZone() {
            return ((ai3) this.b).hasTimeZone();
        }

        @Override // defpackage.bi3
        public boolean hasUtcOffset() {
            return ((ai3) this.b).hasUtcOffset();
        }

        public b mergeTimeZone(ybg ybgVar) {
            e();
            ((ai3) this.b).mergeTimeZone(ybgVar);
            return this;
        }

        public b mergeUtcOffset(cl4 cl4Var) {
            e();
            ((ai3) this.b).mergeUtcOffset(cl4Var);
            return this;
        }

        public b setDay(int i) {
            e();
            ((ai3) this.b).setDay(i);
            return this;
        }

        public b setHours(int i) {
            e();
            ((ai3) this.b).setHours(i);
            return this;
        }

        public b setMinutes(int i) {
            e();
            ((ai3) this.b).setMinutes(i);
            return this;
        }

        public b setMonth(int i) {
            e();
            ((ai3) this.b).setMonth(i);
            return this;
        }

        public b setNanos(int i) {
            e();
            ((ai3) this.b).setNanos(i);
            return this;
        }

        public b setSeconds(int i) {
            e();
            ((ai3) this.b).setSeconds(i);
            return this;
        }

        public b setTimeZone(ybg ybgVar) {
            e();
            ((ai3) this.b).setTimeZone(ybgVar);
            return this;
        }

        public b setUtcOffset(cl4 cl4Var) {
            e();
            ((ai3) this.b).setUtcOffset(cl4Var);
            return this;
        }

        public b setYear(int i) {
            e();
            ((ai3) this.b).setYear(i);
            return this;
        }

        private b() {
            super(ai3.DEFAULT_INSTANCE);
        }

        public b setTimeZone(ybg.b bVar) {
            e();
            ((ai3) this.b).setTimeZone(bVar.build());
            return this;
        }

        public b setUtcOffset(cl4.b bVar) {
            e();
            ((ai3) this.b).setUtcOffset(bVar.build());
            return this;
        }
    }

    public enum c {
        UTC_OFFSET(8),
        TIME_ZONE(9),
        TIMEOFFSET_NOT_SET(0);

        public final int a;

        c(int i) {
            this.a = i;
        }

        public static c forNumber(int i) {
            if (i == 0) {
                return TIMEOFFSET_NOT_SET;
            }
            if (i == 8) {
                return UTC_OFFSET;
            }
            if (i != 9) {
                return null;
            }
            return TIME_ZONE;
        }

        public int getNumber() {
            return this.a;
        }

        @Deprecated
        public static c valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        ai3 ai3Var = new ai3();
        DEFAULT_INSTANCE = ai3Var;
        nq6.h0(ai3.class, ai3Var);
    }

    private ai3() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearDay() {
        this.day_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHours() {
        this.hours_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMinutes() {
        this.minutes_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMonth() {
        this.month_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearNanos() {
        this.nanos_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSeconds() {
        this.seconds_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTimeOffset() {
        this.timeOffsetCase_ = 0;
        this.timeOffset_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTimeZone() {
        if (this.timeOffsetCase_ == 9) {
            this.timeOffsetCase_ = 0;
            this.timeOffset_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUtcOffset() {
        if (this.timeOffsetCase_ == 8) {
            this.timeOffsetCase_ = 0;
            this.timeOffset_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearYear() {
        this.year_ = 0;
    }

    public static ai3 getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeTimeZone(ybg ybgVar) {
        ybgVar.getClass();
        if (this.timeOffsetCase_ != 9 || this.timeOffset_ == ybg.getDefaultInstance()) {
            this.timeOffset_ = ybgVar;
        } else {
            this.timeOffset_ = ybg.newBuilder((ybg) this.timeOffset_).mergeFrom(ybgVar).buildPartial();
        }
        this.timeOffsetCase_ = 9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeUtcOffset(cl4 cl4Var) {
        cl4Var.getClass();
        if (this.timeOffsetCase_ != 8 || this.timeOffset_ == cl4.getDefaultInstance()) {
            this.timeOffset_ = cl4Var;
        } else {
            this.timeOffset_ = cl4.newBuilder((cl4) this.timeOffset_).mergeFrom(cl4Var).buildPartial();
        }
        this.timeOffsetCase_ = 8;
    }

    public static b newBuilder() {
        return DEFAULT_INSTANCE.n();
    }

    public static ai3 parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (ai3) nq6.S(DEFAULT_INSTANCE, inputStream);
    }

    public static ai3 parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (ai3) nq6.a0(DEFAULT_INSTANCE, byteBuffer);
    }

    public static y0c<ai3> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDay(int i) {
        this.day_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHours(int i) {
        this.hours_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMinutes(int i) {
        this.minutes_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMonth(int i) {
        this.month_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNanos(int i) {
        this.nanos_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSeconds(int i) {
        this.seconds_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimeZone(ybg ybgVar) {
        ybgVar.getClass();
        this.timeOffset_ = ybgVar;
        this.timeOffsetCase_ = 9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUtcOffset(cl4 cl4Var) {
        cl4Var.getClass();
        this.timeOffset_ = cl4Var;
        this.timeOffsetCase_ = 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setYear(int i) {
        this.year_ = i;
    }

    @Override // defpackage.bi3
    public int getDay() {
        return this.day_;
    }

    @Override // defpackage.bi3
    public int getHours() {
        return this.hours_;
    }

    @Override // defpackage.bi3
    public int getMinutes() {
        return this.minutes_;
    }

    @Override // defpackage.bi3
    public int getMonth() {
        return this.month_;
    }

    @Override // defpackage.bi3
    public int getNanos() {
        return this.nanos_;
    }

    @Override // defpackage.bi3
    public int getSeconds() {
        return this.seconds_;
    }

    @Override // defpackage.bi3
    public c getTimeOffsetCase() {
        return c.forNumber(this.timeOffsetCase_);
    }

    @Override // defpackage.bi3
    public ybg getTimeZone() {
        return this.timeOffsetCase_ == 9 ? (ybg) this.timeOffset_ : ybg.getDefaultInstance();
    }

    @Override // defpackage.bi3
    public cl4 getUtcOffset() {
        return this.timeOffsetCase_ == 8 ? (cl4) this.timeOffset_ : cl4.getDefaultInstance();
    }

    @Override // defpackage.bi3
    public int getYear() {
        return this.year_;
    }

    @Override // defpackage.bi3
    public boolean hasTimeZone() {
        return this.timeOffsetCase_ == 9;
    }

    @Override // defpackage.bi3
    public boolean hasUtcOffset() {
        return this.timeOffsetCase_ == 8;
    }

    @Override // defpackage.nq6
    public final Object r(nq6.i iVar, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[iVar.ordinal()]) {
            case 1:
                return new ai3();
            case 2:
                return new b(aVar);
            case 3:
                return nq6.Q(DEFAULT_INSTANCE, "\u0000\t\u0001\u0000\u0001\t\t\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004\u0004\u0004\u0005\u0004\u0006\u0004\u0007\u0004\b<\u0000\t<\u0000", new Object[]{"timeOffset_", "timeOffsetCase_", "year_", "month_", "day_", "hours_", "minutes_", "seconds_", "nanos_", cl4.class, ybg.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                y0c<ai3> cVar = PARSER;
                if (cVar == null) {
                    synchronized (ai3.class) {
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

    public static b newBuilder(ai3 ai3Var) {
        return DEFAULT_INSTANCE.o(ai3Var);
    }

    public static ai3 parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ai3) nq6.T(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ai3 parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        return (ai3) nq6.b0(DEFAULT_INSTANCE, byteBuffer, r75Var);
    }

    public static ai3 parseFrom(ui1 ui1Var) throws j18 {
        return (ai3) nq6.U(DEFAULT_INSTANCE, ui1Var);
    }

    public static ai3 parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (ai3) nq6.V(DEFAULT_INSTANCE, ui1Var, r75Var);
    }

    public static ai3 parseFrom(byte[] bArr) throws j18 {
        return (ai3) nq6.c0(DEFAULT_INSTANCE, bArr);
    }

    public static ai3 parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (ai3) nq6.d0(DEFAULT_INSTANCE, bArr, r75Var);
    }

    public static ai3 parseFrom(InputStream inputStream) throws IOException {
        return (ai3) nq6.Y(DEFAULT_INSTANCE, inputStream);
    }

    public static ai3 parseFrom(InputStream inputStream, r75 r75Var) throws IOException {
        return (ai3) nq6.Z(DEFAULT_INSTANCE, inputStream, r75Var);
    }

    public static ai3 parseFrom(o42 o42Var) throws IOException {
        return (ai3) nq6.W(DEFAULT_INSTANCE, o42Var);
    }

    public static ai3 parseFrom(o42 o42Var, r75 r75Var) throws IOException {
        return (ai3) nq6.X(DEFAULT_INSTANCE, o42Var, r75Var);
    }
}
