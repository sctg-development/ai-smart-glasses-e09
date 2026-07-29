package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
@Deprecated
public class ypf implements p85 {
    public final p85 d;
    public final xpf.a e;
    public zpf f;

    public ypf(p85 p85Var, xpf.a aVar) {
        this.d = p85Var;
        this.e = aVar;
    }

    @Override // defpackage.p85
    public p85 getUnderlyingImplementation() {
        return this.d;
    }

    @Override // defpackage.p85
    public void init(r85 r85Var) {
        zpf zpfVar = new zpf(r85Var, this.e);
        this.f = zpfVar;
        this.d.init(zpfVar);
    }

    @Override // defpackage.p85
    public int read(q85 q85Var, jnc jncVar) throws IOException {
        return this.d.read(q85Var, jncVar);
    }

    @Override // defpackage.p85
    public void release() {
        this.d.release();
    }

    @Override // defpackage.p85
    public void seek(long j, long j2) {
        zpf zpfVar = this.f;
        if (zpfVar != null) {
            zpfVar.resetSubtitleParsers();
        }
        this.d.seek(j, j2);
    }

    @Override // defpackage.p85
    public boolean sniff(q85 q85Var) throws IOException {
        return this.d.sniff(q85Var);
    }
}
