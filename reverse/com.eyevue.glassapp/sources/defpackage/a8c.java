package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 1)
@nrf({"ValidFragment"})
public final class a8c extends Fragment {

    @dza
    public static final a b = new a(null);
    public static final int c = 0;

    @k1b
    public static dnb d;

    @dza
    public final String a = "PermissionFragment";

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        public final void requestPermission(@dza Activity activity, @dza dnb dnbVar) {
            t08.checkNotNullParameter(activity, "activity");
            t08.checkNotNullParameter(dnbVar, "onPermissionResult");
            a aVar = a8c.b;
            a8c.d = dnbVar;
            activity.getFragmentManager().beginTransaction().add(new a8c(), activity.getLocalClassName()).commitAllowingStateLoss();
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityResult$lambda$0(a8c a8cVar) {
        Activity activity = a8cVar.getActivity();
        if (activity == null) {
            return;
        }
        boolean zCheckPermission = u8c.checkPermission(activity);
        Log.i(a8cVar.a, "PermissionFragment onActivityResult: " + zCheckPermission);
        dnb dnbVar = d;
        if (dnbVar != null) {
            dnbVar.permissionResult(zCheckPermission);
        }
        d = null;
        a8cVar.getFragmentManager().beginTransaction().remove(a8cVar).commitAllowingStateLoss();
    }

    @Override // android.app.Fragment
    public void onActivityCreated(@k1b Bundle bundle) {
        super.onActivityCreated(bundle);
        u8c.a.requestPermission$app_gpRelease(this);
        Log.i(this.a, "PermissionFragment：requestPermission");
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i, int i2, @k1b Intent intent) {
        if (i == 199) {
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: x7c
                @Override // java.lang.Runnable
                public final void run() {
                    a8c.onActivityResult$lambda$0(this.a);
                }
            }, 500L);
        }
    }
}
