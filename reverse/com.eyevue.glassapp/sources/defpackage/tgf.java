package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public class tgf {

    @dza
    public static final a c = new a(null);
    public static final int d = 8;

    @dza
    public static final tgf e = new tgf(null, null);

    @k1b
    public final ri8 a;

    @k1b
    public final d5g b;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final tgf getEmpty() {
            return tgf.e;
        }

        private a() {
        }
    }

    public tgf(@k1b ri8 ri8Var, @k1b d5g d5gVar) {
        this.a = ri8Var;
        this.b = d5gVar;
    }

    public static /* synthetic */ tgf copy$default(tgf tgfVar, ri8 ri8Var, d5g d5gVar, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            ri8Var = tgfVar.a;
        }
        if ((i & 2) != 0) {
            d5gVar = tgfVar.b;
        }
        return tgfVar.copy(ri8Var, d5gVar);
    }

    @dza
    public final tgf copy(@k1b ri8 ri8Var, @k1b d5g d5gVar) {
        return new tgf(ri8Var, d5gVar);
    }

    @k1b
    public final ri8 getLayoutCoordinates() {
        return this.a;
    }

    @k1b
    public w1c getPathForRange(int i, int i2) {
        d5g d5gVar = this.b;
        if (d5gVar != null) {
            return d5gVar.getPathForRange(i, i2);
        }
        return null;
    }

    public boolean getShouldClip() {
        d5g d5gVar = this.b;
        return (d5gVar == null || w5g.m5003equalsimpl0(d5gVar.getLayoutInput().m998getOverflowgIe3tQ8(), w5g.b.m5012getVisiblegIe3tQ8()) || !d5gVar.getHasVisualOverflow()) ? false : true;
    }

    @k1b
    public final d5g getTextLayoutResult() {
        return this.b;
    }
}
