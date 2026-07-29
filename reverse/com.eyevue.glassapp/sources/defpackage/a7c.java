package defpackage;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.permissionx.guolindev.dialog.RationaleDialogFragment;
import com.permissionx.guolindev.request.InvisibleFragment;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class a7c {
    public static final String t = "InvisibleFragment";

    @dza
    public static final a u = new a(null);
    public FragmentActivity a;
    public Fragment b;
    public int c;
    public int d;

    @cb8
    @k1b
    public Dialog e;

    @dza
    @cb8
    public Set<String> f;

    @dza
    @cb8
    public Set<String> g;

    @cb8
    public boolean h;

    @cb8
    public boolean i;

    @dza
    @cb8
    public Set<String> j;

    @dza
    @cb8
    public Set<String> k;

    @dza
    @cb8
    public Set<String> l;

    @dza
    @cb8
    public Set<String> m;

    @dza
    @cb8
    public Set<String> n;

    @dza
    @cb8
    public Set<String> o;

    @cb8
    @k1b
    public old p;

    @cb8
    @k1b
    public u65 q;

    @cb8
    @k1b
    public v65 r;

    @cb8
    @k1b
    public bf6 s;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }
    }

    public static final class b implements View.OnClickListener {
        public final /* synthetic */ c7d b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ tr1 d;
        public final /* synthetic */ List e;

        public b(c7d c7dVar, boolean z, tr1 tr1Var, List list) {
            this.b = c7dVar;
            this.c = z;
            this.d = tr1Var;
            this.e = list;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.b.dismiss();
            if (this.c) {
                this.d.requestAgain(this.e);
            } else {
                a7c.this.forwardToSettings(this.e);
            }
        }
    }

    public static final class c implements View.OnClickListener {
        public final /* synthetic */ c7d a;
        public final /* synthetic */ tr1 b;

        public c(c7d c7dVar, tr1 tr1Var) {
            this.a = c7dVar;
            this.b = tr1Var;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.dismiss();
            this.b.finish();
        }
    }

    public static final class d implements DialogInterface.OnDismissListener {
        public d() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            a7c.this.e = null;
        }
    }

    public static final class e implements View.OnClickListener {
        public final /* synthetic */ RationaleDialogFragment b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ tr1 d;
        public final /* synthetic */ List e;

        public e(RationaleDialogFragment rationaleDialogFragment, boolean z, tr1 tr1Var, List list) {
            this.b = rationaleDialogFragment;
            this.c = z;
            this.d = tr1Var;
            this.e = list;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.b.dismiss();
            if (this.c) {
                this.d.requestAgain(this.e);
            } else {
                a7c.this.forwardToSettings(this.e);
            }
        }
    }

    public static final class f implements View.OnClickListener {
        public final /* synthetic */ RationaleDialogFragment a;
        public final /* synthetic */ tr1 b;

        public f(RationaleDialogFragment rationaleDialogFragment, tr1 tr1Var) {
            this.a = rationaleDialogFragment;
            this.b = tr1Var;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.dismiss();
            this.b.finish();
        }
    }

    public a7c(@k1b FragmentActivity fragmentActivity, @k1b Fragment fragment, @dza Set<String> set, @dza Set<String> set2) {
        t08.checkNotNullParameter(set, "normalPermissions");
        t08.checkNotNullParameter(set2, "specialPermissions");
        this.c = -1;
        this.d = -1;
        this.j = new LinkedHashSet();
        this.k = new LinkedHashSet();
        this.l = new LinkedHashSet();
        this.m = new LinkedHashSet();
        this.n = new LinkedHashSet();
        this.o = new LinkedHashSet();
        if (fragmentActivity != null) {
            this.a = fragmentActivity;
        }
        if (fragmentActivity == null && fragment != null) {
            FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
            t08.checkNotNullExpressionValue(fragmentActivityRequireActivity, "fragment.requireActivity()");
            this.a = fragmentActivityRequireActivity;
        }
        this.b = fragment;
        this.f = set;
        this.g = set2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void forwardToSettings(List<String> list) {
        this.o.clear();
        this.o.addAll(list);
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null) {
            t08.throwUninitializedPropertyAccessException("activity");
        }
        intent.setData(Uri.fromParts(ot.l, fragmentActivity.getPackageName(), null));
        getInvisibleFragment().startActivityForResult(intent, 1);
    }

    private final FragmentManager getFragmentManager() {
        FragmentManager childFragmentManager;
        Fragment fragment = this.b;
        if (fragment != null && (childFragmentManager = fragment.getChildFragmentManager()) != null) {
            return childFragmentManager;
        }
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null) {
            t08.throwUninitializedPropertyAccessException("activity");
        }
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        t08.checkNotNullExpressionValue(supportFragmentManager, "activity.supportFragmentManager");
        return supportFragmentManager;
    }

    private final InvisibleFragment getInvisibleFragment() {
        Fragment fragmentFindFragmentByTag = getFragmentManager().findFragmentByTag(t);
        System.out.println((Object) ("existedFragment is " + fragmentFindFragmentByTag));
        if (fragmentFindFragmentByTag != null) {
            return (InvisibleFragment) fragmentFindFragmentByTag;
        }
        InvisibleFragment invisibleFragment = new InvisibleFragment();
        getFragmentManager().beginTransaction().add(invisibleFragment, t).commitNowAllowingStateLoss();
        return invisibleFragment;
    }

    @dza
    public final a7c explainReasonBeforeRequest() {
        this.h = true;
        return this;
    }

    @dza
    public final FragmentActivity getActivity() {
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null) {
            t08.throwUninitializedPropertyAccessException("activity");
        }
        return fragmentActivity;
    }

    public final int getTargetSdkVersion() {
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null) {
            t08.throwUninitializedPropertyAccessException("activity");
        }
        return fragmentActivity.getApplicationInfo().targetSdkVersion;
    }

    @dza
    public final a7c onExplainRequestReason(@k1b u65 u65Var) {
        this.q = u65Var;
        return this;
    }

    @dza
    public final a7c onForwardToSettings(@k1b bf6 bf6Var) {
        this.s = bf6Var;
        return this;
    }

    public final void removeInvisibleFragment$permissionx_release() {
        Fragment fragmentFindFragmentByTag = getFragmentManager().findFragmentByTag(t);
        if (fragmentFindFragmentByTag != null) {
            getFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
    }

    public final void request(@k1b old oldVar) {
        this.p = oldVar;
        pld pldVar = new pld();
        pldVar.addTaskToChain(new fmd(this));
        pldVar.addTaskToChain(new mld(this));
        pldVar.addTaskToChain(new gmd(this));
        pldVar.addTaskToChain(new kmd(this));
        pldVar.addTaskToChain(new yld(this));
        pldVar.runTask();
    }

    public final void requestAccessBackgroundLocationNow(@k1b tr1 tr1Var) {
        getInvisibleFragment().a(this, tr1Var);
    }

    public final void requestManageExternalStoragePermissionNow(@k1b tr1 tr1Var) {
        getInvisibleFragment().b(this, tr1Var);
    }

    public final void requestNow(@k1b Set<String> set, @k1b tr1 tr1Var) {
        getInvisibleFragment().c(this, set, tr1Var);
    }

    public final void requestSystemAlertWindowPermissionNow(@k1b tr1 tr1Var) {
        getInvisibleFragment().d(this, tr1Var);
    }

    public final void requestWriteSettingsPermissionNow(@k1b tr1 tr1Var) {
        getInvisibleFragment().e(this, tr1Var);
    }

    public final void setActivity(@dza FragmentActivity fragmentActivity) {
        t08.checkNotNullParameter(fragmentActivity, "<set-?>");
        this.a = fragmentActivity;
    }

    @dza
    public final a7c setDialogTintColor(int i, int i2) {
        this.c = i;
        this.d = i2;
        return this;
    }

    public final boolean shouldRequestBackgroundLocationPermission() {
        return this.g.contains("android.permission.ACCESS_BACKGROUND_LOCATION");
    }

    public final boolean shouldRequestManageExternalStoragePermission() {
        return this.g.contains("android.permission.MANAGE_EXTERNAL_STORAGE");
    }

    public final boolean shouldRequestSystemAlertWindowPermission() {
        return this.g.contains(y6c.f);
    }

    public final boolean shouldRequestWriteSettingsPermission() {
        return this.g.contains(y6c.g);
    }

    public final void showHandlePermissionDialog(@dza tr1 tr1Var, boolean z, @dza List<String> list, @k1b String str, @k1b String str2, @k1b String str3) {
        t08.checkNotNullParameter(tr1Var, "chainTask");
        t08.checkNotNullParameter(list, "permissions");
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity == null) {
            t08.throwUninitializedPropertyAccessException("activity");
        }
        t08.checkNotNull(str);
        t08.checkNotNull(str2);
        showHandlePermissionDialog(tr1Var, z, new vo3(fragmentActivity, list, str, str2, str3, this.c, this.d));
    }

    @dza
    public final a7c onExplainRequestReason(@k1b v65 v65Var) {
        this.r = v65Var;
        return this;
    }

    public final void showHandlePermissionDialog(@dza tr1 tr1Var, boolean z, @dza c7d c7dVar) {
        t08.checkNotNullParameter(tr1Var, "chainTask");
        t08.checkNotNullParameter(c7dVar, "dialog");
        this.i = true;
        List<String> permissionsToRequest = c7dVar.getPermissionsToRequest();
        t08.checkNotNullExpressionValue(permissionsToRequest, "dialog.permissionsToRequest");
        if (permissionsToRequest.isEmpty()) {
            tr1Var.finish();
            return;
        }
        this.e = c7dVar;
        c7dVar.show();
        if ((c7dVar instanceof vo3) && ((vo3) c7dVar).isPermissionLayoutEmpty$permissionx_release()) {
            c7dVar.dismiss();
            tr1Var.finish();
        }
        View positiveButton = c7dVar.getPositiveButton();
        t08.checkNotNullExpressionValue(positiveButton, "dialog.positiveButton");
        View negativeButton = c7dVar.getNegativeButton();
        c7dVar.setCancelable(false);
        c7dVar.setCanceledOnTouchOutside(false);
        positiveButton.setClickable(true);
        positiveButton.setOnClickListener(new b(c7dVar, z, tr1Var, permissionsToRequest));
        if (negativeButton != null) {
            negativeButton.setClickable(true);
            negativeButton.setOnClickListener(new c(c7dVar, tr1Var));
        }
        Dialog dialog = this.e;
        if (dialog != null) {
            dialog.setOnDismissListener(new d());
        }
    }

    public final void showHandlePermissionDialog(@dza tr1 tr1Var, boolean z, @dza RationaleDialogFragment rationaleDialogFragment) {
        t08.checkNotNullParameter(tr1Var, "chainTask");
        t08.checkNotNullParameter(rationaleDialogFragment, "dialogFragment");
        this.i = true;
        List<String> permissionsToRequest = rationaleDialogFragment.getPermissionsToRequest();
        t08.checkNotNullExpressionValue(permissionsToRequest, "dialogFragment.permissionsToRequest");
        if (permissionsToRequest.isEmpty()) {
            tr1Var.finish();
            return;
        }
        rationaleDialogFragment.showNow(getFragmentManager(), "PermissionXRationaleDialogFragment");
        View positiveButton = rationaleDialogFragment.getPositiveButton();
        t08.checkNotNullExpressionValue(positiveButton, "dialogFragment.positiveButton");
        View negativeButton = rationaleDialogFragment.getNegativeButton();
        rationaleDialogFragment.setCancelable(false);
        positiveButton.setClickable(true);
        positiveButton.setOnClickListener(new e(rationaleDialogFragment, z, tr1Var, permissionsToRequest));
        if (negativeButton != null) {
            negativeButton.setClickable(true);
            negativeButton.setOnClickListener(new f(rationaleDialogFragment, tr1Var));
        }
    }
}
