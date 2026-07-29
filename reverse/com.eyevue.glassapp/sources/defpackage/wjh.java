package defpackage;

import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
@smd(23)
public class wjh extends ujh {
    public static boolean m = true;

    @Override // androidx.transition.z
    @nrf({"NewApi"})
    public void setTransitionVisibility(@kya View view, int i) {
        if (Build.VERSION.SDK_INT == 28) {
            super.setTransitionVisibility(view, i);
        } else if (m) {
            try {
                view.setTransitionVisibility(i);
            } catch (NoSuchMethodError unused) {
                m = false;
            }
        }
    }
}
