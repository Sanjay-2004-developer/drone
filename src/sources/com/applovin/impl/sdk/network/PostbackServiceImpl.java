package com.applovin.impl.sdk.network;

import androidx.core.app.NotificationCompat;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.EventServiceImpl;
import com.applovin.impl.sdk.p105e.C1735j;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.sdk.AppLovinPostbackListener;
import com.applovin.sdk.AppLovinPostbackService;
import java.util.Map;

/* loaded from: classes.dex */
public class PostbackServiceImpl implements AppLovinPostbackService {
    private final C1760n sdk;

    public String toString() {
        return "PostbackService{}";
    }

    public PostbackServiceImpl(C1760n c1760n) {
        this.sdk = c1760n;
    }

    @Override // com.applovin.sdk.AppLovinPostbackService
    public void dispatchPostbackAsync(String str, AppLovinPostbackListener appLovinPostbackListener) {
        dispatchPostbackRequest(C1783i.m9380E(this.sdk).mo9259cW(str).mo9255aS(false).mo9249Ig(), appLovinPostbackListener);
    }

    public void dispatchPostbackRequest(C1783i c1783i, AppLovinPostbackListener appLovinPostbackListener) {
        dispatchPostbackRequest(c1783i, C1742q.b.POSTBACKS, appLovinPostbackListener);
    }

    public void dispatchPostbackRequest(C1783i c1783i, C1742q.b bVar, AppLovinPostbackListener appLovinPostbackListener) {
        C1735j c1735j = new C1735j(c1783i, bVar, this.sdk, appLovinPostbackListener);
        c1735j.m8832bf(m9198a(c1783i));
        this.sdk.m9106BO().m8929a(c1735j, bVar);
    }

    /* renamed from: a */
    private boolean m9198a(C1783i c1783i) {
        Map<String, String> HR = c1783i.m9229HR();
        if (HR == null) {
            return false;
        }
        String str = HR.get(NotificationCompat.CATEGORY_EVENT);
        if ("postinstall".equals(str)) {
            str = HR.get("sub_event");
        }
        return EventServiceImpl.ALLOW_PRE_INIT_EVENT_TYPES.contains(str);
    }
}
