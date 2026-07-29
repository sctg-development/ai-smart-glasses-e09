package defpackage;

import android.os.Build;
import android.util.SparseBooleanArray;
import android.util.SparseLongArray;
import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class cja {
    public static final int g = 8;
    public long a;

    @dza
    public final SparseLongArray b = new SparseLongArray();

    @dza
    public final SparseBooleanArray c = new SparseBooleanArray();

    @dza
    public final List<rkc> d = new ArrayList();
    public int e = -1;
    public int f = -1;

    private final void addFreshIds(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0 && actionMasked != 5) {
            if (actionMasked != 9) {
                return;
            }
            int pointerId = motionEvent.getPointerId(0);
            if (this.b.indexOfKey(pointerId) < 0) {
                SparseLongArray sparseLongArray = this.b;
                long j = this.a;
                this.a = 1 + j;
                sparseLongArray.put(pointerId, j);
                return;
            }
            return;
        }
        int actionIndex = motionEvent.getActionIndex();
        int pointerId2 = motionEvent.getPointerId(actionIndex);
        if (this.b.indexOfKey(pointerId2) < 0) {
            SparseLongArray sparseLongArray2 = this.b;
            long j2 = this.a;
            this.a = 1 + j2;
            sparseLongArray2.put(pointerId2, j2);
            if (motionEvent.getToolType(actionIndex) == 3) {
                this.c.put(pointerId2, true);
            }
        }
    }

    private final void clearOnDeviceChange(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 1) {
            return;
        }
        int toolType = motionEvent.getToolType(0);
        int source = motionEvent.getSource();
        if (toolType == this.e && source == this.f) {
            return;
        }
        this.e = toolType;
        this.f = source;
        this.c.clear();
        this.b.clear();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x005b  */
    /* JADX WARN: Code duplicated, block: B:14:0x005e  */
    /* JADX WARN: Code duplicated, block: B:16:0x0061  */
    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    /* JADX WARN: Code duplicated, block: B:20:0x0067  */
    /* JADX WARN: Code duplicated, block: B:22:0x0070  */
    /* JADX WARN: Code duplicated, block: B:23:0x0077  */
    /* JADX WARN: Code duplicated, block: B:24:0x007e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0085  */
    /* JADX WARN: Code duplicated, block: B:26:0x008c  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fb  */
    private final rkc createPointerInputEventData(inc incVar, MotionEvent motionEvent, int i, boolean z) {
        long j;
        long jMo716localToScreenMKHz9U;
        long jM1963toRawOffsetdBAh8RU;
        long jMo718screenToLocalMKHz9U;
        int toolType;
        int iM1977getUnknownT8wyACA;
        int historySize;
        int i2;
        long jM2915getZeroF1C5BW0;
        float historicalX;
        long jM1042getComposePointerId_I2yYro = m1042getComposePointerId_I2yYro(motionEvent.getPointerId(i));
        float pressure = motionEvent.getPressure(i);
        long jOffset = oib.Offset(motionEvent.getX(i), motionEvent.getY(i));
        long jM2893copydBAh8RU$default = kib.m2893copydBAh8RU$default(jOffset, 0.0f, 0.0f, 3, null);
        if (i != 0) {
            if (Build.VERSION.SDK_INT >= 29) {
                jM1963toRawOffsetdBAh8RU = gja.a.m1963toRawOffsetdBAh8RU(motionEvent, i);
                jMo718screenToLocalMKHz9U = incVar.mo718screenToLocalMKHz9U(jM1963toRawOffsetdBAh8RU);
            } else {
                j = jOffset;
                jMo716localToScreenMKHz9U = incVar.mo716localToScreenMKHz9U(jOffset);
            }
            toolType = motionEvent.getToolType(i);
            if (toolType != 0) {
                iM1977getUnknownT8wyACA = glc.b.m1977getUnknownT8wyACA();
            } else if (toolType != 1) {
                iM1977getUnknownT8wyACA = glc.b.m1976getTouchT8wyACA();
            } else if (toolType != 2) {
                iM1977getUnknownT8wyACA = glc.b.m1975getStylusT8wyACA();
            } else if (toolType != 3) {
                iM1977getUnknownT8wyACA = glc.b.m1974getMouseT8wyACA();
            } else if (toolType != 4) {
                iM1977getUnknownT8wyACA = glc.b.m1977getUnknownT8wyACA();
            } else {
                iM1977getUnknownT8wyACA = glc.b.m1973getEraserT8wyACA();
            }
            int i3 = iM1977getUnknownT8wyACA;
            ArrayList arrayList = new ArrayList(motionEvent.getHistorySize());
            historySize = motionEvent.getHistorySize();
            for (i2 = 0; i2 < historySize; i2++) {
                historicalX = motionEvent.getHistoricalX(i, i2);
                float historicalY = motionEvent.getHistoricalY(i, i2);
                if (Float.isInfinite(historicalX) && !Float.isNaN(historicalX) && !Float.isInfinite(historicalY) && !Float.isNaN(historicalY)) {
                    long jOffset2 = oib.Offset(historicalX, historicalY);
                    arrayList.add(new p77(motionEvent.getHistoricalEventTime(i2), jOffset2, jOffset2, null));
                }
            }
            if (motionEvent.getActionMasked() == 8) {
                jM2915getZeroF1C5BW0 = oib.Offset(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
            } else {
                jM2915getZeroF1C5BW0 = kib.b.m2915getZeroF1C5BW0();
            }
            return new rkc(jM1042getComposePointerId_I2yYro, motionEvent.getEventTime(), jMo716localToScreenMKHz9U, j, z, pressure, i3, this.c.get(motionEvent.getPointerId(i), false), arrayList, jM2915getZeroF1C5BW0, jM2893copydBAh8RU$default, null);
        }
        jM1963toRawOffsetdBAh8RU = oib.Offset(motionEvent.getRawX(), motionEvent.getRawY());
        jMo718screenToLocalMKHz9U = incVar.mo718screenToLocalMKHz9U(jM1963toRawOffsetdBAh8RU);
        jMo716localToScreenMKHz9U = jM1963toRawOffsetdBAh8RU;
        j = jMo718screenToLocalMKHz9U;
        toolType = motionEvent.getToolType(i);
        if (toolType != 0) {
            iM1977getUnknownT8wyACA = glc.b.m1977getUnknownT8wyACA();
        } else if (toolType != 1) {
            iM1977getUnknownT8wyACA = glc.b.m1976getTouchT8wyACA();
        } else if (toolType != 2) {
            iM1977getUnknownT8wyACA = glc.b.m1975getStylusT8wyACA();
        } else if (toolType != 3) {
            iM1977getUnknownT8wyACA = glc.b.m1974getMouseT8wyACA();
        } else if (toolType != 4) {
            iM1977getUnknownT8wyACA = glc.b.m1977getUnknownT8wyACA();
        } else {
            iM1977getUnknownT8wyACA = glc.b.m1973getEraserT8wyACA();
        }
        int i4 = iM1977getUnknownT8wyACA;
        ArrayList arrayList2 = new ArrayList(motionEvent.getHistorySize());
        historySize = motionEvent.getHistorySize();
        while (i2 < historySize) {
            historicalX = motionEvent.getHistoricalX(i, i2);
            float historicalY2 = motionEvent.getHistoricalY(i, i2);
            if (Float.isInfinite(historicalX)) {
            }
        }
        if (motionEvent.getActionMasked() == 8) {
            jM2915getZeroF1C5BW0 = oib.Offset(motionEvent.getAxisValue(10), (-motionEvent.getAxisValue(9)) + 0.0f);
        } else {
            jM2915getZeroF1C5BW0 = kib.b.m2915getZeroF1C5BW0();
        }
        return new rkc(jM1042getComposePointerId_I2yYro, motionEvent.getEventTime(), jMo716localToScreenMKHz9U, j, z, pressure, i4, this.c.get(motionEvent.getPointerId(i), false), arrayList2, jM2915getZeroF1C5BW0, jM2893copydBAh8RU$default, null);
    }

    /* JADX INFO: renamed from: getComposePointerId-_I2yYro, reason: not valid java name */
    private final long m1042getComposePointerId_I2yYro(int i) {
        long jValueAt;
        int iIndexOfKey = this.b.indexOfKey(i);
        if (iIndexOfKey >= 0) {
            jValueAt = this.b.valueAt(iIndexOfKey);
        } else {
            jValueAt = this.a;
            this.a = 1 + jValueAt;
            this.b.put(i, jValueAt);
        }
        return mkc.m3286constructorimpl(jValueAt);
    }

    @mkh
    public static /* synthetic */ void getMotionEventToComposePointerIdMap$ui_release$annotations() {
    }

    private final boolean hasPointerId(MotionEvent motionEvent, int i) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i2 = 0; i2 < pointerCount; i2++) {
            if (motionEvent.getPointerId(i2) == i) {
                return true;
            }
        }
        return false;
    }

    private final void removeStaleIds(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1 || actionMasked == 6) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (!this.c.get(pointerId, false)) {
                this.b.delete(pointerId);
                this.c.delete(pointerId);
            }
        }
        if (this.b.size() > motionEvent.getPointerCount()) {
            for (int size = this.b.size() - 1; -1 < size; size--) {
                int iKeyAt = this.b.keyAt(size);
                if (!hasPointerId(motionEvent, iKeyAt)) {
                    this.b.removeAt(size);
                    this.c.delete(iKeyAt);
                }
            }
        }
    }

    @k1b
    public final qkc convertToPointerInputEvent$ui_release(@dza MotionEvent motionEvent, @dza inc incVar) {
        int actionIndex;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 3 || actionMasked == 4) {
            this.b.clear();
            this.c.clear();
            return null;
        }
        clearOnDeviceChange(motionEvent);
        addFreshIds(motionEvent);
        boolean z = actionMasked == 9 || actionMasked == 7 || actionMasked == 10;
        boolean z2 = actionMasked == 8;
        if (z) {
            this.c.put(motionEvent.getPointerId(motionEvent.getActionIndex()), true);
        }
        if (actionMasked != 1) {
            actionIndex = actionMasked != 6 ? -1 : motionEvent.getActionIndex();
        } else {
            actionIndex = 0;
        }
        this.d.clear();
        int pointerCount = motionEvent.getPointerCount();
        int i = 0;
        while (i < pointerCount) {
            this.d.add(createPointerInputEventData(incVar, motionEvent, i, (z || i == actionIndex || (z2 && motionEvent.getButtonState() == 0)) ? false : true));
            i++;
        }
        removeStaleIds(motionEvent);
        return new qkc(motionEvent.getEventTime(), this.d, motionEvent);
    }

    public final void endStream(int i) {
        this.c.delete(i);
        this.b.delete(i);
    }

    @dza
    public final SparseLongArray getMotionEventToComposePointerIdMap$ui_release() {
        return this.b;
    }
}
