package com.mbridge.msdk.splash.signal;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.mbsignalcommon.windvane.AbsFeedBackForH5;
import com.mbridge.msdk.mbsignalcommon.windvane.C7877a;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class SplashSignal extends AbsFeedBackForH5 {

    /* renamed from: d */
    private static String f22921d = "SplashSignal";

    /* renamed from: e */
    private C8139b f22922e;

    @Override // com.mbridge.msdk.mbsignalcommon.windvane.AbstractC7884h
    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        super.initialize(context, windVaneWebView);
        try {
            if (windVaneWebView.getObject() == null || !(windVaneWebView.getObject() instanceof C8139b)) {
                return;
            }
            this.f22922e = (C8139b) windVaneWebView.getObject();
        } catch (Throwable th) {
            C7712aa.m26196b(f22921d, "initialize", th);
        }
    }

    public void init(Object obj, String str) {
        C7712aa.m26198d(f22921d, "initialize" + str);
        C8139b c8139b = this.f22922e;
        if (c8139b != null) {
            c8139b.m27820a(obj, str);
        }
    }

    public void toggleCloseBtn(Object obj, String str) {
        C7712aa.m26198d(f22921d, "toggleCloseBtn" + str);
        C8139b c8139b = this.f22922e;
        if (c8139b != null) {
            c8139b.m27824b(obj, str);
        }
    }

    public void triggerCloseBtn(Object obj, String str) {
        C7712aa.m26198d(f22921d, "triggerCloseBtn" + str);
        C8139b c8139b = this.f22922e;
        if (c8139b != null) {
            c8139b.m27826c(obj, str);
        }
    }

    public void readyStatus(Object obj, String str) {
        if (obj != null) {
            try {
                C7877a c7877a = (C7877a) obj;
                int optInt = new JSONObject(str).optInt("isReady", 1);
                if (c7877a.f21918a != null) {
                    WindVaneWebView windVaneWebView = c7877a.f21918a;
                    if (windVaneWebView.getWebViewListener() != null) {
                        windVaneWebView.getWebViewListener().mo24035a(windVaneWebView, optInt);
                    }
                }
            } catch (Throwable th) {
                C7712aa.m26196b(f22921d, "readyStatus", th);
            }
        }
    }

    public void install(Object obj, String str) {
        C8139b c8139b = this.f22922e;
        if (c8139b != null) {
            c8139b.m27827d(obj, str);
        }
    }

    public void resetCountdown(Object obj, String str) {
        C7712aa.m26198d(f22921d, "resetCountdown" + str);
        C8139b c8139b = this.f22922e;
        if (c8139b != null) {
            c8139b.m27829f(obj, str);
        }
    }

    public void openURL(Object obj, String str) {
        C7712aa.m26198d(f22921d, "openURL" + str);
        C8139b c8139b = this.f22922e;
        if (c8139b != null) {
            c8139b.m27828e(obj, str);
        }
    }

    public void handlerH5Exception(Object obj, String str) {
        if (obj != null) {
            try {
                C7877a c7877a = (C7877a) obj;
                if (c7877a.f21918a != null) {
                    WindVaneWebView windVaneWebView = c7877a.f21918a;
                    if (windVaneWebView.getWebViewListener() != null) {
                        windVaneWebView.getWebViewListener().mo24036a(windVaneWebView, 0, str.toString(), windVaneWebView.getUrl());
                    }
                }
            } catch (Throwable th) {
                C7712aa.m26196b(f22921d, "handlerH5Exception", th);
            }
        }
    }

    public void getFileInfo(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            C8140c.m27840a(obj, new JSONObject(str));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void sendImpressions(Object obj, String str) {
        try {
            C7712aa.m26198d(f22921d, "sendImpressions");
            C8139b c8139b = this.f22922e;
            if (c8139b != null) {
                c8139b.m27830g(obj, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b(f22921d, "sendImpressions", th);
        }
    }

    public void reportUrls(Object obj, String str) {
        try {
            C7712aa.m26198d(f22921d, "reportUrls");
            C8139b c8139b = this.f22922e;
            if (c8139b != null) {
                c8139b.m27831h(obj, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b(f22921d, "reportUrls", th);
        }
    }

    public void increaseOfferFrequence(Object obj, String str) {
        try {
            C8140c.m27842b(obj, new JSONObject(str));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void onSignalCommunication(Object obj, String str) {
        try {
            C7712aa.m26198d(f22921d, "onSignalCommunication");
            C8139b c8139b = this.f22922e;
            if (c8139b != null) {
                c8139b.m27832i(obj, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b(f22921d, "onSignalCommunication", th);
        }
    }

    public void pauseCountDown(Object obj, String str) {
        try {
            C7712aa.m26198d(f22921d, "pauseCountDown");
            C8139b c8139b = this.f22922e;
            if (c8139b != null) {
                c8139b.m27833j(obj, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b(f22921d, "pauseCountDown", th);
        }
    }

    public void resumeCountDown(Object obj, String str) {
        try {
            C7712aa.m26198d(f22921d, "resumeCountDown");
            C8139b c8139b = this.f22922e;
            if (c8139b != null) {
                c8139b.m27834k(obj, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b(f22921d, "resumeCountDown", th);
        }
    }
}
