package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class wy3 implements yy3 {
    public final y0g a;
    public final char b;
    public final boolean c;
    public final boolean d;
    public wy3 e;
    public wy3 f;
    public int g = 1;
    public int h = 1;

    public wy3(y0g y0gVar, char c, boolean z, boolean z2, wy3 wy3Var) {
        this.a = y0gVar;
        this.b = c;
        this.c = z;
        this.d = z2;
        this.e = wy3Var;
    }

    @Override // defpackage.yy3
    public boolean canClose() {
        return this.d;
    }

    @Override // defpackage.yy3
    public boolean canOpen() {
        return this.c;
    }

    @Override // defpackage.yy3
    public int length() {
        return this.g;
    }

    @Override // defpackage.yy3
    public int originalLength() {
        return this.h;
    }
}
