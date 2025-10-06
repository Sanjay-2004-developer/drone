package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.C1799h;
import com.applovin.sdk.AppLovinSdkUtils;

/* loaded from: classes.dex */
public class AppLovinTouchToClickListener implements View.OnTouchListener {

    /* renamed from: E */
    private final Context f5579E;
    private final long agS;
    private final int agT;
    private final int agU;
    private final ClickRecognitionState agV;
    private long agW;
    private PointF agX;
    private boolean agY;
    private final OnClickListener agZ;

    public enum ClickRecognitionState {
        DISABLED,
        ACTION_DOWN,
        ACTION_POINTER_UP,
        ACTION_UP
    }

    public interface OnClickListener {
        void onClick(View view, MotionEvent motionEvent);
    }

    public AppLovinTouchToClickListener(C1760n c1760n, C1709b<Integer> c1709b, Context context, OnClickListener onClickListener) {
        this.agS = ((Long) c1760n.m9165a(C1709b.aLk)).longValue();
        this.agT = ((Integer) c1760n.m9165a(C1709b.aLl)).intValue();
        this.agU = AppLovinSdkUtils.dpToPx(context, ((Integer) c1760n.m9165a(C1709b.aLq)).intValue());
        this.agV = ClickRecognitionState.values()[((Integer) c1760n.m9165a(c1709b)).intValue()];
        this.f5579E = context;
        this.agZ = onClickListener;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int i2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 6 && !this.agY && this.agV == ClickRecognitionState.ACTION_POINTER_UP) {
                    m6763b(view, motionEvent);
                }
            } else if (!this.agY && this.agV == ClickRecognitionState.ACTION_UP) {
                m6763b(view, motionEvent);
            } else if (this.agV == ClickRecognitionState.DISABLED) {
                long elapsedRealtime = SystemClock.elapsedRealtime() - this.agW;
                float m6762a = m6762a(this.agX, new PointF(motionEvent.getX(), motionEvent.getY()));
                if (!this.agY) {
                    long j2 = this.agS;
                    if ((j2 < 0 || elapsedRealtime < j2) && ((i2 = this.agT) < 0 || m6762a < i2)) {
                        m6763b(view, motionEvent);
                    }
                }
            }
        } else if (this.agV == ClickRecognitionState.ACTION_DOWN) {
            if (m6764d(motionEvent)) {
                m6763b(view, motionEvent);
            }
        } else {
            this.agW = SystemClock.elapsedRealtime();
            this.agX = new PointF(motionEvent.getX(), motionEvent.getY());
            this.agY = false;
        }
        return true;
    }

    /* renamed from: b */
    private void m6763b(View view, MotionEvent motionEvent) {
        this.agZ.onClick(view, motionEvent);
        this.agY = true;
    }

    /* renamed from: a */
    private float m6762a(PointF pointF, PointF pointF2) {
        float f2 = pointF.x - pointF2.x;
        float f3 = pointF.y - pointF2.y;
        return m6765z((float) Math.sqrt((f2 * f2) + (f3 * f3)));
    }

    /* renamed from: z */
    private float m6765z(float f2) {
        return f2 / this.f5579E.getResources().getDisplayMetrics().density;
    }

    /* renamed from: d */
    private boolean m6764d(MotionEvent motionEvent) {
        if (this.agU <= 0) {
            return true;
        }
        Point m9661Y = C1799h.m9661Y(this.f5579E);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int i2 = this.agU;
        return rawX >= ((float) i2) && rawY >= ((float) i2) && rawX <= ((float) (m9661Y.x - this.agU)) && rawY <= ((float) (m9661Y.y - this.agU));
    }
}
