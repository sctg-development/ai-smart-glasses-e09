package defpackage;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public final class adf {
    public static final String k = "SsaStyle";
    public static final int l = -1;
    public static final int m = 1;
    public static final int n = 2;
    public static final int o = 3;
    public static final int p = 4;
    public static final int q = 5;
    public static final int r = 6;
    public static final int s = 7;
    public static final int t = 8;
    public static final int u = 9;
    public static final int v = -1;
    public static final int w = 1;
    public static final int x = 3;
    public final String a;
    public final int b;

    @m92
    @l1b
    public final Integer c;

    @m92
    @l1b
    public final Integer d;
    public final float e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final int j;

    public static final class a {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final int i;
        public final int j;
        public final int k;

        private a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i6;
            this.g = i7;
            this.h = i8;
            this.i = i9;
            this.j = i10;
            this.k = i11;
        }

        @l1b
        public static a fromFormatLine(String str) {
            String[] strArrSplit = TextUtils.split(str.substring(7), ",");
            int i = -1;
            int i2 = -1;
            int i3 = -1;
            int i4 = -1;
            int i5 = -1;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            for (int i11 = 0; i11 < strArrSplit.length; i11++) {
                String lowerCase = e80.toLowerCase(strArrSplit[i11].trim());
                lowerCase.hashCode();
                switch (lowerCase) {
                    case "italic":
                        i7 = i11;
                        break;
                    case "underline":
                        i8 = i11;
                        break;
                    case "strikeout":
                        i9 = i11;
                        break;
                    case "primarycolour":
                        i3 = i11;
                        break;
                    case "bold":
                        i6 = i11;
                        break;
                    case "name":
                        i = i11;
                        break;
                    case "fontsize":
                        i5 = i11;
                        break;
                    case "borderstyle":
                        i10 = i11;
                        break;
                    case "alignment":
                        i2 = i11;
                        break;
                    case "outlinecolour":
                        i4 = i11;
                        break;
                }
            }
            if (i != -1) {
                return new a(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, strArrSplit.length);
            }
            return null;
        }
    }

    public static final class b {
        public static final String c = "SsaStyle.Overrides";
        public static final Pattern d = Pattern.compile("\\{([^}]*)\\}");
        public static final String e = "\\s*\\d+(?:\\.\\d+)?\\s*";
        public static final Pattern f = Pattern.compile(x8h.formatInvariant("\\\\pos\\((%1$s),(%1$s)\\)", e));
        public static final Pattern g = Pattern.compile(x8h.formatInvariant("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", e));
        public static final Pattern h = Pattern.compile("\\\\an(\\d+)");
        public final int a;

        @l1b
        public final PointF b;

        private b(int i, @l1b PointF pointF) {
            this.a = i;
            this.b = pointF;
        }

        private static int parseAlignmentOverride(String str) {
            Matcher matcher = h.matcher(str);
            if (matcher.find()) {
                return adf.parseAlignment((String) r80.checkNotNull(matcher.group(1)));
            }
            return -1;
        }

        public static b parseFromDialogue(String str) {
            Matcher matcher = d.matcher(str);
            PointF pointF = null;
            int i = -1;
            while (matcher.find()) {
                String str2 = (String) r80.checkNotNull(matcher.group(1));
                try {
                    PointF position = parsePosition(str2);
                    if (position != null) {
                        pointF = position;
                    }
                } catch (RuntimeException unused) {
                }
                try {
                    int alignmentOverride = parseAlignmentOverride(str2);
                    if (alignmentOverride != -1) {
                        i = alignmentOverride;
                    }
                } catch (RuntimeException unused2) {
                }
            }
            return new b(i, pointF);
        }

        @l1b
        private static PointF parsePosition(String str) {
            String strGroup;
            String strGroup2;
            Matcher matcher = f.matcher(str);
            Matcher matcher2 = g.matcher(str);
            boolean zFind = matcher.find();
            boolean zFind2 = matcher2.find();
            if (zFind) {
                if (zFind2) {
                    q49.i(c, "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + str + "'");
                }
                strGroup = matcher.group(1);
                strGroup2 = matcher.group(2);
            } else {
                if (!zFind2) {
                    return null;
                }
                strGroup = matcher2.group(1);
                strGroup2 = matcher2.group(2);
            }
            return new PointF(Float.parseFloat(((String) r80.checkNotNull(strGroup)).trim()), Float.parseFloat(((String) r80.checkNotNull(strGroup2)).trim()));
        }

        public static String stripStyleOverrides(String str) {
            return d.matcher(str).replaceAll("");
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    private adf(String str, int i, @m92 @l1b Integer num, @m92 @l1b Integer num2, float f, boolean z, boolean z2, boolean z3, boolean z4, int i2) {
        this.a = str;
        this.b = i;
        this.c = num;
        this.d = num2;
        this.e = f;
        this.f = z;
        this.g = z2;
        this.h = z3;
        this.i = z4;
        this.j = i2;
    }

    @l1b
    public static adf fromStyleLine(String str, a aVar) {
        r80.checkArgument(str.startsWith(zcf.k));
        String[] strArrSplit = TextUtils.split(str.substring(6), ",");
        int length = strArrSplit.length;
        int i = aVar.k;
        if (length != i) {
            q49.w(k, x8h.formatInvariant("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", Integer.valueOf(i), Integer.valueOf(strArrSplit.length), str));
            return null;
        }
        try {
            String strTrim = strArrSplit[aVar.a].trim();
            int i2 = aVar.b;
            int alignment = i2 != -1 ? parseAlignment(strArrSplit[i2].trim()) : -1;
            int i3 = aVar.c;
            Integer color = i3 != -1 ? parseColor(strArrSplit[i3].trim()) : null;
            int i4 = aVar.d;
            Integer color2 = i4 != -1 ? parseColor(strArrSplit[i4].trim()) : null;
            int i5 = aVar.e;
            float fontSize = i5 != -1 ? parseFontSize(strArrSplit[i5].trim()) : -3.4028235E38f;
            int i6 = aVar.f;
            boolean z = i6 != -1 && parseBooleanValue(strArrSplit[i6].trim());
            int i7 = aVar.g;
            boolean z2 = i7 != -1 && parseBooleanValue(strArrSplit[i7].trim());
            int i8 = aVar.h;
            boolean z3 = i8 != -1 && parseBooleanValue(strArrSplit[i8].trim());
            int i9 = aVar.i;
            boolean z4 = i9 != -1 && parseBooleanValue(strArrSplit[i9].trim());
            int i10 = aVar.j;
            return new adf(strTrim, alignment, color, color2, fontSize, z, z2, z3, z4, i10 != -1 ? parseBorderStyle(strArrSplit[i10].trim()) : -1);
        } catch (RuntimeException e) {
            q49.w(k, "Skipping malformed 'Style:' line: '" + str + "'", e);
            return null;
        }
    }

    private static boolean isValidAlignment(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return true;
            default:
                return false;
        }
    }

    private static boolean isValidBorderStyle(int i) {
        return i == 1 || i == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int parseAlignment(String str) {
        try {
            int i = Integer.parseInt(str.trim());
            if (isValidAlignment(i)) {
                return i;
            }
        } catch (NumberFormatException unused) {
        }
        q49.w(k, "Ignoring unknown alignment: " + str);
        return -1;
    }

    private static boolean parseBooleanValue(String str) {
        try {
            int i = Integer.parseInt(str);
            return i == 1 || i == -1;
        } catch (NumberFormatException e) {
            q49.w(k, "Failed to parse boolean value: '" + str + "'", e);
            return false;
        }
    }

    private static int parseBorderStyle(String str) {
        try {
            int i = Integer.parseInt(str.trim());
            if (isValidBorderStyle(i)) {
                return i;
            }
        } catch (NumberFormatException unused) {
        }
        q49.w(k, "Ignoring unknown BorderStyle: " + str);
        return -1;
    }

    @m92
    @l1b
    public static Integer parseColor(String str) {
        try {
            long j = str.startsWith("&H") ? Long.parseLong(str.substring(2), 16) : Long.parseLong(str);
            r80.checkArgument(j <= 4294967295L);
            return Integer.valueOf(Color.argb(y08.checkedCast(((j >> 24) & 255) ^ 255), y08.checkedCast(j & 255), y08.checkedCast((j >> 8) & 255), y08.checkedCast((j >> 16) & 255)));
        } catch (IllegalArgumentException e) {
            q49.w(k, "Failed to parse color expression: '" + str + "'", e);
            return null;
        }
    }

    private static float parseFontSize(String str) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException e) {
            q49.w(k, "Failed to parse font size: '" + str + "'", e);
            return -3.4028235E38f;
        }
    }
}
