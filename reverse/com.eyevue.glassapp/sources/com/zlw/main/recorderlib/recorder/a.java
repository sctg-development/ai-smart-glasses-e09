package com.zlw.main.recorderlib.recorder;

import android.os.Environment;
import java.io.Serializable;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class a implements Serializable {
    public static int C = 1;
    public static int m;
    public EnumC0292a a;
    public int b;
    public int c;
    public int d;
    public int e;
    public String f;

    /* JADX INFO: renamed from: com.zlw.main.recorderlib.recorder.a$a, reason: collision with other inner class name */
    public enum EnumC0292a {
        MP3(".mp3"),
        WAV(".wav"),
        PCM(".pcm");

        public String a;

        EnumC0292a(String str) {
            this.a = str;
        }

        public String getExtension() {
            return this.a;
        }
    }

    public a() {
        this.a = EnumC0292a.WAV;
        this.b = 16;
        this.c = 2;
        this.d = 0;
        this.e = 16000;
        this.f = String.format(Locale.getDefault(), "%s/Record/", Environment.getExternalStorageDirectory().getAbsolutePath());
    }

    public int getChannelConfig() {
        return this.b;
    }

    public int getChannelCount() {
        int i = this.b;
        if (i == 16) {
            return 1;
        }
        return i == 12 ? 2 : 0;
    }

    public int getEncoding() {
        if (this.a == EnumC0292a.MP3) {
            return 16;
        }
        int i = this.c;
        if (i == 3) {
            return 8;
        }
        return i == 2 ? 16 : 0;
    }

    public int getEncodingConfig() {
        if (this.a == EnumC0292a.MP3) {
            return 2;
        }
        return this.c;
    }

    public EnumC0292a getFormat() {
        return this.a;
    }

    public int getRealEncoding() {
        int i = this.c;
        if (i == 3) {
            return 8;
        }
        return i == 2 ? 16 : 0;
    }

    public String getRecordDir() {
        return this.f;
    }

    public int getSampleRate() {
        return this.e;
    }

    public int getSource() {
        return this.d;
    }

    public a setChannelConfig(int i) {
        this.b = i;
        return this;
    }

    public a setEncodingConfig(int i) {
        this.c = i;
        return this;
    }

    public a setFormat(EnumC0292a enumC0292a) {
        this.a = enumC0292a;
        return this;
    }

    public void setRecordDir(String str) {
        this.f = str;
    }

    public a setSampleRate(int i) {
        this.e = i;
        return this;
    }

    public void setSource(int i) {
        this.d = i;
    }

    public String toString() {
        return String.format(Locale.getDefault(), "录制格式： %s,采样率：%sHz,位宽：%s bit,声道数：%s", this.a, Integer.valueOf(this.e), Integer.valueOf(getEncoding()), Integer.valueOf(getChannelCount()));
    }

    public a(EnumC0292a enumC0292a) {
        this.a = EnumC0292a.WAV;
        this.b = 16;
        this.c = 2;
        this.d = 0;
        this.e = 16000;
        this.f = String.format(Locale.getDefault(), "%s/Record/", Environment.getExternalStorageDirectory().getAbsolutePath());
        this.a = enumC0292a;
    }

    public a(EnumC0292a enumC0292a, int i, int i2, int i3) {
        this.a = EnumC0292a.WAV;
        this.b = 16;
        this.c = 2;
        this.d = 0;
        this.e = 16000;
        this.f = String.format(Locale.getDefault(), "%s/Record/", Environment.getExternalStorageDirectory().getAbsolutePath());
        this.a = enumC0292a;
        this.b = i;
        this.c = i2;
        this.e = i3;
    }
}
