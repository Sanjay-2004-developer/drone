package com.mbridge.msdk.dycreator.baseview.extview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.mbridge.msdk.dycreator.baseview.GradientOrientationUtils;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeTextView;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.p318a.C7380b;
import com.mbridge.msdk.dycreator.p318a.EnumC7381c;
import com.mbridge.msdk.dycreator.p323e.C7443b;
import com.mbridge.msdk.dycreator.p323e.C7444c;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C7703s;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7745t;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class MBExtMBridgeTextView extends MBridgeTextView implements InterBase {

    /* renamed from: a */
    private Map<String, String> f19638a;

    /* renamed from: b */
    private Map<String, Boolean> f19639b;

    /* renamed from: c */
    private String f19640c;

    public MBExtMBridgeTextView(Context context) {
        super(context);
        this.f19640c = "";
    }

    public MBExtMBridgeTextView(Context context, AttributeSet attributeSet) {
        super(context);
        this.f19640c = "";
        try {
            this.f19638a = C7444c.m24756a(context, attributeSet);
            setAttributeSet(attributeSet);
            setLayoutParams(generateLayoutParams(attributeSet));
            C7444c.m24758a(this.f19638a, this);
        } catch (Exception e2) {
            C7712aa.m26198d("MBExtMBridgeTextView", e2.getMessage());
        }
    }

    public MBExtMBridgeTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f19640c = "";
    }

    public void setAttributeSet(AttributeSet attributeSet) {
        String[] strArr;
        HashMap<String, EnumC7381c> m24659c = C7380b.m24649a().m24659c();
        int attributeCount = attributeSet.getAttributeCount();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < attributeCount; i6++) {
            EnumC7381c enumC7381c = m24659c.get(attributeSet.getAttributeName(i6));
            if (enumC7381c != null) {
                Log.d("setupview", enumC7381c.toString());
                switch (C74151.f19641a[enumC7381c.ordinal()]) {
                    case 1:
                        String attributeValue = attributeSet.getAttributeValue(i6);
                        if (attributeValue.startsWith("@+id/")) {
                            setId(attributeValue.substring(5).hashCode());
                            break;
                        } else {
                            break;
                        }
                    case 2:
                        String attributeValue2 = attributeSet.getAttributeValue(i6);
                        if (TextUtils.isEmpty(attributeValue2)) {
                            break;
                        } else if (attributeValue2.startsWith("@string/")) {
                            setText(C7380b.m24649a().m24661e(attributeSet.getAttributeValue(i6)));
                            break;
                        } else {
                            setText(attributeValue2);
                            break;
                        }
                    case 3:
                        String attributeValue3 = attributeSet.getAttributeValue(i6);
                        if (TextUtils.isEmpty(attributeValue3)) {
                            break;
                        } else {
                            if (attributeValue3.equals(TtmlNode.END)) {
                                setEllipsize(TextUtils.TruncateAt.END);
                            }
                            if (attributeValue3.equals("start")) {
                                setEllipsize(TextUtils.TruncateAt.START);
                            }
                            if (attributeValue3.equals("middle")) {
                                setEllipsize(TextUtils.TruncateAt.MIDDLE);
                            }
                            if (attributeValue3.equals("marquee")) {
                                setEllipsize(TextUtils.TruncateAt.MARQUEE);
                                break;
                            } else {
                                break;
                            }
                        }
                    case 4:
                        setSingleLine(attributeSet.getAttributeBooleanValue(i6, false));
                        break;
                    case 5:
                        setLines(attributeSet.getAttributeIntValue(i6, 1));
                        break;
                    case 6:
                        String attributeValue4 = attributeSet.getAttributeValue(i6);
                        String substring = attributeValue4.startsWith("@drawable/") ? attributeValue4.substring(10) : "";
                        if (TextUtils.isEmpty(substring)) {
                            break;
                        } else {
                            Drawable drawable = getResources().getDrawable(C7745t.m26412a(C7535b.m25216d().m25238g(), substring, "drawable"));
                            drawable.setBounds(0, 0, C7717af.m26267b(getContext(), 14.0f), C7717af.m26267b(getContext(), 14.0f));
                            setCompoundDrawables(drawable, null, null, null);
                            break;
                        }
                    case 7:
                        setCompoundDrawablePadding(C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i6)));
                        break;
                    case 8:
                        setHorizontalFadingEdgeEnabled(attributeSet.getAttributeBooleanValue(i6, false));
                        break;
                    case 9:
                        setHorizontallyScrolling(attributeSet.getAttributeBooleanValue(i6, false));
                        break;
                    case 10:
                        setTextColor(C7380b.m24649a().m24651a(attributeSet.getAttributeValue(i6)));
                        break;
                    case 11:
                        if (TextUtils.isEmpty(attributeSet.getAttributeValue(i6))) {
                            break;
                        } else {
                            setTextSize(C7380b.m24649a().m24656b(r10));
                            break;
                        }
                    case 12:
                        String attributeValue5 = attributeSet.getAttributeValue(i6);
                        if (TextUtils.isEmpty(attributeValue5)) {
                            break;
                        } else if (attributeValue5.equals("invisible")) {
                            setVisibility(4);
                            break;
                        } else if (attributeValue5.equalsIgnoreCase("gone")) {
                            setVisibility(8);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        String attributeValue6 = attributeSet.getAttributeValue(i6);
                        if (attributeValue6.startsWith("#")) {
                            try {
                                strArr = attributeValue6.split("-");
                            } catch (Exception unused) {
                                strArr = null;
                            }
                            if (strArr != null && strArr.length <= 2) {
                                setBackgroundColor(C7380b.m24649a().m24651a(attributeSet.getAttributeValue(i6)));
                                break;
                            } else {
                                if (strArr != null && strArr.length == 3) {
                                    try {
                                        GradientDrawable gradientDrawable = new GradientDrawable(GradientOrientationUtils.getOrientation(strArr[2]), new int[]{Color.parseColor(strArr[0]), Color.parseColor(strArr[1])});
                                        gradientDrawable.setGradientType(0);
                                        setBackground(gradientDrawable);
                                        break;
                                    } catch (Exception unused2) {
                                    }
                                }
                                setBackgroundColor(C7380b.m24649a().m24651a(attributeSet.getAttributeValue(i6)));
                                break;
                            }
                        } else {
                            if (attributeValue6.startsWith("@drawable/")) {
                                attributeValue6 = attributeValue6.substring(10);
                            }
                            setBackgroundResource(getResources().getIdentifier(attributeValue6, "drawable", getContext().getPackageName()));
                            break;
                        }
                        break;
                    case 14:
                        if (TtmlNode.BOLD.equalsIgnoreCase(attributeSet.getAttributeValue(i6))) {
                            setTypeface(Typeface.defaultFromStyle(1));
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        String attributeValue7 = attributeSet.getAttributeValue(i6);
                        String substring2 = attributeValue7.substring(attributeValue7.indexOf("/") + 1);
                        setTextAppearance(getContext(), C7380b.m24649a().m24660d("R.style." + substring2));
                        break;
                    case 16:
                        String attributeValue8 = attributeSet.getAttributeValue(i6);
                        if (TextUtils.isEmpty(attributeValue8)) {
                            break;
                        } else {
                            CharSequence charSequence = (String) C7443b.f19779a.get(attributeValue8.substring(8));
                            if (TextUtils.isEmpty(charSequence)) {
                                break;
                            } else {
                                setContentDescription(charSequence);
                                break;
                            }
                        }
                    case 17:
                        String attributeValue9 = attributeSet.getAttributeValue(i6);
                        if (TextUtils.isEmpty(attributeValue9)) {
                            break;
                        } else {
                            String str = C7443b.f19779a.get(attributeValue9.substring(8));
                            if (TextUtils.isEmpty(str)) {
                                break;
                            } else {
                                setTag(str);
                                break;
                            }
                        }
                    case 18:
                        setGravity(C7380b.m24649a().m24658c(attributeSet.getAttributeValue(i6)));
                        break;
                    case 19:
                        int m24656b = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i6));
                        setPadding(m24656b, m24656b, m24656b, m24656b);
                        break;
                    case 20:
                        i5 = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i6));
                        setPadding(i2, i5, i3, i4);
                        break;
                    case 21:
                        i4 = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i6));
                        setPadding(i2, i5, i3, i4);
                        break;
                    case 22:
                        i2 = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i6));
                        setPadding(i2, i5, i3, i4);
                        break;
                    case 23:
                        i3 = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i6));
                        setPadding(i2, i5, i3, i4);
                        break;
                    case 24:
                        setPadding(C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i6)), i5, i3, i4);
                        break;
                    case 25:
                        setPadding(i2, i5, C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i6)), i4);
                        break;
                    case 26:
                        setFilters(new InputFilter[]{new InputFilter.LengthFilter(C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i6)))});
                        break;
                }
            }
        }
    }

    /* renamed from: com.mbridge.msdk.dycreator.baseview.extview.MBExtMBridgeTextView$1 */
    static /* synthetic */ class C74151 {

        /* renamed from: a */
        static final /* synthetic */ int[] f19641a;

        static {
            int[] iArr = new int[EnumC7381c.values().length];
            f19641a = iArr;
            try {
                iArr[EnumC7381c.id.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19641a[EnumC7381c.text.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19641a[EnumC7381c.ellipsize.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19641a[EnumC7381c.singleLine.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19641a[EnumC7381c.lines.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19641a[EnumC7381c.drawableLeft.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f19641a[EnumC7381c.drawablePadding.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f19641a[EnumC7381c.fadingEdge.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f19641a[EnumC7381c.scrollHorizontally.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f19641a[EnumC7381c.textColor.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f19641a[EnumC7381c.textSize.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f19641a[EnumC7381c.visibility.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f19641a[EnumC7381c.background.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f19641a[EnumC7381c.textStyle.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f19641a[EnumC7381c.style.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f19641a[EnumC7381c.contentDescription.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f19641a[EnumC7381c.tag.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f19641a[EnumC7381c.gravity.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                f19641a[EnumC7381c.padding.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f19641a[EnumC7381c.paddingTop.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f19641a[EnumC7381c.paddingBottom.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f19641a[EnumC7381c.paddingLeft.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f19641a[EnumC7381c.paddingRight.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f19641a[EnumC7381c.paddingStart.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f19641a[EnumC7381c.paddingEnd.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f19641a[EnumC7381c.maxLength.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f19641a[EnumC7381c.layout_width.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                f19641a[EnumC7381c.layout_height.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
        }
    }

    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        HashMap m24657b = C7380b.m24649a().m24657b();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            EnumC7381c enumC7381c = (EnumC7381c) m24657b.get(attributeSet.getAttributeName(i2));
            if (enumC7381c != null) {
                int i3 = C74151.f19641a[enumC7381c.ordinal()];
                if (i3 == 27) {
                    String attributeValue = attributeSet.getAttributeValue(i2);
                    if (attributeValue.startsWith(C7354f.f19060a) || attributeValue.startsWith(ApsMetricsDataMap.APSMETRICS_FIELD_METRICS)) {
                        layoutParams.width = -1;
                    } else if (attributeValue.startsWith("wrap")) {
                        layoutParams.width = -2;
                    } else {
                        layoutParams.width = C7380b.m24649a().m24656b(attributeValue);
                    }
                } else if (i3 == 28) {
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

    @Override // com.mbridge.msdk.dycreator.baseview.cusview.MBridgeTextView, android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Map<String, Boolean> map = this.f19639b;
        if (map != null && map.containsKey("mbridgeAttached") && this.f19639b.get("mbridgeAttached").booleanValue()) {
            new C7703s.a("mbridgeAttached").m26177a().m26173a(this.f19640c);
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.cusview.MBridgeTextView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Map<String, Boolean> map = this.f19639b;
        if (map != null && map.containsKey("mbridgeDetached") && this.f19639b.get("mbridgeDetached").booleanValue()) {
            new C7703s.a("mbridgeDetached").m26177a().m26173a(this.f19640c);
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getBindDataDes() {
        Map<String, String> map = this.f19638a;
        return (map == null || !map.containsKey("mbridgeData")) ? "" : this.f19638a.get("mbridgeData");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getActionDes() {
        Map<String, String> map = this.f19638a;
        return (map == null || !map.containsKey("mbridgeAction")) ? "" : this.f19638a.get("mbridgeAction");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getStrategyDes() {
        Map<String, String> map = this.f19638a;
        return (map == null || !map.containsKey("mbridgeStrategy")) ? "" : this.f19638a.get("mbridgeStrategy");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getEffectDes() {
        Map<String, String> map = this.f19638a;
        return (map == null || !map.containsKey("mbridgeEffect")) ? "" : this.f19638a.get("mbridgeEffect");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getReportDes() {
        Map<String, String> map = this.f19638a;
        return (map == null || !map.containsKey("mbridgeReport")) ? "" : this.f19638a.get("mbridgeReport");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public void setDynamicReport(String str, CampaignEx campaignEx) {
        this.f19639b = C7444c.m24757a(str);
        if (campaignEx != null) {
            this.f19640c = campaignEx.getCampaignUnitId();
        }
    }
}
