package com.shizhefei.view.indicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.shizhefei.view.indicator.Indicator;
import com.shizhefei.view.indicator.slidebar.ScrollBar;

/* loaded from: classes4.dex */
public class RecyclerIndicatorView extends RecyclerView implements Indicator {
    private Indicator.IndicatorAdapter adapter;
    private boolean itemClickable;
    private LinearLayoutManager linearLayoutManager;
    private Indicator.OnItemSelectedListener onItemSelectedListener;
    private Indicator.OnTransitionListener onTransitionListener;
    private int pageScrollPosition;
    private int pageScrollState;
    private float positionOffset;
    private int positionOffsetPixels;
    private int[] prePositions;
    private int preSelectItem;
    private ProxyAdapter proxyAdapter;
    private ScrollBar scrollBar;
    private int selectItem;
    private int unScrollPosition;

    @Override // com.shizhefei.view.indicator.Indicator
    public Indicator.OnTransitionListener getOnTransitionListener() {
        return null;
    }

    public RecyclerIndicatorView(Context context) {
        super(context);
        this.unScrollPosition = -1;
        this.prePositions = new int[]{-1, -1};
        this.itemClickable = true;
        init();
    }

    public RecyclerIndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.unScrollPosition = -1;
        this.prePositions = new int[]{-1, -1};
        this.itemClickable = true;
        init();
    }

    public RecyclerIndicatorView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.unScrollPosition = -1;
        this.prePositions = new int[]{-1, -1};
        this.itemClickable = true;
        init();
    }

    private void init() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        this.linearLayoutManager = linearLayoutManager;
        setLayoutManager(linearLayoutManager);
    }

    @Override // com.shizhefei.view.indicator.Indicator
    public void setAdapter(Indicator.IndicatorAdapter indicatorAdapter) {
        this.adapter = indicatorAdapter;
        ProxyAdapter proxyAdapter = new ProxyAdapter(indicatorAdapter);
        this.proxyAdapter = proxyAdapter;
        setAdapter(proxyAdapter);
    }

    @Override // com.shizhefei.view.indicator.Indicator
    public void setOnItemSelectListener(Indicator.OnItemSelectedListener onItemSelectedListener) {
        this.onItemSelectedListener = onItemSelectedListener;
    }

    @Override // com.shizhefei.view.indicator.Indicator
    public Indicator.OnItemSelectedListener getOnItemSelectListener() {
        return this.onItemSelectedListener;
    }

    @Override // com.shizhefei.view.indicator.Indicator
    public void setOnTransitionListener(Indicator.OnTransitionListener onTransitionListener) {
        this.onTransitionListener = onTransitionListener;
        updateSelectTab(this.selectItem);
        updateTabTransition(this.selectItem);
    }

    @Override // com.shizhefei.view.indicator.Indicator
    public void setScrollBar(ScrollBar scrollBar) {
        this.scrollBar = scrollBar;
    }

    @Override // com.shizhefei.view.indicator.Indicator
    public Indicator.IndicatorAdapter getIndicatorAdapter() {
        return this.adapter;
    }

    @Override // com.shizhefei.view.indicator.Indicator
    public void setCurrentItem(int i2) {
        setCurrentItem(i2, true);
    }

    @Override // com.shizhefei.view.indicator.Indicator
    public void setCurrentItem(int i2, boolean z) {
        this.preSelectItem = this.selectItem;
        this.selectItem = i2;
        if (this.pageScrollState == 0) {
            scrollToTab(i2, 0.0f);
            updateSelectTab(i2);
            this.unScrollPosition = i2;
        } else if (this.onItemSelectedListener == null) {
            updateSelectTab(i2);
        }
        Indicator.OnItemSelectedListener onItemSelectedListener = this.onItemSelectedListener;
        if (onItemSelectedListener != null) {
            onItemSelectedListener.onItemSelected(getItemView(i2), this.selectItem, this.preSelectItem);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    protected void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        Indicator.IndicatorAdapter indicatorAdapter = this.adapter;
        if (indicatorAdapter == null || indicatorAdapter.getCount() <= 0) {
            return;
        }
        scrollToTab(this.selectItem, 0.0f);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        int i6 = this.unScrollPosition;
        if (i6 != -1) {
            this.linearLayoutManager.findViewByPosition(i6);
            scrollToTab(this.unScrollPosition, 0.0f);
            this.unScrollPosition = -1;
        }
    }

    private void smoothScrollToPosition(int i2, final int i3) {
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(getContext()) { // from class: com.shizhefei.view.indicator.RecyclerIndicatorView.1
            @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
            public PointF computeScrollVectorForPosition(int i4) {
                PointF computeScrollVectorForPosition = RecyclerIndicatorView.this.linearLayoutManager.computeScrollVectorForPosition(i4);
                computeScrollVectorForPosition.x += i3;
                return computeScrollVectorForPosition;
            }
        };
        linearSmoothScroller.setTargetPosition(i2);
        this.linearLayoutManager.startSmoothScroll(linearSmoothScroller);
    }

    private void updateSelectTab(int i2) {
        View itemView = getItemView(this.preSelectItem);
        if (itemView != null) {
            itemView.setSelected(false);
        }
        View itemView2 = getItemView(i2);
        if (itemView2 != null) {
            itemView2.setSelected(true);
        }
    }

    private void updateTabTransition(int i2) {
        if (this.onTransitionListener == null) {
            return;
        }
        View itemView = getItemView(this.preSelectItem);
        if (itemView != null) {
            this.onTransitionListener.onTransition(itemView, this.preSelectItem, 0.0f);
        }
        View itemView2 = getItemView(i2);
        if (itemView2 != null) {
            this.onTransitionListener.onTransition(itemView2, i2, 1.0f);
        }
    }

    protected void scrollToTab(int i2, float f2) {
        int i3;
        View findViewByPosition = this.linearLayoutManager.findViewByPosition(i2);
        int i4 = i2 + 1;
        View findViewByPosition2 = this.linearLayoutManager.findViewByPosition(i4);
        if (findViewByPosition != null) {
            float measuredWidth = getMeasuredWidth() / 2.0f;
            float measuredWidth2 = measuredWidth - (findViewByPosition.getMeasuredWidth() / 2.0f);
            if (findViewByPosition2 != null) {
                measuredWidth2 -= ((findViewByPosition.getMeasuredWidth() - (measuredWidth - (findViewByPosition2.getMeasuredWidth() / 2.0f))) + measuredWidth2) * f2;
            }
            i3 = (int) measuredWidth2;
        } else {
            i3 = 0;
        }
        if (this.onTransitionListener != null) {
            for (int i5 : this.prePositions) {
                View itemView = getItemView(i5);
                if (i5 != i2 && i5 != i4 && itemView != null) {
                    this.onTransitionListener.onTransition(itemView, i5, 0.0f);
                }
            }
            View itemView2 = getItemView(this.preSelectItem);
            if (itemView2 != null) {
                this.onTransitionListener.onTransition(itemView2, this.preSelectItem, 0.0f);
            }
            this.linearLayoutManager.scrollToPositionWithOffset(i2, i3);
            View itemView3 = getItemView(i2);
            if (itemView3 != null) {
                this.onTransitionListener.onTransition(itemView3, i2, 1.0f - f2);
                this.prePositions[0] = i2;
            }
            View itemView4 = getItemView(i4);
            if (itemView4 != null) {
                this.onTransitionListener.onTransition(itemView4, i4, f2);
                this.prePositions[1] = i4;
            }
        }
    }

    @Override // com.shizhefei.view.indicator.Indicator
    public View getItemView(int i2) {
        LinearLayout linearLayout = (LinearLayout) this.linearLayoutManager.findViewByPosition(i2);
        return linearLayout != null ? linearLayout.getChildAt(0) : linearLayout;
    }

    @Override // com.shizhefei.view.indicator.Indicator
    public int getCurrentItem() {
        return this.selectItem;
    }

    @Override // com.shizhefei.view.indicator.Indicator
    public int getPreSelectItem() {
        return this.preSelectItem;
    }

    @Override // com.shizhefei.view.indicator.Indicator
    public void onPageScrolled(int i2, float f2, int i3) {
        this.positionOffsetPixels = i3;
        this.pageScrollPosition = i2;
        this.positionOffset = f2;
        ScrollBar scrollBar = this.scrollBar;
        if (scrollBar != null) {
            scrollBar.onPageScrolled(i2, f2, i3);
        }
        scrollToTab(i2, f2);
    }

    @Override // com.shizhefei.view.indicator.Indicator
    public void onPageScrollStateChanged(int i2) {
        this.pageScrollState = i2;
    }

    @Override // com.shizhefei.view.indicator.Indicator
    public void setItemClickable(boolean z) {
        this.itemClickable = z;
    }

    @Override // com.shizhefei.view.indicator.Indicator
    public boolean isItemClickable() {
        return this.itemClickable;
    }

    private class ProxyAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        private Indicator.IndicatorAdapter adapter;
        private View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.shizhefei.view.indicator.RecyclerIndicatorView.ProxyAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (RecyclerIndicatorView.this.itemClickable) {
                    RecyclerIndicatorView.this.setCurrentItem(((Integer) view.getTag()).intValue(), true);
                }
            }
        };

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i2) {
            return 1;
        }

        public ProxyAdapter(Indicator.IndicatorAdapter indicatorAdapter) {
            this.adapter = indicatorAdapter;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
            LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
            linearLayout.setLayoutParams(new RecyclerView.LayoutParams(-2, -1));
            return new RecyclerView.ViewHolder(linearLayout) { // from class: com.shizhefei.view.indicator.RecyclerIndicatorView.ProxyAdapter.1
            };
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i2) {
            LinearLayout linearLayout = (LinearLayout) viewHolder.itemView;
            View childAt = linearLayout.getChildAt(0);
            linearLayout.removeAllViews();
            linearLayout.addView(this.adapter.getView(i2, childAt, linearLayout));
            linearLayout.setTag(Integer.valueOf(i2));
            linearLayout.setOnClickListener(this.onClickListener);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
            super.onViewAttachedToWindow(viewHolder);
            int layoutPosition = viewHolder.getLayoutPosition();
            View childAt = ((LinearLayout) viewHolder.itemView).getChildAt(0);
            childAt.setSelected(RecyclerIndicatorView.this.selectItem == layoutPosition);
            if (RecyclerIndicatorView.this.onTransitionListener != null) {
                if (RecyclerIndicatorView.this.selectItem == layoutPosition) {
                    RecyclerIndicatorView.this.onTransitionListener.onTransition(childAt, layoutPosition, 1.0f);
                } else {
                    RecyclerIndicatorView.this.onTransitionListener.onTransition(childAt, layoutPosition, 0.0f);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.adapter.getCount();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        ScrollBar scrollBar = this.scrollBar;
        if (scrollBar != null && scrollBar.getGravity() == ScrollBar.Gravity.CENTENT_BACKGROUND) {
            drawSlideBar(canvas);
        }
        super.dispatchDraw(canvas);
        ScrollBar scrollBar2 = this.scrollBar;
        if (scrollBar2 == null || scrollBar2.getGravity() == ScrollBar.Gravity.CENTENT_BACKGROUND) {
            return;
        }
        drawSlideBar(canvas);
    }

    private void drawSlideBar(Canvas canvas) {
        int height;
        int measureScrollBar;
        float measuredWidth;
        ProxyAdapter proxyAdapter = this.proxyAdapter;
        if (proxyAdapter == null || this.scrollBar == null || proxyAdapter.getItemCount() == 0) {
            return;
        }
        int i2 = C86252.f24704x2bb83862[this.scrollBar.getGravity().ordinal()];
        if (i2 == 1 || i2 == 2) {
            height = (getHeight() - this.scrollBar.getHeight(getHeight())) / 2;
        } else {
            height = (i2 == 3 || i2 == 4) ? 0 : getHeight() - this.scrollBar.getHeight(getHeight());
        }
        if (this.pageScrollState == 0) {
            View findViewByPosition = this.linearLayoutManager.findViewByPosition(this.selectItem);
            measureScrollBar = measureScrollBar(this.selectItem, 0.0f, true);
            if (findViewByPosition == null) {
                return;
            } else {
                measuredWidth = findViewByPosition.getLeft();
            }
        } else {
            View findViewByPosition2 = this.linearLayoutManager.findViewByPosition(this.pageScrollPosition);
            measureScrollBar = measureScrollBar(this.pageScrollPosition, this.positionOffset, true);
            if (findViewByPosition2 == null) {
                return;
            } else {
                measuredWidth = (findViewByPosition2.getMeasuredWidth() * this.positionOffset) + findViewByPosition2.getLeft();
            }
        }
        int width = this.scrollBar.getSlideView().getWidth();
        int save = canvas.save();
        canvas.translate(measuredWidth + ((measureScrollBar - width) / 2), height);
        canvas.clipRect(0, 0, width, this.scrollBar.getSlideView().getHeight());
        this.scrollBar.getSlideView().draw(canvas);
        canvas.restoreToCount(save);
    }

    /* renamed from: com.shizhefei.view.indicator.RecyclerIndicatorView$2 */
    static /* synthetic */ class C86252 {

        /* renamed from: $SwitchMap$com$shizhefei$view$indicator$slidebar$ScrollBar$Gravity */
        static final /* synthetic */ int[] f24704x2bb83862;

        static {
            int[] iArr = new int[ScrollBar.Gravity.values().length];
            f24704x2bb83862 = iArr;
            try {
                iArr[ScrollBar.Gravity.CENTENT_BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24704x2bb83862[ScrollBar.Gravity.CENTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24704x2bb83862[ScrollBar.Gravity.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24704x2bb83862[ScrollBar.Gravity.TOP_FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24704x2bb83862[ScrollBar.Gravity.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24704x2bb83862[ScrollBar.Gravity.BOTTOM_FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private int measureScrollBar(int i2, float f2, boolean z) {
        ScrollBar scrollBar = this.scrollBar;
        if (scrollBar == null) {
            return 0;
        }
        View slideView = scrollBar.getSlideView();
        if (slideView.isLayoutRequested() || z) {
            View findViewByPosition = this.linearLayoutManager.findViewByPosition(i2);
            View findViewByPosition2 = this.linearLayoutManager.findViewByPosition(i2 + 1);
            if (findViewByPosition != null) {
                int width = (int) ((findViewByPosition.getWidth() * (1.0f - f2)) + (findViewByPosition2 == null ? 0.0f : findViewByPosition2.getWidth() * f2));
                int width2 = this.scrollBar.getWidth(width);
                int height = this.scrollBar.getHeight(getHeight());
                slideView.measure(width2, height);
                slideView.layout(0, 0, width2, height);
                return width;
            }
        }
        return this.scrollBar.getSlideView().getWidth();
    }
}
