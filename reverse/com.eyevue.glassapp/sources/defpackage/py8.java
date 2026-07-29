package defpackage;

import android.app.Application;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.j;
import androidx.lifecycle.q;
import com.arthenica.ffmpegkit.MediaInformation;
import com.jeremyliao.liveeventbus.ipc.receiver.LebIpcReceiver;
import com.jeremyliao.liveeventbus.utils.AppUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
public final class py8 {
    public final Map<String, c<Object>> a;
    public final eq2 b;
    public boolean c;
    public boolean d;
    public f69 e;
    public final Map<String, d6b> f;
    public LebIpcReceiver g;
    public boolean h;
    public final b i;

    public class b {
        public b() {
        }

        private int getActiveCount(q qVar) {
            try {
                Field declaredField = q.class.getDeclaredField("c");
                declaredField.setAccessible(true);
                return ((Integer) declaredField.get(qVar)).intValue();
            } catch (Exception unused) {
                return -1;
            }
        }

        private int getObserverCount(q qVar) {
            try {
                Field declaredField = q.class.getDeclaredField(tqh.r);
                declaredField.setAccessible(true);
                Object obj = declaredField.get(qVar);
                Method declaredMethod = obj.getClass().getDeclaredMethod(MediaInformation.KEY_SIZE, null);
                declaredMethod.setAccessible(true);
                return ((Integer) declaredMethod.invoke(obj, null)).intValue();
            } catch (Exception unused) {
                return -1;
            }
        }

        private String getObserverInfo(q qVar) {
            try {
                Field declaredField = q.class.getDeclaredField(tqh.r);
                declaredField.setAccessible(true);
                return declaredField.get(qVar).toString();
            } catch (Exception unused) {
                return "";
            }
        }

        public String a() {
            return "lifecycleObserverAlwaysActive: " + py8.this.c + "\nautoClear: " + py8.this.d + "\nlogger enable: " + py8.this.e.isEnable() + "\nlogger: " + py8.this.e.getLogger() + "\nReceiver register: " + py8.this.h + "\nApplication: " + AppUtils.getApp() + "\n";
        }

        public String b() {
            StringBuilder sb = new StringBuilder();
            for (String str : py8.this.a.keySet()) {
                sb.append("Event name: " + str);
                sb.append("\n");
                c.g gVar = ((c) py8.this.a.get(str)).b;
                sb.append("\tversion: " + gVar.getVersion());
                sb.append("\n");
                sb.append("\thasActiveObservers: " + gVar.hasActiveObservers());
                sb.append("\n");
                sb.append("\thasObservers: " + gVar.hasObservers());
                sb.append("\n");
                sb.append("\tActiveCount: " + getActiveCount(gVar));
                sb.append("\n");
                sb.append("\tObserverCount: " + getObserverCount(gVar));
                sb.append("\n");
                sb.append("\tObservers: ");
                sb.append("\n");
                sb.append("\t\t" + getObserverInfo(gVar));
                sb.append("\n");
            }
            return sb.toString();
        }

        public String c() {
            return "*********Base info*********\n" + a() + "*********Event info*********\n" + b();
        }
    }

    public class c<T> implements b4b<T> {

        @kya
        public final String a;
        public final c<T>.g<T> b;
        public final Map<xgb, d<T>> c = new HashMap();
        public final Handler d = new Handler(Looper.getMainLooper());

        public class a implements Runnable {
            public final /* synthetic */ Object a;
            public final /* synthetic */ boolean b;
            public final /* synthetic */ boolean c;

            public a(Object obj, boolean z, boolean z2) {
                this.a = obj;
                this.b = z;
                this.c = z2;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.broadcastInternal(this.a, this.b, this.c);
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ js8 a;
            public final /* synthetic */ xgb b;

            public b(js8 js8Var, xgb xgbVar) {
                this.a = js8Var;
                this.b = xgbVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.observeInternal(this.a, this.b);
            }
        }

        /* JADX INFO: renamed from: py8$c$c, reason: collision with other inner class name */
        public class RunnableC0609c implements Runnable {
            public final /* synthetic */ js8 a;
            public final /* synthetic */ xgb b;

            public RunnableC0609c(js8 js8Var, xgb xgbVar) {
                this.a = js8Var;
                this.b = xgbVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.observeStickyInternal(this.a, this.b);
            }
        }

        public class d implements Runnable {
            public final /* synthetic */ xgb a;

            public d(xgb xgbVar) {
                this.a = xgbVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.observeForeverInternal(this.a);
            }
        }

        public class e implements Runnable {
            public final /* synthetic */ xgb a;

            public e(xgb xgbVar) {
                this.a = xgbVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.observeStickyForeverInternal(this.a);
            }
        }

