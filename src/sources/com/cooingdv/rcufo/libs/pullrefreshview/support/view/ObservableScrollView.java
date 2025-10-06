package com.cooingdv.rcufo.libs.pullrefreshview.support.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ScrollView;
import com.cooingdv.rcufo.libs.pullrefreshview.support.impl.OnScrollListener;

/* loaded from: classes2.dex */
public class ObservableScrollView extends ScrollView {
    private OnScrollListener onScrollListener;

    public ObservableScrollView(Context context) {
        super(context);
        this.onScrollListener = null;
    }

    public ObservableScrollView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.onScrollListener = null;
    }

    public ObservableScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.onScrollListener = null;
    }

    public void setOnScrollListener(OnScrollListener onScrollListener) {
        this.onScrollListener = onScrollListener;
    }

    @Override // android.view.View
    protected void onScrollChanged(int i2, int i3, int i4, int i5) {
        super.onScrollChanged(i2, i3, i4, i5);
        OnScrollListener onScrollListener = this.onScrollListener;
        if (onScrollListener != null) {
            onScrollListener.onScrollChanged(this, i2, i3, i4, i5);
        }
    }
}
