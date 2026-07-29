package androidx.transition;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.kya;
import defpackage.l1b;
import defpackage.zj8;

/* JADX INFO: loaded from: classes3.dex */
public class n {
    public Context a;
    public int b;
    public ViewGroup c;
    public View d;
    public Runnable e;
    public Runnable f;

    public n(@kya ViewGroup viewGroup) {
        this.b = -1;
        this.c = viewGroup;
    }

    public static void b(@kya ViewGroup viewGroup, @l1b n nVar) {
        viewGroup.setTag(R.id.transition_current_scene, nVar);
    }

    @l1b
    public static n getCurrentScene(@kya ViewGroup viewGroup) {
        return (n) viewGroup.getTag(R.id.transition_current_scene);
    }

    @kya
    public static n getSceneForLayout(@kya ViewGroup viewGroup, @zj8 int i, @kya Context context) {
        SparseArray sparseArray = (SparseArray) viewGroup.getTag(R.id.transition_scene_layoutid_cache);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            viewGroup.setTag(R.id.transition_scene_layoutid_cache, sparseArray);
        }
        n nVar = (n) sparseArray.get(i);
        if (nVar != null) {
            return nVar;
        }
        n nVar2 = new n(viewGroup, i, context);
        sparseArray.put(i, nVar2);
        return nVar2;
    }

    public boolean a() {
        return this.b > 0;
    }

    public void enter() {
        if (this.b > 0 || this.d != null) {
            getSceneRoot().removeAllViews();
            if (this.b > 0) {
                LayoutInflater.from(this.a).inflate(this.b, this.c);
            } else {
                this.c.addView(this.d);
            }
        }
        Runnable runnable = this.e;
        if (runnable != null) {
            runnable.run();
        }
        b(this.c, this);
    }

    public void exit() {
        Runnable runnable;
        if (getCurrentScene(this.c) != this || (runnable = this.f) == null) {
            return;
        }
        runnable.run();
    }

    @kya
    public ViewGroup getSceneRoot() {
        return this.c;
    }

    public void setEnterAction(@l1b Runnable runnable) {
        this.e = runnable;
    }

    public void setExitAction(@l1b Runnable runnable) {
        this.f = runnable;
    }

    private n(ViewGroup viewGroup, int i, Context context) {
        this.a = context;
        this.c = viewGroup;
        this.b = i;
    }

    public n(@kya ViewGroup viewGroup, @kya View view) {
        this.b = -1;
        this.c = viewGroup;
        this.d = view;
    }
}
