package defpackage;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
@ks2
public class a0b {
    public static final UUID h = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");
    public final byte[] a;
    public final byte[] b;
    public final byte[] c;
    public final BluetoothGatt d;
    public final vwd e;
    public final r04 f;
    public final Map<ju1, a9> g = new HashMap();

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[p0b.values().length];
            a = iArr;
            try {
                iArr[p0b.COMPAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[p0b.QUICK_SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[p0b.DEFAULT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @jp7
    public a0b(@esa(p02.a.a) byte[] bArr, @esa(p02.a.b) byte[] bArr2, @esa(p02.a.c) byte[] bArr3, BluetoothGatt bluetoothGatt, vwd vwdVar, r04 r04Var) {
        this.a = bArr;
        this.b = bArr2;
        this.c = bArr3;
        this.d = bluetoothGatt;
        this.e = vwdVar;
        this.f = r04Var;
    }

    @kya
    public static c4b<byte[]> k(vwd vwdVar, final ju1 ju1Var) {
        return vwdVar.getOnCharacteristicChanged().filter(new tqc() { // from class: tza
            @Override // defpackage.tqc
            public final boolean test(Object obj) {
                return a0b.lambda$observeOnCharacteristicChangeCallbacks$7(ju1Var, (hu1) obj);
            }
        }).map(new im6() { // from class: uza
            @Override // defpackage.im6
            public final Object apply(Object obj) {
                return ((hu1) obj).a;
            }
        });
    }

    @kya
    public static he2 l(final BluetoothGatt bluetoothGatt, final BluetoothGattCharacteristic bluetoothGattCharacteristic, final boolean z) {
        return he2.fromAction(new k8() { // from class: rza
            @Override // defpackage.k8
            public final void run() throws Throwable {
                a0b.lambda$setCharacteristicNotification$3(bluetoothGatt, bluetoothGattCharacteristic, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$observeOnCharacteristicChangeCallbacks$7(ju1 ju1Var, hu1 hu1Var) throws Throwable {
        return hu1Var.equals(ju1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setCharacteristicNotification$3(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z) throws Throwable {
        if (!bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, z)) {
            throw new n21(bluetoothGattCharacteristic, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c4b lambda$setupModeTransformer$4(he2 he2Var, c4b c4bVar) throws Throwable {
        return c4bVar.mergeWith(he2Var.onErrorComplete());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ deb lambda$setupModeTransformer$5(p0b p0bVar, BluetoothGattCharacteristic bluetoothGattCharacteristic, r04 r04Var, byte[] bArr, c4b c4bVar) {
        int i = a.a[p0bVar.ordinal()];
        if (i == 1) {
            return c4bVar;
        }
        if (i != 2) {
            return p(bluetoothGattCharacteristic, r04Var, bArr).andThen(c4bVar);
        }
        final he2 he2VarIgnoreElements = p(bluetoothGattCharacteristic, r04Var, bArr).toObservable().publish().autoConnect(2).ignoreElements();
        return c4bVar.mergeWith(he2VarIgnoreElements).map(new im6() { // from class: zza
            @Override // defpackage.im6
            public final Object apply(Object obj) {
                return a0b.lambda$setupModeTransformer$4(he2VarIgnoreElements, (c4b) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c4b lambda$setupServerInitiatedCharacteristicRead$0(m1d m1dVar, c4b c4bVar) throws Throwable {
        return c4b.amb(Arrays.asList(m1dVar.cast(byte[].class), c4bVar.takeUntil(m1dVar)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupServerInitiatedCharacteristicRead$1(m1d m1dVar, ju1 ju1Var, BluetoothGattCharacteristic bluetoothGattCharacteristic, p0b p0bVar) throws Throwable {
        m1dVar.onComplete();
        synchronized (this.g) {
            this.g.remove(ju1Var);
        }
        l(this.d, bluetoothGattCharacteristic, false).compose(o(this.f, bluetoothGattCharacteristic, this.c, p0bVar)).subscribe(io6.c, io6.emptyConsumer());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ deb lambda$setupServerInitiatedCharacteristicRead$2(final BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z, final p0b p0bVar) throws Throwable {
        synchronized (this.g) {
            try {
                final ju1 ju1Var = new ju1(bluetoothGattCharacteristic.getUuid(), Integer.valueOf(bluetoothGattCharacteristic.getInstanceId()));
                a9 a9Var = this.g.get(ju1Var);
                if (a9Var != null) {
                    if (a9Var.b == z) {
                        return a9Var.a;
                    }
                    return c4b.error(new q21(bluetoothGattCharacteristic.getUuid(), !z));
                }
                byte[] bArr = z ? this.b : this.a;
                final m1d m1dVarCreate = m1d.create();
                c4b c4bVarRefCount = l(this.d, bluetoothGattCharacteristic, true).andThen(cgb.justOnNext(k(this.e, ju1Var))).compose(m(this.f, bluetoothGattCharacteristic, bArr, p0bVar)).map(new im6() { // from class: xza
                    @Override // defpackage.im6
                    public final Object apply(Object obj) {
                        return a0b.lambda$setupServerInitiatedCharacteristicRead$0(m1dVarCreate, (c4b) obj);
                    }
                }).doFinally(new k8() { // from class: yza
                    @Override // defpackage.k8
                    public final void run() throws Throwable {
                        this.a.lambda$setupServerInitiatedCharacteristicRead$1(m1dVarCreate, ju1Var, bluetoothGattCharacteristic, p0bVar);
                    }
                }).mergeWith(this.e.observeDisconnect()).replay(1).refCount();
                this.g.put(ju1Var, new a9(c4bVarRefCount, z));
                return c4bVarRefCount;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ zh2 lambda$teardownModeTransformer$6(p0b p0bVar, BluetoothGattCharacteristic bluetoothGattCharacteristic, r04 r04Var, byte[] bArr, he2 he2Var) {
        return p0bVar == p0b.COMPAT ? he2Var : he2Var.andThen(p(bluetoothGattCharacteristic, r04Var, bArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ zh2 lambda$writeClientCharacteristicConfig$9(BluetoothGattCharacteristic bluetoothGattCharacteristic, Throwable th) throws Throwable {
        return he2.error(new n21(bluetoothGattCharacteristic, 3, th));
    }

    @kya
    public static wfb<c4b<byte[]>, c4b<byte[]>> m(final r04 r04Var, final BluetoothGattCharacteristic bluetoothGattCharacteristic, final byte[] bArr, final p0b p0bVar) {
        return new wfb() { // from class: vza
            @Override // defpackage.wfb
            /* JADX INFO: renamed from: apply */
            public final deb apply2(c4b c4bVar) {
                return a0b.lambda$setupModeTransformer$5(p0bVar, bluetoothGattCharacteristic, r04Var, bArr, c4bVar);
            }
        };
    }

    @kya
    public static ri2 o(final r04 r04Var, final BluetoothGattCharacteristic bluetoothGattCharacteristic, final byte[] bArr, final p0b p0bVar) {
        return new ri2() { // from class: sza
            @Override // defpackage.ri2
            public final zh2 apply(he2 he2Var) {
                return a0b.lambda$teardownModeTransformer$6(p0bVar, bluetoothGattCharacteristic, r04Var, bArr, he2Var);
            }
        };
    }

    @kya
    public static he2 p(final BluetoothGattCharacteristic bluetoothGattCharacteristic, r04 r04Var, byte[] bArr) {
        BluetoothGattDescriptor descriptor = bluetoothGattCharacteristic.getDescriptor(h);
        return descriptor == null ? he2.error(new n21(bluetoothGattCharacteristic, 2, null)) : r04Var.a(descriptor, bArr).onErrorResumeNext(new im6() { // from class: qza
            @Override // defpackage.im6
            public final Object apply(Object obj) {
                return a0b.lambda$writeClientCharacteristicConfig$9(bluetoothGattCharacteristic, (Throwable) obj);
            }
        });
    }

    public c4b<c4b<byte[]>> n(@kya final BluetoothGattCharacteristic bluetoothGattCharacteristic, final p0b p0bVar, final boolean z) {
        return c4b.defer(new sqf() { // from class: wza
            @Override // defpackage.sqf
            public final Object get() {
                return this.a.lambda$setupServerInitiatedCharacteristicRead$2(bluetoothGattCharacteristic, z, p0bVar);
            }
        });
    }
}
