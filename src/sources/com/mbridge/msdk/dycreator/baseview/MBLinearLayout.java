package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.p318a.C7380b;
import com.mbridge.msdk.dycreator.p318a.EnumC7381c;
import com.mbridge.msdk.dycreator.p323e.C7442a;
import com.mbridge.msdk.dycreator.p323e.C7444c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C7703s;
import com.mbridge.msdk.p312c.C7354f;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class MBLinearLayout extends LinearLayout implements InterBase {

    /* renamed from: a */
    private float f19442a;

    /* renamed from: b */
    private float f19443b;

    /* renamed from: c */
    private Map<String, String> f19444c;

    /* renamed from: d */
    private Map<String, Boolean> f19445d;

    /* renamed from: e */
    private String f19446e;

    public MBLinearLayout(Context context) {
        super(context);
        this.f19446e = "";
    }

    public MBLinearLayout(Context context, AttributeSet attributeSet) {
        super(context);
        this.f19446e = "";
        this.f19444c = C7444c.m24756a(context, attributeSet);
        C7442a.m24753a(this, attributeSet);
        setLayoutParams(generateLayoutParams(attributeSet));
        C7444c.m24758a(this.f19444c, this);
    }

    public MBLinearLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f19446e = "";
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LinearLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        LinearLayout.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        HashMap m24657b = C7380b.m24649a().m24657b();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            EnumC7381c enumC7381c = (EnumC7381c) m24657b.get(attributeSet.getAttributeName(i2));
            if (enumC7381c != null) {
                switch (C73901.f19447a[enumC7381c.ordinal()]) {
                    case 1:
                        String attributeValue = attributeSet.getAttributeValue(i2);
                        if (attributeValue.startsWith(C7354f.f19060a) || attributeValue.startsWith(ApsMetricsDataMap.APSMETRICS_FIELD_METRICS)) {
                            generateDefaultLayoutParams.width = -1;
                            break;
                        } else if (attributeValue.startsWith("wrap")) {
                            generateDefaultLayoutParams.width = -2;
                            break;
                        } else {
                            generateDefaultLayoutParams.width = C7380b.m24649a().m24656b(attributeValue);
                            break;
                        }
                    case 2:
                        String attributeValue2 = attributeSet.getAttributeValue(i2);
                        if (attributeValue2.startsWith(C7354f.f19060a) || attributeValue2.startsWith(ApsMetricsDataMap.APSMETRICS_FIELD_METRICS)) {
                            generateDefaultLayoutParams.height = -1;
                            break;
                        } else if (attributeValue2.startsWith("wrap")) {
                            generateDefaultLayoutParams.height = -2;
                            break;
                        } else {
                            generateDefaultLayoutParams.height = C7380b.m24649a().m24656b(attributeValue2);
                            break;
                        }
                        break;
                    case 3:
                        generateDefaultLayoutParams.gravity = 1;
                        break;
                    case 4:
                        generateDefaultLayoutParams.gravity = 16;
                        break;
                    case 5:
                        generateDefaultLayoutParams.weight = attributeSet.getAttributeFloatValue(i2, 0.0f);
                        break;
                    case 6:
                        setGravity(C7380b.m24649a().m24658c(attributeSet.getAttributeValue(i2)));
                        break;
                    case 7:
                        int m24656b = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                        generateDefaultLayoutParams.bottomMargin = m24656b;
                        generateDefaultLayoutParams.leftMargin = m24656b;
                        generateDefaultLayoutParams.rightMargin = m24656b;
                        generateDefaultLayoutParams.topMargin = m24656b;
                        break;
                    case 8:
                        generateDefaultLayoutParams.leftMargin = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                        break;
                    case 9:
                        generateDefaultLayoutParams.rightMargin = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                        break;
                    case 10:
                        generateDefaultLayoutParams.topMargin = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                        break;
                    case 11:
                        generateDefaultLayoutParams.bottomMargin = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                        break;
                    case 12:
                        generateDefaultLayoutParams.gravity = C7380b.m24649a().m24658c(attributeSet.getAttributeValue(i2));
                        break;
                }
            }
        }
        return generateDefaultLayoutParams;
    }

    /* renamed from: com.mbridge.msdk.dycreator.baseview.MBLinearLayout$1 */
    static /* synthetic */ class C73901 {

        /* renamed from: a */
        static final /* synthetic */ int[] f19447a;

        static {
            int[] iArr = new int[EnumC7381c.values().length];
            f19447a = iArr;
            try {
                iArr[EnumC7381c.layout_width.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19447a[EnumC7381c.layout_height.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19447a[EnumC7381c.layout_centerHorizontal.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19447a[EnumC7381c.layout_centerVertical.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19447a[EnumC7381c.layout_weight.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19447a[EnumC7381c.gravity.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f19447a[EnumC7381c.layout_margin.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f19447a[EnumC7381c.layout_marginLeft.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f19447a[EnumC7381c.layout_marginRight.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f19447a[EnumC7381c.layout_marginTop.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f19447a[EnumC7381c.layout_marginBottom.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f19447a[EnumC7381c.layout_gravity.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.f19442a = motionEvent.getRawX();
        this.f19443b = motionEvent.getRawY();
        return super.onInterceptTouchEvent(motionEvent);
    }

    public float getxInScreen() {
        return this.f19442a;
    }

    public float getyInScreen() {
        return this.f19443b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Map<String, Boolean> map = this.f19445d;
        if (map != null && map.containsKey("mbridgeAttached") && this.f19445d.get("mbridgeAttached").booleanValue()) {
            new C7703s.a("mbridgeAttached").m26177a().m26173a(this.f19446e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Map<String, Boolean> map = this.f19445d;
        if (map != null && map.containsKey("mbridgeDetached") && this.f19445d.get("mbridgeDetached").booleanValue()) {
            new C7703s.a("mbridgeDetached").m26177a().m26173a(this.f19446e);
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getBindDataDes() {
        Map<String, String> map = this.f19444c;
        return (map == null || !map.containsKey("mbridgeData")) ? "" : this.f19444c.get("mbridgeData");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getActionDes() {
        Map<String, String> map = this.f19444c;
        return (map == null || !map.containsKey("mbridgeAction")) ? "" : this.f19444c.get("mbridgeAction");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getStrategyDes() {
        Map<String, String> map = this.f19444c;
        return (map == null || !map.containsKey("mbridgeStrategy")) ? "" : this.f19444c.get("mbridgeStrategy");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getEffectDes() {
        Map<String, String> map = this.f19444c;
        return (map == null || !map.containsKey("mbridgeEffect")) ? "" : this.f19444c.get("mbridgeEffect");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getReportDes() {
        Map<String, String> map = this.f19444c;
        return (map == null || !map.containsKey("mbridgeReport")) ? "" : this.f19444c.get("mbridgeReport");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public void setDynamicReport(String str, CampaignEx campaignEx) {
        this.f19445d = C7444c.m24757a(str);
        if (campaignEx != null) {
            this.f19446e = campaignEx.getCampaignUnitId();
        }
    }
}
