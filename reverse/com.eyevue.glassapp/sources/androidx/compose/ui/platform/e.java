package androidx.compose.ui.platform;

import android.view.View;
import defpackage.dza;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.mkh;
import defpackage.tsd;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
@mkh
public interface e extends tsd {

    @dza
    public static final a n0 = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        @k1b
        public static gm6<? super e, u1h> b;

        private a() {
        }

        @mkh
        public static /* synthetic */ void getOnViewCreatedCallback$annotations() {
        }

        @k1b
        public final gm6<e, u1h> getOnViewCreatedCallback() {
            return b;
        }

        public final void setOnViewCreatedCallback(@k1b gm6<? super e, u1h> gm6Var) {
            b = gm6Var;
        }
    }

    boolean getHasPendingMeasureOrLayout();

    @dza
    View getView();

    void invalidateDescendants();

    boolean isLifecycleInResumedState();
}
