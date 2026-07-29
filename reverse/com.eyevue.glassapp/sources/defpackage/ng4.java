package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class ng4 {
    private static final boolean containsContentUri(ClipData clipData) {
        int itemCount = clipData.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            Uri uri = clipData.getItemAt(i).getUri();
            if (uri != null && t08.areEqual(uri.getScheme(), "content")) {
                return true;
            }
        }
        return false;
    }

    public static final void dragAndDropRequestPermission(@dza ww3 ww3Var, @dza hg4 hg4Var) {
        Activity activityTryGetActivity;
        if (containsContentUri(tg4.toAndroidDragEvent(hg4Var).getClipData()) && ww3Var.getNode().isAttached() && (activityTryGetActivity = tryGetActivity(yw3.requireView(ww3Var))) != null) {
            mg4.request(activityTryGetActivity, tg4.toAndroidDragEvent(hg4Var));
        }
    }

    private static final Activity tryGetActivity(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}
