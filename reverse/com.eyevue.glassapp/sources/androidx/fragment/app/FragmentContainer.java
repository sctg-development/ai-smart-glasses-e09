package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import defpackage.kya;
import defpackage.l1b;
import defpackage.me7;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentContainer {
    @kya
    @Deprecated
    public Fragment instantiate(@kya Context context, @kya String str, @l1b Bundle bundle) {
        return Fragment.instantiate(context, str, bundle);
    }

    @l1b
    public abstract View onFindViewById(@me7 int i);

    public abstract boolean onHasView();
}
