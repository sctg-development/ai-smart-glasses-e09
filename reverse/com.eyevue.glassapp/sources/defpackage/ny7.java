package defpackage;

import androidx.core.app.NotificationCompat;

/* JADX INFO: loaded from: classes6.dex */
@ex7
public final class ny7 {
    public final iy7 a;

    public ny7(iy7 iy7Var) {
        this.a = (iy7) bqc.checkNotNull(iy7Var, NotificationCompat.CATEGORY_TRANSPORT);
    }

    public Object geRawMethodName(hea<?, ?> heaVar) {
        return heaVar.a(this.a.ordinal());
    }

    public void setRawMethodName(hea<?, ?> heaVar, Object obj) {
        heaVar.b(this.a.ordinal(), obj);
    }
}
