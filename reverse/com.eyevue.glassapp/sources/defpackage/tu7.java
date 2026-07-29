package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class tu7 {
    public static final int b = 8;
    public int a;

    public tu7() {
        this(0, 1, null);
    }

    public final int getElement() {
        return this.a;
    }

    public final void setElement(int i) {
        this.a = i;
    }

    @dza
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("IntRef(element = ");
        sb.append(this.a);
        sb.append(")@");
        String string = Integer.toString(hashCode(), pu1.checkRadix(16));
        t08.checkNotNullExpressionValue(string, "toString(this, checkRadix(radix))");
        sb.append(string);
        return sb.toString();
    }

    public tu7(int i) {
        this.a = i;
    }

    public /* synthetic */ tu7(int i, int i2, oo3 oo3Var) {
        this((i2 & 1) != 0 ? 0 : i);
    }
}
