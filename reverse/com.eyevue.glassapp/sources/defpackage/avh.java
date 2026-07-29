package defpackage;

import android.os.Build;
import android.os.CancellationSignal;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.WindowInsetsController;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes3.dex */
public final class avh {

    @Deprecated
    public static final int b = 0;
    public static final int c = 1;

    @Deprecated
    public static final int d = 1;
    public static final int e = 2;
    public final e a;

    @smd(20)
    public static class a extends e {

        @kya
        public final Window a;

        @kya
        public final i8f b;

        public a(@kya Window window, @kya i8f i8fVar) {
            this.a = window;
            this.b = i8fVar;
        }

        private void hideForType(int i) {
            if (i == 1) {
                f(4);
            } else if (i == 2) {
                f(2);
            } else {
                if (i != 8) {
                    return;
                }
                this.b.hide();
            }
        }

        private void showForType(int i) {
            if (i == 1) {
                h(4);
                i(1024);
            } else if (i == 2) {
                h(2);
            } else {
                if (i != 8) {
                    return;
                }
                this.b.show();
            }
        }

        @Override // avh.e
        public void a(int i, long j, Interpolator interpolator, CancellationSignal cancellationSignal, oth othVar) {
        }

        @Override // avh.e
        public void addOnControllableInsetsChangedListener(f fVar) {
        }

        @Override // avh.e
        public int b() {
            return 0;
        }

