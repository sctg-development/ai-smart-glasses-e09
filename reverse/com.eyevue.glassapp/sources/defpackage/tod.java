package defpackage;

import android.graphics.drawable.Drawable;
import com.blankj.utilcode.util.l;
import com.blankj.utilcode.util.n;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class tod {
    public static final int a = 8192;

    private tod() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static boolean copyFileFromAssets(String str, String str2) {
        try {
            String[] list = l.getApp().getAssets().list(str);
            if (list == null || list.length <= 0) {
                return n.f1(str2, l.getApp().getAssets().open(str));
            }
            boolean zCopyFileFromAssets = true;
            for (String str3 : list) {
                zCopyFileFromAssets &= copyFileFromAssets(str + rc4.b + str3, str2 + rc4.b + str3);
            }
            return zCopyFileFromAssets;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean copyFileFromRaw(@i7d int i, String str) {
        return n.f1(str, l.getApp().getResources().openRawResource(i));
    }

    public static int getAnimIdByName(String str) {
        return l.getApp().getResources().getIdentifier(str, "anim", l.getApp().getPackageName());
    }

    public static int getColorIdByName(String str) {
        return l.getApp().getResources().getIdentifier(str, "color", l.getApp().getPackageName());
    }

    public static int getDimenIdByName(String str) {
        return l.getApp().getResources().getIdentifier(str, "dimen", l.getApp().getPackageName());
    }

    public static Drawable getDrawable(@ui4 int i) {
        return gx2.getDrawable(l.getApp(), i);
    }

    public static int getDrawableIdByName(String str) {
        return l.getApp().getResources().getIdentifier(str, "drawable", l.getApp().getPackageName());
    }

    public static int getIdByName(String str) {
        return l.getApp().getResources().getIdentifier(str, "id", l.getApp().getPackageName());
    }

    public static int getLayoutIdByName(String str) {
        return l.getApp().getResources().getIdentifier(str, itg.w, l.getApp().getPackageName());
    }

    public static int getMenuIdByName(String str) {
        return l.getApp().getResources().getIdentifier(str, yqf.f, l.getApp().getPackageName());
    }

    public static int getMipmapIdByName(String str) {
        return l.getApp().getResources().getIdentifier(str, "mipmap", l.getApp().getPackageName());
    }

    public static int getStringIdByName(String str) {
        return l.getApp().getResources().getIdentifier(str, svg.b.e, l.getApp().getPackageName());
    }

    public static int getStyleIdByName(String str) {
        return l.getApp().getResources().getIdentifier(str, "style", l.getApp().getPackageName());
    }

    public static List<String> readAssets2List(String str) {
        return readAssets2List(str, "");
    }

    public static String readAssets2String(String str) {
        return readAssets2String(str, null);
    }

    public static List<String> readRaw2List(@i7d int i) {
        return readRaw2List(i, "");
    }

    public static String readRaw2String(@i7d int i) {
        return readRaw2String(i, null);
    }

    public static List<String> readAssets2List(String str, String str2) {
        try {
            return n.n0(l.getApp().getResources().getAssets().open(str), str2);
        } catch (IOException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    public static String readAssets2String(String str, String str2) {
        try {
            byte[] bArrM0 = n.m0(l.getApp().getAssets().open(str));
            if (bArrM0 == null) {
                return "";
            }
            if (n.C0(str2)) {
                return new String(bArrM0);
            }
            try {
                return new String(bArrM0, str2);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
                return "";
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static List<String> readRaw2List(@i7d int i, String str) {
        return n.n0(l.getApp().getResources().openRawResource(i), str);
    }

    public static String readRaw2String(@i7d int i, String str) {
        byte[] bArrM0 = n.m0(l.getApp().getResources().openRawResource(i));
        if (bArrM0 == null) {
            return null;
        }
        if (n.C0(str)) {
            return new String(bArrM0);
        }
        try {
            return new String(bArrM0, str);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }
}
