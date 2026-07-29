package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
@o1d
public abstract class m82<E, C extends Collection<? extends E>, B> extends h82<E, C, B> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m82(@dza tc8<E> tc8Var) {
        super(tc8Var, null);
        t08.checkNotNullParameter(tc8Var, "element");
    }

    @Override // defpackage.t0
    @dza
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Iterator<E> collectionIterator(@dza C c) {
        t08.checkNotNullParameter(c, "<this>");
        return c.iterator();
    }

    @Override // defpackage.t0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public int collectionSize(@dza C c) {
        t08.checkNotNullParameter(c, "<this>");
        return c.size();
    }
}
