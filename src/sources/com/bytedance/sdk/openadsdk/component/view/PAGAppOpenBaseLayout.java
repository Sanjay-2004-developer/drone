package com.bytedance.sdk.openadsdk.component.view;

import android.content.Context;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.customview.PAGFrameLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.customview.PAGLinearLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGRelativeLayout;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;
import com.bytedance.sdk.openadsdk.core.widget.DSPAdChoice;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.TTRoundRectImageView;

/* loaded from: classes2.dex */
public class PAGAppOpenBaseLayout extends PAGRelativeLayout {

    /* renamed from: a */
    PAGImageView f10711a;

    /* renamed from: b */
    PAGFrameLayout f10712b;

    /* renamed from: c */
    PAGImageView f10713c;

    /* renamed from: d */
    PAGLogoView f10714d;

    /* renamed from: e */
    ButtonFlash f10715e;

    /* renamed from: f */
    PAGLinearLayout f10716f;

    /* renamed from: g */
    TTRoundRectImageView f10717g;

    /* renamed from: h */
    PAGTextView f10718h;

    /* renamed from: i */
    final PAGAppOpenTopBarView f10719i;

    /* renamed from: j */
    TTRoundRectImageView f10720j;

    /* renamed from: k */
    PAGTextView f10721k;

    /* renamed from: l */
    PAGTextView f10722l;

    /* renamed from: m */
    DSPAdChoice f10723m;

    public PAGAppOpenBaseLayout(Context context) {
        super(context);
        this.f10719i = new PAGAppOpenTopBarView(context);
    }

    public TTRoundRectImageView getIconOnlyView() {
        return this.f10720j;
    }

    public PAGTextView getTitle() {
        return this.f10721k;
    }

    public PAGTextView getContent() {
        return this.f10722l;
    }

    public PAGImageView getBackImage() {
        return this.f10711a;
    }

    public PAGFrameLayout getVideoContainer() {
        return this.f10712b;
    }

    public PAGImageView getImageView() {
        return this.f10713c;
    }

    public PAGLogoView getAdLogo() {
        return this.f10714d;
    }

    public ButtonFlash getClickButton() {
        return this.f10715e;
    }

    public PAGLinearLayout getUserInfo() {
        return this.f10716f;
    }

    public TTRoundRectImageView getAppIcon() {
        return this.f10717g;
    }

    public PAGTextView getAppName() {
        return this.f10718h;
    }

    public DSPAdChoice getDspAdChoice() {
        return this.f10723m;
    }

    public TextView getTopDisLike() {
        PAGAppOpenTopBarView pAGAppOpenTopBarView = this.f10719i;
        if (pAGAppOpenTopBarView != null) {
            return pAGAppOpenTopBarView.getTopDislike();
        }
        return null;
    }

    public TextView getTopSkip() {
        PAGAppOpenTopBarView pAGAppOpenTopBarView = this.f10719i;
        if (pAGAppOpenTopBarView != null) {
            return pAGAppOpenTopBarView.getTopSkip();
        }
        return null;
    }
}
