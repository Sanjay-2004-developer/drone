package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.p318a.C7380b;
import com.mbridge.msdk.dycreator.p318a.EnumC7381c;
import com.mbridge.msdk.dycreator.p323e.C7444c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C7703s;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class MBScrollView extends ScrollView implements InterBase {

    /* renamed from: a */
    private Map<String, String> f19465a;

    /* renamed from: b */
    private Map<String, Boolean> f19466b;

    /* renamed from: c */
    private String f19467c;

    public MBScrollView(Context context, AttributeSet attributeSet) {
        super(context);
        this.f19467c = "";
        this.f19465a = C7444c.m24756a(context, attributeSet);
        setAttributeSet(attributeSet);
        setLayoutParams(generateLayoutParams(attributeSet));
        C7444c.m24758a(this.f19465a, this);
    }

    public void setAttributeSet(AttributeSet attributeSet) {
        HashMap<String, EnumC7381c> m24659c = C7380b.m24649a().m24659c();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            EnumC7381c enumC7381c = m24659c.get(attributeSet.getAttributeName(i2));
            if (enumC7381c != null) {
                int i3 = C73941.f19468a[enumC7381c.ordinal()];
                if (i3 == 1) {
                    String attributeValue = attributeSet.getAttributeValue(i2);
                    if (attributeValue.startsWith("@+id/")) {
                        setId(attributeValue.substring(5).hashCode());
                    }
                } else if (i3 == 2) {
                    String attributeValue2 = attributeSet.getAttributeValue(i2);
                    if (attributeValue2.startsWith("#")) {
                        setBackgroundColor(C7380b.m24649a().m24651a(attributeSet.getAttributeValue(i2)));
                    } else {
                        if (attributeValue2.startsWith("@drawable/")) {
                            attributeValue2 = attributeValue2.substring(10);
                        }
                        setBackgroundDrawable(new BitmapDrawable(BitmapFactory.decodeFile(getContext().getFilesDir().toString() + "/" + attributeValue2 + ".png")));
                    }
                } else if (i3 == 3) {
                    setContentDescription(attributeSet.getAttributeValue(i2));
                }
            }
        }
    }

    /* renamed from: com.mbridge.msdk.dycreator.baseview.MBScrollView$1 */
    static /* synthetic */ class C73941 {

        /* renamed from: a */
        static final /* synthetic */ int[] f19468a;

        static {
            int[] iArr = new int[EnumC7381c.values().length];
            f19468a = iArr;
            try {
                iArr[EnumC7381c.id.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19468a[EnumC7381c.background.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19468a[EnumC7381c.contentDescription.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f19468a[EnumC7381c.fadingEdge.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f19468a[EnumC7381c.visibility.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f19468a[EnumC7381c.layout_marginBottom.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        FrameLayout.LayoutParams generateDefaultLayoutParams = generateDefaultLayoutParams();
        HashMap<String, EnumC7381c> m24659c = C7380b.m24649a().m24659c();
        int attributeCount = attributeSet.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            EnumC7381c enumC7381c = m24659c.get(attributeSet.getAttributeName(i2));
            if (enumC7381c != null) {
                Log.e("MBscrollviewparam", enumC7381c.toString());
            }
            if (enumC7381c != null) {
                int i3 = C73941.f19468a[enumC7381c.ordinal()];
                if (i3 == 4) {
                    setHorizontalFadingEdgeEnabled(attributeSet.getAttributeBooleanValue(i2, false));
                } else if (i3 == 5) {
                    String attributeValue = attributeSet.getAttributeValue(i2);
                    if (!TextUtils.isEmpty(attributeValue)) {
                        if (attributeValue.equals("invisible")) {
                            setVisibility(4);
                        } else if (attributeValue.equalsIgnoreCase("gone")) {
                            setVisibility(8);
                        }
                    }
                } else if (i3 == 6) {
                    generateDefaultLayoutParams.bottomMargin = C7380b.m24649a().m24656b(attributeSet.getAttributeValue(i2));
                }
            }
        }
        return generateDefaultLayoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Map<String, Boolean> map = this.f19466b;
        if (map != null && map.containsKey("mbridgeAttached") && this.f19466b.get("mbridgeAttached").booleanValue()) {
            new C7703s.a("mbridgeAttached").m26177a().m26173a(this.f19467c);
        }
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Map<String, Boolean> map = this.f19466b;
        if (map != null && map.containsKey("mbridgeDetached") && this.f19466b.get("mbridgeDetached").booleanValue()) {
            new C7703s.a("mbridgeDetached").m26177a().m26173a(this.f19467c);
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getBindDataDes() {
        Map<String, String> map = this.f19465a;
        return (map == null || !map.containsKey("mbridgeData")) ? "" : this.f19465a.get("mbridgeData");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getActionDes() {
        Map<String, String> map = this.f19465a;
        return (map == null || !map.containsKey("mbridgeAction")) ? "" : this.f19465a.get("mbridgeAction");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getStrategyDes() {
        Map<String, String> map = this.f19465a;
        return (map == null || !map.containsKey("mbridgeStrategy")) ? "" : this.f19465a.get("mbridgeStrategy");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getEffectDes() {
        Map<String, String> map = this.f19465a;
        return (map == null || !map.containsKey("mbridgeEffect")) ? "" : this.f19465a.get("mbridgeEffect");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getReportDes() {
        Map<String, String> map = this.f19465a;
        return (map == null || !map.containsKey("mbridgeReport")) ? "" : this.f19465a.get("mbridgeReport");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public void setDynamicReport(String str, CampaignEx campaignEx) {
        this.f19466b = C7444c.m24757a(str);
        if (campaignEx != null) {
            this.f19467c = campaignEx.getCampaignUnitId();
        }
    }
}
