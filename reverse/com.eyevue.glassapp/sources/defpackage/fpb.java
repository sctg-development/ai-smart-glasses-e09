package defpackage;

import androidx.lifecycle.q;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class fpb implements zob {
    public final yoa<zob.b> c = new yoa<>();
    public final yne<zob.b.c> d = yne.create();

    public fpb() {
        setState(zob.b);
    }

    @Override // defpackage.zob
    @kya
    public lx8<zob.b.c> getResult() {
        return this.d;
    }

    @Override // defpackage.zob
    @kya
    public q<zob.b> getState() {
        return this.c;
    }

    public void setState(@kya zob.b state) {
        this.c.postValue(state);
        if (state instanceof zob.b.c) {
            this.d.set((zob.b.c) state);
        } else if (state instanceof zob.b.a) {
            this.d.setException(((zob.b.a) state).getThrowable());
        }
    }
}
