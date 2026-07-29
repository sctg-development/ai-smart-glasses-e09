package defpackage;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class vhh {
    private vhh() {
    }

    @be9
    @kya
    @Deprecated
    public static thh of(@kya FragmentActivity fragmentActivity) {
        return fragmentActivity.getViewModelStore();
    }

    @be9
    @kya
    @Deprecated
    public static thh of(@kya Fragment fragment) {
        return fragment.getViewModelStore();
    }
}
