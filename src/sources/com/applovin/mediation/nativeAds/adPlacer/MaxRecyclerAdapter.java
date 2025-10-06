package com.applovin.mediation.nativeAds.adPlacer;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.applovin.impl.mediation.nativeAds.p097a.C1644c;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C1872R;
import java.util.Collection;

/* loaded from: classes.dex */
public class MaxRecyclerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements MaxAdPlacer.Listener {
    private MaxAdPlacer.Listener aYX;
    private final MaxAdPlacer aZc;
    private final RecyclerView.Adapter aZd;
    private final C1869a aZe;
    private RecyclerView aZf;
    private C1644c aZg;
    private int aZh;
    private AdPositionBehavior aZi;

    public enum AdPositionBehavior {
        DYNAMIC_EXCEPT_ON_APPEND,
        DYNAMIC,
        FIXED
    }

    public MaxRecyclerAdapter(MaxAdPlacerSettings maxAdPlacerSettings, RecyclerView.Adapter adapter, Activity activity) {
        C1869a c1869a = new C1869a();
        this.aZe = c1869a;
        this.aZh = 8;
        this.aZi = AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND;
        MaxAdPlacer maxAdPlacer = new MaxAdPlacer(maxAdPlacerSettings, activity);
        this.aZc = maxAdPlacer;
        maxAdPlacer.setListener(this);
        super.setHasStableIds(adapter.hasStableIds());
        this.aZd = adapter;
        adapter.registerAdapterDataObserver(c1869a);
    }

    public void destroy() {
        try {
            this.aZd.unregisterAdapterDataObserver(this.aZe);
        } catch (Exception unused) {
        }
        this.aZc.destroy();
        C1644c c1644c = this.aZg;
        if (c1644c != null) {
            c1644c.destroy();
        }
    }

    public void setListener(MaxAdPlacer.Listener listener) {
        this.aYX = listener;
    }

    public void setLookAhead(int i2) {
        this.aZh = i2;
    }

    public void setAdPositionBehavior(AdPositionBehavior adPositionBehavior) {
        this.aZi = adPositionBehavior;
    }

    public MaxAdPlacer getAdPlacer() {
        return this.aZc;
    }

    public void loadAds() {
        this.aZc.loadAds();
    }

    public int getAdjustedPosition(int i2) {
        return this.aZc.getAdjustedPosition(i2);
    }

