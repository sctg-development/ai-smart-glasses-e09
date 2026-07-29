package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class nb7 implements v0a {
    public final hg3.a a;

    @l1b
    public final String b;
    public final boolean c;
    public final Map<String, String> d;

    public nb7(@l1b String str, hg3.a aVar) {
        this(str, false, aVar);
    }

    public void clearAllKeyRequestProperties() {
        synchronized (this.d) {
            this.d.clear();
        }
    }

    public void clearKeyRequestProperty(String str) {
        r80.checkNotNull(str);
        synchronized (this.d) {
            this.d.remove(str);
        }
    }

    @Override // defpackage.v0a
    public byte[] executeKeyRequest(UUID uuid, o15.b bVar) throws w0a {
        String str;
        String licenseServerUrl = bVar.getLicenseServerUrl();
        if (this.c || TextUtils.isEmpty(licenseServerUrl)) {
            licenseServerUrl = this.b;
        }
        if (TextUtils.isEmpty(licenseServerUrl)) {
            qg3.b bVar2 = new qg3.b();
            Uri uri = Uri.EMPTY;
            throw new w0a(bVar2.setUri(uri).build(), uri, uk7.of(), 0L, new IllegalStateException("No license URL"));
        }
        HashMap map = new HashMap();
        UUID uuid2 = ij1.o2;
        if (uuid2.equals(uuid)) {
            str = "text/xml";
        } else {
            str = ij1.m2.equals(uuid) ? "application/json" : "application/octet-stream";
        }
        map.put("Content-Type", str);
        if (uuid2.equals(uuid)) {
            map.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (this.d) {
            map.putAll(this.d);
        }
        return zj4.executePost(this.a.createDataSource(), licenseServerUrl, bVar.getData(), map);
    }

    @Override // defpackage.v0a
    public byte[] executeProvisionRequest(UUID uuid, o15.h hVar) throws w0a {
        return zj4.executePost(this.a.createDataSource(), hVar.getDefaultUrl() + "&signedRequest=" + x8h.fromUtf8Bytes(hVar.getData()), null, Collections.emptyMap());
    }

    public void setKeyRequestProperty(String str, String str2) {
        r80.checkNotNull(str);
        r80.checkNotNull(str2);
        synchronized (this.d) {
            this.d.put(str, str2);
        }
    }

    public nb7(@l1b String str, boolean z, hg3.a aVar) {
        r80.checkArgument((z && TextUtils.isEmpty(str)) ? false : true);
        this.a = aVar;
        this.b = str;
        this.c = z;
        this.d = new HashMap();
    }
}
