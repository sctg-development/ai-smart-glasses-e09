package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.ArrayMap;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class xgf implements rd7 {
    public static final String c = "simplify_statics";
    public final ArrayList<rd7> a = new ArrayList<>();
    public Context b;

    public class a implements Runnable {
        public final /* synthetic */ ArrayMap a;
        public final /* synthetic */ Context b;
        public final /* synthetic */ String c;

        public a(final ArrayMap val$params, final Context val$context, final String val$key) {
            this.a = val$params;
            this.b = val$context;
            this.c = val$key;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (rd7 rd7Var : xgf.this.a) {
                this.a.put(wgf.b, Build.BRAND);
                this.a.put("model", Build.MODEL);
                this.a.put(wgf.c, Build.VERSION.RELEASE);
                this.a.put(wgf.d, f9h.getVersion(xgf.this.b));
                this.a.put(wgf.e, f9h.getVersion(xgf.this.b));
                this.a.put(wgf.f, kxd.getInstance().getString("KEY_DEVICE_PROJECT"));
                this.a.put("userId", kxd.getInstance().getString("SP_USER_ID"));
                rd7Var.onEvent(this.b, this.c, this.a);
            }
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ Context a;
        public final /* synthetic */ String b;
        public final /* synthetic */ Bundle c;

        public b(final Context val$context, final String val$event, final Bundle val$bundle) {
            this.a = val$context;
            this.b = val$event;
            this.c = val$bundle;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = xgf.this.a.iterator();
            while (it.hasNext()) {
                ((rd7) it.next()).onEvent(this.a, this.b, this.c);
            }
        }
    }

    public static class c {
        public static final xgf a = new xgf();

        private c() {
        }
    }

    public static xgf getInstance() {
        return c.a;
    }

    @Override // defpackage.rd7
    public void init(Context context) {
        this.b = context;
        Iterator<rd7> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().init(context);
        }
    }

    @Override // defpackage.rd7
    public void onEvent(Context context, String key, ArrayMap<String, String> params) {
        Log.i(c, "功能事件 key =" + key);
        y8g.runOnNonUIThread(new a(params, context, key));
    }

    @Override // defpackage.rd7
    public void setEnable(boolean enable) {
        Iterator<rd7> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().setEnable(enable);
        }
    }

    public void setStatistics(rd7... iStatistics) {
        for (rd7 rd7Var : iStatistics) {
            this.a.add(rd7Var);
        }
    }

    @Override // defpackage.rd7
    public void onEvent(String key, Map<String, Object> map) {
        Iterator<rd7> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onEvent(key, map);
        }
    }

    @Override // defpackage.rd7
    public void onEvent(String key, String event) {
        Iterator<rd7> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onEvent(key, event);
        }
    }

    @Override // defpackage.rd7
    public void onEvent(Context context, String event, Bundle bundle) {
        Log.i(c, "功能事件 event =" + event);
        y8g.runOnNonUIThread(new b(context, event, bundle));
    }

    @Override // defpackage.rd7
    public void onEvent(Context context, String title) {
        Log.i(c, "功能事件 title =" + title);
        Iterator<rd7> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().onEvent(context, title);
        }
    }
}
