package defpackage;

import android.bluetooth.BluetoothGattCharacteristic;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public final class x89 implements jwd.c {
    public final ds2 a;
    public final jwd b;
    public final opb c;
    public oxe<BluetoothGattCharacteristic> d;
    public i4c e;
    public jwd.e f = new wj7();
    public jwd.f g = new dxa();
    public byte[] h;

    public class a implements im6<uwd, n2f<? extends BluetoothGattCharacteristic>> {
        public final /* synthetic */ UUID a;

        public a(UUID uuid) {
            this.a = uuid;
        }

        @Override // defpackage.im6
        public n2f<? extends BluetoothGattCharacteristic> apply(uwd uwdVar) throws Exception {
            return uwdVar.getCharacteristic(this.a);
        }
    }

    public class b implements im6<BluetoothGattCharacteristic, c4b<byte[]>> {
        public b() {
        }

        @Override // defpackage.im6
        public c4b<byte[]> apply(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
            x89 x89Var = x89.this;
            return x89Var.a.queue(x89Var.c.provideLongWriteOperation(bluetoothGattCharacteristic, x89Var.f, x89Var.g, x89Var.e, x89Var.h));
        }
    }

    @jp7
    public x89(ds2 ds2Var, fla flaVar, jwd jwdVar, opb opbVar) {
        this.a = ds2Var;
        this.e = flaVar;
        this.b = jwdVar;
        this.c = opbVar;
    }

    @Override // jwd.c
    public c4b<byte[]> build() {
        oxe<BluetoothGattCharacteristic> oxeVar = this.d;
        if (oxeVar == null) {
            throw new IllegalArgumentException("setCharacteristicUuid() or setCharacteristic() needs to be called before build()");
        }
        if (this.h != null) {
            return oxeVar.flatMapObservable(new b());
        }
        throw new IllegalArgumentException("setBytes() needs to be called before build()");
    }

    @Override // jwd.c
    public jwd.c setBytes(@kya byte[] bArr) {
        this.h = bArr;
        return this;
    }

    @Override // jwd.c
    public jwd.c setCharacteristic(@kya BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        this.d = oxe.just(bluetoothGattCharacteristic);
        return this;
    }

    @Override // jwd.c
    public jwd.c setCharacteristicUuid(@kya UUID uuid) {
        this.d = this.b.discoverServices().flatMap(new a(uuid));
        return this;
    }

    @Override // jwd.c
    public jwd.c setMaxBatchSize(int i) {
        this.e = new vt2(i);
        return this;
    }

    @Override // jwd.c
    public jwd.c setWriteOperationAckStrategy(@kya jwd.e eVar) {
        this.f = eVar;
        return this;
    }

    @Override // jwd.c
    public jwd.c setWriteOperationRetryStrategy(@kya jwd.f fVar) {
        this.g = fVar;
        return this;
    }
}
