package com.tencent.mmkv;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.util.Log;
import dalvik.annotation.optimization.FastNative;
import defpackage.csa;
import defpackage.dd9;
import defpackage.dz2;
import defpackage.ed9;
import defpackage.fd9;
import defpackage.g4h;
import defpackage.hd9;
import defpackage.j9h;
import defpackage.kya;
import defpackage.l1b;
import defpackage.tsa;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class MMKV implements SharedPreferences, SharedPreferences.Editor {
    public static final EnumMap<hd9, Integer> a;
    public static final EnumMap<fd9, Integer> b;
    public static final fd9[] c;
    public static final Set<Long> d;
    public static boolean e = false;
    public static String f = null;
    public static final int g = 1;
    public static final int h = 2;
    public static final int i = 4;
    public static final int j = 8;
    public static final int k = 16;
    public static final int l = 32;
    public static boolean m = false;
    public static final HashMap<String, Parcelable.Creator<?>> n;
    public static final int o = 0;
    public static final int p = 60;
    public static final int q = 3600;
    public static final int r = 86400;
    public static final int s = 2592000;
    public static final int t = 946080000;
    public static ed9 u;
    public static boolean v;
    public static dd9 w;
    private final long nativeHandle;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[fd9.values().length];
            a = iArr;
            try {
                iArr[fd9.LevelDebug.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[fd9.LevelWarning.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[fd9.LevelError.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[fd9.LevelNone.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[fd9.LevelInfo.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public interface b {
        void loadLibrary(String str);
    }

    static {
        EnumMap<hd9, Integer> enumMap = new EnumMap<>(hd9.class);
        a = enumMap;
        enumMap.put(hd9.OnErrorDiscard, 0);
        enumMap.put(hd9.OnErrorRecover, 1);
        EnumMap<fd9, Integer> enumMap2 = new EnumMap<>(fd9.class);
        b = enumMap2;
        fd9 fd9Var = fd9.LevelDebug;
        enumMap2.put(fd9Var, 0);
        fd9 fd9Var2 = fd9.LevelInfo;
        enumMap2.put(fd9Var2, 1);
        fd9 fd9Var3 = fd9.LevelWarning;
        enumMap2.put(fd9Var3, 2);
        fd9 fd9Var4 = fd9.LevelError;
        enumMap2.put(fd9Var4, 3);
        fd9 fd9Var5 = fd9.LevelNone;
        enumMap2.put(fd9Var5, 4);
        c = new fd9[]{fd9Var, fd9Var2, fd9Var3, fd9Var4, fd9Var5};
        d = new HashSet();
        e = false;
        f = null;
        m = true;
        n = new HashMap<>();
        u = null;
        v = false;
    }

    private MMKV(long j2) {
        this.nativeHandle = j2;
    }

    @dz2("_, _, _ -> new")
    @kya
    public static MMKV a(long j2, String str, int i2) throws RuntimeException {
        String str2;
        if (j2 == 0) {
            throw new RuntimeException("Fail to create an MMKV instance [" + str + "] in JNI");
        }
        if (!m) {
            return new MMKV(j2);
        }
        Set<Long> set = d;
        synchronized (set) {
            try {
                if (!set.contains(Long.valueOf(j2))) {
                    if (!checkProcessMode(j2)) {
                        if (i2 == 1) {
                            str2 = "Opening a multi-process MMKV instance [" + str + "] with SINGLE_PROCESS_MODE!";
                        } else {
                            str2 = ("Opening an MMKV instance [" + str + "] with MULTI_PROCESS_MODE, ") + "while it's already been opened with SINGLE_PROCESS_MODE by someone somewhere else!";
                        }
                        throw new IllegalArgumentException(str2);
                    }
                    set.add(Long.valueOf(j2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new MMKV(j2);
    }

    private native long actualSize(long j2);

    private native String[] allKeys(long j2, boolean z);

    @kya
    public static MMKV backedUpMMKVWithID(String str, int i2, @l1b String str2, String str3) throws RuntimeException {
        if (f == null) {
            throw new IllegalStateException("You should Call MMKV.initialize() first.");
        }
        int i3 = i2 | 16;
        return a(getMMKVWithID(str, i3, str2, str3, 0L), str, i3);
    }

    public static native long backupAllToDirectory(String str);

    public static native boolean backupOneToDirectory(String str, String str2, @l1b String str3);

    public static boolean checkExist(String str) {
        return checkExist(str, null);
    }

    public static native boolean checkExist(String str, @l1b String str2);

    private static native boolean checkProcessMode(long j2);

    private native boolean containsKey(long j2, String str);

    private native long count(long j2, boolean z);

    private static native long createNB(int i2);

    @l1b
    public static tsa createNativeBuffer(int i2) {
        long jCreateNB = createNB(i2);
        if (jCreateNB == 0) {
            return null;
        }
        return new tsa(jCreateNB, i2);
    }

    private native boolean decodeBool(long j2, String str, boolean z);

    @l1b
    private native byte[] decodeBytes(long j2, String str);

    private native double decodeDouble(long j2, String str, double d2);

    private native float decodeFloat(long j2, String str, float f2);

    private native int decodeInt(long j2, String str, int i2);

    private native long decodeLong(long j2, String str, long j3);

    @l1b
    private native String decodeString(long j2, String str, @l1b String str2);

    @l1b
    private native String[] decodeStringSet(long j2, String str);

    @kya
    public static MMKV defaultMMKV() throws RuntimeException {
        if (f != null) {
            return a(getDefaultMMKV(1, null), "DefaultMMKV", 1);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public static csa defaultNameSpace() throws RuntimeException {
        String str = f;
        if (str != null) {
            return new csa(str);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    private static native void destroyNB(long j2, int i2);

    public static void destroyNativeBuffer(@kya tsa tsaVar) {
        destroyNB(tsaVar.a, tsaVar.b);
    }

    public static void disableProcessModeChecker() {
        synchronized (d) {
            m = false;
        }
        enableDisableProcessMode(false);
        Log.i("MMKV", "Disable checkProcessMode()");
    }

    private static String doInitialize(String str, String str2, b bVar, fd9 fd9Var, boolean z, boolean z2, long j2) {
        tryLoadNativeLib(bVar);
        jniInitialize(str, str2, logLevel2Int(fd9Var), z, z2, j2);
        f = str;
        return str;
    }

    private static native void enableDisableProcessMode(boolean z);

    public static void enableProcessModeChecker() {
        synchronized (d) {
            m = true;
        }
        enableDisableProcessMode(true);
        Log.i("MMKV", "Enable checkProcessMode()");
    }

    private native boolean encodeBool(long j2, String str, boolean z);

    private native boolean encodeBool_2(long j2, String str, boolean z, int i2);

    private native boolean encodeBytes(long j2, String str, @l1b byte[] bArr);

    private native boolean encodeBytes_2(long j2, String str, @l1b byte[] bArr, int i2);

    private native boolean encodeDouble(long j2, String str, double d2);

    private native boolean encodeDouble_2(long j2, String str, double d2, int i2);

    private native boolean encodeFloat(long j2, String str, float f2);

    private native boolean encodeFloat_2(long j2, String str, float f2, int i2);

    private native boolean encodeInt(long j2, String str, int i2);

    private native boolean encodeInt_2(long j2, String str, int i2, int i3);

    private native boolean encodeLong(long j2, String str, long j3);

    private native boolean encodeLong_2(long j2, String str, long j3, int i2);

    private native boolean encodeSet(long j2, String str, @l1b String[] strArr);

    private native boolean encodeSet_2(long j2, String str, @l1b String[] strArr, int i2);

    private native boolean encodeString(long j2, String str, @l1b String str2);

    private native boolean encodeString_2(long j2, String str, @l1b String str2, int i2);

    private static native long getDefaultMMKV(int i2, @l1b String str);

    private static native long getMMKVWithAshmemFD(String str, int i2, int i3, @l1b String str2);

    public static native long getMMKVWithID(String str, int i2, @l1b String str2, @l1b String str3, long j2);

    private static native long getMMKVWithIDAndSize(String str, int i2, int i3, @l1b String str2);

    private static native boolean getNameSpace(String str);

    private byte[] getParcelableByte(@kya Parcelable parcelable) {
        Parcel parcelObtain = Parcel.obtain();
        parcelable.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }

    public static String getRootDir() {
        return f;
    }

    private native long importFrom(long j2, long j3);

    public static String initialize(@kya Context context) {
        return initialize(context, context.getFilesDir().getAbsolutePath() + "/mmkv", null, fd9.LevelInfo, null);
    }

    private native boolean isCompareBeforeSetEnabled();

    @FastNative
    private native boolean isEncryptionEnabled();

    @FastNative
    private native boolean isExpirationEnabled();

    public static boolean isFileValid(String str) {
        return isFileValid(str, null);
    }

    public static native boolean isFileValid(String str, @l1b String str2);

    private static native void jniInitialize(String str, String str2, int i2, boolean z, boolean z2, long j2);

    @dz2(pure = true)
    private static int logLevel2Int(@kya fd9 fd9Var) {
        int i2 = a.a[fd9Var.ordinal()];
        if (i2 == 1) {
            return 0;
        }
        int i3 = 2;
        if (i2 != 2) {
            i3 = 3;
            if (i2 != 3) {
                i3 = 4;
                if (i2 != 4) {
                    return 1;
                }
            }
        }
        return i3;
    }

    private static void mmkvLogImp(int i2, String str, int i3, String str2, String str3) {
        ed9 ed9Var = u;
        if (ed9Var != null && v) {
            ed9Var.mmkvLog(c[i2], str, i3, str2, str3);
            return;
        }
        int i4 = a.a[c[i2].ordinal()];
        if (i4 == 2) {
            Log.w("MMKV", str3);
        } else if (i4 == 3) {
            Log.e("MMKV", str3);
        } else {
            if (i4 != 5) {
                return;
            }
            Log.i("MMKV", str3);
        }
    }

    @dz2("_, _, _, _ -> new")
    @kya
    public static MMKV mmkvWithAshmemFD(String str, int i2, int i3, String str2) throws RuntimeException {
        long mMKVWithAshmemFD = getMMKVWithAshmemFD(str, i2, i3, str2);
        if (mMKVWithAshmemFD != 0) {
            return new MMKV(mMKVWithAshmemFD);
        }
        throw new RuntimeException("Fail to create an ashmem MMKV instance [" + str + "] in JNI");
    }

    @kya
    public static MMKV mmkvWithAshmemID(Context context, String str, int i2, int i3, @l1b String str2) throws RuntimeException {
        MMKV mmkv;
        if (f == null) {
            throw new IllegalStateException("You should Call MMKV.initialize() first.");
        }
        String strB = MMKVContentProvider.b(context, Process.myPid());
        if (strB == null || strB.isEmpty()) {
            simpleLog(fd9.LevelError, "process name detect fail, try again later");
            throw new IllegalStateException("process name detect fail, try again later");
        }
        if (strB.contains(j9h.c)) {
            Uri uriA = MMKVContentProvider.a(context);
            if (uriA == null) {
                simpleLog(fd9.LevelError, "MMKVContentProvider has invalid authority");
                throw new IllegalStateException("MMKVContentProvider has invalid authority");
            }
            fd9 fd9Var = fd9.LevelInfo;
            simpleLog(fd9Var, "getting parcelable mmkv in process, Uri = " + uriA);
            Bundle bundle = new Bundle();
            bundle.putInt(MMKVContentProvider.b, i2);
            bundle.putInt(MMKVContentProvider.c, i3);
            if (str2 != null) {
                bundle.putString(MMKVContentProvider.d, str2);
            }
            Bundle bundleCall = context.getContentResolver().call(uriA, MMKVContentProvider.e, str, bundle);
            if (bundleCall != null) {
                bundleCall.setClassLoader(ParcelableMMKV.class.getClassLoader());
                ParcelableMMKV parcelableMMKV = (ParcelableMMKV) bundleCall.getParcelable(MMKVContentProvider.a);
                if (parcelableMMKV != null && (mmkv = parcelableMMKV.toMMKV()) != null) {
                    simpleLog(fd9Var, mmkv.mmapID() + " fd = " + mmkv.ashmemFD() + ", meta fd = " + mmkv.ashmemMetaFD());
                    return mmkv;
                }
            }
        }
        simpleLog(fd9.LevelInfo, "getting mmkv in main process");
        long mMKVWithIDAndSize = getMMKVWithIDAndSize(str, i2, i3 | 8, str2);
        if (mMKVWithIDAndSize != 0) {
            return new MMKV(mMKVWithIDAndSize);
        }
        throw new IllegalStateException("Fail to create an Ashmem MMKV instance [" + str + "]");
    }

    @kya
    public static MMKV mmkvWithID(String str) throws RuntimeException {
        if (f != null) {
            return a(getMMKVWithID(str, 1, null, null, 0L), str, 1);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public static csa nameSpace(String str) throws RuntimeException {
        tryLoadNativeLib(null);
        if (getNameSpace(str)) {
            return new csa(str);
        }
        throw new RuntimeException("Fail to get NameSpace[" + str + "] in JNI.");
    }

    @FastNative
    private native void nativeEnableCompareBeforeSet();

    private static void onContentChangedByOuterProcess(String str) {
        dd9 dd9Var = w;
        if (dd9Var != null) {
            dd9Var.onContentChangedByOuterProcess(str);
        }
    }

    public static native void onExit();

    private static int onMMKVCRCCheckFail(String str) {
        hd9 hd9VarOnMMKVCRCCheckFail = hd9.OnErrorDiscard;
        ed9 ed9Var = u;
        if (ed9Var != null) {
            hd9VarOnMMKVCRCCheckFail = ed9Var.onMMKVCRCCheckFail(str);
        }
        simpleLog(fd9.LevelInfo, "Recover strategic for " + str + " is " + hd9VarOnMMKVCRCCheckFail);
        Integer num = a.get(hd9VarOnMMKVCRCCheckFail);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    private static int onMMKVFileLengthError(String str) {
        hd9 hd9VarOnMMKVFileLengthError = hd9.OnErrorDiscard;
        ed9 ed9Var = u;
        if (ed9Var != null) {
            hd9VarOnMMKVFileLengthError = ed9Var.onMMKVFileLengthError(str);
        }
        simpleLog(fd9.LevelInfo, "Recover strategic for " + str + " is " + hd9VarOnMMKVFileLengthError);
        Integer num = a.get(hd9VarOnMMKVFileLengthError);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static native int pageSize();

    public static void registerContentChangeNotify(dd9 dd9Var) {
        w = dd9Var;
        setWantsContentChangeNotify(dd9Var != null);
    }

    public static void registerHandler(ed9 ed9Var) {
        u = ed9Var;
        v = ed9Var.wantLogRedirecting();
        setCallbackHandler(v, true, u.getNativeLogHandler());
    }

    public static boolean removeStorage(String str) {
        return removeStorage(str, null);
    }

    public static native boolean removeStorage(String str, @l1b String str2);

    private native void removeValueForKey(long j2, String str);

    public static native long restoreAllFromDirectory(String str);

    public static native boolean restoreOneMMKVFromDirectory(String str, String str2, @l1b String str3);

    private static native void setCallbackHandler(boolean z, boolean z2, long j2);

    private static native void setLogLevel(int i2);

    public static void setLogLevel(fd9 fd9Var) {
        setLogLevel(logLevel2Int(fd9Var));
    }

    private static native void setWantsContentChangeNotify(boolean z);

    private static void simpleLog(fd9 fd9Var, String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        StackTraceElement stackTraceElement = stackTrace[stackTrace.length - 1];
        Integer num = b.get(fd9Var);
        mmkvLogImp(num == null ? 0 : num.intValue(), stackTraceElement.getFileName(), stackTraceElement.getLineNumber(), stackTraceElement.getMethodName(), str);
    }

    private native void sync(boolean z);

    private native long totalSize(long j2);

    private static void tryLoadNativeLib(@l1b b bVar) {
        if (e) {
            return;
        }
        if (bVar != null) {
            bVar.loadLibrary("mmkv");
        } else {
            System.loadLibrary("mmkv");
        }
        e = true;
    }

    public static void unregisterContentChangeNotify() {
        w = null;
        setWantsContentChangeNotify(false);
    }

    public static void unregisterHandler() {
        u = null;
        setCallbackHandler(false, false, 0L);
        v = false;
    }

    private native int valueSize(long j2, String str, boolean z);

    public static native String version();

    private native int writeValueToNB(long j2, String str, long j3, int i2);

    public long actualSize() {
        return actualSize(this.nativeHandle);
    }

    @l1b
    public String[] allKeys() {
        return allKeys(this.nativeHandle, false);
    }

    @l1b
    public String[] allNonExpireKeys() {
        return allKeys(this.nativeHandle, true);
    }

    @Override // android.content.SharedPreferences.Editor
    @Deprecated
    public void apply() {
        sync(false);
    }

    public native int ashmemFD();

    public native int ashmemMetaFD();

    public void async() {
        sync(false);
    }

    public native void checkContentChangedByOuterProcess();

    public native void checkReSetCryptKey(@l1b String str);

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor clear() {
        clearAll();
        return this;
    }

    public native void clearAll();

    public native void clearAllWithKeepingSpace();

    public native void clearMemoryCache();

    public native void close();

    @Override // android.content.SharedPreferences.Editor
    @Deprecated
    public boolean commit() {
        sync(true);
        return true;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        return containsKey(str);
    }

    public boolean containsKey(String str) {
        return containsKey(this.nativeHandle, str);
    }

    public long count() {
        return count(this.nativeHandle, false);
    }

    public long countNonExpiredKeys() {
        return count(this.nativeHandle, true);
    }

    @l1b
    public native String cryptKey();

    public boolean decodeBool(String str) {
        return decodeBool(this.nativeHandle, str, false);
    }

    @l1b
    public byte[] decodeBytes(String str) {
        return decodeBytes(str, (byte[]) null);
    }

    public double decodeDouble(String str) {
        return decodeDouble(this.nativeHandle, str, 0.0d);
    }

    public float decodeFloat(String str) {
        return decodeFloat(this.nativeHandle, str, 0.0f);
    }

    public int decodeInt(String str) {
        return decodeInt(this.nativeHandle, str, 0);
    }

    public long decodeLong(String str) {
        return decodeLong(this.nativeHandle, str, 0L);
    }

    @l1b
    public <T extends Parcelable> T decodeParcelable(String str, Class<T> cls) {
        return (T) decodeParcelable(str, cls, null);
    }

    @l1b
    public String decodeString(String str) {
        return decodeString(this.nativeHandle, str, null);
    }

    @l1b
    public Set<String> decodeStringSet(String str) {
        return decodeStringSet(str, (Set<String>) null);
    }

    public native boolean disableAutoKeyExpire();

    public native void disableCompareBeforeSet();

    @Override // android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return this;
    }

    public native boolean enableAutoKeyExpire(int i2);

    public void enableCompareBeforeSet() {
        if (isExpirationEnabled()) {
            Log.e("MMKV", "enableCompareBeforeSet is invalid when Expiration is on");
        }
        if (isEncryptionEnabled()) {
            Log.e("MMKV", "enableCompareBeforeSet is invalid when key encryption is on");
        }
        nativeEnableCompareBeforeSet();
    }

    public boolean encode(String str, boolean z) {
        return encodeBool(this.nativeHandle, str, z);
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        throw new UnsupportedOperationException("Intentionally Not Supported. Use allKeys() instead, getAll() not implement because type-erasure inside mmkv");
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        return decodeBool(this.nativeHandle, str, z);
    }

    public byte[] getBytes(String str, @l1b byte[] bArr) {
        return decodeBytes(str, bArr);
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f2) {
        return decodeFloat(this.nativeHandle, str, f2);
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i2) {
        return decodeInt(this.nativeHandle, str, i2);
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j2) {
        return decodeLong(this.nativeHandle, str, j2);
    }

    @Override // android.content.SharedPreferences
    @l1b
    public String getString(String str, @l1b String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    @Override // android.content.SharedPreferences
    @l1b
    public Set<String> getStringSet(String str, @l1b Set<String> set) {
        return decodeStringSet(str, set);
    }

    public int getValueActualSize(String str) {
        return valueSize(this.nativeHandle, str, true);
    }

    public int getValueSize(String str) {
        return valueSize(this.nativeHandle, str, false);
    }

    public long importFrom(MMKV mmkv) {
        return importFrom(this.nativeHandle, mmkv.nativeHandle);
    }

    public int importFromSharedPreferences(@kya SharedPreferences sharedPreferences) {
        Map<String, ?> all = sharedPreferences.getAll();
        if (all == null || all.size() <= 0) {
            return 0;
        }
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (key != null && value != null) {
                if (value instanceof Boolean) {
                    encodeBool(this.nativeHandle, key, ((Boolean) value).booleanValue());
                } else if (value instanceof Integer) {
                    encodeInt(this.nativeHandle, key, ((Integer) value).intValue());
                } else if (value instanceof Long) {
                    encodeLong(this.nativeHandle, key, ((Long) value).longValue());
                } else if (value instanceof Float) {
                    encodeFloat(this.nativeHandle, key, ((Float) value).floatValue());
                } else if (value instanceof Double) {
                    encodeDouble(this.nativeHandle, key, ((Double) value).doubleValue());
                } else if (value instanceof String) {
                    encodeString(this.nativeHandle, key, (String) value);
                } else if (value instanceof Set) {
                    encode(key, (Set<String>) value);
                } else {
                    simpleLog(fd9.LevelError, "unknown type: " + value.getClass());
                }
            }
        }
        return all.size();
    }

    public native boolean isMultiProcess();

    public native boolean isReadOnly();

    public native void lock();

    public native String mmapID();

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putBoolean(String str, boolean z) {
        encodeBool(this.nativeHandle, str, z);
        return this;
    }

    public SharedPreferences.Editor putBytes(String str, @l1b byte[] bArr) {
        encode(str, bArr);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putFloat(String str, float f2) {
        encodeFloat(this.nativeHandle, str, f2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putInt(String str, int i2) {
        encodeInt(this.nativeHandle, str, i2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putLong(String str, long j2) {
        encodeLong(this.nativeHandle, str, j2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putString(String str, @l1b String str2) {
        encodeString(this.nativeHandle, str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor putStringSet(String str, @l1b Set<String> set) {
        encode(str, set);
        return this;
    }

    public native boolean reKey(@l1b String str);

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }

    @Override // android.content.SharedPreferences.Editor
    public SharedPreferences.Editor remove(String str) {
        removeValueForKey(str);
        return this;
    }

    public void removeValueForKey(String str) {
        removeValueForKey(this.nativeHandle, str);
    }

    public native void removeValuesForKeys(String[] strArr);

    public void sync() {
        sync(true);
    }

    public long totalSize() {
        return totalSize(this.nativeHandle);
    }

    public native void trim();

    public native boolean tryLock();

    public native void unlock();

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }

    public int writeValueToNativeBuffer(String str, @kya tsa tsaVar) {
        return writeValueToNB(this.nativeHandle, str, tsaVar.a, tsaVar.b);
    }

    public boolean decodeBool(String str, boolean z) {
        return decodeBool(this.nativeHandle, str, z);
    }

    @l1b
    public byte[] decodeBytes(String str, @l1b byte[] bArr) {
        byte[] bArrDecodeBytes = decodeBytes(this.nativeHandle, str);
        return bArrDecodeBytes != null ? bArrDecodeBytes : bArr;
    }

    public double decodeDouble(String str, double d2) {
        return decodeDouble(this.nativeHandle, str, d2);
    }

    public float decodeFloat(String str, float f2) {
        return decodeFloat(this.nativeHandle, str, f2);
    }

    public int decodeInt(String str, int i2) {
        return decodeInt(this.nativeHandle, str, i2);
    }

    public long decodeLong(String str, long j2) {
        return decodeLong(this.nativeHandle, str, j2);
    }

    @l1b
    public <T extends Parcelable> T decodeParcelable(String str, Class<T> cls, @l1b T t2) {
        byte[] bArrDecodeBytes;
        Parcelable.Creator<?> creator;
        if (cls == null || (bArrDecodeBytes = decodeBytes(this.nativeHandle, str)) == null) {
            return t2;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArrDecodeBytes, 0, bArrDecodeBytes.length);
        parcelObtain.setDataPosition(0);
        try {
            try {
                String string = cls.toString();
                HashMap<String, Parcelable.Creator<?>> map = n;
                synchronized (map) {
                    try {
                        creator = map.get(string);
                        if (creator == null && (creator = (Parcelable.Creator) cls.getField("CREATOR").get(null)) != null) {
                            map.put(string, creator);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (creator != null) {
                    T t3 = (T) creator.createFromParcel(parcelObtain);
                    parcelObtain.recycle();
                    return t3;
                }
                throw new Exception("Parcelable protocol requires a non-null static Parcelable.Creator object called CREATOR on class " + string);
            } catch (Exception e2) {
                simpleLog(fd9.LevelError, e2.toString());
                parcelObtain.recycle();
                return t2;
            }
        } catch (Throwable th2) {
            parcelObtain.recycle();
            throw th2;
        }
    }

    @l1b
    public String decodeString(String str, @l1b String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    @l1b
    public Set<String> decodeStringSet(String str, @l1b Set<String> set) {
        return decodeStringSet(str, set, HashSet.class);
    }

    public boolean encode(String str, boolean z, int i2) {
        return encodeBool_2(this.nativeHandle, str, z, i2);
    }

    public SharedPreferences.Editor putBoolean(String str, boolean z, int i2) {
        encodeBool_2(this.nativeHandle, str, z, i2);
        return this;
    }

    public SharedPreferences.Editor putBytes(String str, @l1b byte[] bArr, int i2) {
        encode(str, bArr, i2);
        return this;
    }

    public SharedPreferences.Editor putFloat(String str, float f2, int i2) {
        encodeFloat_2(this.nativeHandle, str, f2, i2);
        return this;
    }

    public SharedPreferences.Editor putInt(String str, int i2, int i3) {
        encodeInt_2(this.nativeHandle, str, i2, i3);
        return this;
    }

    public SharedPreferences.Editor putLong(String str, long j2, int i2) {
        encodeLong_2(this.nativeHandle, str, j2, i2);
        return this;
    }

    public SharedPreferences.Editor putString(String str, @l1b String str2, int i2) {
        encodeString_2(this.nativeHandle, str, str2, i2);
        return this;
    }

    public SharedPreferences.Editor putStringSet(String str, @l1b Set<String> set, int i2) {
        encode(str, set, i2);
        return this;
    }

    @l1b
    public Set<String> decodeStringSet(String str, @l1b Set<String> set, Class<? extends Set> cls) {
        String[] strArrDecodeStringSet = decodeStringSet(this.nativeHandle, str);
        if (strArrDecodeStringSet == null) {
            return set;
        }
        try {
            Set<String> setNewInstance = cls.newInstance();
            setNewInstance.addAll(Arrays.asList(strArrDecodeStringSet));
            return setNewInstance;
        } catch (IllegalAccessException | InstantiationException unused) {
            return set;
        }
    }

    public boolean encode(String str, int i2) {
        return encodeInt(this.nativeHandle, str, i2);
    }

    public static String initialize(@kya Context context, fd9 fd9Var) {
        return initialize(context, context.getFilesDir().getAbsolutePath() + "/mmkv", null, fd9Var, null);
    }

    public boolean encode(String str, int i2, int i3) {
        return encodeInt_2(this.nativeHandle, str, i2, i3);
    }

    @kya
    public static MMKV defaultMMKV(int i2, @l1b String str) throws RuntimeException {
        if (f != null) {
            return a(getDefaultMMKV(i2, str), "DefaultMMKV", i2);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    @kya
    public static MMKV mmkvWithID(String str, int i2) throws RuntimeException {
        if (f != null) {
            return a(getMMKVWithID(str, i2, null, null, 0L), str, i2);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public boolean encode(String str, long j2) {
        return encodeLong(this.nativeHandle, str, j2);
    }

    public static String initialize(@kya Context context, b bVar) {
        return initialize(context, context.getFilesDir().getAbsolutePath() + "/mmkv", bVar, fd9.LevelInfo, null);
    }

    public boolean encode(String str, long j2, int i2) {
        return encodeLong_2(this.nativeHandle, str, j2, i2);
    }

    public boolean encode(String str, float f2) {
        return encodeFloat(this.nativeHandle, str, f2);
    }

    public boolean encode(String str, float f2, int i2) {
        return encodeFloat_2(this.nativeHandle, str, f2, i2);
    }

    public static String initialize(@kya Context context, b bVar, fd9 fd9Var) {
        return initialize(context, context.getFilesDir().getAbsolutePath() + "/mmkv", bVar, fd9Var, null);
    }

    @kya
    public static MMKV mmkvWithID(String str, int i2, long j2) throws RuntimeException {
        if (f != null) {
            return a(getMMKVWithID(str, i2, null, null, j2), str, i2);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public boolean encode(String str, double d2) {
        return encodeDouble(this.nativeHandle, str, d2);
    }

    public boolean encode(String str, double d2, int i2) {
        return encodeDouble_2(this.nativeHandle, str, d2, i2);
    }

    public static String initialize(Context context, String str) {
        return initialize(context, str, null, fd9.LevelInfo, null);
    }

    public boolean encode(String str, @l1b String str2) {
        return encodeString(this.nativeHandle, str, str2);
    }

    public boolean encode(String str, @l1b String str2, int i2) {
        return encodeString_2(this.nativeHandle, str, str2, i2);
    }

    public static String initialize(Context context, String str, fd9 fd9Var) {
        return initialize(context, str, null, fd9Var, null);
    }

    @kya
    public static MMKV mmkvWithID(String str, int i2, @l1b String str2) throws RuntimeException {
        if (f != null) {
            return a(getMMKVWithID(str, i2, str2, null, 0L), str, i2);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public boolean encode(String str, @l1b Set<String> set) {
        return encodeSet(this.nativeHandle, str, set == null ? null : (String[]) set.toArray(new String[0]));
    }

    public static String initialize(Context context, String str, b bVar) {
        return initialize(context, str, bVar, fd9.LevelInfo, null);
    }

    public boolean encode(String str, @l1b Set<String> set, int i2) {
        return encodeSet_2(this.nativeHandle, str, set == null ? null : (String[]) set.toArray(new String[0]), i2);
    }

    public boolean encode(String str, @l1b byte[] bArr) {
        return encodeBytes(this.nativeHandle, str, bArr);
    }

    public static String initialize(Context context, String str, b bVar, fd9 fd9Var) {
        return initialize(context, str, bVar, fd9Var, null);
    }

    public boolean encode(String str, @l1b byte[] bArr, int i2) {
        return encodeBytes_2(this.nativeHandle, str, bArr, i2);
    }

    public static String initialize(@kya Context context, String str, b bVar, fd9 fd9Var, ed9 ed9Var) {
        boolean z;
        long j2;
        if (Process.is64Bit()) {
            String absolutePath = context.getCacheDir().getAbsolutePath();
            u = ed9Var;
            long nativeLogHandler = 0;
            if (ed9Var != null) {
                if (ed9Var.wantLogRedirecting()) {
                    v = true;
                    nativeLogHandler = ed9Var.getNativeLogHandler();
                }
                j2 = nativeLogHandler;
                z = true;
            } else {
                z = false;
                j2 = 0;
            }
            String strDoInitialize = doInitialize(str, absolutePath, bVar, fd9Var, v, z, j2);
            if ((context.getApplicationInfo().flags & 2) == 0) {
                disableProcessModeChecker();
            } else {
                enableProcessModeChecker();
            }
            return strDoInitialize;
        }
        throw new g4h("MMKV 2.0+ requires 64-bit App, use 1.3.x instead.");
    }

    @kya
    public static MMKV mmkvWithID(String str, String str2) throws RuntimeException {
        if (f != null) {
            return a(getMMKVWithID(str, 1, null, str2, 0L), str, 1);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    public boolean encode(String str, @l1b Parcelable parcelable) {
        if (parcelable == null) {
            return encodeBytes(this.nativeHandle, str, null);
        }
        return encodeBytes(this.nativeHandle, str, getParcelableByte(parcelable));
    }

    public boolean encode(String str, @l1b Parcelable parcelable, int i2) {
        if (parcelable == null) {
            return encodeBytes_2(this.nativeHandle, str, null, i2);
        }
        return encodeBytes_2(this.nativeHandle, str, getParcelableByte(parcelable), i2);
    }

    @kya
    public static MMKV mmkvWithID(String str, String str2, long j2) throws RuntimeException {
        if (f != null) {
            return a(getMMKVWithID(str, 1, null, str2, j2), str, 1);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    @kya
    public static MMKV mmkvWithID(String str, int i2, @l1b String str2, String str3, long j2) throws RuntimeException {
        if (f != null) {
            return a(getMMKVWithID(str, i2, str2, str3, j2), str, i2);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    @Deprecated
    public static String initialize(String str) {
        return doInitialize(str, str + "/.tmp", null, fd9.LevelInfo, false, false, 0L);
    }

    @kya
    public static MMKV mmkvWithID(String str, int i2, @l1b String str2, String str3) throws RuntimeException {
        if (f != null) {
            return a(getMMKVWithID(str, i2, str2, str3, 0L), str, i2);
        }
        throw new IllegalStateException("You should Call MMKV.initialize() first.");
    }

    @Deprecated
    public static String initialize(String str, fd9 fd9Var) {
        return doInitialize(str, str + "/.tmp", null, fd9Var, false, false, 0L);
    }

    @Deprecated
    public static String initialize(String str, b bVar) {
        return doInitialize(str, str + "/.tmp", bVar, fd9.LevelInfo, false, false, 0L);
    }

    @Deprecated
    public static String initialize(String str, b bVar, fd9 fd9Var) {
        return doInitialize(str, str + "/.tmp", bVar, fd9Var, false, false, 0L);
    }
}
