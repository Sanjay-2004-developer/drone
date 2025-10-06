package com.nineoldandroids.animation;

/* loaded from: classes4.dex */
public class TimeAnimator extends ValueAnimator {
    private TimeListener mListener;
    private long mPreviousTime = -1;

    public interface TimeListener {
        void onTimeUpdate(TimeAnimator timeAnimator, long j2, long j3);
    }

    @Override // com.nineoldandroids.animation.ValueAnimator
    void animateValue(float f2) {
    }

    @Override // com.nineoldandroids.animation.ValueAnimator
    void initAnimation() {
    }

    @Override // com.nineoldandroids.animation.ValueAnimator
    boolean animationFrame(long j2) {
        if (this.mPlayingState == 0) {
            this.mPlayingState = 1;
            if (this.mSeekTime < 0) {
                this.mStartTime = j2;
            } else {
                this.mStartTime = j2 - this.mSeekTime;
                this.mSeekTime = -1L;
            }
        }
        if (this.mListener == null) {
            return false;
        }
        long j3 = j2 - this.mStartTime;
        long j4 = this.mPreviousTime;
        long j5 = j4 >= 0 ? j2 - j4 : 0L;
        this.mPreviousTime = j2;
        this.mListener.onTimeUpdate(this, j3, j5);
        return false;
    }

    public void setTimeListener(TimeListener timeListener) {
        this.mListener = timeListener;
    }
}
