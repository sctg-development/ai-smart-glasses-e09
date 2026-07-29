package com.google.android.gms.dynamite;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CrashUtils;
import com.google.android.gms.common.util.DynamiteApi;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import defpackage.an4;
import defpackage.j9h;
import defpackage.kya;
import defpackage.rf0;
import defpackage.zm4;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes4.dex */
@KeepForSdk
public final class DynamiteModule {

    @KeepForSdk
    public static final int LOCAL = -1;

    @KeepForSdk
    public static final int NONE = 0;

    @KeepForSdk
    public static final int NO_SELECTION = 0;

    @KeepForSdk
    public static final int REMOTE = 1;
    private static Boolean zzc = null;
    private static String zzd = null;
    private static boolean zze = false;
    private static int zzf = -1;
    private static Boolean zzg;
    private static zzp zzl;
    private static zzq zzm;
    private final Context zzk;
    private static final ThreadLocal zzh = new ThreadLocal();
    private static final ThreadLocal zzi = new zze();
    private static final VersionPolicy.IVersions zzj = new zzf();

    @kya
    @KeepForSdk
    public static final VersionPolicy PREFER_REMOTE = new zzg();

    @kya
    @KeepForSdk
    public static final VersionPolicy PREFER_LOCAL = new zzh();

    @kya
    @KeepForSdk
    public static final VersionPolicy PREFER_REMOTE_VERSION_NO_FORCE_STAGING = new zzi();

    @kya
    @KeepForSdk
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION = new zzj();

    @kya
    @KeepForSdk
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = new zzk();

    @kya
    @KeepForSdk
    public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION = new zzl();

    @kya
    public static final VersionPolicy zza = new zzm();

    @kya
    public static final VersionPolicy zzb = new zzc();

    @DynamiteApi
    public static class DynamiteLoaderClassLoader {

        @kya
        public static ClassLoader sClassLoader;
    }

    @KeepForSdk
    public static class LoadingException extends Exception {
        public /* synthetic */ LoadingException(String str, Throwable th, byte[] bArr) {
            super(str, th);
        }

        public /* synthetic */ LoadingException(String str, byte[] bArr) {
            super(str);
        }
    }

    public interface VersionPolicy {

        @KeepForSdk
        public interface IVersions {
            int zza(@kya Context context, @kya String str, boolean z) throws LoadingException;

            int zzb(@kya Context context, @kya String str);
        }

        @KeepForSdk
        public static class SelectionResult {

            @KeepForSdk
            public int localVersion = 0;

            @KeepForSdk
            public int remoteVersion = 0;

            @KeepForSdk
            public int selection = 0;
        }

        @kya
        @KeepForSdk
        SelectionResult selectModule(@kya Context context, @kya String str, @kya IVersions iVersions) throws LoadingException;
    }

    private DynamiteModule(Context context) {
        Preconditions.checkNotNull(context);
        this.zzk = context;
    }

