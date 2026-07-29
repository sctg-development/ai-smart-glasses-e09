package defpackage;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ko2 {
    public final List<isg> a = new ArrayList();

    public void a(isg isgVar) {
        this.a.add(isgVar);
    }

    public void apply(Path path) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            h9h.applyTrimPathIfNeeded(path, this.a.get(size));
        }
    }
}
