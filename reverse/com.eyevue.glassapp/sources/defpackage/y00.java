package defpackage;

import android.text.SegmentFinder;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@smd(34)
public final class y00 {

    @dza
    public static final y00 a = new y00();
    public static final int b = 0;

    public static final class a extends SegmentFinder {
        public final /* synthetic */ ybe a;

        public a(ybe ybeVar) {
            this.a = ybeVar;
        }

        public int nextEndBoundary(int i) {
            return this.a.nextEndBoundary(i);
        }

        public int nextStartBoundary(int i) {
            return this.a.nextStartBoundary(i);
        }

        public int previousEndBoundary(int i) {
            return this.a.previousEndBoundary(i);
        }

        public int previousStartBoundary(int i) {
            return this.a.previousStartBoundary(i);
        }
    }

    private y00() {
    }

    @la4
    @dza
    public final SegmentFinder toAndroidSegmentFinder$ui_text_release(@dza ybe ybeVar) {
        return ct.a(new a(ybeVar));
    }
}
