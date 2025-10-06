package com.applovin.impl.adview.activity;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.adview.C1511q;
import com.applovin.impl.adview.activity.FullscreenAdService;
import com.applovin.impl.adview.activity.p074b.AbstractC1489a;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.p101ad.C1693d;
import com.applovin.impl.sdk.p101ad.EnumC1691b;
import com.applovin.impl.sdk.p105e.C1743r;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.google.ads.mediation.adcolony.AdColonyAdapterUtils;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.adview.activity.a */
/* loaded from: classes.dex */
public class ServiceConnectionC1483a implements ServiceConnection {
    private Messenger aiA;
    private final WeakReference<AppLovinFullscreenActivity> aiy;
    private final AtomicBoolean aiz = new AtomicBoolean();
    private final C1820x logger;
    private final C1760n sdk;

    public ServiceConnectionC1483a(AppLovinFullscreenActivity appLovinFullscreenActivity, C1760n c1760n) {
        this.sdk = c1760n;
        this.logger = c1760n.m9105BN();
        this.aiy = new WeakReference<>(appLovinFullscreenActivity);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (this.aiz.compareAndSet(false, true)) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinFullscreenActivity", "Fullscreen ad service connected to " + componentName);
            }
            this.aiA = new Messenger(iBinder);
            Message obtain = Message.obtain((Handler) null, FullscreenAdService.EnumC1482b.AD.getValue());
            obtain.replyTo = new Messenger(new b());
            try {
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f("AppLovinFullscreenActivity", "Requesting ad from FullscreenAdService...");
                }
                this.aiA.send(obtain);
            } catch (RemoteException e2) {
                if (C1820x.m10022Fn()) {
                    this.logger.m10032c("AppLovinFullscreenActivity", "Failed to send ad request message to FullscreenAdService", e2);
                }
                dismiss();
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        if (this.aiz.compareAndSet(true, false) && C1820x.m10022Fn()) {
            this.logger.m10033f("AppLovinFullscreenActivity", "FullscreenAdService disconnected from " + componentName);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismiss() {
        AppLovinFullscreenActivity appLovinFullscreenActivity = this.aiy.get();
        if (appLovinFullscreenActivity != null) {
            if (C1820x.m10022Fn()) {
                this.logger.m10033f("AppLovinFullscreenActivity", "Dismissing...");
            }
            appLovinFullscreenActivity.dismiss();
        } else if (C1820x.m10022Fn()) {
            this.logger.m10036i("AppLovinFullscreenActivity", "Unable to dismiss parent Activity");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6770a(EnumC1691b enumC1691b, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = JsonUtils.getString(jSONObject, AdColonyAdapterUtils.KEY_ZONE_ID, "");
            if (TextUtils.isEmpty(string)) {
                throw new IllegalStateException("No zone identifier found in ad response: " + jSONObject);
            }
            this.sdk.m9106BO().m8932b(new C1743r(jSONObject, C1693d.m8536cQ(string), enumC1691b, new AppLovinAdLoadListener() { // from class: com.applovin.impl.adview.activity.a.1
                @Override // com.applovin.sdk.AppLovinAdLoadListener
                public void adReceived(final AppLovinAd appLovinAd) {
                    final AppLovinFullscreenActivity appLovinFullscreenActivity = (AppLovinFullscreenActivity) ServiceConnectionC1483a.this.aiy.get();
                    if (appLovinFullscreenActivity != null) {
                        C1820x unused = ServiceConnectionC1483a.this.logger;
                        if (C1820x.m10022Fn()) {
                            ServiceConnectionC1483a.this.logger.m10033f("AppLovinFullscreenActivity", "Presenting ad...");
                        }
                        final a aVar = new a();
                        AbstractC1489a.m6793a((AbstractC1694e) appLovinAd, aVar, aVar, aVar, null, ServiceConnectionC1483a.this.sdk, appLovinFullscreenActivity, new AbstractC1489a.a() { // from class: com.applovin.impl.adview.activity.a.1.1
                            @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a.a
                            /* renamed from: a */
                            public void mo2206a(AbstractC1489a abstractC1489a) {
                                appLovinFullscreenActivity.setPresenter(abstractC1489a);
                                abstractC1489a.mo6818sA();
                            }

                            @Override // com.applovin.impl.adview.activity.p074b.AbstractC1489a.a
                            /* renamed from: a */
                            public void mo2207a(String str2, Throwable th) {
                                C1511q.m7061a((AbstractC1694e) appLovinAd, aVar, str2, th, appLovinFullscreenActivity);
                            }
                        });
                        return;
                    }
                    C1820x unused2 = ServiceConnectionC1483a.this.logger;
                    if (C1820x.m10022Fn()) {
                        ServiceConnectionC1483a.this.logger.m10036i("AppLovinFullscreenActivity", "Unable to present ad, parent activity has been GC'd - " + appLovinAd);
                    }
                }

                @Override // com.applovin.sdk.AppLovinAdLoadListener
                public void failedToReceiveAd(int i2) {
                    ServiceConnectionC1483a.this.dismiss();
                }
            }, this.sdk));
        } catch (JSONException e2) {
            if (C1820x.m10022Fn()) {
                this.logger.m10032c("AppLovinFullscreenActivity", "Unable to process ad: " + str, e2);
            }
            dismiss();
        }
    }

    /* renamed from: com.applovin.impl.adview.activity.a$b */
    private static class b extends Handler {
        private final WeakReference<ServiceConnectionC1483a> aiG;

        private b(ServiceConnectionC1483a serviceConnectionC1483a) {
            this.aiG = new WeakReference<>(serviceConnectionC1483a);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            ServiceConnectionC1483a serviceConnectionC1483a;
            if (message.what == FullscreenAdService.EnumC1482b.AD.getValue() && (serviceConnectionC1483a = this.aiG.get()) != null) {
                serviceConnectionC1483a.m6770a(EnumC1691b.m8518gB(message.getData().getInt(FullscreenAdService.DATA_KEY_AD_SOURCE)), message.getData().getString(FullscreenAdService.DATA_KEY_RAW_FULL_AD_RESPONSE));
            } else {
                super.handleMessage(message);
            }
        }
    }

    /* renamed from: com.applovin.impl.adview.activity.a$a */
    private class a implements AppLovinAdClickListener, AppLovinAdDisplayListener, AppLovinAdVideoPlaybackListener {
        private a() {
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adDisplayed(AppLovinAd appLovinAd) {
            m6779a(FullscreenAdService.EnumC1482b.AD_DISPLAYED);
        }

        @Override // com.applovin.sdk.AppLovinAdDisplayListener
        public void adHidden(AppLovinAd appLovinAd) {
            m6779a(FullscreenAdService.EnumC1482b.AD_HIDDEN);
        }

        @Override // com.applovin.sdk.AppLovinAdClickListener
        public void adClicked(AppLovinAd appLovinAd) {
            m6779a(FullscreenAdService.EnumC1482b.AD_CLICKED);
        }

        @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
        public void videoPlaybackBegan(AppLovinAd appLovinAd) {
            m6779a(FullscreenAdService.EnumC1482b.AD_VIDEO_STARTED);
        }

        @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
        public void videoPlaybackEnded(AppLovinAd appLovinAd, double d2, boolean z) {
            Bundle bundle = new Bundle();
            bundle.putDouble("percent_viewed", d2);
            bundle.putBoolean("fully_watched", z);
            m6778a(bundle, FullscreenAdService.EnumC1482b.AD_VIDEO_ENDED);
        }

        /* renamed from: a */
        private void m6779a(FullscreenAdService.EnumC1482b enumC1482b) {
            m6778a(null, enumC1482b);
        }

        /* renamed from: a */
        private void m6778a(Bundle bundle, FullscreenAdService.EnumC1482b enumC1482b) {
            Message obtain = Message.obtain((Handler) null, enumC1482b.getValue());
            if (bundle != null) {
                obtain.setData(bundle);
            }
            try {
                ServiceConnectionC1483a.this.aiA.send(obtain);
            } catch (RemoteException e2) {
                C1820x unused = ServiceConnectionC1483a.this.logger;
                if (C1820x.m10022Fn()) {
                    ServiceConnectionC1483a.this.logger.m10032c("AppLovinFullscreenActivity", "Failed to forward callback (" + enumC1482b.getValue() + ")", e2);
                }
            }
        }
    }
}
