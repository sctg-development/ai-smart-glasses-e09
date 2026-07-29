package defpackage;

import androidx.lifecycle.q;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class rwh {
    @kya
    public static rwh combine(@kya List<rwh> continuations) {
        return continuations.get(0).a(continuations);
    }

    @kya
    @fpd({fpd.a.LIBRARY_GROUP})
    public abstract rwh a(@kya List<rwh> continuations);

    @kya
    public abstract zob enqueue();

    @kya
    public abstract lx8<List<wwh>> getWorkInfos();

    @kya
    public abstract q<List<wwh>> getWorkInfosLiveData();

    @kya
    public final rwh then(@kya gob work) {
        return then(Collections.singletonList(work));
    }

    @kya
    public abstract rwh then(@kya List<gob> work);
}
