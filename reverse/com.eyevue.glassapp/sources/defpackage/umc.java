package defpackage;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class umc {

    @dza
    public final ArrayList<tmc> a = new ArrayList<>();

    public final void addListener(@dza tmc tmcVar) {
        t08.checkNotNullParameter(tmcVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.a.add(tmcVar);
    }

    public final void onRelease() {
        for (int lastIndex = t82.getLastIndex(this.a); -1 < lastIndex; lastIndex--) {
            this.a.get(lastIndex).onRelease();
        }
    }

    public final void removeListener(@dza tmc tmcVar) {
        t08.checkNotNullParameter(tmcVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.a.remove(tmcVar);
    }
}
