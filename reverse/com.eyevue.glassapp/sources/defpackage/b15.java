package defpackage;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.location.Location;
import android.media.MediaDataSource;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.system.OsConstants;
import android.util.Log;
import android.util.Pair;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;
import okhttp3.internal.ws.WebSocketProtocol;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.tensorflow.lite.schema.BuiltinOptions;
import org.videolan.libvlc.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
public class b15 {
    public static final String A = "Compression";
    public static final String A0 = "OECF";
    public static final String A1 = "GPSLongitudeRef";
    public static final String A2 = "CameraSettingsIFDPointer";
    public static final short A3 = 9;
    public static final short A4 = 2;
    public static final int A5 = 0;
    public static final int A6 = 9;
    public static final byte A7 = -49;
    public static final String B = "PhotometricInterpretation";
    public static final String B0 = "SensitivityType";
    public static final String B1 = "GPSLongitude";
    public static final String B2 = "ImageProcessingIFDPointer";
    public static final short B3 = 10;
    public static final short B4 = 3;
    public static final int B5 = 1;
    public static final int B6 = 10;
    public static final byte B7 = -38;
    public static final String C = "Orientation";
    public static final String C0 = "StandardOutputSensitivity";
    public static final String C1 = "GPSAltitudeRef";
    public static final int C2 = 512;
    public static final short C3 = 11;
    public static final short C4 = 4;
    public static final int C5 = 5000;
    public static final int C6 = 11;
    public static final byte C7 = -31;
    public static final String D = "SamplesPerPixel";
    public static final String D0 = "RecommendedExposureIndex";
    public static final String D1 = "GPSAltitude";
    public static final int D2 = 0;
    public static final short D3 = 12;
    public static final short D4 = 0;
    public static final int D6 = 12;
    public static final byte D7 = -2;
    public static final String E = "PlanarConfiguration";
    public static final String E0 = "ISOSpeed";
    public static final String E1 = "GPSTimeStamp";
    public static final int E2 = 1;
    public static final short E3 = 13;
    public static final short E4 = 1;
    public static final String E5 = "FUJIFILMCCD-RAW";
    public static final int E6 = 13;
    public static final byte E7 = -39;
    public static final String F = "YCbCrSubSampling";
    public static final String F0 = "ISOSpeedLatitudeyyy";
    public static final String F1 = "GPSSatellites";
    public static final int F2 = 2;
    public static final short F3 = 14;
    public static final short F4 = 2;
    public static final int F5 = 84;
    public static final int F6 = 8192;
    public static final int F7 = 0;
    public static final String G = "YCbCrPositioning";
    public static final String G0 = "ISOSpeedLatitudezzz";
    public static final String G1 = "GPSStatus";
    public static final int G2 = 3;
    public static final short G3 = 15;
    public static final short G4 = 0;
    public static final int G7 = 1;
    public static final String H = "XResolution";
    public static final String H0 = "ShutterSpeedValue";
    public static final String H1 = "GPSMeasureMode";
    public static final int H2 = 4;
    public static final short H3 = 16;
    public static final short H4 = 0;
    public static final int H7 = 2;
    public static final String I = "YResolution";
    public static final String I0 = "ApertureValue";
    public static final String I1 = "GPSDOP";
    public static final int I2 = 5;
    public static final short I3 = 17;
    public static final short I4 = 0;
    public static final int I7 = 3;
    public static final String J = "ResolutionUnit";
    public static final String J0 = "BrightnessValue";
    public static final String J1 = "GPSSpeedRef";
    public static final int J2 = 6;
    public static final short J3 = 18;
    public static final short J4 = 0;
    public static final short J5 = 20306;
    public static final f[] J6;
    public static final int J7 = 4;
    public static final String K = "StripOffsets";
    public static final String K0 = "ExposureBiasValue";
    public static final String K1 = "GPSSpeed";
    public static final int K2 = 7;
    public static final short K3 = 19;
    public static final short K4 = 1;
    public static final short K5 = 21330;
    public static final f[] K6;
    public static final int K7 = 5;
    public static final String L = "RowsPerStrip";
    public static final String L0 = "MaxApertureValue";
    public static final String L1 = "GPSTrackRef";
    public static final int L2 = 8;
    public static final short L3 = 20;
    public static final short L4 = 2;
    public static final f[] L6;
    public static final int L7 = 6;
    public static final String M = "StripByteCounts";
    public static final String M0 = "SubjectDistance";
    public static final String M1 = "GPSTrack";
    public static final short M3 = 21;
    public static final short M4 = 0;
    public static final f[] M6;
    public static final int M7 = 7;
    public static final String N = "JPEGInterchangeFormat";
    public static final String N0 = "MeteringMode";
    public static final String N1 = "GPSImgDirectionRef";
    public static final short N3 = 22;
    public static final short N4 = 1;
    public static final int N5 = 8;
    public static final f[] N6;
    public static final int N7 = 8;
    public static final String O = "JPEGInterchangeFormatLength";
    public static final String O0 = "LightSource";
    public static final String O1 = "GPSImgDirection";
    public static final short O2 = 1;
    public static final short O3 = 23;
    public static final short O4 = 2;
    public static final int O5 = 12;
    public static final f O6;
    public static final int O7 = 9;
    public static final String P = "TransferFunction";
    public static final String P0 = "Flash";
    public static final String P1 = "GPSMapDatum";
    public static final short P2 = 2;
    public static final short P3 = 24;
    public static final short P4 = 3;
    public static final short P5 = 85;
    public static final f[] P6;
    public static final int P7 = 10;
    public static final String Q = "WhitePoint";
    public static final String Q0 = "SubjectArea";
    public static final String Q1 = "GPSDestLatitudeRef";
    public static final short Q2 = 1;
    public static final short Q3 = 255;
    public static final String Q4 = "N";
    public static final String Q5 = "PENTAX";
    public static final f[] Q6;
    public static final int Q7 = 11;
    public static final String R = "PrimaryChromaticities";
    public static final String R0 = "FocalLength";
    public static final String R1 = "GPSDestLatitude";
    public static final short R2 = 2;
    public static final short R3 = 1;
    public static final String R4 = "S";
    public static final int R5 = 6;
    public static final f[] R6;
    public static final int R7 = 12;
    public static final String S = "YCbCrCoefficients";
    public static final String S0 = "FlashEnergy";
    public static final String S1 = "GPSDestLongitudeRef";
    public static final short S2 = 2;
    public static final short S3 = 4;
    public static final String S4 = "E";
    public static final f[] S6;
    public static final int S7 = 13;
    public static final String T = "ReferenceBlackWhite";
    public static final String T0 = "SpatialFrequencyResponse";
    public static final String T1 = "GPSDestLongitude";
    public static final short T2 = 3;
    public static final short T3 = 6;
    public static final String T4 = "W";
    public static final int T6 = 0;
    public static final int T7 = 14;
    public static final String U = "DateTime";
    public static final String U0 = "FocalPlaneXResolution";
    public static final String U1 = "GPSDestBearingRef";
    public static final int U2 = 1;
    public static final short U3 = 8;
    public static final short U4 = 0;
    public static final int U6 = 1;
    public static final Pattern U7;
    public static final String V = "ImageDescription";
    public static final String V0 = "FocalPlaneYResolution";
    public static final String V1 = "GPSDestBearing";
    public static final int V2 = 65535;
    public static final short V3 = 16;
    public static final short V4 = 1;
    public static final int V6 = 2;
    public static final Pattern V7;
    public static final String W = "Make";
    public static final String W0 = "FocalPlaneResolutionUnit";
    public static final String W1 = "GPSDestDistanceRef";
    public static final short W2 = 0;
    public static final short W3 = 24;
    public static final String W4 = "A";
    public static final int W5 = 4;
    public static final int W6 = 3;
    public static final Pattern W7;
    public static final String X = "Model";
    public static final String X0 = "SubjectLocation";
    public static final String X1 = "GPSDestDistance";
    public static final short X2 = 1;
    public static final short X3 = 32;
    public static final String X4 = "V";
    public static final int X5 = 4;
    public static final int X6 = 4;
    public static final Pattern X7;
    public static final String Y = "Software";
    public static final String Y0 = "ExposureIndex";
    public static final String Y1 = "GPSProcessingMethod";
    public static final short Y2 = 2;
    public static final short Y3 = 64;
    public static final String Y4 = "2";
    public static final int Y6 = 5;
    public static final int Y7 = 19;
    public static final String Z = "Artist";
    public static final String Z0 = "SensingMethod";
    public static final String Z1 = "GPSAreaInformation";
    public static final short Z2 = 3;
    public static final short Z3 = 1;
    public static final String Z4 = "3";
    public static final int Z6 = 6;
    public static final String a0 = "Copyright";
    public static final String a1 = "FileSource";
    public static final String a2 = "GPSDateStamp";
    public static final short a3 = 4;
    public static final short a4 = 2;
    public static final String a5 = "K";
    public static final int a6 = 4;
    public static final int a7 = 7;
    public static final String b0 = "ExifVersion";
    public static final String b1 = "SceneType";
    public static final String b2 = "GPSDifferential";
    public static final short b3 = 5;
    public static final short b4 = 3;
    public static final String b5 = "M";
    public static final int b7 = 8;
    public static final String c0 = "FlashpixVersion";
    public static final String c1 = "CFAPattern";
    public static final String c2 = "GPSHPositioningError";
    public static final short c3 = 6;
    public static final short c4 = 4;
    public static final String c5 = "N";
    public static final int c7 = 9;
    public static final String d0 = "ColorSpace";
    public static final String d1 = "CustomRendered";
    public static final String d2 = "InteroperabilityIndex";
    public static final short d3 = 7;
    public static final short d4 = 5;
    public static final String d5 = "T";
    public static final byte d6 = 47;
    public static final f[][] d7;
    public static final String e0 = "Gamma";
    public static final String e1 = "ExposureMode";
    public static final String e2 = "ThumbnailImageLength";
    public static final short e3 = 8;
    public static final short e4 = 7;
    public static final String e5 = "M";
    public static final f[] e7;
    public static final String f0 = "PixelXDimension";
    public static final String f1 = "WhiteBalance";
    public static final String f2 = "ThumbnailImageWidth";
    public static final short f3 = 0;
    public static final short f4 = 8;
    public static final String f5 = "K";
    public static final HashMap<Integer, f>[] f7;
    public static final String g0 = "PixelYDimension";
    public static final String g1 = "DigitalZoomRatio";

    @fpd({fpd.a.LIBRARY})
    public static final String g2 = "ThumbnailOrientation";
    public static final short g3 = 1;
    public static final short g4 = 0;
    public static final String g5 = "M";
    public static final HashMap<String, f>[] g7;
    public static final String h0 = "ComponentsConfiguration";
    public static final String h1 = "FocalLengthIn35mmFilm";
    public static final String h2 = "DNGVersion";
    public static final short h3 = 2;
    public static final short h4 = 1;
    public static final String h5 = "N";
    public static final HashSet<String> h7;
    public static final String i0 = "CompressedBitsPerPixel";
    public static final String i1 = "SceneCaptureType";
    public static final String i2 = "DefaultCropSize";
    public static final short i3 = 3;
    public static final short i4 = 2;
    public static final short i5 = 0;
    public static final HashMap<Integer, Integer> i7;
    public static final String j0 = "MakerNote";
    public static final String j1 = "GainControl";
    public static final String j2 = "ThumbnailImage";
    public static final short j3 = 4;
    public static final short j4 = 3;
    public static final short j5 = 1;
    public static final int j6 = 10;
    public static final Charset j7;
    public static final String k0 = "UserComment";
    public static final String k1 = "Contrast";
    public static final String k2 = "PreviewImageStart";
    public static final short k3 = 5;
    public static final short k4 = 1;
    public static final int k5 = 1;
    public static final int k6 = 4;
    public static final byte[] k7;
    public static final String l0 = "RelatedSoundFile";
    public static final String l1 = "Saturation";
    public static final String l2 = "PreviewImageLength";
    public static final short l3 = 6;
    public static final short l4 = 0;
    public static final int l5 = 2;
    public static final int l6 = 4;
    public static final byte[] l7;
    public static final String m0 = "DateTimeOriginal";
    public static final String m1 = "Sharpness";
    public static final String m2 = "AspectFrame";
    public static final short m3 = 7;
    public static final short m4 = 1;
    public static final int m5 = 6;
    public static SimpleDateFormat m6 = null;
    public static final byte m7 = -1;
    public static final String n0 = "DateTimeDigitized";
    public static final String n1 = "DeviceSettingDescription";
    public static final String n2 = "SensorBottomBorder";
    public static final short n3 = 0;
    public static final short n4 = 0;
    public static final int n5 = 7;
    public static SimpleDateFormat n6 = null;
    public static final String o0 = "OffsetTime";
    public static final String o1 = "SubjectDistanceRange";
    public static final String o2 = "SensorLeftBorder";
    public static final short o3 = 1;
    public static final short o4 = 1;
    public static final int o5 = 8;
    public static final short o6 = 18761;
    public static final byte o7 = -64;
    public static final String p0 = "OffsetTimeOriginal";
    public static final String p1 = "ImageUniqueID";
    public static final String p2 = "SensorRightBorder";
    public static final short p3 = 2;
    public static final short p4 = 2;
    public static final int p5 = 32773;
    public static final short p6 = 19789;
    public static final byte p7 = -63;
    public static final String q0 = "OffsetTimeDigitized";

    @Deprecated
    public static final String q1 = "CameraOwnerName";
    public static final String q2 = "SensorTopBorder";
    public static final short q3 = 3;

    @Deprecated
    public static final int q4 = 0;
    public static final int q5 = 34892;
    public static final byte q6 = 42;
    public static final byte q7 = -62;
    public static final String r0 = "SubSecTime";
    public static final String r1 = "CameraOwnerName";
    public static final String r2 = "ISO";
    public static final short r3 = 4;

    @Deprecated
    public static final int r4 = 1;
    public static final int r6 = 8;
    public static final byte r7 = -61;
    public static final String s0 = "SubSecTimeOriginal";
    public static final String s1 = "BodySerialNumber";
    public static final String s2 = "JpgFromRaw";
    public static final short s3 = 5;
    public static final short s4 = 0;
    public static final int s6 = 1;
    public static final byte s7 = -59;
    public static final String t0 = "SubSecTimeDigitized";
    public static final String t1 = "LensSpecification";
    public static final String t2 = "Xmp";
    public static final short t3 = 6;
    public static final short t4 = 1;
    public static final int t6 = 2;
    public static final byte t7 = -58;
    public static final String u0 = "ExposureTime";
    public static final String u1 = "LensMake";
    public static final String u2 = "NewSubfileType";
    public static final short u3 = 255;
    public static final short u4 = 0;
    public static final int u5 = 0;
    public static final int u6 = 3;
    public static final byte u7 = -57;
    public static final String v0 = "FNumber";
    public static final String v1 = "LensModel";
    public static final String v2 = "SubfileType";
    public static final short v3 = 0;
    public static final short v4 = 1;
    public static final int v5 = 1;
    public static final int v6 = 4;
    public static final byte v7 = -55;
    public static final String w0 = "ExposureProgram";
    public static final String w1 = "LensSerialNumber";
    public static final String w2 = "ExifIFDPointer";
    public static final short w3 = 1;
    public static final short w4 = 2;
    public static final int w5 = 2;
    public static final int w6 = 5;
    public static final byte w7 = -54;
    public static final String x = "ImageWidth";
    public static final String x0 = "SpectralSensitivity";
    public static final String x1 = "GPSVersionID";
    public static final String x2 = "GPSInfoIFDPointer";
    public static final short x3 = 2;
    public static final short x4 = 3;
    public static final int x5 = 6;
    public static final int x6 = 6;
    public static final byte x7 = -53;
    public static final String y = "ImageLength";

