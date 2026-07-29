package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class vih {
    public float a;
    public int b;
    public int c;
    public int d;
    public int e;

    public void getState(xja xjaVar) {
        this.b = xjaVar.getLeft();
        this.c = xjaVar.getTop();
        this.d = xjaVar.getRight();
        this.e = xjaVar.getBottom();
        this.a = (int) xjaVar.getRotationZ();
    }

    public int height() {
        return this.e - this.c;
    }

    public int width() {
        return this.d - this.b;
    }
}
