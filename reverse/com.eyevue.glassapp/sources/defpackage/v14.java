package defpackage;

import android.bluetooth.BluetoothDevice;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@kha(subcomponents = {tr2.class})
public abstract class v14 {
    public static final String a = "mac-address";
    public static final String b = "operation-timeout";
    public static final String c = "disconnect-timeout";
    public static final String d = "connect-timeout";
    public static final int e = 30;
    public static final int f = 10;
    public static final int g = 35;

    public class a implements qs2 {
        public final /* synthetic */ ny0 a;

        public a(ny0 ny0Var) {
            this.a = ny0Var;
        }

        @Override // defpackage.qs2
        public void onConnectionStateChange(jwd.d dVar) {
            this.a.accept(dVar);
        }
    }

    @k0d
    public static BluetoothDevice c(@esa(a) String str, wvd wvdVar) {
        return wvdVar.getRemoteDevice(str);
    }

    @k0d
    @l24
    public static qs2 d(ny0<jwd.d> ny0Var) {
        return new a(ny0Var);
    }

    @k0d
    @l24
    public static ny0<jwd.d> e() {
        return ny0.createDefault(jwd.d.DISCONNECTED);
    }

    @k0d
    @esa(d)
    public static lcg f(@esa(p02.g.b) e6e e6eVar) {
        return new lcg(35L, TimeUnit.SECONDS, e6eVar);
    }

    @k0d
    @esa(c)
    public static lcg g(@esa(p02.g.b) e6e e6eVar) {
        return new lcg(10L, TimeUnit.SECONDS, e6eVar);
    }

    @v01
    public abstract ct2 a(ht2 ht2Var);

    @v01
    public abstract nwd b(qwd qwdVar);
}
