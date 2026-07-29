package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class e9e extends e.d implements crg {

    @dza
    public static final a Z = new a(null);
    public static final int g1 = 8;

    @dza
    public final Object X = Z;
    public boolean Y;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public e9e(boolean z) {
        this.Y = z;
    }

    public final boolean getEnabled() {
        return this.Y;
    }

    @Override // defpackage.crg
    @dza
    public Object getTraverseKey() {
        return this.X;
    }

    public final void update(boolean z) {
        this.Y = z;
    }
}
