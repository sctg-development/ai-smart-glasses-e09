package defpackage;

import android.view.View;
import androidx.lifecycle.runtime.R;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "ViewTreeLifecycleOwner")
public final class gjh {

    public static final class a extends ah8 implements gm6<View, View> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final View invoke(@dza View view) {
            t08.checkNotNullParameter(view, "currentView");
            Object parent = view.getParent();
            if (parent instanceof View) {
                return (View) parent;
            }
            return null;
        }
    }

    public static final class b extends ah8 implements gm6<View, js8> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final js8 invoke(@dza View view) {
            t08.checkNotNullParameter(view, "viewParent");
            Object tag = view.getTag(R.id.view_tree_lifecycle_owner);
            if (tag instanceof js8) {
                return (js8) tag;
            }
            return null;
        }
    }

    @fb8(name = "get")
    @k1b
    public static final js8 get(@dza View view) {
        t08.checkNotNullParameter(view, "<this>");
        return (js8) xge.firstOrNull(xge.mapNotNull(kge.generateSequence(view, a.a), b.a));
    }

    @fb8(name = "set")
    public static final void set(@dza View view, @k1b js8 js8Var) {
        t08.checkNotNullParameter(view, "<this>");
        view.setTag(R.id.view_tree_lifecycle_owner, js8Var);
    }
}
