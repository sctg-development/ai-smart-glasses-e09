package defpackage;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public final class e8c {

    @dza
    @pxf(30)
    public static final Set<String> a = vne.setOf((Object[]) new String[]{"android.permission.ACCESS_BACKGROUND_LOCATION", y6c.f, y6c.g, "android.permission.MANAGE_EXTERNAL_STORAGE"});

    @dza
    @pxf(29)
    public static final Map<String, String> b;

    @dza
    @pxf(30)
    public static final Map<String, String> c;

    static {
        Map<String, String> mapMapOf = pg9.mapOf(rtg.to(y6c.M, "android.permission-group.CALENDAR"), rtg.to(y6c.N, "android.permission-group.CALENDAR"), rtg.to(y6c.Q, "android.permission-group.CALL_LOG"), rtg.to(y6c.R, "android.permission-group.CALL_LOG"), rtg.to(y6c.U, "android.permission-group.CALL_LOG"), rtg.to(y6c.F, "android.permission-group.CAMERA"), rtg.to(y6c.J, "android.permission-group.CONTACTS"), rtg.to(y6c.K, "android.permission-group.CONTACTS"), rtg.to(y6c.L, "android.permission-group.CONTACTS"), rtg.to(y6c.H, "android.permission-group.LOCATION"), rtg.to(y6c.I, "android.permission-group.LOCATION"), rtg.to("android.permission.ACCESS_BACKGROUND_LOCATION", "android.permission-group.LOCATION"), rtg.to(y6c.G, "android.permission-group.MICROPHONE"), rtg.to(y6c.O, "android.permission-group.PHONE"), rtg.to(y6c.B, "android.permission-group.PHONE"), rtg.to(y6c.P, "android.permission-group.PHONE"), rtg.to(y6c.C, "android.permission-group.PHONE"), rtg.to(y6c.S, "android.permission-group.PHONE"), rtg.to(y6c.T, "android.permission-group.PHONE"), rtg.to(y6c.A, "android.permission-group.PHONE"), rtg.to(y6c.V, "android.permission-group.SENSORS"), rtg.to(y6c.y, "android.permission-group.ACTIVITY_RECOGNITION"), rtg.to(y6c.W, "android.permission-group.SMS"), rtg.to(y6c.X, "android.permission-group.SMS"), rtg.to(y6c.Y, "android.permission-group.SMS"), rtg.to(y6c.Z, "android.permission-group.SMS"), rtg.to(y6c.a0, "android.permission-group.SMS"), rtg.to(y6c.D, "android.permission-group.STORAGE"), rtg.to(y6c.E, "android.permission-group.STORAGE"), rtg.to(y6c.z, "android.permission-group.STORAGE"));
        b = mapMapOf;
        c = mapMapOf;
    }

    @dza
    public static final Set<String> getAllSpecialPermissions() {
        return a;
    }

    @dza
    public static final Map<String, String> getPermissionMapOnQ() {
        return b;
    }

    @dza
    public static final Map<String, String> getPermissionMapOnR() {
        return c;
    }
}
