package defpackage;

import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.MediaDrmException;
import android.media.NotProvisionedException;
import android.media.UnsupportedSchemeException;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.media3.common.DrmInitData;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class ck6 implements o15 {
    public static final String j = "FrameworkMediaDrm";

    @f4h
    public static final o15.g k = new o15.g() { // from class: uj6
        @Override // o15.g
        public final o15 acquireExoMediaDrm(UUID uuid) {
            return ck6.lambda$static$0(uuid);
        }
    };
    public static final String l = "cenc";
    public static final String m = "https://x";
    public static final String n = "<LA_URL>https://x</LA_URL>";
    public static final int o = 2;
    public final UUID g;
    public final MediaDrm h;
    public int i;

    @smd(31)
    public static class a {
        private a() {
        }

        public static boolean requiresSecureDecoder(MediaDrm mediaDrm, String str, int i) {
            return mediaDrm.requiresSecureDecoder(str, i);
        }

        public static void setLogSessionIdOnMediaDrmSession(MediaDrm mediaDrm, byte[] bArr, uic uicVar) {
            LogSessionId logSessionId = uicVar.getLogSessionId();
            if (logSessionId.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            ak6.a(r80.checkNotNull(mediaDrm.getPlaybackComponent(bArr))).setLogSessionId(logSessionId);
        }
    }

    private ck6(UUID uuid) throws UnsupportedSchemeException {
        r80.checkNotNull(uuid);
        r80.checkArgument(!ij1.l2.equals(uuid), "Use C.CLEARKEY_UUID instead");
        this.g = uuid;
        MediaDrm mediaDrm = new MediaDrm(adjustUuid(uuid));
        this.h = mediaDrm;
        this.i = 1;
        if (ij1.n2.equals(uuid) && needsForceWidevineL3Workaround()) {
            forceWidevineL3(mediaDrm);
        }
    }

    private static byte[] addLaUrlAttributeIfMissing(byte[] bArr) {
        o0c o0cVar = new o0c(bArr);
        int littleEndianInt = o0cVar.readLittleEndianInt();
        short littleEndianShort = o0cVar.readLittleEndianShort();
        short littleEndianShort2 = o0cVar.readLittleEndianShort();
        if (littleEndianShort != 1 || littleEndianShort2 != 1) {
            q49.i(j, "Unexpected record count or type. Skipping LA_URL workaround.");
            return bArr;
        }
        short littleEndianShort3 = o0cVar.readLittleEndianShort();
        Charset charset = StandardCharsets.UTF_16LE;
        String string = o0cVar.readString(littleEndianShort3, charset);
        if (string.contains("<LA_URL>")) {
            return bArr;
        }
        int iIndexOf = string.indexOf("</DATA>");
        if (iIndexOf == -1) {
            q49.w(j, "Could not find the </DATA> tag. Skipping LA_URL workaround.");
        }
        String str = string.substring(0, iIndexOf) + n + string.substring(iIndexOf);
        int i = littleEndianInt + 52;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt(i);
        byteBufferAllocate.putShort(littleEndianShort);
        byteBufferAllocate.putShort(littleEndianShort2);
        byteBufferAllocate.putShort((short) (str.length() * 2));
        byteBufferAllocate.put(str.getBytes(charset));
        return byteBufferAllocate.array();
    }

    private String adjustLicenseServerUrl(String str) {
        if (n.equals(str)) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 33 && "https://default.url".equals(str)) {
            String propertyString = getPropertyString("version");
            if (Objects.equals(propertyString, "1.2") || Objects.equals(propertyString, "aidl-1")) {
                return "";
            }
        }
        return str;
    }

    private static byte[] adjustRequestData(UUID uuid, byte[] bArr) {
        return ij1.m2.equals(uuid) ? wz1.adjustRequestData(bArr) : bArr;
    }

    private static byte[] adjustRequestInitData(UUID uuid, byte[] bArr) {
        byte[] schemeSpecificData;
        v0d.a psshAtom;
        UUID uuid2 = ij1.o2;
        if (uuid2.equals(uuid)) {
            byte[] schemeSpecificData2 = v0d.parseSchemeSpecificData(bArr, uuid);
            if (schemeSpecificData2 != null) {
                bArr = schemeSpecificData2;
            }
            bArr = v0d.buildPsshAtom(uuid2, addLaUrlAttributeIfMissing(bArr));
        }
        if (cdmRequiresCommonPsshUuid(uuid) && (psshAtom = v0d.parsePsshAtom(bArr)) != null) {
            bArr = v0d.buildPsshAtom(ij1.l2, psshAtom.d, psshAtom.c);
        }
        if (uuid2.equals(uuid) && "Amazon".equals(Build.MANUFACTURER)) {
            String str = Build.MODEL;
            if (("AFTB".equals(str) || "AFTS".equals(str) || "AFTM".equals(str) || "AFTT".equals(str)) && (schemeSpecificData = v0d.parseSchemeSpecificData(bArr, uuid)) != null) {
                return schemeSpecificData;
            }
        }
        return bArr;
    }

    private static String adjustRequestMimeType(UUID uuid, String str) {
        return str;
    }

    private static UUID adjustUuid(UUID uuid) {
        return cdmRequiresCommonPsshUuid(uuid) ? ij1.l2 : uuid;
    }

    private static boolean cdmRequiresCommonPsshUuid(UUID uuid) {
        return Build.VERSION.SDK_INT < 27 && Objects.equals(uuid, ij1.m2);
    }

    private static void forceWidevineL3(MediaDrm mediaDrm) {
        mediaDrm.setPropertyString("securityLevel", "L3");
    }

    private static DrmInitData.SchemeData getSchemeData(UUID uuid, List<DrmInitData.SchemeData> list) {
        if (!ij1.n2.equals(uuid)) {
            return list.get(0);
        }
        if (Build.VERSION.SDK_INT >= 28 && list.size() > 1) {
            DrmInitData.SchemeData schemeData = list.get(0);
            int i = 0;
            int length = 0;
            while (true) {
                if (i >= list.size()) {
                    byte[] bArr = new byte[length];
                    int i2 = 0;
                    for (int i3 = 0; i3 < list.size(); i3++) {
                        byte[] bArr2 = (byte[]) r80.checkNotNull(list.get(i3).e);
                        int length2 = bArr2.length;
                        System.arraycopy(bArr2, 0, bArr, i2, length2);
                        i2 += length2;
                    }
                    return schemeData.copyWithData(bArr);
                }
                DrmInitData.SchemeData schemeData2 = list.get(i);
                byte[] bArr3 = (byte[]) r80.checkNotNull(schemeData2.e);
                if (!Objects.equals(schemeData2.d, schemeData.d) || !Objects.equals(schemeData2.c, schemeData.c) || !v0d.isPsshAtom(bArr3)) {
                    break;
                }
                length += bArr3.length;
                i++;
            }
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            DrmInitData.SchemeData schemeData3 = list.get(i4);
            if (v0d.parseVersion((byte[]) r80.checkNotNull(schemeData3.e)) == 1) {
                return schemeData3;
            }
        }
        return list.get(0);
    }

    public static boolean isCryptoSchemeSupported(UUID uuid) {
        return MediaDrm.isCryptoSchemeSupported(adjustUuid(uuid));
    }

    @smd(31)
    private boolean isMediaDrmRequiresSecureDecoderImplemented() {
        if (!this.g.equals(ij1.n2)) {
            return this.g.equals(ij1.m2);
        }
        String propertyString = getPropertyString("version");
        return (propertyString.startsWith("v5.") || propertyString.startsWith("14.") || propertyString.startsWith("15.") || propertyString.startsWith("16.0")) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setOnEventListener$1(o15.d dVar, MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
        dVar.onEvent(this, bArr, i, i2, bArr2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setOnExpirationUpdateListener$3(o15.e eVar, MediaDrm mediaDrm, byte[] bArr, long j2) {
        eVar.onExpirationUpdate(this, bArr, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setOnKeyStatusChangeListener$2(o15.f fVar, MediaDrm mediaDrm, byte[] bArr, List list, boolean z) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaDrm.KeyStatus keyStatus = (MediaDrm.KeyStatus) it.next();
            arrayList.add(new o15.c(keyStatus.getStatusCode(), keyStatus.getKeyId()));
        }
        fVar.onKeyStatusChange(this, bArr, arrayList, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ o15 lambda$static$0(UUID uuid) {
        try {
            return newInstance(uuid);
        } catch (i4h unused) {
            q49.e(j, "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
            return new tk4();
        }
    }

    private static boolean needsForceWidevineL3Workaround() {
        return "ASUS_Z00AD".equals(Build.MODEL);
    }

    @f4h
    public static ck6 newInstance(UUID uuid) throws i4h {
        try {
            return new ck6(uuid);
        } catch (UnsupportedSchemeException e) {
            throw new i4h(1, e);
        } catch (Exception e2) {
            throw new i4h(2, e2);
        }
    }

    @Override // defpackage.o15
    @f4h
    public synchronized void acquire() {
        r80.checkState(this.i > 0);
        this.i++;
    }

    @Override // defpackage.o15
    @f4h
    public void closeSession(byte[] bArr) {
        this.h.closeSession(bArr);
    }

    @Override // defpackage.o15
    @f4h
    public int getCryptoType() {
        return 2;
    }

    @Override // defpackage.o15
    @f4h
    @nrf({"WrongConstant"})
    public o15.b getKeyRequest(byte[] bArr, @l1b List<DrmInitData.SchemeData> list, int i, @l1b HashMap<String, String> map) throws NotProvisionedException {
        DrmInitData.SchemeData schemeData;
        byte[] bArrAdjustRequestInitData;
        String strAdjustRequestMimeType;
        if (list != null) {
            schemeData = getSchemeData(this.g, list);
            bArrAdjustRequestInitData = adjustRequestInitData(this.g, (byte[]) r80.checkNotNull(schemeData.e));
            strAdjustRequestMimeType = adjustRequestMimeType(this.g, schemeData.d);
        } else {
            schemeData = null;
            bArrAdjustRequestInitData = null;
            strAdjustRequestMimeType = null;
        }
        MediaDrm.KeyRequest keyRequest = this.h.getKeyRequest(bArr, bArrAdjustRequestInitData, strAdjustRequestMimeType, i, map);
        byte[] bArrAdjustRequestData = adjustRequestData(this.g, keyRequest.getData());
        String strAdjustLicenseServerUrl = adjustLicenseServerUrl(keyRequest.getDefaultUrl());
        if (TextUtils.isEmpty(strAdjustLicenseServerUrl) && schemeData != null && !TextUtils.isEmpty(schemeData.c)) {
            strAdjustLicenseServerUrl = schemeData.c;
        }
        return new o15.b(bArrAdjustRequestData, strAdjustLicenseServerUrl, keyRequest.getRequestType());
    }

    @Override // defpackage.o15
    @l1b
    @f4h
    public PersistableBundle getMetrics() {
        if (Build.VERSION.SDK_INT < 28) {
            return null;
        }
        return this.h.getMetrics();
    }

    @Override // defpackage.o15
    @smd(29)
    @f4h
    public List<byte[]> getOfflineLicenseKeySetIds() {
        if (Build.VERSION.SDK_INT >= 29) {
            return this.h.getOfflineLicenseKeySetIds();
        }
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.o15
    @f4h
    public byte[] getPropertyByteArray(String str) {
        return this.h.getPropertyByteArray(str);
    }

    @Override // defpackage.o15
    @f4h
    public String getPropertyString(String str) {
        return this.h.getPropertyString(str);
    }

    @Override // defpackage.o15
    @f4h
    public o15.h getProvisionRequest() {
        MediaDrm.ProvisionRequest provisionRequest = this.h.getProvisionRequest();
        return new o15.h(provisionRequest.getData(), provisionRequest.getDefaultUrl());
    }

    @Override // defpackage.o15
    @f4h
    public byte[] openSession() throws MediaDrmException {
        return this.h.openSession();
    }

    @Override // defpackage.o15
    @l1b
    @f4h
    public byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) throws DeniedByServerException, NotProvisionedException {
        if (ij1.m2.equals(this.g)) {
            bArr2 = wz1.adjustResponseData(bArr2);
        }
        return this.h.provideKeyResponse(bArr, bArr2);
    }

    @Override // defpackage.o15
    @f4h
    public void provideProvisionResponse(byte[] bArr) throws DeniedByServerException {
        this.h.provideProvisionResponse(bArr);
    }

    @Override // defpackage.o15
    @f4h
    public Map<String, String> queryKeyStatus(byte[] bArr) {
        return this.h.queryKeyStatus(bArr);
    }

    @Override // defpackage.o15
    @f4h
    public synchronized void release() {
        int i = this.i - 1;
        this.i = i;
        if (i == 0) {
            this.h.release();
        }
    }

    @Override // defpackage.o15
    @smd(29)
    @f4h
    public void removeOfflineLicense(byte[] bArr) {
        if (Build.VERSION.SDK_INT < 29) {
            throw new UnsupportedOperationException();
        }
        this.h.removeOfflineLicense(bArr);
    }

    @Override // defpackage.o15
    @f4h
    public boolean requiresSecureDecoder(byte[] bArr, String str) throws Throwable {
        boolean zRequiresSecureDecoderComponent;
        if (Build.VERSION.SDK_INT >= 31 && isMediaDrmRequiresSecureDecoderImplemented()) {
            MediaDrm mediaDrm = this.h;
            return a.requiresSecureDecoder(mediaDrm, str, mediaDrm.getSecurityLevel(bArr));
        }
        MediaCrypto mediaCrypto = null;
        try {
            try {
                MediaCrypto mediaCrypto2 = new MediaCrypto(adjustUuid(this.g), bArr);
                try {
                    zRequiresSecureDecoderComponent = mediaCrypto2.requiresSecureDecoderComponent(str);
                    mediaCrypto2.release();
                } catch (MediaCryptoException unused) {
                    mediaCrypto = mediaCrypto2;
                    zRequiresSecureDecoderComponent = !this.g.equals(ij1.m2);
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                } catch (Throwable th) {
                    th = th;
                    mediaCrypto = mediaCrypto2;
                    if (mediaCrypto != null) {
                        mediaCrypto.release();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (MediaCryptoException unused2) {
        }
        return zRequiresSecureDecoderComponent;
    }

    @Override // defpackage.o15
    @f4h
    public void restoreKeys(byte[] bArr, byte[] bArr2) {
        this.h.restoreKeys(bArr, bArr2);
    }

    @Override // defpackage.o15
    @f4h
    public void setOnEventListener(@l1b final o15.d dVar) {
        this.h.setOnEventListener(dVar == null ? null : new MediaDrm.OnEventListener() { // from class: wj6
            @Override // android.media.MediaDrm.OnEventListener
            public final void onEvent(MediaDrm mediaDrm, byte[] bArr, int i, int i2, byte[] bArr2) {
                this.a.lambda$setOnEventListener$1(dVar, mediaDrm, bArr, i, i2, bArr2);
            }
        });
    }

    @Override // defpackage.o15
    @smd(23)
    @f4h
    public void setOnExpirationUpdateListener(@l1b final o15.e eVar) {
        this.h.setOnExpirationUpdateListener(eVar == null ? null : new MediaDrm.OnExpirationUpdateListener() { // from class: vj6
            @Override // android.media.MediaDrm.OnExpirationUpdateListener
            public final void onExpirationUpdate(MediaDrm mediaDrm, byte[] bArr, long j2) {
                this.a.lambda$setOnExpirationUpdateListener$3(eVar, mediaDrm, bArr, j2);
            }
        }, (Handler) null);
    }

    @Override // defpackage.o15
    @smd(23)
    @f4h
    public void setOnKeyStatusChangeListener(@l1b final o15.f fVar) {
        this.h.setOnKeyStatusChangeListener(fVar == null ? null : new MediaDrm.OnKeyStatusChangeListener() { // from class: xj6
            @Override // android.media.MediaDrm.OnKeyStatusChangeListener
            public final void onKeyStatusChange(MediaDrm mediaDrm, byte[] bArr, List list, boolean z) {
                this.a.lambda$setOnKeyStatusChangeListener$2(fVar, mediaDrm, bArr, list, z);
            }
        }, (Handler) null);
    }

    @Override // defpackage.o15
    @f4h
    public void setPlayerIdForSession(byte[] bArr, uic uicVar) {
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                a.setLogSessionIdOnMediaDrmSession(this.h, bArr, uicVar);
            } catch (UnsupportedOperationException unused) {
                q49.w(j, "setLogSessionId failed.");
            }
        }
    }

    @Override // defpackage.o15
    @f4h
    public void setPropertyByteArray(String str, byte[] bArr) {
        this.h.setPropertyByteArray(str, bArr);
    }

    @Override // defpackage.o15
    @f4h
    public void setPropertyString(String str, String str2) {
        this.h.setPropertyString(str, str2);
    }

    @Override // defpackage.o15
    @f4h
    public nj6 createCryptoConfig(byte[] bArr) throws MediaCryptoException {
        return new nj6(adjustUuid(this.g), bArr);
    }
}