        public class f implements Runnable {
            public final /* synthetic */ xgb a;

            public f(xgb xgbVar) {
                this.a = xgbVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.removeObserverInternal(this.a);
            }
        }

        public class g<T> extends androidx.lifecycle.e<T> {
            public final String n;

            public g(String str) {
                this.n = str;
            }

            private boolean autoClear() {
                Boolean bool;
                return (!py8.this.f.containsKey(this.n) || (bool = ((d6b) py8.this.f.get(this.n)).b) == null) ? py8.this.d : bool.booleanValue();
            }

            private boolean lifecycleObserverAlwaysActive() {
                Boolean bool;
                return (!py8.this.f.containsKey(this.n) || (bool = ((d6b) py8.this.f.get(this.n)).a) == null) ? py8.this.c : bool.booleanValue();
            }

            @Override // androidx.lifecycle.e
            public j.b f() {
                return lifecycleObserverAlwaysActive() ? j.b.CREATED : j.b.STARTED;
            }

            @Override // androidx.lifecycle.q
            public void removeObserver(@kya xgb<? super T> xgbVar) {
                super.removeObserver(xgbVar);
                if (autoClear() && !c.this.b.hasObservers()) {
                    py8.get().a.remove(this.n);
                }
                py8.this.e.log(Level.INFO, "observer removed: " + xgbVar);
            }
        }

        public class h implements Runnable {
            public Object a;
            public js8 b;

            public h(@l1b Object obj, js8 js8Var) {
                this.a = obj;
                this.b = js8Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                js8 js8Var = this.b;
                if (js8Var == null || !js8Var.getLifecycle().getCurrentState().isAtLeast(j.b.STARTED)) {
                    return;
                }
                c.this.postInternal(this.a);
            }
        }

        public class i implements Runnable {
            public Object a;

            public i(Object obj) {
                this.a = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.postInternal(this.a);
            }
        }

