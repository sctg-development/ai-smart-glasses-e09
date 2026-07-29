package defpackage;

import android.view.PointerIcon;

/* JADX INFO: loaded from: classes.dex */
public final class lkc {

    @dza
    public static final hkc a = new lu(1000);

    @dza
    public static final hkc b = new lu(1007);

    @dza
    public static final hkc c = new lu(1008);

    @dza
    public static final hkc d = new lu(1002);

    @dza
    public static final hkc PointerIcon(@dza PointerIcon pointerIcon) {
        return new ku(pointerIcon);
    }

    @dza
    public static final hkc getPointerIconCrosshair() {
        return b;
    }

    @dza
    public static final hkc getPointerIconDefault() {
        return a;
    }

    @dza
    public static final hkc getPointerIconHand() {
        return d;
    }

    @dza
    public static final hkc getPointerIconText() {
        return c;
    }

    @dza
    public static final hkc PointerIcon(int i) {
        return new lu(i);
    }
}
