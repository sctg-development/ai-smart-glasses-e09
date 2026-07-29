package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public interface uq3 extends is8 {
    default void onCreate(@dza js8 js8Var) {
        t08.checkNotNullParameter(js8Var, "owner");
    }

    default void onDestroy(@dza js8 js8Var) {
        t08.checkNotNullParameter(js8Var, "owner");
    }

    default void onPause(@dza js8 js8Var) {
        t08.checkNotNullParameter(js8Var, "owner");
    }

    default void onResume(@dza js8 js8Var) {
        t08.checkNotNullParameter(js8Var, "owner");
    }

    default void onStart(@dza js8 js8Var) {
        t08.checkNotNullParameter(js8Var, "owner");
    }

    default void onStop(@dza js8 js8Var) {
        t08.checkNotNullParameter(js8Var, "owner");
    }
}
