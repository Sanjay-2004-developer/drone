package com.applovin.impl.sdk.p105e;

import android.text.TextUtils;
import com.applovin.impl.adview.C1498d;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.network.C1783i;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.impl.sdk.utils.C1800i;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinErrorCodes;
import com.applovin.sdk.AppLovinPostbackListener;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.e.j */
/* loaded from: classes.dex */
public class C1735j extends AbstractRunnableC1729d {
    private final C1783i aTZ;
    private final AppLovinPostbackListener aUa;
    private final C1742q.b aUb;

    public C1735j(C1783i c1783i, C1742q.b bVar, C1760n c1760n, AppLovinPostbackListener appLovinPostbackListener) {
        super("TaskDispatchPostback", c1760n);
        if (c1783i == null) {
            throw new IllegalArgumentException("No request specified");
        }
        this.aTZ = c1783i;
        this.aUa = appLovinPostbackListener;
        this.aUb = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!StringUtils.isValidString(this.aTZ.m9248zL())) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                this.logger.m10034g(this.tag, "Requested URL is not valid; nothing to do...");
            }
            AppLovinPostbackListener appLovinPostbackListener = this.aUa;
            if (appLovinPostbackListener != null) {
                appLovinPostbackListener.onPostbackFailure(this.aTZ.m9248zL(), AppLovinErrorCodes.INVALID_URL);
                return;
            }
            return;
        }
        if (this.aTZ.m9382Ix()) {
            AppLovinPostbackListener appLovinPostbackListener2 = new AppLovinPostbackListener() { // from class: com.applovin.impl.sdk.e.j.1
                @Override // com.applovin.sdk.AppLovinPostbackListener
                public void onPostbackSuccess(String str) {
                    if (C1735j.this.aUa != null) {
                        C1735j.this.aUa.onPostbackSuccess(C1735j.this.aTZ.m9248zL());
                    }
                }

                @Override // com.applovin.sdk.AppLovinPostbackListener
                public void onPostbackFailure(String str, int i2) {
                    C1735j.this.m8888KC();
                }
            };
            if (((Boolean) getSdk().m9165a(C1709b.aQL)).booleanValue()) {
                getSdk().m9144Cg().m8646a(this.aTZ, appLovinPostbackListener2);
                return;
            } else {
                C1498d.m6985a(this.aTZ, getSdk(), appLovinPostbackListener2);
                return;
            }
        }
        m8888KC();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: KC */
    public void m8888KC() {
        AbstractC1748w<Object> abstractC1748w = new AbstractC1748w<Object>(this.aTZ, getSdk()) { // from class: com.applovin.impl.sdk.e.j.2
            final String aHr;

            {
                this.aHr = C1735j.this.aTZ.m9248zL();
            }

            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: d */
            public void mo7545d(Object obj, int i2) {
                if (obj instanceof String) {
                    for (String str : this.sdk.m9178b(C1709b.aLr)) {
                        if (str.startsWith(str)) {
                            String str2 = (String) obj;
                            if (TextUtils.isEmpty(str2)) {
                                continue;
                            } else {
                                try {
                                    JSONObject jSONObject = new JSONObject(str2);
                                    C1800i.m9693j(jSONObject, this.sdk);
                                    C1800i.m9692i(jSONObject, this.sdk);
                                    C1800i.m9694k(jSONObject, this.sdk);
                                    break;
                                } catch (JSONException unused) {
                                }
                            }
                        }
                    }
                }
                if (C1735j.this.aUa != null) {
                    C1735j.this.aUa.onPostbackSuccess(this.aHr);
                }
                if (C1735j.this.aTZ.m9381IG()) {
                    this.sdk.m9145Ch().m9022a(C1735j.this.aTZ.m9383Iy(), this.aHr, i2, obj, null, true);
                }
            }

            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a */
            public void mo7542a(int i2, String str, Object obj) {
                C1820x c1820x = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i(this.tag, "Failed to dispatch postback. Error code: " + i2 + " URL: " + this.aHr);
                }
                if (C1735j.this.aUa != null) {
                    C1735j.this.aUa.onPostbackFailure(this.aHr, i2);
                }
                if (C1735j.this.aTZ.m9381IG()) {
                    this.sdk.m9145Ch().m9022a(C1735j.this.aTZ.m9383Iy(), this.aHr, i2, obj, str, false);
                }
            }
        };
        abstractC1748w.m8956a(this.aUb);
        getSdk().m9106BO().m8932b(abstractC1748w);
    }
}
