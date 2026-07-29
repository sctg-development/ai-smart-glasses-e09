package defpackage;

import android.content.ClipDescription;
import android.view.DragEvent;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class tg4 {
    public static final long getPositionInRoot(@dza hg4 hg4Var) {
        return oib.Offset(hg4Var.getDragEvent$ui_release().getX(), hg4Var.getDragEvent$ui_release().getY());
    }

    @dza
    public static final Set<String> mimeTypes(@dza hg4 hg4Var) {
        ClipDescription clipDescription = hg4Var.getDragEvent$ui_release().getClipDescription();
        if (clipDescription == null) {
            return vne.emptySet();
        }
        Set setCreateSetBuilder = une.createSetBuilder(clipDescription.getMimeTypeCount());
        int mimeTypeCount = clipDescription.getMimeTypeCount();
        for (int i = 0; i < mimeTypeCount; i++) {
            setCreateSetBuilder.add(clipDescription.getMimeType(i));
        }
        return une.build(setCreateSetBuilder);
    }

    @dza
    public static final DragEvent toAndroidDragEvent(@dza hg4 hg4Var) {
        return hg4Var.getDragEvent$ui_release();
    }
}
