package defpackage;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;

/* JADX INFO: loaded from: classes4.dex */
public class fjh<R> implements jog<R> {
    public final a a;

    public interface a {
        Animation build(Context context);
    }

    public fjh(a aVar) {
        this.a = aVar;
    }

    @Override // defpackage.jog
    public boolean transition(R r, jog.a aVar) {
        View view = aVar.getView();
        if (view == null) {
            return false;
        }
        view.clearAnimation();
        view.startAnimation(this.a.build(view.getContext()));
        return false;
    }
}
