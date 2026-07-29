package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
public final class zi4 extends tog<zi4, Drawable> {
    @kya
    public static zi4 with(@kya nog<Drawable> nogVar) {
        return new zi4().transition(nogVar);
    }

    @kya
    public static zi4 withCrossFade() {
        return new zi4().crossFade();
    }

    @kya
    public zi4 crossFade() {
        return crossFade(new oi4.a());
    }

    @kya
    public static zi4 withCrossFade(int i) {
        return new zi4().crossFade(i);
    }

    @kya
    public zi4 crossFade(int i) {
        return crossFade(new oi4.a(i));
    }

    @kya
    public static zi4 withCrossFade(@kya oi4 oi4Var) {
        return new zi4().crossFade(oi4Var);
    }

    @kya
    public zi4 crossFade(@kya oi4 oi4Var) {
        return transition(oi4Var);
    }

    @kya
    public static zi4 withCrossFade(@kya oi4.a aVar) {
        return new zi4().crossFade(aVar);
    }

    @kya
    public zi4 crossFade(@kya oi4.a aVar) {
        return crossFade(aVar.build());
    }
}
