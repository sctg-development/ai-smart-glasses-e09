package defpackage;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.compose.ui.graphics.layer.view.DrawChildContainer;
import androidx.compose.ui.graphics.layer.view.ViewLayerContainer;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidGraphicsContext.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidGraphicsContext.android.kt\nandroidx/compose/ui/graphics/AndroidGraphicsContext\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,221:1\n1#2:222\n*E\n"})
public final class xs implements ex6 {

    @dza
    public static final c h = new c(null);
    public static boolean i = true;
    public static final boolean j = false;

    @dza
    public final ViewGroup a;

    @k1b
    public DrawChildContainer d;
    public boolean e;
    public boolean f;

    @dza
    public final Object b = new Object();

    @k1b
    public final bi8 c = null;

    @k1b
    public final ComponentCallbacks2 g = null;

    public static final class a implements ComponentCallbacks2 {

        /* JADX INFO: renamed from: xs$a$a, reason: collision with other inner class name */
        public static final class ViewTreeObserverOnPreDrawListenerC0780a implements ViewTreeObserver.OnPreDrawListener {
            public final /* synthetic */ xs a;

            public ViewTreeObserverOnPreDrawListenerC0780a(xs xsVar) {
                this.a = xsVar;
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                this.a.c.updateLayerPersistence();
                this.a.a.getViewTreeObserver().removeOnPreDrawListener(this);
                this.a.f = false;
                return true;
            }
        }

        public a() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(@dza Configuration configuration) {
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i) {
            if (i < 40 || xs.this.f) {
                return;
            }
            xs.this.c.destroy();
            xs.this.a.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC0780a(xs.this));
            xs.this.f = true;
        }
    }

    public static final class b implements View.OnAttachStateChangeListener {
        public b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@dza View view) {
            xs.this.registerComponentCallback(view.getContext());
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@dza View view) {
            xs.this.unregisterComponentCallback(view.getContext());
            xs.this.c.destroy();
        }
    }

    public static final class c {
        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        public final boolean isRenderNodeCompatible() {
            return xs.i;
        }

        public final void setRenderNodeCompatible(boolean z) {
            xs.i = z;
        }

        private c() {
        }
    }

    @smd(29)
    public static final class d {

        @dza
        public static final d a = new d();

        private d() {
        }

        @lb8
        @la4
        public static final long getUniqueDrawingId(@dza View view) {
            return view.getUniqueDrawingId();
        }
    }

    public xs(@dza ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    private final long getUniqueDrawingId(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return d.getUniqueDrawingId(view);
        }
        return -1L;
    }

    private final DrawChildContainer obtainViewLayerContainer(ViewGroup viewGroup) {
        DrawChildContainer drawChildContainer = this.d;
        if (drawChildContainer != null) {
            return drawChildContainer;
        }
        ViewLayerContainer viewLayerContainer = new ViewLayerContainer(viewGroup.getContext());
        viewGroup.addView(viewLayerContainer);
        this.d = viewLayerContainer;
        return viewLayerContainer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void registerComponentCallback(Context context) {
        if (this.e) {
            return;
        }
        context.getApplicationContext().registerComponentCallbacks(this.g);
        this.e = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unregisterComponentCallback(Context context) {
        if (this.e) {
            context.getApplicationContext().unregisterComponentCallbacks(this.g);
            this.e = false;
        }
    }

    @Override // defpackage.ex6
    @dza
    public gx6 createGraphicsLayer() {
        androidx.compose.ui.graphics.layer.a ly6Var;
        gx6 gx6Var;
        synchronized (this.b) {
            try {
                long uniqueDrawingId = getUniqueDrawingId(this.a);
                if (Build.VERSION.SDK_INT >= 29) {
                    ly6Var = new ky6(uniqueDrawingId, null, null, 6, null);
                } else if (i) {
                    try {
                        ly6Var = new lx6(this.a, uniqueDrawingId, null, null, 12, null);
                    } catch (Throwable unused) {
                        i = false;
                        ly6Var = new ly6(obtainViewLayerContainer(this.a), uniqueDrawingId, null, null, 12, null);
                    }
                } else {
                    ly6Var = new ly6(obtainViewLayerContainer(this.a), uniqueDrawingId, null, null, 12, null);
                }
                gx6Var = new gx6(ly6Var, this.c);
            } catch (Throwable th) {
                throw th;
            }
        }
        return gx6Var;
    }

    public final boolean isLayerManagerInitialized() {
        bi8 bi8Var = this.c;
        if (bi8Var != null) {
            return bi8Var.hasImageReader();
        }
        return false;
    }

    @Override // defpackage.ex6
    public void releaseGraphicsLayer(@dza gx6 gx6Var) {
        synchronized (this.b) {
            gx6Var.release$ui_graphics_release();
            u1h u1hVar = u1h.a;
        }
    }
}
