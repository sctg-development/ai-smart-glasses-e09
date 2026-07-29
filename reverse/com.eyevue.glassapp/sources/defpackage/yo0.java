package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class yo0 implements hg3 {
    public final boolean b;
    public final ArrayList<zmg> c = new ArrayList<>(1);
    public int d;

    @l1b
    public qg3 e;

    public yo0(boolean z) {
        this.b = z;
    }

    @Override // defpackage.hg3
    @f4h
    public final void addTransferListener(zmg zmgVar) {
        r80.checkNotNull(zmgVar);
        if (this.c.contains(zmgVar)) {
            return;
        }
        this.c.add(zmgVar);
        this.d++;
    }

    public final void b(int i) {
        qg3 qg3Var = (qg3) x8h.castNonNull(this.e);
        for (int i2 = 0; i2 < this.d; i2++) {
            this.c.get(i2).onBytesTransferred(this, qg3Var, this.b, i);
        }
    }

    public final void c() {
        qg3 qg3Var = (qg3) x8h.castNonNull(this.e);
        for (int i = 0; i < this.d; i++) {
            this.c.get(i).onTransferEnd(this, qg3Var, this.b);
        }
        this.e = null;
    }

    public final void d(qg3 qg3Var) {
        for (int i = 0; i < this.d; i++) {
            this.c.get(i).onTransferInitializing(this, qg3Var, this.b);
        }
    }

    public final void e(qg3 qg3Var) {
        this.e = qg3Var;
        for (int i = 0; i < this.d; i++) {
            this.c.get(i).onTransferStart(this, qg3Var, this.b);
        }
    }
}
