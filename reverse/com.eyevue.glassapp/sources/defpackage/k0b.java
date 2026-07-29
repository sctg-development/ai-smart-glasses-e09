package defpackage;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public enum k0b {
    COMPLETE;

    public static final class a implements Serializable {
        private static final long serialVersionUID = -7482590109178395495L;
        public final o84 a;

        public a(o84 d) {
            this.a = d;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.a + "]";
        }
    }

    public static final class b implements Serializable {
        private static final long serialVersionUID = -8759979445933046293L;
        public final Throwable a;

        public b(Throwable e) {
            this.a = e;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return Objects.equals(this.a, ((b) obj).a);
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

        public c(vof s) {
            this.a = s;
        }

        public String toString() {
            return "NotificationLite.Subscription[" + this.a + "]";
        }
    }

    public static <T> boolean accept(Object o, oof<? super T> s) {
        if (o == COMPLETE) {
            s.onComplete();
            return true;
        }
        if (o instanceof b) {
            s.onError(((b) o).a);
            return true;
        }
        s.onNext(o);
        return false;
    }

    public static <T> boolean acceptFull(Object o, oof<? super T> s) {
        if (o == COMPLETE) {
            s.onComplete();
            return true;
        }
        if (o instanceof b) {
            s.onError(((b) o).a);
            return true;
        }
        if (o instanceof c) {
            s.onSubscribe(((c) o).a);
            return false;
        }
        s.onNext(o);
        return false;
    }

    public static Object complete() {
        return COMPLETE;
    }

    public static Object disposable(o84 d) {
        return new a(d);
    }

    public static Object error(Throwable e) {
        return new b(e);
    }

    public static o84 getDisposable(Object o) {
        return ((a) o).a;
    }

    public static Throwable getError(Object o) {
        return ((b) o).a;
    }

    public static vof getSubscription(Object o) {
        return ((c) o).a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T getValue(Object o) {
        return o;
    }

    public static boolean isComplete(Object o) {
        return o == COMPLETE;
    }

    public static boolean isDisposable(Object o) {
        return o instanceof a;
    }

    public static boolean isError(Object o) {
        return o instanceof b;
    }

    public static boolean isSubscription(Object o) {
        return o instanceof c;
    }

    public static <T> Object next(T value) {
        return value;
    }

    public static Object subscription(vof s) {
        return new c(s);
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }

    public static <T> boolean accept(Object o, wgb<? super T> observer) {
        if (o == COMPLETE) {
            observer.onComplete();
            return true;
        }
        if (o instanceof b) {
            observer.onError(((b) o).a);
            return true;
        }
        observer.onNext(o);
        return false;
    }

    public static <T> boolean acceptFull(Object o, wgb<? super T> observer) {
        if (o == COMPLETE) {
            observer.onComplete();
            return true;
        }
        if (o instanceof b) {
            observer.onError(((b) o).a);
            return true;
        }
        if (o instanceof a) {
            observer.onSubscribe(((a) o).a);
            return false;
        }
        observer.onNext(o);
        return false;
    }
}
