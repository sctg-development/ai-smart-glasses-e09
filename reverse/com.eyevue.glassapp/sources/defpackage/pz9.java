package defpackage;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.util.Pair;
import androidx.media3.exoplayer.q;
import androidx.media3.exoplayer.s;
import com.google.android.gms.common.Scopes;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class pz9 extends zz9 implements nz9 {
    public static final String f3 = "MediaCodecAudioRenderer";
    public static final String g3 = "v-bits-per-sample";
    public final Context P2;
    public final gf0.a Q2;
    public final pf0 R2;

    @l1b
    public final xb9 S2;
    public int T2;
    public boolean U2;
    public boolean V2;

    @l1b
    public androidx.media3.common.a W2;

    @l1b
    public androidx.media3.common.a X2;
    public long Y2;
    public boolean Z2;
    public boolean a3;
    public boolean b3;
    public int c3;
    public boolean d3;
    public long e3;

    @smd(23)
    public static final class b {
        private b() {
        }

        public static void setAudioSinkPreferredDevice(pf0 pf0Var, @l1b Object obj) {
            pf0Var.setPreferredDevice((AudioDeviceInfo) obj);
        }
    }

    public final class c implements pf0.d {
        private c() {
        }

        @Override // pf0.d
        public void onAudioCapabilitiesChanged() {
            pz9.this.s();
        }

        @Override // pf0.d
        public void onAudioSessionIdChanged(int i) {
            if (Build.VERSION.SDK_INT >= 35 && pz9.this.S2 != null) {
                pz9.this.S2.setAudioSessionId(i);
            }
            pz9.this.Q2.audioSessionIdChanged(i);
        }

        @Override // pf0.d
        public void onAudioSinkError(Exception exc) {
            q49.e(pz9.f3, "Audio sink error", exc);
            pz9.this.Q2.audioSinkError(exc);
        }

        @Override // pf0.d
        public void onAudioTrackInitialized(pf0.a aVar) {
            pz9.this.Q2.audioTrackInitialized(aVar);
        }

        @Override // pf0.d
        public void onAudioTrackReleased(pf0.a aVar) {
            pz9.this.Q2.audioTrackReleased(aVar);
        }

        @Override // pf0.d
        public void onOffloadBufferEmptying() {
            q.c cVarT = pz9.this.T();
            if (cVarT != null) {
                cVarT.onWakeup();
            }
        }

        @Override // pf0.d
        public void onOffloadBufferFull() {
            q.c cVarT = pz9.this.T();
            if (cVarT != null) {
                cVarT.onSleep();
            }
        }

        @Override // pf0.d
        public void onPositionAdvancing(long j) {
            pz9.this.Q2.positionAdvancing(j);
        }

        @Override // pf0.d
        public void onPositionDiscontinuity() {
            pz9.this.I0();
        }

        @Override // pf0.d
        public void onSilenceSkipped() {
            pz9.this.b3 = true;
        }

        @Override // pf0.d
        public void onSkipSilenceEnabledChanged(boolean z) {
            pz9.this.Q2.skipSilenceEnabledChanged(z);
        }

        @Override // pf0.d
        public void onUnderrun(int i, long j, long j2) {
            pz9.this.Q2.underrun(i, j, j2);
        }
    }

    public pz9(Context context, d0a d0aVar) {
        this(context, d0aVar, null, null);
    }

    private static boolean codecNeedsDiscardChannelsWorkaround(String str) {
        return false;
    }

    private static boolean codecNeedsVorbisToAndroidChannelMappingWorkaround(String str) {
        return str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
    }

    private static boolean deviceDoesntSupportOperatingRate() {
        return false;
    }

    private int getAudioOffloadSupport(androidx.media3.common.a aVar) {
        sd0 formatOffloadSupport = this.R2.getFormatOffloadSupport(aVar);
        if (!formatOffloadSupport.a) {
            return 0;
        }
        int i = formatOffloadSupport.b ? x5.g : 512;
        return formatOffloadSupport.c ? i | 2048 : i;
    }

    private int getCodecMaxInputSize(sz9 sz9Var, androidx.media3.common.a aVar) {
        "OMX.google.raw.decoder".equals(sz9Var.a);
        return aVar.p;
    }

    private static List<sz9> getDecoderInfos(d0a d0aVar, androidx.media3.common.a aVar, boolean z, pf0 pf0Var) throws n0a.c {
        sz9 decryptOnlyDecoderInfo;
        if (aVar.o == null) {
            return qk7.of();
        }
        return (!pf0Var.supportsFormat(aVar) || (decryptOnlyDecoderInfo = n0a.getDecryptOnlyDecoderInfo()) == null) ? n0a.getDecoderInfosSoftMatch(d0aVar, aVar, z, false) : qk7.of(decryptOnlyDecoderInfo);
    }

    private void setAudioSessionId(int i) {
        xb9 xb9Var;
        this.R2.setAudioSessionId(i);
        if (Build.VERSION.SDK_INT < 35 || (xb9Var = this.S2) == null) {
            return;
        }
        xb9Var.setAudioSessionId(i);
    }

    private void updateCodecImportance() {
        oz9 oz9VarE = E();
        if (oz9VarE != null && Build.VERSION.SDK_INT >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.c3));
            oz9VarE.setParameters(bundle);
        }
    }

    private void updateCurrentPosition() {
        long currentPositionUs = this.R2.getCurrentPositionUs(isEnded());
        if (currentPositionUs != Long.MIN_VALUE) {
            if (!this.Z2) {
                currentPositionUs = Math.max(this.Y2, currentPositionUs);
            }
            this.Y2 = currentPositionUs;
            this.Z2 = false;
        }
    }

    @Override // defpackage.zz9
    public ck3 B(sz9 sz9Var, androidx.media3.common.a aVar, androidx.media3.common.a aVar2) {
        ck3 ck3VarCanReuseCodec = sz9Var.canReuseCodec(aVar, aVar2);
        int i = ck3VarCanReuseCodec.e;
        if (X(aVar2)) {
            i |= 32768;
        }
        if (getCodecMaxInputSize(sz9Var, aVar2) > this.T2) {
            i |= 64;
        }
        int i2 = i;
        return new ck3(sz9Var.a, aVar, aVar2, i2 != 0 ? 0 : ck3VarCanReuseCodec.d, i2);
    }

    public int G0(sz9 sz9Var, androidx.media3.common.a aVar, androidx.media3.common.a[] aVarArr) {
        int codecMaxInputSize = getCodecMaxInputSize(sz9Var, aVar);
        if (aVarArr.length == 1) {
            return codecMaxInputSize;
        }
        for (androidx.media3.common.a aVar2 : aVarArr) {
            if (sz9Var.canReuseCodec(aVar, aVar2).d != 0) {
                codecMaxInputSize = Math.max(codecMaxInputSize, getCodecMaxInputSize(sz9Var, aVar2));
            }
        }
        return codecMaxInputSize;
    }

    @nrf({"InlinedApi"})
    public MediaFormat H0(androidx.media3.common.a aVar, String str, int i, float f) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", aVar.G);
        mediaFormat.setInteger("sample-rate", aVar.H);
        e1a.setCsdBuffers(mediaFormat, aVar.r);
        e1a.maybeSetInteger(mediaFormat, "max-input-size", i);
        int i2 = Build.VERSION.SDK_INT;
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f && !deviceDoesntSupportOperatingRate()) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if (hfa.V.equals(aVar.o)) {
            Pair<Integer, Integer> codecProfileAndLevel = m42.getCodecProfileAndLevel(aVar);
            if (codecProfileAndLevel != null) {
                e1a.maybeSetInteger(mediaFormat, Scopes.PROFILE, ((Integer) codecProfileAndLevel.first).intValue());
                e1a.maybeSetInteger(mediaFormat, FirebaseAnalytics.d.t, ((Integer) codecProfileAndLevel.second).intValue());
            }
            if (i2 <= 28) {
                mediaFormat.setInteger("ac4-is-sync", 1);
            }
        }
        if (this.R2.getFormatSupport(x8h.getPcmFormat(4, aVar.G, aVar.H)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i2 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i2 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.c3));
        }
        return mediaFormat;
    }

    @em1
    public void I0() {
        this.Z2 = true;
    }

    @Override // defpackage.zz9
    public float K(float f, androidx.media3.common.a aVar, androidx.media3.common.a[] aVarArr) {
        int iMax = -1;
        for (androidx.media3.common.a aVar2 : aVarArr) {
            int i = aVar2.H;
            if (i != -1) {
                iMax = Math.max(iMax, i);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return f * iMax;
    }

    @Override // defpackage.zz9
    public List<sz9> M(d0a d0aVar, androidx.media3.common.a aVar, boolean z) throws n0a.c {
        return n0a.getDecoderInfosSortedByFormatSupport(getDecoderInfos(d0aVar, aVar, z, this.R2), aVar);
    }

    @Override // defpackage.zz9
    public long N(long j, long j2, boolean z) {
        boolean z2 = this.e3 != ij1.b;
        if (!this.d3) {
            return (z2 || super.isEnded()) ? 1000000L : 10000L;
        }
        long audioTrackBufferSizeUs = this.R2.getAudioTrackBufferSizeUs();
        if (!z2 || audioTrackBufferSizeUs == ij1.b) {
            return 10000L;
        }
        return Math.max(10000L, ((long) ((Math.min(audioTrackBufferSizeUs, this.e3 - j) / (getPlaybackParameters() != null ? getPlaybackParameters().a : 1.0f)) / 2.0f)) - (x8h.msToUs(c().elapsedRealtime()) - j2));
    }

    @Override // defpackage.zz9
    public oz9.a P(sz9 sz9Var, androidx.media3.common.a aVar, @l1b MediaCrypto mediaCrypto, float f) {
        this.T2 = G0(sz9Var, aVar, j());
        this.U2 = codecNeedsDiscardChannelsWorkaround(sz9Var.a);
        this.V2 = codecNeedsVorbisToAndroidChannelMappingWorkaround(sz9Var.a);
        MediaFormat mediaFormatH0 = H0(aVar, sz9Var.c, this.T2, f);
        this.X2 = (!hfa.P.equals(sz9Var.b) || hfa.P.equals(aVar.o)) ? null : aVar;
        return oz9.a.createForAudioDecoding(sz9Var, mediaFormatH0, aVar, mediaCrypto, this.S2);
    }

    @Override // defpackage.zz9
    public void U(ak3 ak3Var) {
        androidx.media3.common.a aVar;
        if (Build.VERSION.SDK_INT < 29 || (aVar = ak3Var.b) == null || !Objects.equals(aVar.o, hfa.c0) || !W()) {
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) r80.checkNotNull(ak3Var.m);
        int i = ((androidx.media3.common.a) r80.checkNotNull(ak3Var.b)).J;
        if (byteBuffer.remaining() == 8) {
            this.R2.setOffloadDelayPadding(i, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / ij1.k));
        }
    }

    @Override // defpackage.zz9
    public void a0(Exception exc) {
        q49.e(f3, "Audio codec error", exc);
        this.Q2.audioCodecError(exc);
    }

    @Override // defpackage.zz9
    public void b0(String str, oz9.a aVar, long j, long j2) {
        this.Q2.decoderInitialized(str, j, j2);
    }

    @Override // defpackage.zz9
    public void c0(String str) {
        this.Q2.decoderReleased(str);
    }

    @Override // defpackage.zz9
    @l1b
    public ck3 d0(te6 te6Var) throws p15 {
        androidx.media3.common.a aVar = (androidx.media3.common.a) r80.checkNotNull(te6Var.b);
        this.W2 = aVar;
        ck3 ck3VarD0 = super.d0(te6Var);
        this.Q2.inputFormatChanged(aVar, ck3VarD0);
        return ck3VarD0;
    }

    @Override // defpackage.zz9
    public void e0(androidx.media3.common.a aVar, @l1b MediaFormat mediaFormat) throws p15 {
        int pcmEncoding;
        int i;
        androidx.media3.common.a aVar2 = this.X2;
        int[] vorbisToAndroidChannelLayoutMapping = null;
        if (aVar2 != null) {
            aVar = aVar2;
        } else if (E() != null) {
            r80.checkNotNull(mediaFormat);
            if (hfa.P.equals(aVar.o)) {
                pcmEncoding = aVar.I;
            } else if (mediaFormat.containsKey("pcm-encoding")) {
                pcmEncoding = mediaFormat.getInteger("pcm-encoding");
            } else {
                pcmEncoding = mediaFormat.containsKey(g3) ? x8h.getPcmEncoding(mediaFormat.getInteger(g3)) : 2;
            }
            androidx.media3.common.a aVarBuild = new androidx.media3.common.a.b().setSampleMimeType(hfa.P).setPcmEncoding(pcmEncoding).setEncoderDelay(aVar.J).setEncoderPadding(aVar.K).setMetadata(aVar.l).setCustomData(aVar.m).setId(aVar.a).setLabel(aVar.b).setLabels(aVar.c).setLanguage(aVar.d).setSelectionFlags(aVar.e).setRoleFlags(aVar.f).setChannelCount(mediaFormat.getInteger("channel-count")).setSampleRate(mediaFormat.getInteger("sample-rate")).build();
            if (this.U2 && aVarBuild.G == 6 && (i = aVar.G) < 6) {
                vorbisToAndroidChannelLayoutMapping = new int[i];
                for (int i2 = 0; i2 < aVar.G; i2++) {
                    vorbisToAndroidChannelLayoutMapping[i2] = i2;
                }
            } else if (this.V2) {
                vorbisToAndroidChannelLayoutMapping = unh.getVorbisToAndroidChannelLayoutMapping(aVarBuild.G);
            }
            aVar = aVarBuild;
        }
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                if (!W() || d().a == 0) {
                    this.R2.setOffloadMode(0);
                } else {
                    this.R2.setOffloadMode(d().a);
                }
            }
            this.R2.configure(aVar, 0, vorbisToAndroidChannelLayoutMapping);
        } catch (pf0.b e) {
            throw a(e, e.a, hhc.E1);
        }
    }

    @Override // defpackage.zz9
    public void f0(long j) {
        this.R2.setOutputStreamOffsetUs(j);
    }

    @Override // defpackage.zz9
    public void g0() {
        super.g0();
        this.R2.handleDiscontinuity();
    }

    @Override // androidx.media3.exoplayer.c, androidx.media3.exoplayer.q
    @l1b
    public nz9 getMediaClock() {
        return this;
    }

    @Override // androidx.media3.exoplayer.q
    public String getName() {
        return f3;
    }

    @Override // defpackage.nz9
    public khc getPlaybackParameters() {
        return this.R2.getPlaybackParameters();
    }

    @Override // defpackage.nz9
    public long getPositionUs() {
        if (getState() == 2) {
            updateCurrentPosition();
        }
        return this.Y2;
    }

    @Override // defpackage.zz9, androidx.media3.exoplayer.c, androidx.media3.exoplayer.p.b
    public void handleMessage(int i, @l1b Object obj) throws p15 {
        if (i == 2) {
            this.R2.setVolume(((Float) r80.checkNotNull(obj)).floatValue());
            return;
        }
        if (i == 3) {
            this.R2.setAudioAttributes((dc0) r80.checkNotNull((dc0) obj));
            return;
        }
        if (i == 6) {
            this.R2.setAuxEffectInfo((zk0) r80.checkNotNull((zk0) obj));
            return;
        }
        if (i == 12) {
            b.setAudioSinkPreferredDevice(this.R2, obj);
            return;
        }
        if (i == 16) {
            this.c3 = ((Integer) r80.checkNotNull(obj)).intValue();
            updateCodecImportance();
        } else if (i == 9) {
            this.R2.setSkipSilenceEnabled(((Boolean) r80.checkNotNull(obj)).booleanValue());
        } else if (i != 10) {
            super.handleMessage(i, obj);
        } else {
            setAudioSessionId(((Integer) r80.checkNotNull(obj)).intValue());
        }
    }

    @Override // defpackage.nz9
    public boolean hasSkippedSilenceSinceLastCall() {
        boolean z = this.b3;
        this.b3 = false;
        return z;
    }

    @Override // defpackage.zz9
    public boolean i0(long j, long j2, @l1b oz9 oz9Var, @l1b ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, androidx.media3.common.a aVar) throws p15 {
        r80.checkNotNull(byteBuffer);
        this.e3 = ij1.b;
        if (this.X2 != null && (i2 & 2) != 0) {
            ((oz9) r80.checkNotNull(oz9Var)).releaseOutputBuffer(i, false);
            return true;
        }
        if (z) {
            if (oz9Var != null) {
                oz9Var.releaseOutputBuffer(i, false);
            }
            this.p2.f += i3;
            this.R2.handleDiscontinuity();
            return true;
        }
        try {
            if (!this.R2.handleBuffer(byteBuffer, j3, i3)) {
                this.e3 = j3;
                return false;
            }
            if (oz9Var != null) {
                oz9Var.releaseOutputBuffer(i, false);
            }
            this.p2.e += i3;
            return true;
        } catch (pf0.c e) {
            throw b(e, this.W2, e.b, (!W() || d().a == 0) ? hhc.E1 : hhc.H1);
        } catch (pf0.h e2) {
            throw b(e2, aVar, e2.b, (!W() || d().a == 0) ? hhc.F1 : hhc.G1);
        }
    }

    @Override // defpackage.zz9, androidx.media3.exoplayer.q
    public boolean isEnded() {
        return super.isEnded() && this.R2.isEnded();
    }

    @Override // defpackage.zz9, androidx.media3.exoplayer.q
    public boolean isReady() {
        return this.R2.hasPendingData() || super.isReady();
    }

    @Override // defpackage.zz9
    public void k0() throws p15 {
        try {
            this.R2.playToEndOfStream();
            if (O() != ij1.b) {
                this.e3 = O();
            }
        } catch (pf0.h e) {
            throw b(e, e.c, e.b, W() ? hhc.G1 : hhc.F1);
        }
    }

    @Override // defpackage.zz9, androidx.media3.exoplayer.c
    public void n() {
        this.a3 = true;
        this.W2 = null;
        this.e3 = ij1.b;
        try {
            this.R2.flush();
            try {
                super.n();
            } finally {
                this.Q2.disabled(this.p2);
            }
        } catch (Throwable th) {
            try {
                super.n();
                throw th;
            } finally {
                this.Q2.disabled(this.p2);
            }
        }
    }

    @Override // defpackage.zz9, androidx.media3.exoplayer.c
    public void o(boolean z, boolean z2) throws p15 {
        super.o(z, z2);
        this.Q2.enabled(this.p2);
        if (d().b) {
            this.R2.enableTunnelingV21();
        } else {
            this.R2.disableTunneling();
        }
        this.R2.setPlayerId(i());
        this.R2.setClock(c());
    }

    @Override // defpackage.zz9, androidx.media3.exoplayer.c
    public void q(long j, boolean z) throws p15 {
        super.q(j, z);
        this.R2.flush();
        this.Y2 = j;
        this.e3 = ij1.b;
        this.b3 = false;
        this.Z2 = true;
    }

    @Override // androidx.media3.exoplayer.c
    public void r() {
        xb9 xb9Var;
        this.R2.release();
        if (Build.VERSION.SDK_INT < 35 || (xb9Var = this.S2) == null) {
            return;
        }
        xb9Var.release();
    }

    @Override // defpackage.nz9
    public void setPlaybackParameters(khc khcVar) {
        this.R2.setPlaybackParameters(khcVar);
    }

    @Override // defpackage.zz9, androidx.media3.exoplayer.c
    public void t() {
        this.b3 = false;
        this.e3 = ij1.b;
        try {
            super.t();
        } finally {
            if (this.a3) {
                this.a3 = false;
                this.R2.reset();
            }
        }
    }

    @Override // defpackage.zz9, androidx.media3.exoplayer.c
    public void u() {
        super.u();
        this.R2.play();
        this.d3 = true;
    }

    @Override // defpackage.zz9, androidx.media3.exoplayer.c
    public void v() {
        updateCurrentPosition();
        this.d3 = false;
        this.R2.pause();
        super.v();
    }

    @Override // defpackage.zz9
    public boolean v0(androidx.media3.common.a aVar) {
        if (d().a != 0) {
            int audioOffloadSupport = getAudioOffloadSupport(aVar);
            if ((audioOffloadSupport & 512) != 0) {
                if (d().a == 2 || (audioOffloadSupport & 1024) != 0) {
                    return true;
                }
                if (aVar.J == 0 && aVar.K == 0) {
                    return true;
                }
            }
        }
        return this.R2.supportsFormat(aVar);
    }

    @Override // defpackage.zz9
    public int w0(d0a d0aVar, androidx.media3.common.a aVar) throws n0a.c {
        int i;
        boolean z;
        if (!hfa.isAudio(aVar.o)) {
            return s.create(0);
        }
        boolean z2 = true;
        boolean z3 = aVar.P != 0;
        boolean zX0 = zz9.x0(aVar);
        int i2 = 8;
        if (!zX0 || (z3 && n0a.getDecryptOnlyDecoderInfo() == null)) {
            i = 0;
        } else {
            int audioOffloadSupport = getAudioOffloadSupport(aVar);
            if (this.R2.supportsFormat(aVar)) {
                return s.create(4, 8, 32, audioOffloadSupport);
            }
            i = audioOffloadSupport;
        }
        if ((!hfa.P.equals(aVar.o) || this.R2.supportsFormat(aVar)) && this.R2.supportsFormat(x8h.getPcmFormat(2, aVar.G, aVar.H))) {
            List<sz9> decoderInfos = getDecoderInfos(d0aVar, aVar, false, this.R2);
            if (decoderInfos.isEmpty()) {
                return s.create(1);
            }
            if (!zX0) {
                return s.create(2);
            }
            sz9 sz9Var = decoderInfos.get(0);
            boolean zIsFormatSupported = sz9Var.isFormatSupported(aVar);
            if (!zIsFormatSupported) {
                int i3 = 1;
                while (true) {
                    if (i3 >= decoderInfos.size()) {
                        z = true;
                        z2 = zIsFormatSupported;
                        break;
                    }
                    sz9 sz9Var2 = decoderInfos.get(i3);
                    if (sz9Var2.isFormatSupported(aVar)) {
                        z = false;
                        sz9Var = sz9Var2;
                        break;
                    }
                    i3++;
                }
            } else {
                z = true;
                z2 = zIsFormatSupported;
                break;
            }
            int i4 = z2 ? 4 : 3;
            if (z2 && sz9Var.isSeamlessAdaptationSupported(aVar)) {
                i2 = 16;
            }
            return s.create(i4, i2, 32, sz9Var.h ? 64 : 0, z ? 128 : 0, i);
        }
        return s.create(1);
    }

    public pz9(Context context, d0a d0aVar, @l1b Handler handler, @l1b gf0 gf0Var) {
        this(context, d0aVar, handler, gf0Var, new zn3.h(context).build());
    }

    @Deprecated
    public pz9(Context context, d0a d0aVar, @l1b Handler handler, @l1b gf0 gf0Var, oc0 oc0Var, ie0... ie0VarArr) {
        this(context, d0aVar, handler, gf0Var, new zn3.h().setAudioCapabilities((oc0) tia.firstNonNull(oc0Var, oc0.e)).setAudioProcessors(ie0VarArr).build());
    }

    public pz9(Context context, d0a d0aVar, @l1b Handler handler, @l1b gf0 gf0Var, pf0 pf0Var) {
        this(context, oz9.b.getDefault(context), d0aVar, false, handler, gf0Var, pf0Var);
    }

    public pz9(Context context, d0a d0aVar, boolean z, @l1b Handler handler, @l1b gf0 gf0Var, pf0 pf0Var) {
        this(context, oz9.b.getDefault(context), d0aVar, z, handler, gf0Var, pf0Var);
    }

    public pz9(Context context, oz9.b bVar, d0a d0aVar, boolean z, @l1b Handler handler, @l1b gf0 gf0Var, pf0 pf0Var) {
        this(context, bVar, d0aVar, z, handler, gf0Var, pf0Var, Build.VERSION.SDK_INT >= 35 ? new xb9() : null);
    }

    public pz9(Context context, oz9.b bVar, d0a d0aVar, boolean z, @l1b Handler handler, @l1b gf0 gf0Var, pf0 pf0Var, @l1b xb9 xb9Var) {
        super(1, bVar, d0aVar, z, 44100.0f);
        this.P2 = context.getApplicationContext();
        this.R2 = pf0Var;
        this.S2 = xb9Var;
        this.c3 = -1000;
        this.Q2 = new gf0.a(handler, gf0Var);
        this.e3 = ij1.b;
        pf0Var.setListener(new c());
    }
}
