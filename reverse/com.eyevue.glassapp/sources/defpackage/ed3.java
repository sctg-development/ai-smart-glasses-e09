package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.support.customtabs.ICustomTabsService;

/* JADX INFO: loaded from: classes.dex */
public abstract class ed3 implements ServiceConnection {

    @l1b
    public Context a;

    public class a extends bd3 {
        public a(ICustomTabsService iCustomTabsService, ComponentName componentName, Context context) {
            super(iCustomTabsService, componentName, context);
        }
    }

    @fpd({fpd.a.LIBRARY})
    @l1b
    public Context a() {
        return this.a;
    }

    @fpd({fpd.a.LIBRARY})
    public void b(@kya Context context) {
        this.a = context;
    }

    public abstract void onCustomTabsServiceConnected(@kya ComponentName componentName, @kya bd3 bd3Var);

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@kya ComponentName componentName, @kya IBinder iBinder) {
        if (this.a == null) {
            throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
        }
        onCustomTabsServiceConnected(componentName, new a(ICustomTabsService.Stub.asInterface(iBinder), componentName, this.a));
    }
}
