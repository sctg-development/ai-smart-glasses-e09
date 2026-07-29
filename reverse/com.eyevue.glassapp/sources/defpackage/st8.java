package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class st8 implements id6 {
    public final float a;

    public st8(float f) {
        this.a = f;
    }

    private final float component1() {
        return this.a;
    }

    public static /* synthetic */ st8 copy$default(st8 st8Var, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = st8Var.a;
        }
        return st8Var.copy(f);
    }

    @Override // defpackage.id6
    public float convertDpToSp(float f) {
        return f / this.a;
    }

    @Override // defpackage.id6
    public float convertSpToDp(float f) {
        return f * this.a;
    }

    @dza
    public final st8 copy(float f) {
        return new st8(f);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof st8) && Float.compare(this.a, ((st8) obj).a) == 0;
    }

    public int hashCode() {
        return Float.hashCode(this.a);
    }

    @dza
    public String toString() {
        return "LinearFontScaleConverter(fontScale=" + this.a + ')';
    }
}
