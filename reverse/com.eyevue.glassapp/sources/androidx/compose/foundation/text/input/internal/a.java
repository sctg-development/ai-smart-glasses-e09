package androidx.compose.foundation.text.input.internal;

import androidx.compose.ui.e;
import defpackage.dr8;
import defpackage.dza;
import defpackage.k3g;
import defpackage.xq8;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    @dza
    public static final e legacyTextInputAdapter(@dza e eVar, @dza xq8 xq8Var, @dza dr8 dr8Var, @dza k3g k3gVar) {
        return eVar.then(new LegacyAdaptingPlatformTextInputModifier(xq8Var, dr8Var, k3gVar));
    }
}
