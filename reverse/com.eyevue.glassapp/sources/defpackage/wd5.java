package defpackage;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.a;

/* JADX INFO: loaded from: classes4.dex */
public class wd5 extends a {
    public static final float b = 0.5f;

    @Override // com.google.android.material.tabs.a
    public void d(TabLayout tabLayout, View view, View view2, float f, @kya Drawable drawable) {
        if (f >= 0.5f) {
            view = view2;
        }
        RectF rectFA = a.a(tabLayout, view);
        float fLerp = f < 0.5f ? qy.lerp(1.0f, 0.0f, 0.0f, 0.5f, f) : qy.lerp(0.0f, 1.0f, 0.5f, 1.0f, f);
        drawable.setBounds((int) rectFA.left, drawable.getBounds().top, (int) rectFA.right, drawable.getBounds().bottom);
        drawable.setAlpha((int) (fLerp * 255.0f));
    }
}
