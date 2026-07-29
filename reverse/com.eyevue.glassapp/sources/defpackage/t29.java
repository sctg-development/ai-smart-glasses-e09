package defpackage;

import android.location.GnssMeasurementsEvent;
import android.location.GnssStatus;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.location.LocationRequest;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final class t29 {
    public static final long a = 30000;
    public static final long b = 10000;
    public static final long c = 5;
    public static Field d;
    public static Class<?> e;
    public static Method f;
    public static Method g;

    @k07("sLocationListeners")
    public static final WeakHashMap<l, WeakReference<m>> h = new WeakHashMap<>();

    public static class a {
        public static Class<?> a;
        public static Method b;

        private a() {
        }

        @la4
        @nrf({"BanUncheckedReflection"})
        public static boolean a(LocationManager locationManager, String str, o39 o39Var, p29 p29Var, Looper looper) {
            try {
                if (a == null) {
                    a = Class.forName("android.location.LocationRequest");
                }
                if (b == null) {
                    Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", a, LocationListener.class, Looper.class);
                    b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                LocationRequest locationRequest = o39Var.toLocationRequest(str);
                if (locationRequest == null) {
                    return false;
                }
                b.invoke(locationManager, locationRequest, p29Var, looper);
                return true;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
                return false;
            }
        }

        @la4
        @zmd(anyOf = {y6c.I, y6c.H})
        @nrf({"BanUncheckedReflection"})
        public static boolean b(LocationManager locationManager, String str, o39 o39Var, m mVar) {
            try {
                if (a == null) {
                    a = Class.forName("android.location.LocationRequest");
                }
                if (b == null) {
                    Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", a, LocationListener.class, Looper.class);
                    b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                LocationRequest locationRequest = o39Var.toLocationRequest(str);
                if (locationRequest == null) {
                    return false;
                }
                synchronized (t29.h) {
                    try {
                        b.invoke(locationManager, locationRequest, mVar, Looper.getMainLooper());
                        t29.c(locationManager, mVar);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return true;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
                return false;
            }
        }
    }

    @smd(24)
    public static class b {
        private b() {
        }

        @la4
        @zmd(y6c.H)
        public static boolean a(@kya LocationManager locationManager, @kya GnssMeasurementsEvent.Callback callback) {
            return locationManager.registerGnssMeasurementsCallback(callback);
        }

        @la4
        @zmd(y6c.H)
        public static boolean b(@kya LocationManager locationManager, @kya GnssMeasurementsEvent.Callback callback, @kya Handler handler) {
            return locationManager.registerGnssMeasurementsCallback(callback, handler);
        }

        @la4
        @zmd(anyOf = {y6c.I, y6c.H})
        public static boolean c(LocationManager locationManager, Handler handler, Executor executor, lv6.a aVar) {
            fqc.checkArgument(handler != null);
            rte<Object, Object> rteVar = g.a;
            synchronized (rteVar) {
                try {
                    n nVar = (n) rteVar.get(aVar);
                    if (nVar == null) {
                        nVar = new n(aVar);
                    } else {
                        nVar.unregister();
                    }
                    nVar.register(executor);
                    if (!locationManager.registerGnssStatusCallback(nVar, handler)) {
                        return false;
                    }
                    rteVar.put(aVar, nVar);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @la4
        public static void d(@kya LocationManager locationManager, @kya GnssMeasurementsEvent.Callback callback) {
            locationManager.unregisterGnssMeasurementsCallback(callback);
        }

        @la4
        public static void e(LocationManager locationManager, Object obj) {
            if (obj instanceof n) {
                ((n) obj).unregister();
            }
            locationManager.unregisterGnssStatusCallback((GnssStatus.Callback) obj);
        }
    }

    @smd(28)
    public static class c {
        private c() {
        }

        @la4
        public static String a(LocationManager locationManager) {
            return locationManager.getGnssHardwareModelName();
        }

        @la4
        public static int b(LocationManager locationManager) {
            return locationManager.getGnssYearOfHardware();
        }

        @la4
        public static boolean c(LocationManager locationManager) {
            return locationManager.isLocationEnabled();
        }
    }

    @smd(30)
    public static class d {
        public static Class<?> a;
        public static Method b;

        private d() {
        }

        @la4
        @zmd(anyOf = {y6c.I, y6c.H})
        public static void a(LocationManager locationManager, @kya String str, @l1b CancellationSignal cancellationSignal, @kya Executor executor, @kya final uu2<Location> uu2Var) {
            Objects.requireNonNull(uu2Var);
            locationManager.getCurrentLocation(str, cancellationSignal, executor, new Consumer() { // from class: u29
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    uu2Var.accept((Location) obj);
                }
            });
        }

        @la4
        @zmd(anyOf = {y6c.I, y6c.H})
        public static boolean registerGnssStatusCallback(LocationManager locationManager, Handler handler, Executor executor, lv6.a aVar) {
            rte<Object, Object> rteVar = g.a;
            synchronized (rteVar) {
                try {
                    i iVar = (i) rteVar.get(aVar);
                    if (iVar == null) {
                        iVar = new i(aVar);
                    }
                    if (!locationManager.registerGnssStatusCallback(executor, iVar)) {
                        return false;
                    }
                    rteVar.put(aVar, iVar);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @la4
        public static boolean tryRequestLocationUpdates(LocationManager locationManager, String str, o39 o39Var, Executor executor, p29 p29Var) {
            if (Build.VERSION.SDK_INT < 30) {
                return false;
            }
            try {
                if (a == null) {
                    a = Class.forName("android.location.LocationRequest");
                }
                if (b == null) {
                    Method declaredMethod = LocationManager.class.getDeclaredMethod("requestLocationUpdates", a, Executor.class, LocationListener.class);
                    b = declaredMethod;
                    declaredMethod.setAccessible(true);
                }
                LocationRequest locationRequest = o39Var.toLocationRequest(str);
                if (locationRequest == null) {
                    return false;
                }
                b.invoke(locationManager, locationRequest, executor, p29Var);
                return true;
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | UnsupportedOperationException | InvocationTargetException unused) {
                return false;
            }
        }
    }

    @smd(31)
    public static class e {
        private e() {
        }

        @la4
        public static boolean a(LocationManager locationManager, @kya String str) {
            return locationManager.hasProvider(str);
        }

        @la4
        @zmd(y6c.H)
        public static boolean b(@kya LocationManager locationManager, @kya Executor executor, @kya GnssMeasurementsEvent.Callback callback) {
            return locationManager.registerGnssMeasurementsCallback(executor, callback);
        }

        @la4
        @zmd(anyOf = {y6c.I, y6c.H})
        public static void c(LocationManager locationManager, @kya String str, @kya LocationRequest locationRequest, @kya Executor executor, @kya LocationListener locationListener) {
            locationManager.requestLocationUpdates(str, locationRequest, executor, locationListener);
        }
    }

    public static final class f implements LocationListener {
        public final LocationManager a;
        public final Executor b;
        public final Handler c = new Handler(Looper.getMainLooper());
        public uu2<Location> d;

        @k07("this")
        public boolean e;

        @l1b
        public Runnable f;

        public f(LocationManager locationManager, Executor executor, uu2<Location> uu2Var) {
            this.a = locationManager;
            this.b = executor;
            this.d = uu2Var;
        }

        @zmd(anyOf = {y6c.I, y6c.H})
        private void cleanup() {
            this.d = null;
            this.a.removeUpdates(this);
            Runnable runnable = this.f;
            if (runnable != null) {
                this.c.removeCallbacks(runnable);
                this.f = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$startTimeout$0() {
            this.f = null;
            onLocationChanged((Location) null);
        }

        @zmd(anyOf = {y6c.I, y6c.H})
        public void cancel() {
            synchronized (this) {
                try {
                    if (this.e) {
                        return;
                    }
                    this.e = true;
                    cleanup();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.location.LocationListener
        @zmd(anyOf = {y6c.I, y6c.H})
        public void onLocationChanged(@l1b final Location location) {
            synchronized (this) {
                try {
                    if (this.e) {
                        return;
                    }
                    this.e = true;
                    final uu2<Location> uu2Var = this.d;
                    this.b.execute(new Runnable() { // from class: w29
                        @Override // java.lang.Runnable
                        public final void run() {
                            uu2Var.accept(location);
                        }
                    });
                    cleanup();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.location.LocationListener
        @zmd(anyOf = {y6c.I, y6c.H})
        public void onProviderDisabled(@kya String str) {
            onLocationChanged((Location) null);
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(@kya String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i, Bundle bundle) {
        }

        @nrf({"MissingPermission"})
        public void startTimeout(long j) {
            synchronized (this) {
                try {
                    if (this.e) {
                        return;
                    }
                    Runnable runnable = new Runnable() { // from class: v29
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.lambda$startTimeout$0();
                        }
                    };
                    this.f = runnable;
                    this.c.postDelayed(runnable, j);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static class g {

        @k07("sGnssStatusListeners")
        public static final rte<Object, Object> a = new rte<>();

        @k07("sGnssMeasurementListeners")
        public static final rte<GnssMeasurementsEvent.Callback, GnssMeasurementsEvent.Callback> b = new rte<>();

        private g() {
        }
    }

    @smd(24)
    public static class h extends GnssMeasurementsEvent.Callback {
        public final GnssMeasurementsEvent.Callback a;

        @l1b
        public volatile Executor b;

        public h(@kya GnssMeasurementsEvent.Callback callback, @kya Executor executor) {
            this.a = callback;
            this.b = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onGnssMeasurementsReceived$0(Executor executor, GnssMeasurementsEvent gnssMeasurementsEvent) {
            if (this.b != executor) {
                return;
            }
            this.a.onGnssMeasurementsReceived(gnssMeasurementsEvent);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onStatusChanged$1(Executor executor, int i) {
            if (this.b != executor) {
                return;
            }
            this.a.onStatusChanged(i);
        }

        @Override // android.location.GnssMeasurementsEvent.Callback
        public void onGnssMeasurementsReceived(final GnssMeasurementsEvent gnssMeasurementsEvent) {
            final Executor executor = this.b;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: x29
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onGnssMeasurementsReceived$0(executor, gnssMeasurementsEvent);
                }
            });
        }

        @Override // android.location.GnssMeasurementsEvent.Callback
        public void onStatusChanged(final int i) {
            final Executor executor = this.b;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: y29
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onStatusChanged$1(executor, i);
                }
            });
        }

        public void unregister() {
            this.b = null;
        }
    }

    @smd(30)
    public static class i extends GnssStatus.Callback {
        public final lv6.a a;

        public i(lv6.a aVar) {
            fqc.checkArgument(aVar != null, "invalid null callback");
            this.a = aVar;
        }

        @Override // android.location.GnssStatus.Callback
        public void onFirstFix(int i) {
            this.a.onFirstFix(i);
        }

        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(GnssStatus gnssStatus) {
            this.a.onSatelliteStatusChanged(lv6.wrap(gnssStatus));
        }

        @Override // android.location.GnssStatus.Callback
        public void onStarted() {
            this.a.onStarted();
        }

        @Override // android.location.GnssStatus.Callback
        public void onStopped() {
            this.a.onStopped();
        }
    }

    public static class j implements GpsStatus.Listener {
        public final LocationManager a;
        public final lv6.a b;

        @l1b
        public volatile Executor c;

        public j(LocationManager locationManager, lv6.a aVar) {
            fqc.checkArgument(aVar != null, "invalid null callback");
            this.a = locationManager;
            this.b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onGpsStatusChanged$0(Executor executor) {
            if (this.c != executor) {
                return;
            }
            this.b.onStarted();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onGpsStatusChanged$1(Executor executor) {
            if (this.c != executor) {
                return;
            }
            this.b.onStopped();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onGpsStatusChanged$2(Executor executor, int i) {
            if (this.c != executor) {
                return;
            }
            this.b.onFirstFix(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onGpsStatusChanged$3(Executor executor, lv6 lv6Var) {
            if (this.c != executor) {
                return;
            }
            this.b.onSatelliteStatusChanged(lv6Var);
        }

        @Override // android.location.GpsStatus.Listener
        @zmd(y6c.H)
        public void onGpsStatusChanged(int i) {
            GpsStatus gpsStatus;
            final Executor executor = this.c;
            if (executor == null) {
                return;
            }
            if (i == 1) {
                executor.execute(new Runnable() { // from class: z29
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onGpsStatusChanged$0(executor);
                    }
                });
                return;
            }
            if (i == 2) {
                executor.execute(new Runnable() { // from class: a39
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onGpsStatusChanged$1(executor);
                    }
                });
                return;
            }
            if (i != 3) {
                if (i == 4 && (gpsStatus = this.a.getGpsStatus(null)) != null) {
                    final lv6 lv6VarWrap = lv6.wrap(gpsStatus);
                    executor.execute(new Runnable() { // from class: c39
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.lambda$onGpsStatusChanged$3(executor, lv6VarWrap);
                        }
                    });
                    return;
                }
                return;
            }
            GpsStatus gpsStatus2 = this.a.getGpsStatus(null);
            if (gpsStatus2 != null) {
                final int timeToFirstFix = gpsStatus2.getTimeToFirstFix();
                executor.execute(new Runnable() { // from class: b39
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onGpsStatusChanged$2(executor, timeToFirstFix);
                    }
                });
            }
        }

        public void register(Executor executor) {
            fqc.checkState(this.c == null);
            this.c = executor;
        }

        public void unregister() {
            this.c = null;
        }
    }

    public static final class k implements Executor {
        public final Handler a;

        public k(@kya Handler handler) {
            this.a = (Handler) fqc.checkNotNull(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(@kya Runnable runnable) {
            if (Looper.myLooper() == this.a.getLooper()) {
                runnable.run();
            } else {
                if (this.a.post((Runnable) fqc.checkNotNull(runnable))) {
                    return;
                }
                throw new RejectedExecutionException(this.a + " is shutting down");
            }
        }
    }

    public static class l {
        public final String a;
        public final p29 b;

        public l(String str, p29 p29Var) {
            this.a = (String) w3b.requireNonNull(str, "invalid null provider");
            this.b = (p29) w3b.requireNonNull(p29Var, "invalid null listener");
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return this.a.equals(lVar.a) && this.b.equals(lVar.b);
        }

        public int hashCode() {
            return w3b.hash(this.a, this.b);
        }
    }

    @smd(24)
    public static class n extends GnssStatus.Callback {
        public final lv6.a a;

        @l1b
        public volatile Executor b;

        public n(lv6.a aVar) {
            fqc.checkArgument(aVar != null, "invalid null callback");
            this.a = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFirstFix$2(Executor executor, int i) {
            if (this.b != executor) {
                return;
            }
            this.a.onFirstFix(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSatelliteStatusChanged$3(Executor executor, GnssStatus gnssStatus) {
            if (this.b != executor) {
                return;
            }
            this.a.onSatelliteStatusChanged(lv6.wrap(gnssStatus));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onStarted$0(Executor executor) {
            if (this.b != executor) {
                return;
            }
            this.a.onStarted();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onStopped$1(Executor executor) {
            if (this.b != executor) {
                return;
            }
            this.a.onStopped();
        }

        @Override // android.location.GnssStatus.Callback
        public void onFirstFix(final int i) {
            final Executor executor = this.b;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: j39
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onFirstFix$2(executor, i);
                }
            });
        }

        @Override // android.location.GnssStatus.Callback
        public void onSatelliteStatusChanged(final GnssStatus gnssStatus) {
            final Executor executor = this.b;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: k39
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onSatelliteStatusChanged$3(executor, gnssStatus);
                }
            });
        }

        @Override // android.location.GnssStatus.Callback
        public void onStarted() {
            final Executor executor = this.b;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: m39
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onStarted$0(executor);
                }
            });
        }

        @Override // android.location.GnssStatus.Callback
        public void onStopped() {
            final Executor executor = this.b;
            if (executor == null) {
                return;
            }
            executor.execute(new Runnable() { // from class: l39
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onStopped$1(executor);
                }
            });
        }

        public void register(Executor executor) {
            fqc.checkArgument(executor != null, "invalid null executor");
            fqc.checkState(this.b == null);
            this.b = executor;
        }

        public void unregister() {
            this.b = null;
        }
    }

    private t29() {
    }

    @k07("sLocationListeners")
    @zmd(anyOf = {y6c.I, y6c.H})
    public static void c(LocationManager locationManager, m mVar) {
        WeakReference<m> weakReferencePut = h.put(mVar.getKey(), new WeakReference<>(mVar));
        m mVar2 = weakReferencePut != null ? weakReferencePut.get() : null;
        if (mVar2 != null) {
            mVar2.unregister();
            locationManager.removeUpdates(mVar2);
        }
    }

    @zmd(anyOf = {y6c.I, y6c.H})
    @Deprecated
    public static void getCurrentLocation(@kya LocationManager locationManager, @kya String str, @l1b wo1 wo1Var, @kya Executor executor, @kya uu2<Location> uu2Var) {
        getCurrentLocation(locationManager, str, wo1Var != null ? (CancellationSignal) wo1Var.getCancellationSignalObject() : null, executor, uu2Var);
    }

    @l1b
    public static String getGnssHardwareModelName(@kya LocationManager locationManager) {
        if (Build.VERSION.SDK_INT >= 28) {
            return c.a(locationManager);
        }
        return null;
    }

    public static int getGnssYearOfHardware(@kya LocationManager locationManager) {
        if (Build.VERSION.SDK_INT >= 28) {
            return c.b(locationManager);
        }
        return 0;
    }

    public static boolean hasProvider(@kya LocationManager locationManager, @kya String str) {
        if (Build.VERSION.SDK_INT >= 31) {
            return e.a(locationManager, str);
        }
        if (locationManager.getAllProviders().contains(str)) {
            return true;
        }
        try {
            return locationManager.getProvider(str) != null;
        } catch (SecurityException unused) {
            return false;
        }
    }

    public static boolean isLocationEnabled(@kya LocationManager locationManager) {
        if (Build.VERSION.SDK_INT >= 28) {
            return c.c(locationManager);
        }
        return locationManager.isProviderEnabled("network") || locationManager.isProviderEnabled("gps");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean lambda$registerGnssStatusCallback$1(LocationManager locationManager, j jVar) throws Exception {
        return Boolean.valueOf(locationManager.addGpsStatusListener(jVar));
    }

    @smd(24)
    @zmd(y6c.H)
    public static boolean registerGnssMeasurementsCallback(@kya LocationManager locationManager, @kya GnssMeasurementsEvent.Callback callback, @kya Handler handler) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 30) {
            return b.b(locationManager, callback, handler);
        }
        if (i2 == 30) {
            return registerGnssMeasurementsCallbackOnR(locationManager, i05.create(handler), callback);
        }
        rte<GnssMeasurementsEvent.Callback, GnssMeasurementsEvent.Callback> rteVar = g.b;
        synchronized (rteVar) {
            try {
                unregisterGnssMeasurementsCallback(locationManager, callback);
                if (!b.b(locationManager, callback, handler)) {
                    return false;
                }
                rteVar.put(callback, callback);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @smd(30)
    private static boolean registerGnssMeasurementsCallbackOnR(@kya LocationManager locationManager, @kya Executor executor, @kya GnssMeasurementsEvent.Callback callback) {
        if (Build.VERSION.SDK_INT != 30) {
            throw new IllegalStateException();
        }
        try {
            if (e == null) {
                e = Class.forName("android.location.GnssRequest$Builder");
            }
            if (f == null) {
                Method declaredMethod = e.getDeclaredMethod(ruc.g, null);
                f = declaredMethod;
                declaredMethod.setAccessible(true);
            }
            if (g == null) {
                Method declaredMethod2 = LocationManager.class.getDeclaredMethod("registerGnssMeasurementsCallback", Class.forName("android.location.GnssRequest"), Executor.class, GnssMeasurementsEvent.Callback.class);
                g = declaredMethod2;
                declaredMethod2.setAccessible(true);
            }
            Object objInvoke = g.invoke(locationManager, f.invoke(e.getDeclaredConstructor(null).newInstance(null), null), executor, callback);
            return objInvoke != null && ((Boolean) objInvoke).booleanValue();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException unused) {
            return false;
        }
    }

    @zmd(y6c.H)
    public static boolean registerGnssStatusCallback(@kya LocationManager locationManager, @kya lv6.a aVar, @kya Handler handler) {
        return Build.VERSION.SDK_INT >= 30 ? registerGnssStatusCallback(locationManager, i05.create(handler), aVar) : registerGnssStatusCallback(locationManager, new k(handler), aVar);
    }

    @zmd(anyOf = {y6c.I, y6c.H})
    public static void removeUpdates(@kya LocationManager locationManager, @kya p29 p29Var) {
        WeakHashMap<l, WeakReference<m>> weakHashMap = h;
        synchronized (weakHashMap) {
            try {
                Iterator<WeakReference<m>> it = weakHashMap.values().iterator();
                ArrayList arrayList = null;
                while (it.hasNext()) {
                    m mVar = it.next().get();
                    if (mVar != null) {
                        l key = mVar.getKey();
                        if (key.b == p29Var) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(key);
                            mVar.unregister();
                            locationManager.removeUpdates(mVar);
                        }
                    }
                }
                if (arrayList != null) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        h.remove((l) it2.next());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        locationManager.removeUpdates(p29Var);
    }

    @zmd(anyOf = {y6c.I, y6c.H})
    public static void requestLocationUpdates(@kya LocationManager locationManager, @kya String str, @kya o39 o39Var, @kya Executor executor, @kya p29 p29Var) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 31) {
            e.c(locationManager, str, o39Var.toLocationRequest(), executor, p29Var);
            return;
        }
        if (i2 < 30 || !d.tryRequestLocationUpdates(locationManager, str, o39Var, executor, p29Var)) {
            m mVar = new m(new l(str, p29Var), executor);
            if (a.b(locationManager, str, o39Var, mVar)) {
                return;
            }
            synchronized (h) {
                locationManager.requestLocationUpdates(str, o39Var.getIntervalMillis(), o39Var.getMinUpdateDistanceMeters(), mVar, Looper.getMainLooper());
                c(locationManager, mVar);
            }
        }
    }

    @smd(24)
    public static void unregisterGnssMeasurementsCallback(@kya LocationManager locationManager, @kya GnssMeasurementsEvent.Callback callback) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.d(locationManager, callback);
            return;
        }
        rte<GnssMeasurementsEvent.Callback, GnssMeasurementsEvent.Callback> rteVar = g.b;
        synchronized (rteVar) {
            try {
                GnssMeasurementsEvent.Callback callbackRemove = rteVar.remove(callback);
                if (callbackRemove != null) {
                    if (callbackRemove instanceof h) {
                        ((h) callbackRemove).unregister();
                    }
                    b.d(locationManager, callbackRemove);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void unregisterGnssStatusCallback(@kya LocationManager locationManager, @kya lv6.a aVar) {
        rte<Object, Object> rteVar = g.a;
        synchronized (rteVar) {
            try {
                Object objRemove = rteVar.remove(aVar);
                if (objRemove != null) {
                    b.e(locationManager, objRemove);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static class m implements LocationListener {

        @l1b
        public volatile l a;
        public final Executor b;

        public m(@l1b l lVar, Executor executor) {
            this.a = lVar;
            this.b = executor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFlushComplete$2(int i) {
            l lVar = this.a;
            if (lVar == null) {
                return;
            }
            lVar.b.onFlushComplete(i);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onLocationChanged$0(Location location) {
            l lVar = this.a;
            if (lVar == null) {
                return;
            }
            lVar.b.onLocationChanged(location);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onLocationChanged$1(List list) {
            l lVar = this.a;
            if (lVar == null) {
                return;
            }
            lVar.b.onLocationChanged((List<Location>) list);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onProviderDisabled$5(String str) {
            l lVar = this.a;
            if (lVar == null) {
                return;
            }
            lVar.b.onProviderDisabled(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onProviderEnabled$4(String str) {
            l lVar = this.a;
            if (lVar == null) {
                return;
            }
            lVar.b.onProviderEnabled(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onStatusChanged$3(String str, int i, Bundle bundle) {
            l lVar = this.a;
            if (lVar == null) {
                return;
            }
            lVar.b.onStatusChanged(str, i, bundle);
        }

        public l getKey() {
            return (l) w3b.requireNonNull(this.a);
        }

        @Override // android.location.LocationListener
        public void onFlushComplete(final int i) {
            if (this.a == null) {
                return;
            }
            this.b.execute(new Runnable() { // from class: h39
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onFlushComplete$2(i);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(@kya final Location location) {
            if (this.a == null) {
                return;
            }
            this.b.execute(new Runnable() { // from class: g39
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onLocationChanged$0(location);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(@kya final String str) {
            if (this.a == null) {
                return;
            }
            this.b.execute(new Runnable() { // from class: e39
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onProviderDisabled$5(str);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(@kya final String str) {
            if (this.a == null) {
                return;
            }
            this.b.execute(new Runnable() { // from class: d39
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onProviderEnabled$4(str);
                }
            });
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(final String str, final int i, final Bundle bundle) {
            if (this.a == null) {
                return;
            }
            this.b.execute(new Runnable() { // from class: i39
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onStatusChanged$3(str, i, bundle);
                }
            });
        }

        public void unregister() {
            this.a = null;
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(@kya final List<Location> list) {
            if (this.a == null) {
                return;
            }
            this.b.execute(new Runnable() { // from class: f39
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onLocationChanged$1(list);
                }
            });
        }
    }

    @zmd(anyOf = {y6c.I, y6c.H})
    public static void getCurrentLocation(@kya LocationManager locationManager, @kya String str, @l1b CancellationSignal cancellationSignal, @kya Executor executor, @kya final uu2<Location> uu2Var) {
        if (Build.VERSION.SDK_INT >= 30) {
            d.a(locationManager, str, cancellationSignal, executor, uu2Var);
            return;
        }
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
        }
        final Location lastKnownLocation = locationManager.getLastKnownLocation(str);
        if (lastKnownLocation != null && SystemClock.elapsedRealtime() - n29.getElapsedRealtimeMillis(lastKnownLocation) < 10000) {
            executor.execute(new Runnable() { // from class: q29
                @Override // java.lang.Runnable
                public final void run() {
                    uu2Var.accept(lastKnownLocation);
                }
            });
            return;
        }
        final f fVar = new f(locationManager, executor, uu2Var);
        locationManager.requestLocationUpdates(str, 0L, 0.0f, fVar, Looper.getMainLooper());
        if (cancellationSignal != null) {
            cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: r29
                @Override // android.os.CancellationSignal.OnCancelListener
                public final void onCancel() {
                    fVar.cancel();
                }
            });
        }
        fVar.startTimeout(30000L);
    }

    @zmd(y6c.H)
    public static boolean registerGnssStatusCallback(@kya LocationManager locationManager, @kya Executor executor, @kya lv6.a aVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            return registerGnssStatusCallback(locationManager, null, executor, aVar);
        }
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        return registerGnssStatusCallback(locationManager, new Handler(looperMyLooper), executor, aVar);
    }

    @zmd(y6c.H)
    private static boolean registerGnssStatusCallback(LocationManager locationManager, Handler handler, Executor executor, lv6.a aVar) {
        if (Build.VERSION.SDK_INT >= 30) {
            return d.registerGnssStatusCallback(locationManager, handler, executor, aVar);
        }
        return b.c(locationManager, handler, executor, aVar);
    }

    @smd(24)
    @zmd(y6c.H)
    public static boolean registerGnssMeasurementsCallback(@kya LocationManager locationManager, @kya Executor executor, @kya GnssMeasurementsEvent.Callback callback) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 > 30) {
            return e.b(locationManager, executor, callback);
        }
        if (i2 == 30) {
            return registerGnssMeasurementsCallbackOnR(locationManager, executor, callback);
        }
        rte<GnssMeasurementsEvent.Callback, GnssMeasurementsEvent.Callback> rteVar = g.b;
        synchronized (rteVar) {
            try {
                h hVar = new h(callback, executor);
                unregisterGnssMeasurementsCallback(locationManager, callback);
                if (!b.a(locationManager, hVar)) {
                    return false;
                }
                rteVar.put(callback, hVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @zmd(anyOf = {y6c.I, y6c.H})
    public static void requestLocationUpdates(@kya LocationManager locationManager, @kya String str, @kya o39 o39Var, @kya p29 p29Var, @kya Looper looper) {
        if (Build.VERSION.SDK_INT >= 31) {
            e.c(locationManager, str, o39Var.toLocationRequest(), i05.create(new Handler(looper)), p29Var);
        } else {
            if (a.a(locationManager, str, o39Var, p29Var, looper)) {
                return;
            }
            locationManager.requestLocationUpdates(str, o39Var.getIntervalMillis(), o39Var.getMinUpdateDistanceMeters(), p29Var, looper);
        }
    }
}
