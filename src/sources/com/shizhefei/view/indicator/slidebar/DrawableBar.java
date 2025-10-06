package com.shizhefei.view.indicator.slidebar;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.shizhefei.view.indicator.slidebar.ScrollBar;

/* loaded from: classes4.dex */
public class DrawableBar implements ScrollBar {
    protected Drawable drawable;
    protected int drawableId;
    protected ScrollBar.Gravity gravity;
    protected View view;

    @Override // com.shizhefei.view.indicator.slidebar.ScrollBar
    public void onPageScrolled(int i2, float f2, int i3) {
    }

    public DrawableBar(Context context, int i2) {
        this(context, i2, ScrollBar.Gravity.BOTTOM);
    }

    public DrawableBar(Context context, int i2, ScrollBar.Gravity gravity) {
        this(context, context.getResources().getDrawable(i2), gravity);
    }

    public DrawableBar(Context context, Drawable drawable) {
        this(context, drawable, ScrollBar.Gravity.BOTTOM);
    }

    public DrawableBar(Context context, Drawable drawable, ScrollBar.Gravity gravity) {
        this.view = new View(context);
        this.drawable = drawable;
        this.view.setBackground(drawable);
        this.gravity = gravity;
    }

    public int getColor() {
        return this.drawableId;
    }

    public void setColor(int i2) {
        this.drawableId = i2;
        this.view.setBackgroundColor(i2);
    }

    @Override // com.shizhefei.view.indicator.slidebar.ScrollBar
    public int getHeight(int i2) {
        return this.drawable.getIntrinsicHeight();
    }

    @Override // com.shizhefei.view.indicator.slidebar.ScrollBar
    public int getWidth(int i2) {
        return this.drawable.getIntrinsicWidth();
    }

    @Override // com.shizhefei.view.indicator.slidebar.ScrollBar
    public View getSlideView() {
        return this.view;
    }

    @Override // com.shizhefei.view.indicator.slidebar.ScrollBar
    public ScrollBar.Gravity getGravity() {
        return this.gravity;
    }

    public DrawableBar setGravity(ScrollBar.Gravity gravity) {
        this.gravity = gravity;
        return this;
    }
}
