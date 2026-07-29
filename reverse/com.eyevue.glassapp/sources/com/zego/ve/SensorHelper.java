package com.zego.ve;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* JADX INFO: loaded from: classes6.dex */
public class SensorHelper implements SensorEventListener {
    private static final float ACCELERATION_TOLERANCE = 4.0f;
    private static final int ACCELEROMETER_DATA_X = 0;
    private static final int ACCELEROMETER_DATA_Y = 1;
    private static final int ACCELEROMETER_DATA_Z = 2;
    private static final int ADJACENT_ORIENTATION_ANGLE_GAP = 45;
    private static final float FILTER_TIME_CONSTANT_MS = 200.0f;
    private static final float MAX_ACCELERATION_MAGNITUDE = 13.80665f;
    private static final long MAX_FILTER_DELTA_TIME_NANOS = 1000000000;
    private static final int MAX_TILT = 80;
    private static final float MIN_ACCELERATION_MAGNITUDE = 5.80665f;
    protected static final long NANOS_PER_MS = 1000000;
    private static final float NEAR_ZERO_MAGNITUDE = 1.0f;
    private static final long PROPOSAL_MIN_TIME_SINCE_ACCELERATION_ENDED_NANOS = 500000000;
    private static final long PROPOSAL_MIN_TIME_SINCE_FLAT_ENDED_NANOS = 500000000;
    private static final long PROPOSAL_MIN_TIME_SINCE_SWING_ENDED_NANOS = 300000000;
    private static final long PROPOSAL_SETTLE_TIME_NANOS = 40000000;
    private static final float RADIANS_TO_DEGREES = 57.29578f;
    private static final String TAG = "SensorHelper";
    private static final int TILT_HISTORY_SIZE = 200;
    private static final int TILT_OVERHEAD_ENTER = -40;
    private static final int TILT_OVERHEAD_EXIT = -15;
    private boolean mAccelerating;
    private long mAccelerationTimestampNanos;
    private boolean mFlat;
    private long mFlatTimestampNanos;
    private long mLastFilteredTimestampNanos;
    private float mLastFilteredX;
    private float mLastFilteredY;
    private float mLastFilteredZ;
    private boolean mOverhead;
    private int mPredictedRotation;
    private long mPredictedRotationTimestampNanos;
    private Sensor mSensor;
    private SensorManager mSensorManager;
    private long mSwingTimestampNanos;
    private boolean mSwinging;
    private int mTiltHistoryIndex;
    private long pthis = 0;
    private Object mLock = new Object();
    private Boolean mIsStarted = Boolean.FALSE;
    private int mProposedRotation = -1;
    private int mCurrentRotation = -1;
    private float[] mTiltHistory = new float[200];
    private long[] mTiltHistoryTimestampNanos = new long[200];
    private final int[][] mTiltToleranceConfig = {new int[]{-25, 70}, new int[]{-25, 65}, new int[]{-25, 60}, new int[]{-25, 65}};

    private void addTiltHistoryEntryLocked(long j, float f) {
        float[] fArr = this.mTiltHistory;
        int i = this.mTiltHistoryIndex;
        fArr[i] = f;
        long[] jArr = this.mTiltHistoryTimestampNanos;
        jArr[i] = j;
        int i2 = (i + 1) % 200;
        this.mTiltHistoryIndex = i2;
        jArr[i2] = Long.MIN_VALUE;
    }

    private void clearPredictedRotationLocked() {
        this.mPredictedRotation = -1;
        this.mPredictedRotationTimestampNanos = Long.MIN_VALUE;
    }

    private void clearTiltHistoryLocked() {
        this.mTiltHistoryTimestampNanos[0] = Long.MIN_VALUE;
        this.mTiltHistoryIndex = 1;
    }

    private float getLastTiltLocked() {
        int iNextTiltHistoryIndexLocked = nextTiltHistoryIndexLocked(this.mTiltHistoryIndex);
        if (iNextTiltHistoryIndexLocked >= 0) {
            return this.mTiltHistory[iNextTiltHistoryIndexLocked];
        }
        return Float.NaN;
    }

