package defpackage;

import android.bluetooth.BluetoothAdapter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class dyf extends nc2 implements ad7 {
    public int h;
    public String m;
    public String n;
    public int p;
    public String s;
    public final rzc c = new rzc();
    public final kuf d = new kuf();
    public final lz1 e = new lz1();
    public final yn6 f = new yn6();
    public final ych g = new ych();
    public final ych i = new ych();
    public final s2b j = new s2b();
    public final t2b k = new t2b();
    public final awc l = new awc();
    public final ozc o = new ozc();
    public final l31 q = new l31();
    public final o45 r = new o45();

    private static byte[] stringToData(String str) {
        return str == null ? new byte[0] : str.getBytes();
    }

    public int getAllowConnectFlag() {
        return this.p;
    }

    public String getAuthKey() {
        return this.m;
    }

    public String getBleAddr() {
        return this.q.getBleAddr();
    }

    public int getCurFunction() {
        return this.f.getCurFunction();
    }

    public String getCustomVersionMsg() {
        return this.s;
    }

    public String getEdrAddr() {
        return this.e.getEdrAddr();
    }

    public int getEdrProfile() {
        return this.e.getEdrProfile();
    }

    public int getEdrStatus() {
        return this.e.getEdrStatus();
    }

    public int getExpandMode() {
        return this.k.getExpandMode();
    }

    public int getFunctionMask() {
        return this.f.getFunctionMask();
    }

    public int getLowPowerLimit() {
        return this.d.getLowPowerLimit();
    }

    public int getMandatoryUpgradeFlag() {
        return this.k.getMandatoryUpgradeFlag();
    }

    public int getMaxVol() {
        return this.d.getMaxVol();
    }

    public int getPid() {
        return this.l.getPid();
    }

    public String getProjectCode() {
        return this.n;
    }

    public String getProtocolVersion() {
        return this.c.getVersionName();
    }

    public int getQuantity() {
        return this.d.getQuantity();
    }

    public int getReceiveMtu() {
        return this.o.getReceiveMtu();
    }

    public int getRequestOtaFlag() {
        return this.k.getRequestOtaFlag();
    }

    public int getSdkType() {
        return this.h;
    }

    public int getSendMtu() {
        return this.o.getSendMtu();
    }

    public int getSingleBackupOtaWay() {
        return this.j.getSingleBackupOtaWay();
    }

    public int getUbootVersionCode() {
        return this.i.getVersionCode();
    }

    public String getUbootVersionName() {
        return this.i.getVersionName();
    }

    public int getUid() {
        return this.l.getUid();
    }

    public int getVersionCode() {
        return this.g.getVersionCode();
    }

    public String getVersionName() {
        return this.g.getVersionName();
    }

    public int getVid() {
        return this.l.getVid();
    }

    public int getVolume() {
        return this.d.getVolume();
    }

    public boolean isBLEToSppWay() {
        return this.q.isBLEToSppWay();
    }

    public boolean isBanEq() {
        return this.r.isBanEq();
    }

    public boolean isBleOnly() {
        return this.q.isBleOnly();
    }

    public boolean isGameMode() {
        return this.r.isGameMode();
    }

    public boolean isHideNetRadio() {
        return this.f.isHideNetRadio();
    }

    public boolean isMandatoryUpgrade() {
        return getMandatoryUpgradeFlag() == 1;
    }

    public boolean isNeedBootLoader() {
        return this.j.isNeedBootLoader();
    }

    public boolean isSupportAdaptiveANC() {
        return this.r.isSupportAdaptiveANC();
    }

    public boolean isSupportAnc() {
        return this.r.isSupportAnc();
    }

    public boolean isSupportDevConfigure() {
        return this.r.isSupportDevConfigure();
    }

    public boolean isSupportDoubleBackup() {
        return this.j.isSupportDoubleBackup();
    }

    public boolean isSupportDoubleConnection() {
        return this.r.isSupportDoubleConnection();
    }

    public boolean isSupportExternalFlashTransfer() {
        return this.r.isSupportExternalFlashTransfer();
    }

    public boolean isSupportHearingAssist() {
        return this.r.isSupportHearingAssist();
    }

    public boolean isSupportMD5() {
        return this.r.isSupportMD5();
    }

    public boolean isSupportOfflineShow() {
        return this.f.isSupportOfflineShow();
    }

    public boolean isSupportReadErrorMSg() {
        return this.r.isSupportReadErrorMSg();
    }

    public boolean isSupportReuseSpaceOTA() {
        return this.j.isSupportReuseSpaceOTA();
    }

    public boolean isSupportSceneDenoising() {
        return this.r.isSupportSceneDenoising();
    }

    public boolean isSupportSd0() {
        return this.f.isSupportSd0();
    }

    public boolean isSupportSd1() {
        return this.f.isSupportSd1();
    }

    public boolean isSupportSearchDevice() {
        return this.r.isSupportSearchDevice();
    }

    public boolean isSupportSmartNoPick() {
        return this.r.isSupportSmartNoPick();
    }

    public boolean isSupportSoundCard() {
        return this.r.isSupportSoundCard();
    }

    public boolean isSupportUsb() {
        return this.f.isSupportUsb();
    }

    public boolean isSupportVocalBooster() {
        return this.r.isSupportVocalBooster();
    }

    public boolean isSupportVolumeSync() {
        return this.d.isSupportVolumeSync();
    }

    public boolean isSupportWindNoiseDetection() {
        return this.r.isSupportWindNoiseDetection();
    }

    @Override // defpackage.ad7
    public int parse(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return 0;
        }
        for (sc9 sc9Var : sc9.parseLTVData(bArr)) {
            byte[] data = sc9Var.getData();
            int type = sc9Var.getType();
            if (type != 0) {
                boolean z = true;
                if (type == 1) {
                    this.d.parse(data);
                } else if (type == 2) {
                    this.e.parse(data);
                } else if (type == 17) {
                    this.q.parse(data);
                } else if (type == 19) {
                    this.r.parse(data);
                } else if (type != 31) {
                    switch (type) {
                        case 4:
                            this.f.parse(data);
                            break;
                        case 5:
                            this.g.parse(data);
                            break;
                        case 6:
                            if (data != null && data.length != 0) {
                                setSdkType(mj1.byteToInt(data[0]));
                                if (!isSupportVolumeSync()) {
                                    kuf kufVar = this.d;
                                    if (getSdkType() != 2 && getSdkType() != 4) {
                                        z = false;
                                    }
                                    kufVar.setSupportVolumeSync(z);
                                }
                            }
                            break;
                        case 7:
                            this.i.parse(data);
                            break;
                        case 8:
                            this.j.parse(data);
                            break;
                        case 9:
                            this.k.parse(data);
                            break;
                        case 10:
                            this.l.parse(data);
                            break;
                        case 11:
                            if (data != null) {
                                try {
                                    setAuthKey(new String(data));
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                            break;
                        case 12:
                            if (data != null) {
                                try {
                                    setProjectCode(new String(data));
                                } catch (Exception e2) {
                                    e2.printStackTrace();
                                }
                            }
                            break;
                        case 13:
                            this.o.parse(data);
                            break;
                        case 14:
                            if (data != null && data.length != 0) {
                                setAllowConnectFlag(mj1.byteToInt(data[0]));
                            }
                            break;
                    }
                } else if (data != null) {
                    try {
                        setCustomVersionMsg(new String(data));
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
            } else {
                this.c.parse(data);
            }
        }
        return bArr.length;
    }

    public dyf setAllowConnectFlag(int i) {
        this.p = i;
        return this;
    }

    public dyf setAuthKey(String str) {
        this.m = str;
        return this;
    }

    public dyf setCurFunction(int i) {
        this.f.setCurFunction(i);
        return this;
    }

    public dyf setCustomVersionMsg(String str) {
        this.s = str;
        return this;
    }

    public dyf setProjectCode(String str) {
        this.n = str;
        return this;
    }

    public dyf setSdkType(int i) {
        this.h = i;
        return this;
    }

    public dyf setVolume(int i) {
        this.d.setVolume(i);
        return this;
    }

    @Override // defpackage.ad7
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            if (this.c.getVersionName() != null && !this.c.getVersionName().isEmpty()) {
                byteArrayOutputStream.write(new sc9(0, this.c.toData()).toData());
            }
            byteArrayOutputStream.write(new sc9(1, this.d.toData()).toData());
            if (BluetoothAdapter.checkBluetoothAddress(this.e.getEdrAddr())) {
                byteArrayOutputStream.write(new sc9(2, this.e.toData()).toData());
            }
            byteArrayOutputStream.write(new sc9(4, this.f.toData()).toData());
            if (this.g.getVersionName() != null && !this.g.getVersionName().isEmpty()) {
                byteArrayOutputStream.write(new sc9(5, this.g.toData()).toData());
            }
            byteArrayOutputStream.write(new sc9(6, new byte[]{mj1.intToByte(this.h)}).toData());
            if (this.i.getVersionName() != null && !this.i.getVersionName().isEmpty()) {
                byteArrayOutputStream.write(new sc9(7, this.i.toData()).toData());
            }
            byteArrayOutputStream.write(new sc9(8, this.j.toData()).toData());
            byteArrayOutputStream.write(new sc9(9, this.k.toData()).toData());
            byteArrayOutputStream.write(new sc9(10, this.l.toData()).toData());
            String str = this.m;
            if (str != null && !str.isEmpty()) {
                byteArrayOutputStream.write(new sc9(11, stringToData(this.m)).toData());
            }
            String str2 = this.n;
            if (str2 != null && !str2.isEmpty()) {
                byteArrayOutputStream.write(new sc9(12, stringToData(this.n)).toData());
            }
            byteArrayOutputStream.write(new sc9(13, this.o.toData()).toData());
            byteArrayOutputStream.write(new sc9(14, new byte[]{mj1.intToByte(this.p)}).toData());
            if (BluetoothAdapter.checkBluetoothAddress(this.q.getBleAddr())) {
                byteArrayOutputStream.write(new sc9(17, this.q.toData()).toData());
            }
            byteArrayOutputStream.write(new sc9(19, this.r.toData()).toData());
            String str3 = this.s;
            if (str3 != null && !str3.isEmpty()) {
                byteArrayOutputStream.write(new sc9(31, stringToData(this.s)).toData());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // defpackage.nc2
    public String toString() {
        return "TargetInfoResponse{protocolVersion=" + this.c + ", \nsystemInfo=" + this.d + ", \nclassicBtInfo=" + this.e + ", \nfunctionConfiguration=" + this.f + ", \nversion=" + this.g + ", \nsdkType=" + this.h + ", \nuBootVersion=" + this.i + ", \notaSettings=" + this.j + ", \notaState=" + this.k + ", \nproductInfo=" + this.l + ", \nauthKey='" + this.m + "', \nprojectCode='" + this.n + "', \nprotocolMtu=" + this.o + ", \nallowConnectFlag=" + this.p + ", \nbleInfo=" + this.q + ", \nexpandFunc=" + this.r + ", \ncustomVersionMsg='" + this.s + "'}";
    }
}
