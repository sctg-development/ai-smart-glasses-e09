package defpackage;

import android.content.Context;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

/* JADX INFO: loaded from: classes4.dex */
public class pfh<R> implements nog<R> {
    public final fjh.a a;
    public jog<R> b;

    public static class a implements fjh.a {
        public final Animation a;

        public a(Animation animation) {
            this.a = animation;
        }

        @Override // fjh.a
        public Animation build(Context context) {
            return this.a;
        }
    }

    public static class b implements fjh.a {
        public final int a;

        public b(int i) {
            this.a = i;
        }

        @Override // fjh.a
        public Animation build(Context context) {
            return AnimationUtils.loadAnimation(context, this.a);
        }
    }

    public pfh(Animation animation) {
        this(new a(animation));
    }

    @Override // defpackage.nog
    public jog<R> build(ig3 ig3Var, boolean z) {
        if (ig3Var == ig3.MEMORY_CACHE || !z) {
            return hxa.get();
        }
        if (this.b == null) {
            this.b = new fjh(this.a);
        }
        return this.b;
    }

    public pfh(int i) {
        this(new b(i));
    }

    public pfh(fjh.a aVar) {
        this.a = aVar;
    }
}
