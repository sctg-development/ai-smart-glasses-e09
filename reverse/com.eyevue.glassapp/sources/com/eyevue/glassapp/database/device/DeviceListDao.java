package com.eyevue.glassapp.database.device;

import defpackage.c6h;
import defpackage.e3d;
import defpackage.ge3;
import defpackage.t4h;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@ge3
public interface DeviceListDao {
    @e3d("DELETE FROM DeviceList")
    void deleteAll();

    @e3d("DELETE FROM DeviceList WHERE mac =:mac ")
    void deleteByMac(String mac);

    @e3d("SELECT * FROM DeviceList ORDER BY updateTime DESC")
    List<DeviceInfoBean> getAll();

    @e3d("SELECT * FROM DeviceList WHERE mac= :mac LIMIT 1")
    DeviceInfoBean getDeviceByMac(String mac);

    @e3d("SELECT * FROM DeviceList ORDER BY updateTime DESC LIMIT 1")
    DeviceInfoBean getLatestOne();

    @c6h
    long insert(DeviceInfoBean message);

    @t4h
    int update(DeviceInfoBean deviceInfoBean);

    @e3d("UPDATE DeviceList SET updateTime = :updateTime  WHERE mac = :mac")
    void updateTime(String mac, long updateTime);
}
