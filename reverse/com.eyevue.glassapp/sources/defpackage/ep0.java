package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class ep0 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public int e;

    public ep0(int i, String str) {
        this(i, i, str);
    }

    public int getCmdSn() {
        return this.e;
    }

    public int getCode() {
        return this.b;
    }

    public String getMessage() {
        return this.c;
    }

    public int getOpCode() {
        return this.d;
    }

    public int getSubCode() {
        return this.a;
    }

    public ep0 setCmdSn(int i) {
        this.e = i;
        return this;
    }

    public ep0 setOpCode(int i) {
        this.d = i;
        return this;
    }

    public String toString() {
        return "BaseError{subCode=" + this.a + ", code=" + this.b + ", message='" + this.c + "', opCode=" + oc2.formatInt(this.d) + ", cmdSn=" + oc2.formatInt(this.e) + '}';
    }

    public ep0(int i, int i2, String str) {
        this.d = -1;
        this.e = -1;
        this.b = i;
        this.a = i2;
        this.c = str;
    }
}
