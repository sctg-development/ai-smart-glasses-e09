package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zag implements DialogInterface.OnClickListener {
    public static zag zab(Activity activity, @l1b Intent intent, int i) {
        return new zad(intent, activity, i);
    }

    public static zag zac(@kya Fragment fragment, @l1b Intent intent, int i) {
        return new zae(intent, fragment, i);
    }

    public static zag zad(@kya LifecycleFragment lifecycleFragment, @l1b Intent intent, int i) {
        return new zaf(intent, lifecycleFragment, 2);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        try {
            try {
                zaa();
            } catch (ActivityNotFoundException e) {
                Log.e("DialogRedirect", true == Build.FINGERPRINT.contains("generic") ? "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store." : "Failed to start resolution intent.", e);
            }
        } finally {
            dialogInterface.dismiss();
        }
    }

    public abstract void zaa();
}
