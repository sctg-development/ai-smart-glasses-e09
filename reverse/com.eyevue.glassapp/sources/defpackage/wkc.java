package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface wkc extends ww3 {
    default boolean interceptOutOfBoundsChildEvents() {
        return false;
    }

    void onCancelPointerInput();

    default void onDensityChange() {
        onCancelPointerInput();
    }

    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    void mo288onPointerEventH0pRuoY(@dza akc akcVar, @dza ckc ckcVar, long j);

    default void onViewConfigurationChange() {
        onCancelPointerInput();
    }

    default boolean sharePointerInputWithSiblings() {
        return false;
    }
}
