package defpackage;

import androidx.compose.animation.g;
import androidx.compose.animation.h;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class ox implements nx, tx {
    public final /* synthetic */ tx a;

    public ox(@dza tx txVar) {
        this.a = txVar;
    }

    @Override // defpackage.tx
    @dza
    public e animateEnterExit(@dza e eVar, @dza g gVar, @dza h hVar, @dza String str) {
        return this.a.animateEnterExit(eVar, gVar, hVar, str);
    }

    @Override // defpackage.tx
    @dza
    public hog<yu4> getTransition() {
        return this.a.getTransition();
    }
}
