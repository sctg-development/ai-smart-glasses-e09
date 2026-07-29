package androidx.activity;

import android.view.View;
import defpackage.ah8;
import defpackage.dza;
import defpackage.fb8;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.kge;
import defpackage.t08;
import defpackage.xge;
import defpackage.yl6;

/* JADX INFO: loaded from: classes.dex */
@fb8(name = "ViewTreeFullyDrawnReporterOwner")
public final class a {

    /* JADX INFO: renamed from: androidx.activity.a$a, reason: collision with other inner class name */
    public static final class C0015a extends ah8 implements gm6<View, View> {
        public static final C0015a a = new C0015a();

        public C0015a() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final View invoke(@dza View view) {
            t08.checkNotNullParameter(view, "it");
            Object parent = view.getParent();
            if (parent instanceof View) {
                return (View) parent;
            }
            return null;
        }
    }

    public static final class b extends ah8 implements gm6<View, yl6> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final yl6 invoke(@dza View view) {
            t08.checkNotNullParameter(view, "it");
            Object tag = view.getTag(R.id.report_drawn);
            if (tag instanceof yl6) {
                return (yl6) tag;
            }
            return null;
        }
    }

    @fb8(name = "get")
    @k1b
    public static final yl6 get(@dza View view) {
        t08.checkNotNullParameter(view, "<this>");
        return (yl6) xge.firstOrNull(xge.mapNotNull(kge.generateSequence(view, C0015a.a), b.a));
    }

    @fb8(name = "set")
    public static final void set(@dza View view, @dza yl6 yl6Var) {
        t08.checkNotNullParameter(view, "<this>");
        t08.checkNotNullParameter(yl6Var, "fullyDrawnReporterOwner");
        view.setTag(R.id.report_drawn, yl6Var);
    }
}
