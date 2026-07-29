package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class lzc implements lah {
    public boolean a = false;
    public boolean b = false;
    public cg5 c;
    public final izc d;

    public lzc(izc izcVar) {
        this.d = izcVar;
    }

    private void checkNotUsed() {
        if (this.a) {
            throw new lt4("Cannot encode a second value in the ValueEncoderContext");
        }
        this.a = true;
    }

    public void a(cg5 cg5Var, boolean z) {
        this.a = false;
        this.c = cg5Var;
        this.b = z;
    }

    @Override // defpackage.lah
    @kya
    public lah add(@l1b String str) throws IOException {
        checkNotUsed();
        this.d.d(this.c, str, this.b);
        return this;
    }

    @Override // defpackage.lah
    @kya
    public lah add(float f) throws IOException {
        checkNotUsed();
        this.d.c(this.c, f, this.b);
        return this;
    }

    @Override // defpackage.lah
    @kya
    public lah add(double d) throws IOException {
        checkNotUsed();
        this.d.b(this.c, d, this.b);
        return this;
    }

    @Override // defpackage.lah
    @kya
    public lah add(int i) throws IOException {
        checkNotUsed();
        this.d.e(this.c, i, this.b);
        return this;
    }

    @Override // defpackage.lah
    @kya
    public lah add(long j) throws IOException {
        checkNotUsed();
        this.d.f(this.c, j, this.b);
        return this;
    }

    @Override // defpackage.lah
    @kya
    public lah add(boolean z) throws IOException {
        checkNotUsed();
        this.d.g(this.c, z, this.b);
        return this;
    }

    @Override // defpackage.lah
    @kya
    public lah add(@kya byte[] bArr) throws IOException {
        checkNotUsed();
        this.d.d(this.c, bArr, this.b);
        return this;
    }
}
