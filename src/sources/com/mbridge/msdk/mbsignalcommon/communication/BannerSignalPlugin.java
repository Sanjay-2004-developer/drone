package com.mbridge.msdk.mbsignalcommon.communication;

import android.content.Context;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.mbsignalcommon.windvane.AbsFeedBackForH5;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;

/* loaded from: classes3.dex */
public class BannerSignalPlugin extends AbsFeedBackForH5 {

    /* renamed from: d */
    private final String f21877d = "BannerSignalPlugin";

    /* renamed from: e */
    private InterfaceC7869c f21878e;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.mbridge.msdk.mbsignalcommon.windvane.AbstractC7884h
    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        super.initialize(context, windVaneWebView);
        try {
            if (context instanceof InterfaceC7869c) {
                this.f21878e = (InterfaceC7869c) context;
            } else if (windVaneWebView.getObject() != null && (windVaneWebView.getObject() instanceof InterfaceC7869c)) {
                this.f21878e = (InterfaceC7869c) windVaneWebView.getObject();
            }
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalPlugin", "initialize", th);
        }
    }

    public void onSignalCommunication(Object obj, String str) {
        try {
            C7712aa.m26198d("BannerSignalPlugin", "onSignalCommunication");
            InterfaceC7869c interfaceC7869c = this.f21878e;
            if (interfaceC7869c != null) {
                interfaceC7869c.mo24181f(obj, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalPlugin", "onSignalCommunication", th);
        }
    }

    public void readyStatus(Object obj, String str) {
        try {
            C7712aa.m26198d("BannerSignalPlugin", "readyStatus");
            InterfaceC7869c interfaceC7869c = this.f21878e;
            if (interfaceC7869c != null) {
                interfaceC7869c.mo24178c(obj, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalPlugin", "readyStatus", th);
        }
    }

    public void init(Object obj, String str) {
        try {
            C7712aa.m26198d("BannerSignalPlugin", C7198a.a.f17408e);
            InterfaceC7869c interfaceC7869c = this.f21878e;
            if (interfaceC7869c != null) {
                interfaceC7869c.mo24174a(obj, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalPlugin", C7198a.a.f17408e, th);
        }
    }

    public void click(Object obj, String str) {
        try {
            C7712aa.m26198d("BannerSignalPlugin", CampaignEx.JSON_NATIVE_VIDEO_CLICK);
            InterfaceC7869c interfaceC7869c = this.f21878e;
            if (interfaceC7869c != null) {
                interfaceC7869c.mo24177b(obj, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalPlugin", CampaignEx.JSON_NATIVE_VIDEO_CLICK, th);
        }
    }

    public void toggleCloseBtn(Object obj, String str) {
        try {
            C7712aa.m26198d("BannerSignalPlugin", "toggleCloseBtn");
            InterfaceC7869c interfaceC7869c = this.f21878e;
            if (interfaceC7869c != null) {
                interfaceC7869c.mo24179d(obj, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalPlugin", "toggleCloseBtn", th);
        }
    }

    public void triggerCloseBtn(Object obj, String str) {
        try {
            C7712aa.m26198d("BannerSignalPlugin", "triggerCloseBtn");
            InterfaceC7869c interfaceC7869c = this.f21878e;
            if (interfaceC7869c != null) {
                interfaceC7869c.mo24180e(obj, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalPlugin", "triggerCloseBtn", th);
        }
    }

    public void sendImpressions(Object obj, String str) {
        try {
            C7712aa.m26198d("BannerSignalPlugin", "sendImpressions");
            InterfaceC7869c interfaceC7869c = this.f21878e;
            if (interfaceC7869c != null) {
                interfaceC7869c.mo24184i(obj, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalPlugin", "sendImpressions", th);
        }
    }

    public void reportUrls(Object obj, String str) {
        try {
            C7712aa.m26198d("BannerSignalPlugin", "reportUrls");
            InterfaceC7869c interfaceC7869c = this.f21878e;
            if (interfaceC7869c != null) {
                interfaceC7869c.mo24186k(obj, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalPlugin", "reportUrls", th);
        }
    }

    public void increaseOfferFrequence(Object obj, String str) {
        try {
            C7712aa.m26198d("BannerSignalPlugin", "increaseOfferFrequence");
            InterfaceC7869c interfaceC7869c = this.f21878e;
            if (interfaceC7869c != null) {
                interfaceC7869c.mo27030l(obj, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalPlugin", "increaseOfferFrequence", th);
        }
    }

    public void resetCountdown(Object obj, String str) {
        try {
            C7712aa.m26198d("BannerSignalPlugin", "resetCountdown");
            InterfaceC7869c interfaceC7869c = this.f21878e;
            if (interfaceC7869c != null) {
                interfaceC7869c.mo24183h(obj, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalPlugin", "resetCountdown", th);
        }
    }

    public void handlerH5Exception(Object obj, String str) {
        try {
            C7712aa.m26198d("BannerSignalPlugin", "handlerH5Exception");
            InterfaceC7869c interfaceC7869c = this.f21878e;
            if (interfaceC7869c != null) {
                interfaceC7869c.mo27031m(obj, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalPlugin", "handlerH5Exception", th);
        }
    }

    public void install(Object obj, String str) {
        try {
            C7712aa.m26198d("BannerSignalPlugin", "install");
            InterfaceC7869c interfaceC7869c = this.f21878e;
            if (interfaceC7869c != null) {
                interfaceC7869c.mo24182g(obj, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalPlugin", "install", th);
        }
    }

    public void getNetstat(Object obj, String str) {
        try {
            C7712aa.m26198d("BannerSignalPlugin", "getNetstat");
            InterfaceC7869c interfaceC7869c = this.f21878e;
            if (interfaceC7869c != null) {
                interfaceC7869c.mo27033o(obj, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalPlugin", "getNetstat", th);
        }
    }

    public void openURL(Object obj, String str) {
        try {
            C7712aa.m26198d("BannerSignalPlugin", "openURL");
            InterfaceC7869c interfaceC7869c = this.f21878e;
            if (interfaceC7869c != null) {
                interfaceC7869c.mo27032n(obj, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalPlugin", "openURL", th);
        }
    }

    public void getFileInfo(Object obj, String str) {
        try {
            C7712aa.m26198d("BannerSignalPlugin", "getFileInfo");
            InterfaceC7869c interfaceC7869c = this.f21878e;
            if (interfaceC7869c != null) {
                interfaceC7869c.mo24185j(obj, str);
            }
        } catch (Throwable th) {
            C7712aa.m26196b("BannerSignalPlugin", "getFileInfo", th);
        }
    }
}
