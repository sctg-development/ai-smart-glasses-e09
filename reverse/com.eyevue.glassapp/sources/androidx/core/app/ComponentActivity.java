package androidx.core.app;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import androidx.lifecycle.j;
import androidx.lifecycle.p;
import androidx.lifecycle.w;
import defpackage.dza;
import defpackage.em1;
import defpackage.fpd;
import defpackage.js8;
import defpackage.k1b;
import defpackage.qz3;
import defpackage.rte;
import defpackage.t08;
import defpackage.td8;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class ComponentActivity extends Activity implements js8, td8.a {

    @dza
    private final rte<Class<? extends ExtraData>, ExtraData> extraDataMap = new rte<>();

    @dza
    private final p lifecycleRegistry = new p(this);

    @qz3(message = "Store the object you want to save directly by using\n      {@link View#setTag(int, Object)} with the window's decor view.")
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public static class ExtraData {
    }

    private static /* synthetic */ void getExtraDataMap$annotations() {
    }

    private static /* synthetic */ void getLifecycleRegistry$annotations() {
    }

    private final boolean shouldSkipDump(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return false;
        }
        String str = strArr[0];
        switch (str.hashCode()) {
            case -645125871:
                return str.equals("--translation") && Build.VERSION.SDK_INT >= 31;
            case 100470631:
                if (!str.equals("--dump-dumpable")) {
                    return false;
                }
                break;
            case 472614934:
                if (!str.equals("--list-dumpables")) {
                    return false;
                }
                break;
            case 1159329357:
                return str.equals("--contentcapture") && Build.VERSION.SDK_INT >= 29;
            case 1455016274:
                return str.equals("--autofill");
            default:
                return false;
        }
        return Build.VERSION.SDK_INT >= 33;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(@dza KeyEvent keyEvent) {
        t08.checkNotNullParameter(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        t08.checkNotNullExpressionValue(decorView, "window.decorView");
        if (td8.dispatchBeforeHierarchy(decorView, keyEvent)) {
            return true;
        }
        return td8.dispatchKeyEvent(this, decorView, this, keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(@dza KeyEvent keyEvent) {
        t08.checkNotNullParameter(keyEvent, "event");
        View decorView = getWindow().getDecorView();
        t08.checkNotNullExpressionValue(decorView, "window.decorView");
        if (td8.dispatchBeforeHierarchy(decorView, keyEvent)) {
            return true;
        }
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    @qz3(message = "Use {@link View#getTag(int)} with the window's decor view.")
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @k1b
    public <T extends ExtraData> T getExtraData(@dza Class<T> cls) {
        t08.checkNotNullParameter(cls, "extraDataClass");
        return (T) this.extraDataMap.get(cls);
    }

    @dza
    public j getLifecycle() {
        return this.lifecycleRegistry;
    }

    @Override // android.app.Activity
    public void onCreate(@k1b Bundle bundle) {
        super.onCreate(bundle);
        w.b.injectIfNeededIn(this);
    }

    @Override // android.app.Activity
    @em1
    public void onSaveInstanceState(@dza Bundle bundle) {
        t08.checkNotNullParameter(bundle, "outState");
        this.lifecycleRegistry.setCurrentState(j.b.CREATED);
        super.onSaveInstanceState(bundle);
    }

    @qz3(message = "Use {@link View#setTag(int, Object)} with the window's decor view.")
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void putExtraData(@dza ExtraData extraData) {
        t08.checkNotNullParameter(extraData, "extraData");
        this.extraDataMap.put((Class<? extends ExtraData>) extraData.getClass(), extraData);
    }

    public final boolean shouldDumpInternalState(@k1b String[] strArr) {
        return !shouldSkipDump(strArr);
    }

    @Override // td8.a
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public boolean superDispatchKeyEvent(@dza KeyEvent keyEvent) {
        t08.checkNotNullParameter(keyEvent, "event");
        return super.dispatchKeyEvent(keyEvent);
    }
}
