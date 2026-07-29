package defpackage;

import android.bluetooth.BluetoothDevice;
import defpackage.sb2;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class qfe<C extends sb2<? extends ar0, ? extends nc2>> extends vf3 {
    public final BluetoothDevice d;
    public final int e;
    public C f;
    public int g;
    public final vb2<C> h;
    public int i;
    public int j;
    public int k;
    public boolean l;
    public long m;

    public qfe(BluetoothDevice bluetoothDevice, int i, C c, int i2, vb2<C> vb2Var) {
        super(0);
        this.i = 530;
        this.j = 3;
        this.d = bluetoothDevice;
        this.e = i;
        this.f = c;
        this.g = i2;
        this.h = vb2Var;
    }

    public boolean equals(Object obj) {
        if (obj != null && getClass() == obj.getClass()) {
            qfe qfeVar = (qfe) obj;
            if (this.e == qfeVar.e && Objects.equals(this.d, qfeVar.d) && Objects.equals(this.f, qfeVar.f)) {
                return true;
            }
        }
        return false;
    }

    public zq0 getBasePacket() {
        C c = this.f;
        if (c == null) {
            return null;
        }
        return u0c.convert2BasePacket(c, this.e);
    }

    public vb2<C> getCallback() {
        return this.h;
    }

    public int getCmdType() {
        return this.e;
    }

    public C getCommand() {
        return this.f;
    }

    public BluetoothDevice getDevice() {
        return this.d;
    }

    public int getDeviceReceiveMtu() {
        return this.i;
    }

    public int getOpCode() {
        C c = this.f;
        if (c == null) {
            return Integer.MAX_VALUE;
        }
        return c.getId();
    }

    public int getReSendCount() {
        return this.k;
    }

    public int getReSendMax() {
        return this.j;
    }

    public byte[] getSendData() {
        zq0 basePacket = getBasePacket();
        if (basePacket == null) {
            return new byte[0];
        }
        byte[] bArrPackSendBasePacket = u0c.packSendBasePacket(basePacket);
        return bArrPackSendBasePacket == null ? new byte[0] : bArrPackSendBasePacket;
    }

    public long getSendTime() {
        return this.m;
    }

    public int getSn() {
        C c = this.f;
        if (c == null) {
            return -1;
        }
        return c.getOpCodeSn();
    }

    public int getTimeoutMs() {
        return this.g;
    }

    public int hashCode() {
        return Objects.hash(this.d, Integer.valueOf(this.e), this.f);
    }

    public boolean isSend() {
        return this.l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCommand(sb2<?, ?> sb2Var) {
        if (sb2Var == 0) {
            return;
        }
        this.f = sb2Var;
    }

    public qfe setDeviceReceiveMtu(int i) {
        this.i = i;
        return this;
    }

    public qfe setReSendCount(int i) {
        this.k = i;
        return this;
    }

    public qfe setReSendMax(int i) {
        this.j = i;
        return this;
    }

    public qfe setSend(boolean z) {
        this.l = z;
        return this;
    }

    public qfe setSendTime(long j) {
        this.m = j;
        return this;
    }

    public qfe setTimeoutMs(int i) {
        this.g = i;
        return this;
    }

    @Override // defpackage.vf3
    public String toString() {
        return "SendDataInfo{device=" + this.d + ",\n cmdType=" + this.e + ", command=" + this.f + ",\n timeoutMs=" + this.g + ", callback=" + this.h + ", deviceReceiveMtu=" + this.i + ", reSendMax=" + this.j + ", reSendCount=" + this.k + ", isSend=" + this.l + ", sendTime=" + this.m + '}';
    }
}
