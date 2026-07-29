package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class ql4 extends pl4 {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[nl4.values().length];
            try {
                iArr[nl4.NANOSECONDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[nl4.MICROSECONDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[nl4.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[nl4.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[nl4.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[nl4.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[nl4.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    @dza
    @nxe(version = "1.5")
    public static final nl4 durationUnitByIsoChar(char c, boolean z) {
        if (!z) {
            if (c == 'D') {
                return nl4.DAYS;
            }
            throw new IllegalArgumentException("Invalid or unsupported duration ISO non-time unit: " + c);
        }
        if (c == 'H') {
            return nl4.HOURS;
        }
        if (c == 'M') {
            return nl4.MINUTES;
        }
        if (c == 'S') {
            return nl4.SECONDS;
        }
        throw new IllegalArgumentException("Invalid duration ISO time unit: " + c);
    }

    @dza
    @nxe(version = "1.5")
    public static final nl4 durationUnitByShortName(@dza String str) {
        t08.checkNotNullParameter(str, "shortName");
        int iHashCode = str.hashCode();
        if (iHashCode != 100) {
            if (iHashCode != 104) {
                if (iHashCode != 109) {
                    if (iHashCode != 115) {
                        if (iHashCode != 3494) {
                            if (iHashCode != 3525) {
                                if (iHashCode == 3742 && str.equals("us")) {
                                    return nl4.MICROSECONDS;
                                }
                            } else if (str.equals("ns")) {
                                return nl4.NANOSECONDS;
                            }
                        } else if (str.equals("ms")) {
                            return nl4.MILLISECONDS;
                        }
                    } else if (str.equals(w32.h)) {
                        return nl4.SECONDS;
                    }
                } else if (str.equals("m")) {
                    return nl4.MINUTES;
                }
            } else if (str.equals(w32.g)) {
                return nl4.HOURS;
            }
        } else if (str.equals("d")) {
            return nl4.DAYS;
        }
        throw new IllegalArgumentException("Unknown duration unit short name: " + str);
    }

    @dza
    @nxe(version = "1.3")
    public static final String shortName(@dza nl4 nl4Var) {
        t08.checkNotNullParameter(nl4Var, "<this>");
        switch (a.a[nl4Var.ordinal()]) {
            case 1:
                return "ns";
            case 2:
                return "us";
            case 3:
                return "ms";
            case 4:
                return w32.h;
            case 5:
                return "m";
            case 6:
                return w32.g;
            case 7:
                return "d";
            default:
                throw new IllegalStateException(("Unknown unit: " + nl4Var).toString());
        }
    }
}
