package com.mbridge.msdk.dycreator.baseview.extview;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.dycreator.baseview.GradientOrientationUtils;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeSegmentsProgressBar;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.p318a.C7380b;
import com.mbridge.msdk.dycreator.p318a.EnumC7381c;
import com.mbridge.msdk.dycreator.p323e.C7444c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C7703s;
import com.mbridge.msdk.p312c.C7354f;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class MBExtMBridgeSegmentsProgressBar extends MBridgeSegmentsProgressBar implements InterBase {

    /* renamed from: a */
    private Map<String, String> f19634a;

    /* renamed from: b */
    private Map<String, Boolean> f19635b;

    /* renamed from: c */
    private String f19636c;

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public void setDynamicReport(String str, CampaignEx campaignEx) {
    }

    public MBExtMBridgeSegmentsProgressBar(Context context) {
        super(context);
        this.f19636c = "";
    }

    public MBExtMBridgeSegmentsProgressBar(Context context, AttributeSet attributeSet) {
        super(context);
        this.f19636c = "";
        try {
            this.f19634a = C7444c.m24756a(context, attributeSet);
            setAttributeSet(attributeSet);
            setLayoutParams(generateLayoutParams(attributeSet));
            C7444c.m24758a(this.f19634a, this);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public MBExtMBridgeSegmentsProgressBar(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f19636c = "";
    }

    public void setAttributeSet(AttributeSet attributeSet) {
        String[] strArr;
        HashMap<String, EnumC7381c> m24659c = C7380b.m24649a().m24659c();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            EnumC7381c enumC7381c = m24659c.get(attributeSet.getAttributeName(i2));
            if (enumC7381c != null) {
                int i3 = C74141.f19637a[enumC7381c.ordinal()];
                if (i3 == 1) {
                    String attributeValue = attributeSet.getAttributeValue(i2);
                    if (attributeValue.startsWith("@+id/")) {
                        setId(attributeValue.substring(5).hashCode());
                    }
                } else if (i3 == 2) {
                    String attributeValue2 = attributeSet.getAttributeValue(i2);
                    if (attributeValue2.startsWith("#")) {
                        try {
                            strArr = attributeValue2.split("-");
                        } catch (Exception unused) {
                            strArr = null;
                        }
                        if (strArr != null && strArr.length <= 2) {
                            setBackgroundColor(C7380b.m24649a().m24651a(attributeSet.getAttributeValue(i2)));
                        } else {
                            if (strArr != null && strArr.length == 3) {
                                try {
                                    GradientDrawable gradientDrawable = new GradientDrawable(GradientOrientationUtils.getOrientation(strArr[2]), new int[]{Color.parseColor(strArr[0]), Color.parseColor(strArr[1])});
                                    gradientDrawable.setGradientType(0);
                                    setBackground(gradientDrawable);
                                } catch (Exception unused2) {
                                }
                            }
                            setBackgroundColor(C7380b.m24649a().m24651a(attributeSet.getAttributeValue(i2)));
                        }
                    } else {
                        if (attributeValue2.startsWith("@drawable/")) {
                            attributeValue2 = attributeValue2.substring(10);
                        }
                        setBackgroundDrawable(new BitmapDrawable(BitmapFactory.decodeFile(getContext().getFilesDir().toString() + "/" + attributeValue2 + ".png")));
                    }
                } else if (i3 != 3) {
                    if (i3 == 4) {
                        String attributeValue3 = attributeSet.getAttributeValue(i2);
                        if (!TextUtils.isEmpty(attributeValue3)) {
                            if (attributeValue3.equals("invisible")) {
                                setVisibility(4);
                            } else if (attributeValue3.equalsIgnoreCase("gone")) {
                                setVisibility(8);
                            }
                        }
                    } else if (i3 == 5) {
                        int m24656b = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                        setPadding(m24656b, m24656b, m24656b, m24656b);
                    }
                } else if ("horizontal".equalsIgnoreCase(attributeSet.getAttributeValue(i2))) {
                    setOrientation(0);
                } else {
                    setOrientation(1);
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LinearLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        LinearLayout.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        HashMap m24657b = C7380b.m24649a().m24657b();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            EnumC7381c enumC7381c = (EnumC7381c) m24657b.get(attributeSet.getAttributeName(i2));
            if (enumC7381c != null) {
                switch (enumC7381c) {
                    case layout_width:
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
                    case layout_height:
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
                    case layout_centerHorizontal:
                        generateDefaultLayoutParams.gravity = 1;
                        break;
                    case layout_centerVertical:
                        generateDefaultLayoutParams.gravity = 16;
                        break;
                    case layout_weight:
                        generateDefaultLayoutParams.weight = attributeSet.getAttributeFloatValue(i2, 0.0f);
                        break;
                    case gravity:
                        setGravity(C7380b.m24649a().m24658c(attributeSet.getAttributeValue(i2)));
                        break;
                    case layout_margin:
                        int m24656b = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                        generateDefaultLayoutParams.bottomMargin = m24656b;
                        generateDefaultLayoutParams.leftMargin = m24656b;
                        generateDefaultLayoutParams.rightMargin = m24656b;
                        generateDefaultLayoutParams.topMargin = m24656b;
                        break;
                    case layout_marginLeft:
                        generateDefaultLayoutParams.leftMargin = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                        break;
                    case layout_marginRight:
                        generateDefaultLayoutParams.rightMargin = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                        break;
                    case layout_marginTop:
                        generateDefaultLayoutParams.topMargin = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                        break;
                    case layout_marginBottom:
                        generateDefaultLayoutParams.bottomMargin = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                        break;
                    case layout_gravity:
                        generateDefaultLayoutParams.gravity = C7380b.m24649a().m24658c(attributeSet.getAttributeValue(i2));
                        break;
                }
            }
        }
        return generateDefaultLayoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Map<String, Boolean> map = this.f19635b;
        if (map != null && map.containsKey("mbridgeAttached") && this.f19635b.get("mbridgeAttached").booleanValue()) {
            new C7703s.a("mbridgeAttached").m26177a().m26173a(this.f19636c);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Map<String, Boolean> map = this.f19635b;
        if (map != null && map.containsKey("mbridgeDetached") && this.f19635b.get("mbridgeDetached").booleanValue()) {
            new C7703s.a("mbridgeDetached").m26177a().m26173a(this.f19636c);
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getBindDataDes() {
        Map<String, String> map = this.f19634a;
        return (map == null || !map.containsKey("mbridgeData")) ? "" : this.f19634a.get("mbridgeData");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getActionDes() {
        Map<String, String> map = this.f19634a;
        return (map == null || !map.containsKey("mbridgeAction")) ? "" : this.f19634a.get("mbridgeAction");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getStrategyDes() {
        Map<String, String> map = this.f19634a;
        return (map == null || !map.containsKey("mbridgeStrategy")) ? "" : this.f19634a.get("mbridgeStrategy");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getEffectDes() {
        Map<String, String> map = this.f19634a;
        return (map == null || !map.containsKey("mbridgeEffect")) ? "" : this.f19634a.get("mbridgeEffect");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getReportDes() {
        Map<String, String> map = this.f19634a;
        return (map == null || !map.containsKey("mbridgeReport")) ? "" : this.f19634a.get("mbridgeReport");
    }
}
