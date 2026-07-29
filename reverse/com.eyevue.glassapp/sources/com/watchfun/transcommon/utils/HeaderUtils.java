package com.watchfun.transcommon.utils;

import android.os.Build;
import com.watchfun.transcommon.HttpData;
import defpackage.if7;
import defpackage.kxd;
import defpackage.u33;
import defpackage.wgf;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class HeaderUtils {
    public static Map<String, String> buildWebsocketHeader(int i) {
        HashMap map = new HashMap();
        map.put("businessMode", Integer.toString(i));
        map.put("phoneBrand", Build.BRAND);
        map.put("phoneModel", Build.MODEL);
        map.put("appVersion", HttpData.version);
        map.put("osVersion", Build.VERSION.RELEASE);
        map.put("osType", "android");
        map.put(wgf.f, "");
        map.put("mac", HttpData.deviceAddress);
        map.put("deviceName", HttpData.deviceName);
        map.put("uid", kxd.getInstance().getString("KEY_UID"));
        map.put(if7.h, kxd.getInstance().getString("KEY_TOKEN"));
        map.put("userId", kxd.getInstance().getString("SP_USER_ID"));
        String string = kxd.getInstance().getString("SP_KEY_LOCATION_LATITUDE");
        String string2 = kxd.getInstance().getString("SP_KEY_LOCATION_LONGITUDE");
        map.put("latitude", string);
        map.put("longitude", string2);
        map.put("isInChina", u33.l);
        return map;
    }
}
