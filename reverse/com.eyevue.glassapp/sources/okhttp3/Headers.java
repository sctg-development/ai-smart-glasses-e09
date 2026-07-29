package okhttp3;

import com.arthenica.ffmpegkit.MediaInformation;
import defpackage.bkd;
import defpackage.cc8;
import defpackage.cf7;
import defpackage.dza;
import defpackage.fb8;
import defpackage.h60;
import defpackage.k1b;
import defpackage.lb8;
import defpackage.oo3;
import defpackage.qz3;
import defpackage.rtg;
import defpackage.t08;
import defpackage.t82;
import defpackage.ulf;
import defpackage.uz3;
import defpackage.vwc;
import defpackage.y82;
import defpackage.yjf;
import defpackage.zlf;
import defpackage.zvb;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;

/* JADX INFO: loaded from: classes7.dex */
public final class Headers implements Iterable<zvb<? extends String, ? extends String>>, cc8 {

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    private final String[] namesAndValues;

    public static final class Builder {

        @dza
        private final List<String> namesAndValues = new ArrayList(20);

        @dza
        public final Builder add(@dza String str) {
            t08.checkNotNullParameter(str, "line");
            int iIndexOf$default = zlf.indexOf$default((CharSequence) str, ':', 0, false, 6, (Object) null);
            if (iIndexOf$default == -1) {
                throw new IllegalArgumentException(t08.stringPlus("Unexpected header: ", str).toString());
            }
            String strSubstring = str.substring(0, iIndexOf$default);
            t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            String string = zlf.trim((CharSequence) strSubstring).toString();
            String strSubstring2 = str.substring(iIndexOf$default + 1);
            t08.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
            add(string, strSubstring2);
            return this;
        }

        @dza
        public final Builder addAll(@dza Headers headers) {
            t08.checkNotNullParameter(headers, "headers");
            int size = headers.size();
            for (int i = 0; i < size; i++) {
                addLenient$okhttp(headers.name(i), headers.value(i));
            }
            return this;
        }

