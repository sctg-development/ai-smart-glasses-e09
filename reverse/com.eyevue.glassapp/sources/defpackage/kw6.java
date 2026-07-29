package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class kw6 extends qf8<iw6> {
    public final iw6 i;

    public kw6(List<pf8<iw6>> list) {
        super(list);
        iw6 iw6Var = list.get(0).b;
        int size = iw6Var != null ? iw6Var.getSize() : 0;
        this.i = new iw6(new float[size], new int[size]);
    }

    @Override // defpackage.pp0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public iw6 getValue(pf8<iw6> pf8Var, float f) {
        this.i.lerp(pf8Var.b, pf8Var.c, f);
        return this.i;
    }
}
