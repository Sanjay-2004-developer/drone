package com.applovin.impl.adview.activity;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.adview.C1511q;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;
import com.applovin.impl.sdk.utils.AbstractC1812u;
import com.applovin.impl.sdk.utils.C1804m;

/* loaded from: classes.dex */
public class FullscreenAdService extends Service {
    public static final String DATA_KEY_AD_SOURCE = "ad_source";
    public static final String DATA_KEY_RAW_FULL_AD_RESPONSE = "raw_full_ad_response";
    private static final String TAG = "FullscreenAdService";

    /* renamed from: com.applovin.impl.adview.activity.FullscreenAdService$b */
    public enum EnumC1482b {
        AD(0),
        AD_DISPLAYED(1),
        AD_CLICKED(2),
        AD_VIDEO_STARTED(3),
        AD_VIDEO_ENDED(4),
        AD_HIDDEN(5);

        private final int ahF;

        EnumC1482b(int i2) {
            this.ahF = i2;
        }

        public int getValue() {
            return this.ahF;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return new Messenger(new HandlerC1481a()).getBinder();
    }

    /* renamed from: com.applovin.impl.adview.activity.FullscreenAdService$a */
    private static class HandlerC1481a extends Handler {
        private HandlerC1481a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                C1511q c1511q = AppLovinFullscreenActivity.parentInterstitialWrapper;
                if (c1511q == null) {
                    if (AbstractC1812u.m9966gY(1)) {
                        throw new RuntimeException("parentWrapper is null for " + message.what);
                    }
                    super.handleMessage(message);
                    return;
                }
                AbstractC1694e currentAd = c1511q.getCurrentAd();
                if (message.what == EnumC1482b.AD.getValue()) {
                    Bundle bundle = new Bundle();
                    bundle.putString(FullscreenAdService.DATA_KEY_RAW_FULL_AD_RESPONSE, currentAd.getRawFullResponse());
                    bundle.putInt(FullscreenAdService.DATA_KEY_AD_SOURCE, currentAd.getSource().getValue());
                    Message obtain = Message.obtain((Handler) null, EnumC1482b.AD.getValue());
                    obtain.setData(bundle);
                    try {
                        message.replyTo.send(obtain);
                        return;
                    } catch (RemoteException e2) {
                        C1820x.m10027e(FullscreenAdService.TAG, "Failed to respond to Fullscreen Activity in another process with ad", e2);
                        return;
                    }
                }
                if (message.what == EnumC1482b.AD_DISPLAYED.getValue()) {
                    C1804m.m9734a(c1511q.m7076rS(), currentAd);
                    return;
                }
                if (message.what == EnumC1482b.AD_CLICKED.getValue()) {
                    C1804m.m9733a(c1511q.m7078rU(), currentAd);
                    return;
                }
                if (message.what == EnumC1482b.AD_VIDEO_STARTED.getValue()) {
                    C1804m.m9738a(c1511q.m7077rT(), currentAd);
                    return;
                }
                if (message.what == EnumC1482b.AD_VIDEO_ENDED.getValue()) {
                    Bundle data = message.getData();
                    C1804m.m9739a(c1511q.m7077rT(), currentAd, data.getDouble("percent_viewed"), data.getBoolean("fully_watched"));
                    return;
                }
                if (message.what == EnumC1482b.AD_HIDDEN.getValue()) {
                    C1804m.m9762b(c1511q.m7076rS(), currentAd);
                } else {
                    super.handleMessage(message);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
