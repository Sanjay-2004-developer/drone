package com.mbridge.msdk.dycreator.bridge;

import com.mbridge.msdk.dycreator.p324f.p325a.InterfaceC7450a;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.foundation.entity.CampaignEx;

/* loaded from: classes3.dex */
public class MBSplashData implements InterfaceC7450a {

    /* renamed from: a */
    private DyOption f19716a;

    /* renamed from: b */
    private String f19717b;

    /* renamed from: c */
    private String f19718c;

    /* renamed from: d */
    private String f19719d;

    /* renamed from: e */
    private String f19720e;

    /* renamed from: f */
    private CampaignEx f19721f;

    /* renamed from: g */
    private int f19722g;

    /* renamed from: h */
    private int f19723h;

    /* renamed from: i */
    private float f19724i;

    /* renamed from: j */
    private float f19725j;

    /* renamed from: k */
    private int f19726k = 0;

    public MBSplashData(DyOption dyOption) {
        this.f19716a = dyOption;
        this.f19721f = dyOption.getCampaignEx();
    }

    public DyOption getDyOption() {
        return this.f19716a;
    }

    public int getNoticeImage() {
        return this.f19722g;
    }

    public void setNoticeImage(int i2) {
        this.f19722g = i2;
    }

    public int getLogoImage() {
        return this.f19723h;
    }

    public void setLogoImage(int i2) {
        this.f19723h = i2;
    }

    public String getAppInfo() {
        return this.f19717b;
    }

    public void setAppInfo(String str) {
        this.f19717b = str;
    }

    public String getAdClickText() {
        return this.f19718c;
    }

    public void setAdClickText(String str) {
        this.f19718c = str;
    }

    public String getCountDownText() {
        return this.f19719d;
    }

    public void setCountDownText(String str) {
        this.f19719d = str;
    }

    @Override // com.mbridge.msdk.dycreator.p324f.p325a.InterfaceC7450a
    public CampaignEx getBindData() {
        return this.f19721f;
    }

    @Override // com.mbridge.msdk.dycreator.p324f.p325a.InterfaceC7450a
    public DyOption getEffectData() {
        return this.f19716a;
    }

    public float getxInScreen() {
        return this.f19724i;
    }

    public void setxInScreen(float f2) {
        this.f19724i = f2;
    }

    public float getyInScreen() {
        return this.f19725j;
    }

    public void setyInScreen(float f2) {
        this.f19725j = f2;
    }

    public int getClickType() {
        return this.f19726k;
    }

    public void setClickType(int i2) {
        this.f19726k = i2;
    }

    public String getLogoText() {
        return this.f19720e;
    }

    public void setLogoText(String str) {
        this.f19720e = str;
    }
}
