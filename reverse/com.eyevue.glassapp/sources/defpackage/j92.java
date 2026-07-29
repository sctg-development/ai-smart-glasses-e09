package defpackage;

import android.graphics.ColorFilter;

/* JADX INFO: loaded from: classes.dex */
@bk7
public class j92 {

    @dza
    public static final a b = new a(null);

    @dza
    public final ColorFilter a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: tint-xETnrds$default, reason: not valid java name */
        public static /* synthetic */ j92 m2432tintxETnrds$default(a aVar, long j, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                i = u31.b.m4620getSrcIn0nO6VwU();
            }
            return aVar.m2435tintxETnrds(j, i);
        }

        @dza
        @edf
        /* JADX INFO: renamed from: colorMatrix-jHG-Opc, reason: not valid java name */
        public final j92 m2433colorMatrixjHGOpc(@dza float[] fArr) {
            return new s92(fArr, (oo3) null);
        }

        @dza
        @edf
        /* JADX INFO: renamed from: lighting--OWjLjI, reason: not valid java name */
        public final j92 m2434lightingOWjLjI(long j, long j2) {
            return new ts8(j, j2, (oo3) null);
        }

        @dza
        @edf
        /* JADX INFO: renamed from: tint-xETnrds, reason: not valid java name */
        public final j92 m2435tintxETnrds(long j, int i) {
            return new v31(j, i, (oo3) null);
        }

        private a() {
        }
    }

    public j92(@dza ColorFilter colorFilter) {
        this.a = colorFilter;
    }

    @dza
    public final ColorFilter getNativeColorFilter$ui_graphics_release() {
        return this.a;
    }
}
