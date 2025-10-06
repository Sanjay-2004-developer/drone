package com.cooingdv.rcufo.libs.verticalseekbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;

/* loaded from: classes2.dex */
public class VerticalSeekBarWrapper extends FrameLayout {
    public VerticalSeekBarWrapper(Context context) {
        this(context, null, 0);
    }

    public VerticalSeekBarWrapper(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VerticalSeekBarWrapper(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        if (useViewRotation()) {
            onSizeChangedUseViewRotation(i2, i3, i4, i5);
        } else {
            onSizeChangedTraditionalRotation(i2, i3, i4, i5);
        }
    }

    private void onSizeChangedTraditionalRotation(int i2, int i3, int i4, int i5) {
        VerticalSeekBar childSeekBar = getChildSeekBar();
        if (childSeekBar != null) {
            int paddingLeft = getPaddingLeft() + getPaddingRight();
            int paddingTop = getPaddingTop() + getPaddingBottom();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childSeekBar.getLayoutParams();
            layoutParams.width = -2;
            int i6 = i3 - paddingTop;
            layoutParams.height = Math.max(0, i6);
            childSeekBar.setLayoutParams(layoutParams);
            childSeekBar.measure(0, 0);
            int measuredWidth = childSeekBar.getMeasuredWidth();
            int i7 = i2 - paddingLeft;
            childSeekBar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, i7), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(Math.max(0, i6), 1073741824));
            layoutParams.gravity = 51;
            layoutParams.leftMargin = (Math.max(0, i7) - measuredWidth) / 2;
            childSeekBar.setLayoutParams(layoutParams);
        }
        super.onSizeChanged(i2, i3, i4, i5);
    }

    private void onSizeChangedUseViewRotation(int i2, int i3, int i4, int i5) {
        VerticalSeekBar childSeekBar = getChildSeekBar();
        if (childSeekBar != null) {
            childSeekBar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, i3 - (getPaddingTop() + getPaddingBottom())), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(0, i2 - (getPaddingLeft() + getPaddingRight())), Integer.MIN_VALUE));
        }
        applyViewRotation(i2, i3);
        super.onSizeChanged(i2, i3, i4, i5);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i2, int i3) {
        int measuredWidth;
        int measuredHeight;
        VerticalSeekBar childSeekBar = getChildSeekBar();
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        if (childSeekBar != null && mode != 1073741824) {
            int paddingLeft = getPaddingLeft() + getPaddingRight();
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, size - paddingLeft), mode);
            int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - paddingTop), mode2);
            if (useViewRotation()) {
                childSeekBar.measure(makeMeasureSpec2, makeMeasureSpec);
                measuredWidth = childSeekBar.getMeasuredHeight();
                measuredHeight = childSeekBar.getMeasuredWidth();
            } else {
                childSeekBar.measure(makeMeasureSpec, makeMeasureSpec2);
                measuredWidth = childSeekBar.getMeasuredWidth();
                measuredHeight = childSeekBar.getMeasuredHeight();
            }
            setMeasuredDimension(ViewCompat.resolveSizeAndState(measuredWidth + paddingLeft, i2, 0), ViewCompat.resolveSizeAndState(measuredHeight + paddingTop, i3, 0));
            return;
        }
        super.onMeasure(i2, i3);
    }

    void applyViewRotation() {
        applyViewRotation(getWidth(), getHeight());
    }

    private void applyViewRotation(int i2, int i3) {
        VerticalSeekBar childSeekBar = getChildSeekBar();
        if (childSeekBar != null) {
            boolean z = ViewCompat.getLayoutDirection(this) == 0;
            int rotationAngle = childSeekBar.getRotationAngle();
            int measuredWidth = childSeekBar.getMeasuredWidth();
            int measuredHeight = childSeekBar.getMeasuredHeight();
            int paddingLeft = getPaddingLeft() + getPaddingRight();
            int paddingTop = getPaddingTop() + getPaddingBottom();
            float max = (Math.max(0, i2 - paddingLeft) - measuredHeight) * 0.5f;
            ViewGroup.LayoutParams layoutParams = childSeekBar.getLayoutParams();
            layoutParams.width = Math.max(0, i3 - paddingTop);
            layoutParams.height = -2;
            childSeekBar.setLayoutParams(layoutParams);
            ViewCompat.setPivotX(childSeekBar, z ? 0.0f : Math.max(0, r11));
            ViewCompat.setPivotY(childSeekBar, 0.0f);
            if (rotationAngle == 90) {
                ViewCompat.setRotation(childSeekBar, 90.0f);
                if (z) {
                    ViewCompat.setTranslationX(childSeekBar, measuredHeight + max);
                    ViewCompat.setTranslationY(childSeekBar, 0.0f);
                    return;
                } else {
                    ViewCompat.setTranslationX(childSeekBar, -max);
                    ViewCompat.setTranslationY(childSeekBar, measuredWidth);
                    return;
                }
            }
            if (rotationAngle != 270) {
                return;
            }
            ViewCompat.setRotation(childSeekBar, 270.0f);
            if (z) {
                ViewCompat.setTranslationX(childSeekBar, max);
                ViewCompat.setTranslationY(childSeekBar, measuredWidth);
            } else {
                ViewCompat.setTranslationX(childSeekBar, -(measuredHeight + max));
                ViewCompat.setTranslationY(childSeekBar, 0.0f);
            }
        }
    }

    private VerticalSeekBar getChildSeekBar() {
        View childAt = getChildCount() > 0 ? getChildAt(0) : null;
        if (childAt instanceof VerticalSeekBar) {
            return (VerticalSeekBar) childAt;
        }
        return null;
    }

    private boolean useViewRotation() {
        VerticalSeekBar childSeekBar = getChildSeekBar();
        return childSeekBar != null && childSeekBar.useViewRotation();
    }
}
