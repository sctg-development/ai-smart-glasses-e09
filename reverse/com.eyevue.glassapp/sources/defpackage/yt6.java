package defpackage;

import com.bumptech.glide.load.resource.gif.GifDrawable;

/* JADX INFO: loaded from: classes4.dex */
public class yt6 implements sod<GifDrawable, byte[]> {
    @Override // defpackage.sod
    @l1b
    public jnd<byte[]> transcode(@kya jnd<GifDrawable> jndVar, @kya oqb oqbVar) {
        return new dj1(di1.toBytes(jndVar.get().getBuffer()));
    }
}
