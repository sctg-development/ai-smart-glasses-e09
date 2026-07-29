package defpackage;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.lifecycle.f0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;

/* JADX INFO: loaded from: classes3.dex */
public class sz8 extends rz8 {
    public static final String c = "LoaderManager";
    public static boolean d = false;

    @kya
    public final js8 a;

    @kya
    public final c b;

    public static class a<D> extends yoa<D> implements oz8.c<D> {
        public final int m;

        @l1b
        public final Bundle n;

        @kya
        public final oz8<D> o;
        public js8 p;
        public b<D> q;
        public oz8<D> r;

        public a(int i, @l1b Bundle bundle, @kya oz8<D> oz8Var, @l1b oz8<D> oz8Var2) {
            this.m = i;
            this.n = bundle;
            this.o = oz8Var;
            this.r = oz8Var2;
            oz8Var.registerListener(i, this);
        }

        @Override // androidx.lifecycle.q
        public void d() {
            if (sz8.d) {
                StringBuilder sb = new StringBuilder();
                sb.append("  Starting: ");
                sb.append(this);
            }
            this.o.startLoading();
        }

        public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.m);
            printWriter.print(" mArgs=");
            printWriter.println(this.n);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.o);
            this.o.dump(str + ou6.a.d, fileDescriptor, printWriter, strArr);
            if (this.q != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.q);
                this.q.dump(str + ou6.a.d, printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(g().dataToString(getValue()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(hasActiveObservers());
        }

        @Override // androidx.lifecycle.q
        public void e() {
            if (sz8.d) {
                StringBuilder sb = new StringBuilder();
                sb.append("  Stopping: ");
                sb.append(this);
            }
            this.o.stopLoading();
        }

        @be9
        public oz8<D> f(boolean z) {
            if (sz8.d) {
                StringBuilder sb = new StringBuilder();
                sb.append("  Destroying: ");
                sb.append(this);
            }
            this.o.cancelLoad();
            this.o.abandon();
            b<D> bVar = this.q;
            if (bVar != null) {
                removeObserver(bVar);
                if (z) {
                    bVar.b();
                }
            }
            this.o.unregisterListener(this);
            if ((bVar == null || bVar.a()) && !z) {
                return this.o;
            }
            this.o.reset();
            return this.r;
        }

        @kya
        public oz8<D> g() {
            return this.o;
        }

        public boolean h() {
            b<D> bVar;
            return (!hasActiveObservers() || (bVar = this.q) == null || bVar.a()) ? false : true;
        }

        public void i() {
            js8 js8Var = this.p;
            b<D> bVar = this.q;
            if (js8Var == null || bVar == null) {
                return;
            }
            super.removeObserver(bVar);
            observe(js8Var, bVar);
        }

        @be9
        @kya
        public oz8<D> j(@kya js8 js8Var, @kya rz8.a<D> aVar) {
            b<D> bVar = new b<>(this.o, aVar);
            observe(js8Var, bVar);
            b<D> bVar2 = this.q;
            if (bVar2 != null) {
                removeObserver(bVar2);
            }
            this.p = js8Var;
            this.q = bVar;
            return this.o;
        }

        @Override // oz8.c
        public void onLoadComplete(@kya oz8<D> oz8Var, @l1b D d) {
            if (sz8.d) {
                StringBuilder sb = new StringBuilder();
                sb.append("onLoadComplete: ");
                sb.append(this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                setValue(d);
                return;
            }
            if (sz8.d) {
                Log.w(sz8.c, "onLoadComplete was incorrectly called on a background thread");
            }
            postValue(d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.lifecycle.q
        public void removeObserver(@kya xgb<? super D> xgbVar) {
            super.removeObserver(xgbVar);
            this.p = null;
            this.q = null;
        }

        @Override // defpackage.yoa, androidx.lifecycle.q
        public void setValue(D d) {
            super.setValue(d);
            oz8<D> oz8Var = this.r;
            if (oz8Var != null) {
                oz8Var.reset();
                this.r = null;
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.m);
            sb.append(" : ");
            cj3.buildShortClassTag(this.o, sb);
            sb.append("}}");
            return sb.toString();
        }
    }

    public static class b<D> implements xgb<D> {

        @kya
        public final oz8<D> a;

        @kya
        public final rz8.a<D> b;
        public boolean c = false;

        public b(@kya oz8<D> oz8Var, @kya rz8.a<D> aVar) {
            this.a = oz8Var;
            this.b = aVar;
        }

        public boolean a() {
            return this.c;
        }

        @be9
        public void b() {
            if (this.c) {
                if (sz8.d) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("  Resetting: ");
                    sb.append(this.a);
                }
                this.b.onLoaderReset(this.a);
            }
        }

        public void dump(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.c);
        }

        @Override // defpackage.xgb
        public void onChanged(@l1b D d) {
            if (sz8.d) {
                StringBuilder sb = new StringBuilder();
                sb.append("  onLoadFinished in ");
                sb.append(this.a);
                sb.append(": ");
                sb.append(this.a.dataToString(d));
            }
            this.b.onLoadFinished(this.a, d);
            this.c = true;
        }

        public String toString() {
            return this.b.toString();
        }
    }

    public static class c extends jhh {
        public static final f0.c c = new a();
        public taf<a> a = new taf<>();
        public boolean b = false;

        public static class a implements f0.c {
            @Override // androidx.lifecycle.f0.c
            @kya
            public <T extends jhh> T create(@kya Class<T> cls) {
                return new c();
            }
        }

        @kya
        public static c b(thh thhVar) {
            return (c) new f0(thhVar, c).get(c.class);
        }

        public void a() {
            this.b = false;
        }

        public <D> a<D> c(int i) {
            return this.a.get(i);
        }

        public boolean d() {
            int size = this.a.size();
            for (int i = 0; i < size; i++) {
                if (this.a.valueAt(i).h()) {
                    return true;
                }
            }
            return false;
        }

        public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.a.size() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + x88.a;
                for (int i = 0; i < this.a.size(); i++) {
                    a aVarValueAt = this.a.valueAt(i);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.a.keyAt(i));
                    printWriter.print(": ");
                    printWriter.println(aVarValueAt.toString());
                    aVarValueAt.dump(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        public boolean e() {
            return this.b;
        }

        public void f() {
            int size = this.a.size();
            for (int i = 0; i < size; i++) {
                this.a.valueAt(i).i();
            }
        }

        public void g(int i, @kya a aVar) {
            this.a.put(i, aVar);
        }

        public void h(int i) {
            this.a.remove(i);
        }

        public void i() {
            this.b = true;
        }

        @Override // defpackage.jhh
        public void onCleared() {
            super.onCleared();
            int size = this.a.size();
            for (int i = 0; i < size; i++) {
                this.a.valueAt(i).f(true);
            }
            this.a.clear();
        }
    }

    public sz8(@kya js8 js8Var, @kya thh thhVar) {
        this.a = js8Var;
        this.b = c.b(thhVar);
    }

    @be9
    @kya
    private <D> oz8<D> createAndInstallLoader(int i, @l1b Bundle bundle, @kya rz8.a<D> aVar, @l1b oz8<D> oz8Var) {
        try {
            this.b.i();
            oz8<D> oz8VarOnCreateLoader = aVar.onCreateLoader(i, bundle);
            if (oz8VarOnCreateLoader == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (oz8VarOnCreateLoader.getClass().isMemberClass() && !Modifier.isStatic(oz8VarOnCreateLoader.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + oz8VarOnCreateLoader);
            }
            a aVar2 = new a(i, bundle, oz8VarOnCreateLoader, oz8Var);
            if (d) {
                StringBuilder sb = new StringBuilder();
                sb.append("  Created new loader ");
                sb.append(aVar2);
            }
            this.b.g(i, aVar2);
            this.b.a();
            return aVar2.j(this.a, aVar);
        } catch (Throwable th) {
            this.b.a();
            throw th;
        }
    }

    @Override // defpackage.rz8
    @be9
    public void destroyLoader(int i) {
        if (this.b.e()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("destroyLoader must be called on the main thread");
        }
        if (d) {
            StringBuilder sb = new StringBuilder();
            sb.append("destroyLoader in ");
            sb.append(this);
            sb.append(" of ");
            sb.append(i);
        }
        a aVarC = this.b.c(i);
        if (aVarC != null) {
            aVarC.f(true);
            this.b.h(i);
        }
    }

    @Override // defpackage.rz8
    @Deprecated
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.b.dump(str, fileDescriptor, printWriter, strArr);
    }

    @Override // defpackage.rz8
    @l1b
    public <D> oz8<D> getLoader(int i) {
        if (this.b.e()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        a<D> aVarC = this.b.c(i);
        if (aVarC != null) {
            return aVarC.g();
        }
        return null;
    }

    @Override // defpackage.rz8
    public boolean hasRunningLoaders() {
        return this.b.d();
    }

    @Override // defpackage.rz8
    @be9
    @kya
    public <D> oz8<D> initLoader(int i, @l1b Bundle bundle, @kya rz8.a<D> aVar) {
        if (this.b.e()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        a<D> aVarC = this.b.c(i);
        if (d) {
            StringBuilder sb = new StringBuilder();
            sb.append("initLoader in ");
            sb.append(this);
            sb.append(": args=");
            sb.append(bundle);
        }
        if (aVarC == null) {
            return createAndInstallLoader(i, bundle, aVar, null);
        }
        if (d) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("  Re-using existing loader ");
            sb2.append(aVarC);
        }
        return aVarC.j(this.a, aVar);
    }

    @Override // defpackage.rz8
    public void markForRedelivery() {
        this.b.f();
    }

    @Override // defpackage.rz8
    @be9
    @kya
    public <D> oz8<D> restartLoader(int i, @l1b Bundle bundle, @kya rz8.a<D> aVar) {
        if (this.b.e()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("restartLoader must be called on the main thread");
        }
        if (d) {
            StringBuilder sb = new StringBuilder();
            sb.append("restartLoader in ");
            sb.append(this);
            sb.append(": args=");
            sb.append(bundle);
        }
        a<D> aVarC = this.b.c(i);
        return createAndInstallLoader(i, bundle, aVar, aVarC != null ? aVarC.f(false) : null);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        cj3.buildShortClassTag(this.a, sb);
        sb.append("}}");
        return sb.toString();
    }
}