    private boolean isFlatLocked(long j) {
        int iNextTiltHistoryIndexLocked = this.mTiltHistoryIndex;
        do {
            iNextTiltHistoryIndexLocked = nextTiltHistoryIndexLocked(iNextTiltHistoryIndexLocked);
            if (iNextTiltHistoryIndexLocked < 0 || this.mTiltHistory[iNextTiltHistoryIndexLocked] < 80.0f) {
                return false;
            }
        } while (this.mTiltHistoryTimestampNanos[iNextTiltHistoryIndexLocked] + 1000000000 > j);
        return true;
    }

    private boolean isOrientationAngleAcceptableLocked(int i, int i2) {
        int i3 = this.mCurrentRotation;
        if (i3 < 0) {
            return true;
        }
        if (i == i3 || i == (i3 + 1) % 4) {
            int i4 = i * 90;
            int i5 = i4 - 23;
            if (i == 0) {
                if (i2 >= 315 && i2 < i4 + 337) {
                    return false;
                }
            } else if (i2 < i5) {
                return false;
            }
        }
        if (i != i3 && i != (i3 + 3) % 4) {
            return true;
        }
        int i6 = (i * 90) + 23;
        if (i == 0) {
            return i2 > 45 || i2 <= i6;
        }
        return i2 <= i6;
    }

    private boolean isPredictedRotationAcceptableLocked(long j) {
        return j >= this.mPredictedRotationTimestampNanos + PROPOSAL_SETTLE_TIME_NANOS && j >= this.mFlatTimestampNanos + 500000000 && j >= this.mSwingTimestampNanos + PROPOSAL_MIN_TIME_SINCE_SWING_ENDED_NANOS && j >= this.mAccelerationTimestampNanos + 500000000;
    }

    private boolean isSwingingLocked(long j, float f) {
        int iNextTiltHistoryIndexLocked = this.mTiltHistoryIndex;
        do {
            iNextTiltHistoryIndexLocked = nextTiltHistoryIndexLocked(iNextTiltHistoryIndexLocked);
            if (iNextTiltHistoryIndexLocked < 0 || this.mTiltHistoryTimestampNanos[iNextTiltHistoryIndexLocked] + PROPOSAL_MIN_TIME_SINCE_SWING_ENDED_NANOS < j) {
                return false;
            }
        } while (this.mTiltHistory[iNextTiltHistoryIndexLocked] + 20.0f > f);
        return true;
    }

    private boolean isTiltAngleAcceptableLocked(int i, int i2) {
        int[] iArr = this.mTiltToleranceConfig[i];
        return i2 >= iArr[0] && i2 <= iArr[1];
    }

    private int nextTiltHistoryIndexLocked(int i) {
        if (i == 0) {
            i = 200;
        }
        int i2 = i - 1;
        if (this.mTiltHistoryTimestampNanos[i2] != Long.MIN_VALUE) {
            return i2;
        }
        return -1;
    }

    private static native int on_rotation(long j, int i);

    private float remainingMS(long j, long j2) {
        if (j >= j2) {
            return 0.0f;
        }
        return (j2 - j) * 1.0E-6f;
    }

    private void updatePredictedRotationLocked(long j, int i) {
        if (this.mPredictedRotation != i) {
            this.mPredictedRotation = i;
            this.mPredictedRotationTimestampNanos = j;
        }
    }

    public void create(long j, Context context) {
        this.pthis = j;
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.mSensorManager = sensorManager;
        this.mSensor = sensorManager.getDefaultSensor(1);
    }

