package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class nsf {
    public final oz2 a;
    public final int b;
    public final int c;

    public nsf(oz2 oz2Var, int i, int i2) {
        this.a = oz2Var;
        this.b = i;
        this.c = i2;
    }

    public void closeMenu() {
        this.a.smoothCloseMenu();
    }

    public int getDirection() {
        return this.b;
    }

    public int getPosition() {
        return this.c;
    }
}
