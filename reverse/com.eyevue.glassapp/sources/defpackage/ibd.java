package defpackage;

import android.app.Application;
import android.media.projection.MediaProjection;
import android.os.Build;
import com.zlw.main.recorderlib.recorder.RecordService;
import com.zlw.main.recorderlib.recorder.a;
import com.zlw.main.recorderlib.recorder.b;

/* JADX INFO: loaded from: classes6.dex */
public class ibd {
    public static final String c = "ibd";

    @nrf({"StaticFieldLeak"})
    public static volatile ibd d;
    public Application a;
    public MediaProjection b;

    private ibd() {
    }

    public static ibd getInstance() {
        if (d == null) {
            synchronized (ibd.class) {
                try {
                    if (d == null) {
                        d = new ibd();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public boolean changeFormat(a.EnumC0292a enumC0292a) {
        return RecordService.changeFormat(enumC0292a);
    }

    public boolean changeRecordConfig(a aVar) {
        return RecordService.changeRecordConfig(aVar);
    }

    public void changeRecordDir(String str) {
        RecordService.changeRecordDir(str);
    }

    public MediaProjection getMediaProjection() {
        return this.b;
    }

    public a getRecordConfig() {
        return RecordService.getRecordConfig();
    }

    public b.h getState() {
        return RecordService.getState();
    }

    public void init(Application application, boolean z) {
        this.a = application;
        a69.d = z;
    }

    public void pause() {
        Application application = this.a;
        if (application == null) {
            return;
        }
        RecordService.pauseRecording(application);
    }

    public void resume() {
        Application application = this.a;
        if (application == null) {
            return;
        }
        RecordService.resumeRecording(application);
    }

    public void setMediaProjection(MediaProjection mediaProjection) {
        this.b = mediaProjection;
    }

    public void setRecordDataListener(fbd fbdVar) {
        RecordService.setRecordDataListener(fbdVar);
    }

    public void setRecordFftDataListener(gbd gbdVar) {
        RecordService.setRecordFftDataListener(gbdVar);
    }

    public void setRecordResultListener(obd obdVar) {
        RecordService.setRecordResultListener(obdVar);
    }

    public void setRecordSoundSizeListener(wbd wbdVar) {
        RecordService.setRecordSoundSizeListener(wbdVar);
    }

    public void setRecordStateListener(xbd xbdVar) {
        RecordService.setRecordStateListener(xbdVar);
    }

    public boolean setSource(int i) {
        if (Build.VERSION.SDK_INT < 29) {
            return false;
        }
        RecordService.getRecordConfig().setSource(i);
        return true;
    }

    public void start() {
        if (this.a == null) {
            a69.e(c, "未进行初始化", new Object[0]);
        } else {
            a69.i(c, "start...", new Object[0]);
            RecordService.startRecording(this.a);
        }
    }

    public void startService() {
        if (this.a == null) {
            a69.e(c, "未进行初始化", new Object[0]);
        } else {
            a69.i(c, "startService...", new Object[0]);
            RecordService.startService(this.a);
        }
    }

    public void stop() {
        Application application = this.a;
        if (application == null) {
            return;
        }
        RecordService.stopRecording(application);
    }
}
