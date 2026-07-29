package defpackage;

import android.location.Location;
import android.os.Build;
import android.os.Bundle;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class n29 {
    public static final String a = "mockLocation";
    public static final String b = "verticalAccuracy";
    public static final String c = "speedAccuracy";
    public static final String d = "bearingAccuracy";
    public static final String e = "androidx.core.location.extra.MSL_ALTITUDE";
    public static final String f = "androidx.core.location.extra.MSL_ALTITUDE_ACCURACY";

    @l1b
    public static Method g;

    @l1b
    public static Field h;

    @l1b
    public static Integer i;

    @l1b
    public static Integer j;

    @l1b
    public static Integer k;

    @smd(26)
    public static class a {
        private a() {
        }

        @la4
        public static float a(Location location) {
            return location.getBearingAccuracyDegrees();
        }

        @la4
        public static float b(Location location) {
            return location.getSpeedAccuracyMetersPerSecond();
        }

        @la4
        public static float c(Location location) {
            return location.getVerticalAccuracyMeters();
        }

        @la4
        public static boolean d(Location location) {
            return location.hasBearingAccuracy();
        }

        @la4
        public static boolean e(Location location) {
            return location.hasSpeedAccuracy();
        }

        @la4
        public static boolean f(Location location) {
            return location.hasVerticalAccuracy();
        }

        @la4
        public static void g(Location location) {
            try {
                n29.a().setByte(location, (byte) (n29.a().getByte(location) & (~n29.b())));
            } catch (IllegalAccessException e) {
                IllegalAccessError illegalAccessError = new IllegalAccessError();
                illegalAccessError.initCause(e);
                throw illegalAccessError;
            } catch (NoSuchFieldException e2) {
                NoSuchFieldError noSuchFieldError = new NoSuchFieldError();
                noSuchFieldError.initCause(e2);
                throw noSuchFieldError;
            }
        }

        @la4
        public static void h(Location location) {
            try {
                n29.a().setByte(location, (byte) (n29.a().getByte(location) & (~n29.c())));
            } catch (IllegalAccessException e) {
                IllegalAccessError illegalAccessError = new IllegalAccessError();
                illegalAccessError.initCause(e);
                throw illegalAccessError;
            } catch (NoSuchFieldException e2) {
                NoSuchFieldError noSuchFieldError = new NoSuchFieldError();
                noSuchFieldError.initCause(e2);
                throw noSuchFieldError;
            }
        }

        @la4
        public static void i(Location location) {
            try {
                n29.a().setByte(location, (byte) (n29.a().getByte(location) & (~n29.d())));
            } catch (IllegalAccessException | NoSuchFieldException e) {
                IllegalAccessError illegalAccessError = new IllegalAccessError();
                illegalAccessError.initCause(e);
                throw illegalAccessError;
            }
        }

        @la4
        public static void j(Location location, float f) {
            location.setBearingAccuracyDegrees(f);
        }

        @la4
        public static void k(Location location, float f) {
            location.setSpeedAccuracyMetersPerSecond(f);
        }

        @la4
        public static void l(Location location, float f) {
            location.setVerticalAccuracyMeters(f);
        }
    }

    @smd(28)
    public static class b {
        private b() {
        }

        @la4
        public static void a(Location location) {
            if (location.hasBearingAccuracy()) {
                String provider = location.getProvider();
                long time = location.getTime();
                long elapsedRealtimeNanos = location.getElapsedRealtimeNanos();
                double latitude = location.getLatitude();
                double longitude = location.getLongitude();
                boolean zHasAltitude = location.hasAltitude();
                double altitude = location.getAltitude();
                boolean zHasSpeed = location.hasSpeed();
                float speed = location.getSpeed();
                boolean zHasBearing = location.hasBearing();
                float bearing = location.getBearing();
                boolean zHasAccuracy = location.hasAccuracy();
                float accuracy = location.getAccuracy();
                boolean zHasVerticalAccuracy = location.hasVerticalAccuracy();
                float verticalAccuracyMeters = location.getVerticalAccuracyMeters();
                boolean zHasSpeedAccuracy = location.hasSpeedAccuracy();
                float speedAccuracyMetersPerSecond = location.getSpeedAccuracyMetersPerSecond();
                Bundle extras = location.getExtras();
                location.reset();
                location.setProvider(provider);
                location.setTime(time);
                location.setElapsedRealtimeNanos(elapsedRealtimeNanos);
                location.setLatitude(latitude);
                location.setLongitude(longitude);
                if (zHasAltitude) {
                    location.setAltitude(altitude);
                }
                if (zHasSpeed) {
                    location.setSpeed(speed);
                }
                if (zHasBearing) {
                    location.setBearing(bearing);
                }
                if (zHasAccuracy) {
                    location.setAccuracy(accuracy);
                }
                if (zHasVerticalAccuracy) {
                    location.setVerticalAccuracyMeters(verticalAccuracyMeters);
                }
                if (zHasSpeedAccuracy) {
                    location.setBearingAccuracyDegrees(speedAccuracyMetersPerSecond);
                }
                if (extras != null) {
                    location.setExtras(extras);
                }
            }
        }

        @la4
        public static void b(Location location) {
            if (location.hasSpeedAccuracy()) {
                String provider = location.getProvider();
                long time = location.getTime();
                long elapsedRealtimeNanos = location.getElapsedRealtimeNanos();
                double latitude = location.getLatitude();
                double longitude = location.getLongitude();
                boolean zHasAltitude = location.hasAltitude();
                double altitude = location.getAltitude();
                boolean zHasSpeed = location.hasSpeed();
                float speed = location.getSpeed();
                boolean zHasBearing = location.hasBearing();
                float bearing = location.getBearing();
                boolean zHasAccuracy = location.hasAccuracy();
                float accuracy = location.getAccuracy();
                boolean zHasVerticalAccuracy = location.hasVerticalAccuracy();
                float verticalAccuracyMeters = location.getVerticalAccuracyMeters();
                boolean zHasBearingAccuracy = location.hasBearingAccuracy();
                float bearingAccuracyDegrees = location.getBearingAccuracyDegrees();
                Bundle extras = location.getExtras();
                location.reset();
                location.setProvider(provider);
                location.setTime(time);
                location.setElapsedRealtimeNanos(elapsedRealtimeNanos);
                location.setLatitude(latitude);
                location.setLongitude(longitude);
                if (zHasAltitude) {
                    location.setAltitude(altitude);
                }
                if (zHasSpeed) {
                    location.setSpeed(speed);
                }
                if (zHasBearing) {
                    location.setBearing(bearing);
                }
                if (zHasAccuracy) {
                    location.setAccuracy(accuracy);
                }
                if (zHasVerticalAccuracy) {
                    location.setVerticalAccuracyMeters(verticalAccuracyMeters);
                }
                if (zHasBearingAccuracy) {
                    location.setBearingAccuracyDegrees(bearingAccuracyDegrees);
                }
                if (extras != null) {
                    location.setExtras(extras);
                }
            }
        }

        @la4
        public static void c(Location location) {
            if (location.hasVerticalAccuracy()) {
                String provider = location.getProvider();
                long time = location.getTime();
                long elapsedRealtimeNanos = location.getElapsedRealtimeNanos();
                double latitude = location.getLatitude();
                double longitude = location.getLongitude();
                boolean zHasAltitude = location.hasAltitude();
                double altitude = location.getAltitude();
                boolean zHasSpeed = location.hasSpeed();
                float speed = location.getSpeed();
                boolean zHasBearing = location.hasBearing();
                float bearing = location.getBearing();
                boolean zHasAccuracy = location.hasAccuracy();
                float accuracy = location.getAccuracy();
                boolean zHasSpeedAccuracy = location.hasSpeedAccuracy();
                float speedAccuracyMetersPerSecond = location.getSpeedAccuracyMetersPerSecond();
                boolean zHasBearingAccuracy = location.hasBearingAccuracy();
                float bearingAccuracyDegrees = location.getBearingAccuracyDegrees();
                Bundle extras = location.getExtras();
                location.reset();
                location.setProvider(provider);
                location.setTime(time);
                location.setElapsedRealtimeNanos(elapsedRealtimeNanos);
                location.setLatitude(latitude);
                location.setLongitude(longitude);
                if (zHasAltitude) {
                    location.setAltitude(altitude);
                }
                if (zHasSpeed) {
                    location.setSpeed(speed);
                }
                if (zHasBearing) {
                    location.setBearing(bearing);
                }
                if (zHasAccuracy) {
                    location.setAccuracy(accuracy);
                }
                if (zHasSpeedAccuracy) {
                    location.setSpeedAccuracyMetersPerSecond(speedAccuracyMetersPerSecond);
                }
                if (zHasBearingAccuracy) {
                    location.setBearingAccuracyDegrees(bearingAccuracyDegrees);
                }
                if (extras != null) {
                    location.setExtras(extras);
                }
            }
        }
    }

    @smd(29)
    public static class c {
        private c() {
        }

        @la4
        public static void a(Location location) {
            if (location.hasBearingAccuracy()) {
                double elapsedRealtimeUncertaintyNanos = location.getElapsedRealtimeUncertaintyNanos();
                b.a(location);
                location.setElapsedRealtimeUncertaintyNanos(elapsedRealtimeUncertaintyNanos);
            }
        }

        @la4
        public static void b(Location location) {
            if (location.hasSpeedAccuracy()) {
                double elapsedRealtimeUncertaintyNanos = location.getElapsedRealtimeUncertaintyNanos();
                b.b(location);
                location.setElapsedRealtimeUncertaintyNanos(elapsedRealtimeUncertaintyNanos);
            }
        }

        @la4
        public static void c(Location location) {
            if (location.hasVerticalAccuracy()) {
                double elapsedRealtimeUncertaintyNanos = location.getElapsedRealtimeUncertaintyNanos();
                b.c(location);
                location.setElapsedRealtimeUncertaintyNanos(elapsedRealtimeUncertaintyNanos);
            }
        }
    }

    @smd(33)
    public static class d {
        private d() {
        }

        @la4
        public static void a(Location location) {
            location.removeBearingAccuracy();
        }

        @la4
        public static void b(Location location) {
            location.removeSpeedAccuracy();
        }

        @la4
        public static void c(Location location) {
            location.removeVerticalAccuracy();
        }
    }

    @smd(34)
    public static class e {
        private e() {
        }

        @la4
        public static float a(Location location) {
            return location.getMslAltitudeAccuracyMeters();
        }

        @la4
        public static double b(Location location) {
            return location.getMslAltitudeMeters();
        }

        @la4
        public static boolean c(Location location) {
            return location.hasMslAltitude();
        }

        @la4
        public static boolean d(Location location) {
            return location.hasMslAltitudeAccuracy();
        }

        @la4
        public static void e(Location location) {
            location.removeMslAltitude();
        }

        @la4
        public static void f(Location location) {
            location.removeMslAltitudeAccuracy();
        }

        @la4
        public static void g(Location location, float f) {
            location.setMslAltitudeAccuracyMeters(f);
        }

        @la4
        public static void h(Location location, double d) {
            location.setMslAltitudeMeters(d);
        }
    }

    private n29() {
    }

    @nrf({"BlockedPrivateApi"})
    public static Field a() throws NoSuchFieldException {
        if (h == null) {
            Field declaredField = Location.class.getDeclaredField("mFieldsMask");
            h = declaredField;
            declaredField.setAccessible(true);
        }
        return h;
    }

    @nrf({"SoonBlockedPrivateApi"})
    public static int b() throws IllegalAccessException, NoSuchFieldException {
        if (j == null) {
            Field declaredField = Location.class.getDeclaredField("HAS_BEARING_ACCURACY_MASK");
            declaredField.setAccessible(true);
            j = Integer.valueOf(declaredField.getInt(null));
        }
        return j.intValue();
    }

    @nrf({"SoonBlockedPrivateApi"})
    public static int c() throws IllegalAccessException, NoSuchFieldException {
        if (i == null) {
            Field declaredField = Location.class.getDeclaredField("HAS_SPEED_ACCURACY_MASK");
            declaredField.setAccessible(true);
            i = Integer.valueOf(declaredField.getInt(null));
        }
        return i.intValue();
    }

    private static boolean containsExtra(@kya Location location, String str) {
        Bundle extras = location.getExtras();
        return extras != null && extras.containsKey(str);
    }

    @nrf({"SoonBlockedPrivateApi"})
    public static int d() throws IllegalAccessException, NoSuchFieldException {
        if (k == null) {
            Field declaredField = Location.class.getDeclaredField("HAS_VERTICAL_ACCURACY_MASK");
            declaredField.setAccessible(true);
            k = Integer.valueOf(declaredField.getInt(null));
        }
        return k.intValue();
    }

    public static float getBearingAccuracyDegrees(@kya Location location) {
        return a.a(location);
    }

    public static long getElapsedRealtimeMillis(@kya Location location) {
        return TimeUnit.NANOSECONDS.toMillis(location.getElapsedRealtimeNanos());
    }

    public static long getElapsedRealtimeNanos(@kya Location location) {
        return location.getElapsedRealtimeNanos();
    }

    @it5(from = 0.0d)
    public static float getMslAltitudeAccuracyMeters(@kya Location location) {
        return Build.VERSION.SDK_INT >= 34 ? e.a(location) : getOrCreateExtras(location).getFloat(f);
    }

    public static double getMslAltitudeMeters(@kya Location location) {
        return Build.VERSION.SDK_INT >= 34 ? e.b(location) : getOrCreateExtras(location).getDouble(e);
    }

    private static Bundle getOrCreateExtras(@kya Location location) {
        Bundle extras = location.getExtras();
        if (extras != null) {
            return extras;
        }
        location.setExtras(new Bundle());
        return location.getExtras();
    }

    private static Method getSetIsFromMockProviderMethod() throws NoSuchMethodException {
        if (g == null) {
            Method declaredMethod = Location.class.getDeclaredMethod("setIsFromMockProvider", Boolean.TYPE);
            g = declaredMethod;
            declaredMethod.setAccessible(true);
        }
        return g;
    }

    public static float getSpeedAccuracyMetersPerSecond(@kya Location location) {
        return a.b(location);
    }

    public static float getVerticalAccuracyMeters(@kya Location location) {
        return a.c(location);
    }

    public static boolean hasBearingAccuracy(@kya Location location) {
        return a.d(location);
    }

    public static boolean hasMslAltitude(@kya Location location) {
        return Build.VERSION.SDK_INT >= 34 ? e.c(location) : containsExtra(location, e);
    }

    public static boolean hasMslAltitudeAccuracy(@kya Location location) {
        return Build.VERSION.SDK_INT >= 34 ? e.d(location) : containsExtra(location, f);
    }

    public static boolean hasSpeedAccuracy(@kya Location location) {
        return a.e(location);
    }

    public static boolean hasVerticalAccuracy(@kya Location location) {
        return a.f(location);
    }

    public static boolean isMock(@kya Location location) {
        return location.isFromMockProvider();
    }

    public static void removeBearingAccuracy(@kya Location location) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            d.a(location);
            return;
        }
        if (i2 >= 29) {
            c.a(location);
        } else if (i2 >= 28) {
            b.a(location);
        } else {
            a.g(location);
        }
    }

    private static void removeExtra(@kya Location location, String str) {
        Bundle extras = location.getExtras();
        if (extras != null) {
            extras.remove(str);
            if (extras.isEmpty()) {
                location.setExtras(null);
            }
        }
    }

    public static void removeMslAltitude(@kya Location location) {
        if (Build.VERSION.SDK_INT >= 34) {
            e.e(location);
        } else {
            removeExtra(location, e);
        }
    }

    public static void removeMslAltitudeAccuracy(@kya Location location) {
        if (Build.VERSION.SDK_INT >= 34) {
            e.f(location);
        } else {
            removeExtra(location, f);
        }
    }

    public static void removeSpeedAccuracy(@kya Location location) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            d.b(location);
            return;
        }
        if (i2 >= 29) {
            c.b(location);
        } else if (i2 >= 28) {
            b.b(location);
        } else {
            a.h(location);
        }
    }

    public static void removeVerticalAccuracy(@kya Location location) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            d.c(location);
            return;
        }
        if (i2 >= 29) {
            c.c(location);
        } else if (i2 >= 28) {
            b.c(location);
        } else {
            a.i(location);
        }
    }

    public static void setBearingAccuracyDegrees(@kya Location location, float f2) {
        a.j(location, f2);
    }

    @nrf({"BanUncheckedReflection"})
    public static void setMock(@kya Location location, boolean z) {
        try {
            getSetIsFromMockProviderMethod().invoke(location, Boolean.valueOf(z));
        } catch (IllegalAccessException e2) {
            IllegalAccessError illegalAccessError = new IllegalAccessError();
            illegalAccessError.initCause(e2);
            throw illegalAccessError;
        } catch (NoSuchMethodException e3) {
            NoSuchMethodError noSuchMethodError = new NoSuchMethodError();
            noSuchMethodError.initCause(e3);
            throw noSuchMethodError;
        } catch (InvocationTargetException e4) {
            throw new RuntimeException(e4);
        }
    }

    public static void setMslAltitudeAccuracyMeters(@kya Location location, @it5(from = 0.0d) float f2) {
        if (Build.VERSION.SDK_INT >= 34) {
            e.g(location, f2);
        } else {
            getOrCreateExtras(location).putFloat(f, f2);
        }
    }

    public static void setMslAltitudeMeters(@kya Location location, double d2) {
        if (Build.VERSION.SDK_INT >= 34) {
            e.h(location, d2);
        } else {
            getOrCreateExtras(location).putDouble(e, d2);
        }
    }

    public static void setSpeedAccuracyMetersPerSecond(@kya Location location, float f2) {
        a.k(location, f2);
    }

    public static void setVerticalAccuracyMeters(@kya Location location, float f2) {
        a.l(location, f2);
    }
}
