package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class tq0 implements a4b {
    public transient txc a;

    @Override // defpackage.a4b
    public void addOnPropertyChangedCallback(@kya a4b.a aVar) {
        synchronized (this) {
            try {
                if (this.a == null) {
                    this.a = new txc();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a.add(aVar);
    }

    public void notifyChange() {
        synchronized (this) {
            try {
                txc txcVar = this.a;
                if (txcVar == null) {
                    return;
                }
                txcVar.notifyCallbacks(this, 0, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void notifyPropertyChanged(int i) {
        synchronized (this) {
            try {
                txc txcVar = this.a;
                if (txcVar == null) {
                    return;
                }
                txcVar.notifyCallbacks(this, i, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.a4b
    public void removeOnPropertyChangedCallback(@kya a4b.a aVar) {
        synchronized (this) {
            try {
                txc txcVar = this.a;
                if (txcVar == null) {
                    return;
                }
                txcVar.remove(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