    public void destroy() {
        synchronized (this.mLock) {
            this.pthis = 0L;
        }
        stop();
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        Object[] objArr;
        boolean z;
        boolean z2;
        int i;
        int i2;
        boolean z3;
        synchronized (this.mLock) {
            try {
                float[] fArr = sensorEvent.values;
                boolean z4 = false;
                int i3 = 0;
                float f = fArr[0];
                float f2 = fArr[1];
                float f3 = fArr[2];
                long j = sensorEvent.timestamp;
                long j2 = this.mLastFilteredTimestampNanos;
                float f4 = (j - j2) * 1.0E-6f;
                if (j < j2 || j > j2 + 1000000000 || (f == 0.0f && f2 == 0.0f && f3 == 0.0f)) {
                    resetLocked(true);
                    objArr = true;
                } else {
                    float f5 = f4 / (200.0f + f4);
                    float f6 = this.mLastFilteredX;
                    f = ((f - f6) * f5) + f6;
                    float f7 = this.mLastFilteredY;
                    f2 = ((f2 - f7) * f5) + f7;
                    float f8 = this.mLastFilteredZ;
                    f3 = (f5 * (f3 - f8)) + f8;
                    objArr = false;
                }
                this.mLastFilteredTimestampNanos = j;
                this.mLastFilteredX = f;
                this.mLastFilteredY = f2;
                this.mLastFilteredZ = f3;
                if (objArr == true) {
                    z = false;
                    z2 = false;
                } else {
                    float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2) + (f3 * f3));
                    if (fSqrt < 1.0f) {
                        clearPredictedRotationLocked();
                        z = false;
                        z2 = false;
                    } else {
                        if (fSqrt < MIN_ACCELERATION_MAGNITUDE || fSqrt > MAX_ACCELERATION_MAGNITUDE) {
                            this.mAccelerationTimestampNanos = j;
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        int iRound = (int) Math.round(Math.asin(f3 / fSqrt) * 57.295780181884766d);
                        float f9 = iRound;
                        addTiltHistoryEntryLocked(j, f9);
                        if (isFlatLocked(j)) {
                            this.mFlatTimestampNanos = j;
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (isSwingingLocked(j, f9)) {
                            this.mSwingTimestampNanos = j;
                            z = true;
                        } else {
                            z = false;
                        }
                        if (iRound <= TILT_OVERHEAD_ENTER) {
                            this.mOverhead = true;
                        } else if (iRound >= -15) {
                            this.mOverhead = false;
                        }
                        if (!this.mOverhead && Math.abs(iRound) <= 80) {
                            int iRound2 = (int) Math.round((-Math.atan2(-f, f2)) * 57.295780181884766d);
                            if (iRound2 < 0) {
                                iRound2 += 360;
                            }
                            int i4 = (iRound2 + 45) / 90;
                            if (i4 != 4) {
                                i3 = i4;
                            }
                            if (isTiltAngleAcceptableLocked(i3, iRound) && isOrientationAngleAcceptableLocked(i3, iRound2)) {
                                updatePredictedRotationLocked(j, i3);
                            } else {
                                clearPredictedRotationLocked();
                            }
                        } else {
                            clearPredictedRotationLocked();
                        }
                        z4 = z3;
                    }
                }
                this.mFlat = z4;
                this.mSwinging = z;
                this.mAccelerating = z2;
                i = this.mProposedRotation;
                if (this.mPredictedRotation < 0 || isPredictedRotationAcceptableLocked(j)) {
                    this.mProposedRotation = this.mPredictedRotation;
                }
                i2 = this.mProposedRotation;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i2 == i || i2 < 0) {
            return;
        }
        Log.d(TAG, "rotation changed to: " + i2);
        long j3 = this.pthis;
        if (j3 != 0) {
            on_rotation(j3, i2);
        }
    }

    public void resetLocked(boolean z) {
        this.mLastFilteredTimestampNanos = Long.MIN_VALUE;
        if (z) {
            this.mProposedRotation = -1;
        }
        this.mFlatTimestampNanos = Long.MIN_VALUE;
        this.mFlat = false;
        this.mSwingTimestampNanos = Long.MIN_VALUE;
        this.mSwinging = false;
        this.mAccelerationTimestampNanos = Long.MIN_VALUE;
        this.mAccelerating = false;
        this.mOverhead = false;
        clearPredictedRotationLocked();
        clearTiltHistoryLocked();
    }

    public void start() {
        synchronized (this.mLock) {
            try {
                if (!this.mIsStarted.booleanValue()) {
                    this.mSensorManager.registerListener(this, this.mSensor, 3);
                    this.mIsStarted = Boolean.TRUE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void stop() {
        synchronized (this.mLock) {
            try {
                if (this.mIsStarted.booleanValue()) {
                    this.mSensorManager.unregisterListener(this, this.mSensor);
                    this.mIsStarted = Boolean.FALSE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
