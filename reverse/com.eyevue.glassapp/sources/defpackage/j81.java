package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class j81 implements p85 {
    public static final int e = 2;
    public static final int f = 16973;
    public final d2f d = new d2f(f, 2, hfa.b1);

    @Override // defpackage.p85
    public void init(r85 r85Var) {
        this.d.init(r85Var);
    }

    @Override // defpackage.p85
    public int read(q85 q85Var, jnc jncVar) throws IOException {
        return this.d.read(q85Var, jncVar);
    }

    @Override // defpackage.p85
    public void release() {
    }

    @Override // defpackage.p85
    public void seek(long j, long j2) {
        this.d.seek(j, j2);
    }

    @Override // defpackage.p85
    public boolean sniff(q85 q85Var) throws IOException {
        return this.d.sniff(q85Var);
    }
}
