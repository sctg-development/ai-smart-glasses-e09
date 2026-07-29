package com.blankj.utilcode.util;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.NotificationManagerCompat;
import com.blankj.utilcode.R;
import defpackage.em1;
import defpackage.gx2;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.tkf;
import defpackage.ui4;
import defpackage.vfh;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class ToastUtils {
    public static final String l = "TAG_TOAST";
    public static final int m = -16777217;
    public static final String n = "toast null";
    public static final String o = "toast nothing";
    public static final ToastUtils p = make();
    public static WeakReference<e> q;
    public String a;
    public int b = -1;
    public int c = -1;
    public int d = -1;
    public int e = -16777217;
    public int f = -1;
    public int g = -16777217;
    public int h = -1;
    public boolean i = false;
    public Drawable[] j = new Drawable[4];
    public boolean k = false;

    public static final class UtilsMaxWidthRelativeLayout extends RelativeLayout {
        public static final int a = n.v(80.0f);

        public UtilsMaxWidthRelativeLayout(Context context) {
            super(context);
        }

        @Override // android.widget.RelativeLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(n.J() - a, Integer.MIN_VALUE), i2);
        }

        public UtilsMaxWidthRelativeLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public UtilsMaxWidthRelativeLayout(Context context, AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
        }
    }

    public static class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            if (ToastUtils.q != null) {
                e eVar = (e) ToastUtils.q.get();
                if (eVar != null) {
                    eVar.cancel();
                }
                WeakReference unused = ToastUtils.q = null;
            }
        }
    }

    public static class b implements Runnable {
        public final /* synthetic */ View b;
        public final /* synthetic */ CharSequence c;
        public final /* synthetic */ int d;

        public b(View view, CharSequence charSequence, int i) {
            this.b = view;
            this.c = charSequence;
            this.d = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            ToastUtils.cancel();
            e eVarNewToast = ToastUtils.newToast(ToastUtils.this);
            WeakReference unused = ToastUtils.q = new WeakReference(eVarNewToast);
            View view = this.b;
            if (view != null) {
                eVarNewToast.setToastView(view);
            } else {
                eVarNewToast.setToastView(this.c);
            }
            eVarNewToast.show(this.d);
        }
    }

    public static final class d extends c {
        public static int f;
        public l.a d;
        public e e;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.cancel();
            }
        }

        public class b extends l.a {
            public final /* synthetic */ int a;

            public b(int i) {
                this.a = i;
            }

            @Override // com.blankj.utilcode.util.l.a
            public void onActivityCreated(@kya Activity activity) {
                if (activity == null) {
                    throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
                }
                if (d.this.isShowing()) {
                    d.this.showWithActivityView(activity, this.a, false);
                }
            }
        }

        public d(ToastUtils toastUtils) {
            super(toastUtils);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean isShowing() {
            return this.d != null;
        }

        private void registerLifecycleCallback() {
            b bVar = new b(f);
            this.d = bVar;
            n.b(bVar);
        }

        private e showSystemToast(int i) {
            g gVar = new g(this.b);
            gVar.a = this.a;
            gVar.show(i);
            return gVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void showWithActivityView(Activity activity, int i, boolean z) {
            Window window = activity.getWindow();
            if (window != null) {
                ViewGroup viewGroup = (ViewGroup) window.getDecorView();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = this.a.getGravity();
                layoutParams.bottomMargin = this.a.getYOffset() + n.Z();
                layoutParams.topMargin = this.a.getYOffset() + n.d0();
                layoutParams.leftMargin = this.a.getXOffset();
                View viewA = a(i);
                if (z) {
                    viewA.setAlpha(0.0f);
                    viewA.animate().alpha(1.0f).setDuration(200L).start();
                }
                viewGroup.addView(viewA, layoutParams);
            }
        }

        private e showWithActivityWindow(Activity activity, int i) {
            h hVar = new h(this.b, activity.getWindowManager(), 99);
            hVar.c = a(-1);
            hVar.a = this.a;
            hVar.show(i);
            return hVar;
        }

        private void unregisterLifecycleCallback() {
            n.R0(this.d);
            this.d = null;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.c, com.blankj.utilcode.util.ToastUtils.e
        public void cancel() {
            Window window;
            if (isShowing()) {
                unregisterLifecycleCallback();
                for (Activity activity : n.I()) {
                    if (n.o0(activity) && (window = activity.getWindow()) != null) {
                        ViewGroup viewGroup = (ViewGroup) window.getDecorView();
                        StringBuilder sb = new StringBuilder();
                        sb.append(ToastUtils.l);
                        sb.append(f - 1);
                        View viewFindViewWithTag = viewGroup.findViewWithTag(sb.toString());
                        if (viewFindViewWithTag != null) {
                            try {
                                viewGroup.removeView(viewFindViewWithTag);
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
            e eVar = this.e;
            if (eVar != null) {
                eVar.cancel();
                this.e = null;
            }
            super.cancel();
        }

        @Override // com.blankj.utilcode.util.ToastUtils.e
        public void show(int i) {
            if (this.a == null) {
                return;
            }
            if (!n.q0()) {
                this.e = showSystemToast(i);
                return;
            }
            boolean z = false;
            for (Activity activity : n.I()) {
                if (n.o0(activity)) {
                    if (z) {
                        showWithActivityView(activity, f, true);
                    } else {
                        this.e = showWithActivityWindow(activity, i);
                        z = true;
                    }
                }
            }
            if (!z) {
                this.e = showSystemToast(i);
                return;
            }
            registerLifecycleCallback();
            n.T0(new a(), i == 0 ? 2000L : 3500L);
            f++;
        }
    }

    public interface e {
        void cancel();

        void setToastView(View view);

        void setToastView(CharSequence charSequence);

        void show(int i);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface f {
        public static final String u0 = "light";
        public static final String v0 = "dark";
    }

    public static final class g extends c {

        public static class a extends Handler {
            public Handler a;

            public a(Handler handler) {
                this.a = handler;
            }

            @Override // android.os.Handler
            public void dispatchMessage(@kya Message message) {
                if (message == null) {
                    throw new NullPointerException("Argument 'msg' of type Message (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
                }
                try {
                    this.a.dispatchMessage(message);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // android.os.Handler
            public void handleMessage(@kya Message message) {
                if (message == null) {
                    throw new NullPointerException("Argument 'msg' of type Message (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
                }
                this.a.handleMessage(message);
            }
        }

        public g(ToastUtils toastUtils) {
            super(toastUtils);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.e
        public void show(int i) {
            Toast toast = this.a;
            if (toast == null) {
                return;
            }
            toast.setDuration(i);
            this.a.show();
        }
    }

    public static void cancel() {
        n.S0(new a());
    }

    @kya
    public static ToastUtils getDefaultMaker() {
        ToastUtils toastUtils = p;
        if (toastUtils != null) {
            return toastUtils;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ToastUtils.getDefaultMaker() marked by @androidx.annotation.NonNull");
    }

    private int getDuration() {
        return this.i ? 1 : 0;
    }

    private static CharSequence getToastFriendlyText(CharSequence charSequence) {
        if (charSequence == null) {
            return n;
        }
        return charSequence.length() == 0 ? o : charSequence;
    }

    @kya
    public static ToastUtils make() {
        return new ToastUtils();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static e newToast(ToastUtils toastUtils) {
        if (toastUtils.k || !NotificationManagerCompat.from(l.getApp()).areNotificationsEnabled() || n.v0()) {
            return n.v0() ? new h(toastUtils, 2038) : new d(toastUtils);
        }
        return new g(toastUtils);
    }

    public static void showLong(@l1b CharSequence charSequence) {
        show(charSequence, 1, p);
    }

    public static void showShort(@l1b CharSequence charSequence) {
        show(charSequence, 0, p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View tryApplyUtilsToastView(CharSequence charSequence) {
        if (!f.v0.equals(this.a) && !f.u0.equals(this.a)) {
            Drawable[] drawableArr = this.j;
            if (drawableArr[0] == null && drawableArr[1] == null && drawableArr[2] == null && drawableArr[3] == null) {
                return null;
            }
        }
        View viewG0 = n.G0(R.layout.utils_toast_view);
        TextView textView = (TextView) viewG0.findViewById(android.R.id.message);
        if (f.v0.equals(this.a)) {
            ((GradientDrawable) viewG0.getBackground().mutate()).setColor(Color.parseColor("#BB000000"));
            textView.setTextColor(-1);
        }
        textView.setText(charSequence);
        if (this.j[0] != null) {
            View viewFindViewById = viewG0.findViewById(R.id.utvLeftIconView);
            vfh.setBackground(viewFindViewById, this.j[0]);
            viewFindViewById.setVisibility(0);
        }
        if (this.j[1] != null) {
            View viewFindViewById2 = viewG0.findViewById(R.id.utvTopIconView);
            vfh.setBackground(viewFindViewById2, this.j[1]);
            viewFindViewById2.setVisibility(0);
        }
        if (this.j[2] != null) {
            View viewFindViewById3 = viewG0.findViewById(R.id.utvRightIconView);
            vfh.setBackground(viewFindViewById3, this.j[2]);
            viewFindViewById3.setVisibility(0);
        }
        if (this.j[3] != null) {
            View viewFindViewById4 = viewG0.findViewById(R.id.utvBottomIconView);
            vfh.setBackground(viewFindViewById4, this.j[3]);
            viewFindViewById4.setVisibility(0);
        }
        return viewG0;
    }

    @kya
    public final ToastUtils setBgColor(@m92 int i) {
        this.e = i;
        return this;
    }

    @kya
    public final ToastUtils setBgResource(@ui4 int i) {
        this.f = i;
        return this;
    }

    @kya
    public final ToastUtils setBottomIcon(int i) {
        ToastUtils bottomIcon = setBottomIcon(gx2.getDrawable(l.getApp(), i));
        if (bottomIcon != null) {
            return bottomIcon;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ToastUtils.setBottomIcon() marked by @androidx.annotation.NonNull");
    }

    @kya
    public final ToastUtils setDurationIsLong(boolean z) {
        this.i = z;
        return this;
    }

    @kya
    public final ToastUtils setGravity(int i, int i2, int i3) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        return this;
    }

    @kya
    public final ToastUtils setLeftIcon(@ui4 int i) {
        ToastUtils leftIcon = setLeftIcon(gx2.getDrawable(l.getApp(), i));
        if (leftIcon != null) {
            return leftIcon;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ToastUtils.setLeftIcon() marked by @androidx.annotation.NonNull");
    }

    @kya
    public final ToastUtils setMode(String str) {
        this.a = str;
        return this;
    }

    @kya
    public final ToastUtils setNotUseSystemToast() {
        this.k = true;
        return this;
    }

    @kya
    public final ToastUtils setRightIcon(@ui4 int i) {
        ToastUtils rightIcon = setRightIcon(gx2.getDrawable(l.getApp(), i));
        if (rightIcon != null) {
            return rightIcon;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ToastUtils.setRightIcon() marked by @androidx.annotation.NonNull");
    }

    @kya
    public final ToastUtils setTextColor(@m92 int i) {
        this.g = i;
        return this;
    }

    @kya
    public final ToastUtils setTextSize(int i) {
        this.h = i;
        return this;
    }

    @kya
    public final ToastUtils setTopIcon(@ui4 int i) {
        ToastUtils topIcon = setTopIcon(gx2.getDrawable(l.getApp(), i));
        if (topIcon != null) {
            return topIcon;
        }
        throw new NullPointerException("Detected an attempt to return null from a method com.blankj.utilcode.util.ToastUtils.setTopIcon() marked by @androidx.annotation.NonNull");
    }

    public final void show(@l1b CharSequence charSequence) {
        show(charSequence, getDuration(), this);
    }

    public static abstract class c implements e {
        public Toast a = new Toast(l.getApp());
        public ToastUtils b;
        public View c;

        public c(ToastUtils toastUtils) {
            this.b = toastUtils;
            if (toastUtils.b == -1 && this.b.c == -1 && this.b.d == -1) {
                return;
            }
            this.a.setGravity(this.b.b, this.b.c, this.b.d);
        }

        private void processRtlIfNeed() {
            if (n.x0()) {
                setToastView(a(-1));
            }
        }

        private void setBg(TextView textView) {
            if (this.b.f != -1) {
                this.c.setBackgroundResource(this.b.f);
                textView.setBackgroundColor(0);
                return;
            }
            if (this.b.e != -16777217) {
                Drawable background = this.c.getBackground();
                Drawable background2 = textView.getBackground();
                if (background != null && background2 != null) {
                    background.mutate().setColorFilter(new PorterDuffColorFilter(this.b.e, PorterDuff.Mode.SRC_IN));
                    textView.setBackgroundColor(0);
                } else if (background != null) {
                    background.mutate().setColorFilter(new PorterDuffColorFilter(this.b.e, PorterDuff.Mode.SRC_IN));
                } else if (background2 != null) {
                    background2.mutate().setColorFilter(new PorterDuffColorFilter(this.b.e, PorterDuff.Mode.SRC_IN));
                } else {
                    this.c.setBackgroundColor(this.b.e);
                }
            }
        }

        public View a(int i) {
            Bitmap bitmapD1 = n.d1(this.c);
            ImageView imageView = new ImageView(l.getApp());
            imageView.setTag(ToastUtils.l + i);
            imageView.setImageBitmap(bitmapD1);
            return imageView;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.e
        @em1
        public void cancel() {
            Toast toast = this.a;
            if (toast != null) {
                toast.cancel();
            }
            this.a = null;
            this.c = null;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.e
        public void setToastView(View view) {
            this.c = view;
            this.a.setView(view);
        }

        @Override // com.blankj.utilcode.util.ToastUtils.e
        public void setToastView(CharSequence charSequence) {
            View viewTryApplyUtilsToastView = this.b.tryApplyUtilsToastView(charSequence);
            if (viewTryApplyUtilsToastView != null) {
                setToastView(viewTryApplyUtilsToastView);
                processRtlIfNeed();
                return;
            }
            View view = this.a.getView();
            this.c = view;
            if (view == null || view.findViewById(android.R.id.message) == null) {
                setToastView(n.G0(R.layout.utils_toast_view));
            }
            TextView textView = (TextView) this.c.findViewById(android.R.id.message);
            textView.setText(charSequence);
            if (this.b.g != -16777217) {
                textView.setTextColor(this.b.g);
            }
            if (this.b.h != -1) {
                textView.setTextSize(this.b.h);
            }
            setBg(textView);
            processRtlIfNeed();
        }
    }

    public static void showLong(@tkf int i) {
        show(n.e0(i), 1, p);
    }

    public static void showShort(@tkf int i) {
        show(n.e0(i), 0, p);
    }

    @kya
    public final ToastUtils setBottomIcon(@l1b Drawable drawable) {
        this.j[3] = drawable;
        return this;
    }

    @kya
    public final ToastUtils setLeftIcon(@l1b Drawable drawable) {
        this.j[0] = drawable;
        return this;
    }

    @kya
    public final ToastUtils setRightIcon(@l1b Drawable drawable) {
        this.j[2] = drawable;
        return this;
    }

    @kya
    public final ToastUtils setTopIcon(@l1b Drawable drawable) {
        this.j[1] = drawable;
        return this;
    }

    public final void show(@tkf int i) {
        show(n.e0(i), getDuration(), this);
    }

    public static void showLong(@tkf int i, Object... objArr) {
        show(n.f0(i, objArr), 1, p);
    }

    public static void showShort(@tkf int i, Object... objArr) {
        show(n.f0(i, objArr), 0, p);
    }

    public final void show(@tkf int i, Object... objArr) {
        show(n.f0(i, objArr), getDuration(), this);
    }

    public static final class h extends c {
        public WindowManager d;
        public WindowManager.LayoutParams e;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                h.this.cancel();
            }
        }

        public h(ToastUtils toastUtils, int i) {
            super(toastUtils);
            this.e = new WindowManager.LayoutParams();
            this.d = (WindowManager) l.getApp().getSystemService("window");
            this.e.type = i;
        }

        @Override // com.blankj.utilcode.util.ToastUtils.c, com.blankj.utilcode.util.ToastUtils.e
        public void cancel() {
            try {
                WindowManager windowManager = this.d;
                if (windowManager != null) {
                    windowManager.removeViewImmediate(this.c);
                    this.d = null;
                }
            } catch (Exception unused) {
            }
            super.cancel();
        }

        @Override // com.blankj.utilcode.util.ToastUtils.e
        public void show(int i) {
            if (this.a == null) {
                return;
            }
            WindowManager.LayoutParams layoutParams = this.e;
            layoutParams.height = -2;
            layoutParams.width = -2;
            layoutParams.format = -3;
            layoutParams.windowAnimations = android.R.style.Animation.Toast;
            layoutParams.setTitle("ToastWithoutNotification");
            WindowManager.LayoutParams layoutParams2 = this.e;
            layoutParams2.flags = 152;
            layoutParams2.packageName = l.getApp().getPackageName();
            this.e.gravity = this.a.getGravity();
            WindowManager.LayoutParams layoutParams3 = this.e;
            int i2 = layoutParams3.gravity;
            if ((i2 & 7) == 7) {
                layoutParams3.horizontalWeight = 1.0f;
            }
            if ((i2 & 112) == 112) {
                layoutParams3.verticalWeight = 1.0f;
            }
            layoutParams3.x = this.a.getXOffset();
            this.e.y = this.a.getYOffset();
            this.e.horizontalMargin = this.a.getHorizontalMargin();
            this.e.verticalMargin = this.a.getVerticalMargin();
            try {
                WindowManager windowManager = this.d;
                if (windowManager != null) {
                    windowManager.addView(this.c, this.e);
                }
            } catch (Exception unused) {
            }
            n.T0(new a(), i == 0 ? 2000L : 3500L);
        }

        public h(ToastUtils toastUtils, WindowManager windowManager, int i) {
            super(toastUtils);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
            this.e = layoutParams;
            this.d = windowManager;
            layoutParams.type = i;
        }
    }

    public static void showLong(@l1b String str, Object... objArr) {
        show(n.E(str, objArr), 1, p);
    }

    public static void showShort(@l1b String str, Object... objArr) {
        show(n.E(str, objArr), 0, p);
    }

    public final void show(@l1b String str, Object... objArr) {
        show(n.E(str, objArr), getDuration(), this);
    }

    public final void show(@kya View view) {
        if (view != null) {
            show(view, getDuration(), this);
            return;
        }
        throw new NullPointerException("Argument 'view' of type View (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    private static void show(@l1b CharSequence charSequence, int i, ToastUtils toastUtils) {
        show(null, getToastFriendlyText(charSequence), i, toastUtils);
    }

    private static void show(@kya View view, int i, ToastUtils toastUtils) {
        if (view != null) {
            show(view, null, i, toastUtils);
            return;
        }
        throw new NullPointerException("Argument 'view' of type View (#0 out of 3, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    private static void show(@l1b View view, @l1b CharSequence charSequence, int i, @kya ToastUtils toastUtils) {
        if (toastUtils != null) {
            n.S0(toastUtils.new b(view, charSequence, i));
            return;
        }
        throw new NullPointerException("Argument 'utils' of type ToastUtils (#3 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }
}
