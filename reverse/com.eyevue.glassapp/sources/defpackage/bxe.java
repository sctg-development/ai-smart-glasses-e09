package defpackage;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class bxe implements s4a, cxe {
    public axe a = null;

    public class a implements q2i {
        public final /* synthetic */ axe.c a;

        public a(axe.c cVar) {
            this.a = cVar;
        }

        @Override // defpackage.q2i
        public void onError(cbf cbfVar) {
            this.a.onError(cbfVar.getErrorCode());
        }

        public void onFinish() {
            this.a.onCompleted();
        }

        @Override // defpackage.q2i
        public void onPause() {
            this.a.onPause();
        }

        @Override // defpackage.q2i
        public void onPercent(int i, int i2, int i3) {
        }

        @Override // defpackage.q2i
        public void onResume() {
        }

        public void onStart() {
            this.a.onStart();
        }

        @Override // defpackage.q2i
        public void onStop() {
            this.a.onStop();
        }
    }

    public static class b {
        public static final bxe a = new bxe();

        private b() {
        }
    }

    private s1i getAudioParam() {
        s1i s1iVar = new s1i();
        s1iVar.a = 16000;
        s1iVar.b = 2;
        s1iVar.c = 2;
        return s1iVar;
    }

    public static bxe getInst() {
        return b.a;
    }

    private byte[] getPCMData(String str) {
        File file = new File(str);
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[(int) file.length()];
            try {
                fileInputStream.read(bArr);
                return bArr;
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // defpackage.s4a
    public void init(Context context, q2i q2iVar) {
        axe axeVar = this.a;
        if (axeVar != null) {
            axeVar.stop();
            this.a = null;
        }
        this.a = new axe(q2iVar);
        this.a.setAudioParam(getAudioParam());
    }

    @Override // defpackage.s4a
    public boolean isPlaying() {
        return false;
    }

    @Override // defpackage.s4a
    public void pause() {
        axe axeVar = this.a;
        if (axeVar != null) {
            axeVar.pause();
        }
    }

    @Override // defpackage.s4a
    public void play() {
        axe axeVar = this.a;
        if (axeVar != null) {
            axeVar.play();
        }
    }

    @Override // defpackage.s4a
    public void release() {
        axe axeVar = this.a;
        if (axeVar != null) {
            axeVar.release();
        }
    }

    @Override // defpackage.s4a
    public void resume() {
        axe axeVar = this.a;
        if (axeVar != null) {
            axeVar.resume();
        }
    }

    @Override // defpackage.s4a
    public void stop() {
        axe axeVar = this.a;
        if (axeVar != null) {
            axeVar.stop();
        }
    }

    @Override // defpackage.cxe
    public boolean write(String str) {
        return write(getPCMData(str));
    }

    public void init(String str, axe.c cVar) {
        init(getPCMData(str), cVar);
    }

    @Override // defpackage.cxe
    public boolean write(byte[] bArr) {
        this.a.setDataSource(bArr);
        this.a.prepare();
        return true;
    }

    public void init(byte[] bArr, axe.c cVar) {
        init((Context) null, new a(cVar));
        write(bArr);
    }
}
