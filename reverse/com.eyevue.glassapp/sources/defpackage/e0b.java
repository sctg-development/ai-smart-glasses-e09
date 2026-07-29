package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.ArrayMap;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e0b {
    public static final String e = "NotificationCenter";
    public final ArrayMap a;
    public final ArrayMap b;
    public final Object c;
    public Handler d;

    public static class b {
        public static final e0b a = new e0b();

        private b() {
        }
    }

    public class c implements Runnable {
        public Object a;
        public String b;
        public Object c;
        public List d;

        public c(Object obj, String str, Object obj2, List list) {
            this.a = obj;
            this.b = str;
            this.c = obj2;
            this.d = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            e0b.this.b(this.a, this.b, this.c, this.d);
        }
    }

    private List createCopyOfContentsRemoveWeakRefs(Collection collection) {
        if (collection == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof p0d) {
                p0d p0dVar = (p0d) next;
                if (p0dVar.getProxiedSubscriber() == null) {
                    c(p0dVar, it);
                } else {
                    arrayList.add(p0dVar);
                }
            } else if (next instanceof WeakReference) {
                Object obj = ((WeakReference) next).get();
                if (obj == null) {
                    it.remove();
                } else {
                    arrayList.add(obj);
                }
            } else {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static e0b defaultCenter() {
        return b.a;
    }

    private boolean removeFromSetResolveWeakReferences(ArrayMap arrayMap, Object obj, Object obj2) {
        List list = (List) arrayMap.get(obj);
        if (list == null) {
            return false;
        }
        if (list.remove(obj2)) {
            boolean z = obj2 instanceof WeakReference;
            if (obj2 instanceof p0d) {
                ((p0d) obj2).proxyUnsubscribed();
            }
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (next instanceof p0d) {
                p0d p0dVar = (p0d) next;
                Object proxiedSubscriber = p0dVar.getProxiedSubscriber();
                if (proxiedSubscriber == obj2) {
                    c(p0dVar, it);
                    return true;
                }
                next = proxiedSubscriber;
            }
            if (next instanceof WeakReference) {
                Object obj3 = ((WeakReference) next).get();
                if (obj3 == null) {
                    it.remove();
                    return true;
                }
                if (obj3 == obj2) {
                    it.remove();
                    return true;
                }
                if (obj3 instanceof p0d) {
                    p0d p0dVar2 = (p0d) obj3;
                    if (p0dVar2.getProxiedSubscriber() == obj2) {
                        c(p0dVar2, it);
                        return true;
                    }
                } else {
                    continue;
                }
            }
        }
        return false;
    }

    private void unsubscribeAllInMap(ArrayMap arrayMap) {
        synchronized (this.c) {
            try {
                for (Object obj : arrayMap.keySet()) {
                    List list = (List) arrayMap.get(obj);
                    while (!list.isEmpty()) {
                        e(obj, arrayMap, list.get(0));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Object a(Iterator it, Object obj) {
        if (obj instanceof WeakReference) {
            Object obj2 = ((WeakReference) obj).get();
            if (obj2 != null) {
                return obj2;
            }
            it.remove();
            return obj2;
        }
        if (!(obj instanceof p0d)) {
            return obj;
        }
        p0d p0dVar = (p0d) obj;
        Object proxiedSubscriber = p0dVar.getProxiedSubscriber();
        if (proxiedSubscriber != null) {
            c(p0dVar, it);
        }
        return proxiedSubscriber;
    }

    public void b(Object obj, String str, Object obj2, List list) {
        if (obj == null && str == null) {
            throw new IllegalArgumentException("Can't publish to null topic/event.");
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            Object obj3 = list.get(i);
            if (obj != null) {
                try {
                    ((nof) obj3).onEvent(obj);
                } catch (Throwable unused) {
                }
            } else {
                ((efg) obj3).onEvent(str, obj2);
            }
        }
    }

    public void c(p0d p0dVar, Iterator it) {
        it.remove();
        p0dVar.proxyUnsubscribed();
    }

    public void clearAllSubscribers() {
        synchronized (this.c) {
            unsubscribeAllInMap(this.a);
            unsubscribeAllInMap(this.b);
        }
    }

    public boolean d(Object obj, ArrayMap<Object, Object> arrayMap, Object obj2) {
        boolean z;
        boolean z2;
        if (obj == null) {
            throw new IllegalArgumentException("Can't subscribe to null.");
        }
        if (obj2 == null) {
            throw new IllegalArgumentException("Can't subscribe null subscriber to " + obj);
        }
        boolean z3 = obj2 instanceof WeakReference;
        Object proxiedSubscriber = z3 ? ((WeakReference) obj2).get() : obj2;
        boolean z4 = false;
        if (obj2 instanceof p0d) {
            p0d p0dVar = (p0d) obj2;
            z = p0dVar.getReferenceStrength() == 1;
            if (z) {
                proxiedSubscriber = p0dVar.getProxiedSubscriber();
            }
        } else {
            z = false;
        }
        if (z3 && z) {
            throw new IllegalArgumentException("ProxySubscribers should always be subscribed strongly.");
        }
        if (proxiedSubscriber == null) {
            return false;
        }
        synchronized (this.c) {
            try {
                List arrayList = (List) arrayMap.get(obj);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    arrayMap.put(obj, arrayList);
                } else {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (proxiedSubscriber.equals(a(it, it.next()))) {
                            it.remove();
                            z4 = true;
                        }
                    }
                }
                arrayList.add(obj2);
                z2 = !z4;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    public boolean e(Object obj, ArrayMap arrayMap, Object obj2) {
        boolean zRemoveFromSetResolveWeakReferences;
        if (obj == null) {
            throw new IllegalArgumentException("Can't unsubscribe to null.");
        }
        if (obj2 != null) {
            synchronized (this.c) {
                zRemoveFromSetResolveWeakReferences = removeFromSetResolveWeakReferences(arrayMap, obj, obj2);
            }
            return zRemoveFromSetResolveWeakReferences;
        }
        throw new IllegalArgumentException("Can't unsubscribe null subscriber to " + obj);
    }

    public <T> List<T> getSubscribers(Class<T> cls) {
        List<T> subscribersToClass;
        synchronized (this.c) {
            subscribersToClass = getSubscribersToClass(cls);
        }
        return subscribersToClass;
    }

    public <T> List<T> getSubscribersToClass(Class<T> cls) {
        ArrayMap arrayMap = this.b;
        ArrayList arrayList = null;
        for (Class cls2 : arrayMap.keySet()) {
            if (cls2.isAssignableFrom(cls)) {
                Collection collection = (Collection) arrayMap.get(cls2);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.addAll(createCopyOfContentsRemoveWeakRefs(collection));
            }
        }
        return arrayList;
    }

    public <T> List<T> getSubscribersToTopic(String str) {
        List<T> subscribers;
        synchronized (this.c) {
            subscribers = getSubscribers(str, this.a);
        }
        return subscribers;
    }

    public void publish(Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("Cannot publish null event.");
        }
        this.d.post(new c(obj, null, null, getSubscribers(obj.getClass())));
    }

    public void setLooper(Looper looper) {
        if (looper == null) {
            looper = Looper.getMainLooper();
        }
        if (this.d.getLooper() == looper) {
            return;
        }
        this.d = new Handler(looper);
    }

    public boolean subscribeStrongly(Class cls, nof nofVar) {
        if (nofVar != null) {
            return d(cls, this.b, nofVar);
        }
        throw new IllegalArgumentException("Subscriber cannot be null.");
    }

    public boolean subscriber(Class cls, nof nofVar) {
        if (cls == null) {
            throw new IllegalArgumentException("Event class must not be null");
        }
        if (nofVar != null) {
            return d(cls, this.b, new WeakReference(nofVar));
        }
        throw new IllegalArgumentException("Event subscriber must not be null");
    }

    public boolean unsubscribe(Class cls, nof nofVar) {
        return e(cls, this.b, nofVar);
    }

    private e0b() {
        this.a = new ArrayMap();
        this.b = new ArrayMap();
        this.c = new Object();
        this.d = new Handler(Looper.getMainLooper());
    }

    public boolean unsubscribe(String str, efg efgVar) {
        return e(str, this.a, efgVar);
    }

    public void publish(String str, Object obj) {
        this.d.post(new c(null, str, obj, getSubscribersToTopic(str)));
    }

    private List getSubscribers(Object obj, ArrayMap arrayMap) {
        return createCopyOfContentsRemoveWeakRefs((List) arrayMap.get(obj));
    }

    public boolean subscriber(String str, efg efgVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Topic must not be null or empty");
        }
        if (efgVar != null) {
            return d(str, this.a, new WeakReference(efgVar));
        }
        throw new IllegalArgumentException("Event subscriber must not be null");
    }
}
