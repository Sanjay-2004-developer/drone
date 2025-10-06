package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.Button;
import com.bytedance.sdk.component.utils.C2535s;
import com.bytedance.sdk.openadsdk.utils.C3165ad;
import com.bytedance.sdk.openadsdk.utils.C3174i;

/* loaded from: classes2.dex */
public class LandingPageBrowserDownloadButton extends Button {
    public LandingPageBrowserDownloadButton(Context context) {
        super(context);
        m14455a();
    }

    /* renamed from: a */
    private void m14455a() {
        setId(C3174i.f13150am);
        Context context = getContext();
        setLayoutParams(new ViewGroup.LayoutParams(-1, C3165ad.m18372b(context, 48.0f)));
        setBackgroundResource(C2535s.m13529d(context, "tt_browser_download_selector"));
        setText(C2535s.m13526b(context, "tt_video_download_apk"));
        setTextColor(-1);
        setTextSize(2, 16.0f);
    }
}
