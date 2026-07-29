package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import android.view.Display;
import android.view.Surface;
import androidx.media3.exoplayer.q;
import androidx.media3.exoplayer.s;
import androidx.media3.exoplayer.video.PlaceholderSurface;
import com.arthenica.ffmpegkit.StreamInformation;
import com.google.android.gms.common.Scopes;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.PriorityQueue;
import org.tensorflow.lite.schema.BuiltinOperator;
import org.tensorflow.lite.schema.BuiltinOptions;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class p0a extends zz9 implements qeh.c {
    public static final String I3 = "MediaCodecVideoRenderer";
    public static final String J3 = "crop-left";
    public static final String K3 = "crop-right";
    public static final String L3 = "crop-bottom";
    public static final String M3 = "crop-top";
    public static final int[] N3 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    public static final float O3 = 1.5f;
    public static final long P3 = Long.MAX_VALUE;
    public static final int Q3 = 2097152;
    public static final long R3 = -30000;
    public static final long S3 = -500000;
    public static final long T3 = 100000;
    public static final int U3 = 0;
    public static boolean V3;
    public static boolean W3;
    public boolean A3;
    public int B3;

    @l1b
    public f C3;

    @l1b
    public neh D3;
    public long E3;
    public long F3;
    public boolean G3;
    public int H3;
    public final Context P2;
    public final boolean Q2;
    public final gfh.a R2;
    public final int S2;
    public final boolean T2;
    public final qeh U2;
    public final qeh.b V2;

    @l1b
    public final al0 W2;
    public final long X2;

    @l1b
    public final reh Y2;
    public final PriorityQueue<Long> Z2;
    public final boolean a3;
    public e b3;
    public boolean c3;
    public boolean d3;
    public hfh e3;
    public boolean f3;
    public int g3;
    public List<cp4> h3;

    @l1b
    public Surface i3;

    @l1b
    public PlaceholderSurface j3;
    public w3f k3;
    public boolean l3;
    public int m3;
    public int n3;
    public long o3;
    public int p3;
    public int q3;
    public int r3;

    @l1b
    public o9e s3;
    public boolean t3;
    public long u3;
    public int v3;
    public long w3;
    public ifh x3;

    @l1b
    public ifh y3;
    public int z3;

    public class a implements hfh.c {
        public a() {
        }

        @Override // hfh.c
        public void onError(hfh.e eVar) {
            p0a p0aVar = p0a.this;
            p0aVar.o0(p0aVar.a(eVar, eVar.a, hhc.S1));
        }

        @Override // hfh.c
        public void onFirstFrameRendered() {
            if (p0a.this.i3 != null) {
                p0a.this.notifyRenderedFirstFrame();
            }
        }

        @Override // hfh.c
        public void onFrameAvailableForRendering() {
            q.c cVarT = p0a.this.T();
            if (cVarT != null) {
                cVarT.onWakeup();
            }
        }

        @Override // hfh.c
        public void onFrameDropped() {
            if (p0a.this.i3 != null) {
                p0a.this.g1(0, 1);
            }
        }

        @Override // hfh.c
        public void onVideoSizeChanged(ifh ifhVar) {
        }
    }

    public class b implements hfh.d {
        public final /* synthetic */ oz9 a;
        public final /* synthetic */ int b;
        public final /* synthetic */ long c;

        public b(oz9 oz9Var, int i, long j) {
            this.a = oz9Var;
            this.b = i;
            this.c = j;
        }

        @Override // hfh.d
        public void render(long j) {
            p0a.this.renderOutputBuffer(this.a, this.b, this.c, j);
        }

        @Override // hfh.d
        public void skip() {
            p0a.this.f1(this.a, this.b, this.c);
        }
    }

    @smd(26)
    public static final class c {
        private c() {
        }

        public static boolean doesDisplaySupportDolbyVision(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display == null || !display.isHdr()) {
                return false;
            }
            for (int i : display.getHdrCapabilities().getSupportedHdrTypes()) {
                if (i == 1) {
                    return true;
                }
            }
            return false;
        }
    }

    public static final class d {
        public final Context a;
        public boolean b;
        public oz9.b d;
        public long e;
        public boolean f;

        @l1b
        public Handler g;

        @l1b
        public gfh h;
        public int i;

        @l1b
        public hfh k;
        public boolean l;
        public boolean n;
        public d0a c = d0a.a;
        public float j = 30.0f;
        public long m = ij1.b;

        public d(Context context) {
            this.a = context;
            this.d = oz9.b.getDefault(context);
        }

        public p0a build() {
            r80.checkState(!this.b);
            Handler handler = this.g;
            r80.checkState((handler == null && this.h == null) || !(handler == null || this.h == null));
            this.b = true;
            return new p0a(this);
        }

        @vn1
        @smd(34)
        public d experimentalSetEnableMediaCodecBufferDecodeOnlyFlag(boolean z) {
            this.n = z;
            return this;
        }

        @vn1
        public d experimentalSetLateThresholdToDropDecoderInputUs(long j) {
            this.m = j;
            return this;
        }

        @vn1
        public d experimentalSetParseAv1SampleDependencies(boolean z) {
            this.l = z;
            return this;
        }

        @vn1
        public d setAllowedJoiningTimeMs(long j) {
            this.e = j;
            return this;
        }

        @vn1
        public d setAssumedMinimumCodecOperatingRate(float f) {
            this.j = f;
            return this;
        }

        @vn1
        public d setCodecAdapterFactory(oz9.b bVar) {
            this.d = bVar;
            return this;
        }

        @vn1
        public d setEnableDecoderFallback(boolean z) {
            this.f = z;
            return this;
        }

        @vn1
        public d setEventHandler(@l1b Handler handler) {
            this.g = handler;
            return this;
        }

        @vn1
        public d setEventListener(@l1b gfh gfhVar) {
            this.h = gfhVar;
            return this;
        }

        @vn1
        public d setMaxDroppedFramesToNotify(int i) {
            this.i = i;
            return this;
        }

        @vn1
        public d setMediaCodecSelector(d0a d0aVar) {
            this.c = d0aVar;
            return this;
        }

        @vn1
        public d setVideoSink(@l1b hfh hfhVar) {
            this.k = hfhVar;
            return this;
        }
    }

    public static final class e {
        public final int a;
        public final int b;
        public final int c;

        public e(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    @smd(23)
    public final class f implements oz9.d, Handler.Callback {
        public static final int c = 0;
        public final Handler a;

        public f(oz9 oz9Var) {
            Handler handlerCreateHandlerForCurrentLooper = x8h.createHandlerForCurrentLooper(this);
            this.a = handlerCreateHandlerForCurrentLooper;
            oz9Var.setOnFrameRenderedListener(this, handlerCreateHandlerForCurrentLooper);
        }

        private void handleFrameRendered(long j) {
            p0a p0aVar = p0a.this;
            if (this != p0aVar.C3 || p0aVar.E() == null) {
                return;
            }
            if (j == Long.MAX_VALUE) {
                p0a.this.onProcessedTunneledEndOfStream();
                return;
            }
            try {
                p0a.this.V0(j);
            } catch (p15 e) {
                p0a.this.o0(e);
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            handleFrameRendered(x8h.toLong(message.arg1, message.arg2));
            return true;
        }

        @Override // oz9.d
        public void onFrameRendered(oz9 oz9Var, long j, long j2) {
            if (Build.VERSION.SDK_INT >= 30) {
                handleFrameRendered(j);
            } else {
                this.a.sendMessageAtFrontOfQueue(Message.obtain(this.a, 0, (int) (j >> 32), (int) j));
            }
        }
    }

    @Deprecated
    public p0a(Context context, d0a d0aVar) {
        this(new d(context).setMediaCodecSelector(d0aVar));
    }

    public static int R0(sz9 sz9Var, androidx.media3.common.a aVar) {
        if (aVar.p == -1) {
            return getCodecMaxInputSize(sz9Var, aVar);
        }
        int size = aVar.r.size();
        int length = 0;
        for (int i = 0; i < size; i++) {
            length += aVar.r.get(i).length;
        }
        return aVar.p + length;
    }

    @wmd({"videoSink"})
    private void configureVideoSink() {
        this.e3.setListener(new a(), sia.directExecutor());
        neh nehVar = this.D3;
        if (nehVar != null) {
            this.e3.setVideoFrameMetadataListener(nehVar);
        }
        if (this.i3 != null && !this.k3.equals(w3f.c)) {
            this.e3.setOutputSurfaceInfo(this.i3, this.k3);
        }
        this.e3.setChangeFrameRateStrategy(this.n3);
        this.e3.setPlaybackSpeed(S());
        List<cp4> list = this.h3;
        if (list != null) {
            this.e3.setVideoEffects(list);
        }
    }

    private static boolean deviceNeedsNoPostProcessWorkaround() {
        return "NVIDIA".equals(Build.MANUFACTURER);
    }

    private static boolean evaluateDeviceNeedsSetOutputSurfaceWorkaround() {
        byte b2 = 26;
        int i = Build.VERSION.SDK_INT;
        if (i <= 28) {
            String str = Build.DEVICE;
            str.hashCode();
            switch (str) {
                case "dangal":
                case "dangalFHD":
                case "dangalUHD":
                case "oneday":
                case "aquaman":
                case "magnolia":
                case "once":
                case "machuca":
                    return true;
            }
        }
        if (i <= 27 && "HWEML".equals(Build.DEVICE)) {
            return true;
        }
        String str2 = Build.MODEL;
        str2.hashCode();
        switch (str2) {
            case "AFTJMST12":
            case "AFTKMST12":
            case "AFTA":
            case "AFTN":
            case "AFTR":
            case "AFTEU011":
            case "AFTEU014":
            case "AFTSO001":
            case "AFTEUFF014":
                return true;
            default:
                if (i <= 26) {
                    String str3 = Build.DEVICE;
                    str3.hashCode();
                    switch (str3.hashCode()) {
                        case -2144781245:
                            b2 = !str3.equals("GIONEE_SWW1609") ? (byte) -1 : (byte) 0;
                            break;
                        case -2144781185:
                            b2 = !str3.equals("GIONEE_SWW1627") ? (byte) -1 : (byte) 1;
                            break;
                        case -2144781160:
                            b2 = !str3.equals("GIONEE_SWW1631") ? (byte) -1 : (byte) 2;
                            break;
                        case -2097309513:
                            b2 = !str3.equals("K50a40") ? (byte) -1 : (byte) 3;
                            break;
                        case -2022874474:
                            b2 = !str3.equals("CP8676_I02") ? (byte) -1 : (byte) 4;
                            break;
                        case -1978993182:
                            b2 = !str3.equals("NX541J") ? (byte) -1 : (byte) 5;
                            break;
                        case -1978990237:
                            b2 = !str3.equals("NX573J") ? (byte) -1 : (byte) 6;
                            break;
                        case -1936688988:
                            b2 = !str3.equals("PGN528") ? (byte) -1 : (byte) 7;
                            break;
                        case -1936688066:
                            b2 = !str3.equals("PGN610") ? (byte) -1 : (byte) 8;
                            break;
                        case -1936688065:
                            b2 = !str3.equals("PGN611") ? (byte) -1 : (byte) 9;
                            break;
                        case -1931988508:
                            b2 = !str3.equals("AquaPowerM") ? (byte) -1 : (byte) 10;
                            break;
                        case -1885099851:
                            b2 = !str3.equals("RAIJIN") ? (byte) -1 : (byte) 11;
                            break;
                        case -1696512866:
                            b2 = !str3.equals("XT1663") ? (byte) -1 : (byte) 12;
                            break;
                        case -1680025915:
                            b2 = !str3.equals("ComioS1") ? (byte) -1 : (byte) 13;
                            break;
                        case -1615810839:
                            b2 = !str3.equals("Phantom6") ? (byte) -1 : (byte) 14;
                            break;
                        case -1600724499:
                            b2 = !str3.equals("pacificrim") ? (byte) -1 : (byte) 15;
                            break;
                        case -1554255044:
                            b2 = !str3.equals("vernee_M5") ? (byte) -1 : (byte) 16;
                            break;
                        case -1481772737:
                            b2 = !str3.equals("panell_dl") ? (byte) -1 : (byte) 17;
                            break;
                        case -1481772730:
                            b2 = !str3.equals("panell_ds") ? (byte) -1 : (byte) 18;
                            break;
                        case -1481772729:
                            b2 = !str3.equals("panell_dt") ? (byte) -1 : (byte) 19;
                            break;
                        case -1320080169:
                            b2 = !str3.equals("GiONEE_GBL7319") ? (byte) -1 : (byte) 20;
                            break;
                        case -1217592143:
                            b2 = !str3.equals("BRAVIA_ATV2") ? (byte) -1 : (byte) 21;
                            break;
                        case -1180384755:
                            b2 = !str3.equals("iris60") ? (byte) -1 : (byte) 22;
                            break;
                        case -1139198265:
                            b2 = !str3.equals("Slate_Pro") ? (byte) -1 : (byte) 23;
                            break;
                        case -1052835013:
                            b2 = !str3.equals("namath") ? (byte) -1 : (byte) 24;
                            break;
                        case -993250464:
                            b2 = !str3.equals("A10-70F") ? (byte) -1 : (byte) 25;
                            break;
                        case -993250458:
                            if (!str3.equals("A10-70L")) {
                                b2 = -1;
                            }
                            break;
                        case -965403638:
                            b2 = !str3.equals("s905x018") ? (byte) -1 : (byte) 27;
                            break;
                        case -958336948:
                            b2 = !str3.equals("ELUGA_Ray_X") ? (byte) -1 : (byte) 28;
                            break;
                        case -879245230:
                            b2 = !str3.equals("tcl_eu") ? (byte) -1 : (byte) 29;
                            break;
                        case -842500323:
                            b2 = !str3.equals("nicklaus_f") ? (byte) -1 : (byte) 30;
                            break;
                        case -821392978:
                            b2 = !str3.equals("A7000-a") ? (byte) -1 : (byte) 31;
                            break;
                        case -797483286:
                            b2 = !str3.equals("SVP-DTV15") ? (byte) -1 : (byte) 32;
                            break;
                        case -794946968:
                            b2 = !str3.equals("watson") ? (byte) -1 : (byte) 33;
                            break;
                        case -788334647:
                            b2 = !str3.equals("whyred") ? (byte) -1 : BuiltinOptions.TopKV2Options;
                            break;
                        case -782144577:
                            b2 = !str3.equals("OnePlus5T") ? (byte) -1 : BuiltinOptions.SplitOptions;
                            break;
                        case -575125681:
                            b2 = !str3.equals("GiONEE_CBL7513") ? (byte) -1 : (byte) 36;
                            break;
                        case -521118391:
                            b2 = !str3.equals("GIONEE_GBL7360") ? (byte) -1 : (byte) 37;
                            break;
                        case -430914369:
                            b2 = !str3.equals("Pixi4-7_3G") ? (byte) -1 : (byte) 38;
                            break;
                        case -290434366:
                            b2 = !str3.equals("taido_row") ? (byte) -1 : (byte) 39;
                            break;
                        case -282781963:
                            b2 = !str3.equals("BLACK-1X") ? (byte) -1 : (byte) 40;
                            break;
                        case -277133239:
                            b2 = !str3.equals("Z12_PRO") ? (byte) -1 : (byte) 41;
                            break;
                        case -173639913:
                            b2 = !str3.equals("ELUGA_A3_Pro") ? (byte) -1 : (byte) 42;
                            break;
                        case -56598463:
                            b2 = !str3.equals("woods_fn") ? (byte) -1 : (byte) 43;
                            break;
                        case 2126:
                            b2 = !str3.equals("C1") ? (byte) -1 : (byte) 44;
                            break;
                        case 2564:
                            b2 = !str3.equals("Q5") ? (byte) -1 : (byte) 45;
                            break;
                        case 2715:
                            b2 = !str3.equals("V1") ? (byte) -1 : (byte) 46;
                            break;
                        case 2719:
                            b2 = !str3.equals("V5") ? (byte) -1 : (byte) 47;
                            break;
                        case 3091:
                            b2 = !str3.equals("b5") ? (byte) -1 : (byte) 48;
                            break;
                        case 3483:
                            b2 = !str3.equals("mh") ? (byte) -1 : (byte) 49;
                            break;
                        case 73405:
                            b2 = !str3.equals("JGZ") ? (byte) -1 : (byte) 50;
                            break;
                        case 75537:
                            b2 = !str3.equals("M04") ? (byte) -1 : (byte) 51;
                            break;
                        case 75739:
                            b2 = !str3.equals("M5c") ? (byte) -1 : (byte) 52;
                            break;
                        case 76779:
                            b2 = !str3.equals("MX6") ? (byte) -1 : (byte) 53;
                            break;
                        case 78669:
                            b2 = !str3.equals("P85") ? (byte) -1 : (byte) 54;
                            break;
                        case 79305:
                            b2 = !str3.equals("PLE") ? (byte) -1 : (byte) 55;
                            break;
                        case 80618:
                            b2 = !str3.equals("QX1") ? (byte) -1 : (byte) 56;
                            break;
                        case 88274:
                            b2 = !str3.equals("Z80") ? (byte) -1 : BuiltinOptions.ArgMinOptions;
                            break;
                        case 98846:
                            b2 = !str3.equals("cv1") ? (byte) -1 : BuiltinOptions.FakeQuantOptions;
                            break;
                        case 98848:
                            b2 = !str3.equals("cv3") ? (byte) -1 : BuiltinOptions.PackOptions;
                            break;
                        case 99329:
                            b2 = !str3.equals("deb") ? (byte) -1 : BuiltinOptions.LogicalOrOptions;
                            break;
                        case 101481:
                            b2 = !str3.equals("flo") ? (byte) -1 : (byte) 61;
                            break;
                        case 1513190:
                            b2 = !str3.equals("1601") ? (byte) -1 : BuiltinOptions.LogicalAndOptions;
                            break;
                        case 1514184:
                            b2 = !str3.equals("1713") ? (byte) -1 : (byte) 63;
                            break;
                        case 1514185:
                            b2 = !str3.equals("1714") ? (byte) -1 : (byte) 64;
                            break;
                        case 2133089:
                            b2 = !str3.equals("F01H") ? (byte) -1 : BuiltinOptions.FloorDivOptions;
                            break;
                        case 2133091:
                            b2 = !str3.equals("F01J") ? (byte) -1 : BuiltinOptions.SquareOptions;
                            break;
                        case 2133120:
                            b2 = !str3.equals("F02H") ? (byte) -1 : BuiltinOptions.ZerosLikeOptions;
                            break;
                        case 2133151:
                            b2 = !str3.equals("F03H") ? (byte) -1 : BuiltinOptions.FillOptions;
                            break;
                        case 2133182:
                            b2 = !str3.equals("F04H") ? (byte) -1 : BuiltinOptions.BidirectionalSequenceLSTMOptions;
                            break;
                        case 2133184:
                            b2 = !str3.equals("F04J") ? (byte) -1 : BuiltinOptions.BidirectionalSequenceRNNOptions;
                            break;
                        case 2436959:
                            b2 = !str3.equals("P681") ? (byte) -1 : BuiltinOptions.UnidirectionalSequenceLSTMOptions;
                            break;
                        case 2463773:
                            b2 = !str3.equals("Q350") ? (byte) -1 : BuiltinOptions.FloorModOptions;
                            break;
                        case 2464648:
                            b2 = !str3.equals("Q427") ? (byte) -1 : BuiltinOptions.RangeOptions;
                            break;
                        case 2689555:
                            b2 = !str3.equals("XE2X") ? (byte) -1 : BuiltinOptions.ResizeNearestNeighborOptions;
                            break;
                        case 3154429:
                            b2 = !str3.equals("fugu") ? (byte) -1 : (byte) 75;
                            break;
                        case 3284551:
                            b2 = !str3.equals("kate") ? (byte) -1 : (byte) 76;
                            break;
                        case 3351335:
                            b2 = !str3.equals("mido") ? (byte) -1 : (byte) 77;
                            break;
                        case 3386211:
                            b2 = !str3.equals("p212") ? (byte) -1 : BuiltinOptions.AbsOptions;
                            break;
                        case 41325051:
                            b2 = !str3.equals("MEIZU_M5") ? (byte) -1 : BuiltinOptions.SplitVOptions;
                            break;
                        case 51349633:
                            b2 = !str3.equals("601LV") ? (byte) -1 : BuiltinOptions.UniqueOptions;
                            break;
                        case 51350594:
                            b2 = !str3.equals("602LV") ? (byte) -1 : BuiltinOptions.ReverseV2Options;
                            break;
                        case 55178625:
                            b2 = !str3.equals("Aura_Note_2") ? (byte) -1 : BuiltinOptions.AddNOptions;
                            break;
                        case 61542055:
                            b2 = !str3.equals("A1601") ? (byte) -1 : (byte) 83;
                            break;
                        case 65355429:
                            b2 = !str3.equals("E5643") ? (byte) -1 : BuiltinOptions.CosOptions;
                            break;
                        case 66214468:
                            b2 = !str3.equals("F3111") ? (byte) -1 : BuiltinOptions.WhereOptions;
                            break;
                        case 66214470:
                            b2 = !str3.equals("F3113") ? (byte) -1 : BuiltinOptions.RankOptions;
                            break;
                        case 66214473:
                            b2 = !str3.equals("F3116") ? (byte) -1 : BuiltinOptions.ReverseSequenceOptions;
                            break;
                        case 66215429:
                            b2 = !str3.equals("F3211") ? (byte) -1 : (byte) 88;
                            break;
                        case 66215431:
                            b2 = !str3.equals("F3213") ? (byte) -1 : BuiltinOptions.QuantizeOptions;
                            break;
                        case 66215433:
                            b2 = !str3.equals("F3215") ? (byte) -1 : BuiltinOptions.MatrixSetDiagOptions;
                            break;
                        case 66216390:
                            b2 = !str3.equals("F3311") ? (byte) -1 : BuiltinOptions.HardSwishOptions;
                            break;
                        case 76402249:
                            b2 = !str3.equals("PRO7S") ? (byte) -1 : BuiltinOptions.IfOptions;
                            break;
                        case 76404105:
                            b2 = !str3.equals("Q4260") ? (byte) -1 : BuiltinOptions.WhileOptions;
                            break;
                        case 76404911:
                            b2 = !str3.equals("Q4310") ? (byte) -1 : BuiltinOptions.DepthToSpaceOptions;
                            break;
                        case 80963634:
                            b2 = !str3.equals("V23GB") ? (byte) -1 : BuiltinOptions.NonMaxSuppressionV4Options;
                            break;
                        case 82882791:
                            b2 = !str3.equals("X3_HK") ? (byte) -1 : BuiltinOptions.NonMaxSuppressionV5Options;
                            break;
                        case 98715550:
                            b2 = !str3.equals("i9031") ? (byte) -1 : BuiltinOptions.ScatterNdOptions;
                            break;
                        case 101370885:
                            b2 = !str3.equals("l5460") ? (byte) -1 : BuiltinOptions.SelectV2Options;
                            break;
                        case 102844228:
                            b2 = !str3.equals("le_x6") ? (byte) -1 : BuiltinOptions.DensifyOptions;
                            break;
                        case 165221241:
                            b2 = !str3.equals("A2016a40") ? (byte) -1 : (byte) 100;
                            break;
                        case 182191441:
                            b2 = !str3.equals("CPY83_I00") ? (byte) -1 : BuiltinOptions.BatchMatMulOptions;
                            break;
                        case 245388979:
                            b2 = !str3.equals("marino_f") ? (byte) -1 : BuiltinOptions.CumsumOptions;
                            break;
                        case 287431619:
                            b2 = !str3.equals("griffin") ? (byte) -1 : (byte) 103;
                            break;
                        case 307593612:
                            b2 = !str3.equals("A7010a48") ? (byte) -1 : BuiltinOptions.BroadcastToOptions;
                            break;
                        case 308517133:
                            b2 = !str3.equals("A7020a48") ? (byte) -1 : BuiltinOptions.Rfft2dOptions;
                            break;
                        case 316215098:
                            b2 = !str3.equals("TB3-730F") ? (byte) -1 : BuiltinOptions.Conv3DOptions;
                            break;
                        case 316215116:
                            b2 = !str3.equals("TB3-730X") ? (byte) -1 : BuiltinOptions.HashtableOptions;
                            break;
                        case 316246811:
                            b2 = !str3.equals("TB3-850F") ? (byte) -1 : BuiltinOptions.HashtableFindOptions;
                            break;
                        case 316246818:
                            b2 = !str3.equals("TB3-850M") ? (byte) -1 : BuiltinOptions.HashtableImportOptions;
                            break;
                        case 407160593:
                            b2 = !str3.equals("Pixi5-10_4G") ? (byte) -1 : BuiltinOptions.HashtableSizeOptions;
                            break;
                        case 507412548:
                            b2 = !str3.equals("QM16XE_U") ? (byte) -1 : BuiltinOptions.VarHandleOptions;
                            break;
                        case 793982701:
                            b2 = !str3.equals("GIONEE_WBL5708") ? (byte) -1 : BuiltinOptions.ReadVariableOptions;
                            break;
                        case 794038622:
                            b2 = !str3.equals("GIONEE_WBL7365") ? (byte) -1 : (byte) 113;
                            break;
                        case 794040393:
                            b2 = !str3.equals("GIONEE_WBL7519") ? (byte) -1 : BuiltinOptions.RandomOptions;
                            break;
                        case 835649806:
                            b2 = !str3.equals("manning") ? (byte) -1 : BuiltinOptions.BucketizeOptions;
                            break;
                        case 917340916:
                            b2 = !str3.equals("A7000plus") ? (byte) -1 : BuiltinOptions.GeluOptions;
                            break;
                        case 958008161:
                            b2 = !str3.equals("j2xlteins") ? (byte) -1 : BuiltinOptions.DynamicUpdateSliceOptions;
                            break;
                        case 1060579533:
                            b2 = !str3.equals("panell_d") ? (byte) -1 : BuiltinOptions.UnsortedSegmentProdOptions;
                            break;
                        case 1150207623:
                            b2 = !str3.equals("LS-5017") ? (byte) -1 : BuiltinOptions.UnsortedSegmentMaxOptions;
                            break;
                        case 1176899427:
                            b2 = !str3.equals("itel_S41") ? (byte) -1 : (byte) 120;
                            break;
                        case 1280332038:
                            b2 = !str3.equals("hwALE-H") ? (byte) -1 : BuiltinOptions.UnsortedSegmentSumOptions;
                            break;
                        case 1306947716:
                            b2 = !str3.equals("EverStar_S") ? (byte) -1 : BuiltinOptions.ATan2Options;
                            break;
                        case 1349174697:
                            b2 = !str3.equals("htc_e56ml_dtul") ? (byte) -1 : BuiltinOptions.SignOptions;
                            break;
                        case 1522194893:
                            b2 = !str3.equals("woods_f") ? (byte) -1 : BuiltinOptions.BitcastOptions;
                            break;
                        case 1691543273:
                            b2 = !str3.equals("CPH1609") ? (byte) -1 : BuiltinOptions.BitwiseXorOptions;
                            break;
                        case 1691544261:
                            b2 = !str3.equals("CPH1715") ? (byte) -1 : BuiltinOptions.RightShiftOptions;
                            break;
                        case 1709443163:
                            b2 = !str3.equals("iball8735_9806") ? (byte) -1 : (byte) 127;
                            break;
                        case 1865889110:
                            b2 = !str3.equals("santoni") ? (byte) -1 : (byte) 128;
                            break;
                        case 1906253259:
                            b2 = !str3.equals("PB2-670M") ? (byte) -1 : (byte) 129;
                            break;
                        case 1977196784:
                            b2 = !str3.equals("Infinix-X572") ? (byte) -1 : (byte) 130;
                            break;
                        case 2006372676:
                            b2 = !str3.equals("BRAVIA_ATV3_4K") ? (byte) -1 : (byte) 131;
                            break;
                        case 2019281702:
                            b2 = !str3.equals("DM-01K") ? (byte) -1 : (byte) 132;
                            break;
                        case 2029784656:
                            b2 = !str3.equals("HWBLN-H") ? (byte) -1 : (byte) 133;
                            break;
                        case 2030379515:
                            b2 = !str3.equals("HWCAM-H") ? (byte) -1 : (byte) 134;
                            break;
                        case 2033393791:
                            b2 = !str3.equals("ASUS_X00AD_2") ? (byte) -1 : (byte) 135;
                            break;
                        case 2047190025:
                            b2 = !str3.equals("ELUGA_Note") ? (byte) -1 : (byte) 136;
                            break;
                        case 2047252157:
                            b2 = !str3.equals("ELUGA_Prim") ? (byte) -1 : (byte) 137;
                            break;
                        case 2048319463:
                            b2 = !str3.equals("HWVNS-H") ? (byte) -1 : (byte) 138;
                            break;
                        case 2048855701:
                            b2 = !str3.equals("HWWAS-H") ? (byte) -1 : (byte) 139;
                            break;
                        default:
                            b2 = -1;
                            break;
                    }
                    switch (b2) {
                        default:
                            str2.hashCode();
                            if (!str2.equals("JSN-L21")) {
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                        case 54:
                        case 55:
                        case 56:
                        case 57:
                        case 58:
                        case 59:
                        case 60:
                        case 61:
                        case 62:
                        case 63:
                        case 64:
                        case 65:
                        case 66:
                        case 67:
                        case 68:
                        case 69:
                        case 70:
                        case 71:
                        case 72:
                        case 73:
                        case 74:
                        case 75:
                        case 76:
                        case 77:
                        case 78:
                        case 79:
                        case 80:
                        case 81:
                        case 82:
                        case 83:
                        case 84:
                        case 85:
                        case 86:
                        case 87:
                        case 88:
                        case 89:
                        case 90:
                        case 91:
                        case 92:
                        case 93:
                        case 94:
                        case 95:
                        case 96:
                        case 97:
                        case 98:
                        case 99:
                        case 100:
                        case 101:
                        case 102:
                        case 103:
                        case 104:
                        case 105:
                        case 106:
                        case BuiltinOperator.GATHER_ND /* 107 */:
                        case 108:
                        case 109:
                        case BuiltinOperator.RANK /* 110 */:
                        case 111:
                        case 112:
                        case 113:
                        case 114:
                        case BuiltinOperator.MATRIX_SET_DIAG /* 115 */:
                        case 116:
                        case 117:
                        case 118:
                        case 119:
                        case 120:
                        case 121:
                        case 122:
                        case 123:
                        case 124:
                        case 125:
                        case 126:
                        case 127:
                        case 128:
                        case 129:
                        case 130:
                        case 131:
                        case 132:
                        case 133:
                        case 134:
                        case 135:
                        case 136:
                        case 137:
                        case 138:
                        case 139:
                            return true;
                    }
                }
                return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    public static int getCodecMaxInputSize(sz9 sz9Var, androidx.media3.common.a aVar) {
        byte b2 = 1;
        int i = aVar.v;
        int i2 = aVar.w;
        if (i == -1 || i2 == -1) {
            return -1;
        }
        String str = (String) r80.checkNotNull(aVar.o);
        if (hfa.x.equals(str)) {
            Pair<Integer, Integer> codecProfileAndLevel = n0a.getCodecProfileAndLevel(aVar);
            if (codecProfileAndLevel == null) {
                str = hfa.l;
            } else {
                int iIntValue = ((Integer) codecProfileAndLevel.first).intValue();
                if (iIntValue == 512 || iIntValue == 1 || iIntValue == 2) {
                    str = hfa.j;
                } else if (iIntValue == 1024) {
                    str = hfa.o;
                } else {
                    str = hfa.l;
                }
            }
        }
        str.hashCode();
        switch (str.hashCode()) {
            case -1664118616:
                b2 = !str.equals(hfa.i) ? (byte) -1 : (byte) 0;
                break;
            case -1662735862:
                if (!str.equals(hfa.o)) {
                    b2 = -1;
                }
                break;
            case -1662541442:
                b2 = !str.equals(hfa.l) ? (byte) -1 : (byte) 2;
                break;
            case 1187890754:
                b2 = !str.equals(hfa.q) ? (byte) -1 : (byte) 3;
                break;
            case 1331836730:
                b2 = !str.equals(hfa.j) ? (byte) -1 : (byte) 4;
                break;
            case 1599127256:
                b2 = !str.equals(hfa.m) ? (byte) -1 : (byte) 5;
                break;
            case 1599127257:
                b2 = !str.equals(hfa.n) ? (byte) -1 : (byte) 6;
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
            case 1:
            case 3:
            case 5:
                return getMaxSampleSize(i * i2, 2);
            case 2:
                return Math.max(2097152, getMaxSampleSize(i * i2, 2));
            case 4:
                String str2 = Build.MODEL;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(Build.MANUFACTURER) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && sz9Var.g)))) {
                    return -1;
                }
                return getMaxSampleSize(x8h.ceilDivide(i, 16) * x8h.ceilDivide(i2, 16) * 256, 2);
            case 6:
                return getMaxSampleSize(i * i2, 4);
            default:
                return -1;
        }
    }

    @l1b
    private static Point getCodecMaxSize(sz9 sz9Var, androidx.media3.common.a aVar) {
        int i = aVar.w;
        int i2 = aVar.v;
        boolean z = i > i2;
        int i3 = z ? i : i2;
        if (z) {
            i = i2;
        }
        float f2 = i / i3;
        for (int i4 : N3) {
            int i5 = (int) (i4 * f2);
            if (i4 <= i3 || i5 <= i) {
                break;
            }
            int i6 = z ? i5 : i4;
            if (!z) {
                i4 = i5;
            }
            Point pointAlignVideoSizeV21 = sz9Var.alignVideoSizeV21(i6, i4);
            float f3 = aVar.z;
            if (pointAlignVideoSizeV21 != null && sz9Var.isVideoSizeAndRateSupportedV21(pointAlignVideoSizeV21.x, pointAlignVideoSizeV21.y, f3)) {
                return pointAlignVideoSizeV21;
            }
        }
        return null;
    }

    private static List<sz9> getDecoderInfos(Context context, d0a d0aVar, androidx.media3.common.a aVar, boolean z, boolean z2) throws n0a.c {
        String str = aVar.o;
        if (str == null) {
            return qk7.of();
        }
        if (hfa.x.equals(str) && !c.doesDisplaySupportDolbyVision(context)) {
            List<sz9> alternativeDecoderInfos = n0a.getAlternativeDecoderInfos(d0aVar, aVar, z, z2);
            if (!alternativeDecoderInfos.isEmpty()) {
                return alternativeDecoderInfos;
            }
        }
        return n0a.getDecoderInfosSoftMatch(d0aVar, aVar, z, z2);
    }

    private static int getMaxSampleSize(int i, int i2) {
        return (i * 3) / (i2 * 2);
    }

    @l1b
    private Surface getSurfaceForCodec(sz9 sz9Var) {
        hfh hfhVar = this.e3;
        if (hfhVar != null) {
            return hfhVar.getInputSurface();
        }
        Surface surface = this.i3;
        if (surface != null) {
            return surface;
        }
        if (d1(sz9Var)) {
            return null;
        }
        r80.checkState(e1(sz9Var));
        PlaceholderSurface placeholderSurface = this.j3;
        if (placeholderSurface != null && placeholderSurface.a != sz9Var.g) {
            releasePlaceholderSurface();
        }
        if (this.j3 == null) {
            this.j3 = PlaceholderSurface.newInstance(this.P2, sz9Var.g);
        }
        return this.j3;
    }

    private boolean hasSurfaceForCodec(sz9 sz9Var) {
        Surface surface;
        return this.e3 != null || ((surface = this.i3) != null && surface.isValid()) || d1(sz9Var) || e1(sz9Var);
    }

    private boolean isBufferBeforeStartTime(ak3 ak3Var) {
        return ak3Var.f < g();
    }

    private boolean isBufferProbablyLastSample(ak3 ak3Var) {
        if (hasReadStreamToEnd() || ak3Var.isLastSample() || this.F3 == ij1.b) {
            return true;
        }
        return this.F3 - (ak3Var.f - Q()) <= 100000;
    }

    private void maybeNotifyDroppedFrames() {
        if (this.p3 > 0) {
            long jElapsedRealtime = c().elapsedRealtime();
            this.R2.droppedFrames(this.p3, jElapsedRealtime - this.o3);
            this.p3 = 0;
            this.o3 = jElapsedRealtime;
        }
    }

    private void maybeNotifyRenderedFirstFrame() {
        if (!this.U2.onFrameReleasedIsFirstFrame() || this.i3 == null) {
            return;
        }
        notifyRenderedFirstFrame();
    }

    private void maybeNotifyVideoFrameProcessingOffset() {
        int i = this.v3;
        if (i != 0) {
            this.R2.reportVideoFrameProcessingOffset(this.u3, i);
            this.u3 = 0L;
            this.v3 = 0;
        }
    }

    private void maybeNotifyVideoSizeChanged(ifh ifhVar) {
        if (ifhVar.equals(ifh.h) || ifhVar.equals(this.y3)) {
            return;
        }
        this.y3 = ifhVar;
        this.R2.videoSizeChanged(ifhVar);
    }

    private void maybeRenotifyRenderedFirstFrame() {
        Surface surface = this.i3;
        if (surface == null || !this.l3) {
            return;
        }
        this.R2.renderedFirstFrame(surface);
    }

    private void maybeRenotifyVideoSizeChanged() {
        ifh ifhVar = this.y3;
        if (ifhVar != null) {
            this.R2.videoSizeChanged(ifhVar);
        }
    }

    private void maybeSetKeyAllowFrameDrop(MediaFormat mediaFormat) {
        if (this.e3 == null || x8h.isFrameDropAllowedOnSurfaceInput(this.P2)) {
            return;
        }
        mediaFormat.setInteger("allow-frame-drop", 0);
    }

    private void maybeSetupTunnelingForFirstFrame() {
        if (this.A3) {
            int i = Build.VERSION.SDK_INT;
            oz9 oz9VarE = E();
            if (oz9VarE == null) {
                return;
            }
            this.C3 = new f(oz9VarE);
            if (i >= 33) {
                Bundle bundle = new Bundle();
                bundle.putInt("tunnel-peek", 1);
                oz9VarE.setParameters(bundle);
            }
        }
    }

    private void notifyFrameMetadataListener(long j, long j2, androidx.media3.common.a aVar) {
        neh nehVar = this.D3;
        if (nehVar != null) {
            nehVar.onVideoFrameAboutToBeRendered(j, j2, aVar, L());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @wmd({"displaySurface"})
    public void notifyRenderedFirstFrame() {
        this.R2.renderedFirstFrame(this.i3);
        this.l3 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onProcessedTunneledEndOfStream() {
        n0();
    }

    private void releaseFrame(oz9 oz9Var, int i, long j, androidx.media3.common.a aVar) {
        long releaseTimeNs = this.V2.getReleaseTimeNs();
        long earlyUs = this.V2.getEarlyUs();
        if (c1() && releaseTimeNs == this.w3) {
            f1(oz9Var, i, j);
        } else {
            notifyFrameMetadataListener(j, releaseTimeNs, aVar);
            X0(oz9Var, i, j, releaseTimeNs);
        }
        h1(earlyUs);
        this.w3 = releaseTimeNs;
    }

    private void releasePlaceholderSurface() {
        PlaceholderSurface placeholderSurface = this.j3;
        if (placeholderSurface != null) {
            placeholderSurface.release();
            this.j3 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void renderOutputBuffer(oz9 oz9Var, int i, long j, long j2) {
        X0(oz9Var, i, j, j2);
    }

    @smd(29)
    private static void setHdr10PlusInfoV29(oz9 oz9Var, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        oz9Var.setParameters(bundle);
    }

    private void setOutput(@l1b Object obj) throws p15 {
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        if (this.i3 == surface) {
            if (surface != null) {
                maybeRenotifyVideoSizeChanged();
                maybeRenotifyRenderedFirstFrame();
                return;
            }
            return;
        }
        this.i3 = surface;
        if (this.e3 == null) {
            this.U2.setOutputSurface(surface);
        }
        this.l3 = false;
        int state = getState();
        oz9 oz9VarE = E();
        if (oz9VarE != null && this.e3 == null) {
            sz9 sz9Var = (sz9) r80.checkNotNull(G());
            if (!hasSurfaceForCodec(sz9Var) || this.c3) {
                j0();
                Y();
            } else {
                setOutputSurface(oz9VarE, getSurfaceForCodec(sz9Var));
            }
        }
        if (surface != null) {
            maybeRenotifyVideoSizeChanged();
        } else {
            this.y3 = null;
            hfh hfhVar = this.e3;
            if (hfhVar != null) {
                hfhVar.clearOutputSurfaceInfo();
            }
        }
        if (state == 2) {
            hfh hfhVar2 = this.e3;
            if (hfhVar2 != null) {
                hfhVar2.join(true);
            } else {
                this.U2.join(true);
            }
        }
        maybeSetupTunnelingForFirstFrame();
    }

    private void setOutputSurface(oz9 oz9Var, @l1b Surface surface) {
        int i = Build.VERSION.SDK_INT;
        if (surface != null) {
            Y0(oz9Var, surface);
        } else {
            if (i < 35) {
                throw new IllegalStateException();
            }
            M0(oz9Var);
        }
    }

    public static int supportsFormat(Context context, d0a d0aVar, androidx.media3.common.a aVar) throws n0a.c {
        return supportsFormatInternal(context, d0aVar, aVar);
    }

    private static int supportsFormatInternal(Context context, d0a d0aVar, androidx.media3.common.a aVar) throws n0a.c {
        boolean z;
        int i = 0;
        if (!hfa.isVideo(aVar.o)) {
            return s.create(0);
        }
        boolean z2 = aVar.s != null;
        List<sz9> decoderInfos = getDecoderInfos(context, d0aVar, aVar, z2, false);
        if (z2 && decoderInfos.isEmpty()) {
            decoderInfos = getDecoderInfos(context, d0aVar, aVar, false, false);
        }
        if (decoderInfos.isEmpty()) {
            return s.create(1);
        }
        if (!zz9.x0(aVar)) {
            return s.create(2);
        }
        sz9 sz9Var = decoderInfos.get(0);
        boolean zIsFormatSupported = sz9Var.isFormatSupported(aVar);
        if (!zIsFormatSupported) {
            int i2 = 1;
            while (true) {
                if (i2 >= decoderInfos.size()) {
                    z = true;
                    break;
                }
                sz9 sz9Var2 = decoderInfos.get(i2);
                if (sz9Var2.isFormatSupported(aVar)) {
                    z = false;
                    zIsFormatSupported = true;
                    sz9Var = sz9Var2;
                    break;
                }
                i2++;
            }
        } else {
            z = true;
            break;
        }
        int i3 = zIsFormatSupported ? 4 : 3;
        int i4 = sz9Var.isSeamlessAdaptationSupported(aVar) ? 16 : 8;
        int i5 = sz9Var.h ? 64 : 0;
        int i6 = z ? 128 : 0;
        if (hfa.x.equals(aVar.o) && !c.doesDisplaySupportDolbyVision(context)) {
            i6 = 256;
        }
        if (zIsFormatSupported) {
            List<sz9> decoderInfos2 = getDecoderInfos(context, d0aVar, aVar, z2, true);
            if (!decoderInfos2.isEmpty()) {
                sz9 sz9Var3 = n0a.getDecoderInfosSortedByFormatSupport(decoderInfos2, aVar).get(0);
                if (sz9Var3.isFormatSupported(aVar) && sz9Var3.isSeamlessAdaptationSupported(aVar)) {
                    i = 32;
                }
            }
        }
        return s.create(i3, i4, i, i5, i6);
    }

    private void updateCodecImportance() {
        oz9 oz9VarE = E();
        if (oz9VarE != null && Build.VERSION.SDK_INT >= 35) {
            Bundle bundle = new Bundle();
            bundle.putInt("importance", Math.max(0, -this.z3));
            oz9VarE.setParameters(bundle);
        }
    }

    private void updateDroppedBufferCountersWithInputBuffers(long j) {
        int i = 0;
        while (true) {
            Long lPeek = this.Z2.peek();
            if (lPeek == null || lPeek.longValue() >= j) {
                break;
            }
            i++;
            this.Z2.poll();
        }
        g1(i, 0);
    }

    private void updatePeriodDurationUs(q8a.b bVar) {
        gcg gcgVarL = l();
        if (gcgVarL.isEmpty()) {
            this.F3 = ij1.b;
        } else {
            this.F3 = gcgVarL.getPeriodByUid(((q8a.b) r80.checkNotNull(bVar)).a, new gcg.b()).getDurationUs();
        }
    }

    @Override // defpackage.zz9
    public ck3 B(sz9 sz9Var, androidx.media3.common.a aVar, androidx.media3.common.a aVar2) {
        ck3 ck3VarCanReuseCodec = sz9Var.canReuseCodec(aVar, aVar2);
        int i = ck3VarCanReuseCodec.e;
        e eVar = (e) r80.checkNotNull(this.b3);
        if (aVar2.v > eVar.a || aVar2.w > eVar.b) {
            i |= 256;
        }
        if (R0(sz9Var, aVar2) > eVar.c) {
            i |= 64;
        }
        int i2 = i;
        return new ck3(sz9Var.a, aVar, aVar2, i2 != 0 ? 0 : ck3VarCanReuseCodec.d, i2);
    }

    @Override // defpackage.zz9
    public rz9 C(Throwable th, @l1b sz9 sz9Var) {
        return new o0a(th, sz9Var, this.i3);
    }

    @Override // defpackage.zz9
    public int F(ak3 ak3Var) {
        o9e o9eVar;
        if (Build.VERSION.SDK_INT >= 34) {
            return ((this.a3 || (((o9eVar = this.s3) != null && o9eVar.h) || this.A3)) && isBufferBeforeStartTime(ak3Var) && !isBufferProbablyLastSample(ak3Var)) ? 32 : 0;
        }
        return 0;
    }

    @Override // defpackage.zz9
    public boolean I() {
        return false;
    }

    public void J0(hfh hfhVar, int i, androidx.media3.common.a aVar, int i2) {
        List<cp4> listOf = this.h3;
        if (listOf == null) {
            listOf = qk7.of();
        }
        hfhVar.onInputStreamChanged(i, aVar, R(), i2, listOf);
    }

    @Override // defpackage.zz9
    public float K(float f2, androidx.media3.common.a aVar, androidx.media3.common.a[] aVarArr) {
        sz9 sz9VarG;
        float fMax = -1.0f;
        for (androidx.media3.common.a aVar2 : aVarArr) {
            float f3 = aVar2.z;
            if (f3 != -1.0f) {
                fMax = Math.max(fMax, f3);
            }
        }
        float f4 = fMax == -1.0f ? -1.0f : fMax * f2;
        if (this.s3 == null || (sz9VarG = G()) == null) {
            return f4;
        }
        float maxSupportedFrameRate = sz9VarG.getMaxSupportedFrameRate(aVar.v, aVar.w);
        return f4 != -1.0f ? Math.max(f4, maxSupportedFrameRate) : maxSupportedFrameRate;
    }

    public boolean K0(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (p0a.class) {
            try {
                if (!V3) {
                    W3 = evaluateDeviceNeedsSetOutputSurfaceWorkaround();
                    V3 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return W3;
    }

    public rhc L0(Context context, qeh qehVar) {
        return new rhc.b(context, qehVar).setEnablePlaylistMode(true).setClock(c()).build();
    }

    @Override // defpackage.zz9
    public List<sz9> M(d0a d0aVar, androidx.media3.common.a aVar, boolean z) throws n0a.c {
        return n0a.getDecoderInfosSortedByFormatSupport(getDecoderInfos(this.P2, d0aVar, aVar, z, this.A3), aVar);
    }

    @smd(35)
    public void M0(oz9 oz9Var) {
        oz9Var.detachOutputSurface();
    }

    public void N0(oz9 oz9Var, int i, long j) {
        ggg.beginSection("dropVideoBuffer");
        oz9Var.releaseOutputBuffer(i, false);
        ggg.endSection();
        g1(0, 1);
    }

    public void O0() {
        this.U2.a();
    }

    @Override // defpackage.zz9
    public oz9.a P(sz9 sz9Var, androidx.media3.common.a aVar, @l1b MediaCrypto mediaCrypto, float f2) {
        String str = sz9Var.c;
        e eVarQ0 = Q0(sz9Var, aVar, j());
        this.b3 = eVarQ0;
        MediaFormat mediaFormatS0 = S0(aVar, str, eVarQ0, f2, this.T2, this.A3 ? this.B3 : 0);
        Surface surfaceForCodec = getSurfaceForCodec(sz9Var);
        maybeSetKeyAllowFrameDrop(mediaFormatS0);
        return oz9.a.createForVideoDecoding(sz9Var, mediaFormatS0, aVar, surfaceForCodec, mediaCrypto);
    }

    public long P0() {
        return -this.E3;
    }

    public e Q0(sz9 sz9Var, androidx.media3.common.a aVar, androidx.media3.common.a[] aVarArr) {
        int codecMaxInputSize;
        int iMax = aVar.v;
        int iMax2 = aVar.w;
        int iR0 = R0(sz9Var, aVar);
        if (aVarArr.length == 1) {
            if (iR0 != -1 && (codecMaxInputSize = getCodecMaxInputSize(sz9Var, aVar)) != -1) {
                iR0 = Math.min((int) (iR0 * 1.5f), codecMaxInputSize);
            }
            return new e(iMax, iMax2, iR0);
        }
        int length = aVarArr.length;
        boolean z = false;
        for (int i = 0; i < length; i++) {
            androidx.media3.common.a aVarBuild = aVarArr[i];
            if (aVar.E != null && aVarBuild.E == null) {
                aVarBuild = aVarBuild.buildUpon().setColorInfo(aVar.E).build();
            }
            if (sz9Var.canReuseCodec(aVar, aVarBuild).d != 0) {
                int i2 = aVarBuild.v;
                z |= i2 == -1 || aVarBuild.w == -1;
                iMax = Math.max(iMax, i2);
                iMax2 = Math.max(iMax2, aVarBuild.w);
                iR0 = Math.max(iR0, R0(sz9Var, aVarBuild));
            }
        }
        if (z) {
            q49.w(I3, "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point codecMaxSize = getCodecMaxSize(sz9Var, aVar);
            if (codecMaxSize != null) {
                iMax = Math.max(iMax, codecMaxSize.x);
                iMax2 = Math.max(iMax2, codecMaxSize.y);
                iR0 = Math.max(iR0, getCodecMaxInputSize(sz9Var, aVar.buildUpon().setWidth(iMax).setHeight(iMax2).build()));
                q49.w(I3, "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new e(iMax, iMax2, iR0);
    }

    @nrf({"InlinedApi"})
    public MediaFormat S0(androidx.media3.common.a aVar, String str, e eVar, float f2, boolean z, int i) {
        Pair<Integer, Integer> codecProfileAndLevel;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger(StreamInformation.KEY_WIDTH, aVar.v);
        mediaFormat.setInteger(StreamInformation.KEY_HEIGHT, aVar.w);
        e1a.setCsdBuffers(mediaFormat, aVar.r);
        e1a.maybeSetFloat(mediaFormat, "frame-rate", aVar.z);
        e1a.maybeSetInteger(mediaFormat, "rotation-degrees", aVar.A);
        e1a.maybeSetColorInfo(mediaFormat, aVar.E);
        if (hfa.x.equals(aVar.o) && (codecProfileAndLevel = n0a.getCodecProfileAndLevel(aVar)) != null) {
            e1a.maybeSetInteger(mediaFormat, Scopes.PROFILE, ((Integer) codecProfileAndLevel.first).intValue());
        }
        mediaFormat.setInteger("max-width", eVar.a);
        mediaFormat.setInteger("max-height", eVar.b);
        e1a.maybeSetInteger(mediaFormat, "max-input-size", eVar.c);
        int i2 = Build.VERSION.SDK_INT;
        mediaFormat.setInteger("priority", 0);
        if (f2 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f2);
        }
        if (z) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i != 0) {
            mediaFormat.setFeatureEnabled("tunneled-playback", true);
            mediaFormat.setInteger("audio-session-id", i);
        }
        if (i2 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.z3));
        }
        return mediaFormat;
    }

    @l1b
    public Surface T0() {
        return this.i3;
    }

    @Override // defpackage.zz9
    @pxf(29)
    public void U(ak3 ak3Var) throws p15 {
        if (this.d3) {
            ByteBuffer byteBuffer = (ByteBuffer) r80.checkNotNull(ak3Var.m);
            if (byteBuffer.remaining() >= 7) {
                byte b2 = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b3 = byteBuffer.get();
                byte b4 = byteBuffer.get();
                byteBuffer.position(0);
                if (b2 == -75 && s == 60 && s2 == 1 && b3 == 4) {
                    if (b4 == 0 || b4 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        setHdr10PlusInfoV29((oz9) r80.checkNotNull(E()), bArr);
                    }
                }
            }
        }
    }

    public boolean U0(long j, boolean z) throws p15 {
        int iZ = z(j);
        if (iZ == 0) {
            return false;
        }
        if (z) {
            yj3 yj3Var = this.p2;
            int i = yj3Var.d + iZ;
            yj3Var.d = i;
            yj3Var.f += this.r3;
            yj3Var.d = i + this.Z2.size();
        } else {
            this.p2.j++;
            g1(iZ + this.Z2.size(), this.r3);
        }
        D();
        hfh hfhVar = this.e3;
        if (hfhVar != null) {
            hfhVar.flush(false);
        }
        return true;
    }

    public void V0(long j) throws p15 {
        z0(j);
        maybeNotifyVideoSizeChanged(this.x3);
        this.p2.e++;
        maybeNotifyRenderedFirstFrame();
        onProcessedOutputBuffer(j);
    }

    @Deprecated
    public void W0(oz9 oz9Var, int i, long j) {
        ggg.beginSection("releaseOutputBuffer");
        oz9Var.releaseOutputBuffer(i, true);
        ggg.endSection();
        this.p2.e++;
        this.q3 = 0;
        if (this.e3 == null) {
            maybeNotifyVideoSizeChanged(this.x3);
            maybeNotifyRenderedFirstFrame();
        }
    }

    public void X0(oz9 oz9Var, int i, long j, long j2) {
        ggg.beginSection("releaseOutputBuffer");
        oz9Var.releaseOutputBuffer(i, j2);
        ggg.endSection();
        this.p2.e++;
        this.q3 = 0;
        if (this.e3 == null) {
            maybeNotifyVideoSizeChanged(this.x3);
            maybeNotifyRenderedFirstFrame();
        }
    }

    @smd(23)
    public void Y0(oz9 oz9Var, Surface surface) {
        oz9Var.setOutputSurface(surface);
    }

    @Override // defpackage.zz9
    @em1
    public boolean Z(androidx.media3.common.a aVar) throws p15 {
        hfh hfhVar = this.e3;
        if (hfhVar == null || hfhVar.isInitialized()) {
            return true;
        }
        try {
            return this.e3.initialize(aVar);
        } catch (hfh.e e2) {
            throw a(e2, aVar, 7000);
        }
    }

    public boolean Z0(long j, long j2, boolean z) {
        return j < S3 && !z;
    }

    @Override // defpackage.zz9
    public void a0(Exception exc) {
        q49.e(I3, "Video codec error", exc);
        this.R2.videoCodecError(exc);
    }

    public boolean a1(long j, long j2, boolean z) {
        return j < R3 && !z;
    }

    @Override // defpackage.zz9
    public void b0(String str, oz9.a aVar, long j, long j2) {
        this.R2.decoderInitialized(str, j, j2);
        this.c3 = K0(str);
        this.d3 = ((sz9) r80.checkNotNull(G())).isHdr10PlusOutOfBandMetadataSupported();
        maybeSetupTunnelingForFirstFrame();
    }

    public boolean b1(long j, long j2) {
        return j < R3 && j2 > 100000;
    }

    @Override // defpackage.zz9
    public void c0(String str) {
        this.R2.decoderReleased(str);
    }

    public boolean c1() {
        return true;
    }

    @Override // defpackage.zz9
    @l1b
    public ck3 d0(te6 te6Var) throws p15 {
        ck3 ck3VarD0 = super.d0(te6Var);
        this.R2.inputFormatChanged((androidx.media3.common.a) r80.checkNotNull(te6Var.b), ck3VarD0);
        reh rehVar = this.Y2;
        if (rehVar != null) {
            rehVar.reset();
        }
        return ck3VarD0;
    }

    public boolean d1(sz9 sz9Var) {
        return Build.VERSION.SDK_INT >= 35 && sz9Var.k;
    }

    @Override // defpackage.zz9
    public void e0(androidx.media3.common.a aVar, @l1b MediaFormat mediaFormat) {
        int integer;
        int i;
        oz9 oz9VarE = E();
        if (oz9VarE != null) {
            oz9VarE.setVideoScalingMode(this.m3);
        }
        if (this.A3) {
            i = aVar.v;
            integer = aVar.w;
        } else {
            r80.checkNotNull(mediaFormat);
            boolean z = mediaFormat.containsKey(K3) && mediaFormat.containsKey(J3) && mediaFormat.containsKey(L3) && mediaFormat.containsKey(M3);
            int integer2 = z ? (mediaFormat.getInteger(K3) - mediaFormat.getInteger(J3)) + 1 : mediaFormat.getInteger(StreamInformation.KEY_WIDTH);
            integer = z ? (mediaFormat.getInteger(L3) - mediaFormat.getInteger(M3)) + 1 : mediaFormat.getInteger(StreamInformation.KEY_HEIGHT);
            i = integer2;
        }
        float f2 = aVar.B;
        int i2 = aVar.A;
        if (i2 == 90 || i2 == 270) {
            f2 = 1.0f / f2;
            int i3 = integer;
            integer = i;
            i = i3;
        }
        this.x3 = new ifh(i, integer, f2);
        hfh hfhVar = this.e3;
        if (hfhVar == null || !this.G3) {
            this.U2.setFrameRate(aVar.z);
        } else {
            J0(hfhVar, 1, aVar.buildUpon().setWidth(i).setHeight(integer).setPixelWidthHeightRatio(f2).build(), this.g3);
            this.g3 = 2;
        }
        this.G3 = false;
    }

    public boolean e1(sz9 sz9Var) {
        return (this.A3 || K0(sz9Var.a) || (sz9Var.g && !PlaceholderSurface.isSecureSupported(this.P2))) ? false : true;
    }

    @Override // androidx.media3.exoplayer.q
    public void enableMayRenderStartOfStream() {
        hfh hfhVar = this.e3;
        if (hfhVar == null) {
            this.U2.allowReleaseFirstFrameBeforeStarted();
            return;
        }
        int i = this.g3;
        if (i == 0 || i == 1) {
            this.g3 = 0;
        } else {
            hfhVar.allowReleaseFirstFrameBeforeStarted();
        }
    }

    public void f1(oz9 oz9Var, int i, long j) {
        ggg.beginSection("skipVideoBuffer");
        oz9Var.releaseOutputBuffer(i, false);
        ggg.endSection();
        this.p2.f++;
    }

    @Override // defpackage.zz9
    public void g0() {
        super.g0();
        hfh hfhVar = this.e3;
        if (hfhVar != null) {
            hfhVar.signalEndOfCurrentInputStream();
            if (this.E3 == ij1.b) {
                this.E3 = R();
            }
            this.e3.setBufferTimestampAdjustmentUs(P0());
        } else {
            this.U2.onStreamChanged(2);
        }
        this.G3 = true;
        maybeSetupTunnelingForFirstFrame();
    }

    public void g1(int i, int i2) {
        yj3 yj3Var = this.p2;
        yj3Var.h += i;
        int i3 = i + i2;
        yj3Var.g += i3;
        this.p3 += i3;
        int i4 = this.q3 + i3;
        this.q3 = i4;
        yj3Var.i = Math.max(i4, yj3Var.i);
        int i5 = this.S2;
        if (i5 <= 0 || this.p3 < i5) {
            return;
        }
        maybeNotifyDroppedFrames();
    }

    @Override // androidx.media3.exoplayer.q
    public String getName() {
        return I3;
    }

    @Override // defpackage.zz9
    @em1
    public void h0(ak3 ak3Var) throws p15 {
        ByteBuffer byteBuffer;
        if (this.W2 != null && ((sz9) r80.checkNotNull(G())).b.equals(hfa.o) && (byteBuffer = ak3Var.d) != null) {
            this.W2.queueInputBuffer(byteBuffer);
        }
        this.H3 = 0;
        int iF = F(ak3Var);
        if ((Build.VERSION.SDK_INT < 34 || (iF & 32) == 0) && !this.A3) {
            this.r3++;
        }
    }

    public void h1(long j) {
        this.p2.addVideoFrameProcessingOffset(j);
        this.u3 += j;
        this.v3++;
    }

    @Override // defpackage.zz9, androidx.media3.exoplayer.c, androidx.media3.exoplayer.p.b
    public void handleMessage(int i, @l1b Object obj) throws p15 {
        if (i == 1) {
            setOutput(obj);
        }
        if (i == 7) {
            neh nehVar = (neh) r80.checkNotNull(obj);
            this.D3 = nehVar;
            hfh hfhVar = this.e3;
            if (hfhVar != null) {
                hfhVar.setVideoFrameMetadataListener(nehVar);
                return;
            }
            return;
        }
        if (i == 10) {
            int iIntValue = ((Integer) r80.checkNotNull(obj)).intValue();
            if (this.B3 != iIntValue) {
                this.B3 = iIntValue;
                if (this.A3) {
                    j0();
                    return;
                }
                return;
            }
            return;
        }
        if (i == 4) {
            this.m3 = ((Integer) r80.checkNotNull(obj)).intValue();
            oz9 oz9VarE = E();
            if (oz9VarE != null) {
                oz9VarE.setVideoScalingMode(this.m3);
                return;
            }
            return;
        }
        if (i == 5) {
            int iIntValue2 = ((Integer) r80.checkNotNull(obj)).intValue();
            this.n3 = iIntValue2;
            hfh hfhVar2 = this.e3;
            if (hfhVar2 != null) {
                hfhVar2.setChangeFrameRateStrategy(iIntValue2);
                return;
            } else {
                this.U2.setChangeFrameRateStrategy(iIntValue2);
                return;
            }
        }
        if (i == 13) {
            setVideoEffects((List) r80.checkNotNull(obj));
            return;
        }
        if (i == 14) {
            w3f w3fVar = (w3f) r80.checkNotNull(obj);
            if (w3fVar.getWidth() == 0 || w3fVar.getHeight() == 0) {
                return;
            }
            this.k3 = w3fVar;
            hfh hfhVar3 = this.e3;
            if (hfhVar3 != null) {
                hfhVar3.setOutputSurfaceInfo((Surface) r80.checkStateNotNull(this.i3), w3fVar);
                return;
            }
            return;
        }
        switch (i) {
            case 16:
                this.z3 = ((Integer) r80.checkNotNull(obj)).intValue();
                updateCodecImportance();
                break;
            case 17:
                Surface surface = this.i3;
                setOutput(null);
                ((p0a) r80.checkNotNull(obj)).handleMessage(1, surface);
                break;
            case 18:
                o9e o9eVar = this.s3;
                boolean z = o9eVar != null && o9eVar.d;
                o9e o9eVar2 = (o9e) obj;
                this.s3 = o9eVar2;
                if (z != (o9eVar2 != null && o9eVar2.d)) {
                    y0();
                }
                break;
            default:
                super.handleMessage(i, obj);
                break;
        }
    }

    @Override // defpackage.zz9
    public boolean i0(long j, long j2, @l1b oz9 oz9Var, @l1b ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, androidx.media3.common.a aVar) throws p15 {
        r80.checkNotNull(oz9Var);
        long jQ = j3 - Q();
        updateDroppedBufferCountersWithInputBuffers(j3);
        hfh hfhVar = this.e3;
        if (hfhVar != null) {
            if (!z || z2) {
                return hfhVar.handleInputFrame(j3, new b(oz9Var, i, jQ));
            }
            f1(oz9Var, i, jQ);
            return true;
        }
        int frameReleaseAction = this.U2.getFrameReleaseAction(j3, j, j2, R(), z, z2, this.V2);
        reh rehVar = this.Y2;
        if (rehVar != null && frameReleaseAction != 5 && frameReleaseAction != 4) {
            rehVar.onVideoFrameProcessed(j3, this.V2.getEarlyUs());
        }
        if (frameReleaseAction == 0) {
            long jNanoTime = c().nanoTime();
            notifyFrameMetadataListener(jQ, jNanoTime, aVar);
            renderOutputBuffer(oz9Var, i, jQ, jNanoTime);
            h1(this.V2.getEarlyUs());
            return true;
        }
        if (frameReleaseAction == 1) {
            releaseFrame((oz9) r80.checkStateNotNull(oz9Var), i, jQ, aVar);
            return true;
        }
        if (frameReleaseAction == 2) {
            N0(oz9Var, i, jQ);
            h1(this.V2.getEarlyUs());
            return true;
        }
        if (frameReleaseAction == 3) {
            f1(oz9Var, i, jQ);
            h1(this.V2.getEarlyUs());
            return true;
        }
        if (frameReleaseAction == 4 || frameReleaseAction == 5) {
            return false;
        }
        throw new IllegalStateException(String.valueOf(frameReleaseAction));
    }

    @Override // defpackage.zz9, androidx.media3.exoplayer.q
    public boolean isEnded() {
        hfh hfhVar;
        return super.isEnded() && ((hfhVar = this.e3) == null || hfhVar.isEnded());
    }

    @Override // defpackage.zz9, androidx.media3.exoplayer.q
    public boolean isReady() {
        boolean zIsReady = super.isReady();
        hfh hfhVar = this.e3;
        if (hfhVar != null) {
            return hfhVar.isReady(zIsReady);
        }
        if (zIsReady && (E() == null || this.A3)) {
            return true;
        }
        return this.U2.isReady(zIsReady);
    }

    @Override // defpackage.zz9
    public void k0() {
        hfh hfhVar = this.e3;
        if (hfhVar != null) {
            hfhVar.signalEndOfCurrentInputStream();
        }
    }

    @Override // defpackage.zz9
    @em1
    public void l0() {
        super.l0();
        this.Z2.clear();
        this.r3 = 0;
        this.H3 = 0;
        this.t3 = false;
        al0 al0Var = this.W2;
        if (al0Var != null) {
            al0Var.reset();
        }
    }

    @Override // defpackage.zz9, androidx.media3.exoplayer.c
    public void n() {
        this.y3 = null;
        this.F3 = ij1.b;
        maybeSetupTunnelingForFirstFrame();
        this.l3 = false;
        this.C3 = null;
        this.t3 = true;
        try {
            super.n();
        } finally {
            this.R2.disabled(this.p2);
            this.R2.videoSizeChanged(ifh.h);
        }
    }

    @Override // defpackage.zz9, androidx.media3.exoplayer.c
    public void o(boolean z, boolean z2) throws p15 {
        super.o(z, z2);
        boolean z3 = d().b;
        r80.checkState((z3 && this.B3 == 0) ? false : true);
        if (this.A3 != z3) {
            this.A3 = z3;
            j0();
        }
        this.R2.enabled(this.p2);
        if (!this.f3) {
            if (this.h3 != null && this.e3 == null) {
                rhc rhcVarL0 = L0(this.P2, this.U2);
                rhcVarL0.setTotalVideoInputCount(1);
                this.e3 = rhcVarL0.getSink(0);
            }
            this.f3 = true;
        }
        if (this.e3 == null) {
            this.U2.setClock(c());
            this.U2.onStreamChanged(!z2 ? 1 : 0);
        } else {
            configureVideoSink();
            this.g3 = !z2 ? 1 : 0;
            experimentalEnableProcessedStreamChangedAtStart();
        }
    }

    @Override // defpackage.zz9
    @em1
    public void onProcessedOutputBuffer(long j) {
        super.onProcessedOutputBuffer(j);
        if (this.A3) {
            return;
        }
        this.r3--;
    }

    @Override // androidx.media3.exoplayer.c
    public void p() {
        super.p();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ae  */
    @Override // defpackage.zz9
    public boolean p0(ak3 ak3Var) {
        boolean z;
        ByteBuffer byteBuffer;
        boolean z2 = false;
        if (isBufferProbablyLastSample(ak3Var)) {
            return false;
        }
        boolean zIsBufferBeforeStartTime = isBufferBeforeStartTime(ak3Var);
        reh rehVar = this.Y2;
        if (rehVar != null) {
            long jPredictEarlyUs = rehVar.predictEarlyUs(ak3Var.f);
            if (jPredictEarlyUs == ij1.b || jPredictEarlyUs >= this.X2) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        if ((!zIsBufferBeforeStartTime && !z) || ak3Var.hasSupplementalData()) {
            return false;
        }
        if (!ak3Var.notDependedOn()) {
            if (this.W2 != null && ((sz9) r80.checkNotNull(G())).b.equals(hfa.o) && (byteBuffer = ak3Var.d) != null) {
                boolean z3 = zIsBufferBeforeStartTime || this.H3 <= 0;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                byteBufferAsReadOnlyBuffer.flip();
                int iSampleLimitAfterSkippingNonReferenceFrame = this.W2.sampleLimitAfterSkippingNonReferenceFrame(byteBufferAsReadOnlyBuffer, z3);
                if (iSampleLimitAfterSkippingNonReferenceFrame == 0) {
                    ak3Var.clear();
                } else if (iSampleLimitAfterSkippingNonReferenceFrame != byteBufferAsReadOnlyBuffer.limit() && ((e) r80.checkNotNull(this.b3)).c + iSampleLimitAfterSkippingNonReferenceFrame < byteBufferAsReadOnlyBuffer.capacity() && !ak3Var.isEncrypted()) {
                    ((ByteBuffer) r80.checkNotNull(ak3Var.d)).position(iSampleLimitAfterSkippingNonReferenceFrame);
                }
            }
            if (z2) {
                if (zIsBufferBeforeStartTime) {
                    this.p2.d++;
                } else {
                    this.Z2.add(Long.valueOf(ak3Var.f));
                    this.H3++;
                }
            }
            return z2;
        }
        ak3Var.clear();
        z2 = true;
        if (z2) {
            if (zIsBufferBeforeStartTime) {
                this.p2.d++;
            } else {
                this.Z2.add(Long.valueOf(ak3Var.f));
                this.H3++;
            }
        }
        return z2;
    }

    @Override // defpackage.zz9, androidx.media3.exoplayer.c
    public void q(long j, boolean z) throws p15 {
        hfh hfhVar = this.e3;
        if (hfhVar != null && !z) {
            hfhVar.flush(true);
        }
        super.q(j, z);
        if (this.e3 == null) {
            this.U2.reset();
        }
        reh rehVar = this.Y2;
        if (rehVar != null) {
            rehVar.reset();
        }
        if (z) {
            hfh hfhVar2 = this.e3;
            if (hfhVar2 != null) {
                hfhVar2.join(false);
            } else {
                this.U2.join(false);
            }
        }
        maybeSetupTunnelingForFirstFrame();
        this.q3 = 0;
    }

    @Override // defpackage.zz9
    public final boolean q0() {
        androidx.media3.common.a aVarH = H();
        o9e o9eVar = this.s3;
        if (o9eVar == null) {
            return super.q0();
        }
        return !o9eVar.f || this.t3 || this.A3 || (aVarH != null && aVarH.q > 0) || V() || O() != ij1.b;
    }

    @Override // androidx.media3.exoplayer.c
    public void r() {
        super.r();
        hfh hfhVar = this.e3;
        if (hfhVar == null || !this.Q2) {
            return;
        }
        hfhVar.release();
    }

    @Override // defpackage.zz9
    public boolean r0(sz9 sz9Var) {
        return hasSurfaceForCodec(sz9Var);
    }

    @Override // defpackage.zz9, androidx.media3.exoplayer.q
    @em1
    public void render(long j, long j2) throws p15 {
        hfh hfhVar = this.e3;
        if (hfhVar != null) {
            try {
                hfhVar.render(j, j2);
            } catch (hfh.e e2) {
                throw a(e2, e2.a, hhc.S1);
            }
        }
        super.render(j, j2);
    }

    @Override // defpackage.zz9, androidx.media3.exoplayer.q
    public void setPlaybackSpeed(float f2, float f3) throws p15 {
        super.setPlaybackSpeed(f2, f3);
        hfh hfhVar = this.e3;
        if (hfhVar != null) {
            hfhVar.setPlaybackSpeed(f2);
        } else {
            this.U2.setPlaybackSpeed(f2);
        }
        reh rehVar = this.Y2;
        if (rehVar != null) {
            rehVar.setPlaybackSpeed(f2);
        }
    }

    public void setVideoEffects(List<cp4> list) {
        if (list.equals(peh.h)) {
            hfh hfhVar = this.e3;
            if (hfhVar == null || !hfhVar.isInitialized()) {
                return;
            }
            this.e3.redraw();
            return;
        }
        this.h3 = list;
        hfh hfhVar2 = this.e3;
        if (hfhVar2 != null) {
            hfhVar2.setVideoEffects(list);
        }
    }

    @Override // qeh.c
    public boolean shouldDropFrame(long j, long j2, boolean z) {
        return a1(j, j2, z);
    }

    @Override // qeh.c
    public boolean shouldForceReleaseFrame(long j, long j2) {
        return b1(j, j2);
    }

    @Override // qeh.c
    public boolean shouldIgnoreFrame(long j, long j2, long j3, boolean z, boolean z2) throws p15 {
        if (this.e3 != null && this.Q2) {
            j2 -= P0();
        }
        return Z0(j, j3, z) && U0(j2, z2);
    }

    @Override // defpackage.zz9, androidx.media3.exoplayer.c
    public void t() {
        try {
            super.t();
        } finally {
            this.f3 = false;
            this.E3 = ij1.b;
            releasePlaceholderSurface();
        }
    }

    @Override // defpackage.zz9
    public final boolean t0() {
        sz9 sz9VarG = G();
        if (this.e3 == null || sz9VarG == null || !(sz9VarG.a.equals("c2.mtk.avc.decoder") || sz9VarG.a.equals("c2.mtk.hevc.decoder"))) {
            return super.t0();
        }
        return true;
    }

    @Override // defpackage.zz9, androidx.media3.exoplayer.c
    public void u() {
        super.u();
        this.p3 = 0;
        this.o3 = c().elapsedRealtime();
        this.u3 = 0L;
        this.v3 = 0;
        hfh hfhVar = this.e3;
        if (hfhVar != null) {
            hfhVar.startRendering();
        } else {
            this.U2.onStarted();
        }
    }

    @Override // defpackage.zz9, androidx.media3.exoplayer.c
    public void v() {
        maybeNotifyDroppedFrames();
        maybeNotifyVideoFrameProcessingOffset();
        hfh hfhVar = this.e3;
        if (hfhVar != null) {
            hfhVar.stopRendering();
        } else {
            this.U2.onStopped();
        }
        reh rehVar = this.Y2;
        if (rehVar != null) {
            rehVar.reset();
        }
        super.v();
    }

    @Override // defpackage.zz9, androidx.media3.exoplayer.c
    public void w(androidx.media3.common.a[] aVarArr, long j, long j2, q8a.b bVar) throws p15 {
        super.w(aVarArr, j, j2, bVar);
        updatePeriodDurationUs(bVar);
        reh rehVar = this.Y2;
        if (rehVar != null) {
            rehVar.reset();
        }
    }

    @Override // defpackage.zz9
    public int w0(d0a d0aVar, androidx.media3.common.a aVar) throws n0a.c {
        return supportsFormatInternal(this.P2, d0aVar, aVar);
    }

    @Deprecated
    public p0a(Context context, d0a d0aVar, long j) {
        this(new d(context).setMediaCodecSelector(d0aVar).setAllowedJoiningTimeMs(j));
    }

    @Deprecated
    public p0a(Context context, d0a d0aVar, long j, @l1b Handler handler, @l1b gfh gfhVar, int i) {
        this(new d(context).setMediaCodecSelector(d0aVar).setAllowedJoiningTimeMs(j).setEventHandler(handler).setEventListener(gfhVar).setMaxDroppedFramesToNotify(i));
    }

    @Deprecated
    public p0a(Context context, d0a d0aVar, long j, boolean z, @l1b Handler handler, @l1b gfh gfhVar, int i) {
        this(new d(context).setMediaCodecSelector(d0aVar).setAllowedJoiningTimeMs(j).setEnableDecoderFallback(z).setEventHandler(handler).setEventListener(gfhVar).setMaxDroppedFramesToNotify(i));
    }

    @Deprecated
    public p0a(Context context, oz9.b bVar, d0a d0aVar, long j, boolean z, @l1b Handler handler, @l1b gfh gfhVar, int i) {
        this(new d(context).setMediaCodecSelector(d0aVar).setCodecAdapterFactory(bVar).setAllowedJoiningTimeMs(j).setEnableDecoderFallback(z).setEventHandler(handler).setEventListener(gfhVar).setMaxDroppedFramesToNotify(i));
    }

    @Deprecated
    public p0a(Context context, oz9.b bVar, d0a d0aVar, long j, boolean z, @l1b Handler handler, @l1b gfh gfhVar, int i, float f2) {
        this(new d(context).setMediaCodecSelector(d0aVar).setCodecAdapterFactory(bVar).setAllowedJoiningTimeMs(j).setEnableDecoderFallback(z).setEventHandler(handler).setEventListener(gfhVar).setMaxDroppedFramesToNotify(i).setAssumedMinimumCodecOperatingRate(f2));
    }

    @Deprecated
    public p0a(Context context, oz9.b bVar, d0a d0aVar, long j, boolean z, @l1b Handler handler, @l1b gfh gfhVar, int i, float f2, @l1b hfh hfhVar) {
        this(new d(context).setMediaCodecSelector(d0aVar).setCodecAdapterFactory(bVar).setAllowedJoiningTimeMs(j).setEnableDecoderFallback(z).setEventHandler(handler).setEventListener(gfhVar).setMaxDroppedFramesToNotify(i).setAssumedMinimumCodecOperatingRate(f2).setVideoSink(hfhVar));
    }

    public p0a(d dVar) {
        super(2, dVar.d, dVar.c, dVar.f, dVar.j);
        Context applicationContext = dVar.a.getApplicationContext();
        this.P2 = applicationContext;
        this.S2 = dVar.i;
        this.e3 = dVar.k;
        this.R2 = new gfh.a(dVar.g, dVar.h);
        this.Q2 = this.e3 == null;
        this.U2 = new qeh(applicationContext, this, dVar.e);
        this.V2 = new qeh.b();
        this.T2 = deviceNeedsNoPostProcessWorkaround();
        this.k3 = w3f.c;
        this.m3 = 1;
        this.n3 = 0;
        this.x3 = ifh.h;
        this.B3 = 0;
        this.y3 = null;
        this.z3 = -1000;
        this.E3 = ij1.b;
        this.F3 = ij1.b;
        this.W2 = dVar.l ? new al0() : null;
        this.Z2 = new PriorityQueue<>();
        if (dVar.m != ij1.b) {
            this.X2 = -dVar.m;
            this.Y2 = new reh(1.0f);
        } else {
            this.X2 = ij1.b;
            this.Y2 = null;
        }
        this.a3 = dVar.n;
        this.s3 = null;
    }
}
