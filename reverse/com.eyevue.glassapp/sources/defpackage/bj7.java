package defpackage;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes6.dex */
public class bj7 extends aj7 {
    public static final String a = "%";
    public static final String b = "em";

    public int a(@kya yi7.a aVar, int i, float f) {
        return (int) ((b.equals(aVar.b) ? aVar.a * f : aVar.a) + 0.5f);
    }

    @kya
    public Rect b(@l1b yi7 yi7Var, @kya Rect rect, int i, float f) {
        Rect rect2;
        if (yi7Var == null) {
            int iWidth = rect.width();
            if (iWidth > i) {
                return new Rect(0, 0, i, (int) ((rect.height() / (iWidth / i)) + 0.5f));
            }
            return rect;
        }
        yi7.a aVar = yi7Var.a;
        yi7.a aVar2 = yi7Var.b;
        int iWidth2 = rect.width();
        int iHeight = rect.height();
        float f2 = iWidth2 / iHeight;
        if (aVar != null) {
            int iA = a.equals(aVar.b) ? (int) ((i * (aVar.a / 100.0f)) + 0.5f) : a(aVar, iWidth2, f);
            rect2 = new Rect(0, 0, iA, (aVar2 == null || a.equals(aVar2.b)) ? (int) ((iA / f2) + 0.5f) : a(aVar2, iHeight, f));
        } else {
            if (aVar2 == null || a.equals(aVar2.b)) {
                return rect;
            }
            int iA2 = a(aVar2, iHeight, f);
            rect2 = new Rect(0, 0, (int) ((iA2 * f2) + 0.5f), iA2);
        }
        return rect2;
    }

    @Override // defpackage.aj7
    @kya
    public Rect resolveImageSize(@kya h90 h90Var) {
        return b(h90Var.getImageSize(), h90Var.getResult().getBounds(), h90Var.getLastKnownCanvasWidth(), h90Var.getLastKnowTextSize());
    }
}
