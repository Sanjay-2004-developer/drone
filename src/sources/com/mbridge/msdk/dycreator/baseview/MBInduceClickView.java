package com.mbridge.msdk.dycreator.baseview;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.baseview.inter.InterEffect;
import com.mbridge.msdk.dycreator.p318a.C7380b;
import com.mbridge.msdk.dycreator.p318a.EnumC7381c;
import com.mbridge.msdk.dycreator.p323e.C7442a;
import com.mbridge.msdk.dycreator.p323e.C7444c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C7703s;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.p312c.C7354f;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class MBInduceClickView extends FrameLayout implements InterBase, InterEffect {

    /* renamed from: a */
    private Map<String, String> f19438a;

    /* renamed from: b */
    private Map<String, Boolean> f19439b;

    /* renamed from: c */
    private String f19440c;

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterEffect
    public void setAnimator(Animator animator) {
    }

    public MBInduceClickView(Context context) {
        super(context);
        this.f19440c = "";
    }

    public MBInduceClickView(Context context, AttributeSet attributeSet) {
        super(context);
        this.f19440c = "";
        if (context != null && attributeSet != null) {
            try {
                this.f19438a = C7444c.m24756a(context, attributeSet);
            } catch (Exception e2) {
                C7712aa.m26198d("MBInduceClickView", e2.getMessage());
                return;
            }
        }
        C7442a.m24753a(this, attributeSet);
        setLayoutParams(generateLayoutParams(attributeSet));
        C7444c.m24758a(this.f19438a, this);
    }

    public MBInduceClickView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f19440c = "";
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(0, 0);
        HashMap m24657b = C7380b.m24649a().m24657b();
        layoutParams.width = -2;
        layoutParams.height = -2;
        int attributeCount = attributeSet.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            EnumC7381c enumC7381c = (EnumC7381c) m24657b.get(attributeSet.getAttributeName(i2));
            if (enumC7381c != null) {
                int i3 = C73891.f19441a[enumC7381c.ordinal()];
                if (i3 == 1) {
                    String attributeValue = attributeSet.getAttributeValue(i2);
                    if (attributeValue.startsWith(C7354f.f19060a) || attributeValue.startsWith(ApsMetricsDataMap.APSMETRICS_FIELD_METRICS)) {
                        layoutParams.width = -1;
                    } else if (attributeValue.startsWith("w")) {
                        layoutParams.width = -2;
                    } else {
                        layoutParams.width = C7380b.m24649a().m24656b(attributeValue);
                    }
                } else if (i3 == 2) {
                    String attributeValue2 = attributeSet.getAttributeValue(i2);
                    if (attributeValue2.startsWith(C7354f.f19060a) || attributeValue2.startsWith(ApsMetricsDataMap.APSMETRICS_FIELD_METRICS)) {
                        layoutParams.width = -1;
                    } else if (attributeValue2.startsWith("w")) {
                        layoutParams.width = -2;
                    } else {
                        layoutParams.height = C7380b.m24649a().m24656b(attributeValue2);
                    }
                } else if (i3 == 3) {
                    layoutParams.gravity = C7380b.m24649a().m24658c(attributeSet.getAttributeValue(i2));
                } else if (i3 == 4) {
                    layoutParams.leftMargin = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                } else if (i3 == 5) {
                    int m24656b = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                    layoutParams.setMargins(m24656b, m24656b, m24656b, m24656b);
                }
            }
        }
        return layoutParams;
    }

    /* renamed from: com.mbridge.msdk.dycreator.baseview.MBInduceClickView$1 */
    static /* synthetic */ class C73891 {

        /* renamed from: a */
        static final /* synthetic */ int[] f19441a;

        static {
            int[] iArr = new int[EnumC7381c.values().length];
            f19441a = iArr;
            try {
                iArr[EnumC7381c.layout_width.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19441a[EnumC7381c.layout_height.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19441a[EnumC7381c.layout_gravity.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19441a[EnumC7381c.layout_marginLeft.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19441a[EnumC7381c.layout_margin.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Map<String, Boolean> map = this.f19439b;
        if (map != null && map.containsKey("mbridgeAttached") && this.f19439b.get("mbridgeAttached").booleanValue()) {
            new C7703s.a("mbridgeAttached").m26177a().m26173a(this.f19440c);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Map<String, Boolean> map = this.f19439b;
        if (map != null && map.containsKey("mbridgeDetached") && this.f19439b.get("mbridgeDetached").booleanValue()) {
            new C7703s.a("mbridgeDetached").m26177a().m26173a(this.f19440c);
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getBindDataDes() {
        Map<String, String> map = this.f19438a;
        return (map == null || !map.containsKey("mbridgeData")) ? "" : this.f19438a.get("mbridgeData");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getActionDes() {
        Map<String, String> map = this.f19438a;
        return (map == null || !map.containsKey("mbridgeAction")) ? "" : this.f19438a.get("mbridgeAction");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getStrategyDes() {
        Map<String, String> map = this.f19438a;
        return (map == null || !map.containsKey("mbridgeStrategy")) ? "" : this.f19438a.get("mbridgeStrategy");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getEffectDes() {
        Map<String, String> map = this.f19438a;
        return (map == null || !map.containsKey("mbridgeEffect")) ? "" : this.f19438a.get("mbridgeEffect");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getReportDes() {
        Map<String, String> map = this.f19438a;
        return (map == null || !map.containsKey("mbridgeReport")) ? "" : this.f19438a.get("mbridgeReport");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public void setDynamicReport(String str, CampaignEx campaignEx) {
        this.f19439b = C7444c.m24757a(str);
        if (campaignEx != null) {
            this.f19440c = campaignEx.getCampaignUnitId();
        }
    }
}
