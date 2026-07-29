package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public final class ca8 extends y98 {

    @dza
    public final i98 n;

    @dza
    public final List<String> o;
    public final int p;
    public int q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca8(@dza j78 j78Var, @dza i98 i98Var) {
        super(j78Var, i98Var, null, null, 12, null);
        t08.checkNotNullParameter(j78Var, "json");
        t08.checkNotNullParameter(i98Var, "value");
        this.n = i98Var;
        List<String> list = d92.toList(getValue().keySet());
        this.o = list;
        this.p = list.size() * 2;
        this.q = -1;
    }

    @Override // defpackage.y98, defpackage.vm2
    public int decodeElementIndex(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        int i = this.q;
        if (i >= this.p - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.q = i2;
        return i2;
    }

    @Override // defpackage.y98, defpackage.h2, defpackage.xwf, defpackage.vm2
    public void endStructure(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "descriptor");
    }

    @Override // defpackage.y98, defpackage.osa
    @dza
    public String k(@dza hhe hheVar, int i) {
        t08.checkNotNullParameter(hheVar, "descriptor");
        return this.o.get(i / 2);
    }

    @Override // defpackage.y98, defpackage.h2
    @dza
    public a88 o(@dza String str) {
        t08.checkNotNullParameter(str, "tag");
        return this.q % 2 == 0 ? c88.JsonPrimitive(str) : (a88) pg9.getValue(getValue(), str);
    }

    @Override // defpackage.y98, defpackage.h2
    @dza
    public i98 getValue() {
        return this.n;
    }
}
