package com.blankj.utilcode.util;

import defpackage.kya;
import defpackage.z49;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public static final String a = System.getProperty("file.separator");
    public static final Thread.UncaughtExceptionHandler b = Thread.getDefaultUncaughtExceptionHandler();

    public static class a implements Thread.UncaughtExceptionHandler {
        public final /* synthetic */ InterfaceC0226c a;
        public final /* synthetic */ String b;

        public a(InterfaceC0226c interfaceC0226c, String str) {
            this.a = interfaceC0226c;
            this.b = str;
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(@kya Thread thread, @kya Throwable th) {
            if (thread == null) {
                throw new NullPointerException("Argument 't' of type Thread (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            if (th == null) {
                throw new NullPointerException("Argument 'e' of type Throwable (#1 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            String str = new SimpleDateFormat("yyyy_MM_dd-HH_mm_ss").format(new Date());
            b bVar = new b(str, th, null);
            InterfaceC0226c interfaceC0226c = this.a;
            if (interfaceC0226c != null) {
                interfaceC0226c.onCrash(bVar);
            }
            n.g1(this.b + str + z49.c, bVar.toString(), true);
            if (c.b != null) {
                c.b.uncaughtException(thread, th);
            }
        }
    }

    public static final class b {
        public n.a a;
        public Throwable b;

        public /* synthetic */ b(String str, Throwable th, a aVar) {
            this(str, th);
        }

        public final void addExtraHead(Map<String, String> map) {
            this.a.c(map);
        }

        public final Throwable getThrowable() {
            return this.b;
        }

        public String toString() {
            return this.a.toString() + n.S(this.b);
        }

        private b(String str, Throwable th) {
            this.b = th;
            n.a aVar = new n.a("Crash");
            this.a = aVar;
            aVar.a("Time Of Crash", str);
        }

        public final void addExtraHead(String str, String str2) {
            this.a.b(str, str2);
        }
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.c$c, reason: collision with other inner class name */
    public interface InterfaceC0226c {
        void onCrash(b bVar);
    }

    private c() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    private static Thread.UncaughtExceptionHandler getUncaughtExceptionHandler(String str, InterfaceC0226c interfaceC0226c) {
        return new a(interfaceC0226c, str);
    }

    public static void init() {
        init("");
    }

    public static void init(@kya File file) {
        if (file == null) {
            throw new NullPointerException("Argument 'crashDir' of type File (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        init(file.getAbsolutePath(), (InterfaceC0226c) null);
    }

    public static void init(String str) {
        init(str, (InterfaceC0226c) null);
    }

    public static void init(InterfaceC0226c interfaceC0226c) {
        init("", interfaceC0226c);
    }

    public static void init(@kya File file, InterfaceC0226c interfaceC0226c) {
        if (file != null) {
            init(file.getAbsolutePath(), interfaceC0226c);
            return;
        }
        throw new NullPointerException("Argument 'crashDir' of type File (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public static void init(String str, InterfaceC0226c interfaceC0226c) {
        if (n.C0(str)) {
            if (n.z0() && l.getApp().getExternalFilesDir(null) != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(l.getApp().getExternalFilesDir(null));
                String str2 = a;
                sb.append(str2);
                sb.append("crash");
                sb.append(str2);
                str = sb.toString();
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(l.getApp().getFilesDir());
                String str3 = a;
                sb2.append(str3);
                sb2.append("crash");
                sb2.append(str3);
                str = sb2.toString();
            }
        } else {
            String str4 = a;
            if (!str.endsWith(str4)) {
                str = str + str4;
            }
        }
        Thread.setDefaultUncaughtExceptionHandler(getUncaughtExceptionHandler(str, interfaceC0226c));
    }
}
