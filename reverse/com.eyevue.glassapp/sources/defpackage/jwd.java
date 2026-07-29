package defpackage;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.support.v4.media.session.PlaybackStateCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public interface jwd {
    public static final int a = 3;
    public static final int b = 1;
    public static final int c = 23;
    public static final int d = 515;

    @smd(21)
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @Deprecated
    public interface b {
        oxe<jwd> prepareConnection(boolean z);
    }

    public interface c {
        c4b<byte[]> build();

        c setBytes(@kya byte[] bArr);

        c setCharacteristic(@kya BluetoothGattCharacteristic bluetoothGattCharacteristic);

        c setCharacteristicUuid(@kya UUID uuid);

        c setMaxBatchSize(@nu7(from = 1, to = PlaybackStateCompat.ACTION_PLAY_PAUSE) int i);

        c setWriteOperationAckStrategy(@kya e eVar);

        c setWriteOperationRetryStrategy(@kya f fVar);
    }

    public enum d {
        CONNECTING("CONNECTING"),
        CONNECTED("CONNECTED"),
        DISCONNECTED("DISCONNECTED"),
        DISCONNECTING("DISCONNECTING");

        public final String a;

        d(String str) {
            this.a = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return "RxBleConnectionState{" + this.a + '}';
        }
    }

    public interface e extends wfb<Boolean, Boolean> {
    }

    public interface f extends wfb<a, a> {

        public static class a {
            public final int a;
            public final i31 b;

            public a(int i, i31 i31Var) {
                this.a = i;
                this.b = i31Var;
            }

            public int getBatchIndex() {
                return this.a;
            }

            public i31 getCause() {
                return this.b;
            }
        }
    }

    c createNewLongWriteBuilder();

    oxe<uwd> discoverServices();

    oxe<uwd> discoverServices(@nu7(from = 1) long j, @kya TimeUnit timeUnit);

    @Deprecated
    oxe<BluetoothGattCharacteristic> getCharacteristic(@kya UUID uuid);

    int getMtu();

    @smd(26)
    c4b<gs2> observeConnectionParametersUpdates();

    <T> c4b<T> queue(@kya mwd<T> mwdVar);

    <T> c4b<T> queue(@kya mwd<T> mwdVar, fuc fucVar);

    oxe<byte[]> readCharacteristic(@kya BluetoothGattCharacteristic bluetoothGattCharacteristic);

    oxe<byte[]> readCharacteristic(@kya UUID uuid);

    oxe<byte[]> readDescriptor(@kya BluetoothGattDescriptor bluetoothGattDescriptor);

    oxe<byte[]> readDescriptor(@kya UUID uuid, @kya UUID uuid2, @kya UUID uuid3);

    oxe<Integer> readRssi();

    @smd(21)
    he2 requestConnectionPriority(int i, @nu7(from = 1) long j, @kya TimeUnit timeUnit);

    @smd(21)
    oxe<Integer> requestMtu(@nu7(from = 23, to = 515) int i);

    c4b<c4b<byte[]>> setupIndication(@kya BluetoothGattCharacteristic bluetoothGattCharacteristic);

    c4b<c4b<byte[]>> setupIndication(@kya BluetoothGattCharacteristic bluetoothGattCharacteristic, @kya p0b p0bVar);

    c4b<c4b<byte[]>> setupIndication(@kya UUID uuid);

    c4b<c4b<byte[]>> setupIndication(@kya UUID uuid, @kya p0b p0bVar);

    c4b<c4b<byte[]>> setupNotification(@kya BluetoothGattCharacteristic bluetoothGattCharacteristic);

    c4b<c4b<byte[]>> setupNotification(@kya BluetoothGattCharacteristic bluetoothGattCharacteristic, @kya p0b p0bVar);

    c4b<c4b<byte[]>> setupNotification(@kya UUID uuid);

    c4b<c4b<byte[]>> setupNotification(@kya UUID uuid, @kya p0b p0bVar);

    oxe<byte[]> writeCharacteristic(@kya BluetoothGattCharacteristic bluetoothGattCharacteristic, @kya byte[] bArr);

    oxe<byte[]> writeCharacteristic(@kya UUID uuid, @kya byte[] bArr);

    he2 writeDescriptor(@kya BluetoothGattDescriptor bluetoothGattDescriptor, @kya byte[] bArr);

    he2 writeDescriptor(@kya UUID uuid, @kya UUID uuid2, @kya UUID uuid3, @kya byte[] bArr);
}
