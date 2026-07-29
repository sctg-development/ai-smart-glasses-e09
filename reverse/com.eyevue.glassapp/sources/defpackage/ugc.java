package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@qz3(message = "Use PlatformTextInputModifierNode instead.")
public interface ugc {
    void hideSoftwareKeyboard();

    default void notifyFocusedRect(@dza ocd ocdVar) {
    }

    void showSoftwareKeyboard();

    default void startInput() {
    }

    void startInput(@dza v3g v3gVar, @dza tj7 tj7Var, @dza gm6<? super List<? extends go4>, u1h> gm6Var, @dza gm6<? super sj7, u1h> gm6Var2);

    void stopInput();

    void updateState(@k1b v3g v3gVar, @dza v3g v3gVar2);

    default void updateTextLayoutResult(@dza v3g v3gVar, @dza pib pibVar, @dza d5g d5gVar, @dza gm6<? super nq9, u1h> gm6Var, @dza ocd ocdVar, @dza ocd ocdVar2) {
    }
}
