package defpackage;

import com.watchfun.voicenotes.widget.CustomSeekBar;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class bmh implements CustomSeekBar.a {
    public final /* synthetic */ r4a a;

    @Override // com.watchfun.voicenotes.widget.CustomSeekBar.a
    public final void onProgressChanged(float f) {
        this.a.seekTo(f);
    }
}
