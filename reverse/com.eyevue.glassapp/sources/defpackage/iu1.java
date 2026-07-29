package defpackage;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.os.DeadObjectException;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class iu1 extends n5d<byte[]> {
    public final jwd.f C;
    public final byte[] F;
    public byte[] H;
    public final BluetoothGatt a;
    public final vwd b;
    public final e6e c;
    public final lcg d;
    public final BluetoothGattCharacteristic e;
    public final i4c f;
    public final jwd.e m;

    public class a implements g {
        public final /* synthetic */ ByteBuffer a;
        public final /* synthetic */ int b;

        public a(ByteBuffer byteBuffer, int i) {
            this.a = byteBuffer;
            this.b = i;
        }

        @Override // iu1.g
        public int get() {
            return ((int) Math.ceil(this.a.position() / this.b)) - 1;
        }
    }

    public class b implements wgb<ph1<UUID>> {
        public final /* synthetic */ p5d a;

        public b(p5d p5dVar) {
            this.a = p5dVar;
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.a.onNext(iu1.this.F);
            this.a.onComplete();
        }

        @Override // defpackage.wgb
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 o84Var) {
        }

        @Override // defpackage.wgb
        public void onNext(ph1<UUID> ph1Var) {
        }
    }

    public class c implements jbb<ph1<UUID>> {
        public final /* synthetic */ c4b a;
        public final /* synthetic */ ByteBuffer b;
        public final /* synthetic */ int c;
        public final /* synthetic */ g d;

        public c(c4b c4bVar, ByteBuffer byteBuffer, int i, g gVar) {
            this.a = c4bVar;
            this.b = byteBuffer;
            this.c = i;
            this.d = gVar;
        }

        @Override // defpackage.jbb
        public void subscribe(s7b<ph1<UUID>> s7bVar) {
            s7bVar.setDisposable((i94) this.a.subscribeWith(r94.disposableObserverFromEmitter(s7bVar)));
            try {
                iu1.this.e(iu1.this.d(this.b, this.c), this.d);
            } catch (Throwable th) {
                s7bVar.onError(th);
            }
        }
    }

    public class d implements tqc<ph1<UUID>> {
        public final /* synthetic */ BluetoothGattCharacteristic a;

        public d(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            this.a = bluetoothGattCharacteristic;
        }

        @Override // defpackage.tqc
        public boolean test(ph1<UUID> ph1Var) {
            return ph1Var.a.equals(this.a.getUuid());
        }
    }

    public class e implements im6<c4b<?>, deb<?>> {
        public final /* synthetic */ p5d a;
        public final /* synthetic */ ByteBuffer b;
        public final /* synthetic */ jwd.e c;

        public class a implements tqc<Boolean> {
            public a() {
            }

            @Override // defpackage.tqc
            public boolean test(Boolean bool) {
                return bool.booleanValue();
            }
        }

        public class b implements im6<Object, Boolean> {
            public final /* synthetic */ ByteBuffer a;

            public b(ByteBuffer byteBuffer) {
                this.a = byteBuffer;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.im6
            public Boolean apply(Object obj) {
                return Boolean.valueOf(this.a.hasRemaining());
            }
        }

        public class c implements tqc<Object> {
            public final /* synthetic */ p5d a;

            public c(p5d p5dVar) {
                this.a = p5dVar;
            }

            @Override // defpackage.tqc
            public boolean test(Object obj) {
                return !this.a.isWrappedEmitterUnsubscribed();
            }
        }

        public e(p5d p5dVar, ByteBuffer byteBuffer, jwd.e eVar) {
            this.a = p5dVar;
            this.b = byteBuffer;
            this.c = eVar;
        }

        @kya
        private im6<Object, Boolean> bufferIsNotEmpty(ByteBuffer byteBuffer) {
            return new b(byteBuffer);
        }

        @kya
        private tqc<Object> notUnsubscribed(p5d<byte[]> p5dVar) {
            return new c(p5dVar);
        }

        @Override // defpackage.im6
        public deb<?> apply(c4b<?> c4bVar) {
            return c4bVar.takeWhile(notUnsubscribed(this.a)).map(bufferIsNotEmpty(this.b)).compose(this.c).takeWhile(new a());
        }
    }

    public class f implements im6<c4b<Throwable>, deb<?>> {
        public final /* synthetic */ jwd.f a;
        public final /* synthetic */ g b;
        public final /* synthetic */ int c;
        public final /* synthetic */ ByteBuffer d;

        public class a implements im6<Throwable, c4b<jwd.f.a>> {
            public a() {
            }

            @Override // defpackage.im6
            public c4b<jwd.f.a> apply(Throwable th) {
                return ((th instanceof g31) || (th instanceof f31)) ? c4b.just(new jwd.f.a(f.this.b.get(), (i31) th)) : c4b.error(th);
            }
        }

        public class b implements tu2<jwd.f.a> {
            public b() {
            }

            @Override // defpackage.tu2
            public void accept(jwd.f.a aVar) {
                int batchIndex = aVar.getBatchIndex();
                f fVar = f.this;
                fVar.d.position(batchIndex * fVar.c);
            }
        }

        public f(jwd.f fVar, g gVar, int i, ByteBuffer byteBuffer) {
            this.a = fVar;
            this.b = gVar;
            this.c = i;
            this.d = byteBuffer;
        }

        @kya
        private tu2<jwd.f.a> repositionByteBufferForRetry() {
            return new b();
        }

        @kya
        private im6<Throwable, c4b<jwd.f.a>> toLongWriteFailureOrError() {
            return new a();
        }

        @Override // defpackage.im6
        public deb<?> apply(c4b<Throwable> c4bVar) {
            return c4bVar.flatMap(toLongWriteFailureOrError()).doOnNext(repositionByteBufferForRetry()).compose(this.a);
        }
    }

    public interface g {
        int get();
    }

    public iu1(BluetoothGatt bluetoothGatt, vwd vwdVar, @esa(p02.g.c) e6e e6eVar, @esa("operation-timeout") lcg lcgVar, BluetoothGattCharacteristic bluetoothGattCharacteristic, i4c i4cVar, jwd.e eVar, jwd.f fVar, byte[] bArr) {
        this.a = bluetoothGatt;
        this.b = vwdVar;
        this.c = e6eVar;
        this.d = lcgVar;
        this.e = bluetoothGattCharacteristic;
        this.f = i4cVar;
        this.m = eVar;
        this.C = fVar;
        this.F = bArr;
    }

    public static im6<c4b<?>, deb<?>> c(jwd.e eVar, ByteBuffer byteBuffer, p5d<byte[]> p5dVar) {
        return new e(p5dVar, byteBuffer, eVar);
    }

    private static im6<c4b<Throwable>, deb<?>> errorIsRetryableAndAccordingTo(jwd.f fVar, ByteBuffer byteBuffer, int i, g gVar) {
        return new f(fVar, gVar, i, byteBuffer);
    }

    @kya
    private c4b<ph1<UUID>> writeBatchAndObserve(int i, ByteBuffer byteBuffer, g gVar) {
        return c4b.create(new c(this.b.getOnCharacteristicWrite(), byteBuffer, i, gVar));
    }

    private static tqc<ph1<UUID>> writeResponseForMatchingCharacteristic(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        return new d(bluetoothGattCharacteristic);
    }

    @Override // defpackage.n5d
    public void a(s7b<byte[]> s7bVar, o5d o5dVar) {
        int payloadSizeLimit = this.f.getPayloadSizeLimit();
        if (payloadSizeLimit <= 0) {
            throw new IllegalArgumentException("batchSizeProvider value must be greater than zero (now: " + payloadSizeLimit + wja.d);
        }
        c4b c4bVarError = c4b.error(new e31(this.a, j31.f));
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.F);
        p5d p5dVar = new p5d(s7bVar, o5dVar);
        a aVar = new a(byteBufferWrap, payloadSizeLimit);
        c4b<ph1<UUID>> c4bVarTake = writeBatchAndObserve(payloadSizeLimit, byteBufferWrap, aVar).subscribeOn(this.c).filter(writeResponseForMatchingCharacteristic(this.e)).take(1L);
        lcg lcgVar = this.d;
        c4bVarTake.timeout(lcgVar.a, lcgVar.b, lcgVar.c, c4bVarError).repeatWhen(c(this.m, byteBufferWrap, p5dVar)).retryWhen(errorIsRetryableAndAccordingTo(this.C, byteBufferWrap, payloadSizeLimit, aVar)).subscribe(new b(p5dVar));
    }

    @Override // defpackage.n5d
    public d31 b(DeadObjectException deadObjectException) {
        return new c31(deadObjectException, this.a.getDevice().getAddress(), -1);
    }

    public byte[] d(ByteBuffer byteBuffer, int i) {
        int iMin = Math.min(byteBuffer.remaining(), i);
        byte[] bArr = this.H;
        if (bArr == null || bArr.length != iMin) {
            this.H = new byte[iMin];
        }
        byteBuffer.get(this.H);
        return this.H;
    }

    public void e(byte[] bArr, g gVar) {
        if (zwd.isAtLeast(3)) {
            zwd.d("Writing batch #%04d: %s", Integer.valueOf(gVar.get()), h69.bytesToHex(bArr));
        }
        this.e.setValue(bArr);
        if (!this.a.writeCharacteristic(this.e)) {
            throw new f31(this.a, j31.f);
        }
    }

    public String toString() {
        return "CharacteristicLongWriteOperation{" + h69.commonMacMessage(this.a) + ", characteristic=" + h69.wrap(this.e, false) + ", maxBatchSize=" + this.f.getPayloadSizeLimit() + '}';
    }
}
