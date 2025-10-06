package com.mbridge.msdk.mbsignalcommon.webEnvCheck;

import android.content.Context;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.p312c.p314b.C7350b;

/* loaded from: classes3.dex */
public class WebEnvCheckEntry {
    public void check(Context context) {
        new WindVaneWebView(context).loadDataWithBaseURL(null, "<html><script>" + C7350b.m24216a().m24223b() + "</script></html>", "text/html", C7199b.f17716L, null);
    }
}
