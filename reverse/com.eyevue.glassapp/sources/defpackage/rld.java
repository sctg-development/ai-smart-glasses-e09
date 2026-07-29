package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@o55
public final class rld implements gm6<Boolean, u1h> {
    public static final int b = 8;

    @k1b
    public blc a;

    @k1b
    public final blc getPointerInteropFilter$ui_release() {
        return this.a;
    }

    @Override // defpackage.gm6
    public /* bridge */ /* synthetic */ u1h invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return u1h.a;
    }

    public final void setPointerInteropFilter$ui_release(@k1b blc blcVar) {
        this.a = blcVar;
    }

    public void invoke(boolean z) {
        blc blcVar = this.a;
        if (blcVar == null) {
            return;
        }
        blcVar.setDisallowIntercept$ui_release(z);
    }
}
