package androidx.mediarouter.app;

import android.R;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.mediarouter.media.f;
import androidx.mediarouter.media.g;
import defpackage.b7a;
import defpackage.i8a;
import defpackage.kya;
import defpackage.mi4;
import defpackage.rsb;
import defpackage.veg;
import defpackage.vfh;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class MediaRouteButton extends View {
    public static final String h1 = "MediaRouteButton";
    public static final String i1 = "android.support.v7.mediarouter:MediaRouteChooserDialogFragment";
    public static final String j1 = "android.support.v7.mediarouter:MediaRouteControllerDialogFragment";
    public static a k1 = null;
    public static final int m1 = 0;
    public static final int n1 = 1;
    public static final int o1 = 2;
    public Drawable C;
    public int F;
    public int H;
    public ColorStateList L;
    public int M;
    public int N;
    public boolean Q;
    public final g a;
    public final b b;
    public f c;
    public b7a d;
    public boolean e;
    public int f;
    public boolean g1;
    public c m;
    public static final SparseArray<Drawable.ConstantState> l1 = new SparseArray<>(2);
    public static final int[] p1 = {16842912};
    public static final int[] q1 = {R.attr.state_checkable};

    public static final class a extends BroadcastReceiver {
        public final Context a;
        public boolean b = true;
        public List<MediaRouteButton> c = new ArrayList();

        public a(Context context) {
            this.a = context;
        }

        public boolean isConnected() {
            return this.b;
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean z;
            if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction()) || this.b == (z = !intent.getBooleanExtra("noConnectivity", false))) {
                return;
            }
            this.b = z;
            Iterator<MediaRouteButton> it = this.c.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }

        public void registerReceiver(MediaRouteButton mediaRouteButton) {
            if (this.c.size() == 0) {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                this.a.registerReceiver(this, intentFilter);
            }
            this.c.add(mediaRouteButton);
        }

        public void unregisterReceiver(MediaRouteButton mediaRouteButton) {
            this.c.remove(mediaRouteButton);
            if (this.c.size() == 0) {
                this.a.unregisterReceiver(this);
            }
        }
    }

    public final class b extends g.b {
        public b() {
        }

        @Override // androidx.mediarouter.media.g.b
        public void onProviderAdded(g gVar, g.h hVar) {
            MediaRouteButton.this.a();
        }

        @Override // androidx.mediarouter.media.g.b
        public void onProviderChanged(g gVar, g.h hVar) {
            MediaRouteButton.this.a();
        }

        @Override // androidx.mediarouter.media.g.b
        public void onProviderRemoved(g gVar, g.h hVar) {
            MediaRouteButton.this.a();
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteAdded(g gVar, g.i iVar) {
            MediaRouteButton.this.a();
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteChanged(g gVar, g.i iVar) {
            MediaRouteButton.this.a();
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteRemoved(g gVar, g.i iVar) {
            MediaRouteButton.this.a();
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteSelected(g gVar, g.i iVar) {
            MediaRouteButton.this.a();
        }

        @Override // androidx.mediarouter.media.g.b
        public void onRouteUnselected(g gVar, g.i iVar) {
            MediaRouteButton.this.a();
        }
    }

    public final class c extends AsyncTask<Void, Void, Drawable> {
        public final int a;
        public final Context b;

        public c(int i, Context context) {
            this.a = i;
            this.b = context;
        }

        private void cacheAndReset(Drawable drawable) {
            if (drawable != null) {
                MediaRouteButton.l1.put(this.a, drawable.getConstantState());
            }
            MediaRouteButton.this.m = null;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Drawable doInBackground(Void... voidArr) {
            if (MediaRouteButton.l1.get(this.a) == null) {
                return this.b.getResources().getDrawable(this.a);
            }
            return null;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onCancelled(Drawable drawable) {
            cacheAndReset(drawable);
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Drawable drawable) {
            if (drawable != null) {
                cacheAndReset(drawable);
            } else {
                Drawable.ConstantState constantState = MediaRouteButton.l1.get(this.a);
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                MediaRouteButton.this.m = null;
            }
            MediaRouteButton.this.setRemoteIndicatorDrawableInternal(drawable);
        }
    }

    public MediaRouteButton(Context context) {
        this(context, null);
    }

    private Activity getActivity() {
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    private FragmentManager getFragmentManager() {
        Activity activity = getActivity();
        if (activity instanceof FragmentActivity) {
            return ((FragmentActivity) activity).getSupportFragmentManager();
        }
        return null;
    }

    private void loadRemoteIndicatorIfNeeded() {
        if (this.F > 0) {
            c cVar = this.m;
            if (cVar != null) {
                cVar.cancel(false);
            }
            c cVar2 = new c(this.F, getContext());
            this.m = cVar2;
            this.F = 0;
            cVar2.executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
        }
    }

    private boolean showDialogForType(int i) {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager == null) {
            throw new IllegalStateException("The activity must be a subclass of FragmentActivity");
        }
        g.i selectedRoute = this.a.getSelectedRoute();
        if (selectedRoute.isDefaultOrBluetooth() || !selectedRoute.matchesSelector(this.c)) {
            if (fragmentManager.findFragmentByTag(i1) != null) {
                Log.w(h1, "showDialog(): Route chooser dialog already showing!");
                return false;
            }
            MediaRouteChooserDialogFragment mediaRouteChooserDialogFragmentOnCreateChooserDialogFragment = this.d.onCreateChooserDialogFragment();
            mediaRouteChooserDialogFragmentOnCreateChooserDialogFragment.setRouteSelector(this.c);
            if (i == 2) {
                mediaRouteChooserDialogFragmentOnCreateChooserDialogFragment.a(true);
            }
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(mediaRouteChooserDialogFragmentOnCreateChooserDialogFragment, i1);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            if (fragmentManager.findFragmentByTag(j1) != null) {
                Log.w(h1, "showDialog(): Route controller dialog already showing!");
                return false;
            }
            MediaRouteControllerDialogFragment mediaRouteControllerDialogFragmentOnCreateControllerDialogFragment = this.d.onCreateControllerDialogFragment();
            mediaRouteControllerDialogFragmentOnCreateControllerDialogFragment.setRouteSelector(this.c);
            if (i == 2) {
                mediaRouteControllerDialogFragmentOnCreateControllerDialogFragment.a(true);
            }
            FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction2.add(mediaRouteControllerDialogFragmentOnCreateControllerDialogFragment, j1);
            fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
        }
        return true;
    }

    private boolean showOutputSwitcher() {
        ApplicationInfo applicationInfo;
        Context context = getContext();
        Intent intentPutExtra = new Intent().setAction("com.android.settings.panel.action.MEDIA_OUTPUT").putExtra("com.android.settings.panel.extra.PACKAGE_NAME", context.getPackageName()).putExtra(rsb.c, this.a.getMediaSessionToken());
        Iterator<ResolveInfo> it = context.getPackageManager().queryIntentActivities(intentPutExtra, 0).iterator();
        while (it.hasNext()) {
            ActivityInfo activityInfo = it.next().activityInfo;
            if (activityInfo != null && (applicationInfo = activityInfo.applicationInfo) != null && (applicationInfo.flags & 129) != 0) {
                context.startActivity(intentPutExtra);
                return true;
            }
        }
        return false;
    }

    private void updateContentDescription() {
        int i;
        int i2 = this.H;
        if (i2 != 1) {
            i = i2 != 2 ? androidx.mediarouter.R.string.mr_cast_button_disconnected : androidx.mediarouter.R.string.mr_cast_button_connected;
        } else {
            i = androidx.mediarouter.R.string.mr_cast_button_connecting;
        }
        String string = getContext().getString(i);
        setContentDescription(string);
        if (!this.g1 || TextUtils.isEmpty(string)) {
            string = null;
        }
        veg.setTooltipText(this, string);
    }

    public void a() {
        boolean z;
        g.i selectedRoute = this.a.getSelectedRoute();
        int connectionState = (selectedRoute.isDefaultOrBluetooth() || !selectedRoute.matchesSelector(this.c)) ? 0 : selectedRoute.getConnectionState();
        if (this.H != connectionState) {
            this.H = connectionState;
            z = true;
        } else {
            z = false;
        }
        if (z) {
            updateContentDescription();
            refreshDrawableState();
        }
        if (connectionState == 1) {
            loadRemoteIndicatorIfNeeded();
        }
        if (this.e) {
            setEnabled(this.Q || this.a.isRouteAvailable(this.c, 1));
        }
        Drawable drawable = this.C;
        if (drawable == null || !(drawable.getCurrent() instanceof AnimationDrawable)) {
            return;
        }
        AnimationDrawable animationDrawable = (AnimationDrawable) this.C.getCurrent();
        if (this.e) {
            if ((z || connectionState == 1) && !animationDrawable.isRunning()) {
                animationDrawable.start();
                return;
            }
            return;
        }
        if (connectionState == 2) {
            if (animationDrawable.isRunning()) {
                animationDrawable.stop();
            }
            animationDrawable.selectDrawable(animationDrawable.getNumberOfFrames() - 1);
        }
    }

    public void b() {
        super.setVisibility((this.f != 0 || this.Q || k1.isConnected()) ? this.f : 4);
        Drawable drawable = this.C;
        if (drawable != null) {
            drawable.setVisible(getVisibility() == 0, false);
        }
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        if (this.C != null) {
            this.C.setState(getDrawableState());
            invalidate();
        }
    }

    @Deprecated
    public void enableDynamicGroup() {
        i8a routerParams = this.a.getRouterParams();
        i8a.a aVar = routerParams == null ? new i8a.a() : new i8a.a(routerParams);
        aVar.setDialogType(2);
        this.a.setRouterParams(aVar.build());
    }

    @kya
    public b7a getDialogFactory() {
        return this.d;
    }

    @kya
    public f getRouteSelector() {
        return this.c;
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.C;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode()) {
            return;
        }
        this.e = true;
        if (!this.c.isEmpty()) {
            this.a.addCallback(this.c, this.b);
        }
        a();
        k1.registerReceiver(this);
    }

    @Override // android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        int i2 = this.H;
        if (i2 == 1) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, q1);
        } else if (i2 == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, p1);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        if (!isInEditMode()) {
            this.e = false;
            if (!this.c.isEmpty()) {
                this.a.removeCallback(this.b);
            }
            k1.unregisterReceiver(this);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.C != null) {
            int paddingLeft = getPaddingLeft();
            int width = getWidth() - getPaddingRight();
            int paddingTop = getPaddingTop();
            int height = getHeight() - getPaddingBottom();
            int intrinsicWidth = this.C.getIntrinsicWidth();
            int intrinsicHeight = this.C.getIntrinsicHeight();
            int i = paddingLeft + (((width - paddingLeft) - intrinsicWidth) / 2);
            int i2 = paddingTop + (((height - paddingTop) - intrinsicHeight) / 2);
            this.C.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.C.draw(canvas);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int i3 = this.M;
        Drawable drawable = this.C;
        int iMax = Math.max(i3, drawable != null ? drawable.getIntrinsicWidth() + getPaddingLeft() + getPaddingRight() : 0);
        int i4 = this.N;
        Drawable drawable2 = this.C;
        int iMax2 = Math.max(i4, drawable2 != null ? drawable2.getIntrinsicHeight() + getPaddingTop() + getPaddingBottom() : 0);
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(size, iMax);
        } else if (mode != 1073741824) {
            size = iMax;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(size2, iMax2);
        } else if (mode2 != 1073741824) {
            size2 = iMax2;
        }
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public boolean performClick() {
        boolean zPerformClick = super.performClick();
        if (!zPerformClick) {
            playSoundEffect(0);
        }
        loadRemoteIndicatorIfNeeded();
        return showDialog() || zPerformClick;
    }

    public void setAlwaysVisible(boolean z) {
        if (z != this.Q) {
            this.Q = z;
            b();
            a();
        }
    }

    public void setCheatSheetEnabled(boolean z) {
        if (z != this.g1) {
            this.g1 = z;
            updateContentDescription();
        }
    }

    public void setDialogFactory(@kya b7a b7aVar) {
        if (b7aVar == null) {
            throw new IllegalArgumentException("factory must not be null");
        }
        this.d = b7aVar;
    }

    public void setRemoteIndicatorDrawable(Drawable drawable) {
        this.F = 0;
        setRemoteIndicatorDrawableInternal(drawable);
    }

    public void setRemoteIndicatorDrawableInternal(Drawable drawable) {
        Drawable drawable2;
        c cVar = this.m;
        if (cVar != null) {
            cVar.cancel(false);
        }
        Drawable drawable3 = this.C;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.C);
        }
        if (drawable != null) {
            if (this.L != null) {
                drawable = mi4.wrap(drawable.mutate());
                mi4.setTintList(drawable, this.L);
            }
            drawable.setCallback(this);
            drawable.setState(getDrawableState());
            drawable.setVisible(getVisibility() == 0, false);
        }
        this.C = drawable;
        refreshDrawableState();
        if (this.e && (drawable2 = this.C) != null && (drawable2.getCurrent() instanceof AnimationDrawable)) {
            AnimationDrawable animationDrawable = (AnimationDrawable) this.C.getCurrent();
            int i = this.H;
            if (i == 1) {
                if (animationDrawable.isRunning()) {
                    return;
                }
                animationDrawable.start();
            } else if (i == 2) {
                if (animationDrawable.isRunning()) {
                    animationDrawable.stop();
                }
                animationDrawable.selectDrawable(animationDrawable.getNumberOfFrames() - 1);
            }
        }
    }

    public void setRouteSelector(f fVar) {
        if (fVar == null) {
            throw new IllegalArgumentException("selector must not be null");
        }
        if (this.c.equals(fVar)) {
            return;
        }
        if (this.e) {
            if (!this.c.isEmpty()) {
                this.a.removeCallback(this.b);
            }
            if (!fVar.isEmpty()) {
                this.a.addCallback(fVar, this.b);
            }
        }
        this.c = fVar;
        a();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        this.f = i;
        b();
    }

    public boolean showDialog() {
        if (!this.e) {
            return false;
        }
        i8a routerParams = this.a.getRouterParams();
        if (routerParams == null) {
            return showDialogForType(1);
        }
        if (routerParams.isOutputSwitcherEnabled() && g.isMediaTransferEnabled() && showOutputSwitcher()) {
            return true;
        }
        return showDialogForType(routerParams.getDialogType());
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.C;
    }

    public MediaRouteButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.mediarouter.R.attr.mediaRouteButtonStyle);
    }

    public MediaRouteButton(Context context, AttributeSet attributeSet, int i) {
        Drawable.ConstantState constantState;
        super(androidx.mediarouter.app.c.a(context), attributeSet, i);
        this.c = f.d;
        this.d = b7a.getDefault();
        this.f = 0;
        Context context2 = getContext();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, androidx.mediarouter.R.styleable.MediaRouteButton, i, 0);
        vfh.saveAttributeDataForStyleable(this, context2, androidx.mediarouter.R.styleable.MediaRouteButton, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        if (isInEditMode()) {
            this.a = null;
            this.b = null;
            this.C = getResources().getDrawable(typedArrayObtainStyledAttributes.getResourceId(androidx.mediarouter.R.styleable.MediaRouteButton_externalRouteEnabledDrawableStatic, 0));
            return;
        }
        this.a = g.getInstance(context2);
        this.b = new b();
        if (k1 == null) {
            k1 = new a(context2.getApplicationContext());
        }
        this.L = typedArrayObtainStyledAttributes.getColorStateList(androidx.mediarouter.R.styleable.MediaRouteButton_mediaRouteButtonTint);
        this.M = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.mediarouter.R.styleable.MediaRouteButton_android_minWidth, 0);
        this.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(androidx.mediarouter.R.styleable.MediaRouteButton_android_minHeight, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(androidx.mediarouter.R.styleable.MediaRouteButton_externalRouteEnabledDrawableStatic, 0);
        this.F = typedArrayObtainStyledAttributes.getResourceId(androidx.mediarouter.R.styleable.MediaRouteButton_externalRouteEnabledDrawable, 0);
        typedArrayObtainStyledAttributes.recycle();
        int i2 = this.F;
        if (i2 != 0 && (constantState = l1.get(i2)) != null) {
            setRemoteIndicatorDrawable(constantState.newDrawable());
        }
        if (this.C == null) {
            if (resourceId != 0) {
                Drawable.ConstantState constantState2 = l1.get(resourceId);
                if (constantState2 != null) {
                    setRemoteIndicatorDrawableInternal(constantState2.newDrawable());
                } else {
                    c cVar = new c(resourceId, getContext());
                    this.m = cVar;
                    cVar.executeOnExecutor(AsyncTask.SERIAL_EXECUTOR, new Void[0]);
                }
            } else {
                loadRemoteIndicatorIfNeeded();
            }
        }
        updateContentDescription();
        setClickable(true);
    }
}
