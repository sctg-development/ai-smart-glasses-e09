package defpackage;

import android.view.View;
import androidx.transition.z;

/* JADX INFO: loaded from: classes3.dex */
@smd(19)
public class pjh extends z {
    public static boolean h = true;

    @Override // androidx.transition.z
    public void clearNonTransitionAlpha(@kya View view) {
    }

    @Override // androidx.transition.z
    @nrf({"NewApi"})
    public float getTransitionAlpha(@kya View view) {
        if (h) {
            try {
                return view.getTransitionAlpha();
            } catch (NoSuchMethodError unused) {
                h = false;
            }
        }
        return view.getAlpha();
    }

    @Override // androidx.transition.z
    public void saveNonTransitionAlpha(@kya View view) {
    }

    @Override // androidx.transition.z
    @nrf({"NewApi"})
    public void setTransitionAlpha(@kya View view, float f) {
        if (h) {
            try {
                view.setTransitionAlpha(f);
                return;
            } catch (NoSuchMethodError unused) {
                h = false;
            }
        }
        view.setAlpha(f);
    }
}
