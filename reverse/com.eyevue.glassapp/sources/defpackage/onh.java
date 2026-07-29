package defpackage;

import android.media.VolumeProvider;
import android.os.Build;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public abstract class onh {
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public c e;
    public VolumeProvider f;

    public class a extends VolumeProvider {
        public a(int i, int i2, int i3, String str) {
            super(i, i2, i3, str);
        }

        @Override // android.media.VolumeProvider
        public void onAdjustVolume(int i) {
            onh.this.onAdjustVolume(i);
        }

        @Override // android.media.VolumeProvider
        public void onSetVolumeTo(int i) {
            onh.this.onSetVolumeTo(i);
        }
    }

    public class b extends VolumeProvider {
        public b(int i, int i2, int i3) {
            super(i, i2, i3);
        }

        @Override // android.media.VolumeProvider
        public void onAdjustVolume(int i) {
            onh.this.onAdjustVolume(i);
        }

        @Override // android.media.VolumeProvider
        public void onSetVolumeTo(int i) {
            onh.this.onSetVolumeTo(i);
        }
    }

    public static abstract class c {
        public abstract void onVolumeChanged(onh onhVar);
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    public onh(int i2, int i3, int i4) {
        this(i2, i3, i4, null);
    }

    public final int getCurrentVolume() {
        return this.d;
    }

    public final int getMaxVolume() {
        return this.b;
    }

    public final int getVolumeControl() {
        return this.a;
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public final String getVolumeControlId() {
        return this.c;
    }

    public Object getVolumeProvider() {
        if (this.f == null) {
            if (Build.VERSION.SDK_INT >= 30) {
                this.f = new a(this.a, this.b, this.d, this.c);
            } else {
                this.f = new b(this.a, this.b, this.d);
            }
        }
        return this.f;
    }

    public void onAdjustVolume(int i2) {
    }

    public void onSetVolumeTo(int i2) {
    }

    public void setCallback(c cVar) {
        this.e = cVar;
    }

    public final void setCurrentVolume(int i2) {
        this.d = i2;
        ((VolumeProvider) getVolumeProvider()).setCurrentVolume(i2);
        c cVar = this.e;
        if (cVar != null) {
            cVar.onVolumeChanged(this);
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public onh(int i2, int i3, int i4, @l1b String str) {
        this.a = i2;
        this.b = i3;
        this.d = i4;
        this.c = str;
    }
}