    @KeepForSdk
    public static int getLocalVersion(@kya Context context, @kya String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (Objects.equal(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String strValueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 50 + String.valueOf(str).length() + 1);
            sb2.append("Module descriptor id '");
            sb2.append(strValueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e.getMessage())));
            return 0;
        }
    }

    @KeepForSdk
    public static int getRemoteVersion(@kya Context context, @kya String str) {
        return zza(context, str, false);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x025e A[Catch: all -> 0x016c, LoadingException -> 0x0171, RemoteException -> 0x0176, TryCatch #8 {RemoteException -> 0x0176, LoadingException -> 0x0171, all -> 0x016c, blocks: (B:34:0x00ee, B:40:0x00fa, B:42:0x0101, B:43:0x0134, B:47:0x013a, B:49:0x0142, B:51:0x0146, B:52:0x0152, B:59:0x015f, B:67:0x018e, B:69:0x0196, B:70:0x019d, B:71:0x01a5, B:66:0x017b, B:74:0x01a8, B:75:0x01a9, B:76:0x01b1, B:77:0x01b2, B:78:0x01ba, B:81:0x01bd, B:82:0x01be, B:84:0x01f5, B:86:0x01fc, B:88:0x0204, B:94:0x023d, B:96:0x0243, B:97:0x024c, B:98:0x0254, B:89:0x0213, B:90:0x021b, B:92:0x021e, B:93:0x022e, B:99:0x0255, B:100:0x025d, B:101:0x025e, B:102:0x0266, B:108:0x0273), top: B:157:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0269 A[Catch: all -> 0x0267, TRY_ENTER, TryCatch #5 {, blocks: (B:35:0x00ef, B:37:0x00f5, B:38:0x00f7, B:105:0x0269, B:106:0x0271), top: B:154:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:125:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:126:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:129:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ef A[Catch: all -> 0x00c1, TryCatch #0 {all -> 0x00c1, blocks: (B:5:0x0043, B:9:0x00ba, B:16:0x00c6, B:19:0x00cc, B:32:0x00ea, B:109:0x0274, B:110:0x027f, B:118:0x028f, B:120:0x02b7, B:122:0x02c6, B:132:0x02e6, B:133:0x02ee, B:113:0x0282, B:114:0x0283, B:115:0x028b, B:134:0x02ef, B:135:0x0310, B:136:0x0311, B:137:0x0361), top: B:149:0x0043 }] */
    /* JADX WARN: Code duplicated, block: B:154:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x0135 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x00cc A[Catch: all -> 0x00c1, TRY_LEAVE, TryCatch #0 {all -> 0x00c1, blocks: (B:5:0x0043, B:9:0x00ba, B:16:0x00c6, B:19:0x00cc, B:32:0x00ea, B:109:0x0274, B:110:0x027f, B:118:0x028f, B:120:0x02b7, B:122:0x02c6, B:132:0x02e6, B:133:0x02ee, B:113:0x0282, B:114:0x0283, B:115:0x028b, B:134:0x02ef, B:135:0x0310, B:136:0x0311, B:137:0x0361), top: B:149:0x0043 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:23:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:26:0x00df  */
    /* JADX WARN: Code duplicated, block: B:29:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f5 A[Catch: all -> 0x0267, TryCatch #5 {, blocks: (B:35:0x00ef, B:37:0x00f5, B:38:0x00f7, B:105:0x0269, B:106:0x0271), top: B:154:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00fa A[Catch: all -> 0x016c, LoadingException -> 0x0171, RemoteException -> 0x0176, TRY_ENTER, TryCatch #8 {RemoteException -> 0x0176, LoadingException -> 0x0171, all -> 0x016c, blocks: (B:34:0x00ee, B:40:0x00fa, B:42:0x0101, B:43:0x0134, B:47:0x013a, B:49:0x0142, B:51:0x0146, B:52:0x0152, B:59:0x015f, B:67:0x018e, B:69:0x0196, B:70:0x019d, B:71:0x01a5, B:66:0x017b, B:74:0x01a8, B:75:0x01a9, B:76:0x01b1, B:77:0x01b2, B:78:0x01ba, B:81:0x01bd, B:82:0x01be, B:84:0x01f5, B:86:0x01fc, B:88:0x0204, B:94:0x023d, B:96:0x0243, B:97:0x024c, B:98:0x0254, B:89:0x0213, B:90:0x021b, B:92:0x021e, B:93:0x022e, B:99:0x0255, B:100:0x025d, B:101:0x025e, B:102:0x0266, B:108:0x0273), top: B:157:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0101 A[Catch: all -> 0x016c, LoadingException -> 0x0171, RemoteException -> 0x0176, TryCatch #8 {RemoteException -> 0x0176, LoadingException -> 0x0171, all -> 0x016c, blocks: (B:34:0x00ee, B:40:0x00fa, B:42:0x0101, B:43:0x0134, B:47:0x013a, B:49:0x0142, B:51:0x0146, B:52:0x0152, B:59:0x015f, B:67:0x018e, B:69:0x0196, B:70:0x019d, B:71:0x01a5, B:66:0x017b, B:74:0x01a8, B:75:0x01a9, B:76:0x01b1, B:77:0x01b2, B:78:0x01ba, B:81:0x01bd, B:82:0x01be, B:84:0x01f5, B:86:0x01fc, B:88:0x0204, B:94:0x023d, B:96:0x0243, B:97:0x024c, B:98:0x0254, B:89:0x0213, B:90:0x021b, B:92:0x021e, B:93:0x022e, B:99:0x0255, B:100:0x025d, B:101:0x025e, B:102:0x0266, B:108:0x0273), top: B:157:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:47:0x013a A[Catch: all -> 0x016c, LoadingException -> 0x0171, RemoteException -> 0x0176, TRY_ENTER, TryCatch #8 {RemoteException -> 0x0176, LoadingException -> 0x0171, all -> 0x016c, blocks: (B:34:0x00ee, B:40:0x00fa, B:42:0x0101, B:43:0x0134, B:47:0x013a, B:49:0x0142, B:51:0x0146, B:52:0x0152, B:59:0x015f, B:67:0x018e, B:69:0x0196, B:70:0x019d, B:71:0x01a5, B:66:0x017b, B:74:0x01a8, B:75:0x01a9, B:76:0x01b1, B:77:0x01b2, B:78:0x01ba, B:81:0x01bd, B:82:0x01be, B:84:0x01f5, B:86:0x01fc, B:88:0x0204, B:94:0x023d, B:96:0x0243, B:97:0x024c, B:98:0x0254, B:89:0x0213, B:90:0x021b, B:92:0x021e, B:93:0x022e, B:99:0x0255, B:100:0x025d, B:101:0x025e, B:102:0x0266, B:108:0x0273), top: B:157:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01b2 A[Catch: all -> 0x016c, LoadingException -> 0x0171, RemoteException -> 0x0176, TryCatch #8 {RemoteException -> 0x0176, LoadingException -> 0x0171, all -> 0x016c, blocks: (B:34:0x00ee, B:40:0x00fa, B:42:0x0101, B:43:0x0134, B:47:0x013a, B:49:0x0142, B:51:0x0146, B:52:0x0152, B:59:0x015f, B:67:0x018e, B:69:0x0196, B:70:0x019d, B:71:0x01a5, B:66:0x017b, B:74:0x01a8, B:75:0x01a9, B:76:0x01b1, B:77:0x01b2, B:78:0x01ba, B:81:0x01bd, B:82:0x01be, B:84:0x01f5, B:86:0x01fc, B:88:0x0204, B:94:0x023d, B:96:0x0243, B:97:0x024c, B:98:0x0254, B:89:0x0213, B:90:0x021b, B:92:0x021e, B:93:0x022e, B:99:0x0255, B:100:0x025d, B:101:0x025e, B:102:0x0266, B:108:0x0273), top: B:157:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01be A[Catch: all -> 0x016c, LoadingException -> 0x0171, RemoteException -> 0x0176, TryCatch #8 {RemoteException -> 0x0176, LoadingException -> 0x0171, all -> 0x016c, blocks: (B:34:0x00ee, B:40:0x00fa, B:42:0x0101, B:43:0x0134, B:47:0x013a, B:49:0x0142, B:51:0x0146, B:52:0x0152, B:59:0x015f, B:67:0x018e, B:69:0x0196, B:70:0x019d, B:71:0x01a5, B:66:0x017b, B:74:0x01a8, B:75:0x01a9, B:76:0x01b1, B:77:0x01b2, B:78:0x01ba, B:81:0x01bd, B:82:0x01be, B:84:0x01f5, B:86:0x01fc, B:88:0x0204, B:94:0x023d, B:96:0x0243, B:97:0x024c, B:98:0x0254, B:89:0x0213, B:90:0x021b, B:92:0x021e, B:93:0x022e, B:99:0x0255, B:100:0x025d, B:101:0x025e, B:102:0x0266, B:108:0x0273), top: B:157:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01f5 A[Catch: all -> 0x016c, LoadingException -> 0x0171, RemoteException -> 0x0176, TryCatch #8 {RemoteException -> 0x0176, LoadingException -> 0x0171, all -> 0x016c, blocks: (B:34:0x00ee, B:40:0x00fa, B:42:0x0101, B:43:0x0134, B:47:0x013a, B:49:0x0142, B:51:0x0146, B:52:0x0152, B:59:0x015f, B:67:0x018e, B:69:0x0196, B:70:0x019d, B:71:0x01a5, B:66:0x017b, B:74:0x01a8, B:75:0x01a9, B:76:0x01b1, B:77:0x01b2, B:78:0x01ba, B:81:0x01bd, B:82:0x01be, B:84:0x01f5, B:86:0x01fc, B:88:0x0204, B:94:0x023d, B:96:0x0243, B:97:0x024c, B:98:0x0254, B:89:0x0213, B:90:0x021b, B:92:0x021e, B:93:0x022e, B:99:0x0255, B:100:0x025d, B:101:0x025e, B:102:0x0266, B:108:0x0273), top: B:157:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01fc A[Catch: all -> 0x016c, LoadingException -> 0x0171, RemoteException -> 0x0176, TryCatch #8 {RemoteException -> 0x0176, LoadingException -> 0x0171, all -> 0x016c, blocks: (B:34:0x00ee, B:40:0x00fa, B:42:0x0101, B:43:0x0134, B:47:0x013a, B:49:0x0142, B:51:0x0146, B:52:0x0152, B:59:0x015f, B:67:0x018e, B:69:0x0196, B:70:0x019d, B:71:0x01a5, B:66:0x017b, B:74:0x01a8, B:75:0x01a9, B:76:0x01b1, B:77:0x01b2, B:78:0x01ba, B:81:0x01bd, B:82:0x01be, B:84:0x01f5, B:86:0x01fc, B:88:0x0204, B:94:0x023d, B:96:0x0243, B:97:0x024c, B:98:0x0254, B:89:0x0213, B:90:0x021b, B:92:0x021e, B:93:0x022e, B:99:0x0255, B:100:0x025d, B:101:0x025e, B:102:0x0266, B:108:0x0273), top: B:157:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0204 A[Catch: all -> 0x016c, LoadingException -> 0x0171, RemoteException -> 0x0176, TryCatch #8 {RemoteException -> 0x0176, LoadingException -> 0x0171, all -> 0x016c, blocks: (B:34:0x00ee, B:40:0x00fa, B:42:0x0101, B:43:0x0134, B:47:0x013a, B:49:0x0142, B:51:0x0146, B:52:0x0152, B:59:0x015f, B:67:0x018e, B:69:0x0196, B:70:0x019d, B:71:0x01a5, B:66:0x017b, B:74:0x01a8, B:75:0x01a9, B:76:0x01b1, B:77:0x01b2, B:78:0x01ba, B:81:0x01bd, B:82:0x01be, B:84:0x01f5, B:86:0x01fc, B:88:0x0204, B:94:0x023d, B:96:0x0243, B:97:0x024c, B:98:0x0254, B:89:0x0213, B:90:0x021b, B:92:0x021e, B:93:0x022e, B:99:0x0255, B:100:0x025d, B:101:0x025e, B:102:0x0266, B:108:0x0273), top: B:157:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0213 A[Catch: all -> 0x016c, LoadingException -> 0x0171, RemoteException -> 0x0176, TryCatch #8 {RemoteException -> 0x0176, LoadingException -> 0x0171, all -> 0x016c, blocks: (B:34:0x00ee, B:40:0x00fa, B:42:0x0101, B:43:0x0134, B:47:0x013a, B:49:0x0142, B:51:0x0146, B:52:0x0152, B:59:0x015f, B:67:0x018e, B:69:0x0196, B:70:0x019d, B:71:0x01a5, B:66:0x017b, B:74:0x01a8, B:75:0x01a9, B:76:0x01b1, B:77:0x01b2, B:78:0x01ba, B:81:0x01bd, B:82:0x01be, B:84:0x01f5, B:86:0x01fc, B:88:0x0204, B:94:0x023d, B:96:0x0243, B:97:0x024c, B:98:0x0254, B:89:0x0213, B:90:0x021b, B:92:0x021e, B:93:0x022e, B:99:0x0255, B:100:0x025d, B:101:0x025e, B:102:0x0266, B:108:0x0273), top: B:157:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:91:0x021c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x021e A[Catch: all -> 0x016c, LoadingException -> 0x0171, RemoteException -> 0x0176, TryCatch #8 {RemoteException -> 0x0176, LoadingException -> 0x0171, all -> 0x016c, blocks: (B:34:0x00ee, B:40:0x00fa, B:42:0x0101, B:43:0x0134, B:47:0x013a, B:49:0x0142, B:51:0x0146, B:52:0x0152, B:59:0x015f, B:67:0x018e, B:69:0x0196, B:70:0x019d, B:71:0x01a5, B:66:0x017b, B:74:0x01a8, B:75:0x01a9, B:76:0x01b1, B:77:0x01b2, B:78:0x01ba, B:81:0x01bd, B:82:0x01be, B:84:0x01f5, B:86:0x01fc, B:88:0x0204, B:94:0x023d, B:96:0x0243, B:97:0x024c, B:98:0x0254, B:89:0x0213, B:90:0x021b, B:92:0x021e, B:93:0x022e, B:99:0x0255, B:100:0x025d, B:101:0x025e, B:102:0x0266, B:108:0x0273), top: B:157:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:93:0x022e A[Catch: all -> 0x016c, LoadingException -> 0x0171, RemoteException -> 0x0176, TryCatch #8 {RemoteException -> 0x0176, LoadingException -> 0x0171, all -> 0x016c, blocks: (B:34:0x00ee, B:40:0x00fa, B:42:0x0101, B:43:0x0134, B:47:0x013a, B:49:0x0142, B:51:0x0146, B:52:0x0152, B:59:0x015f, B:67:0x018e, B:69:0x0196, B:70:0x019d, B:71:0x01a5, B:66:0x017b, B:74:0x01a8, B:75:0x01a9, B:76:0x01b1, B:77:0x01b2, B:78:0x01ba, B:81:0x01bd, B:82:0x01be, B:84:0x01f5, B:86:0x01fc, B:88:0x0204, B:94:0x023d, B:96:0x0243, B:97:0x024c, B:98:0x0254, B:89:0x0213, B:90:0x021b, B:92:0x021e, B:93:0x022e, B:99:0x0255, B:100:0x025d, B:101:0x025e, B:102:0x0266, B:108:0x0273), top: B:157:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0243 A[Catch: all -> 0x016c, LoadingException -> 0x0171, RemoteException -> 0x0176, TryCatch #8 {RemoteException -> 0x0176, LoadingException -> 0x0171, all -> 0x016c, blocks: (B:34:0x00ee, B:40:0x00fa, B:42:0x0101, B:43:0x0134, B:47:0x013a, B:49:0x0142, B:51:0x0146, B:52:0x0152, B:59:0x015f, B:67:0x018e, B:69:0x0196, B:70:0x019d, B:71:0x01a5, B:66:0x017b, B:74:0x01a8, B:75:0x01a9, B:76:0x01b1, B:77:0x01b2, B:78:0x01ba, B:81:0x01bd, B:82:0x01be, B:84:0x01f5, B:86:0x01fc, B:88:0x0204, B:94:0x023d, B:96:0x0243, B:97:0x024c, B:98:0x0254, B:89:0x0213, B:90:0x021b, B:92:0x021e, B:93:0x022e, B:99:0x0255, B:100:0x025d, B:101:0x025e, B:102:0x0266, B:108:0x0273), top: B:157:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:97:0x024c A[Catch: all -> 0x016c, LoadingException -> 0x0171, RemoteException -> 0x0176, TryCatch #8 {RemoteException -> 0x0176, LoadingException -> 0x0171, all -> 0x016c, blocks: (B:34:0x00ee, B:40:0x00fa, B:42:0x0101, B:43:0x0134, B:47:0x013a, B:49:0x0142, B:51:0x0146, B:52:0x0152, B:59:0x015f, B:67:0x018e, B:69:0x0196, B:70:0x019d, B:71:0x01a5, B:66:0x017b, B:74:0x01a8, B:75:0x01a9, B:76:0x01b1, B:77:0x01b2, B:78:0x01ba, B:81:0x01bd, B:82:0x01be, B:84:0x01f5, B:86:0x01fc, B:88:0x0204, B:94:0x023d, B:96:0x0243, B:97:0x024c, B:98:0x0254, B:89:0x0213, B:90:0x021b, B:92:0x021e, B:93:0x022e, B:99:0x0255, B:100:0x025d, B:101:0x025e, B:102:0x0266, B:108:0x0273), top: B:157:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0255 A[Catch: all -> 0x016c, LoadingException -> 0x0171, RemoteException -> 0x0176, TryCatch #8 {RemoteException -> 0x0176, LoadingException -> 0x0171, all -> 0x016c, blocks: (B:34:0x00ee, B:40:0x00fa, B:42:0x0101, B:43:0x0134, B:47:0x013a, B:49:0x0142, B:51:0x0146, B:52:0x0152, B:59:0x015f, B:67:0x018e, B:69:0x0196, B:70:0x019d, B:71:0x01a5, B:66:0x017b, B:74:0x01a8, B:75:0x01a9, B:76:0x01b1, B:77:0x01b2, B:78:0x01ba, B:81:0x01bd, B:82:0x01be, B:84:0x01f5, B:86:0x01fc, B:88:0x0204, B:94:0x023d, B:96:0x0243, B:97:0x024c, B:98:0x0254, B:89:0x0213, B:90:0x021b, B:92:0x021e, B:93:0x022e, B:99:0x0255, B:100:0x025d, B:101:0x025e, B:102:0x0266, B:108:0x0273), top: B:157:0x00ee }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r30v0, types: [com.google.android.gms.dynamite.DynamiteModule$VersionPolicy] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v9, types: [android.content.Context] */
    @kya
    @KeepForSdk
    public static DynamiteModule load(@kya Context context, @kya VersionPolicy versionPolicy, @kya String str) throws LoadingException {
        ?? r4;
        int i;
        DynamiteModule dynamiteModuleZze;
        Cursor cursor;
        int i2;
        Boolean bool;
        zzp zzpVarZzg;
        int iZzi;
        IObjectWrapper iObjectWrapperZze;
        Object objUnwrap;
        zzn zznVar;
        zzq zzqVar;
        zzn zznVar2;
        boolean z;
        IObjectWrapper iObjectWrapperZze2;
        Cursor cursor2;
        String str2 = j9h.c;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new LoadingException("null application Context", null);
        }
        ThreadLocal threadLocal = zzh;
        zzn zznVar3 = (zzn) threadLocal.get();
        zzn zznVar4 = new zzn(null);
        threadLocal.set(zznVar4);
        ThreadLocal threadLocal2 = zzi;
        Long l = (Long) threadLocal2.get();
        long jLongValue = l.longValue();
        try {
            threadLocal2.set(Long.valueOf(SystemClock.uptimeMillis()));
            VersionPolicy.SelectionResult selectionResultSelectModule = versionPolicy.selectModule(context, str, zzj);
            int i3 = selectionResultSelectModule.localVersion;
            int i4 = selectionResultSelectModule.remoteVersion;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 26 + String.valueOf(i3).length() + 19 + String.valueOf(str).length() + 1 + String.valueOf(i4).length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(j9h.c);
            sb.append(i3);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(j9h.c);
            sb.append(i4);
            Log.i("DynamiteModule", sb.toString());
            int i5 = selectionResultSelectModule.selection;
            if (i5 != 0) {
                if (i5 != -1) {
                    if (i5 == 1 || selectionResultSelectModule.remoteVersion != 0) {
                        if (i5 == -1) {
                            DynamiteModule dynamiteModuleZze2 = zze(applicationContext, str);
                            if (jLongValue == 0) {
                                threadLocal2.remove();
                            } else {
                                threadLocal2.set(l);
                            }
                            cursor2 = zznVar4.zza;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(zznVar3);
                            return dynamiteModuleZze2;
                        }
                        if (i5 == 1) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i5).length() + 36);
                            sb2.append("VersionPolicy returned invalid code:");
                            sb2.append(i5);
                            throw new LoadingException(sb2.toString(), null);
                        }
                        try {
                            try {
                                i2 = selectionResultSelectModule.remoteVersion;
                                try {
                                    synchronized (DynamiteModule.class) {
                                        if (zzb(context)) {
                                            throw new LoadingException("Remote loading disabled", null);
                                        }
                                        bool = zzc;
                                    }
                                    if (bool != null) {
                                        throw new LoadingException("Failed to determine which loading route to use.", null);
                                    }
                                    if (bool.booleanValue()) {
                                        StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i2).length());
                                        sb3.append("Selected remote version of ");
                                        sb3.append(str);
                                        sb3.append(", version >= ");
                                        sb3.append(i2);
                                        Log.i("DynamiteModule", sb3.toString());
                                        synchronized (DynamiteModule.class) {
                                            zzqVar = zzm;
                                        }
                                        if (zzqVar != null) {
                                            throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                        }
                                        zznVar2 = (zzn) threadLocal.get();
                                        if (zznVar2 != null || zznVar2.zza == null) {
                                            throw new LoadingException("No result cursor", null);
                                        }
                                        Context applicationContext2 = context.getApplicationContext();
                                        Cursor cursor3 = zznVar2.zza;
                                        ObjectWrapper.wrap(null);
                                        synchronized (DynamiteModule.class) {
                                            z = zzf >= 2;
                                        }
                                        if (z) {
                                            iObjectWrapperZze2 = zzqVar.zzf(ObjectWrapper.wrap(applicationContext2), str, i2, ObjectWrapper.wrap(cursor3));
                                        } else {
                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                            iObjectWrapperZze2 = zzqVar.zze(ObjectWrapper.wrap(applicationContext2), str, i2, ObjectWrapper.wrap(cursor3));
                                        }
                                        Context context2 = (Context) ObjectWrapper.unwrap(iObjectWrapperZze2);
                                        if (context2 == null) {
                                            throw new LoadingException("Failed to get module context", null);
                                        }
                                        dynamiteModuleZze = new DynamiteModule(context2);
                                    } else {
                                        StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i2).length());
                                        sb4.append("Selected remote version of ");
                                        sb4.append(str);
                                        sb4.append(", version >= ");
                                        sb4.append(i2);
                                        Log.i("DynamiteModule", sb4.toString());
                                        zzpVarZzg = zzg(context);
                                        if (zzpVarZzg != null) {
                                            throw new LoadingException("Failed to create IDynamiteLoader.", null);
                                        }
                                        iZzi = zzpVarZzg.zzi();
                                        if (iZzi >= 3) {
                                            zznVar = (zzn) threadLocal.get();
                                            if (zznVar != null) {
                                                throw new LoadingException("No cached result cursor holder", null);
                                            }
                                            iObjectWrapperZze = zzpVarZzg.zzk(ObjectWrapper.wrap(context), str, i2, ObjectWrapper.wrap(zznVar.zza));
                                        } else if (iZzi == 2) {
                                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                                            iObjectWrapperZze = zzpVarZzg.zzg(ObjectWrapper.wrap(context), str, i2);
                                        } else {
                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                            iObjectWrapperZze = zzpVarZzg.zze(ObjectWrapper.wrap(context), str, i2);
                                        }
                                        objUnwrap = ObjectWrapper.unwrap(iObjectWrapperZze);
                                        if (objUnwrap != null) {
                                            throw new LoadingException("Failed to load remote module.", null);
                                        }
                                        dynamiteModuleZze = new DynamiteModule((Context) objUnwrap);
                                    }
                                    if (jLongValue == 0) {
                                        zzi.remove();
                                    } else {
                                        zzi.set(l);
                                    }
                                    cursor = zznVar4.zza;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    zzh.set(zznVar3);
                                    return dynamiteModuleZze;
                                } catch (RemoteException e) {
                                    throw new LoadingException("Failed to load remote module.", e, null);
                                } catch (LoadingException e2) {
                                    throw e2;
                                } catch (Throwable th) {
                                    CrashUtils.addDynamiteErrorToDropBox(context, th);
                                    throw new LoadingException("Failed to load remote module.", th, null);
                                }
                            } catch (LoadingException e3) {
                                e = e3;
                                r4 = context;
                                String message = e.getMessage();
                                StringBuilder sb5 = new StringBuilder(String.valueOf(message).length() + 30);
                                sb5.append("Failed to load remote module: ");
                                sb5.append(message);
                                Log.w("DynamiteModule", sb5.toString());
                                i = selectionResultSelectModule.localVersion;
                                if (i != 0 || versionPolicy.selectModule(r4, str, new zzo(i, 0)).selection != -1) {
                                    throw new LoadingException("Remote load failed. No local fallback found.", e, null);
                                }
                                dynamiteModuleZze = zze(applicationContext, str);
                            }
                        } catch (LoadingException e4) {
                            e = e4;
                            r4 = str2;
                            String message2 = e.getMessage();
                            StringBuilder sb6 = new StringBuilder(String.valueOf(message2).length() + 30);
                            sb6.append("Failed to load remote module: ");
                            sb6.append(message2);
                            Log.w("DynamiteModule", sb6.toString());
                            i = selectionResultSelectModule.localVersion;
                            if (i != 0) {
                            }
                            throw new LoadingException("Remote load failed. No local fallback found.", e, null);
                        }
                    }
                } else if (selectionResultSelectModule.localVersion != 0) {
                    i5 = -1;
                    if (i5 == 1) {
                    }
                    if (i5 == -1) {
                        DynamiteModule dynamiteModuleZze3 = zze(applicationContext, str);
                        if (jLongValue == 0) {
                            threadLocal2.remove();
                        } else {
                            threadLocal2.set(l);
                        }
                        cursor2 = zznVar4.zza;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        threadLocal.set(zznVar3);
                        return dynamiteModuleZze3;
                    }
                    if (i5 == 1) {
                        StringBuilder sb7 = new StringBuilder(String.valueOf(i5).length() + 36);
                        sb7.append("VersionPolicy returned invalid code:");
                        sb7.append(i5);
                        throw new LoadingException(sb7.toString(), null);
                    }
                    i2 = selectionResultSelectModule.remoteVersion;
                    synchronized (DynamiteModule.class) {
                        if (zzb(context)) {
                            throw new LoadingException("Remote loading disabled", null);
                        }
                        bool = zzc;
                        if (bool != null) {
                            throw new LoadingException("Failed to determine which loading route to use.", null);
                        }
                        if (bool.booleanValue()) {
                            StringBuilder sb8 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i2).length());
                            sb8.append("Selected remote version of ");
                            sb8.append(str);
                            sb8.append(", version >= ");
                            sb8.append(i2);
                            Log.i("DynamiteModule", sb8.toString());
                            synchronized (DynamiteModule.class) {
                                zzqVar = zzm;
                                if (zzqVar != null) {
                                    throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                }
                                zznVar2 = (zzn) threadLocal.get();
                                if (zznVar2 != null) {
                                }
                                throw new LoadingException("No result cursor", null);
                            }
                        }
                        StringBuilder sb9 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i2).length());
                        sb9.append("Selected remote version of ");
                        sb9.append(str);
                        sb9.append(", version >= ");
                        sb9.append(i2);
                        Log.i("DynamiteModule", sb9.toString());
                        zzpVarZzg = zzg(context);
                        if (zzpVarZzg != null) {
                            throw new LoadingException("Failed to create IDynamiteLoader.", null);
                        }
                        iZzi = zzpVarZzg.zzi();
                        if (iZzi >= 3) {
                            zznVar = (zzn) threadLocal.get();
                            if (zznVar != null) {
                                throw new LoadingException("No cached result cursor holder", null);
                            }
                            iObjectWrapperZze = zzpVarZzg.zzk(ObjectWrapper.wrap(context), str, i2, ObjectWrapper.wrap(zznVar.zza));
                        } else if (iZzi == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                            iObjectWrapperZze = zzpVarZzg.zzg(ObjectWrapper.wrap(context), str, i2);
                        } else {
                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                            iObjectWrapperZze = zzpVarZzg.zze(ObjectWrapper.wrap(context), str, i2);
                        }
                        objUnwrap = ObjectWrapper.unwrap(iObjectWrapperZze);
                        if (objUnwrap != null) {
                            throw new LoadingException("Failed to load remote module.", null);
                        }
                        dynamiteModuleZze = new DynamiteModule((Context) objUnwrap);
                        if (jLongValue == 0) {
                            zzi.remove();
                        } else {
                            zzi.set(l);
                        }
                        cursor = zznVar4.zza;
                        if (cursor != null) {
                            cursor.close();
                        }
                        zzh.set(zznVar3);
                        return dynamiteModuleZze;
                    }
                }
            }
            int i6 = selectionResultSelectModule.localVersion;
            int i7 = selectionResultSelectModule.remoteVersion;
            StringBuilder sb10 = new StringBuilder(String.valueOf(str).length() + 46 + String.valueOf(i6).length() + 23 + String.valueOf(i7).length() + 1);
            sb10.append("No acceptable module ");
            sb10.append(str);
            sb10.append(" found. Local version is ");
            sb10.append(i6);
            sb10.append(" and remote version is ");
            sb10.append(i7);
            sb10.append(".");
            throw new LoadingException(sb10.toString(), null);
        } catch (Throwable th2) {
            if (jLongValue == 0) {
                zzi.remove();
            } else {
                zzi.set(l);
            }
            Cursor cursor4 = zznVar4.zza;
            if (cursor4 != null) {
                cursor4.close();
            }
            zzh.set(zznVar3);
            throw th2;
        }
    }

    /* JADX INFO: Removed unreachable split cross block B:134:0x01df */
    /* JADX WARN: Code duplicated, block: B:106:0x018a A[Catch: all -> 0x00f4, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x00f4, blocks: (B:4:0x0006, B:65:0x00e9, B:67:0x00ef, B:74:0x011b, B:102:0x017c, B:106:0x018a, B:124:0x01e4, B:125:0x01e7, B:119:0x01dc, B:72:0x00f8, B:127:0x01e9, B:5:0x0007, B:8:0x000d, B:9:0x0029, B:63:0x00e6, B:22:0x004d, B:46:0x00a4, B:49:0x00a7, B:56:0x00bf, B:64:0x00e8, B:62:0x00c5), top: B:142:0x0006, inners: #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b3 A[Catch: all -> 0x003a, TryCatch #10 {, blocks: (B:10:0x002a, B:12:0x0036, B:53:0x00bc, B:17:0x003f, B:19:0x0046, B:21:0x004c, B:26:0x0052, B:28:0x0056, B:32:0x0060, B:34:0x0068, B:37:0x006f, B:44:0x009b, B:45:0x00a3, B:40:0x0076, B:42:0x007c, B:43:0x008d, B:48:0x00a6, B:51:0x00a9, B:52:0x00b3, B:18:0x0042), top: B:143:0x002a, inners: #11 }] */
    public static int zza(@kya Context context, @kya String str, boolean z) {
        Throwable th;
        RemoteException e;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = zzc;
                Cursor cursor2 = null;
                int iZzf = 0;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                            if (classLoader == ClassLoader.getSystemClassLoader()) {
                                bool = Boolean.FALSE;
                            } else if (classLoader != null) {
                                try {
                                    zzf(classLoader);
                                } catch (LoadingException unused) {
                                }
                                bool = Boolean.TRUE;
                            } else {
                                if (!zzb(context)) {
                                    return 0;
                                }
                                if (zze) {
                                    declaredField.set(null, ClassLoader.getSystemClassLoader());
                                    bool = Boolean.FALSE;
                                } else {
                                    Boolean bool2 = Boolean.TRUE;
                                    if (bool2.equals(null)) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        try {
                                            int iZzc = zzc(context, str, z, true);
                                            String str2 = zzd;
                                            if (str2 != null && !str2.isEmpty()) {
                                                ClassLoader classLoaderZza = zzb.zza();
                                                if (classLoaderZza == null) {
                                                    if (Build.VERSION.SDK_INT >= 29) {
                                                        an4.a();
                                                        String str3 = zzd;
                                                        Preconditions.checkNotNull(str3);
                                                        classLoaderZza = zm4.a(str3, ClassLoader.getSystemClassLoader());
                                                    } else {
                                                        String str4 = zzd;
                                                        Preconditions.checkNotNull(str4);
                                                        classLoaderZza = new zzd(str4, ClassLoader.getSystemClassLoader());
                                                    }
                                                }
                                                zzf(classLoaderZza);
                                                declaredField.set(null, classLoaderZza);
                                                zzc = bool2;
                                                return iZzc;
                                            }
                                            return iZzc;
                                        } catch (LoadingException unused2) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        }
                                    }
                                }
                            }
                            zzc = bool;
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        String string = e2.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(string);
                        Log.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return zzc(context, str, z, false);
                    } catch (LoadingException e3) {
                        String message = e3.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 42);
                        sb2.append("Failed to retrieve remote module version: ");
                        sb2.append(message);
                        Log.w("DynamiteModule", sb2.toString());
                        return 0;
                    }
                }
                zzp zzpVarZzg = zzg(context);
                try {
                    if (zzpVarZzg != null) {
                        try {
                            int iZzi = zzpVarZzg.zzi();
                            if (iZzi >= 3) {
                                zzn zznVar = (zzn) zzh.get();
                                if (zznVar == null || (cursor = zznVar.zza) == null) {
                                    Cursor cursor3 = (Cursor) ObjectWrapper.unwrap(zzpVarZzg.zzj(ObjectWrapper.wrap(context), str, z, ((Long) zzi.get()).longValue()));
                                    if (cursor3 != null) {
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                int i = cursor3.getInt(0);
                                                cursor2 = (i <= 0 || !zzd(cursor3)) ? cursor3 : null;
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                iZzf = i;
                                            } else {
                                                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                                if (cursor3 != null) {
                                                    cursor3.close();
                                                }
                                            }
                                        } catch (RemoteException e4) {
                                            e = e4;
                                            cursor2 = cursor3;
                                            String message2 = e.getMessage();
                                            StringBuilder sb3 = new StringBuilder(String.valueOf(message2).length() + 42);
                                            sb3.append("Failed to retrieve remote module version: ");
                                            sb3.append(message2);
                                            Log.w("DynamiteModule", sb3.toString());
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor2 = cursor3;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            throw th;
                                        }
                                    } else {
                                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                        if (cursor3 != null) {
                                            cursor3.close();
                                        }
                                    }
                                } else {
                                    iZzf = cursor.getInt(0);
                                }
                            } else if (iZzi == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                iZzf = zzpVarZzg.zzh(ObjectWrapper.wrap(context), str, z);
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                iZzf = zzpVarZzg.zzf(ObjectWrapper.wrap(context), str, z);
                            }
                        } catch (RemoteException e5) {
                            e = e5;
                        }
                    }
                    return iZzf;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            CrashUtils.addDynamiteErrorToDropBox(context, th4);
            throw th4;
        }
    }

    private static boolean zzb(Context context) {
        ApplicationInfo applicationInfo;
        Boolean bool = Boolean.TRUE;
        if (bool.equals(null) || bool.equals(zzg)) {
            return true;
        }
        boolean z = false;
        if (zzg == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", true != PlatformVersion.isAtLeastQ() ? 0 : 268435456);
            if (GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context, rf0.p) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                z = true;
            }
            zzg = Boolean.valueOf(z);
            if (z && (applicationInfo = providerInfoResolveContentProvider.applicationInfo) != null && (applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                zze = true;
            }
        }
        if (!z) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0161 A[Catch: all -> 0x0141, TryCatch #1 {all -> 0x0141, blocks: (B:60:0x00f0, B:62:0x00f6, B:65:0x00fe, B:79:0x012a, B:83:0x0133, B:87:0x0139, B:88:0x0140, B:97:0x014d, B:98:0x015b, B:100:0x015d, B:102:0x0161, B:103:0x0183, B:104:0x0184), top: B:109:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0184 A[Catch: all -> 0x0141, TRY_LEAVE, TryCatch #1 {all -> 0x0141, blocks: (B:60:0x00f0, B:62:0x00f6, B:65:0x00fe, B:79:0x012a, B:83:0x0133, B:87:0x0139, B:88:0x0140, B:97:0x014d, B:98:0x015b, B:100:0x015d, B:102:0x0161, B:103:0x0183, B:104:0x0184), top: B:109:0x0003 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0187  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0145: MOVE (r2 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:93:0x0145 */
    private static int zzc(Context context, String str, boolean z, boolean z2) throws Throwable {
        Cursor cursor;
        MatrixCursor matrixCursor;
        Cursor cursor2 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        try {
            try {
                boolean z3 = true;
                Uri uriBuild = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(((Long) zzi.get()).longValue())).build();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                boolean z4 = false;
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    matrixCursor = null;
                } else {
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, null, null, null, null);
                        if (cursorQuery == null) {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            matrixCursor = null;
                        } else {
                            try {
                                int count = cursorQuery.getCount();
                                int columnCount = cursorQuery.getColumnCount();
                                matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                                for (int i = 0; i < count; i++) {
                                    if (!cursorQuery.moveToPosition(i)) {
                                        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                    }
                                    Object[] objArr4 = new Object[columnCount];
                                    for (int i2 = 0; i2 < columnCount; i2++) {
                                        int type = cursorQuery.getType(i2);
                                        if (type == 0) {
                                            objArr4[i2] = null;
                                        } else if (type == 1) {
                                            objArr4[i2] = Long.valueOf(cursorQuery.getLong(i2));
                                        } else if (type == 2) {
                                            objArr4[i2] = Double.valueOf(cursorQuery.getDouble(i2));
                                        } else if (type == 3) {
                                            objArr4[i2] = cursorQuery.getString(i2);
                                        } else {
                                            if (type != 4) {
                                                throw new RemoteException("Unknown column type");
                                            }
                                            objArr4[i2] = cursorQuery.getBlob(i2);
                                        }
                                    }
                                    matrixCursor.addRow(objArr4);
                                }
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } catch (Throwable th) {
                                try {
                                    cursorQuery.close();
                                    throw th;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                    throw th;
                                }
                            }
                        }
                    } catch (RemoteException unused) {
                    } catch (Throwable th3) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th3;
                    }
                }
                if (matrixCursor != null) {
                    try {
                        if (matrixCursor.moveToFirst()) {
                            int i3 = matrixCursor.getInt(0);
                            if (i3 > 0) {
                                synchronized (DynamiteModule.class) {
                                    try {
                                        zzd = matrixCursor.getString(2);
                                        int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                        if (columnIndex >= 0) {
                                            zzf = matrixCursor.getInt(columnIndex);
                                        }
                                        int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                        if (columnIndex2 >= 0) {
                                            if (matrixCursor.getInt(columnIndex2) == 0) {
                                                z3 = false;
                                            }
                                            zze = z3;
                                            z4 = z3;
                                        }
                                    } catch (Throwable th4) {
                                        throw th4;
                                    }
                                }
                                if (zzd(matrixCursor)) {
                                    matrixCursor = null;
                                }
                            }
                            if (z2 && z4) {
                                throw new LoadingException("forcing fallback to container DynamiteLoader impl", objArr2 == true ? 1 : 0);
                            }
                            if (matrixCursor != null) {
                                matrixCursor.close();
                            }
                            return i3;
                        }
                    } catch (Exception e) {
                        e = e;
                        if (!(e instanceof LoadingException)) {
                            throw e;
                        }
                        String message = e.getMessage();
                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 25);
                        sb.append("V2 version check failed: ");
                        sb.append(message);
                        throw new LoadingException(sb.toString(), e, objArr == true ? 1 : 0);
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new LoadingException("Failed to connect to dynamite module ContentResolver.", objArr3 == true ? 1 : 0);
            } catch (Throwable th5) {
                th = th5;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            if (!(e instanceof LoadingException)) {
                throw e;
            }
            String message2 = e.getMessage();
            StringBuilder sb2 = new StringBuilder(String.valueOf(message2).length() + 25);
            sb2.append("V2 version check failed: ");
            sb2.append(message2);
            throw new LoadingException(sb2.toString(), e, objArr == true ? 1 : 0);
        } catch (Throwable th6) {
            th = th6;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    private static boolean zzd(Cursor cursor) {
        zzn zznVar = (zzn) zzh.get();
        if (zznVar == null || zznVar.zza != null) {
            return false;
        }
        zznVar.zza = cursor;
        return true;
    }

    private static DynamiteModule zze(Context context, String str) {
        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
        return new DynamiteModule(context);
    }

    private static void zzf(ClassLoader classLoader) throws LoadingException {
        zzq zzqVar;
        byte[] bArr = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(null).newInstance(null);
            if (iBinder == null) {
                zzqVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                zzqVar = iInterfaceQueryLocalInterface instanceof zzq ? (zzq) iInterfaceQueryLocalInterface : new zzq(iBinder);
            }
            zzm = zzqVar;
        } catch (ClassNotFoundException e) {
            e = e;
            throw new LoadingException("Failed to instantiate dynamite loader", e, bArr);
        } catch (IllegalAccessException e2) {
            e = e2;
            throw new LoadingException("Failed to instantiate dynamite loader", e, bArr);
        } catch (InstantiationException e3) {
            e = e3;
            throw new LoadingException("Failed to instantiate dynamite loader", e, bArr);
        } catch (NoSuchMethodException e4) {
            e = e4;
            throw new LoadingException("Failed to instantiate dynamite loader", e, bArr);
        } catch (InvocationTargetException e5) {
            e = e5;
            throw new LoadingException("Failed to instantiate dynamite loader", e, bArr);
        }
    }

    private static zzp zzg(Context context) {
        zzp zzpVar;
        synchronized (DynamiteModule.class) {
            zzp zzpVar2 = zzl;
            if (zzpVar2 != null) {
                return zzpVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    zzpVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    zzpVar = iInterfaceQueryLocalInterface instanceof zzp ? (zzp) iInterfaceQueryLocalInterface : new zzp(iBinder);
                }
                if (zzpVar != null) {
                    zzl = zzpVar;
                    return zzpVar;
                }
            } catch (Exception e) {
                String message = e.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 45);
                sb.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb.append(message);
                Log.e("DynamiteModule", sb.toString());
            }
            return null;
        }
    }

    @kya
    @KeepForSdk
    public Context getModuleContext() {
        return this.zzk;
    }

    @kya
    @KeepForSdk
    public IBinder instantiate(@kya String str) throws LoadingException {
        try {
            return (IBinder) this.zzk.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            throw new LoadingException("Failed to instantiate module class: ".concat(String.valueOf(str)), e, null);
        }
    }
}
