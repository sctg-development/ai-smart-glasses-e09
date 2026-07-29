package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class o4f {
    public static final int c = 0;

    @dza
    public final gm6<xu7, gu7> a;

    @dza
    public final dl5<gu7> b;

    /* JADX WARN: Multi-variable type inference failed */
    public o4f(@dza gm6<? super xu7, gu7> gm6Var, @dza dl5<gu7> dl5Var) {
        this.a = gm6Var;
        this.b = dl5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ o4f copy$default(o4f o4fVar, gm6 gm6Var, dl5 dl5Var, int i, Object obj) {
        if ((i & 1) != 0) {
            gm6Var = o4fVar.a;
        }
        if ((i & 2) != 0) {
            dl5Var = o4fVar.b;
        }
        return o4fVar.copy(gm6Var, dl5Var);
    }

    @dza
    public final gm6<xu7, gu7> component1() {
        return this.a;
    }

    @dza
    public final dl5<gu7> component2() {
        return this.b;
    }

    @dza
    public final o4f copy(@dza gm6<? super xu7, gu7> gm6Var, @dza dl5<gu7> dl5Var) {
        return new o4f(gm6Var, dl5Var);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o4f)) {
            return false;
        }
        o4f o4fVar = (o4f) obj;
        return t08.areEqual(this.a, o4fVar.a) && t08.areEqual(this.b, o4fVar.b);
    }

    @dza
    public final dl5<gu7> getAnimationSpec() {
        return this.b;
    }

    @dza
    public final gm6<xu7, gu7> getSlideOffset() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @dza
    public String toString() {
        return "Slide(slideOffset=" + this.a + ", animationSpec=" + this.b + ')';
    }
}
