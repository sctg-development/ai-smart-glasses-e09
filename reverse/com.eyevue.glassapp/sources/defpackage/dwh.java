package defpackage;

import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@px7
public final class dwh {

    @dza
    public static final dwh a = new dwh();

    @dza
    public static final AtomicReference<cwh> b = new AtomicReference<>(cwh.a.getLifecycleAware());
    public static final int c = 8;

    public static final class a implements View.OnAttachStateChangeListener {
        public final /* synthetic */ s68 a;

        public a(s68 s68Var) {
            this.a = s68Var;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@dza View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@dza View view) {
            view.removeOnAttachStateChangeListener(this);
            s68.a.cancel$default(this.a, (CancellationException) null, 1, (Object) null);
        }
    }

    @si3(c = "androidx.compose.ui.platform.WindowRecomposerPolicy$createAndInstallWindowRecomposer$unsetJob$1", f = "WindowRecomposer.android.kt", i = {}, l = {235}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ rad b;
        public final /* synthetic */ View c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(rad radVar, View view, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.b = radVar;
            this.c = view;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return new b(this.b, this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            try {
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    rad radVar = this.b;
                    this.a = 1;
                    if (radVar.join(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                if (ewh.getCompositionContext(this.c) == this.b) {
                    ewh.setCompositionContext(this.c, null);
                }
                return u1h.a;
            } catch (Throwable th) {
                if (ewh.getCompositionContext(this.c) == this.b) {
                    ewh.setCompositionContext(this.c, null);
                }
                throw th;
            }
        }
    }

    private dwh() {
    }

    @o1d
    public final boolean compareAndSetFactory(@dza cwh cwhVar, @dza cwh cwhVar2) {
        return fra.a(b, cwhVar, cwhVar2);
    }

    @dza
    public final rad createAndInstallWindowRecomposer$ui_release(@dza View view) {
        rad radVarCreateRecomposer = b.get().createRecomposer(view);
        ewh.setCompositionContext(view, radVarCreateRecomposer);
        view.addOnAttachStateChangeListener(new a(of1.launch$default(ev6.a, c27.from(view.getHandler(), "windowRecomposer cleanup").getImmediate(), null, new b(radVarCreateRecomposer, view, null), 2, null)));
        return radVarCreateRecomposer;
    }

    @dza
    @o1d
    public final cwh getAndSetFactory(@dza cwh cwhVar) {
        return b.getAndSet(cwhVar);
    }

    public final void setFactory(@dza cwh cwhVar) {
        b.set(cwhVar);
    }

    public final <R> R withFactory(@dza cwh cwhVar, @dza dm6<? extends R> dm6Var) throws IllegalAccessException, InvocationTargetException {
        cwh andSetFactory = getAndSetFactory(cwhVar);
        try {
            R rInvoke = dm6Var.invoke();
            wp7.finallyStart(1);
            if (!compareAndSetFactory(cwhVar, andSetFactory)) {
                throw new IllegalStateException("WindowRecomposerFactory was set to unexpected value; cannot safely restore old state");
            }
            wp7.finallyEnd(1);
            return rInvoke;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wp7.finallyStart(1);
                if (compareAndSetFactory(cwhVar, andSetFactory)) {
                    wp7.finallyEnd(1);
                    throw th2;
                }
                rz4.addSuppressed(th, new IllegalStateException("WindowRecomposerFactory was set to unexpected value; cannot safely restore old state"));
                throw th;
            }
        }
    }
}
