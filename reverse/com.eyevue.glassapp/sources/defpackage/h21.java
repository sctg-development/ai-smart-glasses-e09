package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
public final class h21 extends tog<h21, Bitmap> {
    @kya
    public static h21 with(@kya nog<Bitmap> nogVar) {
        return new h21().transition(nogVar);
    }

    @kya
    public static h21 withCrossFade() {
        return new h21().crossFade();
    }

    @kya
    public static h21 withWrapped(@kya nog<Drawable> nogVar) {
        return new h21().transitionUsing(nogVar);
    }

    @kya
    public h21 crossFade() {
        return crossFade(new oi4.a());
    }

    @kya
    public h21 transitionUsing(@kya nog<Drawable> nogVar) {
        return transition(new g21(nogVar));
    }

    @kya
    public static h21 withCrossFade(int i) {
        return new h21().crossFade(i);
    }

    @kya
    public h21 crossFade(int i) {
        return crossFade(new oi4.a(i));
    }

    @kya
    public static h21 withCrossFade(@kya oi4 oi4Var) {
        return new h21().crossFade(oi4Var);
    }

    @kya
    public h21 crossFade(@kya oi4 oi4Var) {
        return transitionUsing(oi4Var);
    }

    @kya
    public static h21 withCrossFade(@kya oi4.a aVar) {
        return new h21().crossFade(aVar);
    }

    @kya
    public h21 crossFade(@kya oi4.a aVar) {
        return transitionUsing(aVar.build());
    }
}
