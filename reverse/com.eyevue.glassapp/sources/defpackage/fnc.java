package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class fnc {
    public static final int g = 0;
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public fnc(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = z5;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fnc)) {
            return false;
        }
        fnc fncVar = (fnc) obj;
        return this.a == fncVar.a && this.b == fncVar.b && this.c == fncVar.c && this.d == fncVar.d && this.e == fncVar.e && this.f == fncVar.f;
    }

    public final boolean getClippingEnabled() {
        return (this.a & 512) == 0;
    }

    public final boolean getDismissOnBackPress() {
        return this.c;
    }

    public final boolean getDismissOnClickOutside() {
        return this.d;
    }

    public final boolean getExcludeFromSystemGesture() {
        return this.e;
    }

    public final int getFlags$ui_release() {
        return this.a;
    }

    public final boolean getFocusable() {
        return (this.a & 8) == 0;
    }

    public final boolean getInheritSecurePolicy$ui_release() {
        return this.b;
    }

    @dza
    public final dbe getSecurePolicy() {
        if (this.b) {
            return dbe.Inherit;
        }
        return (this.a & 8192) == 0 ? dbe.SecureOff : dbe.SecureOn;
    }

    public final boolean getUsePlatformDefaultWidth() {
        return this.f;
    }

    public int hashCode() {
        return (((((((((this.a * 31) + Boolean.hashCode(this.b)) * 31) + Boolean.hashCode(this.c)) * 31) + Boolean.hashCode(this.d)) * 31) + Boolean.hashCode(this.e)) * 31) + Boolean.hashCode(this.f);
    }

    public /* synthetic */ fnc(int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, int i2, oo3 oo3Var) {
        this(i, (i2 & 2) != 0 ? true : z, (i2 & 4) != 0 ? true : z2, (i2 & 8) != 0 ? true : z3, (i2 & 16) == 0 ? z4 : true, (i2 & 32) != 0 ? false : z5);
    }

    public /* synthetic */ fnc(boolean z, boolean z2, boolean z3, boolean z4, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? true : z3, (i & 8) != 0 ? true : z4);
    }

    public fnc(boolean z, boolean z2, boolean z3, boolean z4) {
        this(z, z2, z3, dbe.Inherit, true, z4);
    }

    public /* synthetic */ fnc(boolean z, boolean z2, boolean z3, dbe dbeVar, boolean z4, boolean z5, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? true : z3, (i & 8) != 0 ? dbe.Inherit : dbeVar, (i & 16) != 0 ? true : z4, (i & 32) == 0 ? z5 : true);
    }

    public fnc(boolean z, boolean z2, boolean z3, @dza dbe dbeVar, boolean z4, boolean z5) {
        this(z, z2, z3, dbeVar, z4, z5, false);
    }

    public /* synthetic */ fnc(boolean z, boolean z2, boolean z3, dbe dbeVar, boolean z4, boolean z5, boolean z6, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? true : z3, (i & 8) != 0 ? dbe.Inherit : dbeVar, (i & 16) != 0 ? true : z4, (i & 32) == 0 ? z5 : true, (i & 64) != 0 ? false : z6);
    }

    public fnc(boolean z, boolean z2, boolean z3, @dza dbe dbeVar, boolean z4, boolean z5, boolean z6) {
        this(mu.createFlags(z, dbeVar, z5), dbeVar == dbe.Inherit, z2, z3, z4, z6);
    }
}
