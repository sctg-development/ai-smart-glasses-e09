package defpackage;

import android.app.slice.Slice;
import android.app.slice.SliceSpec;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i63 {

    @dza
    public static final a c = new a(null);

    @dza
    public final String a;

    @dza
    public final mw0 b;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @smd(28)
        @k1b
        public final i63 createFrom$credentials_release(@dza Slice slice) {
            t08.checkNotNullParameter(slice, "slice");
            try {
                SliceSpec spec = slice.getSpec();
                String type = spec != null ? spec.getType() : null;
                if (t08.areEqual(type, p1c.g)) {
                    q1c q1cVarFromSlice = q1c.m.fromSlice(slice);
                    t08.checkNotNull(q1cVarFromSlice);
                    return q1cVarFromSlice;
                }
                if (t08.areEqual(type, z0d.f)) {
                    c1d c1dVarFromSlice = c1d.m.fromSlice(slice);
                    t08.checkNotNull(c1dVarFromSlice);
                    return c1dVarFromSlice;
                }
                ec3 ec3VarFromSlice = ec3.n.fromSlice(slice);
                t08.checkNotNull(ec3VarFromSlice);
                return ec3VarFromSlice;
            } catch (Exception unused) {
                return ec3.n.fromSlice(slice);
            }
        }

        @lb8
        @smd(28)
        @k1b
        public final Slice toSlice$credentials_release(@dza i63 i63Var) {
            t08.checkNotNullParameter(i63Var, "entry");
            if (i63Var instanceof q1c) {
                return q1c.m.toSlice((q1c) i63Var);
            }
            if (i63Var instanceof c1d) {
                return c1d.m.toSlice((c1d) i63Var);
            }
            if (i63Var instanceof ec3) {
                return ec3.n.toSlice((ec3) i63Var);
            }
            return null;
        }

        private a() {
        }
    }

    public i63(@dza String str, @dza mw0 mw0Var) {
        t08.checkNotNullParameter(str, "type");
        t08.checkNotNullParameter(mw0Var, "beginGetCredentialOption");
        this.a = str;
        this.b = mw0Var;
    }

    @dza
    public final mw0 getBeginGetCredentialOption() {
        return this.b;
    }

    @dza
    @fpd({fpd.a.LIBRARY_GROUP})
    public String getType() {
        return this.a;
    }
}