    @Deprecated
    public static final String y0 = "ISOSpeedRatings";
    public static final String y1 = "GPSLatitudeRef";
    public static final String y2 = "InteroperabilityIFDPointer";
    public static final short y3 = 3;
    public static final short y4 = 0;
    public static final int y5 = 0;
    public static final int y6 = 7;
    public static final byte y7 = -51;
    public static final String z = "BitsPerSample";
    public static final String z0 = "PhotographicSensitivity";
    public static final String z1 = "GPSLatitude";
    public static final String z2 = "SubIFDPointer";
    public static final short z3 = 4;
    public static final short z4 = 1;
    public static final int z5 = 1;
    public static final int z6 = 8;
    public static final byte z7 = -50;
    public String a;
    public FileDescriptor b;
    public AssetManager.AssetInputStream c;
    public int d;
    public boolean e;
    public final HashMap<String, d>[] f;
    public Set<Integer> g;
    public ByteOrder h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public byte[] n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean t;
    public boolean u;
    public static final String v = "ExifInterface";
    public static final boolean w = Log.isLoggable(v, 3);
    public static final List<Integer> M2 = Arrays.asList(1, 6, 3, 8);
    public static final List<Integer> N2 = Arrays.asList(2, 7, 4, 5);
    public static final int[] r5 = {8, 8, 8};
    public static final int[] s5 = {4};
    public static final int[] t5 = {8};
    public static final byte n7 = -40;
    public static final byte[] D5 = {-1, n7, -1};
    public static final byte[] G5 = {BuiltinOptions.CumsumOptions, BuiltinOptions.GeluOptions, BuiltinOptions.UnsortedSegmentSumOptions, BuiltinOptions.ReadVariableOptions};
    public static final byte[] H5 = {BuiltinOptions.HashtableImportOptions, BuiltinOptions.Rfft2dOptions, BuiltinOptions.CumsumOptions, 49};
    public static final byte[] I5 = {BuiltinOptions.BroadcastToOptions, BuiltinOptions.BatchMatMulOptions, BuiltinOptions.Rfft2dOptions, BuiltinOptions.DensifyOptions};
    public static final byte[] L5 = {BuiltinOptions.SplitVOptions, 76, BuiltinOptions.QuantizeOptions, 77, BuiltinOptions.UniqueOptions, 0};
    public static final byte[] M5 = {BuiltinOptions.SplitVOptions, 76, BuiltinOptions.QuantizeOptions, 77, BuiltinOptions.UniqueOptions, BuiltinOptions.WhereOptions, 83, 0, BuiltinOptions.RangeOptions, BuiltinOptions.RangeOptions};
    public static final byte[] S5 = {-119, BuiltinOptions.UniqueOptions, BuiltinOptions.AbsOptions, BuiltinOptions.UnidirectionalSequenceLSTMOptions, 13, 10, 26, 10};
    public static final byte[] T5 = {BuiltinOptions.BatchMatMulOptions, 88, BuiltinOptions.RangeOptions, BuiltinOptions.CumsumOptions};
    public static final byte[] U5 = {BuiltinOptions.RangeOptions, BuiltinOptions.FloorModOptions, BuiltinOptions.FillOptions, BuiltinOptions.AddNOptions};
    public static final byte[] V5 = {BuiltinOptions.RangeOptions, BuiltinOptions.BidirectionalSequenceLSTMOptions, BuiltinOptions.AbsOptions, BuiltinOptions.FillOptions};
    public static final byte[] Y5 = {BuiltinOptions.AddNOptions, BuiltinOptions.RangeOptions, BuiltinOptions.BidirectionalSequenceRNNOptions, BuiltinOptions.BidirectionalSequenceRNNOptions};
    public static final byte[] Z5 = {BuiltinOptions.ReverseSequenceOptions, BuiltinOptions.BidirectionalSequenceLSTMOptions, BuiltinOptions.SquareOptions, BuiltinOptions.UniqueOptions};
    public static final byte[] b6 = {BuiltinOptions.BidirectionalSequenceLSTMOptions, 88, BuiltinOptions.RangeOptions, BuiltinOptions.BidirectionalSequenceRNNOptions};
    public static final byte[] c6 = {-99, 1, 42};
    public static final byte[] e6 = "VP8X".getBytes(Charset.defaultCharset());
    public static final byte[] f6 = "VP8L".getBytes(Charset.defaultCharset());
    public static final byte[] g6 = "VP8 ".getBytes(Charset.defaultCharset());
    public static final byte[] h6 = "ANIM".getBytes(Charset.defaultCharset());
    public static final byte[] i6 = "ANMF".getBytes(Charset.defaultCharset());
    public static final String[] G6 = {"", "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};
    public static final int[] H6 = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    public static final byte[] I6 = {BuiltinOptions.FloorDivOptions, 83, BuiltinOptions.ZerosLikeOptions, BuiltinOptions.RangeOptions, BuiltinOptions.RangeOptions, 0, 0, 0};

    public class a extends MediaDataSource {
        public long a;
        public final /* synthetic */ i b;

        public a(i iVar) {
            this.b = iVar;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // android.media.MediaDataSource
        public long getSize() throws IOException {
            return -1L;
        }

        @Override // android.media.MediaDataSource
        public int readAt(long j, byte[] bArr, int i, int i2) throws IOException {
            if (i2 == 0) {
                return 0;
            }
            if (j < 0) {
                return -1;
            }
            try {
                long j2 = this.a;
                if (j2 != j) {
                    if (j2 >= 0 && j >= j2 + ((long) this.b.available())) {
                        return -1;
                    }
                    this.b.seek(j);
                    this.a = j;
                }
                if (i2 > this.b.available()) {
                    i2 = this.b.available();
                }
                int i3 = this.b.read(bArr, i, i2);
                if (i3 >= 0) {
                    this.a += (long) i3;
                    return i3;
                }
            } catch (IOException unused) {
            }
            this.a = -1L;
            return -1;
        }
    }

    public static class b extends InputStream implements DataInput {
        public static final ByteOrder e = ByteOrder.LITTLE_ENDIAN;
        public static final ByteOrder f = ByteOrder.BIG_ENDIAN;
        public final DataInputStream a;
        public ByteOrder b;
        public int c;
        public byte[] d;

        public b(byte[] bArr) throws IOException {
            this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.a.available();
        }

        @Override // java.io.InputStream
        public void mark(int i) {
            throw new UnsupportedOperationException("Mark is currently unsupported");
        }

        public int position() {
            return this.c;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.c++;
            return this.a.read();
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.c++;
            return this.a.readBoolean();
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            this.c++;
            int i = this.a.read();
            if (i >= 0) {
                return (byte) i;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.c += 2;
            return this.a.readChar();
        }

        @Override // java.io.DataInput
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readLong());
        }

        @Override // java.io.DataInput
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i, int i2) throws IOException {
            this.c += i2;
            this.a.readFully(bArr, i, i2);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            this.c += 4;
            int i = this.a.read();
            int i2 = this.a.read();
            int i3 = this.a.read();
            int i4 = this.a.read();
            if ((i | i2 | i3 | i4) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.b;
            if (byteOrder == e) {
                return (i4 << 24) + (i3 << 16) + (i2 << 8) + i;
            }
            if (byteOrder == f) {
                return (i << 24) + (i2 << 16) + (i3 << 8) + i4;
            }
            throw new IOException("Invalid byte order: " + this.b);
        }

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            return null;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            this.c += 8;
            int i = this.a.read();
            int i2 = this.a.read();
            int i3 = this.a.read();
            int i4 = this.a.read();
            int i5 = this.a.read();
            int i6 = this.a.read();
            int i7 = this.a.read();
            int i8 = this.a.read();
            if ((i | i2 | i3 | i4 | i5 | i6 | i7 | i8) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.b;
            if (byteOrder == e) {
                return (((long) i8) << 56) + (((long) i7) << 48) + (((long) i6) << 40) + (((long) i5) << 32) + (((long) i4) << 24) + (((long) i3) << 16) + (((long) i2) << 8) + ((long) i);
            }
            if (byteOrder == f) {
                return (((long) i) << 56) + (((long) i2) << 48) + (((long) i3) << 40) + (((long) i4) << 32) + (((long) i5) << 24) + (((long) i6) << 16) + (((long) i7) << 8) + ((long) i8);
            }
            throw new IOException("Invalid byte order: " + this.b);
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            this.c += 2;
            int i = this.a.read();
            int i2 = this.a.read();
            if ((i | i2) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.b;
            if (byteOrder == e) {
                return (short) ((i2 << 8) + i);
            }
            if (byteOrder == f) {
                return (short) ((i << 8) + i2);
            }
            throw new IOException("Invalid byte order: " + this.b);
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.c += 2;
            return this.a.readUTF();
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.c++;
            return this.a.readUnsignedByte();
        }

        public long readUnsignedInt() throws IOException {
            return ((long) readInt()) & 4294967295L;
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            this.c += 2;
            int i = this.a.read();
            int i2 = this.a.read();
            if ((i | i2) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.b;
            if (byteOrder == e) {
                return (i2 << 8) + i;
            }
            if (byteOrder == f) {
                return (i << 8) + i2;
            }
            throw new IOException("Invalid byte order: " + this.b);
        }

        @Override // java.io.InputStream
        public void reset() {
            throw new UnsupportedOperationException("Reset is currently unsupported");
        }

        public void setByteOrder(ByteOrder byteOrder) {
            this.b = byteOrder;
        }

        @Override // java.io.DataInput
        public int skipBytes(int i) throws IOException {
            throw new UnsupportedOperationException("skipBytes is currently unsupported");
        }

        public void skipFully(int i) throws IOException {
            int i2 = 0;
            while (i2 < i) {
                int i3 = i - i2;
                int iSkip = (int) this.a.skip(i3);
                if (iSkip <= 0) {
                    if (this.d == null) {
                        this.d = new byte[8192];
                    }
                    iSkip = this.a.read(this.d, 0, Math.min(8192, i3));
                    if (iSkip == -1) {
                        throw new EOFException("Reached EOF while skipping " + i + " bytes.");
                    }
                }
                i2 += iSkip;
            }
            this.c += i2;
        }

        public b(InputStream inputStream) throws IOException {
            this(inputStream, ByteOrder.BIG_ENDIAN);
        }

        public b(InputStream inputStream, ByteOrder byteOrder) throws IOException {
            this.b = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.a = dataInputStream;
            dataInputStream.mark(0);
            this.c = 0;
            this.b = byteOrder;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.a.read(bArr, i, i2);
            this.c += i3;
            return i3;
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            this.c += bArr.length;
            this.a.readFully(bArr);
        }
    }

    public static class c extends FilterOutputStream {
        public final OutputStream a;
        public ByteOrder b;

        public c(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.a = outputStream;
            this.b = byteOrder;
        }

        public void setByteOrder(ByteOrder byteOrder) {
            this.b = byteOrder;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.a.write(bArr);
        }

        public void writeByte(int i) throws IOException {
            this.a.write(i);
        }

        public void writeInt(int i) throws IOException {
            ByteOrder byteOrder = this.b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.a.write(i & 255);
                this.a.write((i >>> 8) & 255);
                this.a.write((i >>> 16) & 255);
                this.a.write((i >>> 24) & 255);
                return;
            }
            if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.a.write((i >>> 24) & 255);
                this.a.write((i >>> 16) & 255);
                this.a.write((i >>> 8) & 255);
                this.a.write(i & 255);
            }
        }

        public void writeShort(short s) throws IOException {
            ByteOrder byteOrder = this.b;
            if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
                this.a.write(s & 255);
                this.a.write((s >>> 8) & 255);
            } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
                this.a.write((s >>> 8) & 255);
                this.a.write(s & 255);
            }
        }

        public void writeUnsignedInt(long j) throws IOException {
            writeInt((int) j);
        }

