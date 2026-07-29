package defpackage;

import android.media.MediaDrmException;
import android.os.PersistableBundle;
import androidx.media3.common.DrmInitData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class tk4 implements o15 {
    public static tk4 getInstance() {
        return new tk4();
    }

    @Override // defpackage.o15
    public void acquire() {
    }

    @Override // defpackage.o15
    public void closeSession(byte[] bArr) {
    }

    @Override // defpackage.o15
    public v83 createCryptoConfig(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // defpackage.o15
    public int getCryptoType() {
        return 1;
    }

    @Override // defpackage.o15
    public o15.b getKeyRequest(byte[] bArr, @l1b List<DrmInitData.SchemeData> list, int i, @l1b HashMap<String, String> map) {
        throw new IllegalStateException();
    }

    @Override // defpackage.o15
    @l1b
    public PersistableBundle getMetrics() {
        return null;
    }

    @Override // defpackage.o15
    public byte[] getPropertyByteArray(String str) {
        return x8h.f;
    }

    @Override // defpackage.o15
    public String getPropertyString(String str) {
        return "";
    }

    @Override // defpackage.o15
    public o15.h getProvisionRequest() {
        throw new IllegalStateException();
    }

    @Override // defpackage.o15
    public byte[] openSession() throws MediaDrmException {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // defpackage.o15
    @l1b
    public byte[] provideKeyResponse(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // defpackage.o15
    public void provideProvisionResponse(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // defpackage.o15
    public Map<String, String> queryKeyStatus(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // defpackage.o15
    public void release() {
    }

    @Override // defpackage.o15
    public boolean requiresSecureDecoder(byte[] bArr, String str) {
        throw new IllegalStateException();
    }

    @Override // defpackage.o15
    public void restoreKeys(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // defpackage.o15
    public void setOnEventListener(@l1b o15.d dVar) {
    }

    @Override // defpackage.o15
    public void setOnExpirationUpdateListener(@l1b o15.e eVar) {
    }

    @Override // defpackage.o15
    public void setOnKeyStatusChangeListener(@l1b o15.f fVar) {
    }

    @Override // defpackage.o15
    public void setPropertyByteArray(String str, byte[] bArr) {
    }

    @Override // defpackage.o15
    public void setPropertyString(String str, String str2) {
    }
}
