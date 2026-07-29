package defpackage;

import android.text.style.ClickableSpan;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class ol2 extends ClickableSpan {

    @dza
    public final eu8 a;

    public ol2(@dza eu8 eu8Var) {
        this.a = eu8Var;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(@dza View view) {
        hu8 linkInteractionListener = this.a.getLinkInteractionListener();
        if (linkInteractionListener != null) {
            linkInteractionListener.onClick(this.a);
        }
    }
}
