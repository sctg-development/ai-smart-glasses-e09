package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
@smd(22)
public class ujh extends sjh {
    public static boolean l = true;

    @Override // androidx.transition.z
    @nrf({"NewApi"})
    public void setLeftTopRightBottom(@kya View view, int i, int i2, int i3, int i4) {
        if (l) {
            try {
                view.setLeftTopRightBottom(i, i2, i3, i4);
            } catch (NoSuchMethodError unused) {
                l = false;
            }
        }
    }
}
