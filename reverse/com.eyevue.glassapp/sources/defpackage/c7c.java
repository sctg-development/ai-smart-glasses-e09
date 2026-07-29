package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class c7c {
    public static boolean a(@l1b Activity activity, boolean z) {
        if (activity == null) {
            if (z) {
                throw new IllegalArgumentException("The instance of the context must be an activity object");
            }
            return false;
        }
        if (activity.isFinishing()) {
            if (z) {
                throw new IllegalStateException("The activity has been finishing, please manually determine the status of the activity");
            }
            return false;
        }
        if (!bw.i() || !activity.isDestroyed()) {
            return true;
        }
        if (z) {
            throw new IllegalStateException("The activity has been destroyed, please manually determine the status of the activity");
        }
        return false;
    }

    public static void b(@kya List<String> list) {
        if (r8c.g(list, y6c.q)) {
            if (r8c.g(list, y6c.q) && !r8c.g(list, y6c.V)) {
                throw new IllegalArgumentException("Applying for background sensor permissions must contain android.permission.BODY_SENSORS");
            }
            for (String str : list) {
                if (r8c.i(str, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                    throw new IllegalArgumentException("Applying for permissions android.permission.BODY_SENSORS_BACKGROUND and android.permission.ACCESS_BACKGROUND_LOCATION at the same time is not supported");
                }
                if (r8c.i(str, y6c.z)) {
                    throw new IllegalArgumentException("Applying for permissions android.permission.BODY_SENSORS_BACKGROUND and android.permission.ACCESS_MEDIA_LOCATION at the same time is not supported");
                }
            }
        }
    }

    public static void c(@kya List<String> list) {
        if (r8c.g(list, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
            if (r8c.g(list, y6c.I) && !r8c.g(list, y6c.H)) {
                throw new IllegalArgumentException("Applying for background positioning permissions must include android.permission.ACCESS_FINE_LOCATION");
            }
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (!r8c.h(new String[]{y6c.H, y6c.I, "android.permission.ACCESS_BACKGROUND_LOCATION"}, it.next())) {
                    throw new IllegalArgumentException("Because it includes background location permissions, do not apply for permissions unrelated to location");
                }
            }
        }
    }

    public static void d(@kya List<nt.c> list, String str) {
        e(list, str, Integer.MAX_VALUE);
    }

    public static void e(@kya List<nt.c> list, String str, int i) {
        nt.c next;
        String str2;
        Iterator<nt.c> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!TextUtils.equals(next.a, str));
        if (next == null) {
            throw new IllegalStateException("Please register permissions in the AndroidManifest.xml file <uses-permission android:name=\"" + str + "\" />");
        }
        int i2 = next.b;
        if (i2 < i) {
            StringBuilder sb = new StringBuilder();
            sb.append("The AndroidManifest.xml file <uses-permission android:name=\"");
            sb.append(str);
            sb.append("\" android:maxSdkVersion=\"");
            sb.append(i2);
            sb.append("\" /> does not meet the requirements, ");
            if (i != Integer.MAX_VALUE) {
                str2 = "the minimum requirement for maxSdkVersion is " + i;
            } else {
                str2 = "please delete the android:maxSdkVersion=\"" + i2 + "\" attribute";
            }
            sb.append(str2);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public static void f(@kya Context context, @kya List<String> list, @l1b nt ntVar) {
        int i;
        if (ntVar == null) {
            return;
        }
        List<nt.c> list2 = ntVar.c;
        if (list2.isEmpty()) {
            throw new IllegalStateException("No permissions are registered in the AndroidManifest.xml file");
        }
        if (bw.o()) {
            i = context.getApplicationInfo().minSdkVersion;
        } else {
            nt.e eVar = ntVar.b;
            i = eVar != null ? eVar.a : 14;
        }
        for (String str : list) {
            if (y6c.d(str)) {
                d(list2, str);
                if (r8c.i(str, y6c.q)) {
                    d(list2, y6c.V);
                } else if (r8c.i(str, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                    if (bw.b(context) >= 31) {
                        e(list2, y6c.H, 30);
                        d(list2, y6c.I);
                    } else {
                        d(list2, y6c.H);
                    }
                } else if (r8c.i(str, y6c.a)) {
                    d(list2, "android.permission.QUERY_ALL_PACKAGES");
                } else {
                    if (i >= y6c.b(str)) {
                        return;
                    }
                    if (r8c.h(new String[]{y6c.r, y6c.s, y6c.t}, str)) {
                        e(list2, y6c.D, 32);
                    } else if (r8c.i(str, y6c.p)) {
                        e(list2, y6c.H, 32);
                    } else if (r8c.i(str, y6c.u)) {
                        e(list2, "android.permission.BLUETOOTH_ADMIN", 30);
                        e(list2, y6c.H, 30);
                    } else if (r8c.i(str, y6c.v)) {
                        e(list2, "android.permission.BLUETOOTH", 30);
                    } else if (r8c.i(str, y6c.w)) {
                        e(list2, "android.permission.BLUETOOTH_ADMIN", 30);
                    } else if (r8c.i(str, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
                        e(list2, y6c.D, 29);
                        e(list2, y6c.E, 29);
                    } else if (r8c.i(str, y6c.B)) {
                        e(list2, y6c.O, 25);
                    }
                }
            }
        }
    }

    public static void g(@kya Context context, @kya List<String> list) {
        if (r8c.g(list, y6c.z)) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (!r8c.h(new String[]{y6c.z, y6c.r, y6c.s, y6c.D, y6c.E, "android.permission.MANAGE_EXTERNAL_STORAGE"}, it.next())) {
                    throw new IllegalArgumentException("Because it includes access media location permissions, do not apply for permissions unrelated to access media location");
                }
            }
            if (bw.b(context) < 33) {
                if (!r8c.g(list, y6c.D) && !r8c.g(list, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
                    throw new IllegalArgumentException("You must add android.permission.READ_EXTERNAL_STORAGE or android.permission.MANAGE_EXTERNAL_STORAGE rights to apply for android.permission.ACCESS_MEDIA_LOCATION rights");
                }
            } else if (!r8c.g(list, y6c.r) && !r8c.g(list, y6c.s) && !r8c.g(list, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
                throw new IllegalArgumentException("You must add android.permission.READ_MEDIA_IMAGES or android.permission.READ_MEDIA_VIDEO or android.permission.MANAGE_EXTERNAL_STORAGE rights to apply for android.permission.ACCESS_MEDIA_LOCATION rights");
            }
        }
    }

    public static void h(@kya List<String> list, @l1b nt ntVar) {
        if ((!r8c.g(list, y6c.u) && !r8c.g(list, y6c.p)) || r8c.g(list, y6c.H) || ntVar == null) {
            return;
        }
        for (nt.c cVar : ntVar.c) {
            if (r8c.h(new String[]{y6c.u, y6c.p}, cVar.a) && !cVar.a()) {
                String str = cVar.b != Integer.MAX_VALUE ? "android:maxSdkVersion=\"" + cVar.b + "\" " : "";
                throw new IllegalArgumentException("If your app doesn't use " + cVar.a + " to get physical location, please change the <uses-permission android:name=\"" + cVar.a + "\" " + str + "/> node in the manifest file to <uses-permission android:name=\"" + cVar.a + "\" android:usesPermissionFlags=\"neverForLocation\" " + str + "/> node, if your app need use " + cVar.a + " to get physical location, also need to add " + y6c.H + " permissions");
            }
        }
    }

    public static void i(@kya List<String> list, @l1b nt ntVar) {
        if (r8c.g(list, y6c.k) && ntVar != null) {
            List<nt.d> list2 = ntVar.f;
            for (int i = 0; i < list2.size(); i++) {
                if (TextUtils.equals(list2.get(i).b, y6c.k)) {
                    return;
                }
            }
            throw new IllegalArgumentException("No service registered permission attribute, please register <service android:permission=\"android.permission.BIND_NOTIFICATION_LISTENER_SERVICE\" > in AndroidManifest.xml");
        }
    }

    public static boolean j(@l1b List<String> list, boolean z) {
        if (list == null || list.isEmpty()) {
            if (z) {
                throw new IllegalArgumentException("The requested permission cannot be empty");
            }
            return false;
        }
        if (bw.a() <= 33 && z) {
            ArrayList arrayList = new ArrayList();
            Field[] declaredFields = y6c.class.getDeclaredFields();
            if (declaredFields.length == 0) {
                return true;
            }
            for (Field field : declaredFields) {
                if (String.class.equals(field.getType())) {
                    try {
                        arrayList.add((String) field.get(null));
                    } catch (IllegalAccessException e) {
                        e.printStackTrace();
                    }
                }
            }
            for (String str : list) {
                if (!r8c.g(arrayList, str)) {
                    throw new IllegalArgumentException("The " + str + " is not a dangerous permission or special permission, please do not request dynamically");
                }
            }
        }
        return true;
    }

    public static void k(@kya Activity activity, @kya List<String> list, @l1b nt ntVar) {
        if (r8c.g(list, y6c.e) && ntVar != null) {
            List<nt.a> list2 = ntVar.e;
            for (int i = 0; i < list2.size(); i++) {
                if (list2.get(i).b) {
                    return;
                }
            }
            throw new IllegalArgumentException("No activity registered supportsPictureInPicture attribute, please register \n<activity android:name=\"" + activity.getClass().getName().replace(activity.getPackageName(), "") + "\" android:supportsPictureInPicture=\"true\" > in AndroidManifest.xml");
        }
    }

    public static void l(@kya List<String> list) {
        if (r8c.g(list, y6c.n) && !r8c.g(list, y6c.r) && !r8c.g(list, y6c.s)) {
            throw new IllegalArgumentException("You cannot request the android.permission.READ_MEDIA_VISUAL_USER_SELECTED permission alone. must add either android.permission.READ_MEDIA_IMAGES or android.permission.READ_MEDIA_VIDEO permission, or maybe both");
        }
    }

    public static void m(@kya Context context, @kya List<String> list, @l1b nt ntVar) {
        nt.b bVar;
        if (r8c.g(list, y6c.r) || r8c.g(list, y6c.s) || r8c.g(list, y6c.t) || r8c.g(list, "android.permission.MANAGE_EXTERNAL_STORAGE") || r8c.g(list, y6c.D) || r8c.g(list, y6c.E)) {
            if (bw.b(context) >= 33 && r8c.g(list, y6c.D)) {
                throw new IllegalArgumentException("When targetSdkVersion >= 33 should use android.permission.READ_MEDIA_IMAGES, android.permission.READ_MEDIA_VIDEO, android.permission.READ_MEDIA_AUDIO, rather than android.permission.READ_EXTERNAL_STORAGE");
            }
            if (r8c.g(list, y6c.r) || r8c.g(list, y6c.s) || r8c.g(list, y6c.t)) {
                if (r8c.g(list, y6c.D)) {
                    throw new IllegalArgumentException("If you have applied for media permissions, do not apply for the READ_EXTERNAL_STORAGE and WRITE_EXTERNAL_STORAGE permissions");
                }
                if (r8c.g(list, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
                    throw new IllegalArgumentException("Because the MANAGE_EXTERNAL_STORAGE permission range is very large, you can read media files with it, and there is no need to apply for additional media permissions.");
                }
                return;
            }
            if (r8c.g(list, "android.permission.MANAGE_EXTERNAL_STORAGE") && (r8c.g(list, y6c.D) || r8c.g(list, y6c.E))) {
                throw new IllegalArgumentException("If you have applied for MANAGE_EXTERNAL_STORAGE permissions, do not apply for the READ_EXTERNAL_STORAGE and WRITE_EXTERNAL_STORAGE permissions");
            }
            if (r8c.g(list, y6c.z) || ntVar == null || (bVar = ntVar.d) == null) {
                return;
            }
            boolean zQ = r8c.q(context);
            int iB = bw.b(context);
            boolean z = bVar.b;
            if (iB >= 29 && !z && (r8c.g(list, "android.permission.MANAGE_EXTERNAL_STORAGE") || !zQ)) {
                throw new IllegalStateException("Please register the android:requestLegacyExternalStorage=\"true\" attribute in the AndroidManifest.xml file, otherwise it will cause incompatibility with the old version");
            }
            if (iB >= 30 && !r8c.g(list, "android.permission.MANAGE_EXTERNAL_STORAGE") && !zQ) {
                throw new IllegalArgumentException("The storage permission application is abnormal. If you have adapted the scope storage, please register the <meta-data android:name=\"ScopedStorage\" android:value=\"true\" /> attribute in the AndroidManifest.xml file. If there is no adaptation scope storage, please use android.permission.MANAGE_EXTERNAL_STORAGE to apply for permission");
            }
        }
    }

    public static void n(@kya Context context, @kya List<String> list) {
        for (String str : list) {
            int iB = r8c.i(str, y6c.n) ? 33 : r8c.h(new String[]{y6c.u, y6c.v, y6c.w}, str) ? 23 : y6c.b(str);
            if (bw.b(context) < iB) {
                throw new IllegalStateException("Request " + str + " permission, The targetSdkVersion SDK must be " + iB + " or more, if you do not want to upgrade targetSdkVersion, please apply with the old permission");
            }
        }
    }

    public static void o(@kya List<String> list) {
        if (!bw.f()) {
            if (r8c.g(list, y6c.o) && !r8c.g(list, y6c.m)) {
                list.add(y6c.m);
            }
            if (r8c.g(list, y6c.p) && !r8c.g(list, y6c.H)) {
                list.add(y6c.H);
            }
            if ((r8c.g(list, y6c.r) || r8c.g(list, y6c.s) || r8c.g(list, y6c.t)) && !r8c.g(list, y6c.D)) {
                list.add(y6c.D);
            }
        }
        if (!bw.e() && r8c.g(list, y6c.u) && !r8c.g(list, y6c.H)) {
            list.add(y6c.H);
        }
        if (r8c.g(list, "android.permission.MANAGE_EXTERNAL_STORAGE") && !bw.d()) {
            if (!r8c.g(list, y6c.D)) {
                list.add(y6c.D);
            }
            if (!r8c.g(list, y6c.E)) {
                list.add(y6c.E);
            }
        }
        if (!bw.c() && r8c.g(list, y6c.y) && !r8c.g(list, y6c.V)) {
            list.add(y6c.V);
        }
        if (bw.q() || !r8c.g(list, y6c.B) || r8c.g(list, y6c.O)) {
            return;
        }
        list.add(y6c.O);
    }
}
