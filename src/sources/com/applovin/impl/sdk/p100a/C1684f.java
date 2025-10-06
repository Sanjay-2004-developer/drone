package com.applovin.impl.sdk.p100a;

import android.content.Context;
import android.util.Log;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.p105e.C1724ab;
import com.applovin.impl.sdk.p105e.C1742q;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.C1872R;
import com.iab.omid.library.applovin.Omid;
import com.iab.omid.library.applovin.ScriptInjector;
import com.iab.omid.library.applovin.adsession.Partner;
import com.ironsource.sdk.constants.C7198a;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* renamed from: com.applovin.impl.sdk.a.f */
/* loaded from: classes.dex */
public class C1684f {

    /* renamed from: E */
    private final Context f5609E = C1760n.getApplicationContext();
    private String aIE;
    private final C1760n sdk;

    public C1684f(C1760n c1760n) {
        this.sdk = c1760n;
    }

    /* renamed from: uB */
    public void m8449uB() {
        if (((Boolean) this.sdk.m9165a(C1709b.aKQ)).booleanValue()) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10033f("OpenMeasurementService", "Initializing Open Measurement SDK v" + getSdkVersion() + APSSharedUtil.TRUNCATE_SEPARATOR);
            }
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.a.f$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    C1684f.this.m8446IW();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: IW */
    public /* synthetic */ void m8446IW() {
        long currentTimeMillis = System.currentTimeMillis();
        Omid.activate(this.f5609E);
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            C1820x m9105BN = this.sdk.m9105BN();
            StringBuilder sb = new StringBuilder("Init ");
            sb.append(isInitialized() ? "succeeded" : C7198a.h.f17621t);
            sb.append(" and took ");
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            sb.append("ms");
            m9105BN.m10033f("OpenMeasurementService", sb.toString());
        }
        m8444IU();
    }

    public boolean isInitialized() {
        return Omid.isActive();
    }

    public String getSdkVersion() {
        return Omid.getVersion();
    }

    public Partner getPartner() {
        return Partner.createPartner((String) this.sdk.m9165a(C1709b.aKR), AppLovinSdk.VERSION);
    }

    /* renamed from: IT */
    public String m8447IT() {
        return this.aIE;
    }

    /* renamed from: IU */
    private void m8444IU() {
        this.sdk.m9106BO().m8929a(new C1724ab(this.sdk, "OpenMeasurementService", new Runnable() { // from class: com.applovin.impl.sdk.a.f$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                C1684f.this.m8445IV();
            }
        }), C1742q.b.BACKGROUND);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: IV */
    public /* synthetic */ void m8445IV() {
        if (this.aIE != null) {
            return;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f5609E.getResources().openRawResource(C1872R.raw.omsdk_v_1_0)));
            try {
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine != null) {
                            sb.append(readLine);
                        } else {
                            this.aIE = sb.toString();
                            bufferedReader.close();
                            return;
                        }
                    }
                } catch (Throwable th) {
                    try {
                        Log.e("OpenMeasurementService", "Failed to load JavaScript Open Measurement SDK", th);
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e2) {
                            Log.e("OpenMeasurementService", "Failed to close the BufferReader for reading JavaScript Open Measurement SDK", e2);
                        }
                        throw th2;
                    }
                }
            } catch (IOException e3) {
                Log.e("OpenMeasurementService", "Failed to close the BufferReader for reading JavaScript Open Measurement SDK", e3);
            }
        } catch (Throwable th3) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10032c("OpenMeasurementService", "Failed to retrieve resource omsdk_v_1_0.js", th3);
            }
        }
    }

    /* renamed from: dl */
    public String m8448dl(String str) {
        try {
            return ScriptInjector.injectScriptContentIntoHtml(this.aIE, str);
        } catch (Throwable th) {
            this.sdk.m9105BN();
            if (C1820x.m10022Fn()) {
                this.sdk.m9105BN().m10032c("OpenMeasurementService", "Failed to inject JavaScript SDK into HTML", th);
            }
            return str;
        }
    }
}
