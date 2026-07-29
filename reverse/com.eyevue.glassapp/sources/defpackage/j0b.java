package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public enum j0b {
    COMPLETE;

    public static final class a implements Serializable {
        private static final long serialVersionUID = -7482590109178395495L;
        public final p84 a;

        public a(p84 p84Var) {
            this.a = p84Var;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.a + "]";
        }
    }

    public static final class b implements Serializable {
        private static final long serialVersionUID = -8759979445933046293L;
        public final Throwable a;

        public b(Throwable th) {
            this.a = th;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return d3b.equals(this.a, ((b) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.a + "]";
        }
    }

    public static final class c implements Serializable {
        private static final long serialVersionUID = -1322257508628817540L;
        public final vof a;

        public c(vof vofVar) {
            this.a = vofVar;
        }

        public String toString() {
            return "NotificationLite.Subscription[" + this.a + "]";
        }
    }

    public static <T> boolean accept(Object obj, oof<? super T> oofVar) {
        if (obj == COMPLETE) {
            oofVar.onComplete();
            return true;
        }
        if (obj instanceof b) {
            oofVar.onError(((b) obj).a);
            return true;
        }
        oofVar.onNext(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, oof<? super T> oofVar) {
        if (obj == COMPLETE) {
            oofVar.onComplete();
            return true;
        }
        if (obj instanceof b) {
            oofVar.onError(((b) obj).a);
            return true;
        }
        if (obj instanceof c) {
            oofVar.onSubscribe(((c) obj).a);
            return false;
        }
        oofVar.onNext(obj);
        return false;
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object disposable(p84 p84Var) {
        return new a(p84Var);
    }

    public static Object error(Throwable th) {
        return new b(th);
    }

    public static p84 getDisposable(Object obj) {
        return ((a) obj).a;
    }

    public static Throwable getError(Object obj) {
        return ((b) obj).a;
    }

    public static vof getSubscription(Object obj) {
        return ((c) obj).a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T getValue(Object obj) {
        return obj;
    }

    public static boolean isComplete(Object obj) {
        return obj == COMPLETE;
    }

    public static boolean isDisposable(Object obj) {
        return obj instanceof a;
    }

    public static boolean isError(Object obj) {
        return obj instanceof b;
    }

    public static boolean isSubscription(Object obj) {
        return obj instanceof c;
    }

    public static <T> Object next(T t) {
        return t;
    }

    public static Object subscription(vof vofVar) {
        return new c(vofVar);
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }

    public static <T> boolean accept(Object obj, vgb<? super T> vgbVar) {
        if (obj == COMPLETE) {
            vgbVar.onComplete();
            return true;
        }
        if (obj instanceof b) {
            vgbVar.onError(((b) obj).a);
            return true;
        }
        vgbVar.onNext(obj);
        return false;
    }

    public static <T> boolean acceptFull(Object obj, vgb<? super T> vgbVar) {
        if (obj == COMPLETE) {
            vgbVar.onComplete();
            return true;
        }
        if (obj instanceof b) {
            vgbVar.onError(((b) obj).a);
            return true;
        }
        if (obj instanceof a) {
            vgbVar.onSubscribe(((a) obj).a);
            return false;
        }
        vgbVar.onNext(obj);
        return false;
    }
}
