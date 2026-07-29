package com.iflytek.aikit.core;

import android.app.Activity;
import android.content.Context;
import defpackage.bxe;
import defpackage.ecd;
import defpackage.g5c;
import defpackage.pt2;
import defpackage.zk;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c {

    public enum b implements pt2 {
        DEVICE(0),
        APP(1);

        public final int a;

        b(int i) {
            this.a = i;
        }

        public static b valueOf(int i) {
            if (i == 0) {
                return DEVICE;
            }
            if (i == 1) {
                return APP;
            }
            throw new IllegalArgumentException("type not supported");
        }

        @Override // defpackage.pt2
        public int getValue() {
            return this.a;
        }
    }

    /* JADX INFO: renamed from: com.iflytek.aikit.core.c$c, reason: collision with other inner class name */
    public static class C0269c {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String p;
        public int g = b.DEVICE.getValue();
        public boolean h = false;
        public boolean i = true;
        public int j = 20;
        public int k = 1048576;
        public boolean l = false;
        public String m = "";
        public String n = "";
        public String o = "";
        public int q = 300;
    }

    public static class d extends C0269c {

        public static class a extends C0269c {
            public a ability(String str) {
                this.f = str;
                return this;
            }

            public a apiKey(String str) {
                this.b = str;
                return this;
            }

            public a apiSecret(String str) {
                this.c = str;
                return this;
            }

            public a appId(String str) {
                this.a = str;
                return this;
            }

            public a authInterval(int i) {
                this.q = i;
                return this;
            }

            public a authType(b bVar) {
                this.g = bVar.getValue();
                return this;
            }

            public a batchID(String str) {
                this.n = str;
                return this;
            }

            public d build() {
                return new d(this);
            }

            public a cfgFile(String str) {
                this.p = str;
                return this;
            }

            public a customDeviceId(String str) {
                this.m = str;
                return this;
            }

            public a iLogMaxCount(int i) {
                this.j = i;
                return this;
            }

            public a iLogMaxSize(int i) {
                this.k = i;
                return this;
            }

            public a iLogOpen(boolean z) {
                this.i = z;
                return this;
            }

            public a licenseFile(String str) {
                this.d = str;
                return this;
            }

            public a logOpen(boolean z) {
                this.h = z;
                return this;
            }

            public a recordOpen(boolean z) {
                this.l = z;
                return this;
            }

            public a resDir(String str) {
                this.o = str;
                return this;
            }

            public a workDir(String str) {
                this.e = str;
                return this;
            }
        }

        private d(a aVar) {
            this.a = aVar.a;
            this.b = aVar.b;
            this.c = aVar.c;
            this.g = aVar.g;
            this.d = aVar.d;
            this.e = aVar.e;
            this.h = aVar.h;
            this.i = aVar.i;
            this.j = aVar.j;
            this.k = aVar.k;
            this.m = aVar.m;
            this.n = aVar.n;
            this.o = aVar.o;
            this.p = aVar.p;
            this.q = aVar.q;
            this.l = aVar.l;
            this.f = aVar.f;
        }

        public static a builder() {
            return new a();
        }

        public String a() {
            return this.b;
        }

        public String b() {
            return this.c;
        }

        public int c() {
            return this.q;
        }

        public int d() {
            return this.g;
        }

        public String e() {
            return this.m;
        }

        public String f() {
            return this.d;
        }

        public String g() {
            return this.e;
        }

        public String getAbility() {
            return this.f;
        }

        public String getAppId() {
            return this.a;
        }

        public String getBatchID() {
            return this.n;
        }

        public String getCfgFile() {
            return this.p;
        }

        public String getResDir() {
            return this.o;
        }

        public int h() {
            return this.j;
        }

        public long i() {
            return this.k;
        }

        public boolean j() {
            return this.h;
        }

        public boolean k() {
            return this.l;
        }

        public boolean l() {
            return this.i;
        }
    }

    public Context getContext() {
        return Auth.d().a();
    }

    public String getDeviceId() {
        return Auth.d().f();
    }

    public void init(Context context, d dVar) {
        Auth.d().d(context);
        Auth.d().e(context, dVar);
    }

    public void initEntry(Activity activity, d dVar) {
        Auth.d().d(activity.getApplicationContext());
        Auth.d().e(activity.getApplicationContext(), dVar);
    }

    public abstract void registerListener(zk zkVar);

    public void unInit() {
        ecd.getInst().stop();
        g5c.getInst().release();
        bxe.getInst().release();
        Auth.d().release();
        Auth.d().d(null);
    }

    public void initEntry(Context context, d dVar) {
        init(context, dVar);
    }
}
