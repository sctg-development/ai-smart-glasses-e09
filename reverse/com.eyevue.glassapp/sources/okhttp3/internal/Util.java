package okhttp3.internal;

import com.arthenica.ffmpegkit.MediaInformation;
import com.blankj.utilcode.util.f;
import defpackage.a80;
import defpackage.cb8;
import defpackage.d92;
import defpackage.dm6;
import defpackage.dza;
import defpackage.fb8;
import defpackage.g2;
import defpackage.g32;
import defpackage.gm6;
import defpackage.h60;
import defpackage.j9h;
import defpackage.k1b;
import defpackage.kug;
import defpackage.lu7;
import defpackage.mb7;
import defpackage.med;
import defpackage.pg9;
import defpackage.rz4;
import defpackage.t08;
import defpackage.t82;
import defpackage.tu1;
import defpackage.u1h;
import defpackage.u82;
import defpackage.ulf;
import defpackage.ut7;
import defpackage.wp7;
import defpackage.x8h;
import defpackage.y6d;
import defpackage.yjf;
import defpackage.zlf;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.Util;
import okhttp3.internal.http2.Header;
import okhttp3.internal.io.FileSystem;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.Options;
import okio.Sink;
import okio.Source;

/* JADX INFO: loaded from: classes7.dex */
@fb8(name = x8h.h)
public final class Util {

    @dza
    @cb8
    public static final byte[] EMPTY_BYTE_ARRAY;

    @dza
    @cb8
    public static final Headers EMPTY_HEADERS = Headers.Companion.of(new String[0]);

    @dza
    @cb8
    public static final RequestBody EMPTY_REQUEST;

    @dza
    @cb8
    public static final ResponseBody EMPTY_RESPONSE;

    @dza
    private static final Options UNICODE_BOMS;

    @dza
    @cb8
    public static final TimeZone UTC;

    @dza
    private static final med VERIFY_AS_IP_ADDRESS;

    @cb8
    public static final boolean assertionsEnabled;

    @dza
    @cb8
    public static final String okHttpName;

    @dza
    public static final String userAgent = "okhttp/4.11.0";

