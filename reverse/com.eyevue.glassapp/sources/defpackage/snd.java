package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class snd {
    public final List<String> a = new ArrayList();
    public final Map<String, List<a<?, ?>>> b = new HashMap();

    public static class a<T, R> {
        public final Class<T> a;
        public final Class<R> b;
        public final rnd<T, R> c;

        public a(@kya Class<T> cls, @kya Class<R> cls2, rnd<T, R> rndVar) {
            this.a = cls;
            this.b = cls2;
            this.c = rndVar;
        }

        public boolean handles(@kya Class<?> cls, @kya Class<?> cls2) {
            return this.a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.b);
        }
    }

    @kya
    private synchronized List<a<?, ?>> getOrAddEntryList(@kya String str) {
        List<a<?, ?>> arrayList;
        try {
            if (!this.a.contains(str)) {
                this.a.add(str);
            }
            arrayList = this.b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.b.put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized <T, R> void append(@kya String str, @kya rnd<T, R> rndVar, @kya Class<T> cls, @kya Class<R> cls2) {
        getOrAddEntryList(str).add(new a<>(cls, cls2, rndVar));
    }

    @kya
    public synchronized <T, R> List<rnd<T, R>> getDecoders(@kya Class<T> cls, @kya Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.handles(cls, cls2)) {
                        arrayList.add(aVar.c);
                    }
                }
            }
        }
        return arrayList;
    }

    @kya
    public synchronized <T, R> List<Class<R>> getResourceClasses(@kya Class<T> cls, @kya Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.handles(cls, cls2) && !arrayList.contains(aVar.b)) {
                        arrayList.add(aVar.b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized <T, R> void prepend(@kya String str, @kya rnd<T, R> rndVar, @kya Class<T> cls, @kya Class<R> cls2) {
        getOrAddEntryList(str).add(0, new a<>(cls, cls2, rndVar));
    }

    public synchronized void setBucketPriorityList(@kya List<String> list) {
        try {
            ArrayList<String> arrayList = new ArrayList(this.a);
            this.a.clear();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.a.add(it.next());
            }
            for (String str : arrayList) {
                if (!list.contains(str)) {
                    this.a.add(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
