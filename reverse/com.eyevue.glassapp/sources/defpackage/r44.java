package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class r44 {
    public static final int f = 0;
    public final boolean a;
    public final boolean b;

    @dza
    public final dbe c;
    public final boolean d;
    public final boolean e;

    public r44() {
        this(false, false, null, false, false, 31, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r44)) {
            return false;
        }
        r44 r44Var = (r44) obj;
        return this.a == r44Var.a && this.b == r44Var.b && this.c == r44Var.c && this.d == r44Var.d && this.e == r44Var.e;
    }

    public final boolean getDecorFitsSystemWindows() {
        return this.e;
    }

    public final boolean getDismissOnBackPress() {
        return this.a;
    }

    public final boolean getDismissOnClickOutside() {
        return this.b;
    }

    @dza
    public final dbe getSecurePolicy() {
        return this.c;
    }

    public final boolean getUsePlatformDefaultWidth() {
        return this.d;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.a) * 31) + Boolean.hashCode(this.b)) * 31) + this.c.hashCode()) * 31) + Boolean.hashCode(this.d)) * 31) + Boolean.hashCode(this.e);
    }

    public r44(boolean z, boolean z2, @dza dbe dbeVar, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = dbeVar;
        this.d = z3;
        this.e = z4;
    }

    public /* synthetic */ r44(boolean z, boolean z2, dbe dbeVar, boolean z3, boolean z4, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? dbe.Inherit : dbeVar, (i & 8) != 0 ? true : z3, (i & 16) != 0 ? true : z4);
    }

    public /* synthetic */ r44(boolean z, boolean z2, boolean z3, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? true : z3);
    }

    public r44(boolean z, boolean z2, boolean z3) {
        this(z, z2, dbe.Inherit, z3, true);
    }

    public /* synthetic */ r44(boolean z, boolean z2, dbe dbeVar, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? dbe.Inherit : dbeVar);
    }

    @qz3(level = uz3.HIDDEN, message = "Maintained for binary compatibility")
    public /* synthetic */ r44(boolean z, boolean z2, dbe dbeVar) {
        this(z, z2, dbeVar, true, true);
    }
}
