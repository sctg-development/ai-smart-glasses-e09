package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class vgd {
    @fpd({fpd.a.LIBRARY_GROUP})
    public vgd() {
    }

    @kya
    public static vgd combine(@kya List<vgd> continuations) {
        return continuations.get(0).a(continuations);
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public abstract vgd a(@kya List<vgd> continuations);

    @kya
    public abstract lx8<Void> enqueue();

    @kya
    public final vgd then(@kya gob work) {
        return then(Collections.singletonList(work));
    }

    @kya
    public abstract vgd then(@kya List<gob> work);
}
