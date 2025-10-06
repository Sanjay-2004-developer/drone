package com.mbridge.msdk.dycreator.baseview;

import android.animation.Animator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.TextView;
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
public class MBTextView extends TextView implements InterBase, InterEffect {

    /* renamed from: a */
    private boolean f19507a;
    public AttributeSet attrs;

    /* renamed from: b */
    private Animator f19508b;

    /* renamed from: c */
    private Map<String, String> f19509c;

    /* renamed from: d */
    private Map<String, Boolean> f19510d;

    /* renamed from: e */
    private String f19511e;

    public MBTextView(Context context) {
        super(context);
        this.f19507a = false;
        this.f19511e = "";
    }

    public MBTextView(Context context, AttributeSet attributeSet) {
        super(context);
        this.f19507a = false;
        this.f19511e = "";
        this.attrs = attributeSet;
        try {
            this.f19509c = C7444c.m24756a(context, attributeSet);
            C7442a.m24753a(this, attributeSet);
            setLayoutParams(generateLayoutParams(attributeSet));
            C7444c.m24758a(this.f19509c, this);
        } catch (Exception e2) {
            C7712aa.m26198d("TextView", e2.getMessage());
        }
    }

    public MBTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f19507a = false;
        this.f19511e = "";
    }

    @Override // android.view.View
    public boolean isFocused() {
        if (this.f19507a) {
            return true;
        }
        return super.isFocused();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Animator animator = this.f19508b;
        if (animator != null) {
            try {
                animator.start();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        Map<String, Boolean> map = this.f19510d;
        if (map != null && map.containsKey("mbridgeAttached") && this.f19510d.get("mbridgeAttached").booleanValue()) {
            new C7703s.a("mbridgeAttached").m26177a().m26173a(this.f19511e);
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Animator animator = this.f19508b;
        if (animator != null) {
            try {
                animator.cancel();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        Map<String, Boolean> map = this.f19510d;
        if (map != null && map.containsKey("mbridgeDetached") && this.f19510d.get("mbridgeDetached").booleanValue()) {
            new C7703s.a("mbridgeDetached").m26177a().m26173a(this.f19511e);
        }
    }

    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        HashMap m24657b = C7380b.m24649a().m24657b();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            EnumC7381c enumC7381c = (EnumC7381c) m24657b.get(attributeSet.getAttributeName(i2));
            if (enumC7381c != null) {
                int i3 = C73991.f19512a[enumC7381c.ordinal()];
                if (i3 == 1) {
                    String attributeValue = attributeSet.getAttributeValue(i2);
                    if (attributeValue.startsWith(C7354f.f19060a) || attributeValue.startsWith(ApsMetricsDataMap.APSMETRICS_FIELD_METRICS)) {
                        layoutParams.width = -1;
                    } else if (attributeValue.startsWith("wrap")) {
                        layoutParams.width = -2;
                    } else {
                        layoutParams.width = C7380b.m24649a().m24656b(attributeValue);
                    }
                } else if (i3 == 2) {
                    String attributeValue2 = attributeSet.getAttributeValue(i2);
                    if (attributeValue2.startsWith(C7354f.f19060a) || attributeValue2.startsWith(ApsMetricsDataMap.APSMETRICS_FIELD_METRICS)) {
                        layoutParams.height = -1;
                    } else if (attributeValue2.startsWith("wrap")) {
                        layoutParams.height = -2;
                    } else {
                        layoutParams.height = C7380b.m24649a().m24656b(attributeValue2);
                    }
                }
            }
        }
        return layoutParams;
    }

    /* renamed from: com.mbridge.msdk.dycreator.baseview.MBTextView$1 */
    static /* synthetic */ class C73991 {

        /* renamed from: a */
        static final /* synthetic */ int[] f19512a;

        static {
            int[] iArr = new int[EnumC7381c.values().length];
            f19512a = iArr;
            try {
                iArr[EnumC7381c.layout_width.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19512a[EnumC7381c.layout_height.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getBindDataDes() {
        Map<String, String> map = this.f19509c;
        return (map == null || !map.containsKey("mbridgeData")) ? "" : this.f19509c.get("mbridgeData");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getActionDes() {
        Map<String, String> map = this.f19509c;
        return (map == null || !map.containsKey("mbridgeAction")) ? "" : this.f19509c.get("mbridgeAction");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getStrategyDes() {
        Map<String, String> map = this.f19509c;
        return (map == null || !map.containsKey("mbridgeStrategy")) ? "" : this.f19509c.get("mbridgeStrategy");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getEffectDes() {
        Map<String, String> map = this.f19509c;
        return (map == null || !map.containsKey("mbridgeEffect")) ? "" : this.f19509c.get("mbridgeEffect");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getReportDes() {
        Map<String, String> map = this.f19509c;
        return (map == null || !map.containsKey("mbridgeReport")) ? "" : this.f19509c.get("mbridgeReport");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public void setDynamicReport(String str, CampaignEx campaignEx) {
        this.f19510d = C7444c.m24757a(str);
        if (campaignEx != null) {
            this.f19511e = campaignEx.getCampaignUnitId();
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterEffect
    public void setAnimator(Animator animator) {
        this.f19508b = animator;
    }
}
