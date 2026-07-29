package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public abstract class m03 implements lpe {
    public static final int e = 0;

    @dza
    public final s03 a;

    @dza
    public final s03 b;

    @dza
    public final s03 c;

    @dza
    public final s03 d;

    public m03(@dza s03 s03Var, @dza s03 s03Var2, @dza s03 s03Var3, @dza s03 s03Var4) {
        this.a = s03Var;
        this.b = s03Var2;
        this.c = s03Var3;
        this.d = s03Var4;
    }

    public static /* synthetic */ m03 copy$default(m03 m03Var, s03 s03Var, s03 s03Var2, s03 s03Var3, s03 s03Var4, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            s03Var = m03Var.a;
        }
        if ((i & 2) != 0) {
            s03Var2 = m03Var.b;
        }
        if ((i & 4) != 0) {
            s03Var3 = m03Var.c;
        }
        if ((i & 8) != 0) {
            s03Var4 = m03Var.d;
        }
        return m03Var.copy(s03Var, s03Var2, s03Var3, s03Var4);
    }

    @dza
    public final m03 copy(@dza s03 s03Var) {
        return copy(s03Var, s03Var, s03Var, s03Var);
    }

    @dza
    public abstract m03 copy(@dza s03 s03Var, @dza s03 s03Var2, @dza s03 s03Var3, @dza s03 s03Var4);

    @dza
    /* JADX INFO: renamed from: createOutline-LjSzlW0 */
    public abstract vrb mo3149createOutlineLjSzlW0(long j, float f, float f2, float f3, float f4, @dza ti8 ti8Var);

    @Override // defpackage.lpe
    @dza
    /* JADX INFO: renamed from: createOutline-Pq9zytI */
    public final vrb mo3047createOutlinePq9zytI(long j, @dza ti8 ti8Var, @dza cz3 cz3Var) {
        float fMo3916toPxTmRCtEA = this.a.mo3916toPxTmRCtEA(j, cz3Var);
        float fMo3916toPxTmRCtEA2 = this.b.mo3916toPxTmRCtEA(j, cz3Var);
        float fMo3916toPxTmRCtEA3 = this.c.mo3916toPxTmRCtEA(j, cz3Var);
        float fMo3916toPxTmRCtEA4 = this.d.mo3916toPxTmRCtEA(j, cz3Var);
        float fM4817getMinDimensionimpl = v3f.m4817getMinDimensionimpl(j);
        float f = fMo3916toPxTmRCtEA + fMo3916toPxTmRCtEA4;
        if (f > fM4817getMinDimensionimpl) {
            float f2 = fM4817getMinDimensionimpl / f;
            fMo3916toPxTmRCtEA *= f2;
            fMo3916toPxTmRCtEA4 *= f2;
        }
        float f3 = fMo3916toPxTmRCtEA4;
        float f4 = fMo3916toPxTmRCtEA2 + fMo3916toPxTmRCtEA3;
        if (f4 > fM4817getMinDimensionimpl) {
            float f5 = fM4817getMinDimensionimpl / f4;
            fMo3916toPxTmRCtEA2 *= f5;
            fMo3916toPxTmRCtEA3 *= f5;
        }
        if (fMo3916toPxTmRCtEA >= 0.0f && fMo3916toPxTmRCtEA2 >= 0.0f && fMo3916toPxTmRCtEA3 >= 0.0f && f3 >= 0.0f) {
            return mo3149createOutlineLjSzlW0(j, fMo3916toPxTmRCtEA, fMo3916toPxTmRCtEA2, fMo3916toPxTmRCtEA3, f3, ti8Var);
        }
        throw new IllegalArgumentException(("Corner size in Px can't be negative(topStart = " + fMo3916toPxTmRCtEA + ", topEnd = " + fMo3916toPxTmRCtEA2 + ", bottomEnd = " + fMo3916toPxTmRCtEA3 + ", bottomStart = " + f3 + ")!").toString());
    }

    @dza
    public final s03 getBottomEnd() {
        return this.c;
    }

    @dza
    public final s03 getBottomStart() {
        return this.d;
    }

    @dza
    public final s03 getTopEnd() {
        return this.b;
    }

    @dza
    public final s03 getTopStart() {
        return this.a;
    }
}
