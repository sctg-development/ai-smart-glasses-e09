package defpackage;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.os.DeadObjectException;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
@ks2
public class kwd implements jwd {
    public final ds2 e;
    public final vwd f;
    public final BluetoothGatt g;
    public final opb h;
    public final c0d<jwd.c> i;
    public final e6e j;
    public final kle k;
    public final a0b l;
    public final hla m;
    public final r04 n;
    public final kf7 o;

    public class a implements im6<uwd, n2f<BluetoothGattDescriptor>> {
        public final /* synthetic */ UUID a;
        public final /* synthetic */ UUID b;
        public final /* synthetic */ UUID c;

        public a(UUID uuid, UUID uuid2, UUID uuid3) {
            this.a = uuid;
            this.b = uuid2;
            this.c = uuid3;
        }

        @Override // defpackage.im6
        public n2f<BluetoothGattDescriptor> apply(uwd uwdVar) {
            return uwdVar.getDescriptor(this.a, this.b, this.c);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class b<T> extends n5d<T> {
        public final /* synthetic */ mwd a;
        public final /* synthetic */ fuc b;

        public class a implements k8 {
            public a() {
            }

            @Override // defpackage.k8
            public void run() {
                kwd.this.f.setNativeCallback(null);
                kwd.this.f.setHiddenNativeCallback(null);
            }
        }

        public b(mwd mwdVar, fuc fucVar) {
            this.a = mwdVar;
            this.b = fucVar;
        }

        private k8 clearNativeCallbackReferenceAction() {
            return new a();
        }

        @Override // defpackage.n5d
        public void a(s7b<T> s7bVar, o5d o5dVar) throws Throwable {
            try {
                mwd mwdVar = this.a;
                kwd kwdVar = kwd.this;
                c4b<T> c4bVarAsObservable = mwdVar.asObservable(kwdVar.g, kwdVar.f, kwdVar.j);
                if (c4bVarAsObservable == null) {
                    o5dVar.release();
                    throw new IllegalArgumentException("The custom operation asObservable method must return a non-null observable");
                }
                c4bVarAsObservable.doOnTerminate(clearNativeCallbackReferenceAction()).subscribe(new p5d(s7bVar, o5dVar));
            } catch (Throwable th) {
                o5dVar.release();
                throw th;
            }
        }

        @Override // defpackage.n5d
        public d31 b(DeadObjectException deadObjectException) {
            return new c31(deadObjectException, kwd.this.g.getDevice().getAddress(), -1);
        }

        @Override // defpackage.n5d, defpackage.bpb
        public fuc definedPriority() {
            return this.b;
        }
    }

    public class c implements im6<uwd, oxe<? extends BluetoothGattCharacteristic>> {
        public final /* synthetic */ UUID a;

        public c(UUID uuid) {
            this.a = uuid;
        }

        @Override // defpackage.im6
        public oxe<? extends BluetoothGattCharacteristic> apply(uwd uwdVar) {
            return uwdVar.getCharacteristic(this.a);
        }
    }

    public class d implements im6<BluetoothGattCharacteristic, deb<? extends c4b<byte[]>>> {
        public final /* synthetic */ p0b a;

        public d(p0b p0bVar) {
            this.a = p0bVar;
        }

        @Override // defpackage.im6
        public c4b<? extends c4b<byte[]>> apply(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            return kwd.this.setupNotification(bluetoothGattCharacteristic, this.a);
        }
    }

    public class e implements im6<BluetoothGattCharacteristic, deb<? extends c4b<byte[]>>> {
        public final /* synthetic */ p0b a;

        public e(p0b p0bVar) {
            this.a = p0bVar;
        }

        @Override // defpackage.im6
        public c4b<? extends c4b<byte[]>> apply(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            return kwd.this.setupIndication(bluetoothGattCharacteristic, this.a);
        }
    }

    public class f implements im6<BluetoothGattCharacteristic, n2f<? extends byte[]>> {
        public f() {
        }

        @Override // defpackage.im6
        public n2f<? extends byte[]> apply(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            return kwd.this.readCharacteristic(bluetoothGattCharacteristic);
        }
    }

    public class g implements im6<BluetoothGattCharacteristic, n2f<? extends byte[]>> {
        public final /* synthetic */ byte[] a;

        public g(byte[] bArr) {
            this.a = bArr;
        }

        @Override // defpackage.im6
        public n2f<? extends byte[]> apply(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            return kwd.this.writeCharacteristic(bluetoothGattCharacteristic, this.a);
        }
    }

    public class h implements im6<BluetoothGattDescriptor, n2f<byte[]>> {
        public h() {
        }

        @Override // defpackage.im6
        public n2f<byte[]> apply(BluetoothGattDescriptor bluetoothGattDescriptor) {
            return kwd.this.readDescriptor(bluetoothGattDescriptor);
        }
    }

    public class i implements im6<uwd, n2f<BluetoothGattDescriptor>> {
        public final /* synthetic */ UUID a;
        public final /* synthetic */ UUID b;
        public final /* synthetic */ UUID c;

        public i(UUID uuid, UUID uuid2, UUID uuid3) {
            this.a = uuid;
            this.b = uuid2;
            this.c = uuid3;
        }

        @Override // defpackage.im6
        public n2f<BluetoothGattDescriptor> apply(uwd uwdVar) {
            return uwdVar.getDescriptor(this.a, this.b, this.c);
        }
    }

    public class j implements im6<ph1<BluetoothGattDescriptor>, byte[]> {
        public j() {
        }

        @Override // defpackage.im6
        public byte[] apply(ph1<BluetoothGattDescriptor> ph1Var) {
            return ph1Var.b;
        }
    }

    public class k implements im6<BluetoothGattDescriptor, zh2> {
        public final /* synthetic */ byte[] a;

        public k(byte[] bArr) {
            this.a = bArr;
        }

        @Override // defpackage.im6
        public zh2 apply(BluetoothGattDescriptor bluetoothGattDescriptor) {
            return kwd.this.writeDescriptor(bluetoothGattDescriptor, this.a);
        }
    }

    @jp7
    public kwd(ds2 ds2Var, vwd vwdVar, BluetoothGatt bluetoothGatt, kle kleVar, a0b a0bVar, hla hlaVar, r04 r04Var, opb opbVar, c0d<jwd.c> c0dVar, @esa(p02.g.c) e6e e6eVar, kf7 kf7Var) {
        this.e = ds2Var;
        this.f = vwdVar;
        this.g = bluetoothGatt;
        this.k = kleVar;
        this.l = a0bVar;
        this.m = hlaVar;
        this.n = r04Var;
        this.h = opbVar;
        this.i = c0dVar;
        this.j = e6eVar;
        this.o = kf7Var;
    }

    @Override // defpackage.jwd
    public jwd.c createNewLongWriteBuilder() {
        return this.i.get();
    }

    @Override // defpackage.jwd
    public oxe<uwd> discoverServices() {
        return this.k.a(20L, TimeUnit.SECONDS);
    }

    @Override // defpackage.jwd
    @Deprecated
    public oxe<BluetoothGattCharacteristic> getCharacteristic(@kya UUID uuid) {
        return discoverServices().flatMap(new c(uuid));
    }

    @Override // defpackage.jwd
    public int getMtu() {
        return this.m.getMtu();
    }

    @Override // defpackage.jwd
    public c4b<gs2> observeConnectionParametersUpdates() {
        return this.f.getConnectionParametersUpdates();
    }

    @Override // defpackage.jwd
    public <T> c4b<T> queue(@kya mwd<T> mwdVar) {
        return queue(mwdVar, fuc.c);
    }

    @Override // defpackage.jwd
    public oxe<byte[]> readCharacteristic(@kya UUID uuid) {
        return getCharacteristic(uuid).flatMap(new f());
    }

    @Override // defpackage.jwd
    public oxe<byte[]> readDescriptor(@kya UUID uuid, @kya UUID uuid2, @kya UUID uuid3) {
        return discoverServices().flatMap(new i(uuid, uuid2, uuid3)).flatMap(new h());
    }

    @Override // defpackage.jwd
    public oxe<Integer> readRssi() {
        return this.e.queue(this.h.provideRssiReadOperation()).firstOrError();
    }

    @Override // defpackage.jwd
    @smd(21)
    public he2 requestConnectionPriority(int i2, long j2, @kya TimeUnit timeUnit) {
        if (i2 == 2 || i2 == 0 || i2 == 1) {
            return j2 <= 0 ? he2.error(new IllegalArgumentException("Delay must be bigger than 0")) : this.e.queue(this.h.provideConnectionPriorityChangeOperation(i2, j2, timeUnit)).ignoreElements();
        }
        return he2.error(new IllegalArgumentException("Connection priority must have valid value from BluetoothGatt (received " + i2 + wja.d));
    }

    @Override // defpackage.jwd
    @smd(21)
    public oxe<Integer> requestMtu(int i2) {
        return this.e.queue(this.h.provideMtuChangeOperation(i2)).firstOrError();
    }

    @Override // defpackage.jwd
    public c4b<c4b<byte[]>> setupIndication(@kya UUID uuid) {
        return setupIndication(uuid, p0b.DEFAULT);
    }

    @Override // defpackage.jwd
    public c4b<c4b<byte[]>> setupNotification(@kya UUID uuid) {
        return setupNotification(uuid, p0b.DEFAULT);
    }

    @Override // defpackage.jwd
    public oxe<byte[]> writeCharacteristic(@kya UUID uuid, @kya byte[] bArr) {
        return getCharacteristic(uuid).flatMap(new g(bArr));
    }

    @Override // defpackage.jwd
    public he2 writeDescriptor(@kya UUID uuid, @kya UUID uuid2, @kya UUID uuid3, @kya byte[] bArr) {
        return discoverServices().flatMap(new a(uuid, uuid2, uuid3)).flatMapCompletable(new k(bArr));
    }

    @Override // defpackage.jwd
    public oxe<uwd> discoverServices(long j2, @kya TimeUnit timeUnit) {
        return this.k.a(j2, timeUnit);
    }

    @Override // defpackage.jwd
    public <T> c4b<T> queue(@kya mwd<T> mwdVar, @kya fuc fucVar) {
        return this.e.queue(new b(mwdVar, fucVar));
    }

    @Override // defpackage.jwd
    public c4b<c4b<byte[]>> setupIndication(@kya BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return setupIndication(bluetoothGattCharacteristic, p0b.DEFAULT);
    }

    @Override // defpackage.jwd
    public c4b<c4b<byte[]>> setupNotification(@kya BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return setupNotification(bluetoothGattCharacteristic, p0b.DEFAULT);
    }

    @Override // defpackage.jwd
    public oxe<byte[]> readCharacteristic(@kya BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return this.o.checkAnyPropertyMatches(bluetoothGattCharacteristic, 2).andThen(this.e.queue(this.h.provideReadCharacteristic(bluetoothGattCharacteristic))).firstOrError();
    }

    @Override // defpackage.jwd
    public c4b<c4b<byte[]>> setupIndication(@kya UUID uuid, @kya p0b p0bVar) {
        return getCharacteristic(uuid).flatMapObservable(new e(p0bVar));
    }

    @Override // defpackage.jwd
    public c4b<c4b<byte[]>> setupNotification(@kya UUID uuid, @kya p0b p0bVar) {
        return getCharacteristic(uuid).flatMapObservable(new d(p0bVar));
    }

    @Override // defpackage.jwd
    public oxe<byte[]> writeCharacteristic(@kya BluetoothGattCharacteristic bluetoothGattCharacteristic, @kya byte[] bArr) {
        return this.o.checkAnyPropertyMatches(bluetoothGattCharacteristic, 76).andThen(this.e.queue(this.h.provideWriteCharacteristic(bluetoothGattCharacteristic, bArr))).firstOrError();
    }

    @Override // defpackage.jwd
    public oxe<byte[]> readDescriptor(@kya BluetoothGattDescriptor bluetoothGattDescriptor) {
        return this.e.queue(this.h.provideReadDescriptor(bluetoothGattDescriptor)).firstOrError().map(new j());
    }

    @Override // defpackage.jwd
    public he2 writeDescriptor(@kya BluetoothGattDescriptor bluetoothGattDescriptor, @kya byte[] bArr) {
        return this.n.a(bluetoothGattDescriptor, bArr);
    }

    @Override // defpackage.jwd
    public c4b<c4b<byte[]>> setupIndication(@kya BluetoothGattCharacteristic bluetoothGattCharacteristic, @kya p0b p0bVar) {
        return this.o.checkAnyPropertyMatches(bluetoothGattCharacteristic, 32).andThen(this.l.n(bluetoothGattCharacteristic, p0bVar, true));
    }

    @Override // defpackage.jwd
    public c4b<c4b<byte[]>> setupNotification(@kya BluetoothGattCharacteristic bluetoothGattCharacteristic, @kya p0b p0bVar) {
        return this.o.checkAnyPropertyMatches(bluetoothGattCharacteristic, 16).andThen(this.l.n(bluetoothGattCharacteristic, p0bVar, false));
    }
}
