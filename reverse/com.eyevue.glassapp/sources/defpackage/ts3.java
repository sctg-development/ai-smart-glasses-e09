package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.exoplayer.q;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class ts3 implements pjd {
    public static final long m = 5000;
    public static final int n = 0;
    public static final int o = 1;
    public static final int p = 2;
    public static final int q = 50;
    public static final String r = "DefaultRenderersFactory";
    public final Context a;
    public final zq3 b;
    public boolean e;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean l;
    public int c = 0;
    public long d = 5000;
    public d0a f = d0a.a;
    public long k = ij1.b;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    public ts3(Context context) {
        this.a = context;
        this.b = new zq3(context);
    }

    public void a(Context context, int i, d0a d0aVar, boolean z, pf0 pf0Var, Handler handler, gf0 gf0Var, ArrayList<q> arrayList) {
        pf0 pf0Var2;
        Handler handler2;
        Class cls;
        Class cls2;
        Class cls3;
        String str;
        Context context2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        arrayList.add(new pz9(context, k(), d0aVar, z, handler, gf0Var, pf0Var));
        if (i == 0) {
            return;
        }
        int size = arrayList.size();
        if (i == 2) {
            size--;
        }
        try {
            try {
                pf0Var2 = pf0Var;
                handler2 = handler;
                cls = Handler.class;
                cls2 = gf0.class;
                cls3 = pf0.class;
                context2 = context;
                try {
                    i2 = size + 1;
                    try {
                        arrayList.add(size, (q) Class.forName("androidx.media3.decoder.midi.MidiRenderer").getConstructor(Context.class, Handler.class, gf0.class, pf0.class).newInstance(context2, handler2, gf0Var, pf0Var2));
                        str = r;
                        try {
                            q49.i(str, "Loaded MidiRenderer.");
                        } catch (ClassNotFoundException unused) {
                            size = i2;
                            i2 = size;
                        }
                    } catch (ClassNotFoundException unused2) {
                        str = r;
                    }
                } catch (ClassNotFoundException unused3) {
                    str = r;
                }
            } catch (Exception e) {
                throw new IllegalStateException("Error instantiating MIDI extension", e);
            }
        } catch (ClassNotFoundException unused4) {
            pf0Var2 = pf0Var;
            handler2 = handler;
            cls = Handler.class;
            cls2 = gf0.class;
            cls3 = pf0.class;
            str = r;
            context2 = context;
        }
        try {
            try {
                i3 = i2 + 1;
                try {
                    arrayList.add(i2, (q) Class.forName("androidx.media3.decoder.opus.LibopusAudioRenderer").getConstructor(cls, cls2, cls3).newInstance(handler2, gf0Var, pf0Var2));
                    q49.i(str, "Loaded LibopusAudioRenderer.");
                } catch (ClassNotFoundException unused5) {
                    i2 = i3;
                    i3 = i2;
                }
            } catch (ClassNotFoundException unused6) {
            }
            try {
                try {
                    i4 = i3 + 1;
                    try {
                        arrayList.add(i3, (q) Class.forName("androidx.media3.decoder.flac.LibflacAudioRenderer").getConstructor(cls, cls2, cls3).newInstance(handler2, gf0Var, pf0Var2));
                        q49.i(str, "Loaded LibflacAudioRenderer.");
                    } catch (ClassNotFoundException unused7) {
                        i3 = i4;
                        i4 = i3;
                    }
                } catch (ClassNotFoundException unused8) {
                }
                try {
                    try {
                        i5 = i4 + 1;
                        try {
                            arrayList.add(i4, (q) Class.forName("androidx.media3.decoder.ffmpeg.FfmpegAudioRenderer").getConstructor(cls, cls2, cls3).newInstance(handler2, gf0Var, pf0Var2));
                            q49.i(str, "Loaded FfmpegAudioRenderer.");
                        } catch (ClassNotFoundException unused9) {
                            i4 = i5;
                            i5 = i4;
                        }
                    } catch (ClassNotFoundException unused10) {
                    }
                    try {
                        try {
                            i6 = i5 + 1;
                            try {
                                arrayList.add(i5, (q) Class.forName("androidx.media3.decoder.iamf.LibiamfAudioRenderer").getConstructor(Context.class, cls, cls2, cls3).newInstance(context2, handler2, gf0Var, pf0Var2));
                                q49.i(str, "Loaded LibiamfAudioRenderer.");
                            } catch (ClassNotFoundException unused11) {
                                i5 = i6;
                                i6 = i5;
                            }
                        } catch (ClassNotFoundException unused12) {
                        }
                        try {
                            arrayList.add(i6, (q) Class.forName("androidx.media3.decoder.mpegh.MpeghAudioRenderer").getConstructor(cls, cls2, cls3).newInstance(handler2, gf0Var, pf0Var2));
                            q49.i(str, "Loaded MpeghAudioRenderer.");
                        } catch (ClassNotFoundException unused13) {
                        } catch (Exception e2) {
                            throw new IllegalStateException("Error instantiating MPEG-H extension", e2);
                        }
                    } catch (Exception e3) {
                        throw new IllegalStateException("Error instantiating IAMF extension", e3);
                    }
                } catch (Exception e4) {
                    throw new IllegalStateException("Error instantiating FFmpeg extension", e4);
                }
            } catch (Exception e5) {
                throw new IllegalStateException("Error instantiating FLAC extension", e5);
            }
        } catch (Exception e6) {
            throw new IllegalStateException("Error instantiating Opus extension", e6);
        }
    }

    @l1b
    public pf0 b(Context context, boolean z, boolean z2) {
        return new zn3.h(context).setEnableFloatOutput(z).setEnableAudioTrackPlaybackParams(z2).build();
    }

    public void c(Context context, int i, ArrayList<q> arrayList) {
        arrayList.add(new pn1());
    }

    @Override // defpackage.pjd
    public q[] createRenderers(Handler handler, gfh gfhVar, gf0 gf0Var, v5g v5gVar, xda xdaVar) {
        ArrayList<q> arrayList = new ArrayList<>();
        j(this.a, this.c, this.f, this.e, handler, gfhVar, this.d, arrayList);
        pf0 pf0VarB = b(this.a, this.g, this.h);
        if (pf0VarB != null) {
            a(this.a, this.c, this.f, this.e, pf0VarB, handler, gf0Var, arrayList);
        }
        i(this.a, v5gVar, handler.getLooper(), this.c, arrayList);
        f(this.a, xdaVar, handler.getLooper(), this.c, arrayList);
        c(this.a, this.c, arrayList);
        d(this.a, arrayList);
        g(this.a, handler, this.c, arrayList);
        return (q[]) arrayList.toArray(new q[0]);
    }

    @Override // defpackage.pjd
    @l1b
    public q createSecondaryRenderer(q qVar, Handler handler, gfh gfhVar, gf0 gf0Var, v5g v5gVar, xda xdaVar) {
        if (qVar.getTrackType() == 2) {
            return h(qVar, this.a, this.c, this.f, this.e, handler, gfhVar, this.d);
        }
        return null;
    }

    public void d(Context context, ArrayList<q> arrayList) {
        e(arrayList);
    }

    @Deprecated
    public void e(ArrayList<q> arrayList) {
        arrayList.add(new wi7(l(this.a), null));
    }

    @vn1
    @smd(34)
    public ts3 experimentalSetEnableMediaCodecBufferDecodeOnlyFlag(boolean z) {
        this.l = z;
        return this;
    }

    @vn1
    public final ts3 experimentalSetEnableMediaCodecVideoRendererPrewarming(boolean z) {
        this.i = z;
        return this;
    }

    @vn1
    public final ts3 experimentalSetLateThresholdToDropDecoderInputUs(long j) {
        this.k = j;
        return this;
    }

    @vn1
    public final ts3 experimentalSetMediaCodecAsyncCryptoFlagEnabled(boolean z) {
        this.b.experimentalSetAsyncCryptoFlagEnabled(z);
        return this;
    }

    @vn1
    public final ts3 experimentalSetParseAv1SampleDependencies(boolean z) {
        this.j = z;
        return this;
    }

    public void f(Context context, xda xdaVar, Looper looper, int i, ArrayList<q> arrayList) {
        arrayList.add(new yda(xdaVar, looper));
        arrayList.add(new yda(xdaVar, looper));
    }

    @vn1
    public final ts3 forceDisableMediaCodecAsynchronousQueueing() {
        this.b.forceDisableAsynchronous();
        return this;
    }

    @vn1
    public final ts3 forceEnableMediaCodecAsynchronousQueueing() {
        this.b.forceEnableAsynchronous();
        return this;
    }

    public void g(Context context, Handler handler, int i, ArrayList<q> arrayList) {
    }

    @l1b
    public q h(q qVar, Context context, int i, d0a d0aVar, boolean z, Handler handler, gfh gfhVar, long j) {
        if (!this.i || qVar.getClass() != p0a.class) {
            return null;
        }
        p0a.d dVarExperimentalSetLateThresholdToDropDecoderInputUs = new p0a.d(context).setCodecAdapterFactory(k()).setMediaCodecSelector(d0aVar).setAllowedJoiningTimeMs(j).setEnableDecoderFallback(z).setEventHandler(handler).setEventListener(gfhVar).setMaxDroppedFramesToNotify(50).experimentalSetParseAv1SampleDependencies(this.j).experimentalSetLateThresholdToDropDecoderInputUs(this.k);
        if (Build.VERSION.SDK_INT >= 34) {
            dVarExperimentalSetLateThresholdToDropDecoderInputUs = dVarExperimentalSetLateThresholdToDropDecoderInputUs.experimentalSetEnableMediaCodecBufferDecodeOnlyFlag(this.l);
        }
        return dVarExperimentalSetLateThresholdToDropDecoderInputUs.build();
    }

    public void i(Context context, v5g v5gVar, Looper looper, int i, ArrayList<q> arrayList) {
        arrayList.add(new k6g(v5gVar, looper));
    }

    public void j(Context context, int i, d0a d0aVar, boolean z, Handler handler, gfh gfhVar, long j, ArrayList<q> arrayList) {
        int i2;
        int i3;
        p0a.d dVarExperimentalSetLateThresholdToDropDecoderInputUs = new p0a.d(context).setCodecAdapterFactory(k()).setMediaCodecSelector(d0aVar).setAllowedJoiningTimeMs(j).setEnableDecoderFallback(z).setEventHandler(handler).setEventListener(gfhVar).setMaxDroppedFramesToNotify(50).experimentalSetParseAv1SampleDependencies(this.j).experimentalSetLateThresholdToDropDecoderInputUs(this.k);
        if (Build.VERSION.SDK_INT >= 34) {
            dVarExperimentalSetLateThresholdToDropDecoderInputUs = dVarExperimentalSetLateThresholdToDropDecoderInputUs.experimentalSetEnableMediaCodecBufferDecodeOnlyFlag(this.l);
        }
        arrayList.add(dVarExperimentalSetLateThresholdToDropDecoderInputUs.build());
        if (i == 0) {
            return;
        }
        int size = arrayList.size();
        if (i == 2) {
            size--;
        }
        try {
            try {
                i2 = size + 1;
                try {
                    arrayList.add(size, (q) Class.forName("androidx.media3.decoder.vp9.LibvpxVideoRenderer").getConstructor(Long.TYPE, Handler.class, gfh.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, gfhVar, 50));
                    q49.i(r, "Loaded LibvpxVideoRenderer.");
                } catch (ClassNotFoundException unused) {
                    size = i2;
                    i2 = size;
                }
            } catch (ClassNotFoundException unused2) {
            }
            try {
                try {
                    i3 = i2 + 1;
                    try {
                        arrayList.add(i2, (q) Class.forName("androidx.media3.decoder.av1.Libgav1VideoRenderer").getConstructor(Long.TYPE, Handler.class, gfh.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, gfhVar, 50));
                        q49.i(r, "Loaded Libgav1VideoRenderer.");
                    } catch (ClassNotFoundException unused3) {
                        i2 = i3;
                        i3 = i2;
                    }
                } catch (Exception e) {
                    throw new IllegalStateException("Error instantiating AV1 extension", e);
                }
            } catch (ClassNotFoundException unused4) {
            }
            try {
                arrayList.add(i3, (q) Class.forName("androidx.media3.decoder.ffmpeg.ExperimentalFfmpegVideoRenderer").getConstructor(Long.TYPE, Handler.class, gfh.class, Integer.TYPE).newInstance(Long.valueOf(j), handler, gfhVar, 50));
                q49.i(r, "Loaded FfmpegVideoRenderer.");
            } catch (ClassNotFoundException unused5) {
            } catch (Exception e2) {
                throw new IllegalStateException("Error instantiating FFmpeg extension", e2);
            }
        } catch (Exception e3) {
            throw new IllegalStateException("Error instantiating VP9 extension", e3);
        }
    }

    public oz9.b k() {
        return this.b;
    }

    @de6
    public yf7.a l(Context context) {
        return new p11.c(context);
    }

    @vn1
    public final ts3 setAllowedVideoJoiningTimeMs(long j) {
        this.d = j;
        return this;
    }

    @vn1
    public final ts3 setEnableAudioFloatOutput(boolean z) {
        this.g = z;
        return this;
    }

    @vn1
    public final ts3 setEnableAudioTrackPlaybackParams(boolean z) {
        this.h = z;
        return this;
    }

    @vn1
    public final ts3 setEnableDecoderFallback(boolean z) {
        this.e = z;
        return this;
    }

    @vn1
    public final ts3 setExtensionRendererMode(int i) {
        this.c = i;
        return this;
    }

    @vn1
    public final ts3 setMediaCodecSelector(d0a d0aVar) {
        this.f = d0aVar;
        return this;
    }
}
