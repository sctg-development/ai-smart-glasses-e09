package androidx.compose.ui.layout;

import defpackage.dza;
import defpackage.k1b;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class e implements z {
    public final int a;

    public e(int i) {
        this.a = i;
    }

    @Override // androidx.compose.ui.layout.z
    public boolean areCompatible(@k1b Object obj, @k1b Object obj2) {
        return true;
    }

    @Override // androidx.compose.ui.layout.z
    public void getSlotsToRetain(@dza z.a aVar) {
        if (aVar.size() > this.a) {
            Iterator<Object> it = aVar.iterator();
            int i = 0;
            while (it.hasNext()) {
                it.next();
                i++;
                if (i > this.a) {
                    it.remove();
                }
            }
        }
    }
}
