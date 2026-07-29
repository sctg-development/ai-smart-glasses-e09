package defpackage;

import android.view.InputDevice;
import android.view.KeyEvent;
import androidx.compose.ui.e;
import androidx.compose.ui.focus.c;

/* JADX INFO: loaded from: classes.dex */
public final class r2g {

    public static final class a extends ah8 implements gm6<sd8, Boolean> {
        public final /* synthetic */ cb6 a;
        public final /* synthetic */ dr8 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(cb6 cb6Var, dr8 dr8Var) {
            super(1);
            this.a = cb6Var;
            this.b = dr8Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Boolean invoke(sd8 sd8Var) {
            return m4090invokeZmokQxo(sd8Var.m4330unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
        public final Boolean m4090invokeZmokQxo(@dza KeyEvent keyEvent) {
            InputDevice device = keyEvent.getDevice();
            boolean zMo480moveFocus3ESFkO8 = false;
            if (device != null && device.supportsSource(513) && !device.isVirtual() && vd8.m4838equalsimpl0(wd8.m5025getTypeZmokQxo(keyEvent), vd8.b.m4842getKeyDownCS__XNY()) && keyEvent.getSource() != 257) {
                if (r2g.m4089isKeyCodeYhN2O0w(keyEvent, 19)) {
                    zMo480moveFocus3ESFkO8 = this.a.mo480moveFocus3ESFkO8(c.b.m502getUpdhqQ8s());
                } else if (r2g.m4089isKeyCodeYhN2O0w(keyEvent, 20)) {
                    zMo480moveFocus3ESFkO8 = this.a.mo480moveFocus3ESFkO8(c.b.m495getDowndhqQ8s());
                } else if (r2g.m4089isKeyCodeYhN2O0w(keyEvent, 21)) {
                    zMo480moveFocus3ESFkO8 = this.a.mo480moveFocus3ESFkO8(c.b.m498getLeftdhqQ8s());
                } else if (r2g.m4089isKeyCodeYhN2O0w(keyEvent, 22)) {
                    zMo480moveFocus3ESFkO8 = this.a.mo480moveFocus3ESFkO8(c.b.m501getRightdhqQ8s());
                } else if (r2g.m4089isKeyCodeYhN2O0w(keyEvent, 23)) {
                    g8f keyboardController = this.b.getKeyboardController();
                    if (keyboardController != null) {
                        keyboardController.show();
                    }
                    zMo480moveFocus3ESFkO8 = true;
                }
            }
            return Boolean.valueOf(zMo480moveFocus3ESFkO8);
        }
    }

    @dza
    public static final e interceptDPadAndMoveFocus(@dza e eVar, @dza dr8 dr8Var, @dza cb6 cb6Var) {
        return androidx.compose.ui.input.key.a.onPreviewKeyEvent(eVar, new a(cb6Var, dr8Var));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: isKeyCode-YhN2O0w, reason: not valid java name */
    public static final boolean m4089isKeyCodeYhN2O0w(KeyEvent keyEvent, int i) {
        return xe8.m5194getNativeKeyCodeYVgTNJs(wd8.m5024getKeyZmokQxo(keyEvent)) == i;
    }
}
