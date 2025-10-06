package com.bytedance.sdk.component.adexpress.dynamic.p167a;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.C2172d;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseInternalScrollWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseScrollWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidget;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicBaseWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicButton;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicClose;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicDislike;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicDislikeFeedBack;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicImageView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicLeisureWidget;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicLogoAd;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicLogoUnion;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicMutedView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicPrivacyView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRoot;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicSkipCountDown;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicSkipCountDownBtn;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicSkipCountDownContainer;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicSplitLineView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicStarView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicTextView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicTimeOuter;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicTimeOuterContainerWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicTimeOuterRewardFullSkip;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicTimeOuterSkip;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicUnKnowView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicVerticalScrollWidgetImp;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicVideoView;
import com.bytedance.sdk.component.adexpress.dynamic.p169b.C2206h;

/* compiled from: DynamicViewFactory.java */
/* renamed from: com.bytedance.sdk.component.adexpress.dynamic.a.b */
/* loaded from: classes2.dex */
public class C2180b {
    /* renamed from: a */
    public static DynamicBaseWidget m11632a(Context context, DynamicRootView dynamicRootView, C2206h c2206h) {
        if (context == null || dynamicRootView == null || c2206h == null || c2206h.m11963j() == null) {
            return null;
        }
        switch (c2206h.m11963j().m11691a()) {
            case -1:
                return new DynamicUnKnowView(context, dynamicRootView, c2206h);
            case 0:
                return new DynamicTextView(context, dynamicRootView, c2206h);
            case 1:
                return new DynamicImageView(context, dynamicRootView, c2206h);
            case 2:
                return new DynamicButton(context, dynamicRootView, c2206h);
            case 3:
                return new DynamicDislike(context, dynamicRootView, c2206h);
            case 4:
                return new DynamicLogoAd(context, dynamicRootView, c2206h);
            case 5:
                return new DynamicLogoUnion(context, dynamicRootView, c2206h);
            case 6:
            case 9:
            case 17:
                return new DynamicBaseWidgetImp(context, dynamicRootView, c2206h);
            case 7:
                return new DynamicVideoView(context, dynamicRootView, c2206h);
            case 8:
                return new DynamicRoot(context, dynamicRootView, c2206h);
            case 10:
                return new DynamicMutedView(context, dynamicRootView, c2206h);
            case 11:
                return new DynamicStarView(context, dynamicRootView, c2206h);
            case 12:
                return new DynamicDislikeFeedBack(context, dynamicRootView, c2206h);
            case 13:
                return new DynamicTimeOuter(context, dynamicRootView, c2206h);
            case 14:
                return new DynamicTimeOuterContainerWidgetImp(context, dynamicRootView, c2206h);
            case 15:
                if (C2172d.m11569b()) {
                    return new DynamicTimeOuterRewardFullSkip(context, dynamicRootView, c2206h);
                }
                return new DynamicTimeOuterSkip(context, dynamicRootView, c2206h);
            case 16:
                return new DynamicImageView(context, dynamicRootView, c2206h);
            case 18:
                return new DynamicSplitLineView(context, dynamicRootView, c2206h);
            case 19:
                return new DynamicSkipCountDownContainer(context, dynamicRootView, c2206h);
            case 20:
                return new DynamicSkipCountDown(context, dynamicRootView, c2206h);
            case 21:
                return new DynamicSkipCountDownBtn(context, dynamicRootView, c2206h);
            case 22:
                return new DynamicClose(context, dynamicRootView, c2206h);
            case 23:
                return new DynamicPrivacyView(context, dynamicRootView, c2206h);
            case 24:
                return new DynamicBaseScrollWidgetImp(context, dynamicRootView, c2206h);
            case 25:
                return new DynamicLeisureWidget(context, dynamicRootView, c2206h);
            case 26:
                if ("vertical".equals(c2206h.m11963j().m11700e().m11765ao())) {
                    return new DynamicVerticalScrollWidgetImp(context, dynamicRootView, c2206h);
                }
                return new DynamicBaseInternalScrollWidgetImp(context, dynamicRootView, c2206h);
            case 27:
                return new DynamicTimeOuterSkip(context, dynamicRootView, c2206h);
            default:
                return null;
        }
    }
}
