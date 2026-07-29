package defpackage;

import android.location.LocationRequest;
import android.os.Build;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class o39 {
    public static final long h = Long.MAX_VALUE;
    public static final int i = 100;
    public static final int j = 102;
    public static final int k = 104;
    public static final long l = -1;
    public final int a;
    public final long b;
    public final long c;
    public final long d;
    public final int e;
    public final float f;
    public final long g;

    public static class a {
        public static Class<?> a;
        public static Method b;
        public static Method c;
        public static Method d;
        public static Method e;
        public static Method f;

        private a() {
        }

        @nrf({"BanUncheckedReflection"})
        public static Object toLocationRequest(o39 o39Var, String str) {
            try {
                if (a == null) {
                    a = Class.forName("android.location.LocationRequest");
                }
                if (b == null) {
                    Method declaredMethod = a.getDeclaredMethod("createFromDeprecatedProvider", String.class, Long.TYPE, Float.TYPE, Boolean.TYPE);
                    b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                Object objInvoke = b.invoke(null, str, Long.valueOf(o39Var.getIntervalMillis()), Float.valueOf(o39Var.getMinUpdateDistanceMeters()), Boolean.FALSE);
                if (objInvoke == null) {
                    return null;
                }
                if (c == null) {
                    Method declaredMethod2 = a.getDeclaredMethod("setQuality", Integer.TYPE);
                    c = declaredMethod2;
                    declaredMethod2.setAccessible(true);
                }
                c.invoke(objInvoke, Integer.valueOf(o39Var.getQuality()));
                if (d == null) {
                    Method declaredMethod3 = a.getDeclaredMethod("setFastestInterval", Long.TYPE);
                    d = declaredMethod3;
                    declaredMethod3.setAccessible(true);
                }
                d.invoke(objInvoke, Long.valueOf(o39Var.getMinUpdateIntervalMillis()));
                if (o39Var.getMaxUpdates() < Integer.MAX_VALUE) {
                    if (e == null) {
                        Method declaredMethod4 = a.getDeclaredMethod("setNumUpdates", Integer.TYPE);
                        e = declaredMethod4;
                        declaredMethod4.setAccessible(true);
                    }
                    e.invoke(objInvoke, Integer.valueOf(o39Var.getMaxUpdates()));
                }
                if (o39Var.getDurationMillis() < Long.MAX_VALUE) {
                    if (f == null) {
                        Method declaredMethod5 = a.getDeclaredMethod("setExpireIn", Long.TYPE);
                        f = declaredMethod5;
                        declaredMethod5.setAccessible(true);
                    }
                    f.invoke(objInvoke, Long.valueOf(o39Var.getDurationMillis()));
                }
                return objInvoke;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                return null;
            }
        }
    }

    @smd(31)
    public static class b {
        private b() {
        }

        @la4
        public static LocationRequest toLocationRequest(o39 o39Var) {
            return new LocationRequest.Builder(o39Var.getIntervalMillis()).setQuality(o39Var.getQuality()).setMinUpdateIntervalMillis(o39Var.getMinUpdateIntervalMillis()).setDurationMillis(o39Var.getDurationMillis()).setMaxUpdates(o39Var.getMaxUpdates()).setMinUpdateDistanceMeters(o39Var.getMinUpdateDistanceMeters()).setMaxUpdateDelayMillis(o39Var.getMaxUpdateDelayMillis()).build();
        }
    }

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    public o39(long j2, int i2, long j3, int i3, long j4, float f, long j5) {
        this.b = j2;
        this.a = i2;
        this.c = j4;
        this.d = j3;
        this.e = i3;
        this.f = f;
        this.g = j5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o39)) {
            return false;
        }
        o39 o39Var = (o39) obj;
        return this.a == o39Var.a && this.b == o39Var.b && this.c == o39Var.c && this.d == o39Var.d && this.e == o39Var.e && Float.compare(o39Var.f, this.f) == 0 && this.g == o39Var.g;
    }

    @nu7(from = 1)
    public long getDurationMillis() {
        return this.d;
    }

    @nu7(from = 0)
    public long getIntervalMillis() {
        return this.b;
    }

    @nu7(from = 0)
    public long getMaxUpdateDelayMillis() {
        return this.g;
    }

    @nu7(from = 1, to = 2147483647L)
    public int getMaxUpdates() {
        return this.e;
    }

    @it5(from = 0.0d, to = 3.4028234663852886E38d)
    public float getMinUpdateDistanceMeters() {
        return this.f;
    }

    @nu7(from = 0)
    public long getMinUpdateIntervalMillis() {
        long j2 = this.c;
        return j2 == -1 ? this.b : j2;
    }

    public int getQuality() {
        return this.a;
    }

    public int hashCode() {
        int i2 = this.a * 31;
        long j2 = this.b;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.c;
        return i3 + ((int) (j3 ^ (j3 >>> 32)));
    }

    @kya
    @smd(31)
    public LocationRequest toLocationRequest() {
        return b.toLocationRequest(this);
    }

    @kya
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request[");
        if (this.b != Long.MAX_VALUE) {
            sb.append("@");
            wbg.formatDuration(this.b, sb);
            int i2 = this.a;
            if (i2 == 100) {
                sb.append(" HIGH_ACCURACY");
            } else if (i2 == 102) {
                sb.append(" BALANCED");
            } else if (i2 == 104) {
                sb.append(" LOW_POWER");
            }
        } else {
            sb.append("PASSIVE");
        }
        if (this.d != Long.MAX_VALUE) {
            sb.append(", duration=");
            wbg.formatDuration(this.d, sb);
        }
        if (this.e != Integer.MAX_VALUE) {
            sb.append(", maxUpdates=");
            sb.append(this.e);
        }
        long j2 = this.c;
        if (j2 != -1 && j2 < this.b) {
            sb.append(", minUpdateInterval=");
            wbg.formatDuration(this.c, sb);
        }
        if (this.f > 0.0d) {
            sb.append(", minUpdateDistance=");
            sb.append(this.f);
        }
        if (this.g / 2 > this.b) {
            sb.append(", maxUpdateDelay=");
            wbg.formatDuration(this.g, sb);
        }
        sb.append(g2.l);
        return sb.toString();
    }

    @l1b
    @nrf({"NewApi"})
    public LocationRequest toLocationRequest(@kya String str) {
        return Build.VERSION.SDK_INT >= 31 ? toLocationRequest() : n39.a(a.toLocationRequest(this, str));
    }

    public static final class c {
        public long a;
        public int b;
        public long c;
        public int d;
        public long e;
        public float f;
        public long g;

        public c(long j) {
            setIntervalMillis(j);
            this.b = 102;
            this.c = Long.MAX_VALUE;
            this.d = Integer.MAX_VALUE;
            this.e = -1L;
            this.f = 0.0f;
            this.g = 0L;
        }

        @kya
        public o39 build() {
            fqc.checkState((this.a == Long.MAX_VALUE && this.e == -1) ? false : true, "passive location requests must have an explicit minimum update interval");
            long j = this.a;
            return new o39(j, this.b, this.c, this.d, Math.min(this.e, j), this.f, this.g);
        }

        @kya
        public c clearMinUpdateIntervalMillis() {
            this.e = -1L;
            return this;
        }

        @kya
        public c setDurationMillis(@nu7(from = 1) long j) {
            this.c = fqc.checkArgumentInRange(j, 1L, Long.MAX_VALUE, "durationMillis");
            return this;
        }

        @kya
        public c setIntervalMillis(@nu7(from = 0) long j) {
            this.a = fqc.checkArgumentInRange(j, 0L, Long.MAX_VALUE, "intervalMillis");
            return this;
        }

        @kya
        public c setMaxUpdateDelayMillis(@nu7(from = 0) long j) {
            this.g = j;
            this.g = fqc.checkArgumentInRange(j, 0L, Long.MAX_VALUE, "maxUpdateDelayMillis");
            return this;
        }

        @kya
        public c setMaxUpdates(@nu7(from = 1, to = 2147483647L) int i) {
            this.d = fqc.checkArgumentInRange(i, 1, Integer.MAX_VALUE, "maxUpdates");
            return this;
        }

        @kya
        public c setMinUpdateDistanceMeters(@it5(from = 0.0d, to = 3.4028234663852886E38d) float f) {
            this.f = f;
            this.f = fqc.checkArgumentInRange(f, 0.0f, Float.MAX_VALUE, "minUpdateDistanceMeters");
            return this;
        }

        @kya
        public c setMinUpdateIntervalMillis(@nu7(from = 0) long j) {
            this.e = fqc.checkArgumentInRange(j, 0L, Long.MAX_VALUE, "minUpdateIntervalMillis");
            return this;
        }

        @kya
        public c setQuality(int i) {
            fqc.checkArgument(i == 104 || i == 102 || i == 100, "quality must be a defined QUALITY constant, not %d", Integer.valueOf(i));
            this.b = i;
            return this;
        }

        public c(@kya o39 o39Var) {
            this.a = o39Var.b;
            this.b = o39Var.a;
            this.c = o39Var.d;
            this.d = o39Var.e;
            this.e = o39Var.c;
            this.f = o39Var.f;
            this.g = o39Var.g;
        }
    }
}
