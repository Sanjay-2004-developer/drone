package com.mbridge.msdk.dycreator.baseview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.Button;
import com.mbridge.msdk.dycreator.baseview.inter.InterBase;
import com.mbridge.msdk.dycreator.p323e.C7442a;
import com.mbridge.msdk.dycreator.p323e.C7444c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.C7703s;
import java.util.Map;

/* loaded from: classes3.dex */
public class MBButton extends Button implements InterBase {

    /* renamed from: a */
    private Map<String, String> f19413a;

    /* renamed from: b */
    private Map<String, Boolean> f19414b;

    /* renamed from: c */
    private String f19415c;

    public MBButton(Context context) {
        super(context);
        this.f19415c = "";
    }

    public MBButton(Context context, AttributeSet attributeSet) {
        super(context);
        this.f19415c = "";
        this.f19413a = C7444c.m24756a(context, attributeSet);
        C7442a.m24753a(this, attributeSet);
        C7444c.m24758a(this.f19413a, this);
    }

    public MBButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f19415c = "";
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Map<String, Boolean> map = this.f19414b;
        if (map != null && map.containsKey("mbridgeAttached") && this.f19414b.get("mbridgeAttached").booleanValue()) {
            new C7703s.a("mbridgeAttached").m26177a().m26173a(this.f19415c);
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Map<String, Boolean> map = this.f19414b;
        if (map != null && map.containsKey("mbridgeDetached") && this.f19414b.get("mbridgeDetached").booleanValue()) {
            new C7703s.a("mbridgeDetached").m26177a().m26173a(this.f19415c);
        }
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getBindDataDes() {
        Map<String, String> map = this.f19413a;
        return (map == null || !map.containsKey("mbridgeData")) ? "" : this.f19413a.get("mbridgeData");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getActionDes() {
        Map<String, String> map = this.f19413a;
        return (map == null || !map.containsKey("mbridgeAction")) ? "" : this.f19413a.get("mbridgeAction");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getStrategyDes() {
        Map<String, String> map = this.f19413a;
        return (map == null || !map.containsKey("mbridgeStrategy")) ? "" : this.f19413a.get("mbridgeStrategy");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getEffectDes() {
        Map<String, String> map = this.f19413a;
        return (map == null || !map.containsKey("mbridgeEffect")) ? "" : this.f19413a.get("mbridgeEffect");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public String getReportDes() {
        Map<String, String> map = this.f19413a;
        return (map == null || !map.containsKey("mbridgeReport")) ? "" : this.f19413a.get("mbridgeReport");
    }

    @Override // com.mbridge.msdk.dycreator.baseview.inter.InterBase
    public void setDynamicReport(String str, CampaignEx campaignEx) {
        this.f19414b = C7444c.m24757a(str);
        if (campaignEx != null) {
            this.f19415c = campaignEx.getCampaignUnitId();
        }
    }
}
