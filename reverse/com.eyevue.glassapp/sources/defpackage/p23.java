package defpackage;

import android.os.Bundle;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class p23 implements qn.b {
    public static final String c = "_o";
    public static final String d = "name";
    public static final String e = "params";
    public static final String f = "clx";
    public xn a;
    public xn b;

    private static void notifyEventReceiver(@l1b xn xnVar, @kya String str, @kya Bundle bundle) {
        if (xnVar == null) {
            return;
        }
        xnVar.onEvent(str, bundle);
    }

    private void notifyEventReceivers(@kya String str, @kya Bundle bundle) {
        notifyEventReceiver("clx".equals(bundle.getString(c)) ? this.a : this.b, str, bundle);
    }

    @Override // qn.b
    public void onMessageTriggered(int i, @l1b Bundle bundle) {
        String string;
        w59.getLogger().v(String.format(Locale.US, "Analytics listener received message. ID: %d, Extras: %s", Integer.valueOf(i), bundle));
        if (bundle == null || (string = bundle.getString("name")) == null) {
            return;
        }
        Bundle bundle2 = bundle.getBundle(e);
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        notifyEventReceivers(string, bundle2);
    }

    public void setBreadcrumbEventReceiver(@l1b xn xnVar) {
        this.b = xnVar;
    }

    public void setCrashlyticsOriginEventReceiver(@l1b xn xnVar) {
        this.a = xnVar;
    }
}
