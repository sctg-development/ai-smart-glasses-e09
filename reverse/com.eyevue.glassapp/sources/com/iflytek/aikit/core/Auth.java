package com.iflytek.aikit.core;

import android.content.Context;
import android.content.res.AssetManager;
import defpackage.e03;
import defpackage.eg0;
import defpackage.j2i;
import defpackage.ow4;
import defpackage.q1i;
import defpackage.y2i;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class Auth {
    public final String a;
    public Context b;
    public String c;
    public e03 d;
    public eg0 e;

    public static class b {
        public static Auth a = new Auth();
    }

    static {
        try {
            System.loadLibrary("AIKIT");
        } catch (Exception e) {
            q1i.b("AEE", "loadLibrary:" + e.toString());
        }
    }

    private Auth() {
        this.a = Auth.class.getSimpleName();
        this.d = null;
        this.e = null;
    }

    public Context a() {
        return this.b;
    }

    public void b(eg0 eg0Var) {
        this.e = eg0Var;
    }

    public void c(e03 e03Var) {
        this.d = e03Var;
    }

    public void d(Context context) {
        this.b = context;
    }

    public void e(Context context, c.d dVar) {
        if (dVar.o.isEmpty()) {
            dVar.o = b(context);
        }
        int iInitAndCheck = initAndCheck(context, dVar.getAppId(), dVar.a(), dVar.b(), dVar.d(), dVar.f(), dVar.g(), dVar.j(), dVar.l(), dVar.h(), dVar.i(), dVar.k(), dVar.e(), dVar.c(), dVar.getResDir(), dVar.getBatchID(), dVar.getCfgFile(), dVar.getAbility());
        q1i.c(this.a, "auth init ret:" + iInitAndCheck);
        a(ow4.AUTH.getValue(), iInitAndCheck);
    }

    public String f() {
        return getDeviceId(this.b);
    }

    public native String getDeviceId(Context context);

    public native int getOaIdWeightValue();

    public native int getState();

    public native int initAndCheck(Context context, String str, String str2, String str3, int i, String str4, String str5, boolean z, boolean z2, int i2, long j, boolean z3, String str6, int i3, String str7, String str8, String str9, String str10);

    public native int release();

    public native void reset(Context context);

    private String b(Context context) {
        AssetManager assets = a().getAssets();
        if (assets == null) {
            return "";
        }
        try {
            if (assets.list("aikit_resources").length <= 0) {
                return "";
            }
            String str = context.getFilesDir().toString() + "/aikit_resources";
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            new y2i(assets, "aikit_resources", str).a();
            new j2i().a(context, "aikit_resources", str);
            return str;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static Auth d() {
        return b.a;
    }

    public void a(int i, int i2) {
        eg0 eg0Var = this.e;
        if (eg0Var == null && (eg0Var = this.d) == null) {
            return;
        }
        eg0Var.onAuthStateChange(ow4.valueOf(i), i2);
    }

    public String c() {
        return this.c;
    }
}
