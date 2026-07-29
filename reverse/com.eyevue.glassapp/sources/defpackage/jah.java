package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class jah implements yfe<iah> {
    public static final int b = 8;

    @dza
    public final List<iah> a = new ArrayList();

    @Override // defpackage.yfe
    @dza
    public Iterator<iah> iterator() {
        return this.a.iterator();
    }

    public final void set(@dza String str, @k1b Object obj) {
        this.a.add(new iah(str, obj));
    }
}
