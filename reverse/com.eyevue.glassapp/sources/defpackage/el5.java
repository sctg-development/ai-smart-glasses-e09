package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.ArrayMap;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.Gson;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class el5 implements rd7 {
    public FirebaseAnalytics a;

    public class a implements Runnable {
        public final /* synthetic */ ArrayMap a;
        public final /* synthetic */ String b;

        public a(final ArrayMap val$params, final String val$key) {
            this.a = val$params;
            this.b = val$key;
        }

        @Override // java.lang.Runnable
        public void run() {
            String json = new Gson().toJson(this.a);
            Bundle bundle = new Bundle();
            bundle.putString(FirebaseAnalytics.d.h, "count");
            bundle.putString("content", json);
            el5.this.a.logEvent(this.b, bundle);
        }
    }

    public class b implements Runnable {
        public final /* synthetic */ Map a;
        public final /* synthetic */ String b;

        public b(final Map val$map, final String val$key) {
            this.a = val$map;
            this.b = val$key;
        }

        @Override // java.lang.Runnable
        public void run() {
            String json = new Gson().toJson(this.a);
            Bundle bundle = new Bundle();
            bundle.putString(FirebaseAnalytics.d.h, "count");
            bundle.putString("content", json);
            el5.this.a.logEvent(this.b, bundle);
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ String a;

        public c(final String val$title) {
            this.a = val$title;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bundle bundle = new Bundle();
            bundle.putString(FirebaseAnalytics.d.h, "count");
            el5.this.a.logEvent(this.a, bundle);
        }
    }

    public static class d {
        public static el5 a = new el5();

        private d() {
        }
    }

    public static el5 getInstance() {
        return d.a;
    }

    @Override // defpackage.rd7
    public void init(Context context) {
        this.a = FirebaseAnalytics.getInstance(context);
    }

    @Override // defpackage.rd7
    public void onEvent(Context context, String key, ArrayMap<String, String> params) {
        new Thread(new a(params, key)).start();
    }

    @Override // defpackage.rd7
    public void setEnable(boolean enable) {
        this.a.setAnalyticsCollectionEnabled(enable);
    }

    @Override // defpackage.rd7
    public void onEvent(String key, Map<String, Object> map) {
        new Thread(new b(map, key)).start();
    }

    @Override // defpackage.rd7
    public void onEvent(String key, String event) {
    }

    @Override // defpackage.rd7
    public void onEvent(Context context, String name, Bundle b2) {
        this.a.logEvent(name, b2);
    }

    @Override // defpackage.rd7
    public void onEvent(Context context, String title) {
        new Thread(new c(title)).start();
    }
}
