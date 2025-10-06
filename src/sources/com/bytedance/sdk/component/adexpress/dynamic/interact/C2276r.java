package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2205g;
import com.bytedance.sdk.component.adexpress.layout.TTHandWriggleGuide;
import com.bytedance.sdk.component.adexpress.p165c.C2170e;
import com.bytedance.sdk.component.adexpress.widget.WriggleGuideAnimationView;
import com.bytedance.sdk.component.adexpress.widget.WriggleGuideView;
import com.bytedance.sdk.component.utils.C2535s;

/* compiled from: WriggleGuideInteract.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.interact.r */
/* loaded from: classes2.dex */
public class C2276r implements InterfaceC2265g<WriggleGuideAnimationView> {

    /* renamed from: a */
    private WriggleGuideAnimationView f7590a;

    /* renamed from: b */
    private Context f7591b;

    /* renamed from: c */
    private DynamicBaseWidget f7592c;

    /* renamed from: d */
    private C2205g f7593d;

    /* renamed from: e */
    private String f7594e;

    /* renamed from: f */
    private int f7595f;

    public C2276r(Context context, DynamicBaseWidget dynamicBaseWidget, C2205g c2205g, String str, int i2) {
        this.f7591b = context;
        this.f7592c = dynamicBaseWidget;
        this.f7593d = c2205g;
        this.f7594e = str;
        this.f7595f = i2;
        m12135e();
    }

    /* renamed from: e */
    private void m12135e() {
        int m11896N = this.f7593d.m11896N();
        if ("18".equals(this.f7594e)) {
            WriggleGuideAnimationView wriggleGuideAnimationView = new WriggleGuideAnimationView(this.f7591b, new TTHandWriggleGuide(this.f7591b), this.f7595f);
            this.f7590a = wriggleGuideAnimationView;
            if (wriggleGuideAnimationView.getWriggleLayout() != null) {
                this.f7590a.getWriggleLayout().setOnClickListener((View.OnClickListener) this.f7592c.getDynamicClickListener());
            }
            if (this.f7590a.getTopTextView() != null) {
                this.f7590a.getTopTextView().setText(C2535s.m13526b(this.f7591b, "tt_splash_wriggle_top_text_style_17"));
            }
        } else {
            this.f7590a = new WriggleGuideAnimationView(this.f7591b, new TTHandWriggleGuide(this.f7591b), this.f7595f);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        this.f7590a.setTranslationY(-((int) C2170e.m11558a(this.f7591b, m11896N)));
        this.f7590a.setLayoutParams(layoutParams);
        this.f7590a.setShakeText(this.f7593d.m11900R());
        this.f7590a.setClipChildren(false);
        final WriggleGuideView wriggleProgressIv = this.f7590a.getWriggleProgressIv();
        this.f7590a.setOnShakeViewListener(new WriggleGuideAnimationView.InterfaceC2309a() { // from class: com.bytedance.sdk.component.adexpress.dynamic.interact.r.1
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: a */
    public void mo12112a() {
        this.f7590a.m12270a();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: b */
    public void mo12113b() {
        this.f7590a.clearAnimation();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.InterfaceC2265g
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public WriggleGuideAnimationView mo12114c() {
        return this.f7590a;
    }
}
