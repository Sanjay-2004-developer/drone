package com.shizhefei.view.indicator.slidebar;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.shizhefei.view.indicator.slidebar.ScrollBar;

/* loaded from: classes4.dex */
public class LayoutBar implements ScrollBar {
    protected Context context;
    protected ScrollBar.Gravity gravity;
    protected int height;
    protected int layoutId;
    private ViewGroup.LayoutParams layoutParams;
    protected View view;
    protected int width;

    @Override // com.shizhefei.view.indicator.slidebar.ScrollBar
    public void onPageScrolled(int i2, float f2, int i3) {
    }

    public LayoutBar(Context context, int i2) {
        this(context, i2, ScrollBar.Gravity.BOTTOM);
    }

    public LayoutBar(Context context, int i2, ScrollBar.Gravity gravity) {
        this.context = context;
        this.layoutId = i2;
        View inflate = LayoutInflater.from(context).inflate(i2, (ViewGroup) new LinearLayout(context), false);
        this.view = inflate;
        this.layoutParams = inflate.getLayoutParams();
        this.height = this.view.getLayoutParams().height;
        this.width = this.view.getLayoutParams().width;
        this.gravity = gravity;
    }

    @Override // com.shizhefei.view.indicator.slidebar.ScrollBar
    public int getHeight(int i2) {
        int i3 = this.height;
        if (i3 > 0) {
            return i3;
        }
        this.layoutParams.height = i2;
        return i2;
    }

    @Override // com.shizhefei.view.indicator.slidebar.ScrollBar
    public int getWidth(int i2) {
        int i3 = this.width;
        if (i3 > 0) {
            return i3;
        }
        this.layoutParams.width = i2;
        return i2;
    }

    @Override // com.shizhefei.view.indicator.slidebar.ScrollBar
    public View getSlideView() {
        return this.view;
    }

    @Override // com.shizhefei.view.indicator.slidebar.ScrollBar
    public ScrollBar.Gravity getGravity() {
        return this.gravity;
    }
}
