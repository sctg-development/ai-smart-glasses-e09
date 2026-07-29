package androidx.fragment.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import androidx.core.app.ActivityCompat;
import defpackage.fqc;
import defpackage.gx2;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nrf;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentHostCallback<E> extends FragmentContainer {

    @l1b
    private final Activity mActivity;

    @kya
    private final Context mContext;
    final FragmentManager mFragmentManager;

    @kya
    private final Handler mHandler;
    private final int mWindowAnimations;

    public FragmentHostCallback(@kya Context context, @kya Handler handler, int i) {
        this(context instanceof Activity ? (Activity) context : null, context, handler, i);
    }

    @l1b
    public Activity getActivity() {
        return this.mActivity;
    }

    @kya
    public Context getContext() {
        return this.mContext;
    }

    @kya
    public Handler getHandler() {
        return this.mHandler;
    }

    public void onDump(@kya String str, @l1b FileDescriptor fileDescriptor, @kya PrintWriter printWriter, @l1b String[] strArr) {
    }

    @Override // androidx.fragment.app.FragmentContainer
    @l1b
    public View onFindViewById(int i) {
        return null;
    }

    @l1b
    public abstract E onGetHost();

    @kya
    public LayoutInflater onGetLayoutInflater() {
        return LayoutInflater.from(this.mContext);
    }

    public int onGetWindowAnimations() {
        return this.mWindowAnimations;
    }

    @Override // androidx.fragment.app.FragmentContainer
    public boolean onHasView() {
        return true;
    }

    public boolean onHasWindowAnimations() {
        return true;
    }

    @Deprecated
    public void onRequestPermissionsFromFragment(@kya Fragment fragment, @kya String[] strArr, int i) {
    }

    public boolean onShouldSaveFragmentState(@kya Fragment fragment) {
        return true;
    }

    public boolean onShouldShowRequestPermissionRationale(@kya String str) {
        return false;
    }

    public void onStartActivityFromFragment(@kya Fragment fragment, @nrf({"UnknownNullness"}) Intent intent, int i) {
        onStartActivityFromFragment(fragment, intent, i, null);
    }

    @Deprecated
    public void onStartIntentSenderFromFragment(@kya Fragment fragment, @nrf({"UnknownNullness"}) IntentSender intentSender, int i, @l1b Intent intent, int i2, int i3, int i4, @l1b Bundle bundle) throws IntentSender.SendIntentException {
        if (i != -1) {
            throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
        }
        ActivityCompat.startIntentSenderForResult(this.mActivity, intentSender, i, intent, i2, i3, i4, bundle);
    }

    public void onSupportInvalidateOptionsMenu() {
    }

    public FragmentHostCallback(@kya FragmentActivity fragmentActivity) {
        this(fragmentActivity, fragmentActivity, new Handler(), 0);
    }

    public void onStartActivityFromFragment(@kya Fragment fragment, @nrf({"UnknownNullness"}) Intent intent, int i, @l1b Bundle bundle) {
        if (i != -1) {
            throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
        }
        gx2.startActivity(this.mContext, intent, bundle);
    }

    public FragmentHostCallback(@l1b Activity activity, @kya Context context, @kya Handler handler, int i) {
        this.mFragmentManager = new FragmentManagerImpl();
        this.mActivity = activity;
        this.mContext = (Context) fqc.checkNotNull(context, "context == null");
        this.mHandler = (Handler) fqc.checkNotNull(handler, "handler == null");
        this.mWindowAnimations = i;
    }
}
