package com.unad.sdk.adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.ads.AdOptionsView;
import com.facebook.ads.MediaView;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdLayout;
import com.unad.sdk.C8638R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class FBAdRecyclerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private static final int AD_TYPE = 1;
    private Activity mActivity;
    private List<NativeAd> mAdItems;

    /* renamed from: com.unad.sdk.adapter.FBAdRecyclerAdapter$a */
    private static class C8702a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        NativeAdLayout f24975a;

        /* renamed from: b */
        MediaView f24976b;

        /* renamed from: c */
        MediaView f24977c;

        /* renamed from: d */
        TextView f24978d;

        /* renamed from: e */
        TextView f24979e;

        /* renamed from: f */
        TextView f24980f;

        /* renamed from: g */
        TextView f24981g;

        /* renamed from: h */
        Button f24982h;

        /* renamed from: i */
        LinearLayout f24983i;

        C8702a(NativeAdLayout nativeAdLayout) {
            super(nativeAdLayout);
            this.f24975a = nativeAdLayout;
            this.f24976b = (MediaView) nativeAdLayout.findViewById(C8638R.id.native_ad_media);
            this.f24978d = (TextView) nativeAdLayout.findViewById(C8638R.id.native_ad_title);
            this.f24979e = (TextView) nativeAdLayout.findViewById(C8638R.id.native_ad_body);
            this.f24980f = (TextView) nativeAdLayout.findViewById(C8638R.id.native_ad_social_context);
            this.f24981g = (TextView) nativeAdLayout.findViewById(C8638R.id.native_ad_sponsored_label);
            this.f24982h = (Button) nativeAdLayout.findViewById(C8638R.id.native_ad_call_to_action);
            this.f24977c = (MediaView) nativeAdLayout.findViewById(C8638R.id.native_ad_icon);
            this.f24983i = (LinearLayout) nativeAdLayout.findViewById(C8638R.id.ad_choices_container);
        }
    }

    public FBAdRecyclerAdapter(Activity activity, List<NativeAd> list) {
        this.mAdItems = list;
        this.mActivity = activity;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mAdItems.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i2) {
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i2) {
        NativeAd nativeAd = this.mAdItems.get(i2);
        C8702a c8702a = (C8702a) viewHolder;
        c8702a.f24983i.removeAllViews();
        if (nativeAd != null) {
            c8702a.f24978d.setText(nativeAd.getAdvertiserName());
            c8702a.f24979e.setText(nativeAd.getAdBodyText());
            c8702a.f24980f.setText(nativeAd.getAdSocialContext());
            c8702a.f24981g.setText("Sponsored");
            c8702a.f24982h.setText(nativeAd.getAdCallToAction());
            c8702a.f24982h.setVisibility(nativeAd.hasCallToAction() ? 0 : 4);
            c8702a.f24983i.addView(new AdOptionsView(this.mActivity, nativeAd, c8702a.f24975a), 0);
            ArrayList arrayList = new ArrayList();
            arrayList.add(c8702a.f24977c);
            arrayList.add(c8702a.f24976b);
            arrayList.add(c8702a.f24982h);
            nativeAd.registerViewForInteraction(c8702a.f24975a, c8702a.f24976b, c8702a.f24977c, arrayList);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        return new C8702a((NativeAdLayout) LayoutInflater.from(viewGroup.getContext()).inflate(C8638R.layout.unad_ad_fb_splash_item, viewGroup, false));
    }
}
