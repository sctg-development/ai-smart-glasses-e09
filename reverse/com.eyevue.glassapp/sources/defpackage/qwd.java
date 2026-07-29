package defpackage;

import android.bluetooth.BluetoothDevice;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
@l24
public class qwd implements nwd {
    public final BluetoothDevice a;
    public final ct2 b;
    public final ny0<jwd.d> c;
    public final gw1 d;
    public final AtomicBoolean e = new AtomicBoolean(false);

    @jp7
    public qwd(BluetoothDevice bluetoothDevice, ct2 ct2Var, ny0<jwd.d> ny0Var, gw1 gw1Var) {
        this.a = bluetoothDevice;
        this.b = ct2Var;
        this.c = ny0Var;
        this.d = gw1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$establishConnection$0() throws Throwable {
        this.e.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ deb lambda$establishConnection$1(ls2 ls2Var) throws Throwable {
        return this.e.compareAndSet(false, true) ? this.b.prepareConnection(ls2Var).doFinally(new k8() { // from class: pwd
            @Override // defpackage.k8
            public final void run() throws Throwable {
                this.a.lambda$establishConnection$0();
            }
        }) : c4b.error(new m21(this.a.getAddress()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qwd) {
            return this.a.equals(((qwd) obj).a);
        }
        return false;
    }

    @Override // defpackage.nwd
    public c4b<jwd> establishConnection(boolean z) {
        return establishConnection(new ls2.a().setAutoConnect(z).setSuppressIllegalOperationCheck(true).build());
    }

    @Override // defpackage.nwd
    public BluetoothDevice getBluetoothDevice() {
        return this.a;
    }

    @Override // defpackage.nwd
    public jwd.d getConnectionState() {
        return this.c.getValue();
    }

    @Override // defpackage.nwd
    public String getMacAddress() {
        return this.a.getAddress();
    }

    @Override // defpackage.nwd
    @l1b
    public String getName() {
        return getName(false);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.nwd
    public c4b<jwd.d> observeConnectionStateChanges() {
        return this.c.distinctUntilChanged().skip(1L);
    }

    public String toString() {
        return "RxBleDeviceImpl{" + h69.commonMacMessage(this.a.getAddress()) + ", name=" + getName(true) + '}';
    }

    private String getName(boolean z) {
        return (!z || this.d.isConnectRuntimePermissionGranted()) ? this.a.getName() : "[NO BLUETOOTH_CONNECT PERMISSION]";
    }

    @Override // defpackage.nwd
    public c4b<jwd> establishConnection(boolean z, jcg jcgVar) {
        return establishConnection(new ls2.a().setAutoConnect(z).setOperationTimeout(jcgVar).setSuppressIllegalOperationCheck(true).build());
    }

    public c4b<jwd> establishConnection(final ls2 ls2Var) {
        return c4b.defer(new sqf() { // from class: owd
            @Override // defpackage.sqf
            public final Object get() {
                return this.a.lambda$establishConnection$1(ls2Var);
            }
        });
    }
}
