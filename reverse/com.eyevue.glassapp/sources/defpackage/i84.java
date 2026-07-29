package defpackage;

import android.app.UiModeManager;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.view.Display;

/* JADX INFO: loaded from: classes3.dex */
public final class i84 {
    public static final int a = 3840;
    public static final int b = 2160;

    @smd(23)
    public static class a {
        private a() {
        }

        @kya
        public static b a(@kya Context context, @kya Display display) {
            Display.Mode mode = display.getMode();
            Point pointA = i84.a(context, display);
            return (pointA == null || c(mode, pointA)) ? new b(mode, true) : new b(mode, pointA);
        }

        public static boolean b(@kya Display display) {
            Display.Mode mode = display.getMode();
            for (Display.Mode mode2 : display.getSupportedModes()) {
                if (mode.getPhysicalHeight() < mode2.getPhysicalHeight() || mode.getPhysicalWidth() < mode2.getPhysicalWidth()) {
                    return false;
                }
            }
            return true;
        }

        public static boolean c(Display.Mode mode, Point point) {
            return (mode.getPhysicalWidth() == point.x && mode.getPhysicalHeight() == point.y) || (mode.getPhysicalWidth() == point.y && mode.getPhysicalHeight() == point.x);
        }

        public static boolean d(Display.Mode mode, Display.Mode mode2) {
            return mode.getPhysicalWidth() == mode2.getPhysicalWidth() && mode.getPhysicalHeight() == mode2.getPhysicalHeight();
        }

        @kya
        @nrf({"ArrayReturn"})
        public static b[] getSupportedModes(@kya Context context, @kya Display display) {
            Display.Mode[] supportedModes = display.getSupportedModes();
            b[] bVarArr = new b[supportedModes.length];
            Display.Mode mode = display.getMode();
            Point pointA = i84.a(context, display);
            if (pointA == null || c(mode, pointA)) {
                for (int i = 0; i < supportedModes.length; i++) {
                    bVarArr[i] = new b(supportedModes[i], d(supportedModes[i], mode));
                }
            } else {
                for (int i2 = 0; i2 < supportedModes.length; i2++) {
                    bVarArr[i2] = d(supportedModes[i2], mode) ? new b(supportedModes[i2], pointA) : new b(supportedModes[i2], false);
                }
            }
            return bVarArr;
        }
    }

    private i84() {
    }

    public static Point a(@kya Context context, @kya Display display) {
        Point physicalDisplaySizeFromSystemProperties = Build.VERSION.SDK_INT < 28 ? parsePhysicalDisplaySizeFromSystemProperties("sys.display-size", display) : parsePhysicalDisplaySizeFromSystemProperties("vendor.display-size", display);
        if (physicalDisplaySizeFromSystemProperties != null) {
            return physicalDisplaySizeFromSystemProperties;
        }
        if (isSonyBravia4kTv(context) && b(display)) {
            return new Point(3840, b);
        }
        return null;
    }

    public static boolean b(@kya Display display) {
        return a.b(display);
    }

    @kya
    private static Point getDisplaySize(@kya Context context, @kya Display display) {
        Point pointA = a(context, display);
        if (pointA != null) {
            return pointA;
        }
        Point point = new Point();
        display.getRealSize(point);
        return point;
    }

    @kya
    public static b getMode(@kya Context context, @kya Display display) {
        return a.a(context, display);
    }

    @kya
    @nrf({"ArrayReturn"})
    public static b[] getSupportedModes(@kya Context context, @kya Display display) {
        return a.getSupportedModes(context, display);
    }

    @l1b
    private static String getSystemProperty(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception unused) {
            return null;
        }
    }

    private static boolean isSonyBravia4kTv(@kya Context context) {
        return isTv(context) && "Sony".equals(Build.MANUFACTURER) && Build.MODEL.startsWith("BRAVIA") && context.getPackageManager().hasSystemFeature("com.sony.dtv.hardware.panel.qfhd");
    }

    private static boolean isTv(@kya Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
    }

    private static Point parseDisplaySize(@kya String str) throws NumberFormatException {
        String[] strArrSplit = str.trim().split("x", -1);
        if (strArrSplit.length == 2) {
            int i = Integer.parseInt(strArrSplit[0]);
            int i2 = Integer.parseInt(strArrSplit[1]);
            if (i > 0 && i2 > 0) {
                return new Point(i, i2);
            }
        }
        throw new NumberFormatException();
    }

    @l1b
    private static Point parsePhysicalDisplaySizeFromSystemProperties(@kya String str, @kya Display display) {
        if (display.getDisplayId() != 0) {
            return null;
        }
        String systemProperty = getSystemProperty(str);
        if (!TextUtils.isEmpty(systemProperty) && systemProperty != null) {
            try {
                return parseDisplaySize(systemProperty);
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public static final class b {
        public final Display.Mode a;
        public final Point b;
        public final boolean c;

        @smd(23)
        public static class a {
            private a() {
            }

            @la4
            public static int a(Display.Mode mode) {
                return mode.getPhysicalHeight();
            }

            @la4
            public static int b(Display.Mode mode) {
                return mode.getPhysicalWidth();
            }
        }

        public b(@kya Point point) {
            fqc.checkNotNull(point, "physicalSize == null");
            this.b = point;
            this.a = null;
            this.c = true;
        }

        public int getPhysicalHeight() {
            return this.b.y;
        }

        public int getPhysicalWidth() {
            return this.b.x;
        }

        @Deprecated
        public boolean isNative() {
            return this.c;
        }

        @smd(23)
        @l1b
        public Display.Mode toMode() {
            return this.a;
        }

        @smd(23)
        public b(@kya Display.Mode mode, boolean z) {
            fqc.checkNotNull(mode, "mode == null, can't wrap a null reference");
            this.b = new Point(a.b(mode), a.a(mode));
            this.a = mode;
            this.c = z;
        }

        @smd(23)
        public b(@kya Display.Mode mode, @kya Point point) {
            fqc.checkNotNull(mode, "mode == null, can't wrap a null reference");
            fqc.checkNotNull(point, "physicalSize == null");
            this.b = point;
            this.a = mode;
            this.c = true;
        }
    }
}
