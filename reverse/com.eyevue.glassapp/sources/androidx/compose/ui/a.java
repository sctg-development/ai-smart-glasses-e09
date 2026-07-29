package androidx.compose.ui;

import defpackage.ah8;
import defpackage.ddf;
import defpackage.dza;
import defpackage.g2;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.t08;
import defpackage.wm6;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class a implements e {
    public static final int c = 0;

    @dza
    public final e a;

    @dza
    public final e b;

    /* JADX INFO: renamed from: androidx.compose.ui.a$a, reason: collision with other inner class name */
    public static final class C0097a extends ah8 implements wm6<String, e.c, String> {
        public static final C0097a a = new C0097a();

        public C0097a() {
            super(2);
        }

        @Override // defpackage.wm6
        @dza
        public final String invoke(@dza String str, @dza e.c cVar) {
            if (str.length() == 0) {
                return cVar.toString();
            }
            return str + ", " + cVar;
        }
    }

    public a(@dza e eVar, @dza e eVar2) {
        this.a = eVar;
        this.b = eVar2;
    }

    @Override // androidx.compose.ui.e
    public boolean all(@dza gm6<? super e.c, Boolean> gm6Var) {
        return this.a.all(gm6Var) && this.b.all(gm6Var);
    }

    @Override // androidx.compose.ui.e
    public boolean any(@dza gm6<? super e.c, Boolean> gm6Var) {
        return this.a.any(gm6Var) || this.b.any(gm6Var);
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (t08.areEqual(this.a, aVar.a) && t08.areEqual(this.b, aVar.b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.e
    public <R> R foldIn(R r, @dza wm6<? super R, ? super e.c, ? extends R> wm6Var) {
        return (R) this.b.foldIn(this.a.foldIn(r, wm6Var), wm6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.e
    public <R> R foldOut(R r, @dza wm6<? super e.c, ? super R, ? extends R> wm6Var) {
        return (R) this.a.foldOut(this.b.foldOut(r, wm6Var), wm6Var);
    }

    @dza
    public final e getInner$ui_release() {
        return this.b;
    }

    @dza
    public final e getOuter$ui_release() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    @dza
    public String toString() {
        return g2.k + ((String) foldIn("", C0097a.a)) + g2.l;
    }
}
