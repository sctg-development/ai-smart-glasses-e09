package defpackage;

import android.media.AudioDeviceInfo;
import androidx.media3.common.a;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class cf6 implements pf0 {
    public final pf0 h;

    public cf6(pf0 pf0Var) {
        this.h = pf0Var;
    }

    @Override // defpackage.pf0
    public void configure(a aVar, int i, @l1b int[] iArr) throws pf0.b {
        this.h.configure(aVar, i, iArr);
    }

    @Override // defpackage.pf0
    public void disableTunneling() {
        this.h.disableTunneling();
    }

    @Override // defpackage.pf0
    public void enableTunnelingV21() {
        this.h.enableTunnelingV21();
    }

    @Override // defpackage.pf0
    public void flush() {
        this.h.flush();
    }

    @Override // defpackage.pf0
    @l1b
    public dc0 getAudioAttributes() {
        return this.h.getAudioAttributes();
    }

    @Override // defpackage.pf0
    public long getAudioTrackBufferSizeUs() {
        return this.h.getAudioTrackBufferSizeUs();
    }

    @Override // defpackage.pf0
    public long getCurrentPositionUs(boolean z) {
        return this.h.getCurrentPositionUs(z);
    }

    @Override // defpackage.pf0
    public sd0 getFormatOffloadSupport(a aVar) {
        return this.h.getFormatOffloadSupport(aVar);
    }

    @Override // defpackage.pf0
    public int getFormatSupport(a aVar) {
        return this.h.getFormatSupport(aVar);
    }

    @Override // defpackage.pf0
    public khc getPlaybackParameters() {
        return this.h.getPlaybackParameters();
    }

    @Override // defpackage.pf0
    public boolean getSkipSilenceEnabled() {
        return this.h.getSkipSilenceEnabled();
    }

    @Override // defpackage.pf0
    public boolean handleBuffer(ByteBuffer byteBuffer, long j, int i) throws pf0.c, pf0.h {
        return this.h.handleBuffer(byteBuffer, j, i);
    }

    @Override // defpackage.pf0
    public void handleDiscontinuity() {
        this.h.handleDiscontinuity();
    }

    @Override // defpackage.pf0
    public boolean hasPendingData() {
        return this.h.hasPendingData();
    }

    @Override // defpackage.pf0
    public boolean isEnded() {
        return this.h.isEnded();
    }

    @Override // defpackage.pf0
    public void pause() {
        this.h.pause();
    }

    @Override // defpackage.pf0
    public void play() {
        this.h.play();
    }

    @Override // defpackage.pf0
    public void playToEndOfStream() throws pf0.h {
        this.h.playToEndOfStream();
    }

    @Override // defpackage.pf0
    public void release() {
        this.h.release();
    }

    @Override // defpackage.pf0
    public void reset() {
        this.h.reset();
    }

    @Override // defpackage.pf0
    public void setAudioAttributes(dc0 dc0Var) {
        this.h.setAudioAttributes(dc0Var);
    }

    @Override // defpackage.pf0
    public void setAudioSessionId(int i) {
        this.h.setAudioSessionId(i);
    }

    @Override // defpackage.pf0
    public void setAuxEffectInfo(zk0 zk0Var) {
        this.h.setAuxEffectInfo(zk0Var);
    }

    @Override // defpackage.pf0
    public void setClock(v22 v22Var) {
        this.h.setClock(v22Var);
    }

    @Override // defpackage.pf0
    public void setListener(pf0.d dVar) {
        this.h.setListener(dVar);
    }

    @Override // defpackage.pf0
    @smd(29)
    public void setOffloadDelayPadding(int i, int i2) {
        this.h.setOffloadDelayPadding(i, i2);
    }

    @Override // defpackage.pf0
    @smd(29)
    public void setOffloadMode(int i) {
        this.h.setOffloadMode(i);
    }

    @Override // defpackage.pf0
    public void setOutputStreamOffsetUs(long j) {
        this.h.setOutputStreamOffsetUs(j);
    }

    @Override // defpackage.pf0
    public void setPlaybackParameters(khc khcVar) {
        this.h.setPlaybackParameters(khcVar);
    }

    @Override // defpackage.pf0
    public void setPlayerId(@l1b uic uicVar) {
        this.h.setPlayerId(uicVar);
    }

    @Override // defpackage.pf0
    @smd(23)
    public void setPreferredDevice(@l1b AudioDeviceInfo audioDeviceInfo) {
        this.h.setPreferredDevice(audioDeviceInfo);
    }

    @Override // defpackage.pf0
    public void setSkipSilenceEnabled(boolean z) {
        this.h.setSkipSilenceEnabled(z);
    }

    @Override // defpackage.pf0
    public void setVolume(float f) {
        this.h.setVolume(f);
    }

    @Override // defpackage.pf0
    public boolean supportsFormat(a aVar) {
        return this.h.supportsFormat(aVar);
    }
}
