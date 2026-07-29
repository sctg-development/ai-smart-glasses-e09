package defpackage;

import android.os.Build;
import android.view.View;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY})
public class xfh {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 4;
    public static final int e = 8;

    @smd(26)
    public static class a {
        private a() {
        }

        @la4
        public static AutofillId getAutofillId(View view) {
            return view.getAutofillId();
        }
    }

    @smd(29)
    public static class b {
        private b() {
        }

        @la4
        public static ContentCaptureSession a(View view) {
            return view.getContentCaptureSession();
        }
    }

    @smd(30)
    public static class c {
        private c() {
        }

        @la4
        public static void a(View view, int i) {
            view.setImportantForContentCapture(i);
        }
    }

    private xfh() {
    }

    @l1b
    public static uk0 getAutofillId(@kya View view) {
        return uk0.toAutofillIdCompat(a.getAutofillId(view));
    }

    @l1b
    public static hv2 getContentCaptureSession(@kya View view) {
        ContentCaptureSession contentCaptureSessionA;
        if (Build.VERSION.SDK_INT < 29 || (contentCaptureSessionA = b.a(view)) == null) {
            return null;
        }
        return hv2.toContentCaptureSessionCompat(contentCaptureSessionA, view);
    }

    public static void setImportantForContentCapture(@kya View view, int i) {
        if (Build.VERSION.SDK_INT >= 30) {
            c.a(view, i);
        }
    }
}
