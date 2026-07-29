package com.google.android.gms.common.util;

import com.google.android.gms.common.annotation.KeepForSdk;
import defpackage.c70;
import defpackage.kya;
import defpackage.l1b;
import defpackage.t60;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public final class CollectionUtils {
    private CollectionUtils() {
    }

    @KeepForSdk
    public static boolean isEmpty(@l1b Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    @kya
    @KeepForSdk
    @Deprecated
    public static <T> List<T> listOf() {
        return Collections.emptyList();
    }

    @kya
    @KeepForSdk
    public static <K, V> Map<K, V> mapOf(@kya K k, @kya V v, @kya K k2, @kya V v2, @kya K k3, @kya V v3) {
        Map mapZzb = zzb(3, false);
        mapZzb.put(k, v);
        mapZzb.put(k2, v2);
        mapZzb.put(k3, v3);
        return Collections.unmodifiableMap(mapZzb);
    }

    @kya
    @KeepForSdk
    public static <K, V> Map<K, V> mapOfKeyValueArrays(@kya K[] kArr, @kya V[] vArr) {
        int length = kArr.length;
        int length2 = vArr.length;
        if (length != length2) {
            StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 44 + String.valueOf(length2).length());
            sb.append("Key and values array lengths not equal: ");
            sb.append(length);
            sb.append(" != ");
            sb.append(length2);
            throw new IllegalArgumentException(sb.toString());
        }
        if (length == 0) {
            return Collections.emptyMap();
        }
        if (length == 1) {
            return Collections.singletonMap(kArr[0], vArr[0]);
        }
        Map mapZzb = zzb(length, false);
        for (int i = 0; i < kArr.length; i++) {
            mapZzb.put(kArr[i], vArr[i]);
        }
        return Collections.unmodifiableMap(mapZzb);
    }

    @kya
    @KeepForSdk
    public static <T> Set<T> mutableSetOfWithSize(int i) {
        return i == 0 ? new c70() : zza(i, true);
    }

    @kya
    @KeepForSdk
    @Deprecated
    public static <T> Set<T> setOf(@kya T t, @kya T t2, @kya T t3) {
        Set setZza = zza(3, false);
        setZza.add(t);
        setZza.add(t2);
        setZza.add(t3);
        return Collections.unmodifiableSet(setZza);
    }

    private static Set zza(int i, boolean z) {
        if (i <= (true != z ? 256 : 128)) {
            return new c70(i);
        }
        return new HashSet(i, true != z ? 1.0f : 0.75f);
    }

    private static Map zzb(int i, boolean z) {
        return i <= 256 ? new t60(i) : new HashMap(i, 1.0f);
    }

    @kya
    @KeepForSdk
    @Deprecated
    public static <T> List<T> listOf(@kya T t) {
        return Collections.singletonList(t);
    }

    @kya
    @KeepForSdk
    @Deprecated
    public static <T> List<T> listOf(@kya T... tArr) {
        int length = tArr.length;
        if (length == 0) {
            return Collections.emptyList();
        }
        if (length != 1) {
            return Collections.unmodifiableList(Arrays.asList(tArr));
        }
        return Collections.singletonList(tArr[0]);
    }

    @kya
    @KeepForSdk
    public static <K, V> Map<K, V> mapOf(@kya K k, @kya V v, @kya K k2, @kya V v2, @kya K k3, @kya V v3, @kya K k4, @kya V v4, @kya K k5, @kya V v5, @kya K k6, @kya V v6) {
        Map mapZzb = zzb(6, false);
        mapZzb.put(k, v);
        mapZzb.put(k2, v2);
        mapZzb.put(k3, v3);
        mapZzb.put(k4, v4);
        mapZzb.put(k5, v5);
        mapZzb.put(k6, v6);
        return Collections.unmodifiableMap(mapZzb);
    }

    @kya
    @KeepForSdk
    @Deprecated
    public static <T> Set<T> setOf(@kya T... tArr) {
        int length = tArr.length;
        if (length == 0) {
            return Collections.emptySet();
        }
        if (length == 1) {
            return Collections.singleton(tArr[0]);
        }
        if (length == 2) {
            T t = tArr[0];
            T t2 = tArr[1];
            Set setZza = zza(2, false);
            setZza.add(t);
            setZza.add(t2);
            return Collections.unmodifiableSet(setZza);
        }
        if (length == 3) {
            return setOf(tArr[0], tArr[1], tArr[2]);
        }
        if (length != 4) {
            Set setZza2 = zza(length, false);
            Collections.addAll(setZza2, tArr);
            return Collections.unmodifiableSet(setZza2);
        }
        T t3 = tArr[0];
        T t4 = tArr[1];
        T t5 = tArr[2];
        T t6 = tArr[3];
        Set setZza3 = zza(4, false);
        setZza3.add(t3);
        setZza3.add(t4);
        setZza3.add(t5);
        setZza3.add(t6);
        return Collections.unmodifiableSet(setZza3);
    }
}
