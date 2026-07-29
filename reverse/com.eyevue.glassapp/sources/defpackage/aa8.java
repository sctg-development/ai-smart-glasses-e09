package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class aa8 extends h2 {

    @dza
    public final k78 j;
    public final int k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa8(@dza j78 j78Var, @dza k78 k78Var) {
        super(j78Var, k78Var, null, 4, null);
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(k78Var, "value");
        this.j = k78Var;
        this.k = getValue().size();
        this.l = -1;
    }

    @Override // defpackage.vm2
    public int decodeElementIndex(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        int i = this.l;
        if (i >= this.k - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.l = i2;
        return i2;
    }

    @Override // defpackage.h2
    @dza
    public k78 getValue() {
        return this.j;
    }

    @Override // defpackage.osa
    @dza
    public String k(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return String.valueOf(i);
    }

    @Override // defpackage.h2
    @dza
    public a88 o(@dza String str) {
        t08.checkNotNullParameter(str, "tag");
        return getValue().get(Integer.parseInt(str));
    }
}
