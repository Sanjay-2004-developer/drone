package com.mbridge.msdk.dycreator.baseview.extview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeFramLayout;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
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
public class MBExtFrameLayout extends MBridgeFramLayout implements InterBase {

    /* renamed from: a */
    private Map<String, String> f19616a;

    /* renamed from: b */
    private Map<String, Boolean> f19617b;

    /* renamed from: c */
    private String f19618c;

    public MBExtFrameLayout(Context context) {
        super(context);
        this.f19618c = "";
    }

    public MBExtFrameLayout(Context context, AttributeSet attributeSet) {
        super(context);
        this.f19618c = "";
        try {
            this.f19616a = C7444c.m24756a(context, attributeSet);
            C7442a.m24753a(this, attributeSet);
            setLayoutParams(generateLayoutParams(attributeSet));
            C7444c.m24758a(this.f19616a, this);
        } catch (Exception e2) {
            C7712aa.m26198d("MBExtFrameLayout", e2.getMessage());
        }
    }

    public MBExtFrameLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f19618c = "";
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        FrameLayout.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        HashMap m24657b = C7380b.m24649a().m24657b();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            EnumC7381c enumC7381c = (EnumC7381c) m24657b.get(attributeSet.getAttributeName(i2));
            if (enumC7381c != null) {
                switch (C74101.f19619a[enumC7381c.ordinal()]) {
                    case 1:
                        String attributeValue = attributeSet.getAttributeValue(i2);
                        if (attributeValue.startsWith(C7354f.f19060a) || attributeValue.startsWith(ApsMetricsDataMap.APSMETRICS_FIELD_METRICS)) {
                            generateDefaultLayoutParams.width = -1;
                            break;
                        } else if (attributeValue.startsWith("w")) {
                            generateDefaultLayoutParams.width = -2;
                            break;
                        } else {
                            generateDefaultLayoutParams.width = C7380b.m24649a().m24656b(attributeValue);
                            break;
                        }
                    case 2:
                        String attributeValue2 = attributeSet.getAttributeValue(i2);
                        if (attributeValue2.startsWith(C7354f.f19060a) || attributeValue2.startsWith(ApsMetricsDataMap.APSMETRICS_FIELD_METRICS)) {
                            generateDefaultLayoutParams.width = -1;
                            break;
                        } else if (attributeValue2.startsWith("w")) {
                            generateDefaultLayoutParams.width = -2;
                            break;
                        } else {
                            generateDefaultLayoutParams.height = C7380b.m24649a().m24656b(attributeValue2);
                            break;
                        }
                    case 3:
                        generateDefaultLayoutParams.gravity = C7380b.m24649a().m24658c(attributeSet.getAttributeValue(i2));
                        break;
                    case 4:
                        int m24656b = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                        generateDefaultLayoutParams.setMargins(m24656b, m24656b, m24656b, m24656b);
                        break;
                    case 5:
                        generateDefaultLayoutParams.leftMargin = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                        break;
                    case 6:
                        generateDefaultLayoutParams.rightMargin = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                        break;
                    case 7:
                        generateDefaultLayoutParams.topMargin = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                        break;
                    case 8:
                        generateDefaultLayoutParams.bottomMargin = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                        break;
                }
            }
        }
        return generateDefaultLayoutParams;
    }

    /* renamed from: com.mbridge.msdk.dycreator.baseview.extview.MBExtFrameLayout$1 */
    static /* synthetic */ class C74101 {

        /* renamed from: a */
        static final /* synthetic */ int[] f19619a;

        static {
            int[] iArr = new int[EnumC7381c.values().length];
            f19619a = iArr;
            try {
                iArr[EnumC7381c.layout_width.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19619a[EnumC7381c.layout_height.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19619a[EnumC7381c.layout_gravity.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19619a[EnumC7381c.layout_margin.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19619a[EnumC7381c.layout_marginLeft.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19619a[EnumC7381c.layout_marginRight.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f19619a[EnumC7381c.layout_marginTop.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f19619a[EnumC7381c.layout_marginBottom.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.cusview.MBridgeFramLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Map<String, Boolean> map = this.f19617b;
        if (map != null && map.containsKey("mbridgeAttached") && this.f19617b.get("mbridgeAttached").booleanValue()) {
            new C7703s.a("mbridgeAttached").m26177a().m26173a(this.f19618c);
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.cusview.MBridgeFramLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Map<String, Boolean> map = this.f19617b;
        if (map != null && map.containsKey("mbridgeDetached") && this.f19617b.get("mbridgeDetached").booleanValue()) {
            new C7703s.a("mbridgeDetached").m26177a().m26173a(this.f19618c);
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getBindDataDes() {
        Map<String, String> map = this.f19616a;
        return (map == null || !map.containsKey("mbridgeData")) ? "" : this.f19616a.get("mbridgeData");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getActionDes() {
        Map<String, String> map = this.f19616a;
        return (map == null || !map.containsKey("mbridgeAction")) ? "" : this.f19616a.get("mbridgeAction");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getStrategyDes() {
        Map<String, String> map = this.f19616a;
        return (map == null || !map.containsKey("mbridgeStrategy")) ? "" : this.f19616a.get("mbridgeStrategy");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getEffectDes() {
        Map<String, String> map = this.f19616a;
        return (map == null || !map.containsKey("mbridgeEffect")) ? "" : this.f19616a.get("mbridgeEffect");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getReportDes() {
        Map<String, String> map = this.f19616a;
        return (map == null || !map.containsKey("mbridgeReport")) ? "" : this.f19616a.get("mbridgeReport");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public void setDynamicReport(String str, CampaignEx campaignEx) {
        this.f19617b = C7444c.m24757a(str);
        if (campaignEx != null) {
            this.f19618c = campaignEx.getCampaignUnitId();
        }
    }
}
