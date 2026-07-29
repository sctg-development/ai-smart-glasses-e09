package defpackage;

import android.media.AudioManager;
import androidx.media3.exoplayer.b;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dd0 implements AudioManager.OnAudioFocusChangeListener {
    public final /* synthetic */ b a;

    public /* synthetic */ dd0(b bVar) {
        this.a = bVar;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        this.a.handlePlatformAudioFocusChange(i);
    }
}
