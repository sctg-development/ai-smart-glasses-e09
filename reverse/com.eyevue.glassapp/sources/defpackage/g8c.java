package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class g8c extends Fragment implements Runnable {
    public static final String d = "request_permissions";

    @l1b
    public cnb a;
    public boolean b;
    public boolean c;

    public static void launch(@kya Activity activity, @kya List<String> list, @l1b cnb cnbVar) {
        g8c g8cVar = new g8c();
        Bundle bundle = new Bundle();
        if (list instanceof ArrayList) {
            bundle.putStringArrayList("request_permissions", (ArrayList) list);
        } else {
            bundle.putStringArrayList("request_permissions", new ArrayList<>(list));
        }
        g8cVar.setArguments(bundle);
        g8cVar.setRetainInstance(true);
        g8cVar.setRequestFlag(true);
        g8cVar.setOnPermissionPageCallback(cnbVar);
        g8cVar.attachByActivity(activity);
    }

    public void attachByActivity(@kya Activity activity) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager == null) {
            return;
        }
        fragmentManager.beginTransaction().add(this, toString()).commitAllowingStateLoss();
    }

    public void detachByActivity(@kya Activity activity) {
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager == null) {
            return;
        }
        fragmentManager.beginTransaction().remove(this).commitAllowingStateLoss();
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i, int i2, @l1b Intent intent) {
        ArrayList<String> stringArrayList;
        if (i != 1025) {
            return;
        }
        Activity activity = getActivity();
        Bundle arguments = getArguments();
        if (activity == null || arguments == null || (stringArrayList = arguments.getStringArrayList("request_permissions")) == null || stringArrayList.isEmpty()) {
            return;
        }
        r8c.t(stringArrayList, this);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.b) {
            detachByActivity(getActivity());
            return;
        }
        if (this.c) {
            return;
        }
        this.c = true;
        Bundle arguments = getArguments();
        Activity activity = getActivity();
        if (arguments == null || activity == null) {
            return;
        }
        jef.k(this, r8c.n(getActivity(), arguments.getStringArrayList("request_permissions")), 1025);
    }

    @Override // java.lang.Runnable
    public void run() {
        Activity activity;
        if (isAdded() && (activity = getActivity()) != null) {
            cnb cnbVar = this.a;
            this.a = null;
            if (cnbVar == null) {
                detachByActivity(activity);
                return;
            }
            ArrayList<String> stringArrayList = getArguments().getStringArrayList("request_permissions");
            if (stringArrayList == null || stringArrayList.isEmpty()) {
                return;
            }
            if (z6c.d(activity, stringArrayList).size() == stringArrayList.size()) {
                cnbVar.onGranted();
            } else {
                cnbVar.onDenied();
            }
            detachByActivity(activity);
        }
    }

    public void setOnPermissionPageCallback(@l1b cnb cnbVar) {
        this.a = cnbVar;
    }

    public void setRequestFlag(boolean z) {
        this.b = z;
    }
}
