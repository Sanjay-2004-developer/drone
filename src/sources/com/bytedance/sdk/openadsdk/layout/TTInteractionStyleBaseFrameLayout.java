package com.bytedance.sdk.openadsdk.layout;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;

/* loaded from: classes2.dex */
public abstract class TTInteractionStyleBaseFrameLayout extends PAGFrameLayout {

    /* renamed from: a */
    protected PAGFrameLayout f12897a;

    /* renamed from: b */
    protected PAGImageView f12898b;

    /* renamed from: c */
    protected TTRoundRectImageView f12899c;

    /* renamed from: d */
    protected PAGTextView f12900d;

    /* renamed from: e */
    protected PAGTextView f12901e;

    /* renamed from: f */
    protected PAGTextView f12902f;

    /* renamed from: a */
    protected abstract void mo18014a(Context context);

    public TTInteractionStyleBaseFrameLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        mo18014a(context);
    }

    public FrameLayout getTtAdContainer() {
        return this.f12897a;
    }

    public ImageView getTtFullImg() {
        return this.f12898b;
    }

    public TTRoundRectImageView getTtFullAdIcon() {
        return this.f12899c;
    }

    public TextView getTtFullAdAppName() {
        return this.f12900d;
    }

    public TextView getTtFullAdDesc() {
        return this.f12901e;
    }

    public TextView getTtFullAdDownload() {
        return this.f12902f;
    }

    /* renamed from: e */
    protected PAGFrameLayout m18018e(Context context) {
        return new PAGFrameLayout(context);
    }

    /* renamed from: f */
    protected PAGImageView m18019f(Context context) {
        PAGImageView pAGImageView = new PAGImageView(context);
        pAGImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        return pAGImageView;
    }

    /* renamed from: g */
    protected TTRoundRectImageView m18020g(Context context) {
        TTRoundRectImageView tTRoundRectImageView = new TTRoundRectImageView(context);
        tTRoundRectImageView.setScaleType(ImageView.ScaleType.FIT_XY);
        tTRoundRectImageView.setBackgroundColor(0);
        return tTRoundRectImageView;
    }

    /* renamed from: b */
    protected PAGTextView mo18015b(Context context) {
        PAGTextView pAGTextView = new PAGTextView(context);
        pAGTextView.setEllipsize(TextUtils.TruncateAt.END);
        pAGTextView.setMaxLines(1);
        pAGTextView.setTextColor(Color.parseColor("#FF999999"));
        pAGTextView.setTextSize(2, 16.0f);
        return pAGTextView;
    }

    /* renamed from: c */
    protected PAGTextView mo18016c(Context context) {
        PAGTextView pAGTextView = new PAGTextView(context);
        pAGTextView.setEllipsize(TextUtils.TruncateAt.END);
        pAGTextView.setMaxLines(1);
        pAGTextView.setSingleLine();
        pAGTextView.setTextColor(Color.parseColor("#FF999999"));
        pAGTextView.setTextSize(2, 12.0f);
        return pAGTextView;
    }

    /* renamed from: d */
    protected PAGTextView mo18017d(Context context) {
        PAGTextView pAGTextView = new PAGTextView(context);
        pAGTextView.setBackgroundResource(C2535s.m13529d(context, "tt_backup_btn_1"));
        pAGTextView.setGravity(17);
        pAGTextView.setText(C2535s.m13526b(context, "tt_video_download_apk"));
        pAGTextView.setTextColor(-1);
        pAGTextView.setTextSize(2, 14.0f);
        return pAGTextView;
    }

    /* renamed from: h */
    protected PAGLogoView m18021h(Context context) {
        PAGLogoView pAGLogoView = new PAGLogoView(context);
        pAGLogoView.setId(520093739);
        return pAGLogoView;
    }
}
