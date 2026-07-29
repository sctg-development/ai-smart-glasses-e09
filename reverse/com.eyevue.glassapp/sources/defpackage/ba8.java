package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes7.dex */
public final class ba8 extends j2 {

    @dza
    public final ArrayList<a88> g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ba8(@dza j78 j78Var, @dza gm6<? super a88, u1h> gm6Var) {
        super(j78Var, gm6Var, null);
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(gm6Var, "nodeConsumer");
        this.g = new ArrayList<>();
    }

    @Override // defpackage.j2
    @dza
    public a88 getCurrent() {
        return new k78(this.g);
    }

    @Override // defpackage.j2, defpackage.psa
    @dza
    public String h(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return String.valueOf(i);
    }

    @Override // defpackage.j2
    public void putElement(@dza String str, @dza a88 a88Var) {
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(a88Var, "element");
        this.g.add(Integer.parseInt(str), a88Var);
    }
}
