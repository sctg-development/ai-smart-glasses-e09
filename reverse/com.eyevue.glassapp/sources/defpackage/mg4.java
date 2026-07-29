package defpackage;

import android.app.Activity;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;

/* JADX INFO: loaded from: classes3.dex */
public final class mg4 {
    public final DragAndDropPermissions a;

    @smd(24)
    public static class a {
        private a() {
        }

        @la4
        public static void a(DragAndDropPermissions dragAndDropPermissions) {
            dragAndDropPermissions.release();
        }

        @la4
        public static DragAndDropPermissions b(Activity activity, DragEvent dragEvent) {
            return activity.requestDragAndDropPermissions(dragEvent);
        }
    }

    private mg4(DragAndDropPermissions dragAndDropPermissions) {
        this.a = dragAndDropPermissions;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public static mg4 request(@kya Activity activity, @kya DragEvent dragEvent) {
        DragAndDropPermissions dragAndDropPermissionsB = a.b(activity, dragEvent);
        if (dragAndDropPermissionsB != null) {
            return new mg4(dragAndDropPermissionsB);
        }
        return null;
    }

    public void release() {
        a.a(this.a);
    }
}