    static {
        byte[] bArr = new byte[0];
        EMPTY_BYTE_ARRAY = bArr;
        EMPTY_RESPONSE = ResponseBody.Companion.create$default(ResponseBody.Companion, bArr, (MediaType) null, 1, (Object) null);
        EMPTY_REQUEST = RequestBody.Companion.create$default(RequestBody.Companion, bArr, (MediaType) null, 0, 0, 7, (Object) null);
        Options.Companion companion = Options.Companion;
        ByteString.Companion companion2 = ByteString.Companion;
        UNICODE_BOMS = companion.of(companion2.decodeHex("efbbbf"), companion2.decodeHex("feff"), companion2.decodeHex("fffe"), companion2.decodeHex("0000ffff"), companion2.decodeHex("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        t08.checkNotNull(timeZone);
        UTC = timeZone;
        VERIFY_AS_IP_ADDRESS = new med("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        assertionsEnabled = false;
        String name = OkHttpClient.class.getName();
        t08.checkNotNullExpressionValue(name, "OkHttpClient::class.java.name");
        okHttpName = zlf.removeSuffix(zlf.removePrefix(name, (CharSequence) "okhttp3."), (CharSequence) "Client");
    }

    public static final <E> void addIfAbsent(@dza List<E> list, E e) {
        t08.checkNotNullParameter(list, "<this>");
        if (list.contains(e)) {
            return;
        }
        list.add(e);
    }

    public static final int and(byte b, int i) {
        return b & i;
    }

    @dza
    public static final EventListener.Factory asFactory(@dza final EventListener eventListener) {
        t08.checkNotNullParameter(eventListener, "<this>");
        return new EventListener.Factory() { // from class: h8h
            @Override // okhttp3.EventListener.Factory
            public final EventListener create(Call call) {
                return Util.m3745asFactory$lambda8(eventListener, call);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: asFactory$lambda-8, reason: not valid java name */
    public static final EventListener m3745asFactory$lambda8(EventListener eventListener, Call call) {
        t08.checkNotNullParameter(eventListener, "$this_asFactory");
        t08.checkNotNullParameter(call, "it");
        return eventListener;
    }

    public static final void assertThreadDoesntHoldLock(@dza Object obj) {
        t08.checkNotNullParameter(obj, "<this>");
        if (assertionsEnabled && Thread.holdsLock(obj)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + obj);
        }
    }

    public static final void assertThreadHoldsLock(@dza Object obj) {
        t08.checkNotNullParameter(obj, "<this>");
        if (!assertionsEnabled || Thread.holdsLock(obj)) {
            return;
        }
        throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + obj);
    }

    public static final boolean canParseAsIpAddress(@dza String str) {
        t08.checkNotNullParameter(str, "<this>");
        return VERIFY_AS_IP_ADDRESS.matches(str);
    }

    public static final boolean canReuseConnectionFor(@dza HttpUrl httpUrl, @dza HttpUrl httpUrl2) {
        t08.checkNotNullParameter(httpUrl, "<this>");
        t08.checkNotNullParameter(httpUrl2, "other");
        return t08.areEqual(httpUrl.host(), httpUrl2.host()) && httpUrl.port() == httpUrl2.port() && t08.areEqual(httpUrl.scheme(), httpUrl2.scheme());
    }

    public static final int checkDuration(@dza String str, long j, @k1b TimeUnit timeUnit) {
        t08.checkNotNullParameter(str, "name");
        if (j < 0) {
            throw new IllegalStateException(t08.stringPlus(str, " < 0").toString());
        }
        if (timeUnit == null) {
            throw new IllegalStateException("unit == null");
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            throw new IllegalArgumentException(t08.stringPlus(str, " too large.").toString());
        }
        if (millis != 0 || j <= 0) {
            return (int) millis;
        }
        throw new IllegalArgumentException(t08.stringPlus(str, " too small.").toString());
    }

    public static final void checkOffsetAndCount(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static final void closeQuietly(@dza Closeable closeable) {
        t08.checkNotNullParameter(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    @dza
    public static final String[] concat(@dza String[] strArr, @dza String str) {
        t08.checkNotNullParameter(strArr, "<this>");
        t08.checkNotNullParameter(str, "value");
        Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length + 1);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
        String[] strArr2 = (String[]) objArrCopyOf;
        strArr2[a80.getLastIndex(strArr2)] = str;
        return strArr2;
    }

    public static final int delimiterOffset(@dza String str, @dza String str2, int i, int i2) {
        t08.checkNotNullParameter(str, "<this>");
        t08.checkNotNullParameter(str2, "delimiters");
        while (i < i2) {
            int i3 = i + 1;
            if (zlf.contains$default((CharSequence) str2, str.charAt(i), false, 2, (Object) null)) {
                return i;
            }
            i = i3;
        }
        return i2;
    }

    public static /* synthetic */ int delimiterOffset$default(String str, String str2, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = str.length();
        }
        return delimiterOffset(str, str2, i, i2);
    }

    public static final boolean discard(@dza Source source, int i, @dza TimeUnit timeUnit) {
        t08.checkNotNullParameter(source, "<this>");
        t08.checkNotNullParameter(timeUnit, "timeUnit");
        try {
            return skipAll(source, i, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    @dza
    public static final <T> List<T> filterList(@dza Iterable<? extends T> iterable, @dza gm6<? super T, Boolean> gm6Var) {
        t08.checkNotNullParameter(iterable, "<this>");
        t08.checkNotNullParameter(gm6Var, "predicate");
        List<T> listEmptyList = t82.emptyList();
        for (T t : iterable) {
            if (gm6Var.invoke(t).booleanValue()) {
                if (listEmptyList.isEmpty()) {
                    listEmptyList = new ArrayList<>();
                }
                kug.asMutableList(listEmptyList).add(t);
            }
        }
        return listEmptyList;
    }

    @dza
    public static final String format(@dza String str, @dza Object... objArr) {
        t08.checkNotNullParameter(str, MediaInformation.KEY_FORMAT_PROPERTIES);
        t08.checkNotNullParameter(objArr, f.y);
        yjf yjfVar = yjf.a;
        Locale locale = Locale.US;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str2 = String.format(locale, str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        t08.checkNotNullExpressionValue(str2, "format(locale, format, *args)");
        return str2;
    }

    public static final boolean hasIntersection(@dza String[] strArr, @k1b String[] strArr2, @dza Comparator<? super String> comparator) {
        t08.checkNotNullParameter(strArr, "<this>");
        t08.checkNotNullParameter(comparator, "comparator");
        if (strArr.length != 0 && strArr2 != null && strArr2.length != 0) {
            int length = strArr.length;
            int i = 0;
            while (i < length) {
                String str = strArr[i];
                i++;
                Iterator it = h60.iterator(strArr2);
                while (it.hasNext()) {
                    if (comparator.compare(str, (String) it.next()) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long headersContentLength(@dza Response response) {
        t08.checkNotNullParameter(response, "<this>");
        String str = response.headers().get("Content-Length");
        if (str == null) {
            return -1L;
        }
        return toLongOrDefault(str, -1L);
    }

    public static final void ignoreIoExceptions(@dza dm6<u1h> dm6Var) {
        t08.checkNotNullParameter(dm6Var, "block");
        try {
            dm6Var.invoke();
        } catch (IOException unused) {
        }
    }

    @SafeVarargs
    @dza
    public static final <T> List<T> immutableListOf(@dza T... tArr) {
        t08.checkNotNullParameter(tArr, "elements");
        Object[] objArr = (Object[]) tArr.clone();
        List<T> listUnmodifiableList = Collections.unmodifiableList(t82.listOf(Arrays.copyOf(objArr, objArr.length)));
        t08.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return listUnmodifiableList;
    }

    public static final int indexOf(@dza String[] strArr, @dza String str, @dza Comparator<String> comparator) {
        t08.checkNotNullParameter(strArr, "<this>");
        t08.checkNotNullParameter(str, "value");
        t08.checkNotNullParameter(comparator, "comparator");
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (comparator.compare(strArr[i], str) == 0) {
                return i;
            }
        }
        return -1;
    }

    public static final int indexOfControlOrNonAscii(@dza String str) {
        t08.checkNotNullParameter(str, "<this>");
        int length = str.length();
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (t08.compare((int) cCharAt, 31) <= 0 || t08.compare((int) cCharAt, 127) >= 0) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    public static final int indexOfFirstNonAsciiWhitespace(@dza String str, int i, int i2) {
        t08.checkNotNullParameter(str, "<this>");
        while (i < i2) {
            int i3 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i = i3;
        }
        return i2;
    }

    public static /* synthetic */ int indexOfFirstNonAsciiWhitespace$default(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return indexOfFirstNonAsciiWhitespace(str, i, i2);
    }

    public static final int indexOfLastNonAsciiWhitespace(@dza String str, int i, int i2) {
        t08.checkNotNullParameter(str, "<this>");
        int i3 = i2 - 1;
        if (i <= i3) {
            while (true) {
                int i4 = i3 - 1;
                char cCharAt = str.charAt(i3);
                if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                    return i3 + 1;
                }
                if (i3 != i) {
                    i3 = i4;
                }
            }
        }
        return i;
    }

    public static /* synthetic */ int indexOfLastNonAsciiWhitespace$default(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return indexOfLastNonAsciiWhitespace(str, i, i2);
    }

    public static final int indexOfNonWhitespace(@dza String str, int i) {
        t08.checkNotNullParameter(str, "<this>");
        int length = str.length();
        while (i < length) {
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\t') {
                return i;
            }
            i = i2;
        }
        return str.length();
    }

    public static /* synthetic */ int indexOfNonWhitespace$default(String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return indexOfNonWhitespace(str, i);
    }

    @dza
    public static final String[] intersect(@dza String[] strArr, @dza String[] strArr2, @dza Comparator<? super String> comparator) {
        t08.checkNotNullParameter(strArr, "<this>");
        t08.checkNotNullParameter(strArr2, "other");
        t08.checkNotNullParameter(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        int length = strArr.length;
        int i = 0;
        while (i < length) {
            String str = strArr[i];
            i++;
            int length2 = strArr2.length;
            int i2 = 0;
            while (i2 < length2) {
                String str2 = strArr2[i2];
                i2++;
                if (comparator.compare(str, str2) == 0) {
                    arrayList.add(str);
                    break;
                }
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    public static final boolean isCivilized(@dza FileSystem fileSystem, @dza File file) throws IOException {
        t08.checkNotNullParameter(fileSystem, "<this>");
        t08.checkNotNullParameter(file, "file");
        Sink sink = fileSystem.sink(file);
        try {
            try {
                fileSystem.delete(file);
                g32.closeFinally(sink, null);
                return true;
            } catch (IOException unused) {
                u1h u1hVar = u1h.a;
                g32.closeFinally(sink, null);
                fileSystem.delete(file);
                return false;
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(sink, th);
                throw th2;
            }
        }
    }

    public static final boolean isHealthy(@dza Socket socket, @dza BufferedSource bufferedSource) {
        t08.checkNotNullParameter(socket, "<this>");
        t08.checkNotNullParameter(bufferedSource, "source");
        try {
            int soTimeout = socket.getSoTimeout();
            try {
                socket.setSoTimeout(1);
                return !bufferedSource.exhausted();
            } finally {
                socket.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public static final boolean isSensitiveHeader(@dza String str) {
        t08.checkNotNullParameter(str, "name");
        return ulf.equals(str, mb7.n, true) || ulf.equals(str, mb7.p, true) || ulf.equals(str, mb7.H, true) || ulf.equals(str, mb7.F0, true);
    }

    public static final void notify(@dza Object obj) {
        t08.checkNotNullParameter(obj, "<this>");
        obj.notify();
    }

    public static final void notifyAll(@dza Object obj) {
        t08.checkNotNullParameter(obj, "<this>");
        obj.notifyAll();
    }

    public static final int parseHexDigit(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' > c || c >= 'G') {
            return -1;
        }
        return c - '7';
    }

    @dza
    public static final String peerName(@dza Socket socket) {
        t08.checkNotNullParameter(socket, "<this>");
        SocketAddress remoteSocketAddress = socket.getRemoteSocketAddress();
        if (!(remoteSocketAddress instanceof InetSocketAddress)) {
            return remoteSocketAddress.toString();
        }
        String hostName = ((InetSocketAddress) remoteSocketAddress).getHostName();
        t08.checkNotNullExpressionValue(hostName, "address.hostName");
        return hostName;
    }

    @dza
    public static final Charset readBomAsCharset(@dza BufferedSource bufferedSource, @dza Charset charset) throws IOException {
        t08.checkNotNullParameter(bufferedSource, "<this>");
        t08.checkNotNullParameter(charset, "default");
        int iSelect = bufferedSource.select(UNICODE_BOMS);
        if (iSelect == -1) {
            return charset;
        }
        if (iSelect == 0) {
            Charset charset2 = StandardCharsets.UTF_8;
            t08.checkNotNullExpressionValue(charset2, "UTF_8");
            return charset2;
        }
        if (iSelect == 1) {
            Charset charset3 = StandardCharsets.UTF_16BE;
            t08.checkNotNullExpressionValue(charset3, "UTF_16BE");
            return charset3;
        }
        if (iSelect == 2) {
            Charset charset4 = StandardCharsets.UTF_16LE;
            t08.checkNotNullExpressionValue(charset4, "UTF_16LE");
            return charset4;
        }
        if (iSelect == 3) {
            return tu1.a.UTF32_BE();
        }
        if (iSelect == 4) {
            return tu1.a.UTF32_LE();
        }
        throw new AssertionError();
    }

    @k1b
    public static final <T> T readFieldOrNull(@dza Object obj, @dza Class<T> cls, @dza String str) throws IllegalAccessException {
        Object fieldOrNull;
        t08.checkNotNullParameter(obj, "instance");
        t08.checkNotNullParameter(cls, "fieldType");
        t08.checkNotNullParameter(str, "fieldName");
        Class<?> superclass = obj.getClass();
        while (true) {
            T tCast = null;
            if (t08.areEqual(superclass, Object.class)) {
                if (t08.areEqual(str, "delegate") || (fieldOrNull = readFieldOrNull(obj, Object.class, "delegate")) == null) {
                    return null;
                }
                return (T) readFieldOrNull(fieldOrNull, cls, str);
            }
            try {
                Field declaredField = superclass.getDeclaredField(str);
                declaredField.setAccessible(true);
                Object obj2 = declaredField.get(obj);
                if (cls.isInstance(obj2)) {
                    tCast = cls.cast(obj2);
                }
                return tCast;
            } catch (NoSuchFieldException unused) {
                superclass = superclass.getSuperclass();
                t08.checkNotNullExpressionValue(superclass, "c.superclass");
            }
        }
    }

    public static final int readMedium(@dza BufferedSource bufferedSource) throws IOException {
        t08.checkNotNullParameter(bufferedSource, "<this>");
        return and(bufferedSource.readByte(), 255) | (and(bufferedSource.readByte(), 255) << 16) | (and(bufferedSource.readByte(), 255) << 8);
    }

    public static final boolean skipAll(@dza Source source, int i, @dza TimeUnit timeUnit) throws IOException {
        t08.checkNotNullParameter(source, "<this>");
        t08.checkNotNullParameter(timeUnit, "timeUnit");
        long jNanoTime = System.nanoTime();
        long jDeadlineNanoTime = source.timeout().hasDeadline() ? source.timeout().deadlineNanoTime() - jNanoTime : Long.MAX_VALUE;
        source.timeout().deadlineNanoTime(Math.min(jDeadlineNanoTime, timeUnit.toNanos(i)) + jNanoTime);
        try {
            Buffer buffer = new Buffer();
            while (source.read(buffer, 8192L) != -1) {
                buffer.clear();
            }
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                source.timeout().clearDeadline();
            } else {
                source.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            }
            return true;
        } catch (InterruptedIOException unused) {
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                source.timeout().clearDeadline();
            } else {
                source.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            }
            return false;
        } catch (Throwable th) {
            if (jDeadlineNanoTime == Long.MAX_VALUE) {
                source.timeout().clearDeadline();
            } else {
                source.timeout().deadlineNanoTime(jNanoTime + jDeadlineNanoTime);
            }
            throw th;
        }
    }

    @dza
    public static final ThreadFactory threadFactory(@dza final String str, final boolean z) {
        t08.checkNotNullParameter(str, "name");
        return new ThreadFactory() { // from class: j8h
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return Util.m3746threadFactory$lambda1(str, z, runnable);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: threadFactory$lambda-1, reason: not valid java name */
    public static final Thread m3746threadFactory$lambda1(String str, boolean z, Runnable runnable) {
        t08.checkNotNullParameter(str, "$name");
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(z);
        return thread;
    }

    public static final void threadName(@dza String str, @dza dm6<u1h> dm6Var) {
        t08.checkNotNullParameter(str, "name");
        t08.checkNotNullParameter(dm6Var, "block");
        Thread threadCurrentThread = Thread.currentThread();
        String name = threadCurrentThread.getName();
        threadCurrentThread.setName(str);
        try {
            dm6Var.invoke();
        } finally {
            wp7.finallyStart(1);
            threadCurrentThread.setName(name);
            wp7.finallyEnd(1);
        }
    }

    @dza
    public static final List<Header> toHeaderList(@dza Headers headers) {
        t08.checkNotNullParameter(headers, "<this>");
        lu7 lu7VarUntil = y6d.until(0, headers.size());
        ArrayList arrayList = new ArrayList(u82.collectionSizeOrDefault(lu7VarUntil, 10));
        Iterator<Integer> it = lu7VarUntil.iterator();
        while (it.hasNext()) {
            int iNextInt = ((ut7) it).nextInt();
            arrayList.add(new Header(headers.name(iNextInt), headers.value(iNextInt)));
        }
        return arrayList;
    }

    @dza
    public static final Headers toHeaders(@dza List<Header> list) {
        t08.checkNotNullParameter(list, "<this>");
        Headers.Builder builder = new Headers.Builder();
        for (Header header : list) {
            builder.addLenient$okhttp(header.component1().utf8(), header.component2().utf8());
        }
        return builder.build();
    }

    @dza
    public static final String toHexString(long j) {
        String hexString = Long.toHexString(j);
        t08.checkNotNullExpressionValue(hexString, "toHexString(this)");
        return hexString;
    }

    @dza
    public static final String toHostHeader(@dza HttpUrl httpUrl, boolean z) {
        String strHost;
        t08.checkNotNullParameter(httpUrl, "<this>");
        if (zlf.contains$default((CharSequence) httpUrl.host(), (CharSequence) j9h.c, false, 2, (Object) null)) {
            strHost = g2.k + httpUrl.host() + g2.l;
        } else {
            strHost = httpUrl.host();
        }
        if (!z && httpUrl.port() == HttpUrl.Companion.defaultPort(httpUrl.scheme())) {
            return strHost;
        }
        return strHost + ':' + httpUrl.port();
    }

    public static /* synthetic */ String toHostHeader$default(HttpUrl httpUrl, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return toHostHeader(httpUrl, z);
    }

    @dza
    public static final <T> List<T> toImmutableList(@dza List<? extends T> list) {
        t08.checkNotNullParameter(list, "<this>");
        List<T> listUnmodifiableList = Collections.unmodifiableList(d92.toMutableList((Collection) list));
        t08.checkNotNullExpressionValue(listUnmodifiableList, "unmodifiableList(toMutableList())");
        return listUnmodifiableList;
    }

    @dza
    public static final <K, V> Map<K, V> toImmutableMap(@dza Map<K, ? extends V> map) {
        t08.checkNotNullParameter(map, "<this>");
        if (map.isEmpty()) {
            return pg9.emptyMap();
        }
        Map<K, V> mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(map));
        t08.checkNotNullExpressionValue(mapUnmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        return mapUnmodifiableMap;
    }

    public static final long toLongOrDefault(@dza String str, long j) {
        t08.checkNotNullParameter(str, "<this>");
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j;
        }
    }

    public static final int toNonNegativeInt(@k1b String str, int i) {
        Long lValueOf;
        if (str == null) {
            lValueOf = null;
        } else {
            try {
                lValueOf = Long.valueOf(Long.parseLong(str));
            } catch (NumberFormatException unused) {
                return i;
            }
        }
        if (lValueOf == null) {
            return i;
        }
        long jLongValue = lValueOf.longValue();
        if (jLongValue > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (jLongValue < 0) {
            return 0;
        }
        return (int) jLongValue;
    }

    @dza
    public static final String trimSubstring(@dza String str, int i, int i2) {
        t08.checkNotNullParameter(str, "<this>");
        int iIndexOfFirstNonAsciiWhitespace = indexOfFirstNonAsciiWhitespace(str, i, i2);
        String strSubstring = str.substring(iIndexOfFirstNonAsciiWhitespace, indexOfLastNonAsciiWhitespace(str, iIndexOfFirstNonAsciiWhitespace, i2));
        t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static /* synthetic */ String trimSubstring$default(String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        return trimSubstring(str, i, i2);
    }

    public static final void wait(@dza Object obj) throws InterruptedException {
        t08.checkNotNullParameter(obj, "<this>");
        obj.wait();
    }

    @dza
    public static final Throwable withSuppressed(@dza Exception exc, @dza List<? extends Exception> list) throws IllegalAccessException, InvocationTargetException {
        t08.checkNotNullParameter(exc, "<this>");
        t08.checkNotNullParameter(list, "suppressed");
        if (list.size() > 1) {
            System.out.println(list);
        }
        Iterator<? extends Exception> it = list.iterator();
        while (it.hasNext()) {
            rz4.addSuppressed(exc, it.next());
        }
        return exc;
    }

    public static final void writeMedium(@dza BufferedSink bufferedSink, int i) throws IOException {
        t08.checkNotNullParameter(bufferedSink, "<this>");
        bufferedSink.writeByte((i >>> 16) & 255);
        bufferedSink.writeByte((i >>> 8) & 255);
        bufferedSink.writeByte(i & 255);
    }

    public static final int and(short s, int i) {
        return s & i;
    }

    public static final int delimiterOffset(@dza String str, char c, int i, int i2) {
        t08.checkNotNullParameter(str, "<this>");
        while (i < i2) {
            int i3 = i + 1;
            if (str.charAt(i) == c) {
                return i;
            }
            i = i3;
        }
        return i2;
    }

    public static /* synthetic */ int delimiterOffset$default(String str, char c, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = str.length();
        }
        return delimiterOffset(str, c, i, i2);
    }

    @dza
    public static final String toHexString(int i) {
        String hexString = Integer.toHexString(i);
        t08.checkNotNullExpressionValue(hexString, "toHexString(this)");
        return hexString;
    }

    public static final long and(int i, long j) {
        return ((long) i) & j;
    }

    public static final void closeQuietly(@dza Socket socket) {
        t08.checkNotNullParameter(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e) {
            throw e;
        } catch (RuntimeException e2) {
            if (!t08.areEqual(e2.getMessage(), "bio == null")) {
                throw e2;
            }
        } catch (Exception unused) {
        }
    }

    public static final void closeQuietly(@dza ServerSocket serverSocket) {
        t08.checkNotNullParameter(serverSocket, "<this>");
        try {
            serverSocket.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    public static final int skipAll(@dza Buffer buffer, byte b) throws EOFException {
        t08.checkNotNullParameter(buffer, "<this>");
        int i = 0;
        while (!buffer.exhausted() && buffer.getByte(0L) == b) {
            i++;
            buffer.readByte();
        }
        return i;
    }
}
