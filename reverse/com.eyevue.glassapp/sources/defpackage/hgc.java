package defpackage;

import android.os.Build;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface hgc {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        private a() {
        }

        @dza
        @edf
        public final hgc getForCurrentPlatform() {
            if (nd9.isPlatformMagnifierSupported$default(0, 1, null)) {
                return Build.VERSION.SDK_INT == 28 ? igc.b : jgc.b;
            }
            throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
        }
    }

    @dza
    /* JADX INFO: renamed from: create-nHHXs2Y, reason: not valid java name */
    ggc mo2173createnHHXs2Y(@dza View view, boolean z, long j, float f, float f2, boolean z2, @dza cz3 cz3Var, float f3);

    boolean getCanUpdateZoom();
}