        @Override // avh.e
        public void c(int i) {
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    hideForType(i2);
                }
            }
        }

        @Override // avh.e
        public void d(int i) {
            if (i == 0) {
                h(6144);
                return;
            }
            if (i == 1) {
                h(4096);
                f(2048);
            } else {
                if (i != 2) {
                    return;
                }
                h(2048);
                f(4096);
            }
        }

        @Override // avh.e
        public void e(int i) {
            for (int i2 = 1; i2 <= 256; i2 <<= 1) {
                if ((i & i2) != 0) {
                    showForType(i2);
                }
            }
        }

        public void f(int i) {
            View decorView = this.a.getDecorView();
            decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
        }

        public void g(int i) {
            this.a.addFlags(i);
        }

        public void h(int i) {
            View decorView = this.a.getDecorView();
            decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
        }

        public void i(int i) {
            this.a.clearFlags(i);
        }

        @Override // avh.e
        public void removeOnControllableInsetsChangedListener(@kya f fVar) {
        }
    }

    @smd(23)
    public static class b extends a {
        public b(@kya Window window, @kya i8f i8fVar) {
            super(window, i8fVar);
        }

        @Override // avh.e
        public boolean isAppearanceLightStatusBars() {
            return (this.a.getDecorView().getSystemUiVisibility() & 8192) != 0;
        }

        @Override // avh.e
        public void setAppearanceLightStatusBars(boolean z) {
            if (!z) {
                h(8192);
                return;
            }
            i(67108864);
            g(Integer.MIN_VALUE);
            f(8192);
        }
    }

    @smd(26)
    public static class c extends b {
        public c(@kya Window window, @kya i8f i8fVar) {
            super(window, i8fVar);
        }

        @Override // avh.e
        public boolean isAppearanceLightNavigationBars() {
            return (this.a.getDecorView().getSystemUiVisibility() & 16) != 0;
        }

        @Override // avh.e
        public void setAppearanceLightNavigationBars(boolean z) {
            if (!z) {
                h(16);
                return;
            }
            i(134217728);
            g(Integer.MIN_VALUE);
            f(16);
        }
    }

    public static class e {
        public void a(int i, long j, Interpolator interpolator, CancellationSignal cancellationSignal, oth othVar) {
        }

        public void addOnControllableInsetsChangedListener(f fVar) {
        }

        public int b() {
            return 0;
        }

        public void c(int i) {
        }

        public void d(int i) {
        }

        public void e(int i) {
        }

        public boolean isAppearanceLightNavigationBars() {
            return false;
        }

        public boolean isAppearanceLightStatusBars() {
            return false;
        }

        public void removeOnControllableInsetsChangedListener(@kya f fVar) {
        }

        public void setAppearanceLightNavigationBars(boolean z) {
        }

        public void setAppearanceLightStatusBars(boolean z) {
        }
    }

    public interface f {
        void onControllableInsetsChanged(@kya avh avhVar, int i);
    }

    @smd(30)
    @Deprecated
    private avh(@kya WindowInsetsController windowInsetsController) {
        this.a = new d(windowInsetsController, this, new i8f(windowInsetsController));
    }

    @kya
    @smd(30)
    @Deprecated
    public static avh toWindowInsetsControllerCompat(@kya WindowInsetsController windowInsetsController) {
        return new avh(windowInsetsController);
    }

    public void addOnControllableInsetsChangedListener(@kya f fVar) {
        this.a.addOnControllableInsetsChangedListener(fVar);
    }

    public void controlWindowInsetsAnimation(int i, long j, @l1b Interpolator interpolator, @l1b CancellationSignal cancellationSignal, @kya oth othVar) {
        this.a.a(i, j, interpolator, cancellationSignal, othVar);
    }

    @nrf({"WrongConstant"})
    public int getSystemBarsBehavior() {
        return this.a.b();
    }

    public void hide(int i) {
        this.a.c(i);
    }

    public boolean isAppearanceLightNavigationBars() {
        return this.a.isAppearanceLightNavigationBars();
    }

    public boolean isAppearanceLightStatusBars() {
        return this.a.isAppearanceLightStatusBars();
    }

    public void removeOnControllableInsetsChangedListener(@kya f fVar) {
        this.a.removeOnControllableInsetsChangedListener(fVar);
    }

    public void setAppearanceLightNavigationBars(boolean z) {
        this.a.setAppearanceLightNavigationBars(z);
    }

    public void setAppearanceLightStatusBars(boolean z) {
        this.a.setAppearanceLightStatusBars(z);
    }

    public void setSystemBarsBehavior(int i) {
        this.a.d(i);
    }

    public void show(int i) {
        this.a.e(i);
    }

    @smd(30)
    public static class d extends e {
        public final avh a;
        public final WindowInsetsController b;
        public final i8f c;
        public final rte<f, WindowInsetsController.OnControllableInsetsChangedListener> d;
        public Window e;

        public class a implements WindowInsetsAnimationControlListener {
            public uth a = null;
            public final /* synthetic */ oth b;

            public a(oth othVar) {
                this.b = othVar;
            }

            public void onCancelled(@l1b WindowInsetsAnimationController windowInsetsAnimationController) {
                this.b.onCancelled(windowInsetsAnimationController == null ? null : this.a);
            }

            public void onFinished(@kya WindowInsetsAnimationController windowInsetsAnimationController) {
                this.b.onFinished(this.a);
            }

            public void onReady(@kya WindowInsetsAnimationController windowInsetsAnimationController, int i) {
                uth uthVar = new uth(windowInsetsAnimationController);
                this.a = uthVar;
                this.b.onReady(uthVar, i);
            }
        }

        public d(@kya Window window, @kya avh avhVar, @kya i8f i8fVar) {
            this(window.getInsetsController(), avhVar, i8fVar);
            this.e = window;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$addOnControllableInsetsChangedListener$0(f fVar, WindowInsetsController windowInsetsController, int i) {
            if (this.b == windowInsetsController) {
                fVar.onControllableInsetsChanged(this.a, i);
            }
        }

        @Override // avh.e
        public void a(int i, long j, @l1b Interpolator interpolator, @l1b CancellationSignal cancellationSignal, @kya oth othVar) {
            this.b.controlWindowInsetsAnimation(i, j, interpolator, cancellationSignal, new a(othVar));
        }

        @Override // avh.e
        public void addOnControllableInsetsChangedListener(@kya final f fVar) {
            if (this.d.containsKey(fVar)) {
                return;
            }
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListener = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: hvh
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController, int i) {
                    this.a.lambda$addOnControllableInsetsChangedListener$0(fVar, windowInsetsController, i);
                }
            };
            this.d.put(fVar, onControllableInsetsChangedListener);
            this.b.addOnControllableInsetsChangedListener(onControllableInsetsChangedListener);
        }

        @Override // avh.e
        @nrf({"WrongConstant"})
        public int b() {
            return this.b.getSystemBarsBehavior();
        }

        @Override // avh.e
        public void c(int i) {
            if ((i & 8) != 0) {
                this.c.hide();
            }
            this.b.hide(i & (-9));
        }

        @Override // avh.e
        public void d(int i) {
            this.b.setSystemBarsBehavior(i);
        }

        @Override // avh.e
        public void e(int i) {
            if ((i & 8) != 0) {
                this.c.show();
            }
            this.b.show(i & (-9));
        }

        public void g(int i) {
            View decorView = this.e.getDecorView();
            decorView.setSystemUiVisibility(i | decorView.getSystemUiVisibility());
        }

        public void h(int i) {
            View decorView = this.e.getDecorView();
            decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
        }

        @Override // avh.e
        public boolean isAppearanceLightNavigationBars() {
            this.b.setSystemBarsAppearance(0, 0);
            return (this.b.getSystemBarsAppearance() & 16) != 0;
        }

        @Override // avh.e
        public boolean isAppearanceLightStatusBars() {
            this.b.setSystemBarsAppearance(0, 0);
            return (this.b.getSystemBarsAppearance() & 8) != 0;
        }

        @Override // avh.e
        public void removeOnControllableInsetsChangedListener(@kya f fVar) {
            WindowInsetsController.OnControllableInsetsChangedListener onControllableInsetsChangedListenerA = fvh.a(this.d.remove(fVar));
            if (onControllableInsetsChangedListenerA != null) {
                this.b.removeOnControllableInsetsChangedListener(onControllableInsetsChangedListenerA);
            }
        }

        @Override // avh.e
        public void setAppearanceLightNavigationBars(boolean z) {
            if (z) {
                if (this.e != null) {
                    g(16);
                }
                this.b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.e != null) {
                    h(16);
                }
                this.b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // avh.e
        public void setAppearanceLightStatusBars(boolean z) {
            if (z) {
                if (this.e != null) {
                    g(8192);
                }
                this.b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.e != null) {
                    h(8192);
                }
                this.b.setSystemBarsAppearance(0, 8);
            }
        }

        public d(@kya WindowInsetsController windowInsetsController, @kya avh avhVar, @kya i8f i8fVar) {
            this.d = new rte<>();
            this.b = windowInsetsController;
            this.a = avhVar;
            this.c = i8fVar;
        }
    }

    public avh(@kya Window window, @kya View view) {
        i8f i8fVar = new i8f(view);
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new d(window, this, i8fVar);
        } else {
            this.a = new c(window, i8fVar);
        }
    }
}
