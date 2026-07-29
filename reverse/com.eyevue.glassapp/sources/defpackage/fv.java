package defpackage;

import android.view.InputDevice;
import android.view.KeyEvent;
import androidx.compose.ui.focus.c;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class fv extends u2g {
    public static final int e = 0;

    @Override // defpackage.u2g
    /* JADX INFO: renamed from: onKeyEvent-6ptp14s, reason: not valid java name */
    public boolean mo1905onKeyEvent6ptp14s(@dza KeyEvent keyEvent, @dza sng sngVar, @dza h5g h5gVar, @dza n3g n3gVar, boolean z, boolean z2, @dza dm6<u1h> dm6Var) {
        if (vd8.m4838equalsimpl0(wd8.m5025getTypeZmokQxo(keyEvent), vd8.b.m4842getKeyDownCS__XNY()) && keyEvent.isFromSource(257) && !v2g.m4802isFromSoftKeyboardZmokQxo(keyEvent)) {
            n3gVar.setInTouchMode(false);
        }
        return super.mo1905onKeyEvent6ptp14s(keyEvent, sngVar, h5gVar, n3gVar, z, z2, dm6Var);
    }

    @Override // defpackage.u2g
    /* JADX INFO: renamed from: onPreKeyEvent-MyFupTE, reason: not valid java name */
    public boolean mo1906onPreKeyEventMyFupTE(@dza KeyEvent keyEvent, @dza sng sngVar, @dza n3g n3gVar, @dza cb6 cb6Var, @dza g8f g8fVar) {
        if (super.mo1906onPreKeyEventMyFupTE(keyEvent, sngVar, n3gVar, cb6Var, g8fVar)) {
            return true;
        }
        InputDevice device = keyEvent.getDevice();
        if (device != null && device.supportsSource(513) && !device.isVirtual() && vd8.m4838equalsimpl0(wd8.m5025getTypeZmokQxo(keyEvent), vd8.b.m4842getKeyDownCS__XNY()) && keyEvent.getSource() != 257) {
            if (v2g.m4803isKeyCodeYhN2O0w(keyEvent, 19)) {
                return cb6Var.mo480moveFocus3ESFkO8(c.b.m502getUpdhqQ8s());
            }
            if (v2g.m4803isKeyCodeYhN2O0w(keyEvent, 20)) {
                return cb6Var.mo480moveFocus3ESFkO8(c.b.m495getDowndhqQ8s());
            }
            if (v2g.m4803isKeyCodeYhN2O0w(keyEvent, 21)) {
                return cb6Var.mo480moveFocus3ESFkO8(c.b.m498getLeftdhqQ8s());
            }
            if (v2g.m4803isKeyCodeYhN2O0w(keyEvent, 22)) {
                return cb6Var.mo480moveFocus3ESFkO8(c.b.m501getRightdhqQ8s());
            }
            if (v2g.m4803isKeyCodeYhN2O0w(keyEvent, 23)) {
                g8fVar.show();
                return true;
            }
        }
        return false;
    }
}
