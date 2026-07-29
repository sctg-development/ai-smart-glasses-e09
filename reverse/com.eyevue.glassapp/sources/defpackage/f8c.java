package defpackage;

import android.content.Context;
import android.os.Build;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class f8c {
    public FragmentActivity a;
    public Fragment b;

    public f8c(@dza FragmentActivity fragmentActivity) {
        t08.checkNotNullParameter(fragmentActivity, "activity");
        this.a = fragmentActivity;
    }

    @dza
    public final a7c permissions(@dza List<String> list) {
        int i;
        t08.checkNotNullParameter(list, "permissions");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int i2 = Build.VERSION.SDK_INT;
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity != null) {
            t08.checkNotNull(fragmentActivity);
            i = fragmentActivity.getApplicationInfo().targetSdkVersion;
        } else {
            Fragment fragment = this.b;
            t08.checkNotNull(fragment);
            Context context = fragment.getContext();
            t08.checkNotNull(context);
            t08.checkNotNullExpressionValue(context, "fragment!!.context!!");
            i = context.getApplicationInfo().targetSdkVersion;
        }
        for (String str : list) {
            if (e8c.getAllSpecialPermissions().contains(str)) {
                linkedHashSet2.add(str);
            } else {
                linkedHashSet.add(str);
            }
        }
        if (linkedHashSet2.contains("android.permission.ACCESS_BACKGROUND_LOCATION") && (i2 == 29 || (i2 == 30 && i < 30))) {
            linkedHashSet2.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
            linkedHashSet.add("android.permission.ACCESS_BACKGROUND_LOCATION");
        }
        return new a7c(this.a, this.b, linkedHashSet, linkedHashSet2);
    }

    public f8c(@dza Fragment fragment) {
        t08.checkNotNullParameter(fragment, "fragment");
        this.b = fragment;
    }

    @dza
    public final a7c permissions(@dza String... strArr) {
        t08.checkNotNullParameter(strArr, "permissions");
        return permissions(t82.listOf(Arrays.copyOf(strArr, strArr.length)));
    }
}
