package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public class qih<R> implements jog<R> {
    public final a a;

    public interface a {
        void animate(View view);
    }

    public qih(a aVar) {
        this.a = aVar;
    }

    @Override // defpackage.jog
    public boolean transition(R r, jog.a aVar) {
        if (aVar.getView() == null) {
            return false;
        }
        this.a.animate(aVar.getView());
        return false;
    }
}
