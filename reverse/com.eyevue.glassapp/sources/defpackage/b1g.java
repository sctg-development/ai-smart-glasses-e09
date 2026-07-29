package defpackage;

import android.text.Layout;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class b1g {

    @dza
    public static final b1g a = new b1g();

    @dza
    public static final Layout.Alignment b;

    @dza
    public static final Layout.Alignment c;
    public static final int d = 0;

    static {
        Layout.Alignment[] alignmentArrValues = Layout.Alignment.values();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        Layout.Alignment alignment2 = alignment;
        for (Layout.Alignment alignment3 : alignmentArrValues) {
            if (t08.areEqual(alignment3.name(), "ALIGN_LEFT")) {
                alignment = alignment3;
            } else if (t08.areEqual(alignment3.name(), "ALIGN_RIGHT")) {
                alignment2 = alignment3;
            }
        }
        b = alignment;
        c = alignment2;
    }

    private b1g() {
    }

    @dza
    public final Layout.Alignment get(int i) {
        if (i == 0) {
            return Layout.Alignment.ALIGN_NORMAL;
        }
        if (i == 1) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        if (i == 2) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (i != 3) {
            return i != 4 ? Layout.Alignment.ALIGN_NORMAL : c;
        }
        return b;
    }
}
