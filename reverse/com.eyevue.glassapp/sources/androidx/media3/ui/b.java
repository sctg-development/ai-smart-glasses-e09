package androidx.media3.ui;

import android.app.PendingIntent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import defpackage.f4h;
import defpackage.l1b;
import defpackage.yhc;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class b implements e.InterfaceC0156e {

    @l1b
    public final PendingIntent a;

    public b(@l1b PendingIntent pendingIntent) {
        this.a = pendingIntent;
    }

    @Override // androidx.media3.ui.e.InterfaceC0156e
    @l1b
    public PendingIntent createCurrentContentIntent(yhc yhcVar) {
        return this.a;
    }

    @Override // androidx.media3.ui.e.InterfaceC0156e
    @l1b
    public CharSequence getCurrentContentText(yhc yhcVar) {
        if (!yhcVar.isCommandAvailable(18)) {
            return null;
        }
        CharSequence charSequence = yhcVar.getMediaMetadata().b;
        return !TextUtils.isEmpty(charSequence) ? charSequence : yhcVar.getMediaMetadata().d;
    }

    @Override // androidx.media3.ui.e.InterfaceC0156e
    public CharSequence getCurrentContentTitle(yhc yhcVar) {
        if (!yhcVar.isCommandAvailable(18)) {
            return "";
        }
        CharSequence charSequence = yhcVar.getMediaMetadata().e;
        if (!TextUtils.isEmpty(charSequence)) {
            return charSequence;
        }
        CharSequence charSequence2 = yhcVar.getMediaMetadata().a;
        return charSequence2 != null ? charSequence2 : "";
    }

    @Override // androidx.media3.ui.e.InterfaceC0156e
    @l1b
    public Bitmap getCurrentLargeIcon(yhc yhcVar, e.b bVar) {
        byte[] bArr;
        if (yhcVar.isCommandAvailable(18) && (bArr = yhcVar.getMediaMetadata().k) != null) {
            return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        }
        return null;
    }
}
