package defpackage;

import android.view.PointerIcon;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class ku implements hkc {
    public static final int c = 0;

    @dza
    public final PointerIcon b;

    public ku(@dza PointerIcon pointerIcon) {
        this.b = pointerIcon;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!t08.areEqual(ku.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIcon");
        return t08.areEqual(this.b, ((ku) obj).b);
    }

    @dza
    public final PointerIcon getPointerIcon() {
        return this.b;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    @dza
    public String toString() {
        return "AndroidPointerIcon(pointerIcon=" + this.b + ')';
    }
}
