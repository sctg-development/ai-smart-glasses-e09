package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public final class y7c extends Fragment implements Runnable {
    public static final String C = "request_code";
    public static final List<Integer> F = new ArrayList();
    public static final String m = "request_permissions";
    public boolean a;
    public boolean b;
    public boolean c;

    @l1b
    public zmb d;

    @l1b
    public bnb e;
    public int f;

    public class a implements bnb {
        public a() {
        }
    }

    public class b implements zmb {
        public final /* synthetic */ Activity a;
        public final /* synthetic */ ArrayList b;
        public final /* synthetic */ List c;
        public final /* synthetic */ int d;

        public class a implements bnb {
            public a() {
            }
        }

        /* JADX INFO: renamed from: y7c$b$b, reason: collision with other inner class name */
        public class C0790b implements zmb {
            public final /* synthetic */ List a;
            public final /* synthetic */ int b;
            public final /* synthetic */ ArrayList c;

            public C0790b(List list, int i, ArrayList arrayList) {
                this.a = list;
                this.b = i;
                this.c = arrayList;
            }

            @Override // defpackage.zmb
            public void onDenied(@kya List<String> list, boolean z) {
                if (y7c.this.isAdded()) {
                    int[] iArr = new int[this.a.size()];
                    for (int i = 0; i < this.a.size(); i++) {
                        iArr[i] = r8c.g(this.c, (String) this.a.get(i)) ? -1 : 0;
                    }
                    y7c.this.onRequestPermissionsResult(this.b, (String[]) this.a.toArray(new String[0]), iArr);
                }
            }

            @Override // defpackage.zmb
            public void onGranted(@kya List<String> list, boolean z) {
                if (z && y7c.this.isAdded()) {
                    int[] iArr = new int[this.a.size()];
                    Arrays.fill(iArr, 0);
                    y7c.this.onRequestPermissionsResult(this.b, (String[]) this.a.toArray(new String[0]), iArr);
                }
            }
        }

        public b(Activity activity, ArrayList arrayList, List list, int i) {
            this.a = activity;
            this.b = arrayList;
            this.c = list;
            this.d = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onGranted$0(Activity activity, ArrayList arrayList, List list, int i) {
            y7c.launch(activity, arrayList, new a(), new C0790b(list, i, arrayList));
        }

        @Override // defpackage.zmb
        public void onDenied(@kya List<String> list, boolean z) {
            if (y7c.this.isAdded()) {
                int[] iArr = new int[this.c.size()];
                Arrays.fill(iArr, -1);
                y7c.this.onRequestPermissionsResult(this.d, (String[]) this.c.toArray(new String[0]), iArr);
            }
        }

        @Override // defpackage.zmb
        public void onGranted(@kya List<String> list, boolean z) {
            if (z && y7c.this.isAdded()) {
                long j = bw.f() ? 150L : 0L;
                final Activity activity = this.a;
                final ArrayList arrayList = this.b;
                final List list2 = this.c;
                final int i = this.d;
                r8c.u(new Runnable() { // from class: z7c
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onGranted$0(activity, arrayList, list2, i);
                    }
                }, j);
            }
        }
    }

    public static void launch(@kya Activity activity, @kya List<String> list, @kya bnb bnbVar, @l1b zmb zmbVar) {
        int iNextInt;
        List<Integer> list2;
        y7c y7cVar = new y7c();
        Random random = new Random();
        do {
            iNextInt = random.nextInt((int) Math.pow(2.0d, 8.0d));
            list2 = F;
        } while (list2.contains(Integer.valueOf(iNextInt)));
        list2.add(Integer.valueOf(iNextInt));
        Bundle bundle = new Bundle();
        bundle.putInt(C, iNextInt);
        if (list instanceof ArrayList) {
            bundle.putStringArrayList("request_permissions", (ArrayList) list);
        } else {
            bundle.putStringArrayList("request_permissions", new ArrayList<>(list));
        }
        y7cVar.setArguments(bundle);
        y7cVar.setRetainInstance(true);
        y7cVar.setRequestFlag(true);
        y7cVar.setOnPermissionCallback(zmbVar);
        y7cVar.setOnPermissionInterceptor(bnbVar);
        y7cVar.attachByActivity(activity);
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
        Activity activity = getActivity();
        Bundle arguments = getArguments();
        if (activity == null || arguments == null || this.b || i != arguments.getInt(C) || (stringArrayList = arguments.getStringArrayList("request_permissions")) == null || stringArrayList.isEmpty()) {
            return;
        }
        this.b = true;
        r8c.t(stringArrayList, this);
    }

    @Override // android.app.Fragment
    @nrf({"SourceLockedOrientationActivity"})
    public void onAttach(Context context) {
        super.onAttach(context);
        Activity activity = getActivity();
        if (activity == null) {
            return;
        }
        int requestedOrientation = activity.getRequestedOrientation();
        this.f = requestedOrientation;
        if (requestedOrientation != -1) {
            return;
        }
        r8c.r(activity);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.d = null;
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        Activity activity = getActivity();
        if (activity == null || this.f != -1 || activity.getRequestedOrientation() == -1) {
            return;
        }
        activity.setRequestedOrientation(-1);
    }

    @Override // android.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        Bundle arguments = getArguments();
        Activity activity = getActivity();
        if (activity == null || arguments == null || this.e == null || i != arguments.getInt(C)) {
            return;
        }
        zmb zmbVar = this.d;
        this.d = null;
        bnb bnbVar = this.e;
        this.e = null;
        F.remove(Integer.valueOf(i));
        if (strArr == null || strArr.length == 0 || iArr == null || iArr.length == 0) {
            return;
        }
        r8c.s(activity, strArr, iArr);
        ArrayList arrayListB = r8c.b(strArr);
        detachByActivity(activity);
        List<String> listE = z6c.e(arrayListB, iArr);
        if (listE.size() == arrayListB.size()) {
            bnbVar.grantedPermissionRequest(activity, arrayListB, listE, true, zmbVar);
            bnbVar.finishPermissionRequest(activity, arrayListB, false, zmbVar);
            return;
        }
        List<String> listC = z6c.c(arrayListB, iArr);
        bnbVar.deniedPermissionRequest(activity, arrayListB, listC, z6c.i(activity, listC), zmbVar);
        if (!listE.isEmpty()) {
            bnbVar.grantedPermissionRequest(activity, arrayListB, listE, false, zmbVar);
        }
        bnbVar.finishPermissionRequest(activity, arrayListB, false, zmbVar);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.c) {
            detachByActivity(getActivity());
        } else {
            if (this.a) {
                return;
            }
            this.a = true;
            requestSpecialPermission();
        }
    }

    public void requestDangerousPermission() {
        Activity activity = getActivity();
        Bundle arguments = getArguments();
        if (activity == null || arguments == null) {
            return;
        }
        int i = arguments.getInt(C);
        ArrayList<String> stringArrayList = arguments.getStringArrayList("request_permissions");
        if (stringArrayList == null || stringArrayList.isEmpty()) {
            return;
        }
        if (!bw.n()) {
            int size = stringArrayList.size();
            int[] iArr = new int[size];
            for (int i2 = 0; i2 < size; i2++) {
                iArr[i2] = z6c.j(activity, stringArrayList.get(i2)) ? 0 : -1;
            }
            onRequestPermissionsResult(i, (String[]) stringArrayList.toArray(new String[0]), iArr);
            return;
        }
        if (bw.f() && stringArrayList.size() >= 2 && r8c.g(stringArrayList, y6c.q)) {
            ArrayList arrayList = new ArrayList(stringArrayList);
            arrayList.remove(y6c.q);
            splitTwiceRequestPermission(activity, stringArrayList, arrayList, i);
            return;
        }
        if (bw.c() && stringArrayList.size() >= 2 && r8c.g(stringArrayList, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
            ArrayList arrayList2 = new ArrayList(stringArrayList);
            arrayList2.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
            splitTwiceRequestPermission(activity, stringArrayList, arrayList2, i);
        } else {
            if (!bw.c() || !r8c.g(stringArrayList, y6c.z) || !r8c.g(stringArrayList, y6c.D)) {
                requestPermissions((String[]) stringArrayList.toArray(new String[stringArrayList.size() - 1]), i);
                return;
            }
            ArrayList arrayList3 = new ArrayList(stringArrayList);
            arrayList3.remove(y6c.z);
            splitTwiceRequestPermission(activity, stringArrayList, arrayList3, i);
        }
    }

    public void requestSpecialPermission() {
        ArrayList<String> stringArrayList;
        Bundle arguments = getArguments();
        Activity activity = getActivity();
        if (arguments == null || activity == null || (stringArrayList = arguments.getStringArrayList("request_permissions")) == null || stringArrayList.isEmpty()) {
            return;
        }
        boolean z = false;
        for (int size = stringArrayList.size() - 1; size >= 0; size--) {
            String str = stringArrayList.get(size);
            if (z6c.l(str) && !z6c.j(activity, str) && (bw.d() || !r8c.i(str, "android.permission.MANAGE_EXTERNAL_STORAGE"))) {
                jef.k(this, r8c.n(activity, r8c.b(str)), getArguments().getInt(C));
                z = true;
            }
        }
        if (z) {
            return;
        }
        requestDangerousPermission();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (isAdded()) {
            requestDangerousPermission();
        }
    }

    public void setOnPermissionCallback(@l1b zmb zmbVar) {
        this.d = zmbVar;
    }

    public void setOnPermissionInterceptor(@l1b bnb bnbVar) {
        this.e = bnbVar;
    }

    public void setRequestFlag(boolean z) {
        this.c = z;
    }

    public void splitTwiceRequestPermission(@kya Activity activity, @kya List<String> list, @kya List<String> list2, int i) {
        ArrayList arrayList = new ArrayList(list);
        Iterator<String> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.remove(it.next());
        }
        launch(activity, list2, new a(), new b(activity, arrayList, list, i));
    }
}
