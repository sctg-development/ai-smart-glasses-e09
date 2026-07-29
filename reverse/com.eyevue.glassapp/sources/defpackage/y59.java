package defpackage;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.arthenica.ffmpegkit.MediaInformation;
import com.blankj.utilcode.util.f;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public abstract class y59 {

    @dza
    public static final b d = new b(null);

    @dza
    public static final ConcurrentHashMap<String, y59> e = new ConcurrentHashMap<>();

    @dza
    public final String a;
    public boolean b;

    @dza
    public d c;

    @p9f({"SMAP\nLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Logger.kt\ncom/google/firebase/logger/Logger$AndroidLogger\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1#2:197\n*E\n"})
    public static final class a extends y59 {

        /* JADX INFO: renamed from: y59$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0789a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[d.values().length];
                try {
                    iArr[d.VERBOSE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[d.DEBUG.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[d.INFO.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[d.WARN.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[d.ERROR.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@dza String str, boolean z, @dza d dVar) {
            super(str, z, dVar, null);
            t08.checkNotNullParameter(str, "tag");
            t08.checkNotNullParameter(dVar, "minLevel");
        }

        @Override // defpackage.y59
        public int log(@dza d dVar, @dza String str, @dza Object[] objArr, @k1b Throwable th) {
            t08.checkNotNullParameter(dVar, FirebaseAnalytics.d.t);
            t08.checkNotNullParameter(str, MediaInformation.KEY_FORMAT_PROPERTIES);
            t08.checkNotNullParameter(objArr, f.y);
            if (objArr.length != 0) {
                yjf yjfVar = yjf.a;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                str = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                t08.checkNotNullExpressionValue(str, "format(...)");
            }
            int i = C0789a.a[dVar.ordinal()];
            if (i == 1) {
                String tag = getTag();
                return th != null ? Log.v(tag, str, th) : Log.v(tag, str);
            }
            if (i == 2) {
                String tag2 = getTag();
                return th != null ? Log.d(tag2, str, th) : Log.d(tag2, str);
            }
            if (i == 3) {
                String tag3 = getTag();
                return th != null ? Log.i(tag3, str, th) : Log.i(tag3, str);
            }
            if (i == 4) {
                String tag4 = getTag();
                return th != null ? Log.w(tag4, str, th) : Log.w(tag4, str);
            }
            if (i != 5) {
                throw new ixa();
            }
            String tag5 = getTag();
            return th != null ? Log.e(tag5, str, th) : Log.e(tag5, str);
        }
    }

    @p9f({"SMAP\nLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Logger.kt\ncom/google/firebase/logger/Logger$Companion\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n72#2,2:197\n1#3:199\n*S KotlinDebug\n*F\n+ 1 Logger.kt\ncom/google/firebase/logger/Logger$Companion\n*L\n180#1:197,2\n180#1:199\n*E\n"})
    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        public static /* synthetic */ y59 getLogger$default(b bVar, String str, boolean z, d dVar, int i, Object obj) {
            if ((i & 2) != 0) {
                z = true;
            }
            if ((i & 4) != 0) {
                dVar = d.INFO;
            }
            return bVar.getLogger(str, z, dVar);
        }

        public static /* synthetic */ c setupFakeLogger$default(b bVar, String str, boolean z, d dVar, int i, Object obj) {
            if ((i & 2) != 0) {
                z = true;
            }
            if ((i & 4) != 0) {
                dVar = d.DEBUG;
            }
            return bVar.setupFakeLogger(str, z, dVar);
        }

        @lb8
        @dza
        public final y59 getLogger(@dza String str, boolean z, @dza d dVar) {
            Object objPutIfAbsent;
            t08.checkNotNullParameter(str, "tag");
            t08.checkNotNullParameter(dVar, "minLevel");
            ConcurrentHashMap concurrentHashMap = y59.e;
            Object aVar = concurrentHashMap.get(str);
            if (aVar == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str, (aVar = new a(str, z, dVar)))) != null) {
                aVar = objPutIfAbsent;
            }
            t08.checkNotNullExpressionValue(aVar, "getOrPut(...)");
            return (y59) aVar;
        }

        @lb8
        @dza
        @mkh
        public final c setupFakeLogger(@dza String str, boolean z, @dza d dVar) {
            t08.checkNotNullParameter(str, "tag");
            t08.checkNotNullParameter(dVar, "minLevel");
            c cVar = new c(str, z, dVar);
            y59.e.put(str, cVar);
            return cVar;
        }

        private b() {
        }
    }

    @p9f({"SMAP\nLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Logger.kt\ncom/google/firebase/logger/Logger$FakeLogger\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1755#2,3:197\n1755#2,3:200\n1#3:203\n*S KotlinDebug\n*F\n+ 1 Logger.kt\ncom/google/firebase/logger/Logger$FakeLogger\n*L\n144#1:197,3\n148#1:200,3\n*E\n"})
    @mkh
    public static final class c extends y59 {

        @dza
        public final List<String> f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@dza String str, boolean z, @dza d dVar) {
            super(str, z, dVar, null);
            t08.checkNotNullParameter(str, "tag");
            t08.checkNotNullParameter(dVar, "minLevel");
            this.f = new ArrayList();
        }

        private final String toLogMessage(d dVar, String str, Object[] objArr, Throwable th) {
            if (objArr.length != 0) {
                yjf yjfVar = yjf.a;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                str = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
                t08.checkNotNullExpressionValue(str, "format(...)");
            }
            if (th != null) {
                String str2 = dVar + ' ' + str + ' ' + Log.getStackTraceString(th);
                if (str2 != null) {
                    return str2;
                }
            }
            return dVar + ' ' + str;
        }

        @mkh
        public final void clearLogMessages() {
            this.f.clear();
        }

        @mkh
        public final boolean hasLogMessage(@dza String str) {
            t08.checkNotNullParameter(str, ax4.h);
            List<String> list = this.f;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (zlf.contains$default((CharSequence) it.next(), (CharSequence) str, false, 2, (Object) null)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @mkh
        public final boolean hasLogMessageThat(@dza gm6<? super String, Boolean> gm6Var) {
            t08.checkNotNullParameter(gm6Var, "predicate");
            List<String> list = this.f;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (gm6Var.invoke(it.next()).booleanValue()) {
                    return true;
                }
            }
            return false;
        }

        @Override // defpackage.y59
        public int log(@dza d dVar, @dza String str, @dza Object[] objArr, @k1b Throwable th) {
            t08.checkNotNullParameter(dVar, FirebaseAnalytics.d.t);
            t08.checkNotNullParameter(str, MediaInformation.KEY_FORMAT_PROPERTIES);
            t08.checkNotNullParameter(objArr, f.y);
            String logMessage = toLogMessage(dVar, str, objArr, th);
            System.out.println((Object) ("Log: " + logMessage));
            this.f.add(logMessage);
            return logMessage.length();
        }
    }

    public enum d {
        VERBOSE(2),
        DEBUG(3),
        INFO(4),
        WARN(5),
        ERROR(6);

        public static final /* synthetic */ qv4 C = sv4.enumEntries(values());
        public final int a;

        d(int i) {
            this.a = i;
        }

        @dza
        public static qv4<d> getEntries() {
            return C;
        }

        public final int getPriority$com_google_firebase_firebase_common() {
            return this.a;
        }
    }

    public /* synthetic */ y59(String str, boolean z, d dVar, oo3 oo3Var) {
        this(str, z, dVar);
    }

    public static /* synthetic */ int a(y59 y59Var, d dVar, String str, Object[] objArr, Throwable th, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logIfAble");
        }
        if ((i & 4) != 0) {
            objArr = new Object[0];
        }
        return y59Var.logIfAble(dVar, str, objArr, th);
    }

    public static /* synthetic */ int debug$default(y59 y59Var, String str, Object[] objArr, Throwable th, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: debug");
        }
        if ((i & 4) != 0) {
            th = null;
        }
        return y59Var.debug(str, objArr, th);
    }

    public static /* synthetic */ int error$default(y59 y59Var, String str, Object[] objArr, Throwable th, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: error");
        }
        if ((i & 4) != 0) {
            th = null;
        }
        return y59Var.error(str, objArr, th);
    }

    @lb8
    @dza
    public static final y59 getLogger(@dza String str, boolean z, @dza d dVar) {
        return d.getLogger(str, z, dVar);
    }

    public static /* synthetic */ int info$default(y59 y59Var, String str, Object[] objArr, Throwable th, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: info");
        }
        if ((i & 4) != 0) {
            th = null;
        }
        return y59Var.info(str, objArr, th);
    }

    private final int logIfAble(d dVar, String str, Object[] objArr, Throwable th) {
        if (!this.b || (this.c.getPriority$com_google_firebase_firebase_common() > dVar.getPriority$com_google_firebase_firebase_common() && !Log.isLoggable(this.a, dVar.getPriority$com_google_firebase_firebase_common()))) {
            return 0;
        }
        return log(dVar, str, objArr, th);
    }

    @lb8
    @dza
    @mkh
    public static final c setupFakeLogger(@dza String str, boolean z, @dza d dVar) {
        return d.setupFakeLogger(str, z, dVar);
    }

    public static /* synthetic */ int verbose$default(y59 y59Var, String str, Object[] objArr, Throwable th, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: verbose");
        }
        if ((i & 4) != 0) {
            th = null;
        }
        return y59Var.verbose(str, objArr, th);
    }

    public static /* synthetic */ int warn$default(y59 y59Var, String str, Object[] objArr, Throwable th, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: warn");
        }
        if ((i & 4) != 0) {
            th = null;
        }
        return y59Var.warn(str, objArr, th);
    }

    @gb8
    public final int debug(@dza String str) {
        t08.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        return debug$default(this, str, null, 2, null);
    }

    @gb8
    public final int error(@dza String str) {
        t08.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        return error$default(this, str, null, 2, null);
    }

    public final boolean getEnabled() {
        return this.b;
    }

    @dza
    public final d getMinLevel() {
        return this.c;
    }

    @dza
    public final String getTag() {
        return this.a;
    }

    @gb8
    public final int info(@dza String str) {
        t08.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        return info$default(this, str, null, 2, null);
    }

    public abstract int log(@dza d dVar, @dza String str, @dza Object[] objArr, @k1b Throwable th);

    public final void setEnabled(boolean z) {
        this.b = z;
    }

    public final void setMinLevel(@dza d dVar) {
        t08.checkNotNullParameter(dVar, "<set-?>");
        this.c = dVar;
    }

    @gb8
    public final int verbose(@dza String str) {
        t08.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        return verbose$default(this, str, null, 2, null);
    }

    @gb8
    public final int warn(@dza String str) {
        t08.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        return warn$default(this, str, null, 2, null);
    }

    private y59(String str, boolean z, d dVar) {
        this.a = str;
        this.b = z;
        this.c = dVar;
    }

    public static /* synthetic */ int debug$default(y59 y59Var, String str, Throwable th, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: debug");
        }
        if ((i & 2) != 0) {
            th = null;
        }
        return y59Var.debug(str, th);
    }

    public static /* synthetic */ int error$default(y59 y59Var, String str, Throwable th, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: error");
        }
        if ((i & 2) != 0) {
            th = null;
        }
        return y59Var.error(str, th);
    }

    public static /* synthetic */ int info$default(y59 y59Var, String str, Throwable th, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: info");
        }
        if ((i & 2) != 0) {
            th = null;
        }
        return y59Var.info(str, th);
    }

    public static /* synthetic */ int verbose$default(y59 y59Var, String str, Throwable th, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: verbose");
        }
        if ((i & 2) != 0) {
            th = null;
        }
        return y59Var.verbose(str, th);
    }

    public static /* synthetic */ int warn$default(y59 y59Var, String str, Throwable th, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: warn");
        }
        if ((i & 2) != 0) {
            th = null;
        }
        return y59Var.warn(str, th);
    }

    @gb8
    public final int debug(@dza String str, @dza Object... objArr) {
        t08.checkNotNullParameter(str, MediaInformation.KEY_FORMAT_PROPERTIES);
        t08.checkNotNullParameter(objArr, f.y);
        return debug$default(this, str, objArr, null, 4, null);
    }

    @gb8
    public final int error(@dza String str, @dza Object... objArr) {
        t08.checkNotNullParameter(str, MediaInformation.KEY_FORMAT_PROPERTIES);
        t08.checkNotNullParameter(objArr, f.y);
        return error$default(this, str, objArr, null, 4, null);
    }

    @gb8
    public final int info(@dza String str, @dza Object... objArr) {
        t08.checkNotNullParameter(str, MediaInformation.KEY_FORMAT_PROPERTIES);
        t08.checkNotNullParameter(objArr, f.y);
        return info$default(this, str, objArr, null, 4, null);
    }

    @gb8
    public final int verbose(@dza String str, @dza Object... objArr) {
        t08.checkNotNullParameter(str, MediaInformation.KEY_FORMAT_PROPERTIES);
        t08.checkNotNullParameter(objArr, f.y);
        return verbose$default(this, str, objArr, null, 4, null);
    }

    @gb8
    public final int warn(@dza String str, @dza Object... objArr) {
        t08.checkNotNullParameter(str, MediaInformation.KEY_FORMAT_PROPERTIES);
        t08.checkNotNullParameter(objArr, f.y);
        return warn$default(this, str, objArr, null, 4, null);
    }

    @gb8
    public final int debug(@dza String str, @dza Object[] objArr, @k1b Throwable th) {
        t08.checkNotNullParameter(str, MediaInformation.KEY_FORMAT_PROPERTIES);
        t08.checkNotNullParameter(objArr, f.y);
        return logIfAble(d.DEBUG, str, objArr, th);
    }

    @gb8
    public final int error(@dza String str, @dza Object[] objArr, @k1b Throwable th) {
        t08.checkNotNullParameter(str, MediaInformation.KEY_FORMAT_PROPERTIES);
        t08.checkNotNullParameter(objArr, f.y);
        return logIfAble(d.ERROR, str, objArr, th);
    }

    @gb8
    public final int info(@dza String str, @dza Object[] objArr, @k1b Throwable th) {
        t08.checkNotNullParameter(str, MediaInformation.KEY_FORMAT_PROPERTIES);
        t08.checkNotNullParameter(objArr, f.y);
        return logIfAble(d.INFO, str, objArr, th);
    }

    @gb8
    public final int verbose(@dza String str, @dza Object[] objArr, @k1b Throwable th) {
        t08.checkNotNullParameter(str, MediaInformation.KEY_FORMAT_PROPERTIES);
        t08.checkNotNullParameter(objArr, f.y);
        return logIfAble(d.VERBOSE, str, objArr, th);
    }

    @gb8
    public final int warn(@dza String str, @dza Object[] objArr, @k1b Throwable th) {
        t08.checkNotNullParameter(str, MediaInformation.KEY_FORMAT_PROPERTIES);
        t08.checkNotNullParameter(objArr, f.y);
        return logIfAble(d.WARN, str, objArr, th);
    }

    @gb8
    public final int debug(@dza String str, @k1b Throwable th) {
        t08.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        return a(this, d.DEBUG, str, null, th, 4, null);
    }

    @gb8
    public final int error(@dza String str, @k1b Throwable th) {
        t08.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        return a(this, d.ERROR, str, null, th, 4, null);
    }

    @gb8
    public final int info(@dza String str, @k1b Throwable th) {
        t08.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        return a(this, d.INFO, str, null, th, 4, null);
    }

    @gb8
    public final int verbose(@dza String str, @k1b Throwable th) {
        t08.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        return a(this, d.VERBOSE, str, null, th, 4, null);
    }

    @gb8
    public final int warn(@dza String str, @k1b Throwable th) {
        t08.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        return a(this, d.WARN, str, null, th, 4, null);
    }
}
