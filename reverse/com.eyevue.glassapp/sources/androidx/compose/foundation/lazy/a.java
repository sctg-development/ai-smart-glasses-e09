package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement;
import androidx.compose.ui.e;
import defpackage.ddf;
import defpackage.dl5;
import defpackage.dza;
import defpackage.gu7;
import defpackage.k1b;
import defpackage.km8;
import defpackage.uoa;
import defpackage.v6f;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class a implements km8 {
    public static final int c = 0;

    @dza
    public uoa a = v6f.mutableIntStateOf(Integer.MAX_VALUE);

    @dza
    public uoa b = v6f.mutableIntStateOf(Integer.MAX_VALUE);

    @Override // defpackage.km8
    @dza
    public e animateItem(@dza e eVar, @k1b dl5<Float> dl5Var, @k1b dl5<gu7> dl5Var2, @k1b dl5<Float> dl5Var3) {
        return (dl5Var == null && dl5Var2 == null && dl5Var3 == null) ? eVar : eVar.then(new LazyLayoutAnimateItemElement(dl5Var, dl5Var2, dl5Var3));
    }

    @Override // defpackage.km8
    @dza
    public e fillParentMaxHeight(@dza e eVar, float f) {
        return eVar.then(new ParentSizeElement(f, null, this.b, "fillParentMaxHeight", 2, null));
    }

    @Override // defpackage.km8
    @dza
    public e fillParentMaxSize(@dza e eVar, float f) {
        return eVar.then(new ParentSizeElement(f, this.a, this.b, "fillParentMaxSize"));
    }

    @Override // defpackage.km8
    @dza
    public e fillParentMaxWidth(@dza e eVar, float f) {
        return eVar.then(new ParentSizeElement(f, this.a, null, "fillParentMaxWidth", 4, null));
    }

    public final void setMaxSize(int i, int i2) {
        this.a.setIntValue(i);
        this.b.setIntValue(i2);
    }
}
