package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class f8d {
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 2;
    public int a;
    public String b;
    public boolean c;
    public int d;

    public f8d(int i, String str) {
        this(i, str, false);
    }

    public boolean checkIsValid() {
        return mj1.checkBluetoothAddress(this.b);
    }

    public f8d cloneObject() {
        return new f8d(this.a, this.b, this.c).setState(this.d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            f8d f8dVar = (f8d) obj;
            if (this.a == f8dVar.a && Objects.equals(this.b, f8dVar.b)) {
                return true;
            }
        }
        return false;
    }

    public String getAddress() {
        return this.b;
    }

    public int getState() {
        return this.d;
    }

    public int getWay() {
        return this.a;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), this.b);
    }

    public boolean isUseADV() {
        return this.c;
    }

    public f8d setAddress(String str) {
        this.b = str;
        return this;
    }

    public f8d setState(int i) {
        this.d = i;
        return this;
    }

    public f8d setUseADV(boolean z) {
        this.c = z;
        return this;
    }

    public f8d setWay(int i) {
        this.a = i;
        return this;
    }

    public String toString() {
        return "ReConnectDevMsg{way=" + this.a + ", address='" + this.b + "', isUseADV=" + this.c + ", state=" + this.d + '}';
    }

    public f8d(int i, String str, boolean z) {
        setWay(i).setAddress(str).setUseADV(z);
    }
}
