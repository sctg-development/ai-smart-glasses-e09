package androidx.savedstate;

import android.view.View;
import defpackage.ah8;
import defpackage.dza;
import defpackage.fb8;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.kge;
import defpackage.m3e;
import defpackage.t08;
import defpackage.xge;

/* JADX INFO: loaded from: classes3.dex */
@fb8(name = "ViewTreeSavedStateRegistryOwner")
public final class a {

    /* JADX INFO: renamed from: androidx.savedstate.a$a, reason: collision with other inner class name */
    public static final class C0182a extends ah8 implements gm6<View, View> {
        public static final C0182a a = new C0182a();

        public C0182a() {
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

    public static final class b extends ah8 implements gm6<View, m3e> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        @k1b
        public final m3e invoke(@dza View view) {
            t08.checkNotNullParameter(view, "view");
            Object tag = view.getTag(R.id.view_tree_saved_state_registry_owner);
            if (tag instanceof m3e) {
                return (m3e) tag;
            }
            return null;
        }
    }

    @fb8(name = "get")
    @k1b
    public static final m3e get(@dza View view) {
        t08.checkNotNullParameter(view, "<this>");
        return (m3e) xge.firstOrNull(xge.mapNotNull(kge.generateSequence(view, C0182a.a), b.a));
    }

    @fb8(name = "set")
    public static final void set(@dza View view, @k1b m3e m3eVar) {
        t08.checkNotNullParameter(view, "<this>");
        view.setTag(R.id.view_tree_saved_state_registry_owner, m3eVar);
    }
}
