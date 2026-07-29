package defpackage;

import android.app.Activity;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface bnb {
    default void deniedPermissionRequest(@kya Activity activity, @kya List<String> list, @kya List<String> list2, boolean z, @l1b zmb zmbVar) {
        if (zmbVar == null) {
            return;
        }
        zmbVar.onDenied(list2, z);
    }

    default void finishPermissionRequest(@kya Activity activity, @kya List<String> list, boolean z, @l1b zmb zmbVar) {
    }

    default void grantedPermissionRequest(@kya Activity activity, @kya List<String> list, @kya List<String> list2, boolean z, @l1b zmb zmbVar) {
        if (zmbVar == null) {
            return;
        }
        zmbVar.onGranted(list2, z);
    }

    default void launchPermissionRequest(@kya Activity activity, @kya List<String> list, @l1b zmb zmbVar) {
        y7c.launch(activity, list, this, zmbVar);
    }
}
