package defpackage;

import android.os.CancellationSignal;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class gm2 {
    public static final boolean a = false;

    @dza
    public static final String b = "ScrollCapture";

    public static final class a extends ah8 implements gm6<Throwable, u1h> {
        public final /* synthetic */ CancellationSignal a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CancellationSignal cancellationSignal) {
            super(1);
            this.a = cancellationSignal;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b Throwable th) {
            if (th != null) {
                this.a.cancel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s68 launchWithCancellationSignal(r13 r13Var, CancellationSignal cancellationSignal, wm6<? super r13, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        final s68 s68VarLaunch$default = of1.launch$default(r13Var, null, null, wm6Var, 3, null);
        s68VarLaunch$default.invokeOnCompletion(new a(cancellationSignal));
        cancellationSignal.setOnCancelListener(new CancellationSignal.OnCancelListener() { // from class: fm2
            @Override // android.os.CancellationSignal.OnCancelListener
            public final void onCancel() {
                s68.a.cancel$default(s68VarLaunch$default, (CancellationException) null, 1, (Object) null);
            }
        });
        return s68VarLaunch$default;
    }
}
