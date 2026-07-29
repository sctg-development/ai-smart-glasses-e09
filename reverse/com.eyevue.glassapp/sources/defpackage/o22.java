package defpackage;

import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class o22 {
    @o55
    @k1b
    public static final Uri firstUriOrNull(@dza j22 j22Var) {
        int itemCount = j22Var.getClipData().getItemCount();
        for (int i = 0; i < itemCount; i++) {
            Uri uri = j22Var.getClipData().getItemAt(i).getUri();
            if (uri != null) {
                return uri;
            }
        }
        return null;
    }
}