    public int getOriginalPosition(int i2) {
        return this.aZc.getOriginalPosition(i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        if (i2 == -42) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C1872R.layout.max_native_ad_recycler_view_item, viewGroup, false);
            ViewGroup.LayoutParams layoutParams = inflate.getLayoutParams();
            RecyclerView.LayoutManager layoutManager = this.aZf.getLayoutManager();
            if (layoutManager != null && layoutManager.canScrollHorizontally()) {
                layoutParams.width = -2;
                layoutParams.height = -1;
            } else {
                layoutParams.width = -1;
                layoutParams.height = -2;
            }
            inflate.setLayoutParams(layoutParams);
            return new MaxAdRecyclerViewHolder(inflate);
        }
        return this.aZd.onCreateViewHolder(viewGroup, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i2) {
        int dpToPx;
        int dpToPx2;
        this.aZg.m8238a(viewHolder.itemView, i2);
        if (this.aZc.isAdPosition(i2)) {
            AppLovinSdkUtils.Size adSize = this.aZc.getAdSize(i2, m10094hc(i2));
            ViewGroup containerView = ((MaxAdRecyclerViewHolder) viewHolder).getContainerView();
            ViewGroup.LayoutParams layoutParams = containerView.getLayoutParams();
            if (adSize != AppLovinSdkUtils.Size.ZERO) {
                if (adSize.getWidth() < 0) {
                    dpToPx = adSize.getWidth();
                } else {
                    dpToPx = AppLovinSdkUtils.dpToPx(containerView.getContext(), adSize.getWidth());
                }
                layoutParams.width = dpToPx;
                if (adSize.getHeight() < 0) {
                    dpToPx2 = adSize.getHeight();
                } else {
                    dpToPx2 = AppLovinSdkUtils.dpToPx(containerView.getContext(), adSize.getHeight());
                }
                layoutParams.height = dpToPx2;
                containerView.setLayoutParams(layoutParams);
                this.aZc.renderAd(i2, containerView);
                return;
            }
            layoutParams.width = -2;
            layoutParams.height = -2;
            containerView.setLayoutParams(layoutParams);
            return;
        }
        this.aZd.onBindViewHolder(viewHolder, this.aZc.getOriginalPosition(i2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i2) {
        if (this.aZc.isAdPosition(i2)) {
            return -42;
        }
        return this.aZd.getItemViewType(this.aZc.getOriginalPosition(i2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void setHasStableIds(boolean z) {
        super.setHasStableIds(z);
        this.aZd.unregisterAdapterDataObserver(this.aZe);
        this.aZd.setHasStableIds(z);
        this.aZd.registerAdapterDataObserver(this.aZe);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i2) {
        if (!this.aZd.hasStableIds()) {
            return -1L;
        }
        if (this.aZc.isFilledPosition(i2)) {
            return this.aZc.getAdItemId(i2);
        }
        return this.aZd.getItemId(this.aZc.getOriginalPosition(i2));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.aZc.getAdjustedCount(this.aZd.getItemCount());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.aZf = recyclerView;
        C1644c c1644c = new C1644c(recyclerView);
        this.aZg = c1644c;
        c1644c.m8239a(new C1644c.a() { // from class: com.applovin.mediation.nativeAds.adPlacer.MaxRecyclerAdapter.1
            @Override // com.applovin.impl.mediation.nativeAds.p097a.C1644c.a
            /* renamed from: S */
            public void mo8241S(int i2, int i3) {
                MaxRecyclerAdapter.this.aZc.updateFillablePositions(i2, Math.min(i3 + MaxRecyclerAdapter.this.aZh, MaxRecyclerAdapter.this.getItemCount() - 1));
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        super.onDetachedFromRecyclerView(recyclerView);
        this.aZf = null;
        C1644c c1644c = this.aZg;
        if (c1644c != null) {
            c1644c.destroy();
            this.aZg = null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        C1644c c1644c = this.aZg;
        if (c1644c != null) {
            c1644c.m8240k(viewHolder.itemView);
        }
        if (viewHolder instanceof MaxAdRecyclerViewHolder) {
            if (this.aZc.isFilledPosition(viewHolder.getBindingAdapterPosition())) {
                ((MaxAdRecyclerViewHolder) viewHolder).getContainerView().removeAllViews();
            }
            super.onViewRecycled(viewHolder);
            return;
        }
        this.aZd.onViewRecycled(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public boolean onFailedToRecycleView(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof MaxAdRecyclerViewHolder) {
            return super.onFailedToRecycleView(viewHolder);
        }
        return this.aZd.onFailedToRecycleView(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof MaxAdRecyclerViewHolder) {
            super.onViewAttachedToWindow(viewHolder);
        } else {
            this.aZd.onViewAttachedToWindow(viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof MaxAdRecyclerViewHolder) {
            super.onViewDetachedFromWindow(viewHolder);
        } else {
            this.aZd.onViewDetachedFromWindow(viewHolder);
        }
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdLoaded(int i2) {
        notifyItemChanged(i2);
        MaxAdPlacer.Listener listener = this.aYX;
        if (listener != null) {
            listener.onAdLoaded(i2);
        }
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdRemoved(int i2) {
        MaxAdPlacer.Listener listener = this.aYX;
        if (listener != null) {
            listener.onAdRemoved(i2);
        }
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdClicked(MaxAd maxAd) {
        MaxAdPlacer.Listener listener = this.aYX;
        if (listener != null) {
            listener.onAdClicked(maxAd);
        }
    }

    @Override // com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer.Listener
    public void onAdRevenuePaid(MaxAd maxAd) {
        MaxAdPlacer.Listener listener = this.aYX;
        if (listener != null) {
            listener.onAdRevenuePaid(maxAd);
        }
    }

    /* renamed from: hc */
    private int m10094hc(int i2) {
        int pxToDp = AppLovinSdkUtils.pxToDp(this.aZf.getContext(), this.aZf.getWidth());
        RecyclerView.LayoutManager layoutManager = this.aZf.getLayoutManager();
        if (!(layoutManager instanceof GridLayoutManager)) {
            return layoutManager instanceof StaggeredGridLayoutManager ? pxToDp / ((StaggeredGridLayoutManager) layoutManager).getSpanCount() : pxToDp;
        }
        GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
        return (pxToDp / gridLayoutManager.getSpanCount()) * gridLayoutManager.getSpanSizeLookup().getSpanSize(i2);
    }

    /* renamed from: com.applovin.mediation.nativeAds.adPlacer.MaxRecyclerAdapter$a */
    private class C1869a extends RecyclerView.AdapterDataObserver {
        private C1869a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            MaxRecyclerAdapter.this.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i2, int i3) {
            int adjustedPosition = MaxRecyclerAdapter.this.aZc.getAdjustedPosition(i2);
            MaxRecyclerAdapter.this.notifyItemRangeChanged(adjustedPosition, (MaxRecyclerAdapter.this.aZc.getAdjustedPosition((i2 + i3) - 1) - adjustedPosition) + 1);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i2, int i3) {
            boolean z = i2 + i3 >= MaxRecyclerAdapter.this.aZd.getItemCount();
            if (MaxRecyclerAdapter.this.aZi != AdPositionBehavior.FIXED && (MaxRecyclerAdapter.this.aZi != AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND || !z)) {
                int adjustedPosition = MaxRecyclerAdapter.this.aZc.getAdjustedPosition(i2);
                for (int i4 = 0; i4 < i3; i4++) {
                    MaxRecyclerAdapter.this.aZc.insertItem(adjustedPosition);
                }
                MaxRecyclerAdapter.this.notifyItemRangeInserted(adjustedPosition, i3);
                return;
            }
            MaxRecyclerAdapter.this.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i2, int i3) {
            int itemCount = MaxRecyclerAdapter.this.aZd.getItemCount();
            boolean z = i2 + i3 >= itemCount;
            if (MaxRecyclerAdapter.this.aZi != AdPositionBehavior.FIXED && (MaxRecyclerAdapter.this.aZi != AdPositionBehavior.DYNAMIC_EXCEPT_ON_APPEND || !z)) {
                int adjustedPosition = MaxRecyclerAdapter.this.aZc.getAdjustedPosition(i2);
                int adjustedCount = MaxRecyclerAdapter.this.aZc.getAdjustedCount(itemCount + i3);
                for (int i4 = 0; i4 < i3; i4++) {
                    MaxRecyclerAdapter.this.aZc.removeItem(adjustedPosition);
                }
                int adjustedCount2 = MaxRecyclerAdapter.this.aZc.getAdjustedCount(itemCount);
                int i5 = adjustedCount - adjustedCount2;
                Collection<Integer> clearTrailingAds = MaxRecyclerAdapter.this.aZc.clearTrailingAds(adjustedCount2 - 1);
                if (!clearTrailingAds.isEmpty()) {
                    i5 += clearTrailingAds.size();
                }
                MaxRecyclerAdapter.this.notifyItemRangeRemoved(adjustedPosition - (i5 - i3), i5);
                return;
            }
            MaxRecyclerAdapter.this.notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i2, int i3, int i4) {
            MaxRecyclerAdapter.this.notifyDataSetChanged();
        }
    }

    public static class MaxAdRecyclerViewHolder extends RecyclerView.ViewHolder {
        private final ViewGroup aZl;

        public MaxAdRecyclerViewHolder(View view) {
            super(view);
            this.aZl = (ViewGroup) view.findViewById(C1872R.id.applovin_native_ad_view_container);
        }

        public ViewGroup getContainerView() {
            return this.aZl;
        }
    }
}
