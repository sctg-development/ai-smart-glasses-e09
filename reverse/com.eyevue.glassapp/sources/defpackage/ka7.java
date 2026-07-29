package defpackage;

import android.text.TextUtils;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public interface ka7 extends hg3 {

    @f4h
    public static final rqc<String> a = new rqc() { // from class: ja7
        @Override // defpackage.rqc
        public final boolean apply(Object obj) {
            return ka7.lambda$static$0((String) obj);
        }
    };

    @f4h
    public static abstract class a implements c {
        public final g a = new g();

        public abstract ka7 a(g gVar);

        @Override // ka7.c
        @vn1
        public final c setDefaultRequestProperties(Map<String, String> map) {
            this.a.clearAndSet(map);
            return this;
        }

        @Override // ka7.c, hg3.a
        public final ka7 createDataSource() {
            return a(this.a);
        }
    }

    public static final class b extends d {
        @f4h
        public b(IOException iOException, qg3 qg3Var) {
            super("Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted", iOException, qg3Var, hhc.s1, 1);
        }
    }

    public interface c extends hg3.a {
        @Override // hg3.a
        @f4h
        ka7 createDataSource();

        @f4h
        c setDefaultRequestProperties(Map<String, String> map);
    }

    public static class d extends ng3 {
        public static final int e = 1;
        public static final int f = 2;
        public static final int m = 3;

        @f4h
        public final qg3 c;
        public final int d;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface a {
        }

        @f4h
        @Deprecated
        public d(qg3 qg3Var, int i) {
            this(qg3Var, 2000, i);
        }

        private static int assignErrorCode(int i, int i2) {
            if (i == 2000 && i2 == 1) {
                return 2001;
            }
            return i;
        }

        @f4h
        public static d createForIOException(IOException iOException, qg3 qg3Var, int i) {
            int i2;
            String message = iOException.getMessage();
            if (iOException instanceof SocketTimeoutException) {
                i2 = hhc.n1;
            } else if (iOException instanceof InterruptedIOException) {
                i2 = 1004;
            } else {
                i2 = (message == null || !e80.toLowerCase(message).matches("cleartext.*not permitted.*")) ? 2001 : 2007;
            }
            return i2 == 2007 ? new b(iOException, qg3Var) : new d(iOException, qg3Var, i2, i);
        }

        @f4h
        public d(qg3 qg3Var, int i, int i2) {
            super(assignErrorCode(i, i2));
            this.c = qg3Var;
            this.d = i2;
        }

        @f4h
        @Deprecated
        public d(String str, qg3 qg3Var, int i) {
            this(str, qg3Var, 2000, i);
        }

        @f4h
        public d(String str, qg3 qg3Var, int i, int i2) {
            super(str, assignErrorCode(i, i2));
            this.c = qg3Var;
            this.d = i2;
        }

        @f4h
        @Deprecated
        public d(IOException iOException, qg3 qg3Var, int i) {
            this(iOException, qg3Var, 2000, i);
        }

        @f4h
        public d(IOException iOException, qg3 qg3Var, int i, int i2) {
            super(iOException, assignErrorCode(i, i2));
            this.c = qg3Var;
            this.d = i2;
        }

        @f4h
        @Deprecated
        public d(String str, IOException iOException, qg3 qg3Var, int i) {
            this(str, iOException, qg3Var, 2000, i);
        }

        @f4h
        public d(String str, @l1b IOException iOException, qg3 qg3Var, int i, int i2) {
            super(str, iOException, assignErrorCode(i, i2));
            this.c = qg3Var;
            this.d = i2;
        }
    }

    public static final class e extends d {
        public final String C;

        @f4h
        public e(String str, qg3 qg3Var) {
            super("Invalid content type: " + str, qg3Var, hhc.o1, 1);
            this.C = str;
        }
    }

    public static final class f extends d {
        public final int C;

        @l1b
        public final String F;

        @f4h
        public final Map<String, List<String>> H;
        public final byte[] L;

        @f4h
        public f(int i, @l1b String str, @l1b IOException iOException, Map<String, List<String>> map, qg3 qg3Var, byte[] bArr) {
            super("Response code: " + i, iOException, qg3Var, hhc.p1, 1);
            this.C = i;
            this.F = str;
            this.H = map;
            this.L = bArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ boolean lambda$static$0(String str) {
        if (str == null) {
            return false;
        }
        String lowerCase = e80.toLowerCase(str);
        if (TextUtils.isEmpty(lowerCase)) {
            return false;
        }
        return ((lowerCase.contains("text") && !lowerCase.contains(hfa.p0)) || lowerCase.contains("html") || lowerCase.contains("xml")) ? false : true;
    }

    @f4h
    void clearAllRequestProperties();

    @f4h
    void clearRequestProperty(String str);

    @f4h
    void close() throws d;

    @f4h
    int getResponseCode();

    @f4h
    Map<String, List<String>> getResponseHeaders();

    @f4h
    long open(qg3 qg3Var) throws d;

    @f4h
    int read(byte[] bArr, int i, int i2) throws d;

    @f4h
    void setRequestProperty(String str, String str2);

    @f4h
    public static final class g {
        public final Map<String, String> a = new HashMap();

        @l1b
        public Map<String, String> b;

        public synchronized void clear() {
            this.b = null;
            this.a.clear();
        }

        public synchronized void clearAndSet(Map<String, String> map) {
            this.b = null;
            this.a.clear();
            this.a.putAll(map);
        }

        public synchronized Map<String, String> getSnapshot() {
            try {
                if (this.b == null) {
                    this.b = Collections.unmodifiableMap(new HashMap(this.a));
                }
            } catch (Throwable th) {
                throw th;
            }
            return this.b;
        }

        public synchronized void remove(String str) {
            this.b = null;
            this.a.remove(str);
        }

        public synchronized void set(String str, String str2) {
            this.b = null;
            this.a.put(str, str2);
        }

        public synchronized void set(Map<String, String> map) {
            this.b = null;
            this.a.putAll(map);
        }
    }
}
