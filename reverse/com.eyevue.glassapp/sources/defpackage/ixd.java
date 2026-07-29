package defpackage;

import android.os.Environment;
import android.os.storage.StorageManager;
import android.os.storage.StorageVolume;
import android.text.format.Formatter;
import com.blankj.utilcode.util.l;
import com.blankj.utilcode.util.n;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ixd {

    public static class a {
        public String a;
        public String b;
        public boolean c;
        public long d;
        public long e;

        public a(String str, String str2, boolean z) {
            this.a = str;
            this.b = str2;
            this.c = z;
            this.d = n.R(str);
            this.e = n.Q(str);
        }

        public long getAvailableSize() {
            return this.e;
        }

        public String getPath() {
            return this.a;
        }

        public String getState() {
            return this.b;
        }

        public long getTotalSize() {
            return this.d;
        }

        public boolean isRemovable() {
            return this.c;
        }

        public String toString() {
            return "SDCardInfo {path = " + this.a + ", state = " + this.b + ", isRemovable = " + this.c + ", totalSize = " + Formatter.formatFileSize(l.getApp(), this.d) + ", availableSize = " + Formatter.formatFileSize(l.getApp(), this.e) + '}';
        }
    }

    private ixd() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static long getExternalAvailableSize() {
        return n.Q(getSDCardPathByEnvironment());
    }

    public static long getExternalTotalSize() {
        return n.R(getSDCardPathByEnvironment());
    }

    public static long getInternalAvailableSize() {
        return n.Q(Environment.getDataDirectory().getAbsolutePath());
    }

    public static long getInternalTotalSize() {
        return n.R(Environment.getDataDirectory().getAbsolutePath());
    }

    public static List<String> getMountedSDCardPath() {
        ArrayList arrayList = new ArrayList();
        List<a> sDCardInfo = getSDCardInfo();
        if (sDCardInfo != null && !sDCardInfo.isEmpty()) {
            for (a aVar : sDCardInfo) {
                String str = aVar.b;
                if (str != null && "mounted".equals(str.toLowerCase())) {
                    arrayList.add(aVar.a);
                }
            }
        }
        return arrayList;
    }

    public static List<a> getSDCardInfo() {
        ArrayList arrayList = new ArrayList();
        StorageManager storageManager = (StorageManager) l.getApp().getSystemService("storage");
        if (storageManager == null) {
            return arrayList;
        }
        List<StorageVolume> storageVolumes = storageManager.getStorageVolumes();
        try {
            Method method = StorageVolume.class.getMethod("getPath", null);
            for (StorageVolume storageVolume : storageVolumes) {
                boolean zIsRemovable = storageVolume.isRemovable();
                arrayList.add(new a((String) method.invoke(storageVolume, null), storageVolume.getState(), zIsRemovable));
            }
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (NoSuchMethodException e2) {
            e2.printStackTrace();
        } catch (InvocationTargetException e3) {
            e3.printStackTrace();
        }
        return arrayList;
    }

    public static String getSDCardPathByEnvironment() {
        return isSDCardEnableByEnvironment() ? Environment.getExternalStorageDirectory().getAbsolutePath() : "";
    }

    public static boolean isSDCardEnableByEnvironment() {
        return "mounted".equals(Environment.getExternalStorageState());
    }
}
