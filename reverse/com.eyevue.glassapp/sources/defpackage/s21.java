package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class s21 {
    public final long a;
    public boolean b;
    public boolean c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public long i;
    public final List<o21> j;

    public s21() {
        this(40000L);
    }

    public boolean canRetry() {
        int i = this.h + 1;
        this.h = i;
        return i <= this.g;
    }

    @kya
    public List<o21> getBleCharacteristicList() {
        return this.j;
    }

    @kya
    public List<o21> getBleWriteCharacteristicList() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getBleCharacteristicList(4));
        arrayList.addAll(getBleCharacteristicList(8));
        return arrayList;
    }

    public int getPreferredPhy() {
        return this.e;
    }

    public int getRequestMtu() {
        return this.d;
    }

    public long getRetryDelay() {
        return this.i;
    }

    public int getRetryLimit() {
        return this.g;
    }

    public long getTimeout() {
        return this.a;
    }

    public int getTransport() {
        return this.f;
    }

    public boolean isNeedChangeBleMtu() {
        return this.c;
    }

    public boolean isReconnect() {
        return this.b;
    }

    public boolean isValid() {
        return this.j.size() >= 2 && !getBleWriteCharacteristicList().isEmpty();
    }

    public void resetRetryCount() {
        this.h = 0;
    }

    public s21 setNeedChangeBleMtu(boolean z) {
        this.c = z;
        return this;
    }

    public s21 setPreferredPhy(int i) {
        this.e = i;
        return this;
    }

    public s21 setReconnect(boolean z) {
        this.b = z;
        return this;
    }

    public s21 setRequestMtu(int i) {
        this.d = i;
        return this;
    }

    public s21 setRetryDelay(long j) {
        this.i = j;
        return this;
    }

    public s21 setRetryLimit(int i) {
        this.g = i;
        return this;
    }

    public s21 setTransport(int i) {
        this.f = i;
        return this;
    }

    public String toString() {
        return "BleConnectParam{timeout=" + this.a + ", reconnect=" + this.b + ", isNeedChangeBleMtu=" + this.c + ", requestMtu=" + this.d + ", bleCharacteristicList=" + this.j + ", preferredPhy=" + this.e + ", transport=" + this.f + ", retryLimit=" + this.g + ", retryDelay=" + this.i + ", retryCount=" + this.h + '}';
    }

    public s21(long j) {
        this.a = j;
        this.b = true;
        ArrayList arrayList = new ArrayList();
        this.j = arrayList;
        UUID uuid = h71.z;
        arrayList.add(new o21(uuid, h71.A, 4));
        arrayList.add(new o21(uuid, h71.B, 16));
        this.c = true;
        this.d = 509;
        this.e = 1;
        this.f = 2;
        this.g = 1;
        this.i = 2000L;
    }

    @kya
    public List<o21> getBleCharacteristicList(int i) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(this.j);
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            o21 o21Var = (o21) obj;
            if (o21Var.hasProperty(i)) {
                arrayList.add(o21Var);
            }
        }
        return arrayList;
    }
}
