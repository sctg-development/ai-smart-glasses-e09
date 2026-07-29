package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class mk {
    public int a;
    public int b;
    public int c;

    public mk(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public int getCode() {
        return this.a;
    }

    public int getI() {
        return this.c;
    }

    public int getId() {
        return this.b;
    }

    public boolean isFail() {
        return !isSuccess();
    }

    public boolean isSuccess() {
        return this.a == 0;
    }
}
