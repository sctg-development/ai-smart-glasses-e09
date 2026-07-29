package defpackage;

import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class mp8 implements lp8 {

    @dza
    public static final mp8 a = new mp8();
    public static final int b = 0;

    private mp8() {
    }

    @Override // defpackage.lp8
    @dza
    public e animateItem(@dza e eVar, @k1b dl5<Float> dl5Var, @k1b dl5<gu7> dl5Var2, @k1b dl5<Float> dl5Var3) {
        return (dl5Var == null && dl5Var2 == null && dl5Var3 == null) ? eVar : eVar.then(new LazyLayoutAnimateItemElement(dl5Var, dl5Var2, dl5Var3));
    }
}
