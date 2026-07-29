package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 1)
public final class u8c {

    @dza
    public static final u8c a = new u8c();
    public static final int b = 199;

    @dza
    public static final String c = "PermissionUtils--->";
    public static final int d = 0;

    private u8c() {
    }

    @lb8
    public static final boolean checkPermission(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        return a.commonROMPermissionCheck(context);
    }

    private final Object commonROMPermissionApply(Fragment fragment) {
        if (jsd.a.checkIsMeizuRom()) {
            aaa.applyPermission(fragment);
            return u1h.a;
        }
        try {
            return commonROMPermissionApplyInternal(fragment);
        } catch (Exception e) {
            return Integer.valueOf(Log.e(c, Log.getStackTraceString(e)));
        }
    }

    @lb8
    @dza
    public static final Object commonROMPermissionApplyInternal(@dza Fragment fragment) {
        t08.checkNotNullParameter(fragment, "fragment");
        try {
            Intent intent = new Intent(Settings.class.getDeclaredField("ACTION_MANAGE_OVERLAY_PERMISSION").get(null).toString());
            intent.setData(Uri.parse("package:" + fragment.getActivity().getPackageName()));
            fragment.startActivityForResult(intent, b);
            return u1h.a;
        } catch (Exception e) {
            return Integer.valueOf(Log.e(c, String.valueOf(e)));
        }
    }

    private final boolean commonROMPermissionCheck(Context context) {
        if (jsd.a.checkIsMeizuRom()) {
            return meizuPermissionCheck(context);
        }
        try {
            Object objInvoke = Settings.class.getDeclaredMethod("canDrawOverlays", Context.class).invoke(null, context);
            t08.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            return ((Boolean) objInvoke).booleanValue();
        } catch (Exception e) {
            Log.e(c, Log.getStackTraceString(e));
            return true;
        }
    }

    private final boolean huaweiPermissionCheck(Context context) {
        return dc7.checkFloatWindowPermission(context);
    }

    private final boolean meizuPermissionCheck(Context context) {
        return aaa.checkFloatWindowPermission(context);
    }

    private final boolean miuiPermissionCheck(Context context) {
        return xfa.checkFloatWindowPermission(context);
    }

    private final boolean oppoROMPermissionCheck(Context context) {
        return rpb.checkFloatWindowPermission(context);
    }

    private final boolean qikuPermissionCheck(Context context) {
        return a2d.checkFloatWindowPermission(context);
    }

    @lb8
    public static final void requestPermission(@dza Activity activity, @dza dnb dnbVar) {
        t08.checkNotNullParameter(activity, "activity");
        t08.checkNotNullParameter(dnbVar, "onPermissionResult");
        a8c.b.requestPermission(activity, dnbVar);
    }

    @dza
    public final Object requestPermission$app_gpRelease(@dza Fragment fragment) {
        t08.checkNotNullParameter(fragment, "fragment");
        return commonROMPermissionApply(fragment);
    }
}
