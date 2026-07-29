package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.os.Build;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes5.dex */
@mj2(modules = {d.class})
@a22
public interface p02 {

    public static class a {
        public static final String a = "enable-notification-value";
        public static final String b = "enable-indication-value";
        public static final String c = "disable-notification-value";

        private a() {
        }
    }

    @mj2.a
    public interface b {
        @y01
        b applicationContext(Context context);

        p02 build();
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public interface c {
        void onFinalize();
    }

    @kha(subcomponents = {d14.class})
    public static abstract class d {

        public class a implements c {
            public final /* synthetic */ ExecutorService a;
            public final /* synthetic */ e6e b;
            public final /* synthetic */ ExecutorService c;

            public a(ExecutorService executorService, e6e e6eVar, ExecutorService executorService2) {
                this.a = executorService;
                this.b = e6eVar;
                this.c = executorService2;
            }

            @Override // p02.c
            public void onFinalize() {
                this.a.shutdown();
                this.b.shutdown();
                this.c.shutdown();
            }
        }

        @k0d
        public static p4e A(@esa(h.b) int i, c0d<q4e> c0dVar, c0d<s4e> c0dVar2) {
            return i < 24 ? c0dVar.get() : c0dVar2.get();
        }

        @k0d
        @a22
        public static f5e C(@esa(h.b) int i, c0d<g5e> c0dVar, c0d<i5e> c0dVar2, c0d<k5e> c0dVar3) {
            if (i < 21) {
                return c0dVar.get();
            }
            return i < 23 ? c0dVar2.get() : c0dVar3.get();
        }

        @k0d
        @esa(h.a)
        public static int D(Context context) {
            try {
                return context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion;
            } catch (Throwable unused) {
                return Integer.MAX_VALUE;
            }
        }

        @k0d
        @l1b
        public static BluetoothAdapter f() {
            return BluetoothAdapter.getDefaultAdapter();
        }

        @k0d
        @a22
        @esa(g.d)
        public static e6e g() {
            return dxd.createSingleScheduler(new cxd());
        }

        @k0d
        @a22
        @esa(f.a)
        public static ExecutorService h() {
            return Executors.newSingleThreadExecutor();
        }

        @k0d
        @a22
        @esa(g.c)
        public static e6e i(@esa(f.a) ExecutorService executorService) {
            return u6e.from(executorService);
        }

        @k0d
        public static BluetoothManager j(Context context) {
            return (BluetoothManager) context.getSystemService("bluetooth");
        }

        @k0d
        @esa(g.a)
        public static e6e k() {
            return u6e.computation();
        }

        @k0d
        @a22
        @esa(f.b)
        public static ExecutorService l() {
            return Executors.newCachedThreadPool();
        }

        @k0d
        public static ContentResolver m(Context context) {
            return context.getContentResolver();
        }

        @k0d
        @esa(h.b)
        public static int n() {
            return Build.VERSION.SDK_INT;
        }

        @k0d
        @esa(a.c)
        public static byte[] o() {
            return BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE;
        }

        @k0d
        @esa(a.b)
        public static byte[] p() {
            return BluetoothGattDescriptor.ENABLE_INDICATION_VALUE;
        }

        @k0d
        @esa(a.a)
        public static byte[] q() {
            return BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE;
        }

        @k0d
        public static c r(@esa(f.a) ExecutorService executorService, @esa(g.d) e6e e6eVar, @esa(f.b) ExecutorService executorService2) {
            return new a(executorService, e6eVar, executorService2);
        }

        @k0d
        @esa(h.c)
        @nrf({"InlinedApi"})
        public static boolean s(Context context, @esa(h.b) int i) {
            return i >= 20 && context.getPackageManager().hasSystemFeature("android.hardware.type.watch");
        }

        @k0d
        @a22
        public static p28 t(@esa(h.b) int i, c0d<q28> c0dVar, c0d<s28> c0dVar2) {
            return i < 26 ? c0dVar.get() : c0dVar2.get();
        }

        @k0d
        @a22
        @esa(h.d)
        public static boolean u(Context context) {
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096);
                int i = 0;
                while (true) {
                    String[] strArr = packageInfo.requestedPermissions;
                    if (i >= strArr.length) {
                        break;
                    }
                    if (y6c.u.equals(strArr[i])) {
                        return (packageInfo.requestedPermissionsFlags[i] & 65536) != 0;
                    }
                    i++;
                }
            } catch (PackageManager.NameNotFoundException e) {
                zwd.e(e, "Could not find application PackageInfo", new Object[0]);
            }
            return false;
        }

        @k0d
        public static LocationManager v(Context context) {
            return (LocationManager) context.getSystemService(FirebaseAnalytics.d.s);
        }

        @k0d
        @esa(e.a)
        public static c4b<Boolean> w(@esa(h.b) int i, q39 q39Var) {
            return i < 23 ? cgb.justOnNext(Boolean.TRUE) : q39Var.get();
        }

        @k0d
        public static t39 x(@esa(h.b) int i, c0d<u39> c0dVar, c0d<w39> c0dVar2, c0d<y39> c0dVar3) {
            if (i < 23) {
                return c0dVar.get();
            }
            return i < 31 ? c0dVar2.get() : c0dVar3.get();
        }

        @k0d
        @esa(h.f)
        public static String[][] y(@esa(h.b) int i, @esa(h.a) int i2) {
            return Math.min(i, i2) < 31 ? new String[0][] : new String[][]{new String[]{y6c.v}};
        }

        @k0d
        @esa(h.e)
        public static String[][] z(@esa(h.b) int i, @esa(h.a) int i2, @esa(h.d) boolean z) {
            int iMin = Math.min(i, i2);
            if (iMin < 23) {
                return new String[0][];
            }
            if (iMin < 29) {
                return new String[][]{new String[]{y6c.I, y6c.H}};
            }
            if (iMin < 31) {
                return new String[][]{new String[]{y6c.H}};
            }
            return z ? new String[][]{new String[]{y6c.u}} : new String[][]{new String[]{y6c.u}, new String[]{y6c.H}};
        }

        @v01
        public abstract im6<xwd, a5e> B(dz7 dz7Var);

        @v01
        public abstract lm0 a(mm0 mm0Var);

        @a22
        @v01
        public abstract v12 b(w12 w12Var);

        @a22
        @v01
        public abstract yvd c(hwd hwdVar);

        @v01
        public abstract c4b<uvd.b> d(uvd uvdVar);

        @v01
        @esa(g.b)
        public abstract e6e e(@esa(g.a) e6e e6eVar);
    }

    public static class e {
        public static final String a = "location-ok-boolean-observable";

        private e() {
        }
    }

    public static class f {
        public static final String a = "executor_bluetooth_interaction";
        public static final String b = "executor_connection_queue";

        private f() {
        }
    }

    public static class g {
        public static final String a = "computation";
        public static final String b = "timeout";
        public static final String c = "bluetooth_interaction";
        public static final String d = "bluetooth_callbacks";

        private g() {
        }
    }

    public static class h {
        public static final String a = "target-sdk";
        public static final String b = "device-sdk";
        public static final String c = "android-wear";
        public static final String d = "nearby-permission-never-for-location";
        public static final String e = "scan-permissions";
        public static final String f = "connect-permissions";

        private h() {
        }
    }

    p39 locationServicesOkObservable();

    yvd rxBleClient();
}
