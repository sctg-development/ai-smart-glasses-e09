package androidx.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.result.IntentSenderRequest;
import androidx.core.app.ActivityCompat;
import androidx.core.app.ActivityOptionsCompat;
import androidx.core.app.MultiWindowModeChangedInfo;
import androidx.core.app.OnMultiWindowModeChangedProvider;
import androidx.core.app.OnNewIntentProvider;
import androidx.core.app.OnPictureInPictureModeChangedProvider;
import androidx.core.app.PictureInPictureModeChangedInfo;
import androidx.lifecycle.a0;
import androidx.lifecycle.b0;
import androidx.lifecycle.f0;
import androidx.lifecycle.n;
import androidx.lifecycle.p;
import androidx.lifecycle.w;
import defpackage.aob;
import defpackage.bba;
import defpackage.be9;
import defpackage.blb;
import defpackage.coa;
import defpackage.cx2;
import defpackage.dlb;
import defpackage.dm6;
import defpackage.dx2;
import defpackage.e63;
import defpackage.em1;
import defpackage.gc;
import defpackage.gjh;
import defpackage.hc;
import defpackage.iba;
import defpackage.ijh;
import defpackage.js8;
import defpackage.k3e;
import defpackage.kya;
import defpackage.l1b;
import defpackage.l3e;
import defpackage.la4;
import defpackage.m3e;
import defpackage.mc;
import defpackage.nc;
import defpackage.nrf;
import defpackage.rc;
import defpackage.skb;
import defpackage.smd;
import defpackage.thh;
import defpackage.u1h;
import defpackage.uc;
import defpackage.uhh;
import defpackage.uu2;
import defpackage.vkb;
import defpackage.wl6;
import defpackage.xc;
import defpackage.yaa;
import defpackage.yl6;
import defpackage.yw2;
import defpackage.zfg;
import defpackage.zj8;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class ComponentActivity extends androidx.core.app.ComponentActivity implements cx2, js8, uhh, androidx.lifecycle.h, m3e, vkb, xc, hc, blb, aob, OnNewIntentProvider, OnMultiWindowModeChangedProvider, OnPictureInPictureModeChangedProvider, yaa, yl6 {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private final uc mActivityResultRegistry;

    @zj8
    private int mContentLayoutId;
    final dx2 mContextAwareHelper;
    private f0.c mDefaultFactory;
    private boolean mDispatchingOnMultiWindowModeChanged;
    private boolean mDispatchingOnPictureInPictureModeChanged;

    @kya
    final wl6 mFullyDrawnReporter;
    private final p mLifecycleRegistry;
    private final bba mMenuHostHelper;
    private final AtomicInteger mNextLocalRequestCode;
    private skb mOnBackPressedDispatcher;
    private final CopyOnWriteArrayList<uu2<Configuration>> mOnConfigurationChangedListeners;
    private final CopyOnWriteArrayList<uu2<MultiWindowModeChangedInfo>> mOnMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<uu2<Intent>> mOnNewIntentListeners;
    private final CopyOnWriteArrayList<uu2<PictureInPictureModeChangedInfo>> mOnPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<uu2<Integer>> mOnTrimMemoryListeners;
    final j mReportFullyDrawnExecutor;
    final l3e mSavedStateRegistryController;
    private thh mViewModelStore;

    public class a extends uc {

        /* JADX INFO: renamed from: androidx.activity.ComponentActivity$a$a, reason: collision with other inner class name */
        public class RunnableC0014a implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ mc.a b;

            public RunnableC0014a(int i, mc.a aVar) {
                this.a = i;
                this.b = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.dispatchResult(this.a, this.b.getValue());
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ IntentSender.SendIntentException b;

            public b(int i, IntentSender.SendIntentException sendIntentException) {
                this.a = i;
                this.b = sendIntentException;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.dispatchResult(this.a, 0, new Intent().setAction(nc.n.b).putExtra(nc.n.d, this.b));
            }
        }

        public a() {
        }

        @Override // defpackage.uc
        public <I, O> void onLaunch(int i, @kya mc<I, O> mcVar, I i2, @l1b ActivityOptionsCompat activityOptionsCompat) {
            Bundle bundle;
            ComponentActivity componentActivity = ComponentActivity.this;
            mc.a<O> synchronousResult = mcVar.getSynchronousResult(componentActivity, i2);
            if (synchronousResult != null) {
                new Handler(Looper.getMainLooper()).post(new RunnableC0014a(i, synchronousResult));
                return;
            }
            Intent intentCreateIntent = mcVar.createIntent(componentActivity, i2);
            if (intentCreateIntent.getExtras() != null && intentCreateIntent.getExtras().getClassLoader() == null) {
                intentCreateIntent.setExtrasClassLoader(componentActivity.getClassLoader());
            }
            if (intentCreateIntent.hasExtra(nc.m.b)) {
                Bundle bundleExtra = intentCreateIntent.getBundleExtra(nc.m.b);
                intentCreateIntent.removeExtra(nc.m.b);
                bundle = bundleExtra;
            } else {
                bundle = activityOptionsCompat != null ? activityOptionsCompat.toBundle() : null;
            }
            if (nc.k.b.equals(intentCreateIntent.getAction())) {
                String[] stringArrayExtra = intentCreateIntent.getStringArrayExtra(nc.k.c);
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                ActivityCompat.requestPermissions(componentActivity, stringArrayExtra, i);
                return;
            }
            if (!nc.n.b.equals(intentCreateIntent.getAction())) {
                ActivityCompat.startActivityForResult(componentActivity, intentCreateIntent, i, bundle);
                return;
            }
            IntentSenderRequest intentSenderRequest = (IntentSenderRequest) intentCreateIntent.getParcelableExtra(nc.n.c);
            try {
                ActivityCompat.startIntentSenderForResult(componentActivity, intentSenderRequest.getIntentSender(), i, intentSenderRequest.getFillInIntent(), intentSenderRequest.getFlagsMask(), intentSenderRequest.getFlagsValues(), 0, bundle);
            } catch (IntentSender.SendIntentException e) {
                new Handler(Looper.getMainLooper()).post(new b(i, e));
            }
        }
    }

    public class b implements n {
        public b() {
        }

        @Override // androidx.lifecycle.n
        public void onStateChanged(@kya js8 js8Var, @kya androidx.lifecycle.j.a aVar) {
            if (aVar == androidx.lifecycle.j.a.ON_STOP) {
                Window window = ComponentActivity.this.getWindow();
                View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                if (viewPeekDecorView != null) {
                    g.a(viewPeekDecorView);
                }
            }
        }
    }

    public class c implements n {
        public c() {
        }

        @Override // androidx.lifecycle.n
        public void onStateChanged(@kya js8 js8Var, @kya androidx.lifecycle.j.a aVar) {
            if (aVar == androidx.lifecycle.j.a.ON_DESTROY) {
                ComponentActivity.this.mContextAwareHelper.clearAvailableContext();
                if (!ComponentActivity.this.isChangingConfigurations()) {
                    ComponentActivity.this.getViewModelStore().clear();
                }
                ComponentActivity.this.mReportFullyDrawnExecutor.activityDestroyed();
            }
        }
    }

    public class d implements n {
        public d() {
        }

        @Override // androidx.lifecycle.n
        public void onStateChanged(@kya js8 js8Var, @kya androidx.lifecycle.j.a aVar) {
            ComponentActivity.this.ensureViewModelStore();
            ComponentActivity.this.getLifecycle().removeObserver(this);
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ComponentActivity.super.onBackPressed();
            } catch (IllegalStateException e) {
                if (!TextUtils.equals(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e;
                }
            } catch (NullPointerException e2) {
                if (!TextUtils.equals(e2.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                    throw e2;
                }
            }
        }
    }

    public class f implements n {
        public f() {
        }

        @Override // androidx.lifecycle.n
        public void onStateChanged(@kya js8 js8Var, @kya androidx.lifecycle.j.a aVar) {
            if (aVar != androidx.lifecycle.j.a.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                return;
            }
            ComponentActivity.this.mOnBackPressedDispatcher.setOnBackInvokedDispatcher(h.a((ComponentActivity) js8Var));
        }
    }

    @smd(19)
    public static class g {
        private g() {
        }

        public static void a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    @smd(33)
    public static class h {
        private h() {
        }

        @la4
        public static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }
    }

    public static final class i {
        public Object a;
        public thh b;
    }

    public interface j extends Executor {
        void activityDestroyed();

        void viewCreated(@kya View view);
    }

    @smd(16)
    public class k implements j, ViewTreeObserver.OnDrawListener, Runnable {
        public Runnable b;
        public final long a = SystemClock.uptimeMillis() + 10000;
        public boolean c = false;

        public k() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$execute$0() {
            Runnable runnable = this.b;
            if (runnable != null) {
                runnable.run();
                this.b = null;
            }
        }

        @Override // androidx.activity.ComponentActivity.j
        public void activityDestroyed() {
            ComponentActivity.this.getWindow().getDecorView().removeCallbacks(this);
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.b = runnable;
            View decorView = ComponentActivity.this.getWindow().getDecorView();
            if (!this.c) {
                decorView.postOnAnimation(new Runnable() { // from class: uj2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$execute$0();
                    }
                });
            } else if (Looper.myLooper() == Looper.getMainLooper()) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Runnable runnable = this.b;
            if (runnable == null) {
                if (SystemClock.uptimeMillis() > this.a) {
                    this.c = false;
                    ComponentActivity.this.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            runnable.run();
            this.b = null;
            if (ComponentActivity.this.mFullyDrawnReporter.isFullyDrawnReported()) {
                this.c = false;
                ComponentActivity.this.getWindow().getDecorView().post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // androidx.activity.ComponentActivity.j
        public void viewCreated(@kya View view) {
            if (this.c) {
                return;
            }
            this.c = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }
    }

    public static class l implements j {
        public final Handler a = createHandler();

        @kya
        private Handler createHandler() {
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = Looper.getMainLooper();
            }
            return new Handler(looperMyLooper);
        }

        @Override // androidx.activity.ComponentActivity.j
        public void activityDestroyed() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.a.postAtFrontOfQueue(runnable);
        }

        @Override // androidx.activity.ComponentActivity.j
        public void viewCreated(@kya View view) {
        }
    }

    public ComponentActivity() {
        this.mContextAwareHelper = new dx2();
        this.mMenuHostHelper = new bba(new Runnable() { // from class: qj2
            @Override // java.lang.Runnable
            public final void run() {
                this.a.invalidateMenu();
            }
        });
        this.mLifecycleRegistry = new p(this);
        l3e l3eVarCreate = l3e.create(this);
        this.mSavedStateRegistryController = l3eVarCreate;
        this.mOnBackPressedDispatcher = null;
        j jVarCreateFullyDrawnExecutor = createFullyDrawnExecutor();
        this.mReportFullyDrawnExecutor = jVarCreateFullyDrawnExecutor;
        this.mFullyDrawnReporter = new wl6(jVarCreateFullyDrawnExecutor, new dm6() { // from class: rj2
            @Override // defpackage.dm6
            public final Object invoke() {
                return this.a.lambda$new$0();
            }
        });
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mActivityResultRegistry = new a();
        this.mOnConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.mOnTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.mOnNewIntentListeners = new CopyOnWriteArrayList<>();
        this.mOnMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.mOnPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.mDispatchingOnMultiWindowModeChanged = false;
        this.mDispatchingOnPictureInPictureModeChanged = false;
        if (getLifecycle() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        getLifecycle().addObserver(new b());
        getLifecycle().addObserver(new c());
        getLifecycle().addObserver(new d());
        l3eVarCreate.performAttach();
        a0.enableSavedStateHandles(this);
        getSavedStateRegistry().registerSavedStateProvider(ACTIVITY_RESULT_TAG, new k3e.c() { // from class: sj2
            @Override // k3e.c
            public final Bundle saveState() {
                return this.a.lambda$new$1();
            }
        });
        addOnContextAvailableListener(new dlb() { // from class: tj2
            @Override // defpackage.dlb
            public final void onContextAvailable(Context context) {
                this.a.lambda$new$2(context);
            }
        });
    }

    private j createFullyDrawnExecutor() {
        return new k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ u1h lambda$new$0() {
        reportFullyDrawn();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Bundle lambda$new$1() {
        Bundle bundle = new Bundle();
        this.mActivityResultRegistry.onSaveInstanceState(bundle);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(Context context) {
        Bundle bundleConsumeRestoredStateForKey = getSavedStateRegistry().consumeRestoredStateForKey(ACTIVITY_RESULT_TAG);
        if (bundleConsumeRestoredStateForKey != null) {
            this.mActivityResultRegistry.onRestoreInstanceState(bundleConsumeRestoredStateForKey);
        }
    }

    @Override // android.app.Activity
    public void addContentView(@nrf({"UnknownNullness", "MissingNullability"}) View view, @nrf({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        this.mReportFullyDrawnExecutor.viewCreated(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // defpackage.yaa
    public void addMenuProvider(@kya iba ibaVar) {
        this.mMenuHostHelper.addMenuProvider(ibaVar);
    }

    @Override // defpackage.blb
    public final void addOnConfigurationChangedListener(@kya uu2<Configuration> uu2Var) {
        this.mOnConfigurationChangedListeners.add(uu2Var);
    }

    @Override // defpackage.cx2
    public final void addOnContextAvailableListener(@kya dlb dlbVar) {
        this.mContextAwareHelper.addOnContextAvailableListener(dlbVar);
    }

    @Override // androidx.core.app.OnMultiWindowModeChangedProvider
    public final void addOnMultiWindowModeChangedListener(@kya uu2<MultiWindowModeChangedInfo> uu2Var) {
        this.mOnMultiWindowModeChangedListeners.add(uu2Var);
    }

    @Override // androidx.core.app.OnNewIntentProvider
    public final void addOnNewIntentListener(@kya uu2<Intent> uu2Var) {
        this.mOnNewIntentListeners.add(uu2Var);
    }

    @Override // androidx.core.app.OnPictureInPictureModeChangedProvider
    public final void addOnPictureInPictureModeChangedListener(@kya uu2<PictureInPictureModeChangedInfo> uu2Var) {
        this.mOnPictureInPictureModeChangedListeners.add(uu2Var);
    }

    @Override // defpackage.aob
    public final void addOnTrimMemoryListener(@kya uu2<Integer> uu2Var) {
        this.mOnTrimMemoryListeners.add(uu2Var);
    }

    public void ensureViewModelStore() {
        if (this.mViewModelStore == null) {
            i iVar = (i) getLastNonConfigurationInstance();
            if (iVar != null) {
                this.mViewModelStore = iVar.b;
            }
            if (this.mViewModelStore == null) {
                this.mViewModelStore = new thh();
            }
        }
    }

    @Override // defpackage.xc
    @kya
    public final uc getActivityResultRegistry() {
        return this.mActivityResultRegistry;
    }

    @Override // androidx.lifecycle.h
    @em1
    @kya
    public e63 getDefaultViewModelCreationExtras() {
        coa coaVar = new coa();
        if (getApplication() != null) {
            coaVar.set(f0.a.h, getApplication());
        }
        coaVar.set(a0.c, this);
        coaVar.set(a0.d, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            coaVar.set(a0.e, getIntent().getExtras());
        }
        return coaVar;
    }

    @Override // androidx.lifecycle.h
    @kya
    public f0.c getDefaultViewModelProviderFactory() {
        if (this.mDefaultFactory == null) {
            this.mDefaultFactory = new b0(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
        }
        return this.mDefaultFactory;
    }

    @Override // defpackage.yl6
    @kya
    public wl6 getFullyDrawnReporter() {
        return this.mFullyDrawnReporter;
    }

    @l1b
    @Deprecated
    public Object getLastCustomNonConfigurationInstance() {
        i iVar = (i) getLastNonConfigurationInstance();
        if (iVar != null) {
            return iVar.a;
        }
        return null;
    }

    @Override // androidx.core.app.ComponentActivity, defpackage.js8
    @kya
    public androidx.lifecycle.j getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Override // defpackage.vkb
    @kya
    public final skb getOnBackPressedDispatcher() {
        if (this.mOnBackPressedDispatcher == null) {
            this.mOnBackPressedDispatcher = new skb(new e());
            getLifecycle().addObserver(new f());
        }
        return this.mOnBackPressedDispatcher;
    }

    @Override // defpackage.m3e
    @kya
    public final k3e getSavedStateRegistry() {
        return this.mSavedStateRegistryController.getSavedStateRegistry();
    }

    @Override // defpackage.uhh
    @kya
    public thh getViewModelStore() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        ensureViewModelStore();
        return this.mViewModelStore;
    }

    @em1
    public void initializeViewTreeOwners() {
        gjh.set(getWindow().getDecorView(), this);
        ijh.set(getWindow().getDecorView(), this);
        androidx.savedstate.a.set(getWindow().getDecorView(), this);
        androidx.activity.b.set(getWindow().getDecorView(), this);
        androidx.activity.a.set(getWindow().getDecorView(), this);
    }

    @Override // defpackage.yaa
    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    @em1
    @Deprecated
    public void onActivityResult(int i2, int i3, @l1b Intent intent) {
        if (this.mActivityResultRegistry.dispatchResult(i2, i3, intent)) {
            return;
        }
        super.onActivityResult(i2, i3, intent);
    }

    @Override // android.app.Activity
    @be9
    @em1
    @Deprecated
    public void onBackPressed() {
        getOnBackPressedDispatcher().onBackPressed();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    @em1
    public void onConfigurationChanged(@kya Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator<uu2<Configuration>> it = this.mOnConfigurationChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(configuration);
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@l1b Bundle bundle) {
        this.mSavedStateRegistryController.performRestore(bundle);
        this.mContextAwareHelper.dispatchOnContextAvailable(this);
        super.onCreate(bundle);
        w.injectIfNeededIn(this);
        int i2 = this.mContentLayoutId;
        if (i2 != 0) {
            setContentView(i2);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i2, @kya Menu menu) {
        if (i2 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i2, menu);
        this.mMenuHostHelper.onCreateMenu(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i2, @kya MenuItem menuItem) {
        if (super.onMenuItemSelected(i2, menuItem)) {
            return true;
        }
        if (i2 == 0) {
            return this.mMenuHostHelper.onMenuItemSelected(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    @em1
    public void onMultiWindowModeChanged(boolean z) {
        if (this.mDispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<uu2<MultiWindowModeChangedInfo>> it = this.mOnMultiWindowModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new MultiWindowModeChangedInfo(z));
        }
    }

    @Override // android.app.Activity
    @em1
    public void onNewIntent(@nrf({"UnknownNullness", "MissingNullability"}) Intent intent) {
        super.onNewIntent(intent);
        Iterator<uu2<Intent>> it = this.mOnNewIntentListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i2, @kya Menu menu) {
        this.mMenuHostHelper.onMenuClosed(menu);
        super.onPanelClosed(i2, menu);
    }

    @Override // android.app.Activity
    @em1
    public void onPictureInPictureModeChanged(boolean z) {
        if (this.mDispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<uu2<PictureInPictureModeChangedInfo>> it = this.mOnPictureInPictureModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new PictureInPictureModeChangedInfo(z));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i2, @l1b View view, @kya Menu menu) {
        if (i2 != 0) {
            return true;
        }
        super.onPreparePanel(i2, view, menu);
        this.mMenuHostHelper.onPrepareMenu(menu);
        return true;
    }

    @Override // android.app.Activity
    @em1
    @Deprecated
    public void onRequestPermissionsResult(int i2, @kya String[] strArr, @kya int[] iArr) {
        if (this.mActivityResultRegistry.dispatchResult(i2, -1, new Intent().putExtra(nc.k.c, strArr).putExtra(nc.k.d, iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i2, strArr, iArr);
    }

    @l1b
    @Deprecated
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    @l1b
    public final Object onRetainNonConfigurationInstance() {
        i iVar;
        Object objOnRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        thh thhVar = this.mViewModelStore;
        if (thhVar == null && (iVar = (i) getLastNonConfigurationInstance()) != null) {
            thhVar = iVar.b;
        }
        if (thhVar == null && objOnRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        i iVar2 = new i();
        iVar2.a = objOnRetainCustomNonConfigurationInstance;
        iVar2.b = thhVar;
        return iVar2;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    @em1
    public void onSaveInstanceState(@kya Bundle bundle) {
        androidx.lifecycle.j lifecycle = getLifecycle();
        if (lifecycle instanceof p) {
            ((p) lifecycle).setCurrentState(androidx.lifecycle.j.b.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.mSavedStateRegistryController.performSave(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    @em1
    public void onTrimMemory(int i2) {
        super.onTrimMemory(i2);
        Iterator<uu2<Integer>> it = this.mOnTrimMemoryListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i2));
        }
    }

    @Override // defpackage.cx2
    @l1b
    public Context peekAvailableContext() {
        return this.mContextAwareHelper.peekAvailableContext();
    }

    @Override // defpackage.hc
    @kya
    public final <I, O> rc<I> registerForActivityResult(@kya mc<I, O> mcVar, @kya uc ucVar, @kya gc<O> gcVar) {
        return ucVar.register("activity_rq#" + this.mNextLocalRequestCode.getAndIncrement(), this, mcVar, gcVar);
    }

    @Override // defpackage.yaa
    public void removeMenuProvider(@kya iba ibaVar) {
        this.mMenuHostHelper.removeMenuProvider(ibaVar);
    }

    @Override // defpackage.blb
    public final void removeOnConfigurationChangedListener(@kya uu2<Configuration> uu2Var) {
        this.mOnConfigurationChangedListeners.remove(uu2Var);
    }

    @Override // defpackage.cx2
    public final void removeOnContextAvailableListener(@kya dlb dlbVar) {
        this.mContextAwareHelper.removeOnContextAvailableListener(dlbVar);
    }

    @Override // androidx.core.app.OnMultiWindowModeChangedProvider
    public final void removeOnMultiWindowModeChangedListener(@kya uu2<MultiWindowModeChangedInfo> uu2Var) {
        this.mOnMultiWindowModeChangedListeners.remove(uu2Var);
    }

    @Override // androidx.core.app.OnNewIntentProvider
    public final void removeOnNewIntentListener(@kya uu2<Intent> uu2Var) {
        this.mOnNewIntentListeners.remove(uu2Var);
    }

    @Override // androidx.core.app.OnPictureInPictureModeChangedProvider
    public final void removeOnPictureInPictureModeChangedListener(@kya uu2<PictureInPictureModeChangedInfo> uu2Var) {
        this.mOnPictureInPictureModeChangedListeners.remove(uu2Var);
    }

    @Override // defpackage.aob
    public final void removeOnTrimMemoryListener(@kya uu2<Integer> uu2Var) {
        this.mOnTrimMemoryListeners.remove(uu2Var);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (zfg.isEnabled()) {
                zfg.beginSection("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            this.mFullyDrawnReporter.fullyDrawnReported();
        } finally {
            zfg.endSection();
        }
    }

    @Override // android.app.Activity
    public void setContentView(@zj8 int i2) {
        initializeViewTreeOwners();
        this.mReportFullyDrawnExecutor.viewCreated(getWindow().getDecorView());
        super.setContentView(i2);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(@kya Intent intent, int i2) {
        super.startActivityForResult(intent, i2);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(@kya IntentSender intentSender, int i2, @l1b Intent intent, int i3, int i4, int i5) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5);
    }

    @Override // defpackage.yaa
    public void addMenuProvider(@kya iba ibaVar, @kya js8 js8Var) {
        this.mMenuHostHelper.addMenuProvider(ibaVar, js8Var);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(@kya Intent intent, int i2, @l1b Bundle bundle) {
        super.startActivityForResult(intent, i2, bundle);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(@kya IntentSender intentSender, int i2, @l1b Intent intent, int i3, int i4, int i5, @l1b Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i2, intent, i3, i4, i5, bundle);
    }

    @Override // defpackage.yaa
    @nrf({"LambdaLast"})
    public void addMenuProvider(@kya iba ibaVar, @kya js8 js8Var, @kya androidx.lifecycle.j.b bVar) {
        this.mMenuHostHelper.addMenuProvider(ibaVar, js8Var, bVar);
    }

    @Override // android.app.Activity
    @em1
    @smd(api = 26)
    public void onMultiWindowModeChanged(boolean z, @kya Configuration configuration) {
        this.mDispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z, configuration);
            this.mDispatchingOnMultiWindowModeChanged = false;
            Iterator<uu2<MultiWindowModeChangedInfo>> it = this.mOnMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new MultiWindowModeChangedInfo(z, configuration));
            }
        } catch (Throwable th) {
            this.mDispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    @em1
    @smd(api = 26)
    public void onPictureInPictureModeChanged(boolean z, @kya Configuration configuration) {
        this.mDispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z, configuration);
            this.mDispatchingOnPictureInPictureModeChanged = false;
            Iterator<uu2<PictureInPictureModeChangedInfo>> it = this.mOnPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new PictureInPictureModeChangedInfo(z, configuration));
            }
        } catch (Throwable th) {
            this.mDispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    @Override // defpackage.hc
    @kya
    public final <I, O> rc<I> registerForActivityResult(@kya mc<I, O> mcVar, @kya gc<O> gcVar) {
        return registerForActivityResult(mcVar, this.mActivityResultRegistry, gcVar);
    }

    @Override // android.app.Activity
    public void setContentView(@nrf({"UnknownNullness", "MissingNullability"}) View view) {
        initializeViewTreeOwners();
        this.mReportFullyDrawnExecutor.viewCreated(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(@nrf({"UnknownNullness", "MissingNullability"}) View view, @nrf({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        this.mReportFullyDrawnExecutor.viewCreated(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }

    @yw2
    public ComponentActivity(@zj8 int i2) {
        this();
        this.mContentLayoutId = i2;
    }
}
