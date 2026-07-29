package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes4.dex */
public class n0b extends Fragment {
    public static dnb a;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onRequestPermissionsResult$0(boolean z) {
        dnb dnbVar = a;
        if (dnbVar != null) {
            dnbVar.permissionResult(z);
        }
        getFragmentManager().beginTransaction().remove(this).commitAllowingStateLoss();
    }

    private void requestNotificationsPermission() {
        requestPermissions(new String[]{y6c.o}, 200);
    }

    public static void requestPermission(Activity activity, dnb result) {
        a = result;
        activity.getFragmentManager().beginTransaction().add(new n0b(), activity.getLocalClassName()).commitAllowingStateLoss();
    }

    @Override // android.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (Build.VERSION.SDK_INT >= 33) {
            requestNotificationsPermission();
        }
    }

    @Override // android.app.Fragment
    public void onRequestPermissionsResult(int requestCode, @kya String[] permissions2, @kya int[] grantResults) {
        if (requestCode == 200) {
            final boolean z = false;
            if (grantResults.length > 0 && grantResults[0] == 0) {
                z = true;
            }
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: m0b
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onRequestPermissionsResult$0(z);
                }
            }, 500L);
        }
    }
}
