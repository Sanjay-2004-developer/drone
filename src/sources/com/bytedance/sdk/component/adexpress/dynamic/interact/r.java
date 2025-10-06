package com.bytedance.sdk.component.adexpress.dynamic.interact;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.layout.TTHandWriggleGuide;
import com.bytedance.sdk.component.adexpress.widget.WriggleGuideAnimationView;
import com.bytedance.sdk.component.adexpress.widget.WriggleGuideView;
import com.bytedance.sdk.component.utils.s;

/* compiled from: WriggleGuideInteract.java */
/* loaded from: classes2.dex */
public class r implements g<WriggleGuideAnimationView> {

    /* renamed from: a, reason: collision with root package name */
    private WriggleGuideAnimationView f2948a;

    /* renamed from: b, reason: collision with root package name */
    private Context f2949b;

    /* renamed from: c, reason: collision with root package name */
    private DynamicBaseWidget f2950c;

    /* renamed from: d, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.dynamic.b.g f2951d;

    /* renamed from: e, reason: collision with root package name */
    private String f2952e;

    /* renamed from: f, reason: collision with root package name */
    private int f2953f;

    public r(Context context, DynamicBaseWidget dynamicBaseWidget, com.bytedance.sdk.component.adexpress.dynamic.b.g gVar, String str, int i2) {
        this.f2949b = context;
        this.f2950c = dynamicBaseWidget;
        this.f2951d = gVar;
        this.f2952e = str;
        this.f2953f = i2;
        e();
    }

    private void e() {
        int N = this.f2951d.N();
        if ("18".equals(this.f2952e)) {
            WriggleGuideAnimationView wriggleGuideAnimationView = new WriggleGuideAnimationView(this.f2949b, new TTHandWriggleGuide(this.f2949b), this.f2953f);
            this.f2948a = wriggleGuideAnimationView;
            if (wriggleGuideAnimationView.getWriggleLayout() != null) {
                this.f2948a.getWriggleLayout().setOnClickListener((View.OnClickListener) this.f2950c.getDynamicClickListener());
            }
            if (this.f2948a.getTopTextView() != null) {
                this.f2948a.getTopTextView().setText(s.b(this.f2949b, "tt_splash_wriggle_top_text_style_17"));
            }
        } else {
            this.f2948a = new WriggleGuideAnimationView(this.f2949b, new TTHandWriggleGuide(this.f2949b), this.f2953f);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        this.f2948a.setTranslationY(-((int) com.bytedance.sdk.component.adexpress.c.e.a(this.f2949b, N)));
        this.f2948a.setLayoutParams(layoutParams);
        this.f2948a.setShakeText(this.f2951d.R());
        this.f2948a.setClipChildren(false);
        final WriggleGuideView wriggleProgressIv = this.f2948a.getWriggleProgressIv();
        this.f2948a.setOnShakeViewListener(new WriggleGuideAnimationView.a() { // from class: com.bytedance.sdk.component.adexpress.dynamic.interact.r.1
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.g
    public void a() {
        this.f2948a.a();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.g
    public void b() {
        this.f2948a.clearAnimation();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.interact.g
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public WriggleGuideAnimationView c() {
        return this.f2948a;
    }
}
