package defpackage;

import android.bluetooth.BluetoothGattCharacteristic;

/* JADX INFO: loaded from: classes5.dex */
public class kf7 {
    public final mf7 a;

    public class a implements k8 {
        public final /* synthetic */ BluetoothGattCharacteristic a;
        public final /* synthetic */ int b;

        public a(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
            this.a = bluetoothGattCharacteristic;
            this.b = i;
        }

        @Override // defpackage.k8
        public void run() {
            k31 k31VarHandleMismatchData;
            int properties = this.a.getProperties();
            int i = this.b;
            if ((properties & i) == 0 && (k31VarHandleMismatchData = kf7.this.a.handleMismatchData(this.a, i)) != null) {
                throw k31VarHandleMismatchData;
            }
        }
    }

    @jp7
    public kf7(mf7 mf7Var) {
        this.a = mf7Var;
    }

    public he2 checkAnyPropertyMatches(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        return he2.fromAction(new a(bluetoothGattCharacteristic, i));
    }
}