        public c(String str) {
            this.a = str;
            this.b = new g<>(str);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @be9
        public void broadcastInternal(T t, boolean z, boolean z2) {
            py8.this.e.log(Level.INFO, "broadcast: " + t + " foreground: " + z + " with key: " + this.a);
            Application app = AppUtils.getApp();
            if (app == null) {
                py8.this.e.log(Level.WARNING, "application is null, you can try setContext() when config");
                return;
            }
            Intent intent = new Intent(k28.a);
            if (z) {
                intent.addFlags(268435456);
            }
            if (z2) {
                intent.setPackage(app.getPackageName());
            }
            intent.putExtra(k28.b, this.a);
            if (rvc.getManager().writeTo(intent, t)) {
                try {
                    app.sendBroadcast(intent);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        @be9
        public void observeForeverInternal(@kya xgb<T> xgbVar) {
            d<T> dVar = py8.this.new d<>(xgbVar);
            dVar.b = this.b.getVersion() > -1;
            this.c.put(xgbVar, dVar);
            this.b.observeForever(dVar);
            py8.this.e.log(Level.INFO, "observe forever observer: " + dVar + wja.c + xgbVar + ") with key: " + this.a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @be9
        public void observeInternal(@kya js8 js8Var, @kya xgb<T> xgbVar) {
            d dVar = py8.this.new d(xgbVar);
            dVar.b = this.b.getVersion() > -1;
            this.b.observe(js8Var, dVar);
            py8.this.e.log(Level.INFO, "observe observer: " + dVar + wja.c + xgbVar + ") on owner: " + js8Var + " with key: " + this.a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @be9
        public void observeStickyForeverInternal(@kya xgb<T> xgbVar) {
            d<T> dVar = py8.this.new d<>(xgbVar);
            this.c.put(xgbVar, dVar);
            this.b.observeForever(dVar);
            py8.this.e.log(Level.INFO, "observe sticky forever observer: " + dVar + wja.c + xgbVar + ") with key: " + this.a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @be9
        public void observeStickyInternal(@kya js8 js8Var, @kya xgb<T> xgbVar) {
            d dVar = py8.this.new d(xgbVar);
            this.b.observe(js8Var, dVar);
            py8.this.e.log(Level.INFO, "observe sticky observer: " + dVar + wja.c + xgbVar + ") on owner: " + js8Var + " with key: " + this.a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @be9
        public void postInternal(T t) {
            py8.this.e.log(Level.INFO, "post: " + t + " with key: " + this.a);
            this.b.setValue(t);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @be9
        public void removeObserverInternal(@kya xgb<T> xgbVar) {
            if (this.c.containsKey(xgbVar)) {
                xgbVar = this.c.remove(xgbVar);
            }
            this.b.removeObserver(xgbVar);
        }

        @Override // defpackage.b4b
        @Deprecated
        public void broadcast(T t) {
            broadcast(t, false, false);
        }

        @Override // defpackage.b4b
        public void observe(@kya js8 js8Var, @kya xgb<T> xgbVar) {
            if (n9g.isMainThread()) {
                observeInternal(js8Var, xgbVar);
            } else {
                this.d.post(new b(js8Var, xgbVar));
            }
        }

        @Override // defpackage.b4b
        public void observeForever(@kya xgb<T> xgbVar) {
            if (n9g.isMainThread()) {
                observeForeverInternal(xgbVar);
            } else {
                this.d.post(new d(xgbVar));
            }
        }

        @Override // defpackage.b4b
        public void observeSticky(@kya js8 js8Var, @kya xgb<T> xgbVar) {
            if (n9g.isMainThread()) {
                observeStickyInternal(js8Var, xgbVar);
            } else {
                this.d.post(new RunnableC0609c(js8Var, xgbVar));
            }
        }

        @Override // defpackage.b4b
        public void observeStickyForever(@kya xgb<T> xgbVar) {
            if (n9g.isMainThread()) {
                observeStickyForeverInternal(xgbVar);
            } else {
                this.d.post(new e(xgbVar));
            }
        }

        @Override // defpackage.b4b
        public void post(T t) {
            if (n9g.isMainThread()) {
                postInternal(t);
            } else {
                this.d.post(new i(t));
            }
        }

        @Override // defpackage.b4b
        public void postAcrossApp(T t) {
            broadcast(t, false, false);
        }

        @Override // defpackage.b4b
        public void postAcrossProcess(T t) {
            broadcast(t, false, true);
        }

        @Override // defpackage.b4b
        public void postDelay(T t, long j) {
            this.d.postDelayed(new i(t), j);
        }

        @Override // defpackage.b4b
        public void postOrderly(T t) {
            this.d.post(new i(t));
        }

        @Override // defpackage.b4b
        public void removeObserver(@kya xgb<T> xgbVar) {
            if (n9g.isMainThread()) {
                removeObserverInternal(xgbVar);
            } else {
                this.d.post(new f(xgbVar));
            }
        }

        @Override // defpackage.b4b
        public void broadcast(T t, boolean z, boolean z2) {
            if (AppUtils.getApp() == null) {
                post(t);
            } else if (n9g.isMainThread()) {
                broadcastInternal(t, z, z2);
            } else {
                this.d.post(new a(t, z, z2));
            }
        }

        @Override // defpackage.b4b
        public void postDelay(js8 js8Var, T t, long j) {
            this.d.postDelayed(new h(t, js8Var), j);
        }
    }

    public class d<T> implements xgb<T> {

        @kya
        public final xgb<T> a;
        public boolean b = false;

        public d(xgb<T> xgbVar) {
            this.a = xgbVar;
        }

        @Override // defpackage.xgb
        public void onChanged(@l1b T t) {
            if (this.b) {
                this.b = false;
                return;
            }
            py8.this.e.log(Level.INFO, "message received: " + t);
            try {
                this.a.onChanged(t);
            } catch (ClassCastException e) {
                py8.this.e.log(Level.WARNING, "class cast error on message received: " + t, e);
            } catch (Exception e2) {
                py8.this.e.log(Level.WARNING, "error on message received: " + t, e2);
            }
        }
    }

    public static class e {
        public static final py8 a = new py8();

        private e() {
        }
    }

    public static py8 get() {
        return e.a;
    }

    public eq2 config() {
        return this.b;
    }

    public void g(boolean z) {
        this.e.setEnable(z);
    }

    public void h() {
        Application app;
        if (this.h || (app = AppUtils.getApp()) == null) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(k28.a);
        app.registerReceiver(this.g, intentFilter, 2);
        this.h = true;
    }

    public void i(boolean z) {
        this.d = z;
    }

    public void j(boolean z) {
        this.c = z;
    }

    public void k(@kya z59 z59Var) {
        this.e.setLogger(z59Var);
    }

    public synchronized <T> b4b<T> with(String str, Class<T> cls) {
        try {
            if (!this.a.containsKey(str)) {
                this.a.put(str, new c<>(str));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a.get(str);
    }

    private py8() {
        this.b = new eq2();
        this.h = false;
        this.i = new b();
        this.a = new HashMap();
        this.f = new HashMap();
        this.c = true;
        this.d = false;
        this.e = new f69(new wq3());
        this.g = new LebIpcReceiver();
        h();
    }

    public d6b config(String str) {
        if (!this.f.containsKey(str)) {
            this.f.put(str, new d6b());
        }
        return this.f.get(str);
    }
}
