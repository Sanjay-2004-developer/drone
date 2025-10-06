package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;

/* loaded from: classes2.dex */
public class DSPAdChoice extends PAGImageView {
    public DSPAdChoice(Context context) {
        super(context);
        m17416a();
    }

    /* renamed from: a */
    private void m17416a() {
        setVisibility(8);
        setId(C3174i.f13172bh);
    }

    /* renamed from: a */
    public void m17417a(int i2, AbstractC2944q abstractC2944q) {
        if (abstractC2944q.mo16320at() || (abstractC2944q.mo16322av() && abstractC2944q.mo16379h())) {
            C3165ad.m18358a((View) this, 0);
            C3105c.m17819a().m17821a((int) C3165ad.m18348a(getContext(), i2, true), this, abstractC2944q);
        }
    }
}
