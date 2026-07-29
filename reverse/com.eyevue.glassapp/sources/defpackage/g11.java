package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class g11<R> implements nog<R> {
    public final nog<Drawable> a;

    public final class a implements jog<R> {
        public final jog<Drawable> a;

        public a(jog<Drawable> jogVar) {
            this.a = jogVar;
        }

        @Override // defpackage.jog
        public boolean transition(R r, jog.a aVar) {
            return this.a.transition(new BitmapDrawable(aVar.getView().getResources(), g11.this.a(r)), aVar);
        }
    }

    public g11(nog<Drawable> nogVar) {
        this.a = nogVar;
    }

    public abstract Bitmap a(R r);

    @Override // defpackage.nog
    public jog<R> build(ig3 ig3Var, boolean z) {
        return new a(this.a.build(ig3Var, z));
    }
}
