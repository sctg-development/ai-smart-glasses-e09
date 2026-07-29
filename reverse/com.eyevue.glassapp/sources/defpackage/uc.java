package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.ActivityResult;
import androidx.core.app.ActivityOptionsCompat;
import androidx.lifecycle.j;
import androidx.lifecycle.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class uc {
    public static final String h = "KEY_COMPONENT_ACTIVITY_REGISTERED_RCS";
    public static final String i = "KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS";
    public static final String j = "KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS";
    public static final String k = "KEY_COMPONENT_ACTIVITY_PENDING_RESULT";
    public static final String l = "ActivityResultRegistry";
    public static final int m = 65536;
    public final Map<Integer, String> a = new HashMap();
    public final Map<String, Integer> b = new HashMap();
    public final Map<String, e> c = new HashMap();
    public ArrayList<String> d = new ArrayList<>();
    public final transient Map<String, d<?>> e = new HashMap();
    public final Map<String, Object> f = new HashMap();
    public final Bundle g = new Bundle();

    public class a implements n {
        public final /* synthetic */ String a;
        public final /* synthetic */ gc b;
        public final /* synthetic */ mc c;

        public a(String str, gc gcVar, mc mcVar) {
            this.a = str;
            this.b = gcVar;
            this.c = mcVar;
        }

        @Override // androidx.lifecycle.n
        public void onStateChanged(@kya js8 js8Var, @kya j.a aVar) {
            if (!j.a.ON_START.equals(aVar)) {
                if (j.a.ON_STOP.equals(aVar)) {
                    uc.this.e.remove(this.a);
                    return;
                } else {
                    if (j.a.ON_DESTROY.equals(aVar)) {
                        uc.this.a(this.a);
                        return;
                    }
                    return;
                }
            }
            uc.this.e.put(this.a, new d<>(this.b, this.c));
            if (uc.this.f.containsKey(this.a)) {
                Object obj = uc.this.f.get(this.a);
                uc.this.f.remove(this.a);
                this.b.onActivityResult(obj);
            }
            ActivityResult activityResult = (ActivityResult) uc.this.g.getParcelable(this.a);
            if (activityResult != null) {
                uc.this.g.remove(this.a);
                this.b.onActivityResult(this.c.parseResult(activityResult.getResultCode(), activityResult.getData()));
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    public class b<I> extends rc<I> {
        public final /* synthetic */ String a;
        public final /* synthetic */ mc b;

        public b(String str, mc mcVar) {
            this.a = str;
            this.b = mcVar;
        }

        @Override // defpackage.rc
        @kya
        public mc<I, ?> getContract() {
            return this.b;
        }

        @Override // defpackage.rc
        public void launch(I i, @l1b ActivityOptionsCompat activityOptionsCompat) throws Exception {
            Integer num = uc.this.b.get(this.a);
            if (num != null) {
                uc.this.d.add(this.a);
                try {
                    uc.this.onLaunch(num.intValue(), this.b, i, activityOptionsCompat);
                    return;
                } catch (Exception e) {
                    uc.this.d.remove(this.a);
                    throw e;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.b + " and input " + i + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // defpackage.rc
        public void unregister() {
            uc.this.a(this.a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    public class c<I> extends rc<I> {
        public final /* synthetic */ String a;
        public final /* synthetic */ mc b;

        public c(String str, mc mcVar) {
            this.a = str;
            this.b = mcVar;
        }

        @Override // defpackage.rc
        @kya
        public mc<I, ?> getContract() {
            return this.b;
        }

        @Override // defpackage.rc
        public void launch(I i, @l1b ActivityOptionsCompat activityOptionsCompat) throws Exception {
            Integer num = uc.this.b.get(this.a);
            if (num != null) {
                uc.this.d.add(this.a);
                try {
                    uc.this.onLaunch(num.intValue(), this.b, i, activityOptionsCompat);
                    return;
                } catch (Exception e) {
                    uc.this.d.remove(this.a);
                    throw e;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.b + " and input " + i + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // defpackage.rc
        public void unregister() {
            uc.this.a(this.a);
        }
    }

    public static class d<O> {
        public final gc<O> a;
        public final mc<?, O> b;

        public d(gc<O> gcVar, mc<?, O> mcVar) {
            this.a = gcVar;
            this.b = mcVar;
        }
    }

    public static class e {
        public final j a;
        public final ArrayList<n> b = new ArrayList<>();

        public e(@kya j jVar) {
            this.a = jVar;
        }

        public void a(@kya n nVar) {
            this.a.addObserver(nVar);
            this.b.add(nVar);
        }

        public void b() {
            Iterator<n> it = this.b.iterator();
            while (it.hasNext()) {
                this.a.removeObserver(it.next());
            }
            this.b.clear();
        }
    }

    private void bindRcKey(int i2, String str) {
        this.a.put(Integer.valueOf(i2), str);
        this.b.put(str, Integer.valueOf(i2));
    }

    private <O> void doDispatch(String str, int i2, @l1b Intent intent, @l1b d<O> dVar) {
        if (dVar == null || dVar.a == null || !this.d.contains(str)) {
            this.f.remove(str);
            this.g.putParcelable(str, new ActivityResult(i2, intent));
        } else {
            dVar.a.onActivityResult(dVar.b.parseResult(i2, intent));
            this.d.remove(str);
        }
    }

    private int generateRandomNumber() {
        int iNextInt = j6d.a.nextInt(2147418112);
        while (true) {
            int i2 = iNextInt + 65536;
            if (!this.a.containsKey(Integer.valueOf(i2))) {
                return i2;
            }
            iNextInt = j6d.a.nextInt(2147418112);
        }
    }

    private void registerKey(String str) {
        if (this.b.get(str) != null) {
            return;
        }
        bindRcKey(generateRandomNumber(), str);
    }

    @be9
    public final void a(@kya String str) {
        Integer numRemove;
        if (!this.d.contains(str) && (numRemove = this.b.remove(str)) != null) {
            this.a.remove(numRemove);
        }
        this.e.remove(str);
        if (this.f.containsKey(str)) {
            Log.w(l, "Dropping pending result for request " + str + ": " + this.f.get(str));
            this.f.remove(str);
        }
        if (this.g.containsKey(str)) {
            Log.w(l, "Dropping pending result for request " + str + ": " + this.g.getParcelable(str));
            this.g.remove(str);
        }
        e eVar = this.c.get(str);
        if (eVar != null) {
            eVar.b();
            this.c.remove(str);
        }
    }

    @be9
    public final boolean dispatchResult(int i2, int i3, @l1b Intent intent) {
        String str = this.a.get(Integer.valueOf(i2));
        if (str == null) {
            return false;
        }
        doDispatch(str, i3, intent, this.e.get(str));
        return true;
    }

    @be9
    public abstract <I, O> void onLaunch(int i2, @kya mc<I, O> mcVar, @nrf({"UnknownNullness"}) I i3, @l1b ActivityOptionsCompat activityOptionsCompat);

    public final void onRestoreInstanceState(@l1b Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(h);
        ArrayList<String> stringArrayList = bundle.getStringArrayList(i);
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        this.d = bundle.getStringArrayList(j);
        this.g.putAll(bundle.getBundle(k));
        for (int i2 = 0; i2 < stringArrayList.size(); i2++) {
            String str = stringArrayList.get(i2);
            if (this.b.containsKey(str)) {
                Integer numRemove = this.b.remove(str);
                if (!this.g.containsKey(str)) {
                    this.a.remove(numRemove);
                }
            }
            bindRcKey(integerArrayList.get(i2).intValue(), stringArrayList.get(i2));
        }
    }

    public final void onSaveInstanceState(@kya Bundle bundle) {
        bundle.putIntegerArrayList(h, new ArrayList<>(this.b.values()));
        bundle.putStringArrayList(i, new ArrayList<>(this.b.keySet()));
        bundle.putStringArrayList(j, new ArrayList<>(this.d));
        bundle.putBundle(k, (Bundle) this.g.clone());
    }

    @kya
    public final <I, O> rc<I> register(@kya String str, @kya js8 js8Var, @kya mc<I, O> mcVar, @kya gc<O> gcVar) {
        j lifecycle = js8Var.getLifecycle();
        if (lifecycle.getCurrentState().isAtLeast(j.b.STARTED)) {
            throw new IllegalStateException("LifecycleOwner " + js8Var + " is attempting to register while current state is " + lifecycle.getCurrentState() + ". LifecycleOwners must call register before they are STARTED.");
        }
        registerKey(str);
        e eVar = this.c.get(str);
        if (eVar == null) {
            eVar = new e(lifecycle);
        }
        eVar.a(new a(str, gcVar, mcVar));
        this.c.put(str, eVar);
        return new b(str, mcVar);
    }

    @be9
    public final <O> boolean dispatchResult(int i2, @nrf({"UnknownNullness"}) O o) {
        gc<?> gcVar;
        String str = this.a.get(Integer.valueOf(i2));
        if (str == null) {
            return false;
        }
        d<?> dVar = this.e.get(str);
        if (dVar != null && (gcVar = dVar.a) != null) {
            if (!this.d.remove(str)) {
                return true;
            }
            gcVar.onActivityResult(o);
            return true;
        }
        this.g.remove(str);
        this.f.put(str, o);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @kya
    public final <I, O> rc<I> register(@kya String str, @kya mc<I, O> mcVar, @kya gc<O> gcVar) {
        registerKey(str);
        this.e.put(str, new d<>(gcVar, mcVar));
        if (this.f.containsKey(str)) {
            Object obj = this.f.get(str);
            this.f.remove(str);
            gcVar.onActivityResult(obj);
        }
        ActivityResult activityResult = (ActivityResult) this.g.getParcelable(str);
        if (activityResult != null) {
            this.g.remove(str);
            gcVar.onActivityResult(mcVar.parseResult(activityResult.getResultCode(), activityResult.getData()));
        }
        return new c(str, mcVar);
    }
}
