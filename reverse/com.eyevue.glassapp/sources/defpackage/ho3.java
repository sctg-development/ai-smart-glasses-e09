package defpackage;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioTrack;
import android.os.Build;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class ho3 implements zn3.g {
    private AudioTrack createAudioTrackV21(pf0.a aVar, dc0 dc0Var, int i) {
        return new AudioTrack(getAudioTrackAttributesV21(dc0Var, aVar.d), x8h.getAudioFormat(aVar.b, aVar.c, aVar.a), aVar.f, 1, i);
    }

    @smd(23)
    private AudioTrack createAudioTrackV23(pf0.a aVar, dc0 dc0Var, int i, @l1b Context context) {
        AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(getAudioTrackAttributesV21(dc0Var, aVar.d)).setAudioFormat(x8h.getAudioFormat(aVar.b, aVar.c, aVar.a)).setTransferMode(1).setBufferSizeInBytes(aVar.f).setSessionId(i);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            setOffloadedPlaybackV29(sessionId, aVar.e);
        }
        if (i2 >= 34 && context != null) {
            sessionId.setContext(context);
        }
        return a(sessionId).build();
    }

    private AudioAttributes getAudioTrackAttributesV21(dc0 dc0Var, boolean z) {
        return z ? getAudioTrackTunnelingAttributesV21() : dc0Var.getAudioAttributesV21().a;
    }

    private AudioAttributes getAudioTrackTunnelingAttributesV21() {
        return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
    }

    @smd(29)
    private void setOffloadedPlaybackV29(AudioTrack.Builder builder, boolean z) {
        builder.setOffloadedPlayback(z);
    }

    @vn1
    @smd(23)
    public AudioTrack.Builder a(AudioTrack.Builder builder) {
        return builder;
    }

    @Override // zn3.g
    public final AudioTrack getAudioTrack(pf0.a aVar, dc0 dc0Var, int i, @l1b Context context) {
        return createAudioTrackV23(aVar, dc0Var, i, context);
    }
}
