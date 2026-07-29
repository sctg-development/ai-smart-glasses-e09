package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface jy9 {
    @dza
    Map<pm, Integer> getAlignmentLines();

    int getHeight();

    @k1b
    default gm6<hud, u1h> getRulers() {
        return null;
    }

    int getWidth();

    void placeChildren();
}
