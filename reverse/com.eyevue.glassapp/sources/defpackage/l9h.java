package defpackage;

import android.content.res.Resources;

/* JADX INFO: loaded from: classes7.dex */
public final class l9h {
    private l9h() {
    }

    public static int toDp(int px) {
        return px * ((int) Resources.getSystem().getDisplayMetrics().density);
    }
}
