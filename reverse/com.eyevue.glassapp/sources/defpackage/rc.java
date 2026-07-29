package defpackage;

import androidx.core.app.ActivityOptionsCompat;

/* JADX INFO: loaded from: classes.dex */
public abstract class rc<I> {
    @kya
    public abstract mc<I, ?> getContract();

    public void launch(@nrf({"UnknownNullness"}) I i) {
        launch(i, null);
    }

    public abstract void launch(@nrf({"UnknownNullness"}) I i, @l1b ActivityOptionsCompat activityOptionsCompat);

    @be9
    public abstract void unregister();
}
