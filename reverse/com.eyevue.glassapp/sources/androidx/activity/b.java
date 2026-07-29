package androidx.activity;

import android.view.View;
import defpackage.ah8;
import defpackage.dza;
import defpackage.fb8;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.kge;
import defpackage.t08;
import defpackage.vkb;
import defpackage.xge;

/* JADX INFO: loaded from: classes.dex */
@fb8(name = "ViewTreeOnBackPressedDispatcherOwner")
public final class b {

    public static final class a extends ah8 implements gm6<View, View> {
        public static final a a = new a();

        public a() {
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

    /* JADX INFO: renamed from: androidx.activity.b$b, reason: collision with other inner class name */
    public static final class C0016b extends ah8 implements gm6<View, vkb> {
        public static final C0016b a = new C0016b();

        public C0016b() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final vkb invoke(@dza View view) {
            t08.checkNotNullParameter(view, "it");
            Object tag = view.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
            if (tag instanceof vkb) {
                return (vkb) tag;
            }
            return null;
        }
    }

    @fb8(name = "get")
    @k1b
    public static final vkb get(@dza View view) {
        t08.checkNotNullParameter(view, "<this>");
        return (vkb) xge.firstOrNull(xge.mapNotNull(kge.generateSequence(view, a.a), C0016b.a));
    }

    @fb8(name = "set")
    public static final void set(@dza View view, @dza vkb vkbVar) {
        t08.checkNotNullParameter(view, "<this>");
        t08.checkNotNullParameter(vkbVar, "onBackPressedDispatcherOwner");
        view.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, vkbVar);
    }
}
