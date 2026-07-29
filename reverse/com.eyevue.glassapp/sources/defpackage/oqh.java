package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class oqh implements p85 {
    public static final int f = 4;
    public static final int g = 1380533830;
    public static final int h = 1464156752;
    public final o0c d = new o0c(4);
    public final d2f e = new d2f(-1, -1, hfa.c1);

    @Override // defpackage.p85
    public void init(r85 r85Var) {
        this.e.init(r85Var);
    }

    @Override // defpackage.p85
    public int read(q85 q85Var, jnc jncVar) throws IOException {
        return this.e.read(q85Var, jncVar);
    }

    @Override // defpackage.p85
    public void release() {
    }

    @Override // defpackage.p85
    public void seek(long j, long j2) {
        this.e.seek(j, j2);
    }

    @Override // defpackage.p85
    public boolean sniff(q85 q85Var) throws IOException {
        this.d.reset(4);
        q85Var.peekFully(this.d.getData(), 0, 4);
        if (this.d.readUnsignedInt() != 1380533830) {
            return false;
        }
        q85Var.advancePeekPosition(4);
        this.d.reset(4);
        q85Var.peekFully(this.d.getData(), 0, 4);
        return this.d.readUnsignedInt() == 1464156752;
    }
}
