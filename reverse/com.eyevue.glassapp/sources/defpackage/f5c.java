package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes5.dex */
public class f5c extends k2i {

    public interface a {
        void onError(dbf dbfVar);

        void onPaused();

        void onPercent(int i, int i2, int i3);

        void onResume();

        void onStoped();
    }

    public f5c(Context context) {
        super(context);
    }

    public boolean play(t1i t1iVar, a aVar) {
        setListener(aVar);
        return play(t1iVar);
    }

    public boolean rePlay(t1i t1iVar, a aVar) {
        super.D(0);
        return play(t1iVar, aVar);
    }

    public f5c(Context context, int i, boolean z, boolean z2, boolean z3) {
        super(context, i, z, z2, z3);
    }
}
