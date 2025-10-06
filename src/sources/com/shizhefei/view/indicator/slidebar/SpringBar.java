package com.shizhefei.view.indicator.slidebar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import com.shizhefei.view.indicator.slidebar.ScrollBar;

/* loaded from: classes4.dex */
public class SpringBar extends View implements ScrollBar {
    private float acceleration;
    private Point foot;
    private float footMoveOffset;
    private Point head;
    private float headMoveOffset;
    private float maxRadiusPercent;
    private float minRadiusPercent;
    private Paint paint;
    private Path path;
    private float positionOffset;
    private float radiusMax;
    private float radiusMin;
    private float radiusOffset;
    private int tabWidth;

    @Override // com.shizhefei.view.indicator.slidebar.ScrollBar
    public View getSlideView() {
        return this;
    }

    public SpringBar(Context context, int i2) {
        this(context, i2, 0.9f, 0.35f);
    }

    public SpringBar(Context context, int i2, float f2, float f3) {
        super(context);
        this.acceleration = 0.5f;
        this.headMoveOffset = 0.6f;
        this.footMoveOffset = 1.0f - 0.6f;
        this.maxRadiusPercent = f2;
        this.minRadiusPercent = f3;
        this.foot = new Point();
        this.head = new Point();
        this.path = new Path();
        Paint paint = new Paint();
        this.paint = paint;
        paint.setAntiAlias(true);
        this.paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.paint.setStrokeWidth(1.0f);
        this.paint.setColor(i2);
    }

    @Override // com.shizhefei.view.indicator.slidebar.ScrollBar
    public int getHeight(int i2) {
        float f2 = i2 / 2;
        this.foot.setY(f2);
        this.head.setY(f2);
        float f3 = this.maxRadiusPercent * f2;
        this.radiusMax = f3;
        float f4 = f2 * this.minRadiusPercent;
        this.radiusMin = f4;
        this.radiusOffset = f3 - f4;
        return i2;
    }

    @Override // com.shizhefei.view.indicator.slidebar.ScrollBar
    public int getWidth(int i2) {
        this.tabWidth = i2;
        float f2 = this.positionOffset;
        if (f2 < 0.02f || f2 > 0.98f) {
            onPageScrolled(0, 0.0f, 0);
        }
        return i2 * 2;
    }

    @Override // com.shizhefei.view.indicator.slidebar.ScrollBar
    public ScrollBar.Gravity getGravity() {
        return ScrollBar.Gravity.CENTENT_BACKGROUND;
    }

    @Override // com.shizhefei.view.indicator.slidebar.ScrollBar
    public void onPageScrolled(int i2, float f2, int i3) {
        this.positionOffset = f2;
        float f3 = 0.0f;
        if (f2 < 0.02f || f2 > 0.98f) {
            this.head.setX(getOffsetX(0.0f));
            this.foot.setX(getOffsetX(0.0f));
            this.head.setRadius(this.radiusMax);
            this.foot.setRadius(this.radiusMax);
            return;
        }
        if (f2 < 0.5f) {
            this.head.setRadius(this.radiusMin);
        } else {
            this.head.setRadius((((f2 - 0.5f) / 0.5f) * this.radiusOffset) + this.radiusMin);
        }
        float f4 = 1.0f;
        if (f2 < 0.5f) {
            this.foot.setRadius(((1.0f - (f2 / 0.5f)) * this.radiusOffset) + this.radiusMin);
        } else {
            this.foot.setRadius(this.radiusMin);
        }
        float f5 = this.headMoveOffset;
        if (f2 > f5) {
            float f6 = (f2 - f5) / (1.0f - f5);
            float f7 = this.acceleration;
            f3 = (float) ((Math.atan(((f6 * f7) * 2.0f) - f7) + Math.atan(this.acceleration)) / (Math.atan(this.acceleration) * 2.0d));
        }
        this.head.setX(getOffsetX(f2) - (f3 * getPositionDistance(i2)));
        if (f2 < this.footMoveOffset) {
            float f8 = this.acceleration;
            f4 = (float) ((Math.atan((((f2 / r12) * f8) * 2.0f) - f8) + Math.atan(this.acceleration)) / (Math.atan(this.acceleration) * 2.0d));
        }
        this.foot.setX(getOffsetX(f2) - (f4 * getPositionDistance(i2)));
    }

    private float getOffsetX(float f2) {
        int i2 = this.tabWidth;
        return (((i2 * 2) - (i2 / 4)) - (i2 * (1.0f - f2))) + (i2 / 4.0f);
    }

    private float getPositionDistance(int i2) {
        return this.tabWidth;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        makePath();
        canvas.drawColor(0);
        canvas.drawPath(this.path, this.paint);
        canvas.drawCircle(this.head.getX(), this.head.getY(), this.head.getRadius(), this.paint);
        canvas.drawCircle(this.foot.getX(), this.foot.getY(), this.foot.getRadius(), this.paint);
        super.onDraw(canvas);
    }

    private void makePath() {
        float radius = (float) (this.foot.getRadius() * Math.sin(Math.atan((this.head.getY() - this.foot.getY()) / (this.head.getX() - this.foot.getX()))));
        float radius2 = (float) (this.foot.getRadius() * Math.cos(Math.atan((this.head.getY() - this.foot.getY()) / (this.head.getX() - this.foot.getX()))));
        float radius3 = (float) (this.head.getRadius() * Math.sin(Math.atan((this.head.getY() - this.foot.getY()) / (this.head.getX() - this.foot.getX()))));
        float radius4 = (float) (this.head.getRadius() * Math.cos(Math.atan((this.head.getY() - this.foot.getY()) / (this.head.getX() - this.foot.getX()))));
        float x = this.foot.getX() - radius;
        float y = this.foot.getY() + radius2;
        float x2 = this.foot.getX() + radius;
        float y2 = this.foot.getY() - radius2;
        float x3 = this.head.getX() - radius3;
        float y3 = this.head.getY() + radius4;
        float x4 = this.head.getX() + radius3;
        float y4 = this.head.getY() - radius4;
        float x5 = (this.head.getX() + this.foot.getX()) / 2.0f;
        float y5 = (this.head.getY() + this.foot.getY()) / 2.0f;
        this.path.reset();
        this.path.moveTo(x, y);
        this.path.quadTo(x5, y5, x3, y3);
        this.path.lineTo(x4, y4);
        this.path.quadTo(x5, y5, x2, y2);
        this.path.lineTo(x, y);
    }

    private class Point {
        private float radius;

        /* renamed from: x */
        private float f24706x;

        /* renamed from: y */
        private float f24707y;

        private Point() {
        }

        public float getX() {
            return this.f24706x;
        }

        public void setX(float f2) {
            this.f24706x = f2;
        }

        public float getY() {
            return this.f24707y;
        }

        public void setY(float f2) {
            this.f24707y = f2;
        }

        public float getRadius() {
            return this.radius;
        }

        public void setRadius(float f2) {
            this.radius = f2;
        }
    }
}
