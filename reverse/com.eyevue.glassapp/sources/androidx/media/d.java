package androidx.media;

import android.content.Context;
import android.media.session.MediaSessionManager;
import defpackage.o8a;
import defpackage.smd;

/* JADX INFO: loaded from: classes3.dex */
@smd(28)
public class d extends c {
    public MediaSessionManager h;

    public d(Context context) {
        super(context);
        this.h = (MediaSessionManager) context.getSystemService("media_session");
    }

    @Override // androidx.media.c, androidx.media.e, androidx.media.b.a
    public boolean isTrustedForMediaControl(b.c cVar) {
        return super.isTrustedForMediaControl(cVar);
    }

    public static final class a extends e.a {
        public final MediaSessionManager.RemoteUserInfo d;

        public a(String str, int i, int i2) {
            super(str, i, i2);
            this.d = o8a.a(str, i, i2);
        }

        public a(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            super(remoteUserInfo.getPackageName(), remoteUserInfo.getPid(), remoteUserInfo.getUid());
            this.d = remoteUserInfo;
        }
    }
}