        @dza
        public final Builder addLenient$okhttp(@dza String str) {
            t08.checkNotNullParameter(str, "line");
            int iIndexOf$default = zlf.indexOf$default((CharSequence) str, ':', 1, false, 4, (Object) null);
            if (iIndexOf$default != -1) {
                String strSubstring = str.substring(0, iIndexOf$default);
                t08.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                String strSubstring2 = str.substring(iIndexOf$default + 1);
                t08.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String).substring(startIndex)");
                addLenient$okhttp(strSubstring, strSubstring2);
            } else if (str.charAt(0) == ':') {
                String strSubstring3 = str.substring(1);
                t08.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String).substring(startIndex)");
                addLenient$okhttp("", strSubstring3);
            } else {
                addLenient$okhttp("", str);
            }
            return this;
        }

        @dza
        public final Builder addUnsafeNonAscii(@dza String str, @dza String str2) {
            t08.checkNotNullParameter(str, "name");
            t08.checkNotNullParameter(str2, "value");
            Headers.Companion.checkName(str);
            addLenient$okhttp(str, str2);
            return this;
        }

        @dza
        public final Headers build() {
            Object[] array = this.namesAndValues.toArray(new String[0]);
            if (array != null) {
                return new Headers((String[]) array, null);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }

        @k1b
        public final String get(@dza String str) {
            t08.checkNotNullParameter(str, "name");
            int size = this.namesAndValues.size() - 2;
            int progressionLastElement = vwc.getProgressionLastElement(size, 0, -2);
            if (progressionLastElement > size) {
                return null;
            }
            while (true) {
                int i = size - 2;
                if (ulf.equals(str, this.namesAndValues.get(size), true)) {
                    return this.namesAndValues.get(size + 1);
                }
                if (size == progressionLastElement) {
                    return null;
                }
                size = i;
            }
        }

        @dza
        public final List<String> getNamesAndValues$okhttp() {
            return this.namesAndValues;
        }

        @dza
        public final Builder removeAll(@dza String str) {
            t08.checkNotNullParameter(str, "name");
            int i = 0;
            while (i < getNamesAndValues$okhttp().size()) {
                if (ulf.equals(str, getNamesAndValues$okhttp().get(i), true)) {
                    getNamesAndValues$okhttp().remove(i);
                    getNamesAndValues$okhttp().remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }

        @dza
        public final Builder set(@dza String str, @dza Date date) {
            t08.checkNotNullParameter(str, "name");
            t08.checkNotNullParameter(date, "value");
            set(str, DatesKt.toHttpDateString(date));
            return this;
        }

        @cf7
        @dza
        public final Builder set(@dza String str, @dza Instant instant) {
            t08.checkNotNullParameter(str, "name");
            t08.checkNotNullParameter(instant, "value");
            return set(str, new Date(instant.toEpochMilli()));
        }

        @dza
        public final Builder set(@dza String str, @dza String str2) {
            t08.checkNotNullParameter(str, "name");
            t08.checkNotNullParameter(str2, "value");
            Companion companion = Headers.Companion;
            companion.checkName(str);
            companion.checkValue(str2, str);
            removeAll(str);
            addLenient$okhttp(str, str2);
            return this;
        }

        @dza
        public final Builder add(@dza String str, @dza String str2) {
            t08.checkNotNullParameter(str, "name");
            t08.checkNotNullParameter(str2, "value");
            Companion companion = Headers.Companion;
            companion.checkName(str);
            companion.checkValue(str2, str);
            addLenient$okhttp(str, str2);
            return this;
        }

        @dza
        public final Builder add(@dza String str, @dza Date date) {
            t08.checkNotNullParameter(str, "name");
            t08.checkNotNullParameter(date, "value");
            add(str, DatesKt.toHttpDateString(date));
            return this;
        }

        @dza
        public final Builder addLenient$okhttp(@dza String str, @dza String str2) {
            t08.checkNotNullParameter(str, "name");
            t08.checkNotNullParameter(str2, "value");
            getNamesAndValues$okhttp().add(str);
            getNamesAndValues$okhttp().add(zlf.trim((CharSequence) str2).toString());
            return this;
        }

        @cf7
        @dza
        public final Builder add(@dza String str, @dza Instant instant) {
            t08.checkNotNullParameter(str, "name");
            t08.checkNotNullParameter(instant, "value");
            add(str, new Date(instant.toEpochMilli()));
            return this;
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void checkName(String str) {
            if (str.length() <= 0) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                char cCharAt = str.charAt(i);
                if ('!' > cCharAt || cCharAt >= 127) {
                    throw new IllegalArgumentException(Util.format("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str).toString());
                }
                i = i2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void checkValue(String str, String str2) {
            int length = str.length();
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                char cCharAt = str.charAt(i);
                if (cCharAt != '\t' && (' ' > cCharAt || cCharAt >= 127)) {
                    throw new IllegalArgumentException(t08.stringPlus(Util.format("Unexpected char %#04x at %d in %s value", Integer.valueOf(cCharAt), Integer.valueOf(i), str2), Util.isSensitiveHeader(str2) ? "" : t08.stringPlus(": ", str)).toString());
                }
                i = i2;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String get(String[] strArr, String str) {
            int length = strArr.length - 2;
            int progressionLastElement = vwc.getProgressionLastElement(length, 0, -2);
            if (progressionLastElement > length) {
                return null;
            }
            while (true) {
                int i = length - 2;
                if (ulf.equals(str, strArr[length], true)) {
                    return strArr[length + 1];
                }
                if (length == progressionLastElement) {
                    return null;
                }
                length = i;
            }
        }

        @fb8(name = "-deprecated_of")
        @qz3(level = uz3.ERROR, message = "function name changed", replaceWith = @bkd(expression = "headersOf(*namesAndValues)", imports = {}))
        @dza
        /* JADX INFO: renamed from: -deprecated_of, reason: not valid java name */
        public final Headers m3661deprecated_of(@dza String... strArr) {
            t08.checkNotNullParameter(strArr, "namesAndValues");
            return of((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        @lb8
        @fb8(name = "of")
        @dza
        public final Headers of(@dza String... strArr) {
            t08.checkNotNullParameter(strArr, "namesAndValues");
            if (strArr.length % 2 != 0) {
                throw new IllegalArgumentException("Expected alternating header names and values");
            }
            String[] strArr2 = (String[]) strArr.clone();
            int length = strArr2.length;
            int i = 0;
            int i2 = 0;
            while (i2 < length) {
                int i3 = i2 + 1;
                String str = strArr2[i2];
                if (str == null) {
                    throw new IllegalArgumentException("Headers cannot be null");
                }
                strArr2[i2] = zlf.trim((CharSequence) str).toString();
                i2 = i3;
            }
            int progressionLastElement = vwc.getProgressionLastElement(0, strArr2.length - 1, 2);
            if (progressionLastElement >= 0) {
                while (true) {
                    int i4 = i + 2;
                    String str2 = strArr2[i];
                    String str3 = strArr2[i + 1];
                    checkName(str2);
                    checkValue(str3, str2);
                    if (i == progressionLastElement) {
                        break;
                    }
                    i = i4;
                }
            }
            return new Headers(strArr2, null);
        }

        private Companion() {
        }

        @fb8(name = "-deprecated_of")
        @qz3(level = uz3.ERROR, message = "function moved to extension", replaceWith = @bkd(expression = "headers.toHeaders()", imports = {}))
        @dza
        /* JADX INFO: renamed from: -deprecated_of, reason: not valid java name */
        public final Headers m3660deprecated_of(@dza Map<String, String> map) {
            t08.checkNotNullParameter(map, "headers");
            return of(map);
        }

        @lb8
        @fb8(name = "of")
        @dza
        public final Headers of(@dza Map<String, String> map) {
            t08.checkNotNullParameter(map, "<this>");
            String[] strArr = new String[map.size() * 2];
            int i = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                String string = zlf.trim((CharSequence) key).toString();
                String string2 = zlf.trim((CharSequence) value).toString();
                checkName(string);
                checkValue(string2, string);
                strArr[i] = string;
                strArr[i + 1] = string2;
                i += 2;
            }
            return new Headers(strArr, null);
        }
    }

    public /* synthetic */ Headers(String[] strArr, oo3 oo3Var) {
        this(strArr);
    }

    @lb8
    @fb8(name = "of")
    @dza
    public static final Headers of(@dza Map<String, String> map) {
        return Companion.of(map);
    }

    @fb8(name = "-deprecated_size")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = MediaInformation.KEY_SIZE, imports = {}))
    /* JADX INFO: renamed from: -deprecated_size, reason: not valid java name */
    public final int m3659deprecated_size() {
        return size();
    }

    public final long byteCount() {
        String[] strArr = this.namesAndValues;
        long length = strArr.length * 2;
        int length2 = strArr.length;
        for (int i = 0; i < length2; i++) {
            length += (long) this.namesAndValues[i].length();
        }
        return length;
    }

    public boolean equals(@k1b Object obj) {
        return (obj instanceof Headers) && Arrays.equals(this.namesAndValues, ((Headers) obj).namesAndValues);
    }

    @k1b
    public final String get(@dza String str) {
        t08.checkNotNullParameter(str, "name");
        return Companion.get(this.namesAndValues, str);
    }

    @k1b
    public final Date getDate(@dza String str) {
        t08.checkNotNullParameter(str, "name");
        String str2 = get(str);
        if (str2 == null) {
            return null;
        }
        return DatesKt.toHttpDateOrNull(str2);
    }

    @cf7
    @k1b
    public final Instant getInstant(@dza String str) {
        t08.checkNotNullParameter(str, "name");
        Date date = getDate(str);
        if (date == null) {
            return null;
        }
        return date.toInstant();
    }

    public int hashCode() {
        return Arrays.hashCode(this.namesAndValues);
    }

    @Override // java.lang.Iterable
    @dza
    public Iterator<zvb<? extends String, ? extends String>> iterator() {
        int size = size();
        zvb[] zvbVarArr = new zvb[size];
        for (int i = 0; i < size; i++) {
            zvbVarArr[i] = rtg.to(name(i), value(i));
        }
        return h60.iterator(zvbVarArr);
    }

    @dza
    public final String name(int i) {
        return this.namesAndValues[i * 2];
    }

    @dza
    public final Set<String> names() {
        TreeSet treeSet = new TreeSet(ulf.getCASE_INSENSITIVE_ORDER(yjf.a));
        int size = size();
        for (int i = 0; i < size; i++) {
            treeSet.add(name(i));
        }
        Set<String> setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        t08.checkNotNullExpressionValue(setUnmodifiableSet, "unmodifiableSet(result)");
        return setUnmodifiableSet;
    }

    @dza
    public final Builder newBuilder() {
        Builder builder = new Builder();
        y82.addAll(builder.getNamesAndValues$okhttp(), this.namesAndValues);
        return builder;
    }

    @fb8(name = MediaInformation.KEY_SIZE)
    public final int size() {
        return this.namesAndValues.length / 2;
    }

    @dza
    public final Map<String, List<String>> toMultimap() {
        TreeMap treeMap = new TreeMap(ulf.getCASE_INSENSITIVE_ORDER(yjf.a));
        int size = size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            String strName = name(i);
            Locale locale = Locale.US;
            t08.checkNotNullExpressionValue(locale, "US");
            String lowerCase = strName.toLowerCase(locale);
            t08.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(value(i));
            i = i2;
        }
        return treeMap;
    }

    @dza
    public String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            String strName = name(i);
            String strValue = value(i);
            sb.append(strName);
            sb.append(": ");
            if (Util.isSensitiveHeader(strName)) {
                strValue = "██";
            }
            sb.append(strValue);
            sb.append("\n");
            i = i2;
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @dza
    public final String value(int i) {
        return this.namesAndValues[(i * 2) + 1];
    }

    @dza
    public final List<String> values(@dza String str) {
        t08.checkNotNullParameter(str, "name");
        int size = size();
        ArrayList arrayList = null;
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            if (ulf.equals(str, name(i), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(value(i));
            }
            i = i2;
        }
        if (arrayList == null) {
            return t82.emptyList();
        }
        List<String> listUnmodifiableList = Collections.unmodifiableList(arrayList);
        t08.checkNotNullExpressionValue(listUnmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
        return listUnmodifiableList;
    }

    private Headers(String[] strArr) {
        this.namesAndValues = strArr;
    }

    @lb8
    @fb8(name = "of")
    @dza
    public static final Headers of(@dza String... strArr) {
        return Companion.of(strArr);
    }
}
