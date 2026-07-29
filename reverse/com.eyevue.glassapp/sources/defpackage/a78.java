package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a78 extends e49 implements b94, tm7 {
    public b78 d;

    @Override // defpackage.b94
    public void dispose() {
        getJob().removeNode$kotlinx_coroutines_core(this);
    }

    @dza
    public final b78 getJob() {
        b78 b78Var = this.d;
        if (b78Var != null) {
            return b78Var;
        }
        t08.throwUninitializedPropertyAccessException("job");
        return null;
    }

    @Override // defpackage.tm7
    @k1b
    public sxa getList() {
        return null;
    }

    public abstract boolean getOnCancelling();

    public abstract void invoke(@k1b Throwable th);

    @Override // defpackage.tm7
    public boolean isActive() {
        return true;
    }

    public final void setJob(@dza b78 b78Var) {
        this.d = b78Var;
    }

    @Override // defpackage.e49
    @dza
    public String toString() {
        return aj3.getClassSimpleName(this) + '@' + aj3.getHexAddress(this) + "[job@" + aj3.getHexAddress(getJob()) + g2.l;
    }
}
