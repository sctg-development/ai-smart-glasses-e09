package defpackage;

import android.media.MediaMetadataRetriever;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ptb {

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.values().length];
            a = iArr;
            try {
                iArr[d.FULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[d.MIN_SEC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[d.HMS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static class c {
        public static final int a = 8000;
        public static final int b = 16000;
        public static final int c = 44100;
        public static final int d = 48000;
        public static final int e = 1;
        public static final int f = 2;
        public static final int g = 8;
        public static final int h = 16;
        public static final int i = 24;
        public static final int j = 32;
    }

    public enum d {
        FULL,
        MIN_SEC,
        HMS
    }

    public static class e {
        public boolean a;
        public List<String> b;
        public String c;

        public e(boolean z, List<String> list, String str) {
            this.a = z;
            this.b = list;
            this.c = str;
        }

        public List<String> getErrors() {
            return this.b;
        }

        public String getRecommendedFix() {
            return this.c;
        }

        public boolean isValid() {
            return this.a;
        }
    }

    public static double calculateDuration(long j, int i, int i2, int i3) {
        if (j <= 0 || i <= 0 || i2 <= 0 || i3 <= 0) {
            return 0.0d;
        }
        return j / (((double) (i * i2)) * (((double) i3) / 8.0d));
    }

    public static double calculateDurationFromAudioRecord(long j, b bVar) {
        return calculateDuration(j, bVar.getSampleRate(), bVar.getChannels(), bVar.getBitsPerSample());
    }

    public static double calculateDurationFromBytes(byte[] bArr, b bVar) {
        if (bArr == null || bArr.length == 0) {
            return 0.0d;
        }
        return calculateDuration(bArr.length, bVar.getSampleRate(), bVar.getChannels(), bVar.getBitsPerSample());
    }

    public static double calculateDurationFromRawPcm(File file, b bVar) {
        if (file == null || !file.exists()) {
            return 0.0d;
        }
        return calculateDuration(file.length(), bVar.getSampleRate(), bVar.getChannels(), bVar.getBitsPerSample());
    }

    public static double calculateDurationFromWav(File file) throws Throwable {
        if (file == null || !file.exists() || file.length() < 44) {
            return -1.0d;
        }
        RandomAccessFile randomAccessFile = null;
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
                try {
                    byte[] bArr = new byte[44];
                    randomAccessFile2.readFully(bArr);
                    if (!isValidWavHeader(bArr)) {
                        try {
                            randomAccessFile2.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        return -1.0d;
                    }
                    double dCalculateDuration = calculateDuration(parseDataSize(bArr), parseSampleRate(bArr), parseChannels(bArr), parseBitsPerSample(bArr));
                    try {
                        randomAccessFile2.close();
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                    return dCalculateDuration;
                } catch (IOException e4) {
                    e = e4;
                    randomAccessFile = randomAccessFile2;
                    e.printStackTrace();
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    return -1.0d;
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e6) {
                            e6.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e7) {
                e = e7;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static long calculateVoiceNoteDuration(long j) {
        StringBuilder sb = new StringBuilder();
        sb.append("totalBytes:");
        sb.append(j);
        if (j <= 0) {
            return 0L;
        }
        long jFloor = (long) Math.floor(j / (((double) 44100) * (((double) 16) / 8.0d)));
        StringBuilder sb2 = new StringBuilder();
        sb2.append("calculateVoiceNoteDuration audioDuration:");
        sb2.append(jFloor);
        sb2.append(",totalBytes:");
        sb2.append(j);
        return jFloor;
    }

    public static long estimateMp3FileSize(double d2, int i) {
        return (long) ((((double) (i * 1000)) / 8.0d) * d2);
    }

    public static String formatDuration(double d2, d dVar) {
        long j = (long) (d2 * 1000.0d);
        int i = a.a[dVar.ordinal()];
        if (i == 1) {
            return String.format("%.3f 秒", Double.valueOf(d2));
        }
        if (i == 2) {
            return String.format("%d:%05.2f", Long.valueOf(j / 60000), Double.valueOf((j % 60000) / 1000.0d));
        }
        if (i != 3) {
            return String.format("%.3f 秒", Double.valueOf(d2));
        }
        return String.format("%02d:%02d:%05.2f", Long.valueOf(j / 3600000), Long.valueOf((j % 3600000) / 60000), Double.valueOf((j % 60000) / 1000.0d));
    }

    public static long getMp3Duration(String str) {
        if (str == null || str.isEmpty()) {
            return -1L;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
            long j = strExtractMetadata != null ? Long.parseLong(strExtractMetadata) : -1L;
            if (j == -1) {
                return -1L;
            }
            return (long) Math.floor(j / 1000.0d);
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1L;
        } finally {
            try {
                mediaMetadataRetriever.release();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        }
    }

    private static String getRecommendedFix(List<String> list) {
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            if (str.contains("采样率")) {
                if (sb.length() > 0) {
                    sb.append("；");
                }
                sb.append("建议使用标准采样率：8000, 16000, 44100, 48000");
            }
            if (str.contains("声道数")) {
                if (sb.length() > 0) {
                    sb.append("；");
                }
                sb.append("建议使用：1（单声道）或2（立体声）");
            }
            if (str.contains("位深度")) {
                if (sb.length() > 0) {
                    sb.append("；");
                }
                sb.append("建议使用：16位（兼容性最好）");
            }
        }
        return sb.toString();
    }

    private static boolean isValidWavHeader(byte[] bArr) {
        if (bArr != null && bArr.length >= 44 && "RIFF".equals(new String(bArr, 0, 4)) && "WAVE".equals(new String(bArr, 8, 4)) && "fmt ".equals(new String(bArr, 12, 4))) {
            return "data".equals(new String(bArr, 36, 4));
        }
        return false;
    }

    private static int parseBitsPerSample(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 34, 2);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getShort() & czg.d;
    }

    private static int parseChannels(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 22, 2);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getShort() & czg.d;
    }

    private static int parseDataSize(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 40, 4);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getInt();
    }

    private static int parseSampleRate(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 24, 4);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferWrap.getInt();
    }

    public static e validateAudioParams(b bVar) {
        ArrayList arrayList = new ArrayList();
        if (!Arrays.asList(8000, 11025, 16000, 22050, Integer.valueOf(oxc.h), 44100, 48000, 96000).contains(Integer.valueOf(bVar.getSampleRate()))) {
            arrayList.add("非标准采样率: " + bVar.getSampleRate() + "Hz");
        }
        if (bVar.getChannels() != 1 && bVar.getChannels() != 2) {
            arrayList.add("声道数必须为1或2: " + bVar.getChannels());
        }
        if (!Arrays.asList(8, 16, 24, 32).contains(Integer.valueOf(bVar.getBitsPerSample()))) {
            arrayList.add("不支持的位深度: " + bVar.getBitsPerSample() + "位");
        }
        return new e(arrayList.isEmpty(), arrayList, !arrayList.isEmpty() ? getRecommendedFix(arrayList) : null);
    }

    public static double calculateDuration(long j, int i) {
        return calculateDuration(j, i, 1, 16);
    }

    public static long estimateMp3FileSize(double d2) {
        return estimateMp3FileSize(d2, 128);
    }

    public static class b {
        public int a;
        public int b;
        public int c;

        public b() {
            this.a = 44100;
            this.b = 1;
            this.c = 16;
        }

        public int getBitsPerSample() {
            return this.c;
        }

        public int getBytesPerSample() {
            return this.b * (this.c / 8);
        }

        public double getBytesPerSecond() {
            return ((double) (this.a * this.b)) * (((double) this.c) / 8.0d);
        }

        public int getChannels() {
            return this.b;
        }

        public int getSampleRate() {
            return this.a;
        }

        public void setBitsPerSample(int i) {
            this.c = i;
        }

        public void setChannels(int i) {
            this.b = i;
        }

        public void setSampleRate(int i) {
            this.a = i;
        }

        public b(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    public static String formatDuration(double d2) {
        return formatDuration(d2, d.MIN_SEC);
    }
}
