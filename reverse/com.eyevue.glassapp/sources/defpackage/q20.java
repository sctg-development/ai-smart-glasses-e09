package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.util.Log;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class q20 {
    public static final String a = "ReceiveContent";

    @smd(24)
    public static final class a {
        private a() {
        }

        @la4
        public static boolean a(@kya DragEvent dragEvent, @kya TextView textView, @kya Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
            textView.beginBatchEdit();
            try {
                Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
                vfh.performReceiveContent(textView, new rv2.b(dragEvent.getClipData(), 3).build());
                return true;
            } finally {
                textView.endBatchEdit();
            }
        }

        @la4
        public static boolean b(@kya DragEvent dragEvent, @kya View view, @kya Activity activity) {
            activity.requestDragAndDropPermissions(dragEvent);
            vfh.performReceiveContent(view, new rv2.b(dragEvent.getClipData(), 3).build());
            return true;
        }
    }

    private q20() {
    }

    public static boolean a(@kya View view, @kya DragEvent dragEvent) {
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && vfh.getOnReceiveContentMimeTypes(view) != null) {
            Activity activityC = c(view);
            if (activityC == null) {
                Log.i("ReceiveContent", "Can't handle drop: no activity: view=" + view);
                return false;
            }
            if (dragEvent.getAction() == 1) {
                return !(view instanceof TextView);
            }
            if (dragEvent.getAction() == 3) {
                return view instanceof TextView ? a.a(dragEvent, (TextView) view, activityC) : a.b(dragEvent, view, activityC);
            }
        }
        return false;
    }

    public static boolean b(@kya TextView textView, int i) {
        if (Build.VERSION.SDK_INT >= 31 || vfh.getOnReceiveContentMimeTypes(textView) == null || !(i == 16908322 || i == 16908337)) {
            return false;
        }
        ClipboardManager clipboardManager = (ClipboardManager) textView.getContext().getSystemService("clipboard");
        ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
        if (primaryClip != null && primaryClip.getItemCount() > 0) {
            vfh.performReceiveContent(textView, new rv2.b(primaryClip, 1).setFlags(i != 16908322 ? 1 : 0).build());
        }
        return true;
    }

    @l1b
    public static Activity c(@kya View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }
}
