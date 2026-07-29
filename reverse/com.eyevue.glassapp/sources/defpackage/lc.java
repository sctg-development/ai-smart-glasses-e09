package defpackage;

import android.content.Context;
import android.content.Intent;
import androidx.core.app.ActivityOptionsCompat;

/* JADX INFO: loaded from: classes.dex */
public final class lc<I, O> extends rc<u1h> {

    @dza
    public final rc<I> a;

    @dza
    public final mc<I, O> b;
    public final I c;

    @dza
    public final kk8 d = mm8.lazy(new a(this));

    public static final class a extends ah8 implements dm6<C0500a> {
        public final /* synthetic */ lc<I, O> a;

        /* JADX INFO: renamed from: lc$a$a, reason: collision with other inner class name */
        public static final class C0500a extends mc<u1h, O> {
            public final /* synthetic */ lc<I, O> a;

            public C0500a(lc<I, O> lcVar) {
                this.a = lcVar;
            }

            @Override // defpackage.mc
            public O parseResult(int i, @k1b Intent intent) {
                return this.a.getCallerContract().parseResult(i, intent);
            }

            @Override // defpackage.mc
            @dza
            public Intent createIntent(@dza Context context, @dza u1h u1hVar) {
                return this.a.getCallerContract().createIntent(context, this.a.getCallerInput());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(lc<I, O> lcVar) {
            super(0);
            this.a = lcVar;
        }

        @Override // defpackage.dm6
        @dza
        public final C0500a invoke() {
            return new C0500a(this.a);
        }
    }

    public lc(@dza rc<I> rcVar, @dza mc<I, O> mcVar, I i) {
        this.a = rcVar;
        this.b = mcVar;
        this.c = i;
    }

    @dza
    public final mc<I, O> getCallerContract() {
        return this.b;
    }

    public final I getCallerInput() {
        return this.c;
    }

    @Override // defpackage.rc
    @dza
    public mc<u1h, ?> getContract() {
        return getResultContract();
    }

    @dza
    public final rc<I> getLauncher() {
        return this.a;
    }

    @dza
    public final mc<u1h, O> getResultContract() {
        return (mc) this.d.getValue();
    }

    @Override // defpackage.rc
    public void unregister() {
        this.a.unregister();
    }

    @Override // defpackage.rc
    public void launch(@dza u1h u1hVar, @k1b ActivityOptionsCompat activityOptionsCompat) {
        this.a.launch(this.c, activityOptionsCompat);
    }
}
