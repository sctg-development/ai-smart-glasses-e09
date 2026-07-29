package androidx.lifecycle;

import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import defpackage.be9;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class g0 {

    @Deprecated
    public static class a extends f0.a {
        @Deprecated
        public a(@kya Application application) {
            super(application);
        }
    }

    @Deprecated
    public g0() {
    }

    @be9
    @kya
    @Deprecated
    public static f0 of(@kya Fragment fragment) {
        return new f0(fragment);
    }

    @be9
    @kya
    @Deprecated
    public static f0 of(@kya FragmentActivity fragmentActivity) {
        return new f0(fragmentActivity);
    }

    @be9
    @kya
    @Deprecated
    public static f0 of(@kya Fragment fragment, @l1b f0.c cVar) {
        if (cVar == null) {
            cVar = fragment.getDefaultViewModelProviderFactory();
        }
        return new f0(fragment.getViewModelStore(), cVar);
    }

    @be9
    @kya
    @Deprecated
    public static f0 of(@kya FragmentActivity fragmentActivity, @l1b f0.c cVar) {
        if (cVar == null) {
            cVar = fragmentActivity.getDefaultViewModelProviderFactory();
        }
        return new f0(fragmentActivity.getViewModelStore(), cVar);
    }
}
