package defpackage;

import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public class cu5 {
    public static cu5 g;
    public boolean a = false;
    public boolean b = true;
    public int c = 0;
    public int d = 100;
    public int e = R.layout.layout_floating_view;
    public boolean f = true;

    private cu5() {
    }

    public static cu5 getInstance() {
        if (g == null) {
            synchronized (cu5.class) {
                try {
                    if (g == null) {
                        g = new cu5();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return g;
    }

    public Boolean getDrag() {
        return Boolean.valueOf(this.a);
    }

    public int getLayoutId() {
        return this.e;
    }

    public Boolean getVisible() {
        return Boolean.valueOf(this.b);
    }

    public int getxPosition() {
        return this.c;
    }

    public int getyPosition() {
        return this.d;
    }

    public boolean isPlayerMusic() {
        return this.f;
    }

    public void setAllParameters(boolean isDrag, boolean isVisible, int xPosition, int yPosition, int layoutId) {
        this.a = isDrag;
        this.b = isVisible;
        this.c = xPosition;
        this.d = yPosition;
        this.e = layoutId;
    }

    public void setDrag(Boolean drag) {
        this.a = drag.booleanValue();
    }

    public void setLayoutId(int layoutId) {
        this.e = layoutId;
    }

    public void setPlayerMusic(boolean playerMusic) {
        this.f = playerMusic;
    }

    public void setVisible(Boolean visible) {
        this.b = visible.booleanValue();
    }

    public void setxPosition(int xPosition) {
        this.c = xPosition;
    }

    public void setyPosition(int yPosition) {
        this.d = yPosition;
    }
}
