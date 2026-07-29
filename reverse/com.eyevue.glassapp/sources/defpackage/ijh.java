package defpackage;

import android.view.View;
import androidx.lifecycle.viewmodel.R;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "ViewTreeViewModelStoreOwner")
public final class ijh {

    public static final class a extends ah8 implements gm6<View, View> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final View invoke(@dza View view) {
            t08.checkNotNullParameter(view, "view");
            Object parent = view.getParent();
            if (parent instanceof View) {
                return (View) parent;
            }
            return null;
        }
    }

    public static final class b extends ah8 implements gm6<View, uhh> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final uhh invoke(@dza View view) {
            t08.checkNotNullParameter(view, "view");
            Object tag = view.getTag(R.id.view_tree_view_model_store_owner);
            if (tag instanceof uhh) {
                return (uhh) tag;
            }
            return null;
        }
    }

    @fb8(name = "get")
    @k1b
    public static final uhh get(@dza View view) {
        t08.checkNotNullParameter(view, "<this>");
        return (uhh) xge.firstOrNull(xge.mapNotNull(kge.generateSequence(view, a.a), b.a));
    }

    @fb8(name = "set")
    public static final void set(@dza View view, @k1b uhh uhhVar) {
        t08.checkNotNullParameter(view, "<this>");
        view.setTag(R.id.view_tree_view_model_store_owner, uhhVar);
    }
}
