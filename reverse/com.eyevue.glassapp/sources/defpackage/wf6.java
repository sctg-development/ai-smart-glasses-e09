package defpackage;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class wf6 implements p85 {
    public final p85 d;

    public wf6(p85 p85Var) {
        this.d = p85Var;
    }

    @Override // defpackage.p85
    public List<y7f> getSniffFailureDetails() {
        return this.d.getSniffFailureDetails();
    }

    @Override // defpackage.p85
    public p85 getUnderlyingImplementation() {
        return this.d.getUnderlyingImplementation();
    }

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
        this.d.release();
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
