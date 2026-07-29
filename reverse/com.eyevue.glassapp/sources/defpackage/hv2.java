package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY})
public class hv2 {
    public static final String c = "TREAT_AS_VIEW_TREE_APPEARING";
    public static final String d = "TREAT_AS_VIEW_TREE_APPEARED";
    public final Object a;
    public final View b;

    @smd(23)
    public static class a {
        private a() {
        }

        @la4
        public static Bundle a(ViewStructure viewStructure) {
            return viewStructure.getExtras();
        }
    }

    @smd(29)
    public static class b {
        private b() {
        }

        @la4
        public static AutofillId a(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j) {
            return contentCaptureSession.newAutofillId(autofillId, j);
        }

        @la4
        public static ViewStructure b(ContentCaptureSession contentCaptureSession, View view) {
            return contentCaptureSession.newViewStructure(view);
        }

        @la4
        public static ViewStructure c(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long j) {
            return contentCaptureSession.newVirtualViewStructure(autofillId, j);
        }

        @la4
        public static void d(ContentCaptureSession contentCaptureSession, ViewStructure viewStructure) {
            contentCaptureSession.notifyViewAppeared(viewStructure);
        }

        @la4
        public static void e(ContentCaptureSession contentCaptureSession, AutofillId autofillId, long[] jArr) {
            contentCaptureSession.notifyViewsDisappeared(autofillId, jArr);
        }

        @la4
        public static void notifyViewTextChanged(ContentCaptureSession contentCaptureSession, AutofillId autofillId, CharSequence charSequence) {
            contentCaptureSession.notifyViewTextChanged(autofillId, charSequence);
        }
    }

    @smd(34)
    public static class c {
        private c() {
        }

        @la4
        public static void a(ContentCaptureSession contentCaptureSession, List<ViewStructure> list) {
            contentCaptureSession.notifyViewsAppeared(list);
        }
    }

    @smd(29)
    private hv2(@kya ContentCaptureSession contentCaptureSession, @kya View view) {
        this.a = contentCaptureSession;
        this.b = view;
    }

    @kya
    @smd(29)
    public static hv2 toContentCaptureSessionCompat(@kya ContentCaptureSession contentCaptureSession, @kya View view) {
        return new hv2(contentCaptureSession, view);
    }

    @l1b
    public AutofillId newAutofillId(long j) {
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        ContentCaptureSession contentCaptureSessionA = gv2.a(this.a);
        uk0 autofillId = xfh.getAutofillId(this.b);
        Objects.requireNonNull(autofillId);
        return b.a(contentCaptureSessionA, autofillId.toAutofillId(), j);
    }

    @l1b
    public wih newVirtualViewStructure(@kya AutofillId autofillId, long j) {
        if (Build.VERSION.SDK_INT >= 29) {
            return wih.toViewStructureCompat(b.c(gv2.a(this.a), autofillId, j));
        }
        return null;
    }

    public void notifyViewTextChanged(@kya AutofillId autofillId, @l1b CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 29) {
            b.notifyViewTextChanged(gv2.a(this.a), autofillId, charSequence);
        }
    }

    public void notifyViewsAppeared(@kya List<ViewStructure> list) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            c.a(gv2.a(this.a), list);
            return;
        }
        if (i >= 29) {
            ViewStructure viewStructureB = b.b(gv2.a(this.a), this.b);
            a.a(viewStructureB).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            b.d(gv2.a(this.a), viewStructureB);
            for (int i2 = 0; i2 < list.size(); i2++) {
                b.d(gv2.a(this.a), list.get(i2));
            }
            ViewStructure viewStructureB2 = b.b(gv2.a(this.a), this.b);
            a.a(viewStructureB2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            b.d(gv2.a(this.a), viewStructureB2);
        }
    }

    public void notifyViewsDisappeared(@kya long[] jArr) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            ContentCaptureSession contentCaptureSessionA = gv2.a(this.a);
            uk0 autofillId = xfh.getAutofillId(this.b);
            Objects.requireNonNull(autofillId);
            b.e(contentCaptureSessionA, autofillId.toAutofillId(), jArr);
            return;
        }
        if (i >= 29) {
            ViewStructure viewStructureB = b.b(gv2.a(this.a), this.b);
            a.a(viewStructureB).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
            b.d(gv2.a(this.a), viewStructureB);
            ContentCaptureSession contentCaptureSessionA2 = gv2.a(this.a);
            uk0 autofillId2 = xfh.getAutofillId(this.b);
            Objects.requireNonNull(autofillId2);
            b.e(contentCaptureSessionA2, autofillId2.toAutofillId(), jArr);
            ViewStructure viewStructureB2 = b.b(gv2.a(this.a), this.b);
            a.a(viewStructureB2).putBoolean("TREAT_AS_VIEW_TREE_APPEARED", true);
            b.d(gv2.a(this.a), viewStructureB2);
        }
    }

    @kya
    @smd(29)
    public ContentCaptureSession toContentCaptureSession() {
        return gv2.a(this.a);
    }
}
