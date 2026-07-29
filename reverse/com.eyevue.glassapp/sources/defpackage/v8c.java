package defpackage;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;

/* JADX INFO: loaded from: classes5.dex */
public class v8c {
    public static f8c init(FragmentActivity fragmentActivity) {
        return new f8c(fragmentActivity);
    }

    public static boolean isGranted(Context context, String str) {
        return gx2.checkSelfPermission(context, str) == 0;
    }

    public static f8c init(Fragment fragment) {
        return new f8c(fragment);
    }
}
