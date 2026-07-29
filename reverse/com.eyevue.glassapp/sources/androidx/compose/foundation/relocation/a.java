package androidx.compose.foundation.relocation;

import androidx.compose.ui.e;
import defpackage.dza;
import defpackage.u55;
import defpackage.vb1;
import defpackage.wb1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a {
    @dza
    @u55
    public static final vb1 BringIntoViewRequester() {
        return new wb1();
    }

    @dza
    @u55
    public static final e bringIntoViewRequester(@dza e eVar, @dza vb1 vb1Var) {
        return eVar.then(new BringIntoViewRequesterElement(vb1Var));
    }
}
