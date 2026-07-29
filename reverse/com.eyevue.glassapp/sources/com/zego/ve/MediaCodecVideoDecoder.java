package com.zego.ve;

import android.graphics.SurfaceTexture;
import android.media.Image;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.view.Surface;
import androidx.media3.exoplayer.i;
import com.arthenica.ffmpegkit.StreamInformation;
import defpackage.pxf;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
@pxf(16)
public class MediaCodecVideoDecoder {
    private static final int DEQUEUE_INPUT_TIMEOUT = 500000;
    private static final String FORMAT_KEY_CROP_BOTTOM = "crop-bottom";
    private static final String FORMAT_KEY_CROP_LEFT = "crop-left";
    private static final String FORMAT_KEY_CROP_RIGHT = "crop-right";
    private static final String FORMAT_KEY_CROP_TOP = "crop-top";
    private static final String FORMAT_KEY_SLICE_HEIGHT = "slice-height";
    private static final String FORMAT_KEY_STRIDE = "stride";
    private static final String H264_MIME_TYPE = "video/avc";
    private static final String HEVC_MIME_TYPE = "video/hevc";
    private static final int MAX_QUEUED_OUTPUTBUFFERS = 3;
    private static final int MEDIA_CODEC_RELEASE_TIMEOUT_MS = 5000;
    private static final String TAG = "MediaCodecVideoDecoder";
    private static final int VIDEO_CODEC_H264 = 2;
    private static final int VIDEO_CODEC_HEVC = 3;
    private static final int VIDEO_CODEC_VP8 = 0;
    private static final int VIDEO_CODEC_VP9 = 1;
    private static final String VP8_MIME_TYPE = "video/x-vnd.on2.vp8";
    private static final String VP9_MIME_TYPE = "video/x-vnd.on2.vp9";
    private static int codecErrors;
    private static MediaCodecVideoDecoderErrorCallback errorCallback;
    private static MediaCodecVideoDecoder runningInstance;
    private int colorFormat;
    private int cropLeft;
    private int cropTop;
    private boolean hasDecodedFirstFrame;
    private int height;
    private ByteBuffer[] inputBuffers;
    private boolean isImageReader;
    private ByteBuffer[] outputBuffers;
    private int sliceHeight;
    private int stride;
    private int width;
    private static Set<String> hwDecoderDisabledTypes = new HashSet();
    private static final String[] supportedVp8HwCodecPrefixes = {"OMX.qcom.", "OMX.hisi.", "OMX.IMG.", "OMX.Nvidia.", "OMX.Exynos.", "OMX.Intel."};
    private static final String[] supportedVp9HwCodecPrefixes = {"OMX.qcom.", "OMX.Exynos."};
    private static final String[] supportedH264HwCodecPrefixes = {"OMX.qcom.", "OMX.Exynos.", "OMX.MTK.", "OMX.hisi.", "OMX.IMG.", "OMX.k3.", "OMX.TI.", "OMX.rk.", "OMX.amlogic.", "OMX.Intel.", "OMX.Nvidia.", "OMX.allwinner.", "OMX.MS.", "OMX.realtek.", "OMX.Freescale.", "OMX.sprd.", "c2.qti.", "c2.exynos.", "c2.mtk.", "c2.rk."};
    private static final String[] supportedHEVCHwCodecPrefixes = {"OMX.qcom.", "OMX.hisi.", "OMX.IMG.", "OMX.Intel.", "OMX.MTK", "OMX.Exynos.", "c2.qti.", "c2.exynos.", "c2.mtk.", "c2.rk."};
    private static final int COLOR_FormatYUV420Flexible = 2135033992;
    private static final int COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m = 2141391876;
    private static final int COLOR_QCOM_FormatYUV420PackedSemiPlanar64x32Tile2m8ka = 2141391875;
    private static final int[] supportedColorList = {19, COLOR_FormatYUV420Flexible, 21, 2141391872, COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m, COLOR_QCOM_FormatYUV420PackedSemiPlanar64x32Tile2m8ka, 2130706688, 2130708361};
    private static final int[] supportedSurfaceColorList = {2130708361, COLOR_FormatYUV420Flexible};
    private static boolean enableWhitelist = true;
    private static final String[] HW_BLACKLISTS = {"omx.google.", "omx.ffmpeg.", "omx.pv", "omx.k3.ffmpeg.", "omx.avcodec.", "omx.ittiam.", "omx.sec.avc.sw.", "omx.marvell.video.h264decoder", "c2.android."};
    private static final String[] HW_SURFACE_BLACKLISTS = {"OMX.MS.", "OMX.MTK"};
    private static final String[] H264_HW_EXCEPTION_MODELS = {"V1818CA"};
    private static final String[] H265_HW_EXCEPTION_MODELS = {"V1818CA"};
    private Thread mediaCodecThread = null;
    private MediaCodec mediaCodec = null;
    private String codecName = null;
    private Surface currentSurface = null;

