package defpackage;

import android.view.View;
import android.view.ViewStub;

/* JADX INFO: loaded from: classes3.dex */
public class zih {
    public ViewStub a;
    public fgh b;
    public View c;
    public ViewStub.OnInflateListener d;
    public fgh e;
    public ViewStub.OnInflateListener f;

    public class a implements ViewStub.OnInflateListener {
        public a() {
        }

        @Override // android.view.ViewStub.OnInflateListener
        public void onInflate(ViewStub viewStub, View view) {
            zih.this.c = view;
            zih zihVar = zih.this;
            zihVar.b = ve3.a(zihVar.e.M, view, viewStub.getLayoutResource());
            zih.this.a = null;
            if (zih.this.d != null) {
                zih.this.d.onInflate(viewStub, view);
                zih.this.d = null;
            }
            zih.this.e.invalidateAll();
            zih.this.e.l();
        }
    }

    public zih(@kya ViewStub viewStub) {
        a aVar = new a();
        this.f = aVar;
        this.a = viewStub;
        viewStub.setOnInflateListener(aVar);
    }

    @l1b
    public fgh getBinding() {
        return this.b;
    }

    public View getRoot() {
        return this.c;
    }

    @l1b
    public ViewStub getViewStub() {
        return this.a;
    }

    public boolean isInflated() {
        return this.c != null;
    }

    public void setContainingBinding(@kya fgh fghVar) {
        this.e = fghVar;
    }

    public void setOnInflateListener(@l1b ViewStub.OnInflateListener onInflateListener) {
        if (this.a != null) {
            this.d = onInflateListener;
        }
    }
}
