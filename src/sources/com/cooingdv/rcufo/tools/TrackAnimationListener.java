package com.cooingdv.rcufo.tools;

import android.animation.Animator;
import android.graphics.Point;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.cooingdv.rcufo.libs.TrackView;
import java.util.List;

/* loaded from: classes2.dex */
public class TrackAnimationListener implements Animator.AnimatorListener {
    View air;
    float centerPointX;
    float centerPointY;
    private AnimatorTrackListener listener;
    List<Point> lpoints;
    List<Point> points;
    int screenWidth;
    int screenheight;
    TrackView trackView;
    int size = 1;
    private int radius = 214;
    int duration = 500;

    public interface AnimatorTrackListener {
        void trackFly(float f2, float f3);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }

    public TrackAnimationListener(List<Point> list, List<Point> list2, View view, TrackView trackView, int i2, int i3, AnimatorTrackListener animatorTrackListener) {
        this.points = list;
        this.lpoints = list2;
        this.air = view;
        this.trackView = trackView;
        this.screenWidth = i2;
        this.screenheight = i3;
        this.centerPointX = list.get(0).x;
        this.centerPointY = list.get(0).y;
        this.listener = animatorTrackListener;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (this.size < this.points.size()) {
            float f2 = this.points.get(this.size).x - this.centerPointX;
            float f3 = this.centerPointY - this.points.get(this.size).y;
            int size = this.points.size() - 1;
            int i2 = this.size;
            if (size > i2) {
                if (f2 > 0.0f && this.points.get(i2).x > this.points.get(this.size + 1).x) {
                    this.centerPointX = this.points.get(this.size).x;
                    this.centerPointY = this.points.get(this.size).y;
                }
                if (f2 < 0.0f && this.points.get(this.size).x < this.points.get(this.size + 1).x) {
                    this.centerPointX = this.points.get(this.size).x;
                    this.centerPointY = this.points.get(this.size).y;
                }
                if (f3 > 0.0f && this.points.get(this.size).y < this.points.get(this.size + 1).y) {
                    this.centerPointX = this.points.get(this.size).x;
                    this.centerPointY = this.points.get(this.size).y;
                }
                if (f3 < 0.0f && this.points.get(this.size).y > this.points.get(this.size + 1).y) {
                    this.centerPointX = this.points.get(this.size).x;
                    this.centerPointY = this.points.get(this.size).y;
                }
            }
            int i3 = this.radius;
            if (f2 < (-i3)) {
                f2 = -i3;
            }
            if (f2 > i3) {
                f2 = i3;
            }
            if (f3 < (-i3)) {
                f3 = -i3;
            }
            if (f3 > i3) {
                f3 = i3;
            }
            this.listener.trackFly(f2, f3);
            float abs = Math.abs(this.points.get(this.size).x - this.points.get(this.size - 1).x);
            float abs2 = Math.abs(this.points.get(this.size).y - this.points.get(this.size - 1).y);
            if (abs > abs2) {
                this.duration = (int) (abs * 10.0f);
            } else {
                this.duration = (int) (abs2 * 10.0f);
            }
            this.air.animate().translationX(this.points.get(this.size).x - (this.screenWidth / 2)).translationY(this.points.get(this.size).y - (this.screenheight / 2)).setInterpolator(new LinearInterpolator()).setDuration(this.duration).setListener(this);
            this.size++;
            return;
        }
        clearTrack();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        clearTrack();
    }

    private void clearTrack() {
        this.listener.trackFly(0.0f, 0.0f);
        View view = this.air;
        if (view != null) {
            view.setVisibility(8);
            this.air = null;
        }
        this.points.clear();
        this.lpoints.clear();
        this.trackView.postInvalidate();
        this.trackView.stopTracking();
    }
}