    public static class DecoderProperties {
        public final String codecName;
        public final int colorFormat;

        public DecoderProperties(String str, int i) {
            this.codecName = str;
            this.colorFormat = i;
        }
    }

    public interface MediaCodecVideoDecoderErrorCallback {
        void onMediaCodecVideoDecoderCriticalError(int i);
    }

    private void checkOnMediaCodecThread() throws IllegalStateException {
        if (this.mediaCodecThread.getId() == Thread.currentThread().getId()) {
            return;
        }
        throw new IllegalStateException("MediaCodecVideoDecoder previously operated on " + this.mediaCodecThread + " but is now called on " + Thread.currentThread());
    }

    private int dequeueInputBuffer() {
        checkOnMediaCodecThread();
        try {
            return this.mediaCodec.dequeueInputBuffer(i.N2);
        } catch (IllegalStateException e) {
            android.util.Log.e(TAG, "dequeueIntputBuffer failed", e);
            return -2;
        }
    }

    private DecodedOutputBuffer dequeueOutputBuffer(int i) {
        int integer;
        int integer2;
        int integer3;
        int integer4;
        checkOnMediaCodecThread();
        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        while (true) {
            int iDequeueOutputBuffer = this.mediaCodec.dequeueOutputBuffer(bufferInfo, TimeUnit.MILLISECONDS.toMicros(i));
            if (iDequeueOutputBuffer != -3) {
                if (iDequeueOutputBuffer != -2) {
                    if (iDequeueOutputBuffer == -1) {
                        return null;
                    }
                    boolean z = !this.hasDecodedFirstFrame;
                    this.hasDecodedFirstFrame = true;
                    boolean z2 = (bufferInfo.flags & 4) != 0;
                    if (this.colorFormat == COLOR_FormatYUV420Flexible) {
                        Image.Plane[] planes = this.mediaCodec.getOutputImage(iDequeueOutputBuffer).getPlanes();
                        return new DecodedOutputBuffer(iDequeueOutputBuffer, planes[0].getBuffer(), planes[1].getBuffer(), planes[2].getBuffer(), planes[0].getRowStride(), planes[1].getRowStride(), planes[2].getRowStride(), planes[1].getPixelStride() == 1 && planes[2].getPixelStride() == 1, bufferInfo.presentationTimeUs, z, z2);
                    }
                    ByteBuffer byteBuffer = getByteBuffer(false, iDequeueOutputBuffer);
                    byteBuffer.position(bufferInfo.offset);
                    byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                    return new DecodedOutputBuffer(iDequeueOutputBuffer, byteBuffer, bufferInfo.presentationTimeUs, z, z2);
                }
                MediaFormat outputFormat = this.mediaCodec.getOutputFormat();
                StringBuilder sb = new StringBuilder();
                sb.append("Decoder format changed: ");
                sb.append(outputFormat.toString());
                if (outputFormat.containsKey("crop-left") && outputFormat.containsKey("crop-right") && outputFormat.containsKey("crop-bottom") && outputFormat.containsKey("crop-top")) {
                    this.cropTop = outputFormat.getInteger("crop-top");
                    this.cropLeft = outputFormat.getInteger("crop-left");
                    integer = (outputFormat.getInteger("crop-right") - this.cropLeft) + 1;
                    integer2 = (outputFormat.getInteger("crop-bottom") - this.cropTop) + 1;
                } else {
                    this.cropTop = 0;
                    this.cropLeft = 0;
                    integer = 0;
                    integer2 = 0;
                }
                if (outputFormat.containsKey(StreamInformation.KEY_WIDTH) && outputFormat.containsKey(StreamInformation.KEY_HEIGHT)) {
                    integer3 = outputFormat.getInteger(StreamInformation.KEY_WIDTH);
                    integer4 = outputFormat.getInteger(StreamInformation.KEY_HEIGHT);
                } else {
                    integer3 = 0;
                    integer4 = 0;
                }
                if (!this.hasDecodedFirstFrame) {
                    if (integer3 != 0 && integer4 != 0 && integer3 <= this.width && integer4 <= this.height) {
                        this.width = integer3;
                        this.height = integer4;
                    }
                    if (integer != 0 && integer2 != 0 && integer <= this.width && integer2 <= this.height) {
                        this.width = integer;
                        this.height = integer2;
                    }
                } else if (integer3 != this.width || integer4 != this.height) {
                    throw new RuntimeException("Unexpected size change. Configured " + this.width + "*" + this.height + ". New " + integer3 + "*" + integer4);
                }
                if (integer4 != 0) {
                    this.sliceHeight = integer4;
                }
                if (this.codecName.startsWith("OMX.rk") && this.colorFormat == 21) {
                    this.colorFormat = 21;
                } else if (outputFormat.containsKey("color-format")) {
                    this.colorFormat = outputFormat.getInteger("color-format");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Color: 0x");
                    sb2.append(Integer.toHexString(this.colorFormat));
                }
                if (outputFormat.containsKey(FORMAT_KEY_STRIDE)) {
                    this.stride = outputFormat.getInteger(FORMAT_KEY_STRIDE);
                } else {
                    this.stride = integer3;
                }
                if (outputFormat.containsKey(FORMAT_KEY_SLICE_HEIGHT)) {
                    this.sliceHeight = outputFormat.getInteger(FORMAT_KEY_SLICE_HEIGHT);
                }
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Output frame stride and slice height: ");
                sb3.append(this.stride);
                sb3.append(" x ");
                sb3.append(this.sliceHeight);
                this.stride = Math.max(this.width, this.stride);
                int i2 = this.colorFormat;
                if ((19 == i2 || 21 == i2) && integer4 != this.sliceHeight) {
                    this.sliceHeight = this.height;
                } else {
                    this.sliceHeight = Math.max(this.height, this.sliceHeight);
                }
                this.hasDecodedFirstFrame = false;
            }
        }
    }

