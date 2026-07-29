package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import androidx.transition.l;

/* JADX INFO: loaded from: classes3.dex */
public class vt6 {
    private vt6() {
    }

    @l1b
    public static tt6 a(@kya View view, @kya ViewGroup viewGroup, @l1b Matrix matrix) {
        return Build.VERSION.SDK_INT == 28 ? ut6.a(view, viewGroup, matrix) : l.a(view, viewGroup, matrix);
    }

    public static void b(View view) {
        if (Build.VERSION.SDK_INT == 28) {
            ut6.b(view);
        } else {
            l.e(view);
        }
    }
}
