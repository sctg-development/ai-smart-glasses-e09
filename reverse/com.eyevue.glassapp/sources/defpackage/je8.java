package defpackage;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
public final class je8 {

    @dza
    public static final he8 a = new a();

    public static final class a implements he8 {
        @Override // defpackage.he8
        @k1b
        /* JADX INFO: renamed from: map-ZmokQxo */
        public pd8 mo2168mapZmokQxo(@dza KeyEvent keyEvent) {
            pd8 pd8Var = null;
            if (wd8.m5030isShiftPressedZmokQxo(keyEvent) && wd8.m5027isAltPressedZmokQxo(keyEvent)) {
                long jM5024getKeyZmokQxo = wd8.m5024getKeyZmokQxo(keyEvent);
                jg9 jg9Var = jg9.a;
                if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, jg9Var.m2454getDirectionLeftEK5gGoQ())) {
                    pd8Var = pd8.SELECT_LINE_LEFT;
                } else if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, jg9Var.m2455getDirectionRightEK5gGoQ())) {
                    pd8Var = pd8.SELECT_LINE_RIGHT;
                } else if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, jg9Var.m2456getDirectionUpEK5gGoQ())) {
                    pd8Var = pd8.SELECT_HOME;
                } else if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo, jg9Var.m2453getDirectionDownEK5gGoQ())) {
                    pd8Var = pd8.SELECT_END;
                }
            } else if (wd8.m5027isAltPressedZmokQxo(keyEvent)) {
                long jM5024getKeyZmokQxo2 = wd8.m5024getKeyZmokQxo(keyEvent);
                jg9 jg9Var2 = jg9.a;
                if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo2, jg9Var2.m2454getDirectionLeftEK5gGoQ())) {
                    pd8Var = pd8.LINE_LEFT;
                } else if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo2, jg9Var2.m2455getDirectionRightEK5gGoQ())) {
                    pd8Var = pd8.LINE_RIGHT;
                } else if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo2, jg9Var2.m2456getDirectionUpEK5gGoQ())) {
                    pd8Var = pd8.HOME;
                } else if (kd8.m2595equalsimpl0(jM5024getKeyZmokQxo2, jg9Var2.m2453getDirectionDownEK5gGoQ())) {
                    pd8Var = pd8.END;
                }
            }
            return pd8Var == null ? ie8.getDefaultKeyMapping().mo2168mapZmokQxo(keyEvent) : pd8Var;
        }
    }

    @dza
    public static final he8 getPlatformDefaultKeyMapping() {
        return a;
    }
}
