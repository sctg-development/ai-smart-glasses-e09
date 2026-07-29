package androidx.appcompat.widget;

import android.graphics.Rect;
import defpackage.fpd;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public interface b {

    public interface a {
        void onFitSystemWindows(Rect rect);
    }

    void setOnFitSystemWindowsListener(a aVar);
}
