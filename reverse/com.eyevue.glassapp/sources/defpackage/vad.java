package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class vad {
    public final String a;
    public final int b;
    public final String c;
    public int d;
    public int e;

    public vad(String str, int i, String str2) {
        this.a = str;
        this.b = i;
        this.c = str2;
    }

    public int getFlag() {
        return this.d;
    }

    public String getOriginalAddress() {
        return this.a;
    }

    public String getReconnectAddress() {
        return this.c;
    }

    public int getWay() {
        return this.b;
    }

    public vad setFlag(int i) {
        this.d = i;
        return this;
    }

    public String toString() {
        return "ReconnectParam{originalAddress='" + this.a + "', way=" + this.b + ", reconnectAddress='" + this.c + "', flag=" + this.d + '}';
    }
}
