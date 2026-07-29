package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class pl4 {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            try {
                iArr[TimeUnit.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TimeUnit.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TimeUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TimeUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TimeUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TimeUnit.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    @nxe(version = "1.3")
    public static final double convertDurationUnit(double d, @dza nl4 nl4Var, @dza nl4 nl4Var2) {
        t08.checkNotNullParameter(nl4Var, "sourceUnit");
        t08.checkNotNullParameter(nl4Var2, "targetUnit");
        long jConvert = nl4Var2.getTimeUnit$kotlin_stdlib().convert(1L, nl4Var.getTimeUnit$kotlin_stdlib());
        return jConvert > 0 ? d * jConvert : d / nl4Var.getTimeUnit$kotlin_stdlib().convert(1L, nl4Var2.getTimeUnit$kotlin_stdlib());
    }

    @nxe(version = "1.5")
    public static final long convertDurationUnitOverflow(long j, @dza nl4 nl4Var, @dza nl4 nl4Var2) {
        t08.checkNotNullParameter(nl4Var, "sourceUnit");
        t08.checkNotNullParameter(nl4Var2, "targetUnit");
        return nl4Var2.getTimeUnit$kotlin_stdlib().convert(j, nl4Var.getTimeUnit$kotlin_stdlib());
    }

    @dza
    @noh(markerClass = {o65.class})
    @nxe(version = "1.8")
    public static final nl4 toDurationUnit(@dza TimeUnit timeUnit) {
        t08.checkNotNullParameter(timeUnit, "<this>");
        switch (a.a[timeUnit.ordinal()]) {
            case 1:
                return nl4.NANOSECONDS;
            case 2:
                return nl4.MICROSECONDS;
            case 3:
                return nl4.MILLISECONDS;
            case 4:
                return nl4.SECONDS;
            case 5:
                return nl4.MINUTES;
            case 6:
                return nl4.HOURS;
            case 7:
                return nl4.DAYS;
            default:
                throw new ixa();
        }
    }

    @dza
    @noh(markerClass = {o65.class})
    @nxe(version = "1.8")
    public static final TimeUnit toTimeUnit(@dza nl4 nl4Var) {
        t08.checkNotNullParameter(nl4Var, "<this>");
        return nl4Var.getTimeUnit$kotlin_stdlib();
    }

    @nxe(version = "1.5")
    public static final long convertDurationUnit(long j, @dza nl4 nl4Var, @dza nl4 nl4Var2) {
        t08.checkNotNullParameter(nl4Var, "sourceUnit");
        t08.checkNotNullParameter(nl4Var2, "targetUnit");
        return nl4Var2.getTimeUnit$kotlin_stdlib().convert(j, nl4Var.getTimeUnit$kotlin_stdlib());
    }
}
