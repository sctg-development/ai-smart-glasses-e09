package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class z6c {

    @kya
    public static final e7c a;

    static {
        if (bw.g()) {
            a = new r7c();
            return;
        }
        if (bw.f()) {
            a = new q7c();
            return;
        }
        if (bw.e()) {
            a = new p7c();
            return;
        }
        if (bw.d()) {
            a = new o7c();
            return;
        }
        if (bw.c()) {
            a = new m7c();
            return;
        }
        if (bw.r()) {
            a = new l7c();
            return;
        }
        if (bw.q()) {
            a = new k7c();
            return;
        }
        if (bw.n()) {
            a = new j7c();
            return;
        }
        if (bw.l()) {
            a = new i7c();
            return;
        }
        if (bw.k()) {
            a = new h7c();
        } else if (bw.j()) {
            a = new g7c();
        } else {
            a = new f7c();
        }
    }

    public static boolean a(List<String> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (l(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static List<String> b(@kya Context context, @kya List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (String str : list) {
            if (!j(context, str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static List<String> c(@kya List<String> list, @kya int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iArr.length; i++) {
            if (iArr[i] == -1) {
                arrayList.add(list.get(i));
            }
        }
        return arrayList;
    }

    public static List<String> d(@kya Context context, @kya List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (String str : list) {
            if (j(context, str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static List<String> e(@kya List<String> list, @kya int[] iArr) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iArr.length; i++) {
            if (iArr[i] == 0) {
                arrayList.add(list.get(i));
            }
        }
        return arrayList;
    }

    public static Intent f(@kya Context context, @kya String str) {
        return a.getPermissionIntent(context, str);
    }

    public static int g(@kya Context context, @kya String str) {
        return j(context, str) ? 0 : -1;
    }

    public static boolean h(@kya Activity activity, @kya String str) {
        return a.isDoNotAskAgainPermission(activity, str);
    }

    public static boolean i(@kya Activity activity, @kya List<String> list) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (h(activity, it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(@kya Context context, @kya String str) {
        return a.isGrantedPermission(context, str);
    }

    public static boolean k(@kya Context context, @kya List<String> list) {
        if (list.isEmpty()) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (!j(context, it.next())) {
                return false;
            }
        }
        return true;
    }

    public static boolean l(@kya String str) {
        return y6c.e(str);
    }
}