        public void writeUnsignedShort(int i) throws IOException {
            writeShort((short) i);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            this.a.write(bArr, i, i2);
        }
    }

    public static class d {
        public static final long e = -1;
        public final int a;
        public final int b;
        public final long c;
        public final byte[] d;

        public d(int i, int i2, byte[] bArr) {
            this(i, i2, -1L, bArr);
        }

        public static d createByte(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new d(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(b15.j7);
            return new d(1, bytes.length, bytes);
        }

        public static d createDouble(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[b15.H6[12] * dArr.length]);
            byteBufferWrap.order(byteOrder);
            for (double d : dArr) {
                byteBufferWrap.putDouble(d);
            }
            return new d(12, dArr.length, byteBufferWrap.array());
        }

        public static d createSLong(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[b15.H6[9] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i : iArr) {
                byteBufferWrap.putInt(i);
            }
            return new d(9, iArr.length, byteBufferWrap.array());
        }

        public static d createSRational(h[] hVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[b15.H6[10] * hVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (h hVar : hVarArr) {
                byteBufferWrap.putInt((int) hVar.a);
                byteBufferWrap.putInt((int) hVar.b);
            }
            return new d(10, hVarArr.length, byteBufferWrap.array());
        }

        public static d createString(String str) {
            byte[] bytes = (str + (char) 0).getBytes(b15.j7);
            return new d(2, bytes.length, bytes);
        }

        public static d createULong(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[b15.H6[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j : jArr) {
                byteBufferWrap.putInt((int) j);
            }
            return new d(4, jArr.length, byteBufferWrap.array());
        }

        public static d createURational(h[] hVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[b15.H6[5] * hVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (h hVar : hVarArr) {
                byteBufferWrap.putInt((int) hVar.a);
                byteBufferWrap.putInt((int) hVar.b);
            }
            return new d(5, hVarArr.length, byteBufferWrap.array());
        }

        public static d createUShort(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[b15.H6[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i : iArr) {
                byteBufferWrap.putShort((short) i);
            }
            return new d(3, iArr.length, byteBufferWrap.array());
        }

        /* JADX WARN: Code duplicated, block: B:162:0x018f A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Not initialized variable reg: 5, insn: 0x0030: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:17:0x0030 */
        public Object a(ByteOrder byteOrder) throws Throwable {
            b bVar;
            InputStream inputStream;
            byte b;
            byte b2;
            int length = 0;
            InputStream inputStream2 = null;
            try {
                try {
                    bVar = new b(this.d);
                    try {
                        bVar.setByteOrder(byteOrder);
                        switch (this.a) {
                            case 1:
                            case 6:
                                byte[] bArr = this.d;
                                if (bArr.length != 1 || (b = bArr[0]) < 0 || b > 1) {
                                    String str = new String(bArr, b15.j7);
                                    try {
                                        bVar.close();
                                        break;
                                    } catch (IOException e2) {
                                        Log.e(b15.v, "IOException occurred while closing InputStream", e2);
                                    }
                                    return str;
                                }
                                String str2 = new String(new char[]{(char) (b + 48)});
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e3) {
                                    Log.e(b15.v, "IOException occurred while closing InputStream", e3);
                                }
                                return str2;
                            case 2:
                            case 7:
                                if (this.b >= b15.I6.length) {
                                    int i = 0;
                                    while (true) {
                                        byte[] bArr2 = b15.I6;
                                        if (i >= bArr2.length) {
                                            length = bArr2.length;
                                        } else if (this.d[i] == bArr2[i]) {
                                            i++;
                                        }
                                    }
                                }
                                StringBuilder sb = new StringBuilder();
                                while (length < this.b && (b2 = this.d[length]) != 0) {
                                    if (b2 >= 32) {
                                        sb.append((char) b2);
                                    } else {
                                        sb.append('?');
                                    }
                                    length++;
                                }
                                String string = sb.toString();
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e4) {
                                    Log.e(b15.v, "IOException occurred while closing InputStream", e4);
                                }
                                return string;
                            case 3:
                                int[] iArr = new int[this.b];
                                while (length < this.b) {
                                    iArr[length] = bVar.readUnsignedShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e5) {
                                    Log.e(b15.v, "IOException occurred while closing InputStream", e5);
                                }
                                return iArr;
                            case 4:
                                long[] jArr = new long[this.b];
                                while (length < this.b) {
                                    jArr[length] = bVar.readUnsignedInt();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e6) {
                                    Log.e(b15.v, "IOException occurred while closing InputStream", e6);
                                }
                                return jArr;
                            case 5:
                                h[] hVarArr = new h[this.b];
                                while (length < this.b) {
                                    hVarArr[length] = new h(bVar.readUnsignedInt(), bVar.readUnsignedInt());
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e7) {
                                    Log.e(b15.v, "IOException occurred while closing InputStream", e7);
                                }
                                return hVarArr;
                            case 8:
                                int[] iArr2 = new int[this.b];
                                while (length < this.b) {
                                    iArr2[length] = bVar.readShort();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e8) {
                                    Log.e(b15.v, "IOException occurred while closing InputStream", e8);
                                }
                                return iArr2;
                            case 9:
                                int[] iArr3 = new int[this.b];
                                while (length < this.b) {
                                    iArr3[length] = bVar.readInt();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e9) {
                                    Log.e(b15.v, "IOException occurred while closing InputStream", e9);
                                }
                                return iArr3;
                            case 10:
                                h[] hVarArr2 = new h[this.b];
                                while (length < this.b) {
                                    hVarArr2[length] = new h(bVar.readInt(), bVar.readInt());
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e10) {
                                    Log.e(b15.v, "IOException occurred while closing InputStream", e10);
                                }
                                return hVarArr2;
                            case 11:
                                double[] dArr = new double[this.b];
                                while (length < this.b) {
                                    dArr[length] = bVar.readFloat();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e11) {
                                    Log.e(b15.v, "IOException occurred while closing InputStream", e11);
                                }
                                return dArr;
                            case 12:
                                double[] dArr2 = new double[this.b];
                                while (length < this.b) {
                                    dArr2[length] = bVar.readDouble();
                                    length++;
                                }
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e12) {
                                    Log.e(b15.v, "IOException occurred while closing InputStream", e12);
                                }
                                return dArr2;
                            default:
                                try {
                                    bVar.close();
                                    break;
                                } catch (IOException e13) {
                                    Log.e(b15.v, "IOException occurred while closing InputStream", e13);
                                }
                                return null;
                        }
                    } catch (IOException e14) {
                        e = e14;
                        Log.w(b15.v, "IOException occurred during reading a value", e);
                        if (bVar != null) {
                            try {
                                bVar.close();
                            } catch (IOException e15) {
                                Log.e(b15.v, "IOException occurred while closing InputStream", e15);
                            }
                        }
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    inputStream2 = inputStream;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e16) {
                            Log.e(b15.v, "IOException occurred while closing InputStream", e16);
                        }
                    }
                    throw th;
                }
            } catch (IOException e17) {
                e = e17;
                bVar = null;
            } catch (Throwable th2) {
                th = th2;
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                throw th;
            }
        }

        public double getDoubleValue(ByteOrder byteOrder) throws Throwable {
            Object objA = a(byteOrder);
            if (objA == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objA instanceof String) {
                return Double.parseDouble((String) objA);
            }
            if (objA instanceof long[]) {
                long[] jArr = (long[]) objA;
                if (jArr.length == 1) {
                    return jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objA instanceof int[]) {
                int[] iArr = (int[]) objA;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objA instanceof double[]) {
                double[] dArr = (double[]) objA;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objA instanceof h[])) {
                throw new NumberFormatException("Couldn't find a double value");
            }
            h[] hVarArr = (h[]) objA;
            if (hVarArr.length == 1) {
                return hVarArr[0].calculate();
            }
            throw new NumberFormatException("There are more than one component");
        }

        public int getIntValue(ByteOrder byteOrder) throws Throwable {
            Object objA = a(byteOrder);
            if (objA == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objA instanceof String) {
                return Integer.parseInt((String) objA);
            }
            if (objA instanceof long[]) {
                long[] jArr = (long[]) objA;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (!(objA instanceof int[])) {
                throw new NumberFormatException("Couldn't find a integer value");
            }
            int[] iArr = (int[]) objA;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }

        public String getStringValue(ByteOrder byteOrder) throws Throwable {
            Object objA = a(byteOrder);
            if (objA == null) {
                return null;
            }
            if (objA instanceof String) {
                return (String) objA;
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            if (objA instanceof long[]) {
                long[] jArr = (long[]) objA;
                while (i < jArr.length) {
                    sb.append(jArr[i]);
                    i++;
                    if (i != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objA instanceof int[]) {
                int[] iArr = (int[]) objA;
                while (i < iArr.length) {
                    sb.append(iArr[i]);
                    i++;
                    if (i != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objA instanceof double[]) {
                double[] dArr = (double[]) objA;
                while (i < dArr.length) {
                    sb.append(dArr[i]);
                    i++;
                    if (i != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (!(objA instanceof h[])) {
                return null;
            }
            h[] hVarArr = (h[]) objA;
            while (i < hVarArr.length) {
                sb.append(hVarArr[i].a);
                sb.append(tqh.j);
                sb.append(hVarArr[i].b);
                i++;
                if (i != hVarArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }

        public int size() {
            return b15.H6[this.a] * this.b;
        }

        public String toString() {
            return wja.c + b15.G6[this.a] + ", data length:" + this.d.length + wja.d;
        }

        public d(int i, int i2, long j, byte[] bArr) {
            this.a = i;
            this.b = i2;
            this.c = j;
            this.d = bArr;
        }

        public static d createDouble(double d, ByteOrder byteOrder) {
            return createDouble(new double[]{d}, byteOrder);
        }

        public static d createSLong(int i, ByteOrder byteOrder) {
            return createSLong(new int[]{i}, byteOrder);
        }

        public static d createULong(long j, ByteOrder byteOrder) {
            return createULong(new long[]{j}, byteOrder);
        }

        public static d createUShort(int i, ByteOrder byteOrder) {
            return createUShort(new int[]{i}, byteOrder);
        }

        public static d createSRational(h hVar, ByteOrder byteOrder) {
            return createSRational(new h[]{hVar}, byteOrder);
        }

        public static d createURational(h hVar, ByteOrder byteOrder) {
            return createURational(new h[]{hVar}, byteOrder);
        }
    }

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface g {
    }

    public static class h {
        public final long a;
        public final long b;

        public h(double d) {
            this((long) (d * 10000.0d), 10000L);
        }

        public double calculate() {
            return this.a / this.b;
        }

        public String toString() {
            return this.a + rc4.b + this.b;
        }

        public h(long j, long j2) {
            if (j2 == 0) {
                this.a = 0L;
                this.b = 1L;
            } else {
                this.a = j;
                this.b = j2;
            }
        }
    }

    static {
        f[] fVarArr = {new f(u2, 254, 4), new f(v2, 255, 4), new f(x, 256, 3, 4), new f(y, 257, 3, 4), new f(z, 258, 3), new f(A, 259, 3), new f(B, 262, 3), new f(V, 270, 2), new f(W, 271, 2), new f(X, 272, 2), new f(K, 273, 3, 4), new f(C, 274, 3), new f(D, MediaPlayer.Event.ESDeleted, 3), new f(L, MediaPlayer.Event.ESSelected, 3, 4), new f(M, 279, 3, 4), new f(H, 282, 5), new f(I, 283, 5), new f(E, 284, 3), new f(J, 296, 3), new f(P, 301, 3), new f(Y, 305, 2), new f(U, 306, 2), new f(Z, 315, 2), new f(Q, svg.a.s, 5), new f(R, 319, 5), new f(z2, 330, 4), new f(N, 513, 4), new f(O, 514, 4), new f(S, 529, 5), new f(F, 530, 3), new f(G, 531, 3), new f(T, 532, 5), new f(a0, 33432, 2), new f(w2, 34665, 4), new f(x2, 34853, 4), new f(q2, 4, 4), new f(o2, 5, 4), new f(n2, 6, 4), new f(p2, 7, 4), new f(r2, 23, 3), new f(s2, 46, 7), new f(t2, 700, 1)};
        J6 = fVarArr;
        f[] fVarArr2 = {new f(u0, 33434, 5), new f(v0, 33437, 5), new f(w0, 34850, 3), new f(x0, 34852, 2), new f(z0, 34855, 3), new f(A0, 34856, 7), new f(B0, 34864, 3), new f(C0, 34865, 4), new f(D0, 34866, 4), new f(E0, 34867, 4), new f(F0, 34868, 4), new f(G0, 34869, 4), new f(b0, CpioConstants.C_ISNWK, 2), new f(m0, 36867, 2), new f(n0, 36868, 2), new f(o0, 36880, 2), new f(p0, 36881, 2), new f(q0, 36882, 2), new f(h0, 37121, 7), new f(i0, 37122, 5), new f(H0, 37377, 10), new f(I0, 37378, 5), new f(J0, 37379, 10), new f(K0, 37380, 10), new f(L0, 37381, 5), new f(M0, 37382, 5), new f(N0, 37383, 3), new f(O0, 37384, 3), new f(P0, 37385, 3), new f(R0, 37386, 5), new f(Q0, 37396, 3), new f(j0, 37500, 7), new f(k0, 37510, 7), new f(r0, 37520, 2), new f(s0, 37521, 2), new f(t0, 37522, 2), new f(c0, 40960, 7), new f(d0, 40961, 3), new f(f0, 40962, 3, 4), new f(g0, 40963, 3, 4), new f(l0, 40964, 2), new f(y2, 40965, 4), new f(S0, 41483, 5), new f(T0, 41484, 7), new f(U0, 41486, 5), new f(V0, 41487, 5), new f(W0, 41488, 3), new f(X0, 41492, 3), new f(Y0, 41493, 5), new f(Z0, 41495, 3), new f(a1, 41728, 7), new f(b1, 41729, 7), new f(c1, 41730, 7), new f(d1, 41985, 3), new f(e1, 41986, 3), new f(f1, 41987, 3), new f(g1, 41988, 5), new f(h1, 41989, 3), new f(i1, 41990, 3), new f(j1, 41991, 3), new f(k1, 41992, 3), new f(l1, 41993, 3), new f(m1, 41994, 3), new f(n1, 41995, 7), new f(o1, 41996, 3), new f(p1, 42016, 2), new f("CameraOwnerName", 42032, 2), new f(s1, 42033, 2), new f(t1, 42034, 5), new f(u1, 42035, 2), new f(v1, 42036, 2), new f(e0, 42240, 5), new f(h2, 50706, 1), new f(i2, 50720, 3, 4)};
        K6 = fVarArr2;
        f[] fVarArr3 = {new f(x1, 0, 1), new f(y1, 1, 2), new f(z1, 2, 5, 10), new f(A1, 3, 2), new f(B1, 4, 5, 10), new f(C1, 5, 1), new f(D1, 6, 5), new f(E1, 7, 5), new f(F1, 8, 2), new f(G1, 9, 2), new f(H1, 10, 2), new f(I1, 11, 5), new f(J1, 12, 2), new f(K1, 13, 5), new f(L1, 14, 2), new f(M1, 15, 5), new f(N1, 16, 2), new f(O1, 17, 5), new f(P1, 18, 2), new f(Q1, 19, 2), new f(R1, 20, 5), new f(S1, 21, 2), new f(T1, 22, 5), new f(U1, 23, 2), new f(V1, 24, 5), new f(W1, 25, 2), new f(X1, 26, 5), new f(Y1, 27, 7), new f(Z1, 28, 7), new f(a2, 29, 2), new f(b2, 30, 3), new f(c2, 31, 5)};
        L6 = fVarArr3;
        f[] fVarArr4 = {new f(d2, 1, 2)};
        M6 = fVarArr4;
        f[] fVarArr5 = {new f(u2, 254, 4), new f(v2, 255, 4), new f(f2, 256, 3, 4), new f(e2, 257, 3, 4), new f(z, 258, 3), new f(A, 259, 3), new f(B, 262, 3), new f(V, 270, 2), new f(W, 271, 2), new f(X, 272, 2), new f(K, 273, 3, 4), new f(g2, 274, 3), new f(D, MediaPlayer.Event.ESDeleted, 3), new f(L, MediaPlayer.Event.ESSelected, 3, 4), new f(M, 279, 3, 4), new f(H, 282, 5), new f(I, 283, 5), new f(E, 284, 3), new f(J, 296, 3), new f(P, 301, 3), new f(Y, 305, 2), new f(U, 306, 2), new f(Z, 315, 2), new f(Q, svg.a.s, 5), new f(R, 319, 5), new f(z2, 330, 4), new f(N, 513, 4), new f(O, 514, 4), new f(S, 529, 5), new f(F, 530, 3), new f(G, 531, 3), new f(T, 532, 5), new f(a0, 33432, 2), new f(w2, 34665, 4), new f(x2, 34853, 4), new f(h2, 50706, 1), new f(i2, 50720, 3, 4)};
        N6 = fVarArr5;
        O6 = new f(K, 273, 3);
        f[] fVarArr6 = {new f(j2, 256, 7), new f(A2, 8224, 4), new f(B2, 8256, 4)};
        P6 = fVarArr6;
        f[] fVarArr7 = {new f(k2, 257, 4), new f(l2, 258, 4)};
        Q6 = fVarArr7;
        f[] fVarArr8 = {new f(m2, 4371, 3)};
        R6 = fVarArr8;
        f[] fVarArr9 = {new f(d0, 55, 3)};
        S6 = fVarArr9;
        f[][] fVarArr10 = {fVarArr, fVarArr2, fVarArr3, fVarArr4, fVarArr5, fVarArr, fVarArr6, fVarArr7, fVarArr8, fVarArr9};
        d7 = fVarArr10;
        e7 = new f[]{new f(z2, 330, 4), new f(w2, 34665, 4), new f(x2, 34853, 4), new f(y2, 40965, 4), new f(A2, 8224, 1), new f(B2, 8256, 1)};
        f7 = new HashMap[fVarArr10.length];
        g7 = new HashMap[fVarArr10.length];
        h7 = new HashSet<>(Arrays.asList(v0, g1, u0, M0, E1));
        i7 = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        j7 = charsetForName;
        k7 = lq3.h.getBytes(charsetForName);
        l7 = "http://ns.adobe.com/xap/1.0/\u0000".getBytes(charsetForName);
        Locale locale = Locale.US;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", locale);
        m6 = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(s7h.a));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", locale);
        n6 = simpleDateFormat2;
        simpleDateFormat2.setTimeZone(TimeZone.getTimeZone(s7h.a));
        int i8 = 0;
        while (true) {
            f[][] fVarArr11 = d7;
            if (i8 >= fVarArr11.length) {
                HashMap<Integer, Integer> map = i7;
                f[] fVarArr12 = e7;
                map.put(Integer.valueOf(fVarArr12[0].a), 5);
                map.put(Integer.valueOf(fVarArr12[1].a), 1);
                map.put(Integer.valueOf(fVarArr12[2].a), 2);
                map.put(Integer.valueOf(fVarArr12[3].a), 3);
                map.put(Integer.valueOf(fVarArr12[4].a), 7);
                map.put(Integer.valueOf(fVarArr12[5].a), 8);
                U7 = Pattern.compile(".*[1-9].*");
                V7 = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
                W7 = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                X7 = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
                return;
            }
            f7[i8] = new HashMap<>();
            g7[i8] = new HashMap<>();
            for (f fVar : fVarArr11[i8]) {
                f7[i8].put(Integer.valueOf(fVar.a), fVar);
                g7[i8].put(fVar.b, fVar);
            }
            i8++;
        }
    }

    public b15(@kya File file) throws Throwable {
        f[][] fVarArr = d7;
        this.f = new HashMap[fVarArr.length];
        this.g = new HashSet(fVarArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        if (file == null) {
            throw new NullPointerException("file cannot be null");
        }
        initForFilename(file.getAbsolutePath());
    }

    private void addDefaultValuesForCompatibility() {
        String attribute = getAttribute(m0);
        if (attribute != null && getAttribute(U) == null) {
            this.f[0].put(U, d.createString(attribute));
        }
        if (getAttribute(x) == null) {
            this.f[0].put(x, d.createULong(0L, this.h));
        }
        if (getAttribute(y) == null) {
            this.f[0].put(y, d.createULong(0L, this.h));
        }
        if (getAttribute(C) == null) {
            this.f[0].put(C, d.createULong(0L, this.h));
        }
        if (getAttribute(O0) == null) {
            this.f[1].put(O0, d.createULong(0L, this.h));
        }
    }

    private String convertDecimalDegree(double d8) {
        long j = (long) d8;
        double d9 = d8 - j;
        long j8 = (long) (d9 * 60.0d);
        return j + "/1," + j8 + "/1," + Math.round((d9 - (j8 / 60.0d)) * 3600.0d * 1.0E7d) + "/10000000";
    }

    private static double convertRationalLatLonToDouble(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split(rc4.b, -1);
            double d8 = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split(rc4.b, -1);
            double d9 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split(rc4.b, -1);
            double d10 = d8 + (d9 / 60.0d) + ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d);
            if (!str2.equals(R4) && !str2.equals(T4)) {
                if (!str2.equals("N") && !str2.equals(S4)) {
                    throw new IllegalArgumentException();
                }
                return d10;
            }
            return -d10;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            throw new IllegalArgumentException();
        }
    }

    private void copyChunksUpToGivenChunkType(b bVar, c cVar, byte[] bArr, byte[] bArr2) throws IOException {
        String str;
        while (true) {
            byte[] bArr3 = new byte[4];
            if (bVar.read(bArr3) != 4) {
                StringBuilder sb = new StringBuilder();
                sb.append("Encountered invalid length while copying WebP chunks up tochunk type ");
                Charset charset = j7;
                sb.append(new String(bArr, charset));
                if (bArr2 == null) {
                    str = "";
                } else {
                    str = " or " + new String(bArr2, charset);
                }
                sb.append(str);
                throw new IOException(sb.toString());
            }
            copyWebPChunk(bVar, cVar, bArr3);
            if (Arrays.equals(bArr3, bArr)) {
                return;
            }
            if (bArr2 != null && Arrays.equals(bArr3, bArr2)) {
                return;
            }
        }
    }

    private void copyWebPChunk(b bVar, c cVar, byte[] bArr) throws IOException {
        int i8 = bVar.readInt();
        cVar.write(bArr);
        cVar.writeInt(i8);
        if (i8 % 2 == 1) {
            i8++;
        }
        d15.f(bVar, cVar, i8);
    }

    @l1b
    private d getExifAttribute(@kya String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if (y0.equals(str)) {
            str = z0;
        }
        for (int i8 = 0; i8 < d7.length; i8++) {
            d dVar = this.f[i8].get(str);
            if (dVar != null) {
                return dVar;
            }
        }
        return null;
    }

    private void getHeifAttributes(i iVar) throws IOException {
        String strExtractMetadata;
        String strExtractMetadata2;
        String strExtractMetadata3;
        int i8;
        if (Build.VERSION.SDK_INT < 28) {
            throw new UnsupportedOperationException("Reading EXIF from HEIF files is supported from SDK 28 and above");
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                d15.b.a(mediaMetadataRetriever, new a(iVar));
                String strExtractMetadata4 = mediaMetadataRetriever.extractMetadata(33);
                String strExtractMetadata5 = mediaMetadataRetriever.extractMetadata(34);
                String strExtractMetadata6 = mediaMetadataRetriever.extractMetadata(26);
                String strExtractMetadata7 = mediaMetadataRetriever.extractMetadata(17);
                if ("yes".equals(strExtractMetadata6)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(29);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(30);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(31);
                } else if ("yes".equals(strExtractMetadata7)) {
                    strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
                } else {
                    strExtractMetadata = null;
                    strExtractMetadata2 = null;
                    strExtractMetadata3 = null;
                }
                if (strExtractMetadata != null) {
                    this.f[0].put(x, d.createUShort(Integer.parseInt(strExtractMetadata), this.h));
                }
                if (strExtractMetadata2 != null) {
                    this.f[0].put(y, d.createUShort(Integer.parseInt(strExtractMetadata2), this.h));
                }
                if (strExtractMetadata3 != null) {
                    int i9 = Integer.parseInt(strExtractMetadata3);
                    if (i9 == 90) {
                        i8 = 6;
                    } else if (i9 != 180) {
                        i8 = i9 != 270 ? 1 : 8;
                    } else {
                        i8 = 3;
                    }
                    this.f[0].put(C, d.createUShort(i8, this.h));
                }
                if (strExtractMetadata4 != null && strExtractMetadata5 != null) {
                    int i10 = Integer.parseInt(strExtractMetadata4);
                    int i11 = Integer.parseInt(strExtractMetadata5);
                    if (i11 <= 6) {
                        throw new IOException("Invalid exif length");
                    }
                    iVar.seek(i10);
                    byte[] bArr = new byte[6];
                    if (iVar.read(bArr) != 6) {
                        throw new IOException("Can't read identifier");
                    }
                    int i12 = i10 + 6;
                    int i13 = i11 - 6;
                    if (!Arrays.equals(bArr, k7)) {
                        throw new IOException("Invalid identifier");
                    }
                    byte[] bArr2 = new byte[i13];
                    if (iVar.read(bArr2) != i13) {
                        throw new IOException("Can't read exif");
                    }
                    this.p = i12;
                    readExifSegment(bArr2, 0);
                }
                if (w) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("Heif meta: ");
                    sb.append(strExtractMetadata);
                    sb.append("x");
                    sb.append(strExtractMetadata2);
                    sb.append(", rotation ");
                    sb.append(strExtractMetadata3);
                }
                mediaMetadataRetriever.release();
            } catch (RuntimeException unused) {
                throw new UnsupportedOperationException("Failed to read EXIF from HEIF file. Given stream is either malformed or unsupported.");
            }
        } catch (Throwable th) {
            mediaMetadataRetriever.release();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009e A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:61:0x015b A[LOOP:0: B:10:0x002e->B:61:0x015b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:79:0x0161 A[SYNTHETIC] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1095)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    private void getJpegAttributes(b15.b r20, int r21, int r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b15.getJpegAttributes(b15$b, int, int):void");
    }

    private int getMimeType(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (isJpegFormat(bArr)) {
            return 4;
        }
        if (isRafFormat(bArr)) {
            return 9;
        }
        if (isHeifFormat(bArr)) {
            return 12;
        }
        if (isOrfFormat(bArr)) {
            return 7;
        }
        if (isRw2Format(bArr)) {
            return 10;
        }
        if (isPngFormat(bArr)) {
            return 13;
        }
        return isWebpFormat(bArr) ? 14 : 0;
    }

    private void getOrfAttributes(i iVar) throws Throwable {
        int i8;
        int i9;
        getRawAttributes(iVar);
        d dVar = this.f[1].get(j0);
        if (dVar != null) {
            i iVar2 = new i(dVar.d);
            iVar2.setByteOrder(this.h);
            byte[] bArr = L5;
            byte[] bArr2 = new byte[bArr.length];
            iVar2.readFully(bArr2);
            iVar2.seek(0L);
            byte[] bArr3 = M5;
            byte[] bArr4 = new byte[bArr3.length];
            iVar2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                iVar2.seek(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                iVar2.seek(12L);
            }
            readImageFileDirectory(iVar2, 6);
            d dVar2 = this.f[7].get(k2);
            d dVar3 = this.f[7].get(l2);
            if (dVar2 != null && dVar3 != null) {
                this.f[5].put(N, dVar2);
                this.f[5].put(O, dVar3);
            }
            d dVar4 = this.f[8].get(m2);
            if (dVar4 != null) {
                int[] iArr = (int[]) dVar4.a(this.h);
                if (iArr == null || iArr.length != 4) {
                    Log.w(v, "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                int i10 = iArr[2];
                int i11 = iArr[0];
                if (i10 <= i11 || (i8 = iArr[3]) <= (i9 = iArr[1])) {
                    return;
                }
                int i12 = (i10 - i11) + 1;
                int i13 = (i8 - i9) + 1;
                if (i12 < i13) {
                    int i14 = i12 + i13;
                    i13 = i14 - i13;
                    i12 = i14 - i13;
                }
                d dVarCreateUShort = d.createUShort(i12, this.h);
                d dVarCreateUShort2 = d.createUShort(i13, this.h);
                this.f[0].put(x, dVarCreateUShort);
                this.f[0].put(y, dVarCreateUShort2);
            }
        }
    }

    private void getPngAttributes(b bVar) throws Throwable {
        if (w) {
            StringBuilder sb = new StringBuilder();
            sb.append("getPngAttributes starting with: ");
            sb.append(bVar);
        }
        bVar.setByteOrder(ByteOrder.BIG_ENDIAN);
        byte[] bArr = S5;
        bVar.skipFully(bArr.length);
        int length = bArr.length;
        while (true) {
            try {
                int i8 = bVar.readInt();
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing PNG chunktype");
                }
                int i9 = length + 8;
                if (i9 == 16 && !Arrays.equals(bArr2, U5)) {
                    throw new IOException("Encountered invalid PNG file--IHDR chunk should appearas the first chunk");
                }
                if (Arrays.equals(bArr2, V5)) {
                    return;
                }
                if (Arrays.equals(bArr2, T5)) {
                    byte[] bArr3 = new byte[i8];
                    if (bVar.read(bArr3) != i8) {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + d15.a(bArr2));
                    }
                    int i10 = bVar.readInt();
                    CRC32 crc32 = new CRC32();
                    crc32.update(bArr2);
                    crc32.update(bArr3);
                    if (((int) crc32.getValue()) == i10) {
                        this.p = i9;
                        readExifSegment(bArr3, 0);
                        validateImages();
                        setThumbnailData(new b(bArr3));
                        return;
                    }
                    throw new IOException("Encountered invalid CRC value for PNG-EXIF chunk.\n recorded CRC value: " + i10 + ", calculated CRC value: " + crc32.getValue());
                }
                int i11 = i8 + 4;
                bVar.skipFully(i11);
                length = i9 + i11;
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt PNG file.");
            }
        }
    }

    private void getRafAttributes(b bVar) throws Throwable {
        boolean z8 = w;
        if (z8) {
            StringBuilder sb = new StringBuilder();
            sb.append("getRafAttributes starting with: ");
            sb.append(bVar);
        }
        bVar.skipFully(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        byte[] bArr3 = new byte[4];
        bVar.read(bArr);
        bVar.read(bArr2);
        bVar.read(bArr3);
        int i8 = ByteBuffer.wrap(bArr).getInt();
        int i9 = ByteBuffer.wrap(bArr2).getInt();
        int i10 = ByteBuffer.wrap(bArr3).getInt();
        byte[] bArr4 = new byte[i9];
        bVar.skipFully(i8 - bVar.position());
        bVar.read(bArr4);
        getJpegAttributes(new b(bArr4), i8, 5);
        bVar.skipFully(i10 - bVar.position());
        bVar.setByteOrder(ByteOrder.BIG_ENDIAN);
        int i11 = bVar.readInt();
        if (z8) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("numberOfDirectoryEntry: ");
            sb2.append(i11);
        }
        for (int i12 = 0; i12 < i11; i12++) {
            int unsignedShort = bVar.readUnsignedShort();
            int unsignedShort2 = bVar.readUnsignedShort();
            if (unsignedShort == O6.a) {
                short s = bVar.readShort();
                short s8 = bVar.readShort();
                d dVarCreateUShort = d.createUShort(s, this.h);
                d dVarCreateUShort2 = d.createUShort(s8, this.h);
                this.f[0].put(y, dVarCreateUShort);
                this.f[0].put(x, dVarCreateUShort2);
                if (w) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("Updated to length: ");
                    sb3.append((int) s);
                    sb3.append(", width: ");
                    sb3.append((int) s8);
                    return;
                }
                return;
            }
            bVar.skipFully(unsignedShort2);
        }
    }

    private void getRawAttributes(i iVar) throws Throwable {
        d dVar;
        parseTiffHeaders(iVar);
        readImageFileDirectory(iVar, 0);
        updateImageSizeValues(iVar, 0);
        updateImageSizeValues(iVar, 5);
        updateImageSizeValues(iVar, 4);
        validateImages();
        if (this.d != 8 || (dVar = this.f[1].get(j0)) == null) {
            return;
        }
        i iVar2 = new i(dVar.d);
        iVar2.setByteOrder(this.h);
        iVar2.skipFully(6);
        readImageFileDirectory(iVar2, 9);
        d dVar2 = this.f[9].get(d0);
        if (dVar2 != null) {
            this.f[1].put(d0, dVar2);
        }
    }

    private void getRw2Attributes(i iVar) throws Throwable {
        if (w) {
            StringBuilder sb = new StringBuilder();
            sb.append("getRw2Attributes starting with: ");
            sb.append(iVar);
        }
        getRawAttributes(iVar);
        d dVar = this.f[0].get(s2);
        if (dVar != null) {
            getJpegAttributes(new b(dVar.d), (int) dVar.c, 5);
        }
        d dVar2 = this.f[0].get(r2);
        d dVar3 = this.f[1].get(z0);
        if (dVar2 == null || dVar3 != null) {
            return;
        }
        this.f[1].put(z0, dVar2);
    }

    private void getStandaloneAttributes(i iVar) throws IOException {
        byte[] bArr = k7;
        iVar.skipFully(bArr.length);
        byte[] bArr2 = new byte[iVar.available()];
        iVar.readFully(bArr2);
        this.p = bArr.length;
        readExifSegment(bArr2, 0);
    }

    private void getWebpAttributes(b bVar) throws Throwable {
        if (w) {
            StringBuilder sb = new StringBuilder();
            sb.append("getWebpAttributes starting with: ");
            sb.append(bVar);
        }
        bVar.setByteOrder(ByteOrder.LITTLE_ENDIAN);
        bVar.skipFully(Y5.length);
        int i8 = bVar.readInt() + 8;
        byte[] bArr = Z5;
        bVar.skipFully(bArr.length);
        int length = bArr.length + 8;
        while (true) {
            try {
                byte[] bArr2 = new byte[4];
                if (bVar.read(bArr2) != 4) {
                    throw new IOException("Encountered invalid length while parsing WebP chunktype");
                }
                int i9 = bVar.readInt();
                int i10 = length + 8;
                if (Arrays.equals(b6, bArr2)) {
                    byte[] bArr3 = new byte[i9];
                    if (bVar.read(bArr3) == i9) {
                        this.p = i10;
                        readExifSegment(bArr3, 0);
                        setThumbnailData(new b(bArr3));
                        return;
                    } else {
                        throw new IOException("Failed to read given length for given PNG chunk type: " + d15.a(bArr2));
                    }
                }
                if (i9 % 2 == 1) {
                    i9++;
                }
                length = i10 + i9;
                if (length == i8) {
                    return;
                }
                if (length > i8) {
                    throw new IOException("Encountered WebP file with invalid chunk size");
                }
                bVar.skipFully(i9);
            } catch (EOFException unused) {
                throw new IOException("Encountered corrupt WebP file.");
            }
        }
    }

    private static Pair<Integer, Integer> guessDataFormat(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair<Integer, Integer> pairGuessDataFormat = guessDataFormat(strArrSplit[0]);
            if (((Integer) pairGuessDataFormat.first).intValue() == 2) {
                return pairGuessDataFormat;
            }
            for (int i8 = 1; i8 < strArrSplit.length; i8++) {
                Pair<Integer, Integer> pairGuessDataFormat2 = guessDataFormat(strArrSplit[i8]);
                int iIntValue = (((Integer) pairGuessDataFormat2.first).equals(pairGuessDataFormat.first) || ((Integer) pairGuessDataFormat2.second).equals(pairGuessDataFormat.first)) ? ((Integer) pairGuessDataFormat.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairGuessDataFormat.second).intValue() == -1 || !(((Integer) pairGuessDataFormat2.first).equals(pairGuessDataFormat.second) || ((Integer) pairGuessDataFormat2.second).equals(pairGuessDataFormat.second))) ? -1 : ((Integer) pairGuessDataFormat.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (iIntValue == -1) {
                    pairGuessDataFormat = new Pair<>(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairGuessDataFormat = new Pair<>(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairGuessDataFormat;
        }
        if (!str.contains(rc4.b)) {
            try {
                try {
                    long j = Long.parseLong(str);
                    if (j < 0 || j > WebSocketProtocol.PAYLOAD_SHORT_MAX) {
                        return j < 0 ? new Pair<>(9, -1) : new Pair<>(4, -1);
                    }
                    return new Pair<>(3, 4);
                } catch (NumberFormatException unused) {
                    return new Pair<>(2, -1);
                }
            } catch (NumberFormatException unused2) {
                Double.parseDouble(str);
                return new Pair<>(12, -1);
            }
        }
        String[] strArrSplit2 = str.split(rc4.b, -1);
        if (strArrSplit2.length == 2) {
            try {
                long j8 = (long) Double.parseDouble(strArrSplit2[0]);
                long j9 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j8 >= 0 && j9 >= 0) {
                    if (j8 <= 2147483647L && j9 <= 2147483647L) {
                        return new Pair<>(10, 5);
                    }
                    return new Pair<>(5, -1);
                }
                return new Pair<>(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair<>(2, -1);
    }

    private void handleThumbnailFromJfif(b bVar, HashMap map) throws Throwable {
        d dVar = (d) map.get(N);
        d dVar2 = (d) map.get(O);
        if (dVar == null || dVar2 == null) {
            return;
        }
        int intValue = dVar.getIntValue(this.h);
        int intValue2 = dVar2.getIntValue(this.h);
        if (this.d == 7) {
            intValue += this.q;
        }
        if (intValue > 0 && intValue2 > 0) {
            this.i = true;
            if (this.a == null && this.c == null && this.b == null) {
                byte[] bArr = new byte[intValue2];
                bVar.skip(intValue);
                bVar.read(bArr);
                this.n = bArr;
            }
            this.l = intValue;
            this.m = intValue2;
        }
        if (w) {
            StringBuilder sb = new StringBuilder();
            sb.append("Setting thumbnail attributes with offset: ");
            sb.append(intValue);
            sb.append(", length: ");
            sb.append(intValue2);
        }
    }

    private void handleThumbnailFromStrips(b bVar, HashMap map) throws IOException {
        d dVar = (d) map.get(K);
        d dVar2 = (d) map.get(M);
        if (dVar == null || dVar2 == null) {
            return;
        }
        long[] jArrD = d15.d(dVar.a(this.h));
        long[] jArrD2 = d15.d(dVar2.a(this.h));
        if (jArrD == null || jArrD.length == 0) {
            Log.w(v, "stripOffsets should not be null or have zero length.");
            return;
        }
        if (jArrD2 == null || jArrD2.length == 0) {
            Log.w(v, "stripByteCounts should not be null or have zero length.");
            return;
        }
        if (jArrD.length != jArrD2.length) {
            Log.w(v, "stripOffsets and stripByteCounts should have same length.");
            return;
        }
        long j = 0;
        for (long j8 : jArrD2) {
            j += j8;
        }
        int i8 = (int) j;
        byte[] bArr = new byte[i8];
        this.k = true;
        this.j = true;
        this.i = true;
        int i9 = 0;
        int i10 = 0;
        for (int i11 = 0; i11 < jArrD.length; i11++) {
            int i12 = (int) jArrD[i11];
            int i13 = (int) jArrD2[i11];
            if (i11 < jArrD.length - 1 && i12 + i13 != jArrD[i11 + 1]) {
                this.k = false;
            }
            int i14 = i12 - i9;
            if (i14 < 0) {
                return;
            }
            long j9 = i14;
            if (bVar.skip(j9) != j9) {
                StringBuilder sb = new StringBuilder();
                sb.append("Failed to skip ");
                sb.append(i14);
                sb.append(" bytes.");
                return;
            }
            int i15 = i9 + i14;
            byte[] bArr2 = new byte[i13];
            if (bVar.read(bArr2) != i13) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Failed to read ");
                sb2.append(i13);
                sb2.append(" bytes.");
                return;
            }
            i9 = i15 + i13;
            System.arraycopy(bArr2, 0, bArr, i10, i13);
            i10 += i13;
        }
        this.n = bArr;
        if (this.k) {
            this.l = (int) jArrD[0];
            this.m = i8;
        }
    }

    private void initForFilename(String str) throws Throwable {
        if (str == null) {
            throw new NullPointerException("filename cannot be null");
        }
        FileInputStream fileInputStream = null;
        this.c = null;
        this.a = str;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(str);
            try {
                if (isSeekableFD(fileInputStream2.getFD())) {
                    this.b = fileInputStream2.getFD();
                } else {
                    this.b = null;
                }
                loadAttributes(fileInputStream2);
                d15.c(fileInputStream2);
            } catch (Throwable th) {
                th = th;
                fileInputStream = fileInputStream2;
                d15.c(fileInputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean isExifDataOnly(BufferedInputStream bufferedInputStream) throws IOException {
        byte[] bArr = k7;
        bufferedInputStream.mark(bArr.length);
        byte[] bArr2 = new byte[bArr.length];
        bufferedInputStream.read(bArr2);
        bufferedInputStream.reset();
        int i8 = 0;
        while (true) {
            byte[] bArr3 = k7;
            if (i8 >= bArr3.length) {
                return true;
            }
            if (bArr2[i8] != bArr3[i8]) {
                return false;
            }
            i8++;
        }
    }

    private boolean isHeifFormat(byte[] bArr) throws Throwable {
        long j;
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                long length = bVar2.readInt();
                byte[] bArr2 = new byte[4];
                bVar2.read(bArr2);
                if (!Arrays.equals(bArr2, G5)) {
                    bVar2.close();
                    return false;
                }
                if (length == 1) {
                    length = bVar2.readLong();
                    j = 16;
                    if (length < 16) {
                        bVar2.close();
                        return false;
                    }
                } else {
                    j = 8;
                }
                if (length > bArr.length) {
                    length = bArr.length;
                }
                long j8 = length - j;
                if (j8 < 8) {
                    bVar2.close();
                    return false;
                }
                byte[] bArr3 = new byte[4];
                boolean z8 = false;
                boolean z9 = false;
                for (long j9 = 0; j9 < j8 / 4; j9++) {
                    if (bVar2.read(bArr3) != 4) {
                        bVar2.close();
                        return false;
                    }
                    if (j9 != 1) {
                        if (Arrays.equals(bArr3, H5)) {
                            z8 = true;
                        } else if (Arrays.equals(bArr3, I5)) {
                            z9 = true;
                        }
                        if (z8 && z9) {
                            bVar2.close();
                            return true;
                        }
                    }
                }
                bVar2.close();
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
            } catch (Throwable th) {
                th = th;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
        return false;
    }

    private static boolean isJpegFormat(byte[] bArr) throws IOException {
        int i8 = 0;
        while (true) {
            byte[] bArr2 = D5;
            if (i8 >= bArr2.length) {
                return true;
            }
            if (bArr[i8] != bArr2[i8]) {
                return false;
            }
            i8++;
        }
    }

    private boolean isOrfFormat(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrder = readByteOrder(bVar2);
                this.h = byteOrder;
                bVar2.setByteOrder(byteOrder);
                short s = bVar2.readShort();
                boolean z8 = s == 20306 || s == 21330;
                bVar2.close();
                return z8;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private boolean isPngFormat(byte[] bArr) throws IOException {
        int i8 = 0;
        while (true) {
            byte[] bArr2 = S5;
            if (i8 >= bArr2.length) {
                return true;
            }
            if (bArr[i8] != bArr2[i8]) {
                return false;
            }
            i8++;
        }
    }

    private boolean isRafFormat(byte[] bArr) throws IOException {
        byte[] bytes = E5.getBytes(Charset.defaultCharset());
        for (int i8 = 0; i8 < bytes.length; i8++) {
            if (bArr[i8] != bytes[i8]) {
                return false;
            }
        }
        return true;
    }

    private boolean isRw2Format(byte[] bArr) throws Throwable {
        b bVar = null;
        try {
            b bVar2 = new b(bArr);
            try {
                ByteOrder byteOrder = readByteOrder(bVar2);
                this.h = byteOrder;
                bVar2.setByteOrder(byteOrder);
                boolean z8 = bVar2.readShort() == 85;
                bVar2.close();
                return z8;
            } catch (Exception unused) {
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                bVar = bVar2;
                if (bVar != null) {
                    bVar.close();
                }
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static boolean isSeekableFD(FileDescriptor fileDescriptor) {
        try {
            d15.a.c(fileDescriptor, 0L, OsConstants.SEEK_CUR);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean isSupportedDataType(HashMap map) throws Throwable {
        d dVar;
        d dVar2 = (d) map.get(z);
        if (dVar2 == null) {
            return false;
        }
        int[] iArr = (int[]) dVar2.a(this.h);
        int[] iArr2 = r5;
        if (Arrays.equals(iArr2, iArr)) {
            return true;
        }
        if (this.d != 3 || (dVar = (d) map.get(B)) == null) {
            return false;
        }
        int intValue = dVar.getIntValue(this.h);
        return (intValue == 1 && Arrays.equals(iArr, t5)) || (intValue == 6 && Arrays.equals(iArr, iArr2));
    }

    private static boolean isSupportedFormatForSavingAttributes(int i8) {
        return i8 == 4 || i8 == 13 || i8 == 14;
    }

    public static boolean isSupportedMimeType(@kya String str) {
        if (str == null) {
            throw new NullPointerException("mimeType shouldn't be null");
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.hashCode();
        switch (lowerCase) {
            case "image/x-fuji-raf":
            case "image/x-samsung-srw":
            case "image/x-sony-arw":
            case "image/heic":
            case "image/heif":
            case "image/jpeg":
            case "image/webp":
            case "image/x-adobe-dng":
            case "image/x-panasonic-rw2":
            case "image/png":
            case "image/x-pentax-pef":
            case "image/x-olympus-orf":
            case "image/x-nikon-nef":
            case "image/x-nikon-nrw":
            case "image/x-canon-cr2":
                return true;
            default:
                return false;
        }
    }

    private boolean isThumbnail(HashMap map) throws IOException {
        d dVar = (d) map.get(y);
        d dVar2 = (d) map.get(x);
        if (dVar == null || dVar2 == null) {
            return false;
        }
        return dVar.getIntValue(this.h) <= 512 && dVar2.getIntValue(this.h) <= 512;
    }

    private boolean isWebpFormat(byte[] bArr) throws IOException {
        int i8 = 0;
        while (true) {
            byte[] bArr2 = Y5;
            if (i8 >= bArr2.length) {
                int i9 = 0;
                while (true) {
                    byte[] bArr3 = Z5;
                    if (i9 >= bArr3.length) {
                        return true;
                    }
                    if (bArr[Y5.length + i9 + 4] != bArr3[i9]) {
                        return false;
                    }
                    i9++;
                }
            } else {
                if (bArr[i8] != bArr2[i8]) {
                    return false;
                }
                i8++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x009f A[Catch: all -> 0x0015, TRY_LEAVE, TryCatch #0 {all -> 0x0015, blocks: (B:4:0x0004, B:6:0x0009, B:13:0x001e, B:15:0x0022, B:16:0x0030, B:18:0x0038, B:20:0x0041, B:31:0x0061, B:21:0x0045, B:23:0x004b, B:26:0x0052, B:29:0x005a, B:30:0x005e, B:32:0x006b, B:34:0x0075, B:37:0x007d, B:40:0x0085, B:43:0x008d, B:47:0x009b, B:49:0x009f), top: B:60:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    private void loadAttributes(@kya InputStream inputStream) {
        boolean z8;
        if (inputStream == null) {
            throw new NullPointerException("inputstream shouldn't be null");
        }
        for (int i8 = 0; i8 < d7.length; i8++) {
            try {
                try {
                    this.f[i8] = new HashMap<>();
                } catch (Throwable th) {
                    addDefaultValuesForCompatibility();
                    if (w) {
                        printAttributes();
                    }
                    throw th;
                }
            } catch (IOException e8) {
                e = e8;
                z8 = w;
                if (z8) {
                    Log.w(v, "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                addDefaultValuesForCompatibility();
                if (!z8) {
                    return;
                }
            } catch (UnsupportedOperationException e9) {
                e = e9;
                z8 = w;
                if (z8) {
                    Log.w(v, "Invalid image: ExifInterface got an unsupported image format file(ExifInterface supports JPEG and some RAW image formats only) or a corrupted JPEG file to ExifInterface.", e);
                }
                addDefaultValuesForCompatibility();
                if (!z8) {
                    return;
                }
            }
        }
        if (!this.e) {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
            this.d = getMimeType(bufferedInputStream);
            inputStream = bufferedInputStream;
        }
        if (shouldSupportSeek(this.d)) {
            i iVar = new i(inputStream);
            if (this.e) {
                getStandaloneAttributes(iVar);
            } else {
                int i9 = this.d;
                if (i9 == 12) {
                    getHeifAttributes(iVar);
                } else if (i9 == 7) {
                    getOrfAttributes(iVar);
                } else if (i9 == 10) {
                    getRw2Attributes(iVar);
                } else {
                    getRawAttributes(iVar);
                }
            }
            iVar.seek(this.p);
            setThumbnailData(iVar);
        } else {
            b bVar = new b(inputStream);
            int i10 = this.d;
            if (i10 == 4) {
                getJpegAttributes(bVar, 0, 0);
            } else if (i10 == 13) {
                getPngAttributes(bVar);
            } else if (i10 == 9) {
                getRafAttributes(bVar);
            } else if (i10 == 14) {
                getWebpAttributes(bVar);
            }
        }
        addDefaultValuesForCompatibility();
        if (!w) {
            return;
        }
        printAttributes();
    }

    private static Long parseDateTime(@l1b String str, @l1b String str2, @l1b String str3) {
        if (str != null && U7.matcher(str).matches()) {
            ParsePosition parsePosition = new ParsePosition(0);
            try {
                Date date = m6.parse(str, parsePosition);
                if (date == null && (date = n6.parse(str, parsePosition)) == null) {
                    return null;
                }
                long time = date.getTime();
                if (str3 != null) {
                    int i8 = 1;
                    String strSubstring = str3.substring(0, 1);
                    int i9 = Integer.parseInt(str3.substring(1, 3));
                    int i10 = Integer.parseInt(str3.substring(4, 6));
                    if (("+".equals(strSubstring) || "-".equals(strSubstring)) && j9h.c.equals(str3.substring(3, 4)) && i9 <= 14) {
                        int i11 = ((i9 * 60) + i10) * 60000;
                        if (!"-".equals(strSubstring)) {
                            i8 = -1;
                        }
                        time += (long) (i11 * i8);
                    }
                }
                if (str2 != null) {
                    time += d15.g(str2);
                }
                return Long.valueOf(time);
            } catch (IllegalArgumentException unused) {
            }
        }
        return null;
    }

    private void parseTiffHeaders(b bVar) throws IOException {
        ByteOrder byteOrder = readByteOrder(bVar);
        this.h = byteOrder;
        bVar.setByteOrder(byteOrder);
        int unsignedShort = bVar.readUnsignedShort();
        int i8 = this.d;
        if (i8 != 7 && i8 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i9 = bVar.readInt();
        if (i9 < 8) {
            throw new IOException("Invalid first Ifd offset: " + i9);
        }
        int i10 = i9 - 8;
        if (i10 > 0) {
            bVar.skipFully(i10);
        }
    }

    private void printAttributes() {
        for (int i8 = 0; i8 < this.f.length; i8++) {
            StringBuilder sb = new StringBuilder();
            sb.append("The size of tag group[");
            sb.append(i8);
            sb.append("]: ");
            sb.append(this.f[i8].size());
            for (Map.Entry<String, d> entry : this.f[i8].entrySet()) {
                d value = entry.getValue();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("tagName: ");
                sb2.append(entry.getKey());
                sb2.append(", tagType: ");
                sb2.append(value.toString());
                sb2.append(", tagValue: '");
                sb2.append(value.getStringValue(this.h));
                sb2.append("'");
            }
        }
    }

    private ByteOrder readByteOrder(b bVar) throws IOException {
        short s = bVar.readShort();
        if (s == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s));
    }

    private void readExifSegment(byte[] bArr, int i8) throws IOException {
        i iVar = new i(bArr);
        parseTiffHeaders(iVar);
        readImageFileDirectory(iVar, i8);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:136:0x02a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:47:0x0102  */
    /* JADX WARN: Code duplicated, block: B:49:0x0108  */
    /* JADX WARN: Code duplicated, block: B:50:0x0118  */
    /* JADX WARN: Code duplicated, block: B:53:0x011f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0129  */
    /* JADX WARN: Code duplicated, block: B:56:0x012b  */
    /* JADX WARN: Code duplicated, block: B:57:0x012e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0179  */
    /* JADX WARN: Code duplicated, block: B:66:0x018b  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:72:0x01aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:80:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:89:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:91:0x01fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:93:0x021a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x021c  */
    /* JADX WARN: Code duplicated, block: B:96:0x022f  */
    /* JADX WARN: Code duplicated, block: B:98:0x025f  */
    private void readImageFileDirectory(i iVar, int i8) throws IOException {
        long j;
        boolean z8;
        Integer num;
        long j8;
        int unsignedShort;
        long unsignedInt;
        int i9;
        this.g.add(Integer.valueOf(iVar.c));
        short s = iVar.readShort();
        if (w) {
            StringBuilder sb = new StringBuilder();
            sb.append("numberOfDirectoryEntry: ");
            sb.append((int) s);
        }
        if (s <= 0) {
            return;
        }
        short s8 = 0;
        while (s8 < s) {
            int unsignedShort2 = iVar.readUnsignedShort();
            int unsignedShort3 = iVar.readUnsignedShort();
            int i10 = iVar.readInt();
            long jPosition = ((long) iVar.position()) + 4;
            f fVar = f7[i8].get(Integer.valueOf(unsignedShort2));
            boolean z9 = w;
            if (z9) {
                String.format("ifdType: %d, tagNumber: %d, tagName: %s, dataFormat: %d, numberOfComponents: %d", Integer.valueOf(i8), Integer.valueOf(unsignedShort2), fVar != null ? fVar.b : null, Integer.valueOf(unsignedShort3), Integer.valueOf(i10));
            }
            if (fVar != null) {
                if (unsignedShort3 > 0) {
                    int[] iArr = H6;
                    if (unsignedShort3 >= iArr.length) {
                        if (z9) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Skip the tag entry since data format is invalid: ");
                            sb2.append(unsignedShort3);
                        }
                    } else if (fVar.a(unsignedShort3)) {
                        if (unsignedShort3 == 7) {
                            unsignedShort3 = fVar.c;
                        }
                        j = ((long) iArr[unsignedShort3]) * ((long) i10);
                        if (j < 0 || j > 2147483647L) {
                            if (z9) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append("Skip the tag entry since the number of components is invalid: ");
                                sb3.append(i10);
                            }
                            z8 = false;
                        } else {
                            z8 = true;
                        }
                    } else if (z9) {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append("Skip the tag entry since data format (");
                        sb4.append(G6[unsignedShort3]);
                        sb4.append(") is unexpected for tag: ");
                        sb4.append(fVar.b);
                    }
                } else if (z9) {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("Skip the tag entry since data format is invalid: ");
                    sb5.append(unsignedShort3);
                }
                if (z8) {
                    if (j > 4) {
                        i9 = iVar.readInt();
                        if (z9) {
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append("seek to data offset: ");
                            sb6.append(i9);
                        }
                        if (this.d != 7) {
                            if (j0.equals(fVar.b)) {
                                this.q = i9;
                            } else if (i8 != 6 && j2.equals(fVar.b)) {
                                this.r = i9;
                                this.s = i10;
                                d dVarCreateUShort = d.createUShort(6, this.h);
                                d dVarCreateULong = d.createULong(this.r, this.h);
                                d dVarCreateULong2 = d.createULong(this.s, this.h);
                                this.f[4].put(A, dVarCreateUShort);
                                this.f[4].put(N, dVarCreateULong);
                                this.f[4].put(O, dVarCreateULong2);
                            }
                        }
                        iVar.seek(i9);
                    } else {
                        s8 = s8;
                        jPosition = jPosition;
                    }
                    num = i7.get(Integer.valueOf(unsignedShort2));
                    if (z9) {
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append("nextIfdType: ");
                        sb7.append(num);
                        sb7.append(" byteCount: ");
                        sb7.append(j);
                    }
                    if (num != null) {
                        if (unsignedShort3 != 3) {
                            if (unsignedShort3 != 4) {
                                unsignedInt = iVar.readUnsignedInt();
                            } else if (unsignedShort3 == 8) {
                                unsignedShort = iVar.readShort();
                            } else if (unsignedShort3 != 9 || unsignedShort3 == 13) {
                                unsignedShort = iVar.readInt();
                            } else {
                                unsignedInt = -1;
                            }
                            if (z9) {
                                String.format("Offset: %d, tagName: %s", Long.valueOf(unsignedInt), fVar.b);
                            }
                            if (unsignedInt > 0) {
                                if (!this.g.contains(Integer.valueOf((int) unsignedInt))) {
                                    iVar.seek(unsignedInt);
                                    readImageFileDirectory(iVar, num.intValue());
                                } else if (z9) {
                                    StringBuilder sb8 = new StringBuilder();
                                    sb8.append("Skip jump into the IFD since it has already been read: IfdType ");
                                    sb8.append(num);
                                    sb8.append(" (at ");
                                    sb8.append(unsignedInt);
                                    sb8.append(wja.d);
                                }
                            } else if (z9) {
                                StringBuilder sb9 = new StringBuilder();
                                sb9.append("Skip jump into the IFD since its offset is invalid: ");
                                sb9.append(unsignedInt);
                            }
                            iVar.seek(jPosition);
                        } else {
                            unsignedShort = iVar.readUnsignedShort();
                        }
                        unsignedInt = unsignedShort;
                        if (z9) {
                            String.format("Offset: %d, tagName: %s", Long.valueOf(unsignedInt), fVar.b);
                        }
                        if (unsignedInt > 0) {
                            if (!this.g.contains(Integer.valueOf((int) unsignedInt))) {
                                iVar.seek(unsignedInt);
                                readImageFileDirectory(iVar, num.intValue());
                            } else if (z9) {
                                StringBuilder sb10 = new StringBuilder();
                                sb10.append("Skip jump into the IFD since it has already been read: IfdType ");
                                sb10.append(num);
                                sb10.append(" (at ");
                                sb10.append(unsignedInt);
                                sb10.append(wja.d);
                            }
                        } else if (z9) {
                            StringBuilder sb11 = new StringBuilder();
                            sb11.append("Skip jump into the IFD since its offset is invalid: ");
                            sb11.append(unsignedInt);
                        }
                        iVar.seek(jPosition);
                    } else {
                        j8 = jPosition;
                        int iPosition = iVar.position() + this.p;
                        byte[] bArr = new byte[(int) j];
                        iVar.readFully(bArr);
                        d dVar = new d(unsignedShort3, i10, iPosition, bArr);
                        this.f[i8].put(fVar.b, dVar);
                        if (h2.equals(fVar.b)) {
                            this.d = 3;
                        }
                        if (((!W.equals(fVar.b) || X.equals(fVar.b)) && dVar.getStringValue(this.h).contains(Q5)) || (A.equals(fVar.b) && dVar.getIntValue(this.h) == 65535)) {
                            this.d = 8;
                        }
                        if (iVar.position() != j8) {
                            iVar.seek(j8);
                        }
                    }
                } else {
                    iVar.seek(jPosition);
                    s8 = s8;
                }
                s8 = (short) (s8 + 1);
                s = s;
            } else if (z9) {
                StringBuilder sb12 = new StringBuilder();
                sb12.append("Skip the tag entry since tag number is not defined: ");
                sb12.append(unsignedShort2);
            }
            j = 0;
            z8 = false;
            if (z8) {
                iVar.seek(jPosition);
                s8 = s8;
            } else {
                if (j > 4) {
                    i9 = iVar.readInt();
                    if (z9) {
                        StringBuilder sb13 = new StringBuilder();
                        sb13.append("seek to data offset: ");
                        sb13.append(i9);
                    }
                    if (this.d != 7) {
                        if (j0.equals(fVar.b)) {
                            this.q = i9;
                        } else if (i8 != 6) {
                        }
                    }
                    iVar.seek(i9);
                } else {
                    s8 = s8;
                    jPosition = jPosition;
                }
                num = i7.get(Integer.valueOf(unsignedShort2));
                if (z9) {
                    StringBuilder sb14 = new StringBuilder();
                    sb14.append("nextIfdType: ");
                    sb14.append(num);
                    sb14.append(" byteCount: ");
                    sb14.append(j);
                }
                if (num != null) {
                    if (unsignedShort3 != 3) {
                        if (unsignedShort3 != 4) {
                            unsignedInt = iVar.readUnsignedInt();
                        } else if (unsignedShort3 == 8) {
                            if (unsignedShort3 != 9) {
                            }
                            unsignedShort = iVar.readInt();
                        } else {
                            unsignedShort = iVar.readShort();
                        }
                        if (z9) {
                            String.format("Offset: %d, tagName: %s", Long.valueOf(unsignedInt), fVar.b);
                        }
                        if (unsignedInt > 0) {
                            if (!this.g.contains(Integer.valueOf((int) unsignedInt))) {
                                iVar.seek(unsignedInt);
                                readImageFileDirectory(iVar, num.intValue());
                            } else if (z9) {
                                StringBuilder sb15 = new StringBuilder();
                                sb15.append("Skip jump into the IFD since it has already been read: IfdType ");
                                sb15.append(num);
                                sb15.append(" (at ");
                                sb15.append(unsignedInt);
                                sb15.append(wja.d);
                            }
                        } else if (z9) {
                            StringBuilder sb16 = new StringBuilder();
                            sb16.append("Skip jump into the IFD since its offset is invalid: ");
                            sb16.append(unsignedInt);
                        }
                        iVar.seek(jPosition);
                    } else {
                        unsignedShort = iVar.readUnsignedShort();
                    }
                    unsignedInt = unsignedShort;
                    if (z9) {
                        String.format("Offset: %d, tagName: %s", Long.valueOf(unsignedInt), fVar.b);
                    }
                    if (unsignedInt > 0) {
                        if (!this.g.contains(Integer.valueOf((int) unsignedInt))) {
                            iVar.seek(unsignedInt);
                            readImageFileDirectory(iVar, num.intValue());
                        } else if (z9) {
                            StringBuilder sb17 = new StringBuilder();
                            sb17.append("Skip jump into the IFD since it has already been read: IfdType ");
                            sb17.append(num);
                            sb17.append(" (at ");
                            sb17.append(unsignedInt);
                            sb17.append(wja.d);
                        }
                    } else if (z9) {
                        StringBuilder sb18 = new StringBuilder();
                        sb18.append("Skip jump into the IFD since its offset is invalid: ");
                        sb18.append(unsignedInt);
                    }
                    iVar.seek(jPosition);
                } else {
                    j8 = jPosition;
                    int iPosition2 = iVar.position() + this.p;
                    byte[] bArr2 = new byte[(int) j];
                    iVar.readFully(bArr2);
                    d dVar2 = new d(unsignedShort3, i10, iPosition2, bArr2);
                    this.f[i8].put(fVar.b, dVar2);
                    if (h2.equals(fVar.b)) {
                        this.d = 3;
                    }
                    if (!W.equals(fVar.b)) {
                    }
                    this.d = 8;
                    if (iVar.position() != j8) {
                        iVar.seek(j8);
                    }
                }
            }
            s8 = (short) (s8 + 1);
            s = s;
        }
        int i11 = iVar.readInt();
        boolean z10 = w;
        if (z10) {
            String.format("nextIfdOffset: %d", Integer.valueOf(i11));
        }
        long j9 = i11;
        if (j9 <= 0) {
            if (z10) {
                StringBuilder sb19 = new StringBuilder();
                sb19.append("Stop reading file since a wrong offset may cause an infinite loop: ");
                sb19.append(i11);
                return;
            }
            return;
        }
        if (this.g.contains(Integer.valueOf(i11))) {
            if (z10) {
                StringBuilder sb20 = new StringBuilder();
                sb20.append("Stop reading file since re-reading an IFD may cause an infinite loop: ");
                sb20.append(i11);
                return;
            }
            return;
        }
        iVar.seek(j9);
        if (this.f[4].isEmpty()) {
            readImageFileDirectory(iVar, 4);
        } else if (this.f[5].isEmpty()) {
            readImageFileDirectory(iVar, 5);
        }
    }

    private void removeAttribute(String str) {
        for (int i8 = 0; i8 < d7.length; i8++) {
            this.f[i8].remove(str);
        }
    }

    private void replaceInvalidTags(int i8, String str, String str2) {
        if (this.f[i8].isEmpty() || this.f[i8].get(str) == null) {
            return;
        }
        HashMap<String, d> map = this.f[i8];
        map.put(str2, map.get(str));
        this.f[i8].remove(str);
    }

    private void retrieveJpegImageSize(i iVar, int i8) throws Throwable {
        d dVar = this.f[i8].get(y);
        d dVar2 = this.f[i8].get(x);
        if (dVar == null || dVar2 == null) {
            d dVar3 = this.f[i8].get(N);
            d dVar4 = this.f[i8].get(O);
            if (dVar3 == null || dVar4 == null) {
                return;
            }
            int intValue = dVar3.getIntValue(this.h);
            int intValue2 = dVar3.getIntValue(this.h);
            iVar.seek(intValue);
            byte[] bArr = new byte[intValue2];
            iVar.read(bArr);
            getJpegAttributes(new b(bArr), intValue, i8);
        }
    }

    private void saveJpegAttributes(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (w) {
            StringBuilder sb = new StringBuilder();
            sb.append("saveJpegAttributes starting with (inputStream: ");
            sb.append(inputStream);
            sb.append(", outputStream: ");
            sb.append(outputStream);
            sb.append(wja.d);
        }
        b bVar = new b(inputStream);
        c cVar = new c(outputStream, ByteOrder.BIG_ENDIAN);
        if (bVar.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        cVar.writeByte(-1);
        if (bVar.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        cVar.writeByte(-40);
        d dVarRemove = (getAttribute(t2) == null || !this.u) ? null : this.f[0].remove(t2);
        cVar.writeByte(-1);
        cVar.writeByte(-31);
        writeExifSegment(cVar);
        if (dVarRemove != null) {
            this.f[0].put(t2, dVarRemove);
        }
        byte[] bArr = new byte[4096];
        while (bVar.readByte() == -1) {
            byte b8 = bVar.readByte();
            if (b8 == -39 || b8 == -38) {
                cVar.writeByte(-1);
                cVar.writeByte(b8);
                d15.e(bVar, cVar);
                return;
            }
            if (b8 != -31) {
                cVar.writeByte(-1);
                cVar.writeByte(b8);
                int unsignedShort = bVar.readUnsignedShort();
                cVar.writeUnsignedShort(unsignedShort);
                int i8 = unsignedShort - 2;
                if (i8 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i8 > 0) {
                    int i9 = bVar.read(bArr, 0, Math.min(i8, 4096));
                    if (i9 < 0) {
                        break;
                    }
                    cVar.write(bArr, 0, i9);
                    i8 -= i9;
                }
            } else {
                int unsignedShort2 = bVar.readUnsignedShort();
                int i10 = unsignedShort2 - 2;
                if (i10 < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr2 = new byte[6];
                if (i10 >= 6) {
                    if (bVar.read(bArr2) != 6) {
                        throw new IOException("Invalid exif");
                    }
                    if (Arrays.equals(bArr2, k7)) {
                        bVar.skipFully(unsignedShort2 - 8);
                    }
                }
                cVar.writeByte(-1);
                cVar.writeByte(b8);
                cVar.writeUnsignedShort(unsignedShort2);
                if (i10 >= 6) {
                    i10 = unsignedShort2 - 8;
                    cVar.write(bArr2);
                }
                while (i10 > 0) {
                    int i11 = bVar.read(bArr, 0, Math.min(i10, 4096));
                    if (i11 < 0) {
                        break;
                    }
                    cVar.write(bArr, 0, i11);
                    i10 -= i11;
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    private void savePngAttributes(InputStream inputStream, OutputStream outputStream) throws Throwable {
        if (w) {
            StringBuilder sb = new StringBuilder();
            sb.append("savePngAttributes starting with (inputStream: ");
            sb.append(inputStream);
            sb.append(", outputStream: ");
            sb.append(outputStream);
            sb.append(wja.d);
        }
        b bVar = new b(inputStream);
        ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
        c cVar = new c(outputStream, byteOrder);
        byte[] bArr = S5;
        d15.f(bVar, cVar, bArr.length);
        int i8 = this.p;
        if (i8 == 0) {
            int i9 = bVar.readInt();
            cVar.writeInt(i9);
            d15.f(bVar, cVar, i9 + 8);
        } else {
            d15.f(bVar, cVar, (i8 - bArr.length) - 8);
            bVar.skipFully(bVar.readInt() + 8);
        }
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                c cVar2 = new c(byteArrayOutputStream2, byteOrder);
                writeExifSegment(cVar2);
                byte[] byteArray = ((ByteArrayOutputStream) cVar2.a).toByteArray();
                cVar.write(byteArray);
                CRC32 crc32 = new CRC32();
                crc32.update(byteArray, 4, byteArray.length - 4);
                cVar.writeInt((int) crc32.getValue());
                d15.c(byteArrayOutputStream2);
                d15.e(bVar, cVar);
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = byteArrayOutputStream2;
                d15.c(byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private void saveWebpAttributes(InputStream inputStream, OutputStream outputStream) throws Throwable {
        int i8;
        int i9;
        int i10;
        if (w) {
            StringBuilder sb = new StringBuilder();
            sb.append("saveWebpAttributes starting with (inputStream: ");
            sb.append(inputStream);
            sb.append(", outputStream: ");
            sb.append(outputStream);
            sb.append(wja.d);
        }
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        b bVar = new b(inputStream, byteOrder);
        c cVar = new c(outputStream, byteOrder);
        byte[] bArr = Y5;
        d15.f(bVar, cVar, bArr.length);
        byte[] bArr2 = Z5;
        bVar.skipFully(bArr2.length + 4);
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    c cVar2 = new c(byteArrayOutputStream2, byteOrder);
                    int i11 = this.p;
                    if (i11 != 0) {
                        d15.f(bVar, cVar2, (i11 - ((bArr.length + 4) + bArr2.length)) - 8);
                        bVar.skipFully(4);
                        int i12 = bVar.readInt();
                        if (i12 % 2 != 0) {
                            i12++;
                        }
                        bVar.skipFully(i12);
                        writeExifSegment(cVar2);
                    } else {
                        byte[] bArr3 = new byte[4];
                        if (bVar.read(bArr3) != 4) {
                            throw new IOException("Encountered invalid length while parsing WebP chunk type");
                        }
                        byte[] bArr4 = e6;
                        boolean z8 = true;
                        if (Arrays.equals(bArr3, bArr4)) {
                            int i13 = bVar.readInt();
                            byte[] bArr5 = new byte[i13 % 2 == 1 ? i13 + 1 : i13];
                            bVar.read(bArr5);
                            byte b8 = (byte) (8 | bArr5[0]);
                            bArr5[0] = b8;
                            boolean z9 = ((b8 >> 1) & 1) == 1;
                            cVar2.write(bArr4);
                            cVar2.writeInt(i13);
                            cVar2.write(bArr5);
                            if (z9) {
                                copyChunksUpToGivenChunkType(bVar, cVar2, h6, null);
                                while (true) {
                                    byte[] bArr6 = new byte[4];
                                    inputStream.read(bArr6);
                                    if (!Arrays.equals(bArr6, i6)) {
                                        break;
                                    } else {
                                        copyWebPChunk(bVar, cVar2, bArr6);
                                    }
                                }
                                writeExifSegment(cVar2);
                            } else {
                                copyChunksUpToGivenChunkType(bVar, cVar2, g6, f6);
                                writeExifSegment(cVar2);
                            }
                        } else {
                            byte[] bArr7 = g6;
                            if (Arrays.equals(bArr3, bArr7) || Arrays.equals(bArr3, f6)) {
                                int i14 = bVar.readInt();
                                int i15 = i14 % 2 == 1 ? i14 + 1 : i14;
                                byte[] bArr8 = new byte[3];
                                if (Arrays.equals(bArr3, bArr7)) {
                                    bVar.read(bArr8);
                                    byte[] bArr9 = new byte[3];
                                    if (bVar.read(bArr9) != 3 || !Arrays.equals(c6, bArr9)) {
                                        throw new IOException("Encountered error while checking VP8 signature");
                                    }
                                    i8 = bVar.readInt();
                                    i15 -= 10;
                                    i10 = (i8 << 2) >> 18;
                                    i9 = (i8 << 18) >> 18;
                                    z8 = false;
                                } else if (!Arrays.equals(bArr3, f6)) {
                                    i8 = 0;
                                    z8 = false;
                                    i9 = 0;
                                    i10 = 0;
                                } else {
                                    if (bVar.readByte() != 47) {
                                        throw new IOException("Encountered error while checking VP8L signature");
                                    }
                                    i8 = bVar.readInt();
                                    i9 = (i8 & 16383) + 1;
                                    i10 = ((i8 & 268419072) >>> 14) + 1;
                                    if ((i8 & 268435456) == 0) {
                                        z8 = false;
                                    }
                                    i15 -= 5;
                                }
                                cVar2.write(bArr4);
                                cVar2.writeInt(10);
                                byte[] bArr10 = new byte[10];
                                if (z8) {
                                    bArr10[0] = (byte) (bArr10[0] | 16);
                                }
                                bArr10[0] = (byte) (bArr10[0] | 8);
                                int i16 = i9 - 1;
                                int i17 = i10 - 1;
                                bArr10[4] = (byte) i16;
                                bArr10[5] = (byte) (i16 >> 8);
                                bArr10[6] = (byte) (i16 >> 16);
                                bArr10[7] = (byte) i17;
                                bArr10[8] = (byte) (i17 >> 8);
                                bArr10[9] = (byte) (i17 >> 16);
                                cVar2.write(bArr10);
                                cVar2.write(bArr3);
                                cVar2.writeInt(i14);
                                if (Arrays.equals(bArr3, bArr7)) {
                                    cVar2.write(bArr8);
                                    cVar2.write(c6);
                                    cVar2.writeInt(i8);
                                } else if (Arrays.equals(bArr3, f6)) {
                                    cVar2.write(47);
                                    cVar2.writeInt(i8);
                                }
                                d15.f(bVar, cVar2, i15);
                                writeExifSegment(cVar2);
                            }
                        }
                    }
                    d15.e(bVar, cVar2);
                    int size = byteArrayOutputStream2.size();
                    byte[] bArr11 = Z5;
                    cVar.writeInt(size + bArr11.length);
                    cVar.write(bArr11);
                    byteArrayOutputStream2.writeTo(cVar);
                    d15.c(byteArrayOutputStream2);
                } catch (Exception e8) {
                    e = e8;
                    throw new IOException("Failed to save WebP file", e);
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    d15.c(byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e9) {
            e = e9;
        }
    }

    private void setThumbnailData(b bVar) throws Throwable {
        HashMap<String, d> map = this.f[4];
        d dVar = map.get(A);
        if (dVar == null) {
            this.o = 6;
            handleThumbnailFromJfif(bVar, map);
            return;
        }
        int intValue = dVar.getIntValue(this.h);
        this.o = intValue;
        if (intValue != 1) {
            if (intValue == 6) {
                handleThumbnailFromJfif(bVar, map);
                return;
            } else if (intValue != 7) {
                return;
            }
        }
        if (isSupportedDataType(map)) {
            handleThumbnailFromStrips(bVar, map);
        }
    }

    private static boolean shouldSupportSeek(int i8) {
        return (i8 == 4 || i8 == 9 || i8 == 13 || i8 == 14) ? false : true;
    }

    private void swapBasedOnImageSize(int i8, int i9) throws Throwable {
        if (this.f[i8].isEmpty() || this.f[i9].isEmpty()) {
            return;
        }
        d dVar = this.f[i8].get(y);
        d dVar2 = this.f[i8].get(x);
        d dVar3 = this.f[i9].get(y);
        d dVar4 = this.f[i9].get(x);
        if (dVar == null || dVar2 == null || dVar3 == null || dVar4 == null) {
            return;
        }
        int intValue = dVar.getIntValue(this.h);
        int intValue2 = dVar2.getIntValue(this.h);
        int intValue3 = dVar3.getIntValue(this.h);
        int intValue4 = dVar4.getIntValue(this.h);
        if (intValue >= intValue3 || intValue2 >= intValue4) {
            return;
        }
        HashMap<String, d>[] mapArr = this.f;
        HashMap<String, d> map = mapArr[i8];
        mapArr[i8] = mapArr[i9];
        mapArr[i9] = map;
    }

    private void updateImageSizeValues(i iVar, int i8) throws Throwable {
        d dVarCreateUShort;
        d dVarCreateUShort2;
        d dVar = this.f[i8].get(i2);
        d dVar2 = this.f[i8].get(q2);
        d dVar3 = this.f[i8].get(o2);
        d dVar4 = this.f[i8].get(n2);
        d dVar5 = this.f[i8].get(p2);
        if (dVar == null) {
            if (dVar2 == null || dVar3 == null || dVar4 == null || dVar5 == null) {
                retrieveJpegImageSize(iVar, i8);
                return;
            }
            int intValue = dVar2.getIntValue(this.h);
            int intValue2 = dVar4.getIntValue(this.h);
            int intValue3 = dVar5.getIntValue(this.h);
            int intValue4 = dVar3.getIntValue(this.h);
            if (intValue2 <= intValue || intValue3 <= intValue4) {
                return;
            }
            d dVarCreateUShort3 = d.createUShort(intValue2 - intValue, this.h);
            d dVarCreateUShort4 = d.createUShort(intValue3 - intValue4, this.h);
            this.f[i8].put(y, dVarCreateUShort3);
            this.f[i8].put(x, dVarCreateUShort4);
            return;
        }
        if (dVar.a == 5) {
            h[] hVarArr = (h[]) dVar.a(this.h);
            if (hVarArr == null || hVarArr.length != 2) {
                Log.w(v, "Invalid crop size values. cropSize=" + Arrays.toString(hVarArr));
                return;
            }
            dVarCreateUShort = d.createURational(hVarArr[0], this.h);
            dVarCreateUShort2 = d.createURational(hVarArr[1], this.h);
        } else {
            int[] iArr = (int[]) dVar.a(this.h);
            if (iArr == null || iArr.length != 2) {
                Log.w(v, "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                return;
            }
            dVarCreateUShort = d.createUShort(iArr[0], this.h);
            dVarCreateUShort2 = d.createUShort(iArr[1], this.h);
        }
        this.f[i8].put(x, dVarCreateUShort);
        this.f[i8].put(y, dVarCreateUShort2);
    }

    private void validateImages() throws Throwable {
        swapBasedOnImageSize(0, 5);
        swapBasedOnImageSize(0, 4);
        swapBasedOnImageSize(5, 4);
        d dVar = this.f[1].get(f0);
        d dVar2 = this.f[1].get(g0);
        if (dVar != null && dVar2 != null) {
            this.f[0].put(x, dVar);
            this.f[0].put(y, dVar2);
        }
        if (this.f[4].isEmpty() && isThumbnail(this.f[5])) {
            HashMap<String, d>[] mapArr = this.f;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        isThumbnail(this.f[4]);
        replaceInvalidTags(0, g2, C);
        replaceInvalidTags(0, e2, y);
        replaceInvalidTags(0, f2, x);
        replaceInvalidTags(5, g2, C);
        replaceInvalidTags(5, e2, y);
        replaceInvalidTags(5, f2, x);
        replaceInvalidTags(4, C, g2);
        replaceInvalidTags(4, y, e2);
        replaceInvalidTags(4, x, f2);
    }

    private int writeExifSegment(c cVar) throws IOException {
        f[][] fVarArr = d7;
        int[] iArr = new int[fVarArr.length];
        int[] iArr2 = new int[fVarArr.length];
        for (f fVar : e7) {
            removeAttribute(fVar.b);
        }
        if (this.i) {
            if (this.j) {
                removeAttribute(K);
                removeAttribute(M);
            } else {
                removeAttribute(N);
                removeAttribute(O);
            }
        }
        for (int i8 = 0; i8 < d7.length; i8++) {
            for (Object obj : this.f[i8].entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getValue() == null) {
                    this.f[i8].remove(entry.getKey());
                }
            }
        }
        if (!this.f[1].isEmpty()) {
            this.f[0].put(e7[1].b, d.createULong(0L, this.h));
        }
        if (!this.f[2].isEmpty()) {
            this.f[0].put(e7[2].b, d.createULong(0L, this.h));
        }
        if (!this.f[3].isEmpty()) {
            this.f[1].put(e7[3].b, d.createULong(0L, this.h));
        }
        if (this.i) {
            if (this.j) {
                this.f[4].put(K, d.createUShort(0, this.h));
                this.f[4].put(M, d.createUShort(this.m, this.h));
            } else {
                this.f[4].put(N, d.createULong(0L, this.h));
                this.f[4].put(O, d.createULong(this.m, this.h));
            }
        }
        for (int i9 = 0; i9 < d7.length; i9++) {
            Iterator<Map.Entry<String, d>> it = this.f[i9].entrySet().iterator();
            int i10 = 0;
            while (it.hasNext()) {
                int size = it.next().getValue().size();
                if (size > 4) {
                    i10 += size;
                }
            }
            iArr2[i9] = iArr2[i9] + i10;
        }
        int size2 = 8;
        for (int i11 = 0; i11 < d7.length; i11++) {
            if (!this.f[i11].isEmpty()) {
                iArr[i11] = size2;
                size2 += (this.f[i11].size() * 12) + 6 + iArr2[i11];
            }
        }
        if (this.i) {
            if (this.j) {
                this.f[4].put(K, d.createUShort(size2, this.h));
            } else {
                this.f[4].put(N, d.createULong(size2, this.h));
            }
            this.l = size2;
            size2 += this.m;
        }
        if (this.d == 4) {
            size2 += 8;
        }
        if (w) {
            for (int i12 = 0; i12 < d7.length; i12++) {
                String.format("index: %d, offsets: %d, tag count: %d, data sizes: %d, total size: %d", Integer.valueOf(i12), Integer.valueOf(iArr[i12]), Integer.valueOf(this.f[i12].size()), Integer.valueOf(iArr2[i12]), Integer.valueOf(size2));
            }
        }
        if (!this.f[1].isEmpty()) {
            this.f[0].put(e7[1].b, d.createULong(iArr[1], this.h));
        }
        if (!this.f[2].isEmpty()) {
            this.f[0].put(e7[2].b, d.createULong(iArr[2], this.h));
        }
        if (!this.f[3].isEmpty()) {
            this.f[1].put(e7[3].b, d.createULong(iArr[3], this.h));
        }
        int i13 = this.d;
        if (i13 == 4) {
            cVar.writeUnsignedShort(size2);
            cVar.write(k7);
        } else if (i13 == 13) {
            cVar.writeInt(size2);
            cVar.write(T5);
        } else if (i13 == 14) {
            cVar.write(b6);
            cVar.writeInt(size2);
        }
        cVar.writeShort(this.h == ByteOrder.BIG_ENDIAN ? p6 : o6);
        cVar.setByteOrder(this.h);
        cVar.writeUnsignedShort(42);
        cVar.writeUnsignedInt(8L);
        for (int i14 = 0; i14 < d7.length; i14++) {
            if (!this.f[i14].isEmpty()) {
                cVar.writeUnsignedShort(this.f[i14].size());
                int size3 = iArr[i14] + 2 + (this.f[i14].size() * 12) + 4;
                for (Map.Entry<String, d> entry2 : this.f[i14].entrySet()) {
                    int i15 = g7[i14].get(entry2.getKey()).a;
                    d value = entry2.getValue();
                    int size4 = value.size();
                    cVar.writeUnsignedShort(i15);
                    cVar.writeUnsignedShort(value.a);
                    cVar.writeInt(value.b);
                    if (size4 > 4) {
                        cVar.writeUnsignedInt(size3);
                        size3 += size4;
                    } else {
                        cVar.write(value.d);
                        if (size4 < 4) {
                            while (size4 < 4) {
                                cVar.writeByte(0);
                                size4++;
                            }
                        }
                    }
                }
                if (i14 != 0 || this.f[4].isEmpty()) {
                    cVar.writeUnsignedInt(0L);
                } else {
                    cVar.writeUnsignedInt(iArr[4]);
                }
                Iterator<Map.Entry<String, d>> it2 = this.f[i14].entrySet().iterator();
                while (it2.hasNext()) {
                    byte[] bArr = it2.next().getValue().d;
                    if (bArr.length > 4) {
                        cVar.write(bArr, 0, bArr.length);
                    }
                }
            }
        }
        if (this.i) {
            cVar.write(getThumbnailBytes());
        }
        if (this.d == 14 && size2 % 2 == 1) {
            cVar.writeByte(0);
        }
        cVar.setByteOrder(ByteOrder.BIG_ENDIAN);
        return size2;
    }

    public void flipHorizontally() {
        int i8 = 1;
        switch (getAttributeInt(C, 1)) {
            case 1:
                i8 = 2;
                break;
            case 2:
                break;
            case 3:
                i8 = 4;
                break;
            case 4:
                i8 = 3;
                break;
            case 5:
                i8 = 6;
                break;
            case 6:
                i8 = 5;
                break;
            case 7:
                i8 = 8;
                break;
            case 8:
                i8 = 7;
                break;
            default:
                i8 = 0;
                break;
        }
        setAttribute(C, Integer.toString(i8));
    }

    public void flipVertically() {
        int i8 = 1;
        switch (getAttributeInt(C, 1)) {
            case 1:
                i8 = 4;
                break;
            case 2:
                i8 = 3;
                break;
            case 3:
                i8 = 2;
                break;
            case 4:
                break;
            case 5:
                i8 = 8;
                break;
            case 6:
                i8 = 7;
                break;
            case 7:
                i8 = 6;
                break;
            case 8:
                i8 = 5;
                break;
            default:
                i8 = 0;
                break;
        }
        setAttribute(C, Integer.toString(i8));
    }

    public double getAltitude(double d8) {
        double attributeDouble = getAttributeDouble(D1, -1.0d);
        int attributeInt = getAttributeInt(C1, -1);
        if (attributeDouble < 0.0d || attributeInt < 0) {
            return d8;
        }
        return attributeDouble * ((double) (attributeInt != 1 ? 1 : -1));
    }

    @l1b
    public String getAttribute(@kya String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d exifAttribute = getExifAttribute(str);
        if (exifAttribute != null) {
            if (!h7.contains(str)) {
                return exifAttribute.getStringValue(this.h);
            }
            if (str.equals(E1)) {
                int i8 = exifAttribute.a;
                if (i8 != 5 && i8 != 10) {
                    Log.w(v, "GPS Timestamp format is not rational. format=" + exifAttribute.a);
                    return null;
                }
                h[] hVarArr = (h[]) exifAttribute.a(this.h);
                if (hVarArr == null || hVarArr.length != 3) {
                    Log.w(v, "Invalid GPS Timestamp array. array=" + Arrays.toString(hVarArr));
                    return null;
                }
                h hVar = hVarArr[0];
                Integer numValueOf = Integer.valueOf((int) (hVar.a / hVar.b));
                h hVar2 = hVarArr[1];
                Integer numValueOf2 = Integer.valueOf((int) (hVar2.a / hVar2.b));
                h hVar3 = hVarArr[2];
                return String.format("%02d:%02d:%02d", numValueOf, numValueOf2, Integer.valueOf((int) (hVar3.a / hVar3.b)));
            }
            try {
                return Double.toString(exifAttribute.getDoubleValue(this.h));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    @l1b
    public byte[] getAttributeBytes(@kya String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d exifAttribute = getExifAttribute(str);
        if (exifAttribute != null) {
            return exifAttribute.d;
        }
        return null;
    }

    public double getAttributeDouble(@kya String str, double d8) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d exifAttribute = getExifAttribute(str);
        if (exifAttribute == null) {
            return d8;
        }
        try {
            return exifAttribute.getDoubleValue(this.h);
        } catch (NumberFormatException unused) {
            return d8;
        }
    }

    public int getAttributeInt(@kya String str, int i8) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        d exifAttribute = getExifAttribute(str);
        if (exifAttribute == null) {
            return i8;
        }
        try {
            return exifAttribute.getIntValue(this.h);
        } catch (NumberFormatException unused) {
            return i8;
        }
    }

    @l1b
    public long[] getAttributeRange(@kya String str) {
        if (str == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if (this.t) {
            throw new IllegalStateException("The underlying file has been modified since being parsed");
        }
        d exifAttribute = getExifAttribute(str);
        if (exifAttribute != null) {
            return new long[]{exifAttribute.c, exifAttribute.d.length};
        }
        return null;
    }

    @fpd({fpd.a.LIBRARY})
    @l1b
    public Long getDateTime() {
        return parseDateTime(getAttribute(U), getAttribute(r0), getAttribute(o0));
    }

    @fpd({fpd.a.LIBRARY})
    @l1b
    public Long getDateTimeDigitized() {
        return parseDateTime(getAttribute(n0), getAttribute(t0), getAttribute(q0));
    }

    @fpd({fpd.a.LIBRARY})
    @l1b
    public Long getDateTimeOriginal() {
        return parseDateTime(getAttribute(m0), getAttribute(s0), getAttribute(p0));
    }

    @l1b
    @nrf({"AutoBoxing"})
    public Long getGpsDateTime() {
        String attribute = getAttribute(a2);
        String attribute2 = getAttribute(E1);
        if (attribute != null && attribute2 != null) {
            Pattern pattern = U7;
            if (pattern.matcher(attribute).matches() || pattern.matcher(attribute2).matches()) {
                String str = attribute + ' ' + attribute2;
                ParsePosition parsePosition = new ParsePosition(0);
                try {
                    Date date = m6.parse(str, parsePosition);
                    if (date == null && (date = n6.parse(str, parsePosition)) == null) {
                        return null;
                    }
                    return Long.valueOf(date.getTime());
                } catch (IllegalArgumentException unused) {
                }
            }
        }
        return null;
    }

    @Deprecated
    public boolean getLatLong(float[] fArr) {
        double[] latLong = getLatLong();
        if (latLong == null) {
            return false;
        }
        fArr[0] = (float) latLong[0];
        fArr[1] = (float) latLong[1];
        return true;
    }

    public int getRotationDegrees() {
        switch (getAttributeInt(C, 1)) {
            case 3:
            case 4:
                return 180;
            case 5:
            case 8:
                return 270;
            case 6:
            case 7:
                return 90;
            default:
                return 0;
        }
    }

    @l1b
    public byte[] getThumbnail() {
        int i8 = this.o;
        if (i8 == 6 || i8 == 7) {
            return getThumbnailBytes();
        }
        return null;
    }

    @l1b
    public Bitmap getThumbnailBitmap() throws Throwable {
        if (!this.i) {
            return null;
        }
        if (this.n == null) {
            this.n = getThumbnailBytes();
        }
        int i8 = this.o;
        if (i8 == 6 || i8 == 7) {
            return BitmapFactory.decodeByteArray(this.n, 0, this.m);
        }
        if (i8 == 1) {
            int length = this.n.length / 3;
            int[] iArr = new int[length];
            for (int i9 = 0; i9 < length; i9++) {
                byte[] bArr = this.n;
                int i10 = i9 * 3;
                iArr[i9] = (bArr[i10] << 16) + (bArr[i10 + 1] << 8) + bArr[i10 + 2];
            }
            d dVar = this.f[4].get(e2);
            d dVar2 = this.f[4].get(f2);
            if (dVar != null && dVar2 != null) {
                return Bitmap.createBitmap(iArr, dVar2.getIntValue(this.h), dVar.getIntValue(this.h), Bitmap.Config.ARGB_8888);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x009c  */
    /* JADX WARN: Code duplicated, block: B:63:? A[SYNTHETIC] */
    @l1b
    public byte[] getThumbnailBytes() throws Throwable {
        Throwable th;
        FileDescriptor fileDescriptor;
        InputStream fileInputStream;
        Throwable th2;
        InputStream inputStream = null;
        if (!this.i) {
            return null;
        }
        byte[] bArr = this.n;
        if (bArr != null) {
            return bArr;
        }
        try {
            fileInputStream = this.c;
            if (fileInputStream != null) {
                try {
                    if (!fileInputStream.markSupported()) {
                        d15.c(fileInputStream);
                        return null;
                    }
                    fileInputStream.reset();
                    fileDescriptor = null;
                } catch (Exception unused) {
                    fileDescriptor = null;
                } catch (Throwable th3) {
                    inputStream = fileInputStream;
                    th = th3;
                    fileDescriptor = null;
                    d15.c(inputStream);
                    if (fileDescriptor == null) {
                        throw th;
                    }
                    d15.b(fileDescriptor);
                    throw th;
                }
                d15.c(fileInputStream);
                if (fileDescriptor != null) {
                    d15.b(fileDescriptor);
                }
                return null;
            }
            if (this.a != null) {
                fileInputStream = new FileInputStream(this.a);
                fileDescriptor = null;
            } else {
                FileDescriptor fileDescriptorB = d15.a.b(this.b);
                try {
                    d15.a.c(fileDescriptorB, 0L, OsConstants.SEEK_SET);
                    fileDescriptor = fileDescriptorB;
                    fileInputStream = new FileInputStream(fileDescriptorB);
                } catch (Exception unused2) {
                    fileDescriptor = fileDescriptorB;
                    fileInputStream = null;
                } catch (Throwable th4) {
                    th2 = th4;
                    fileDescriptor = fileDescriptorB;
                    th = th2;
                    d15.c(inputStream);
                    if (fileDescriptor == null) {
                        throw th;
                    }
                    d15.b(fileDescriptor);
                    throw th;
                }
            }
            try {
                if (fileInputStream.skip(this.l + this.p) != this.l + this.p) {
                    throw new IOException("Corrupted image");
                }
                byte[] bArr2 = new byte[this.m];
                if (fileInputStream.read(bArr2) != this.m) {
                    throw new IOException("Corrupted image");
                }
                this.n = bArr2;
                d15.c(fileInputStream);
                if (fileDescriptor != null) {
                    d15.b(fileDescriptor);
                }
                return bArr2;
            } catch (Exception unused3) {
            } catch (Throwable th5) {
                th2 = th5;
                inputStream = fileInputStream;
                th = th2;
                d15.c(inputStream);
                if (fileDescriptor == null) {
                    throw th;
                }
                d15.b(fileDescriptor);
                throw th;
            }
        } catch (Exception unused4) {
            fileInputStream = null;
            fileDescriptor = null;
        } catch (Throwable th6) {
            th = th6;
            fileDescriptor = null;
        }
    }

    @l1b
    public long[] getThumbnailRange() {
        if (this.t) {
            throw new IllegalStateException("The underlying file has been modified since being parsed");
        }
        if (!this.i) {
            return null;
        }
        if (!this.j || this.k) {
            return new long[]{this.l + this.p, this.m};
        }
        return null;
    }

    public boolean hasAttribute(@kya String str) {
        return getExifAttribute(str) != null;
    }

    public boolean hasThumbnail() {
        return this.i;
    }

    public boolean isFlipped() {
        int attributeInt = getAttributeInt(C, 1);
        return attributeInt == 2 || attributeInt == 7 || attributeInt == 4 || attributeInt == 5;
    }

    public boolean isThumbnailCompressed() {
        if (!this.i) {
            return false;
        }
        int i8 = this.o;
        return i8 == 6 || i8 == 7;
    }

    public void resetOrientation() {
        setAttribute(C, Integer.toString(1));
    }

    public void rotate(int i8) {
        if (i8 % 90 != 0) {
            throw new IllegalArgumentException("degree should be a multiple of 90");
        }
        int attributeInt = getAttributeInt(C, 1);
        List<Integer> list = M2;
        int iIntValue = 0;
        if (list.contains(Integer.valueOf(attributeInt))) {
            int iIndexOf = (list.indexOf(Integer.valueOf(attributeInt)) + (i8 / 90)) % 4;
            iIntValue = list.get(iIndexOf + (iIndexOf < 0 ? 4 : 0)).intValue();
        } else {
            List<Integer> list2 = N2;
            if (list2.contains(Integer.valueOf(attributeInt))) {
                int iIndexOf2 = (list2.indexOf(Integer.valueOf(attributeInt)) + (i8 / 90)) % 4;
                iIntValue = list2.get(iIndexOf2 + (iIndexOf2 < 0 ? 4 : 0)).intValue();
            }
        }
        setAttribute(C, Integer.toString(iIntValue));
    }

    /* JADX WARN: Code duplicated, block: B:70:0x00f1 A[Catch: all -> 0x0101, Exception -> 0x0104, TryCatch #20 {Exception -> 0x0104, all -> 0x0101, blocks: (B:68:0x00ed, B:70:0x00f1, B:77:0x010e, B:76:0x0106), top: B:120:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:76:0x0106 A[Catch: all -> 0x0101, Exception -> 0x0104, TryCatch #20 {Exception -> 0x0104, all -> 0x0101, blocks: (B:68:0x00ed, B:70:0x00f1, B:77:0x010e, B:76:0x0106), top: B:120:0x00ed }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0152  */
    public void saveAttributes() throws Throwable {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream2;
        Exception exc;
        FileOutputStream fileOutputStream3;
        InputStream fileInputStream2;
        Exception e8;
        FileOutputStream fileOutputStream4;
        if (!isSupportedFormatForSavingAttributes(this.d)) {
            throw new IOException("ExifInterface only supports saving attributes for JPEG, PNG, and WebP formats.");
        }
        if (this.b == null && this.a == null) {
            throw new IOException("ExifInterface does not support saving attributes for the current input.");
        }
        if (this.i && this.j && !this.k) {
            throw new IOException("ExifInterface does not support saving attributes when the image file has non-consecutive thumbnail strips");
        }
        this.t = true;
        this.n = getThumbnail();
        InputStream inputStream = null;
        try {
            File fileCreateTempFile = File.createTempFile("temp", "tmp");
            if (this.a != null) {
                fileInputStream = new FileInputStream(this.a);
            } else {
                d15.a.c(this.b, 0L, OsConstants.SEEK_SET);
                fileInputStream = new FileInputStream(this.b);
            }
            try {
                fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    d15.e(fileInputStream, fileOutputStream);
                    d15.c(fileInputStream);
                    d15.c(fileOutputStream);
                    try {
                        try {
                            try {
                                FileInputStream fileInputStream3 = new FileInputStream(fileCreateTempFile);
                                try {
                                    if (this.a != null) {
                                        fileOutputStream3 = new FileOutputStream(this.a);
                                    } else {
                                        d15.a.c(this.b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream3 = new FileOutputStream(this.b);
                                    }
                                    try {
                                        BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream3);
                                        try {
                                            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream3);
                                            try {
                                                int i8 = this.d;
                                                if (i8 == 4) {
                                                    saveJpegAttributes(bufferedInputStream, bufferedOutputStream);
                                                } else if (i8 == 13) {
                                                    savePngAttributes(bufferedInputStream, bufferedOutputStream);
                                                } else if (i8 == 14) {
                                                    saveWebpAttributes(bufferedInputStream, bufferedOutputStream);
                                                }
                                                d15.c(bufferedInputStream);
                                                d15.c(bufferedOutputStream);
                                                fileCreateTempFile.delete();
                                                this.n = null;
                                            } catch (Exception e9) {
                                                exc = e9;
                                                inputStream = fileInputStream3;
                                                try {
                                                    fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                                    try {
                                                        if (this.a == null) {
                                                            d15.a.c(this.b, 0L, OsConstants.SEEK_SET);
                                                            fileOutputStream4 = new FileOutputStream(this.b);
                                                        } else {
                                                            fileOutputStream4 = new FileOutputStream(this.a);
                                                        }
                                                        fileOutputStream3 = fileOutputStream4;
                                                        d15.e(fileInputStream2, fileOutputStream3);
                                                        d15.c(fileInputStream2);
                                                        d15.c(fileOutputStream3);
                                                        throw new IOException("Failed to save new file", exc);
                                                    } catch (Exception e10) {
                                                        e8 = e10;
                                                        try {
                                                            throw new IOException("Failed to save new file. Original file is stored in " + fileCreateTempFile.getAbsolutePath(), e8);
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            inputStream = fileInputStream2;
                                                            d15.c(inputStream);
                                                            d15.c(fileOutputStream3);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        inputStream = fileInputStream2;
                                                        d15.c(inputStream);
                                                        d15.c(fileOutputStream3);
                                                        throw th;
                                                    }
                                                } catch (Exception e11) {
                                                    fileInputStream2 = inputStream;
                                                    e8 = e11;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    d15.c(inputStream);
                                                    d15.c(fileOutputStream3);
                                                    throw th;
                                                }
                                            }
                                        } catch (Exception e12) {
                                            inputStream = fileInputStream3;
                                            exc = e12;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            inputStream = bufferedInputStream;
                                            d15.c(inputStream);
                                            d15.c(0);
                                            if (0 == 0) {
                                                fileCreateTempFile.delete();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e13) {
                                        inputStream = fileInputStream3;
                                        exc = e13;
                                    }
                                } catch (Exception e14) {
                                    e = e14;
                                    fileOutputStream2 = null;
                                    inputStream = fileInputStream3;
                                    exc = e;
                                    fileOutputStream3 = fileOutputStream2;
                                    fileInputStream2 = new FileInputStream(fileCreateTempFile);
                                    if (this.a == null) {
                                        d15.a.c(this.b, 0L, OsConstants.SEEK_SET);
                                        fileOutputStream4 = new FileOutputStream(this.b);
                                    } else {
                                        fileOutputStream4 = new FileOutputStream(this.a);
                                    }
                                    fileOutputStream3 = fileOutputStream4;
                                    d15.e(fileInputStream2, fileOutputStream3);
                                    d15.c(fileInputStream2);
                                    d15.c(fileOutputStream3);
                                    throw new IOException("Failed to save new file", exc);
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                d15.c(inputStream);
                                d15.c(0);
                                if (0 == 0) {
                                    fileCreateTempFile.delete();
                                }
                                throw th;
                            }
                        } catch (Exception e15) {
                            e = e15;
                            fileOutputStream2 = null;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Exception e16) {
                    e = e16;
                    inputStream = fileInputStream;
                    try {
                        throw new IOException("Failed to copy original file to temp file", e);
                    } catch (Throwable th7) {
                        th = th7;
                        d15.c(inputStream);
                        d15.c(fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    inputStream = fileInputStream;
                    d15.c(inputStream);
                    d15.c(fileOutputStream);
                    throw th;
                }
            } catch (Exception e17) {
                e = e17;
                fileOutputStream = null;
            } catch (Throwable th9) {
                th = th9;
                fileOutputStream = null;
            }
        } catch (Exception e18) {
            e = e18;
            fileOutputStream = null;
        } catch (Throwable th10) {
            th = th10;
            fileOutputStream = null;
        }
    }

    public void setAltitude(double d8) {
        String str = d8 >= 0.0d ? u33.l : "1";
        setAttribute(D1, new h(Math.abs(d8)).toString());
        setAttribute(C1, str);
    }

    public void setAttribute(@kya String str, @l1b String str2) {
        f fVar;
        int i8;
        int i9;
        String str3 = str;
        String strReplaceAll = str2;
        if (str3 == null) {
            throw new NullPointerException("tag shouldn't be null");
        }
        if ((U.equals(str3) || m0.equals(str3) || n0.equals(str3)) && strReplaceAll != null) {
            boolean zFind = W7.matcher(strReplaceAll).find();
            boolean zFind2 = X7.matcher(strReplaceAll).find();
            if (str2.length() != 19 || (!zFind && !zFind2)) {
                Log.w(v, "Invalid value for " + str3 + " : " + strReplaceAll);
                return;
            }
            if (zFind2) {
                strReplaceAll = strReplaceAll.replaceAll("-", j9h.c);
            }
        }
        if (y0.equals(str3)) {
            str3 = z0;
        }
        int i10 = 2;
        int i11 = 1;
        if (strReplaceAll != null && h7.contains(str3)) {
            if (str3.equals(E1)) {
                Matcher matcher = V7.matcher(strReplaceAll);
                if (!matcher.find()) {
                    Log.w(v, "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
                strReplaceAll = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else {
                try {
                    strReplaceAll = new h(Double.parseDouble(strReplaceAll)).toString();
                } catch (NumberFormatException unused) {
                    Log.w(v, "Invalid value for " + str3 + " : " + strReplaceAll);
                    return;
                }
            }
        }
        int i12 = 0;
        int i13 = 0;
        while (i13 < d7.length) {
            if ((i13 != 4 || this.i) && (fVar = g7[i13].get(str3)) != null) {
                if (strReplaceAll != null) {
                    Pair<Integer, Integer> pairGuessDataFormat = guessDataFormat(strReplaceAll);
                    if (fVar.c == ((Integer) pairGuessDataFormat.first).intValue() || fVar.c == ((Integer) pairGuessDataFormat.second).intValue()) {
                        i8 = fVar.c;
                    } else {
                        int i14 = fVar.d;
                        if (i14 == -1 || !(i14 == ((Integer) pairGuessDataFormat.first).intValue() || fVar.d == ((Integer) pairGuessDataFormat.second).intValue())) {
                            int i15 = fVar.c;
                            if (i15 == i11 || i15 == 7 || i15 == i10) {
                                i8 = i15;
                            } else if (w) {
                                StringBuilder sb = new StringBuilder();
                                sb.append("Given tag (");
                                sb.append(str3);
                                sb.append(") value didn't match with one of expected formats: ");
                                String[] strArr = G6;
                                sb.append(strArr[fVar.c]);
                                sb.append(fVar.d == -1 ? "" : ", " + strArr[fVar.d]);
                                sb.append(" (guess: ");
                                sb.append(strArr[((Integer) pairGuessDataFormat.first).intValue()]);
                                sb.append(((Integer) pairGuessDataFormat.second).intValue() != -1 ? ", " + strArr[((Integer) pairGuessDataFormat.second).intValue()] : "");
                                sb.append(wja.d);
                            }
                        } else {
                            i8 = fVar.d;
                        }
                    }
                    String str4 = rc4.b;
                    switch (i8) {
                        case 1:
                            i9 = i12;
                            this.f[i13].put(str3, d.createByte(strReplaceAll));
                            break;
                        case 2:
                        case 7:
                            i9 = i12;
                            this.f[i13].put(str3, d.createString(strReplaceAll));
                            break;
                        case 3:
                            i9 = i12;
                            String[] strArrSplit = strReplaceAll.split(",", -1);
                            int[] iArr = new int[strArrSplit.length];
                            for (int i16 = i9; i16 < strArrSplit.length; i16++) {
                                iArr[i16] = Integer.parseInt(strArrSplit[i16]);
                            }
                            this.f[i13].put(str3, d.createUShort(iArr, this.h));
                            break;
                        case 4:
                            i9 = i12;
                            String[] strArrSplit2 = strReplaceAll.split(",", -1);
                            long[] jArr = new long[strArrSplit2.length];
                            for (int i17 = i9; i17 < strArrSplit2.length; i17++) {
                                jArr[i17] = Long.parseLong(strArrSplit2[i17]);
                            }
                            this.f[i13].put(str3, d.createULong(jArr, this.h));
                            break;
                        case 5:
                            String[] strArrSplit3 = strReplaceAll.split(",", -1);
                            h[] hVarArr = new h[strArrSplit3.length];
                            int i18 = 0;
                            while (i18 < strArrSplit3.length) {
                                String[] strArrSplit4 = strArrSplit3[i18].split(str4, -1);
                                hVarArr[i18] = new h((long) Double.parseDouble(strArrSplit4[0]), (long) Double.parseDouble(strArrSplit4[i11]));
                                i18++;
                                str4 = str4;
                                i11 = 1;
                            }
                            i9 = 0;
                            this.f[i13].put(str3, d.createURational(hVarArr, this.h));
                            break;
                        case 6:
                        case 8:
                        case 11:
                        default:
                            if (w) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("Data format isn't one of expected formats: ");
                                sb2.append(i8);
                            }
                            break;
                        case 9:
                            String[] strArrSplit5 = strReplaceAll.split(",", -1);
                            int[] iArr2 = new int[strArrSplit5.length];
                            for (int i19 = 0; i19 < strArrSplit5.length; i19++) {
                                iArr2[i19] = Integer.parseInt(strArrSplit5[i19]);
                            }
                            this.f[i13].put(str3, d.createSLong(iArr2, this.h));
                            i9 = 0;
                            break;
                        case 10:
                            String[] strArrSplit6 = strReplaceAll.split(",", -1);
                            h[] hVarArr2 = new h[strArrSplit6.length];
                            int i20 = i12;
                            while (i20 < strArrSplit6.length) {
                                String[] strArrSplit7 = strArrSplit6[i20].split(rc4.b, -1);
                                hVarArr2[i20] = new h((long) Double.parseDouble(strArrSplit7[i12]), (long) Double.parseDouble(strArrSplit7[i11]));
                                i20++;
                                i12 = 0;
                            }
                            this.f[i13].put(str3, d.createSRational(hVarArr2, this.h));
                            i9 = 0;
                            break;
                        case 12:
                            String[] strArrSplit8 = strReplaceAll.split(",", -1);
                            double[] dArr = new double[strArrSplit8.length];
                            for (int i21 = i12; i21 < strArrSplit8.length; i21++) {
                                dArr[i21] = Double.parseDouble(strArrSplit8[i21]);
                            }
                            this.f[i13].put(str3, d.createDouble(dArr, this.h));
                            break;
                    }
                } else {
                    this.f[i13].remove(str3);
                }
                i9 = i12;
            } else {
                i9 = i12;
            }
            i13++;
            i12 = i9;
            i10 = 2;
            i11 = 1;
        }
    }

    @fpd({fpd.a.LIBRARY})
    public void setDateTime(@kya Long l) {
        if (l == null) {
            throw new NullPointerException("Timestamp should not be null.");
        }
        if (l.longValue() < 0) {
            throw new IllegalArgumentException("Timestamp should a positive value.");
        }
        String string = Long.toString(l.longValue() % 1000);
        for (int length = string.length(); length < 3; length++) {
            string = u33.l + string;
        }
        setAttribute(U, m6.format(new Date(l.longValue())));
        setAttribute(r0, string);
    }

    public void setGpsInfo(Location location) {
        if (location == null) {
            return;
        }
        setAttribute(Y1, location.getProvider());
        setLatLong(location.getLatitude(), location.getLongitude());
        setAltitude(location.getAltitude());
        setAttribute(J1, "K");
        setAttribute(K1, new h((location.getSpeed() * TimeUnit.HOURS.toSeconds(1L)) / 1000.0f).toString());
        String[] strArrSplit = m6.format(new Date(location.getTime())).split("\\s+", -1);
        setAttribute(a2, strArrSplit[0]);
        setAttribute(E1, strArrSplit[1]);
    }

    public void setLatLong(double d8, double d9) {
        if (d8 < -90.0d || d8 > 90.0d || Double.isNaN(d8)) {
            throw new IllegalArgumentException("Latitude value " + d8 + " is not valid.");
        }
        if (d9 < -180.0d || d9 > 180.0d || Double.isNaN(d9)) {
            throw new IllegalArgumentException("Longitude value " + d9 + " is not valid.");
        }
        setAttribute(y1, d8 >= 0.0d ? "N" : R4);
        setAttribute(z1, convertDecimalDegree(Math.abs(d8)));
        setAttribute(A1, d9 >= 0.0d ? S4 : T4);
        setAttribute(B1, convertDecimalDegree(Math.abs(d9)));
    }

    public static class i extends b {
        public i(byte[] bArr) throws IOException {
            super(bArr);
            this.a.mark(Integer.MAX_VALUE);
        }

        public void seek(long j) throws IOException {
            int i = this.c;
            if (i > j) {
                this.c = 0;
                this.a.reset();
            } else {
                j -= (long) i;
            }
            skipFully((int) j);
        }

        public i(InputStream inputStream) throws IOException {
            super(inputStream);
            if (inputStream.markSupported()) {
                this.a.mark(Integer.MAX_VALUE);
                return;
            }
            throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
        }
    }

    @l1b
    public double[] getLatLong() {
        String attribute = getAttribute(z1);
        String attribute2 = getAttribute(y1);
        String attribute3 = getAttribute(B1);
        String attribute4 = getAttribute(A1);
        if (attribute == null || attribute2 == null || attribute3 == null || attribute4 == null) {
            return null;
        }
        try {
            return new double[]{convertRationalLatLonToDouble(attribute, attribute2), convertRationalLatLonToDouble(attribute3, attribute4)};
        } catch (IllegalArgumentException unused) {
            Log.w(v, "Latitude/longitude values are not parsable. " + String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", attribute, attribute2, attribute3, attribute4));
            return null;
        }
    }

    public static class f {
        public final int a;
        public final String b;
        public final int c;
        public final int d;

        public f(String str, int i, int i2) {
            this.b = str;
            this.a = i;
            this.c = i2;
            this.d = -1;
        }

        public boolean a(int i) {
            int i2;
            int i3 = this.c;
            if (i3 == 7 || i == 7 || i3 == i || (i2 = this.d) == i) {
                return true;
            }
            if ((i3 == 4 || i2 == 4) && i == 3) {
                return true;
            }
            if ((i3 == 9 || i2 == 9) && i == 8) {
                return true;
            }
            return (i3 == 12 || i2 == 12) && i == 11;
        }

        public f(String str, int i, int i2, int i3) {
            this.b = str;
            this.a = i;
            this.c = i2;
            this.d = i3;
        }
    }

    public b15(@kya String str) throws Throwable {
        f[][] fVarArr = d7;
        this.f = new HashMap[fVarArr.length];
        this.g = new HashSet(fVarArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        if (str != null) {
            initForFilename(str);
            return;
        }
        throw new NullPointerException("filename cannot be null");
    }

    public b15(@kya FileDescriptor fileDescriptor) throws Throwable {
        boolean z8;
        FileInputStream fileInputStream;
        Throwable th;
        f[][] fVarArr = d7;
        this.f = new HashMap[fVarArr.length];
        this.g = new HashSet(fVarArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        if (fileDescriptor != null) {
            this.c = null;
            this.a = null;
            if (isSeekableFD(fileDescriptor)) {
                this.b = fileDescriptor;
                try {
                    fileDescriptor = d15.a.b(fileDescriptor);
                    z8 = true;
                } catch (Exception e8) {
                    throw new IOException("Failed to duplicate file descriptor", e8);
                }
            } else {
                this.b = null;
                z8 = false;
            }
            try {
                fileInputStream = new FileInputStream(fileDescriptor);
                try {
                    loadAttributes(fileInputStream);
                    d15.c(fileInputStream);
                    if (z8) {
                        d15.b(fileDescriptor);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    d15.c(fileInputStream);
                    if (z8) {
                        d15.b(fileDescriptor);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                fileInputStream = null;
                th = th3;
            }
        } else {
            throw new NullPointerException("fileDescriptor cannot be null");
        }
    }

    public b15(@kya InputStream inputStream) throws IOException {
        this(inputStream, 0);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    public b15(@kya InputStream inputStream, int i8) throws IOException {
        f[][] fVarArr = d7;
        this.f = new HashMap[fVarArr.length];
        this.g = new HashSet(fVarArr.length);
        this.h = ByteOrder.BIG_ENDIAN;
        if (inputStream != null) {
            this.a = null;
            if (i8 == 1) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, k7.length);
                if (!isExifDataOnly(bufferedInputStream)) {
                    Log.w(v, "Given data does not follow the structure of an Exif-only data.");
                    return;
                }
                this.e = true;
                this.c = null;
                this.b = null;
                inputStream = bufferedInputStream;
            } else if (inputStream instanceof AssetManager.AssetInputStream) {
                this.c = (AssetManager.AssetInputStream) inputStream;
                this.b = null;
            } else if (inputStream instanceof FileInputStream) {
                FileInputStream fileInputStream = (FileInputStream) inputStream;
                if (isSeekableFD(fileInputStream.getFD())) {
                    this.c = null;
                    this.b = fileInputStream.getFD();
                } else {
                    this.c = null;
                    this.b = null;
                }
            } else {
                this.c = null;
                this.b = null;
            }
            loadAttributes(inputStream);
            return;
        }
        throw new NullPointerException("inputStream cannot be null");
    }
}