    public static void disableH264HwCodec() {
        android.util.Log.w(TAG, "H.264 decoding is disabled by application.");
        hwDecoderDisabledTypes.add("video/avc");
    }

    public static void disableHEVCHwCodec() {
        android.util.Log.w(TAG, "HEVC decoding is disabled by application.");
        hwDecoderDisabledTypes.add("video/hevc");
    }

    public static void disableVp8HwCodec() {
        android.util.Log.w(TAG, "VP8 decoding is disabled by application.");
        hwDecoderDisabledTypes.add("video/x-vnd.on2.vp8");
    }

    public static void disableVp9HwCodec() {
        android.util.Log.w(TAG, "VP9 decoding is disabled by application.");
        hwDecoderDisabledTypes.add("video/x-vnd.on2.vp9");
    }

    private static DecoderProperties findDecoder(String str, String[] strArr, int[] iArr) {
        String name;
        boolean z;
        StringBuilder sb = new StringBuilder();
        sb.append("Trying to find HW decoder for mime ");
        sb.append(str);
        if (str.equals("video/avc")) {
            List listAsList = Arrays.asList(H264_HW_EXCEPTION_MODELS);
            String str2 = Build.MODEL;
            if (listAsList.contains(str2)) {
                android.util.Log.w(TAG, "Model: " + str2 + " has black listed H.264 decoder.");
                return null;
            }
        } else if (str.equals("video/hevc")) {
            List listAsList2 = Arrays.asList(H265_HW_EXCEPTION_MODELS);
            String str3 = Build.MODEL;
            if (listAsList2.contains(str3)) {
                android.util.Log.w(TAG, "Model: " + str3 + " has black listed H.265 decoder.");
                return null;
            }
        }
        for (int i = 0; i < MediaCodecList.getCodecCount(); i++) {
            try {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                if (!codecInfoAt.isEncoder()) {
                    String[] supportedTypes = codecInfoAt.getSupportedTypes();
                    int length = supportedTypes.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            name = null;
                            break;
                        }
                        if (supportedTypes[i2].equals(str)) {
                            name = codecInfoAt.getName();
                            break;
                        }
                        i2++;
                    }
                    if (name != null) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Found candidate decoder ");
                        sb2.append(name);
                        boolean z2 = true;
                        if (enableWhitelist) {
                            int length2 = strArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= length2) {
                                    z2 = false;
                                    break;
                                }
                                if (name.startsWith(strArr[i3])) {
                                    break;
                                }
                                i3++;
                            }
                        } else {
                            String lowerCase = name.toLowerCase();
                            String[] strArr2 = HW_BLACKLISTS;
                            int length3 = strArr2.length;
                            int i4 = 0;
                            while (true) {
                                if (i4 >= length3) {
                                    z = false;
                                    break;
                                }
                                if (lowerCase.startsWith(strArr2[i4])) {
                                    z = true;
                                    break;
                                }
                                i4++;
                            }
                            z2 = true ^ z;
                        }
                        if (z2) {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(str);
                            for (int i5 : capabilitiesForType.colorFormats) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append("Color: 0x");
                                sb3.append(Integer.toHexString(i5));
                            }
                            for (int i6 : iArr) {
                                for (int i7 : capabilitiesForType.colorFormats) {
                                    if (i7 == i6) {
                                        StringBuilder sb4 = new StringBuilder();
                                        sb4.append("Found target decoder ");
                                        sb4.append(name);
                                        sb4.append(". Color: 0x");
                                        sb4.append(Integer.toHexString(i7));
                                        return new DecoderProperties(name, i7);
                                    }
                                }
                            }
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        StringBuilder sb5 = new StringBuilder();
        sb5.append("No HW decoder found for mime ");
        sb5.append(str);
        return null;
    }

    private void flush() {
        if (this.mediaCodecThread == null || this.mediaCodec == null) {
            return;
        }
        checkOnMediaCodecThread();
        try {
            this.mediaCodec.flush();
        } catch (Exception e) {
            android.util.Log.e(TAG, "Media decoder flush failed", e);
        }
    }

    public static String getCodecName() {
        return findDecoder("video/avc", supportedH264HwCodecPrefixes, supportedColorList).codecName;
    }

    private int getColorFormat(int i, Object obj) {
        DecoderProperties decoderInfo;
        String str;
        if (i != 0) {
            str = "h264";
            if (i == 2) {
                decoderInfo = getDecoderInfo("video/avc", supportedH264HwCodecPrefixes, obj != null);
            } else if (i != 3) {
                decoderInfo = null;
            } else {
                decoderInfo = getDecoderInfo("video/hevc", supportedHEVCHwCodecPrefixes, obj != null);
                str = "hevc";
            }
        } else {
            decoderInfo = getDecoderInfo("video/x-vnd.on2.vp8", supportedVp8HwCodecPrefixes, obj != null);
            str = "vp8";
        }
        if (decoderInfo == null) {
            return 0;
        }
        int i2 = decoderInfo.colorFormat;
        if (ImageReader.class.isInstance(obj) && decoderInfo.codecName.startsWith("OMX")) {
            i2 = COLOR_FormatYUV420Flexible;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("getColorFormat, codec: ");
        sb.append(str);
        sb.append(" Color: 0x");
        sb.append(Integer.toHexString(decoderInfo.colorFormat));
        return i2;
    }

    private DecoderProperties getDecoderInfo(String str, String[] strArr, boolean z) {
        String name;
        boolean z2;
        if (str.equals("video/avc")) {
            List listAsList = Arrays.asList(H264_HW_EXCEPTION_MODELS);
            String str2 = Build.MODEL;
            if (listAsList.contains(str2)) {
                android.util.Log.w(TAG, "Model: " + str2 + " has black listed H.264 decoder.");
                return null;
            }
        } else if (str.equals("video/hevc")) {
            List listAsList2 = Arrays.asList(H265_HW_EXCEPTION_MODELS);
            String str3 = Build.MODEL;
            if (listAsList2.contains(str3)) {
                android.util.Log.w(TAG, "Model: " + str3 + " has black listed H.265 decoder.");
                return null;
            }
        }
        for (int i = 0; i < MediaCodecList.getCodecCount(); i++) {
            try {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                if (!codecInfoAt.isEncoder()) {
                    String[] supportedTypes = codecInfoAt.getSupportedTypes();
                    int length = supportedTypes.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            name = null;
                            break;
                        }
                        if (supportedTypes[i2].equals(str)) {
                            name = codecInfoAt.getName();
                            break;
                        }
                        i2++;
                    }
                    if (name != null) {
                        boolean z3 = true;
                        if (enableWhitelist) {
                            int length2 = strArr.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 >= length2) {
                                    z3 = false;
                                    break;
                                }
                                if (name.startsWith(strArr[i3])) {
                                    break;
                                }
                                i3++;
                            }
                        } else {
                            String lowerCase = name.toLowerCase();
                            String[] strArr2 = HW_BLACKLISTS;
                            int length3 = strArr2.length;
                            int i4 = 0;
                            while (true) {
                                if (i4 >= length3) {
                                    z2 = false;
                                    break;
                                }
                                if (lowerCase.startsWith(strArr2[i4])) {
                                    z2 = true;
                                    break;
                                }
                                i4++;
                            }
                            z3 = true ^ z2;
                        }
                        if (z3) {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(str);
                            if (z) {
                                for (int i5 : capabilitiesForType.colorFormats) {
                                    if (i5 >= 1879048192) {
                                        return new DecoderProperties(name, i5);
                                    }
                                }
                            } else {
                                for (int i6 : capabilitiesForType.colorFormats) {
                                    for (int i7 : supportedColorList) {
                                        if (i6 == i7) {
                                            return new DecoderProperties(name, i6);
                                        }
                                    }
                                }
                            }
                            return new DecoderProperties(name, capabilitiesForType.colorFormats[0]);
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    private Surface getSurface(Object obj, int i, int i2) {
        if (SurfaceTexture.class.isInstance(obj)) {
            this.isImageReader = false;
            SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
            surfaceTexture.setDefaultBufferSize(i, i2);
            this.currentSurface = new Surface(surfaceTexture);
        } else if (ImageReader.class.isInstance(obj)) {
            this.isImageReader = true;
            this.currentSurface = ((ImageReader) obj).getSurface();
        }
        return this.currentSurface;
    }

    private boolean initDecode(int i, int i2, int i3, ByteBuffer byteBuffer, Object obj, boolean z) {
        String str;
        DecoderProperties decoderPropertiesFindDecoder;
        String str2;
        if (this.mediaCodecThread != null) {
            return false;
        }
        if (i == 0) {
            str = "video/x-vnd.on2.vp8";
            decoderPropertiesFindDecoder = findDecoder("video/x-vnd.on2.vp8", supportedVp8HwCodecPrefixes, supportedColorList);
            str2 = "vp8";
        } else if (i == 2) {
            decoderPropertiesFindDecoder = findDecoder("video/avc", supportedH264HwCodecPrefixes, supportedColorList);
            str2 = "h264";
            str = "video/avc";
        } else if (i != 3) {
            str2 = "h264";
            str = "";
            decoderPropertiesFindDecoder = null;
        } else {
            str = "video/hevc";
            decoderPropertiesFindDecoder = findDecoder("video/hevc", supportedHEVCHwCodecPrefixes, supportedColorList);
            str2 = "hevc";
        }
        if (decoderPropertiesFindDecoder == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Java initDecode, codec: ");
        sb.append(str2);
        sb.append(" Color: 0x");
        sb.append(Integer.toHexString(decoderPropertiesFindDecoder.colorFormat));
        runningInstance = this;
        this.mediaCodecThread = Thread.currentThread();
        try {
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, i2, i3);
            if (obj == null) {
                mediaFormatCreateVideoFormat.setInteger("color-format", decoderPropertiesFindDecoder.colorFormat);
            } else if (SurfaceTexture.class.isInstance(obj)) {
                this.isImageReader = false;
                SurfaceTexture surfaceTexture = (SurfaceTexture) obj;
                surfaceTexture.setDefaultBufferSize(i2, i3);
                this.currentSurface = new Surface(surfaceTexture);
            } else if (ImageReader.class.isInstance(obj)) {
                this.isImageReader = true;
                this.currentSurface = ((ImageReader) obj).getSurface();
                mediaFormatCreateVideoFormat.setInteger("color-format", decoderPropertiesFindDecoder.codecName.startsWith("OMX") ? COLOR_FormatYUV420Flexible : decoderPropertiesFindDecoder.colorFormat);
            }
            if (byteBuffer != null) {
                mediaFormatCreateVideoFormat.setByteBuffer("csd-0", byteBuffer);
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Format: ");
            sb2.append(mediaFormatCreateVideoFormat);
            MediaCodec mediaCodecCreateByCodecName = MediaCodecVideoEncoder.createByCodecName(decoderPropertiesFindDecoder.codecName);
            this.mediaCodec = mediaCodecCreateByCodecName;
            if (mediaCodecCreateByCodecName == null) {
                android.util.Log.e(TAG, "Can not create media decoder: " + str2);
                return false;
            }
            if (z && decoderPropertiesFindDecoder.codecName.contains("OMX.hisi")) {
                mediaFormatCreateVideoFormat.setInteger("vendor.hisi-ext-low-latency-video-dec.video-scene-for-low-latency-req", 1);
                mediaFormatCreateVideoFormat.setInteger("vendor.hisi-ext-low-latency-video-dec.video-scene-for-low-latency-rdy", -1);
            }
            this.mediaCodec.configure(mediaFormatCreateVideoFormat, this.currentSurface, (MediaCrypto) null, 0);
            this.mediaCodec.start();
            String str3 = decoderPropertiesFindDecoder.codecName;
            this.codecName = str3;
            this.colorFormat = decoderPropertiesFindDecoder.colorFormat;
            this.hasDecodedFirstFrame = false;
            this.width = i2;
            this.height = i3;
            if (z && !str3.contains("OMX.hisi")) {
                Bundle bundle = new Bundle();
                bundle.putInt("low-latency", 1);
                this.mediaCodec.setParameters(bundle);
            }
            return true;
        } catch (Error e) {
            android.util.Log.e(TAG, "initDecode failed", e);
            printStackTrace();
            return false;
        } catch (Exception e2) {
            android.util.Log.e(TAG, "initDecode failed", e2);
            return false;
        }
    }

    public static boolean isH264HwSupported(boolean z) {
        enableWhitelist = z;
        return (hwDecoderDisabledTypes.contains("video/avc") || findDecoder("video/avc", supportedH264HwCodecPrefixes, supportedColorList) == null) ? false : true;
    }

    public static boolean isH264HwSupportedUsingTextures() {
        boolean z;
        DecoderProperties decoderPropertiesFindDecoder = findDecoder("video/avc", supportedH264HwCodecPrefixes, supportedSurfaceColorList);
        if (decoderPropertiesFindDecoder == null) {
            z = false;
            break;
        }
        String[] strArr = HW_SURFACE_BLACKLISTS;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                z = true;
                break;
            }
            if (decoderPropertiesFindDecoder.codecName.startsWith(strArr[i])) {
                z = false;
                break;
            }
            i++;
        }
        return (hwDecoderDisabledTypes.contains("video/avc") || decoderPropertiesFindDecoder == null || !z) ? false : true;
    }

    public static boolean isHEVCHwSupported(boolean z) {
        enableWhitelist = z;
        return (hwDecoderDisabledTypes.contains("video/hevc") || findDecoder("video/hevc", supportedHEVCHwCodecPrefixes, supportedColorList) == null) ? false : true;
    }

    public static boolean isVp8HwSupported(boolean z) {
        return (hwDecoderDisabledTypes.contains("video/x-vnd.on2.vp8") || findDecoder("video/x-vnd.on2.vp8", supportedVp8HwCodecPrefixes, supportedColorList) == null) ? false : true;
    }

    public static boolean isVp9HwSupported(boolean z) {
        return (hwDecoderDisabledTypes.contains("video/x-vnd.on2.vp9") || findDecoder("video/x-vnd.on2.vp9", supportedVp9HwCodecPrefixes, supportedColorList) == null) ? false : true;
    }

    public static void printStackTrace() {
        Thread thread;
        MediaCodecVideoDecoder mediaCodecVideoDecoder = runningInstance;
        if (mediaCodecVideoDecoder == null || (thread = mediaCodecVideoDecoder.mediaCodecThread) == null) {
            return;
        }
        StackTraceElement[] stackTrace = thread.getStackTrace();
        if (stackTrace.length > 0) {
            for (StackTraceElement stackTraceElement : stackTrace) {
                stackTraceElement.toString();
            }
        }
    }

    private boolean queueConfig(int i, int i2) {
        checkOnMediaCodecThread();
        try {
            ByteBuffer byteBuffer = getByteBuffer(true, i);
            byteBuffer.position(0);
            byteBuffer.limit(i2);
            this.mediaCodec.queueInputBuffer(i, 0, i2, 0L, 2);
            return true;
        } catch (IllegalStateException e) {
            android.util.Log.e(TAG, "decode failed", e);
            return false;
        }
    }

    private boolean queueEOS(int i) {
        checkOnMediaCodecThread();
        try {
            ByteBuffer byteBuffer = getByteBuffer(true, i);
            byteBuffer.position(0);
            byteBuffer.limit(0);
            this.mediaCodec.queueInputBuffer(i, 0, 0, 0L, 4);
            return true;
        } catch (IllegalStateException e) {
            android.util.Log.e(TAG, "decode failed", e);
            return false;
        }
    }

    private boolean queueInputBuffer(int i, int i2, long j) {
        checkOnMediaCodecThread();
        try {
            ByteBuffer byteBuffer = getByteBuffer(true, i);
            byteBuffer.position(0);
            byteBuffer.limit(i2);
            this.mediaCodec.queueInputBuffer(i, 0, i2, j, 0);
            return true;
        } catch (IllegalStateException e) {
            android.util.Log.e(TAG, "decode failed", e);
            return false;
        }
    }

    private void release() {
        if (this.mediaCodecThread == null || this.mediaCodec == null) {
            return;
        }
        checkOnMediaCodecThread();
        if (this.mediaCodec != null) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            final Surface surface = !this.isImageReader ? this.currentSurface : null;
            this.currentSurface = null;
            final MediaCodec mediaCodec = this.mediaCodec;
            this.mediaCodec = null;
            new Thread(new Runnable() { // from class: com.zego.ve.MediaCodecVideoDecoder.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        try {
                            mediaCodec.stop();
                        } catch (Exception e) {
                            android.util.Log.e(MediaCodecVideoDecoder.TAG, "Media decoder stop failed", e);
                        }
                        mediaCodec.release();
                        Surface surface2 = surface;
                        if (surface2 != null) {
                            surface2.release();
                        }
                        countDownLatch.countDown();
                    } catch (Throwable th) {
                        mediaCodec.release();
                        throw th;
                    }
                }
            }).start();
            if (!ThreadUtils.awaitUninterruptibly(countDownLatch, 5000L)) {
                android.util.Log.e(TAG, "Media decoder release timeout");
                codecErrors++;
                if (errorCallback != null) {
                    android.util.Log.e(TAG, "Invoke codec error callback. Errors: " + codecErrors);
                    errorCallback.onMediaCodecVideoDecoderCriticalError(codecErrors);
                }
            }
        }
        this.mediaCodecThread = null;
        runningInstance = null;
    }

    public static void setErrorCallback(MediaCodecVideoDecoderErrorCallback mediaCodecVideoDecoderErrorCallback) {
        errorCallback = mediaCodecVideoDecoderErrorCallback;
    }

    private boolean surfaceIsImageReader(Object obj) {
        return ImageReader.class.isInstance(obj);
    }

    @pxf(21)
    public ByteBuffer getByteBuffer(boolean z, int i) {
        return z ? this.mediaCodec.getInputBuffer(i) : this.mediaCodec.getOutputBuffer(i);
    }

    public boolean returnDecodedOutputBuffer(int i) {
        checkOnMediaCodecThread();
        try {
            this.mediaCodec.releaseOutputBuffer(i, this.currentSurface != null);
            return true;
        } catch (IllegalStateException e) {
            android.util.Log.e(TAG, "releaseOutputBuffer failed", e);
            return false;
        }
    }

    @pxf(21)
    public boolean returnDecodedOutputBufferWithTS(int i, long j) {
        checkOnMediaCodecThread();
        try {
            this.mediaCodec.releaseOutputBuffer(i, j);
            return true;
        } catch (IllegalStateException e) {
            android.util.Log.e(TAG, "releaseOutputBuffer failed", e);
            return false;
        }
    }

    public static class DecodedOutputBuffer {
        private ByteBuffer buffer;
        private final boolean eos;
        public final boolean formatChanged;
        private final int index;
        private boolean isI420;
        private final long presentationTimeStampUs;
        private ByteBuffer uBuffer;
        private int uStride;
        private ByteBuffer vBuffer;
        private int vStride;
        private ByteBuffer yBuffer;
        private int yStride;

        public DecodedOutputBuffer(int i, ByteBuffer byteBuffer, long j, boolean z, boolean z2) {
            this.index = i;
            this.buffer = byteBuffer;
            this.presentationTimeStampUs = j;
            this.formatChanged = z;
            this.eos = z2;
        }

        public DecodedOutputBuffer(int i, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i2, int i3, int i4, boolean z, long j, boolean z2, boolean z3) {
            this.index = i;
            this.yBuffer = byteBuffer;
            this.uBuffer = byteBuffer2;
            this.vBuffer = byteBuffer3;
            this.yStride = i2;
            this.uStride = i3;
            this.vStride = i4;
            this.presentationTimeStampUs = j;
            this.formatChanged = z2;
            this.eos = z3;
        }
    }
}
