package defpackage;

import android.bluetooth.BluetoothDevice;
import com.polidea.rxandroidble3.scan.ScanFilter;
import com.polidea.rxandroidble3.scan.ScanSettings;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class hwd extends yvd {

    @Deprecated
    public static final String r = "RxBleClient";
    public final v12 a;
    public final y4e b;
    public final swd c;
    public final f5e d;
    public final p4e e;
    public final im6<xwd, a5e> f;
    public final p02.c g;
    public final e6e h;
    public final Map<Set<UUID>, c4b<bxd>> i = new HashMap();
    public final p71 j;
    public final wvd k;
    public final c4b<uvd.b> l;
    public final t39 m;
    public final lk8<b22> n;
    public final lm0 o;
    public final mw1 p;
    public final gw1 q;

    @jp7
    public hwd(p71 p71Var, wvd wvdVar, v12 v12Var, c4b<uvd.b> c4bVar, y4e y4eVar, t39 t39Var, lk8<b22> lk8Var, swd swdVar, f5e f5eVar, p4e p4eVar, im6<xwd, a5e> im6Var, @esa(p02.g.c) e6e e6eVar, p02.c cVar, lm0 lm0Var, mw1 mw1Var, gw1 gw1Var) {
        this.a = v12Var;
        this.j = p71Var;
        this.k = wvdVar;
        this.l = c4bVar;
        this.b = y4eVar;
        this.m = t39Var;
        this.n = lk8Var;
        this.c = swdVar;
        this.d = f5eVar;
        this.e = p4eVar;
        this.f = im6Var;
        this.h = e6eVar;
        this.g = cVar;
        this.o = lm0Var;
        this.p = mw1Var;
        this.q = gw1Var;
    }

    private c4b<bxd> createScanOperationApi18(@l1b UUID[] uuidArr) {
        final Set<UUID> distinctSet = toDistinctSet(uuidArr);
        return this.a.queue(new br8(uuidArr, this.k, this.b)).doFinally(new k8() { // from class: awd
            @Override // defpackage.k8
            public final void run() throws Throwable {
                this.a.lambda$createScanOperationApi18$5(distinctSet);
            }
        }).mergeWith(h()).map(new im6() { // from class: bwd
            @Override // defpackage.im6
            public final Object apply(Object obj) {
                return this.a.i((ywd) obj);
            }
        }).doOnNext(new tu2() { // from class: cwd
            @Override // defpackage.tu2
            public final void accept(Object obj) throws Throwable {
                hwd.lambda$createScanOperationApi18$6((bxd) obj);
            }
        }).share();
    }

    private void guardBluetoothAdapterAvailable() {
        if (!this.k.hasBluetoothAdapter()) {
            throw new UnsupportedOperationException("RxAndroidBle library needs a BluetoothAdapter to be available in the system to work. If this is a test on an emulator then you can use 'https://github.com/Polidea/RxAndroidBle/tree/master/mockrxandroidble'");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$bluetoothAdapterOffExceptionObservable$3(uvd.b bVar) throws Throwable {
        return bVar != uvd.b.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ nw9 lambda$bluetoothAdapterOffExceptionObservable$4(uvd.b bVar) throws Throwable {
        return fr9.error(new o31(1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createScanOperationApi18$5(Set set) throws Throwable {
        synchronized (this.i) {
            this.i.remove(set);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createScanOperationApi18$6(bxd bxdVar) throws Throwable {
        zwd.i("%s", bxdVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$scanBleDevices$0(a5e a5eVar) throws Throwable {
        if (zwd.getShouldLogScannedPeripherals()) {
            zwd.i("%s", a5eVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ deb lambda$scanBleDevices$1(ScanSettings scanSettings, ScanFilter[] scanFilterArr) throws Throwable {
        this.e.verify(scanSettings.shouldCheckLocationProviderState());
        e5e e5eVarBuild = this.d.build(scanSettings, scanFilterArr);
        return this.a.queue(e5eVarBuild.a).unsubscribeOn(this.h).compose(e5eVarBuild.b).map(this.f).doOnNext(new tu2() { // from class: fwd
            @Override // defpackage.tu2
            public final void accept(Object obj) throws Throwable {
                hwd.lambda$scanBleDevices$0((a5e) obj);
            }
        }).mergeWith(h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ deb lambda$scanBleDevices$2(UUID[] uuidArr) throws Throwable {
        this.e.verify(true);
        return j(uuidArr);
    }

    private Set<UUID> toDistinctSet(@l1b UUID[] uuidArr) {
        if (uuidArr == null) {
            uuidArr = new UUID[0];
        }
        return new HashSet(Arrays.asList(uuidArr));
    }

    public void finalize() throws Throwable {
        this.g.onFinalize();
        super.finalize();
    }

    @Override // defpackage.yvd
    public lm0 getBackgroundScanner() {
        return this.o;
    }

    @Override // defpackage.yvd
    public nwd getBleDevice(@kya String str) {
        guardBluetoothAdapterAvailable();
        return this.c.getBleDevice(str);
    }

    @Override // defpackage.yvd
    public Set<nwd> getBondedDevices() {
        guardBluetoothAdapterAvailable();
        HashSet hashSet = new HashSet();
        Iterator<BluetoothDevice> it = this.k.getBondedDevices().iterator();
        while (it.hasNext()) {
            hashSet.add(getBleDevice(it.next().getAddress()));
        }
        return hashSet;
    }

    @Override // defpackage.yvd
    public Set<nwd> getConnectedPeripherals() {
        HashSet hashSet = new HashSet();
        Iterator<BluetoothDevice> it = this.j.getConnectedPeripherals().iterator();
        while (it.hasNext()) {
            hashSet.add(getBleDevice(it.next().getAddress()));
        }
        return hashSet;
    }

    @Override // defpackage.yvd
    public String[] getRecommendedConnectRuntimePermissions() {
        return this.q.getRecommendedConnectRuntimePermissions();
    }

    @Override // defpackage.yvd
    public String[] getRecommendedScanRuntimePermissions() {
        return this.p.getRecommendedScanRuntimePermissions();
    }

    @Override // defpackage.yvd
    public yvd.a getState() {
        if (!this.k.hasBluetoothAdapter()) {
            return yvd.a.BLUETOOTH_NOT_AVAILABLE;
        }
        if (!this.m.isLocationPermissionOk()) {
            return yvd.a.LOCATION_PERMISSION_NOT_GRANTED;
        }
        if (this.k.isBluetoothEnabled()) {
            return !this.m.isLocationProviderOk() ? yvd.a.LOCATION_SERVICES_NOT_ENABLED : yvd.a.READY;
        }
        return yvd.a.BLUETOOTH_NOT_ENABLED;
    }

    public <T> c4b<T> h() {
        return this.l.filter(new tqc() { // from class: dwd
            @Override // defpackage.tqc
            public final boolean test(Object obj) {
                return hwd.lambda$bluetoothAdapterOffExceptionObservable$3((uvd.b) obj);
            }
        }).firstElement().flatMap(new im6() { // from class: ewd
            @Override // defpackage.im6
            public final Object apply(Object obj) {
                return hwd.lambda$bluetoothAdapterOffExceptionObservable$4((uvd.b) obj);
            }
        }).toObservable();
    }

    public bxd i(ywd ywdVar) {
        return new bxd(getBleDevice(ywdVar.getBluetoothDevice().getAddress()), ywdVar.getRssi(), ywdVar.getScanRecord());
    }

    @Override // defpackage.yvd
    public boolean isConnectRuntimePermissionGranted() {
        return this.q.isConnectRuntimePermissionGranted();
    }

    @Override // defpackage.yvd
    public boolean isScanRuntimePermissionGranted() {
        return this.p.isScanRuntimePermissionGranted();
    }

    public c4b<bxd> j(@l1b UUID[] uuidArr) {
        c4b<bxd> c4bVarCreateScanOperationApi18;
        Set<UUID> distinctSet = toDistinctSet(uuidArr);
        synchronized (this.i) {
            try {
                c4bVarCreateScanOperationApi18 = this.i.get(distinctSet);
                if (c4bVarCreateScanOperationApi18 == null) {
                    c4bVarCreateScanOperationApi18 = createScanOperationApi18(uuidArr);
                    this.i.put(distinctSet, c4bVarCreateScanOperationApi18);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4bVarCreateScanOperationApi18;
    }

    @Override // defpackage.yvd
    public c4b<yvd.a> observeStateChanges() {
        return this.n.get();
    }

    @Override // defpackage.yvd
    public c4b<a5e> scanBleDevices(final ScanSettings scanSettings, final ScanFilter... scanFilterArr) {
        return c4b.defer(new sqf() { // from class: zvd
            @Override // defpackage.sqf
            public final Object get() {
                return this.a.lambda$scanBleDevices$1(scanSettings, scanFilterArr);
            }
        });
    }

    @Override // defpackage.yvd
    @Deprecated
    public c4b<bxd> scanBleDevices(@l1b final UUID... uuidArr) {
        return c4b.defer(new sqf() { // from class: gwd
            @Override // defpackage.sqf
            public final Object get() {
                return this.a.lambda$scanBleDevices$2(uuidArr);
            }
        });
    }
}
