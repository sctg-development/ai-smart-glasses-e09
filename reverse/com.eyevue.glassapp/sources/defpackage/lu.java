package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class lu implements hkc {
    public static final int c = 0;
    public final int b;

    public lu(int i) {
        this.b = i;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!t08.areEqual(lu.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        t08.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.input.pointer.AndroidPointerIconType");
        return this.b == ((lu) obj).b;
    }

    public final int getType() {
        return this.b;
    }

    public int hashCode() {
        return this.b;
    }

    @dza
    public String toString() {
        return "AndroidPointerIcon(type=" + this.b + ')';
    }
}
