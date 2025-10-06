package com.mbridge.msdk.dycreator.baseview.rewardpopview;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.C7712aa;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public class AcquireRewardPopViewParameters {
    public AcquireRewardPopViewBehaviourListener behaviourListener;
    public String failTip;
    public String failTitle;
    public String language;
    public String placementId;
    public List<String> rightAnswerList;
    public String slideSuccessTitle;
    public String slideTip;
    public String slideTitle;
    public String successTip;
    public String successTitle;
    public String tips;
    public String title;
    public String unitId;
    public int viewType;
    public List<String> wrongAnswerList;
    public int autoDismissTime = 5;
    public int reduceTime = 0;
    public boolean canClickMaskArea = true;
    public int viewBackLayerTopColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFC27A;
    public int viewBackLayerBottomColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FF932B;
    public int viewForegroundTopColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBE2;
    public int viewForegroundBottomColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFE0B5;
    public int buttonBackgroundLightColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FF8B00;
    public int buttonBackgroundDarkColor = AcquireRewardPopViewConst.DEFAULT_COLOR_33EF7601;
    public int titleTextColor = AcquireRewardPopViewConst.DEFAULT_COLOR_E56F19;
    public int tipTextColor = AcquireRewardPopViewConst.DEFAULT_COLOR_89664C;
    public int buttonTextLightColor = -1;
    public int buttonTextDarkColor = AcquireRewardPopViewConst.DEFAULT_COLOR_D26700;
    public int successTipTextColor = -1;
    public int failTipTextColor = -1;
    public int containerBackgroundColor = AcquireRewardPopViewConst.DEFAULT_COLOR_50000000;
    public int successTitleGradientStartColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFFBED;
    public int successTitleGradientEndColor = AcquireRewardPopViewConst.DEFAULT_COLOR_FFBD6F;
    public int successTitleShadowColor = AcquireRewardPopViewConst.DEFAULT_COLOR_EC7501;
    public int successTitleTextSize = 40;
    public float successTitleShadowRadius = 3.0f;
    public float successTitleShadowDx = 1.5f;
    public float successTitleShadowDy = 1.8f;
    public int failTitleGradientStartColor = -1;
    public int failTitleGradientEndColor = AcquireRewardPopViewConst.DEFAULT_COLOR_8B6B45;
    public int failTitleShadowColor = AcquireRewardPopViewConst.DEFAULT_COLOR_3B3127;
    public int failTitleTextSize = 40;
    public float failTitleShadowRadius = 3.0f;
    public float failTitleShadowDx = 1.5f;
    public float failTitleShadowDy = 1.8f;

    public static Builder builder(String str, String str2, int i2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            C7712aa.m26198d("AcquireRewardPopViewParameters", "Unit id must not null.");
            return null;
        }
        if (i2 == 0) {
            i2 = 1;
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "EN";
        }
        return new Builder(str, str2, i2, str3);
    }

    public static class Builder {

        /* renamed from: a */
        private AcquireRewardPopViewParameters f19647a;

        /* JADX WARN: Removed duplicated region for block: B:11:0x0097  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0055  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public Builder(java.lang.String r3, java.lang.String r4, int r5, java.lang.String r6) {
            /*
                Method dump skipped, instructions count: 365
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.dycreator.baseview.rewardpopview.AcquireRewardPopViewParameters.Builder.<init>(java.lang.String, java.lang.String, int, java.lang.String):void");
        }

        public Builder setAutoDismissTime(int i2) {
            this.f19647a.autoDismissTime = i2;
            return this;
        }

        public Builder setReduceTime(int i2) {
            this.f19647a.reduceTime = i2;
            return this;
        }

        public Builder setCanClickMaskArea(boolean z) {
            this.f19647a.canClickMaskArea = z;
            return this;
        }

        public Builder setTitle(String str) {
            this.f19647a.title = str;
            return this;
        }

        public Builder setTips(String str) {
            this.f19647a.tips = str;
            return this;
        }

        public Builder setSuccessTitle(String str) {
            this.f19647a.successTitle = str;
            return this;
        }

        public Builder setSuccessTip(String str) {
            this.f19647a.successTip = str;
            return this;
        }

        public Builder setFailTitle(String str) {
            this.f19647a.failTitle = str;
            return this;
        }

        public Builder setFailTip(String str) {
            this.f19647a.failTip = str;
            return this;
        }

        public Builder setSlideTitle(String str) {
            this.f19647a.slideTitle = str;
            return this;
        }

        public Builder setSlideTip(String str) {
            this.f19647a.slideTip = str;
            return this;
        }

        public Builder setSlideSuccessTitle(String str) {
            this.f19647a.slideSuccessTitle = str;
            return this;
        }

        public Builder setRightAnswerList(ArrayList<String> arrayList) {
            this.f19647a.rightAnswerList = arrayList;
            return this;
        }

        public Builder setWrongAnswerList(ArrayList<String> arrayList) {
            this.f19647a.wrongAnswerList = arrayList;
            return this;
        }

        public Builder setViewBackLayerTopColor(int i2) {
            this.f19647a.viewBackLayerTopColor = i2;
            return this;
        }

        public Builder setViewBackLayerBottomColor(int i2) {
            this.f19647a.viewBackLayerBottomColor = i2;
            return this;
        }

        public Builder setViewForegroundTopColor(int i2) {
            this.f19647a.viewForegroundTopColor = i2;
            return this;
        }

        public Builder setViewForegroundBottomColor(int i2) {
            this.f19647a.viewForegroundBottomColor = i2;
            return this;
        }

        public Builder setButtonBackgroundLightColor(int i2) {
            this.f19647a.buttonBackgroundLightColor = i2;
            return this;
        }

        public Builder setButtonBackgroundDarkColor(int i2) {
            this.f19647a.buttonBackgroundDarkColor = i2;
            return this;
        }

        public Builder setTitleTextColor(int i2) {
            this.f19647a.titleTextColor = i2;
            return this;
        }

        public Builder setTipTextColor(int i2) {
            this.f19647a.tipTextColor = i2;
            return this;
        }

        public Builder setButtonTextLightColor(int i2) {
            this.f19647a.buttonTextLightColor = i2;
            return this;
        }

        public Builder setButtonTextDarkColor(int i2) {
            this.f19647a.buttonTextDarkColor = i2;
            return this;
        }

        public Builder setSuccessTipTextColor(int i2) {
            this.f19647a.successTipTextColor = i2;
            return this;
        }

        public Builder setFailTipTextColor(int i2) {
            this.f19647a.failTipTextColor = i2;
            return this;
        }

        public Builder setContainerBackgroundColor(int i2) {
            this.f19647a.containerBackgroundColor = i2;
            return this;
        }

        public Builder setSuccessTitleGradientStartColor(int i2) {
            this.f19647a.successTitleGradientStartColor = i2;
            return this;
        }

        public Builder setSuccessTitleGradientEndColor(int i2) {
            this.f19647a.successTitleGradientEndColor = i2;
            return this;
        }

        public Builder setSuccessTitleShadowColor(int i2) {
            this.f19647a.successTitleShadowColor = i2;
            return this;
        }

        public Builder setSuccessTitleTextSize(int i2) {
            this.f19647a.successTitleTextSize = i2;
            return this;
        }

        public Builder setSuccessTitleShadowRadius(float f2) {
            this.f19647a.successTitleShadowRadius = f2;
            return this;
        }

        public Builder setSuccessTitleShadowDx(float f2) {
            this.f19647a.successTitleShadowDx = f2;
            return this;
        }

        public Builder setSuccessTitleShadowDy(float f2) {
            this.f19647a.successTitleShadowDy = f2;
            return this;
        }

        public Builder setFailTitleGradientStartColor(int i2) {
            this.f19647a.failTitleGradientStartColor = i2;
            return this;
        }

        public Builder setFailTitleGradientEndColor(int i2) {
            this.f19647a.failTitleGradientEndColor = i2;
            return this;
        }

        public Builder setFailTitleShadowColor(int i2) {
            this.f19647a.failTitleShadowColor = i2;
            return this;
        }

        public Builder setFailTitleTextSize(int i2) {
            this.f19647a.failTitleTextSize = i2;
            return this;
        }

        public Builder setFailTitleShadowRadius(float f2) {
            this.f19647a.failTitleShadowRadius = f2;
            return this;
        }

        public Builder setFailTitleShadowDx(float f2) {
            this.f19647a.failTitleShadowDx = f2;
            return this;
        }

        public Builder setFailTitleShadowDy(float f2) {
            this.f19647a.failTitleShadowDy = f2;
            return this;
        }

        public Builder setBehaviourListener(AcquireRewardPopViewBehaviourListener acquireRewardPopViewBehaviourListener) {
            this.f19647a.behaviourListener = acquireRewardPopViewBehaviourListener;
            return this;
        }

        public AcquireRewardPopViewParameters build() {
            return this.f19647a;
        }
    }
}
