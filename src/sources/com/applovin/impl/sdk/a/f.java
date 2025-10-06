package com.applovin.impl.sdk.a;

import android.content.Context;
import android.util.Log;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.sdk.e.ab;
import com.applovin.impl.sdk.e.q;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.x;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import com.iab.omid.library.applovin.Omid;
import com.iab.omid.library.applovin.ScriptInjector;
import com.iab.omid.library.applovin.adsession.Partner;
import com.ironsource.sdk.constants.a;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* loaded from: classes.dex */
public class f {
    private final Context E = n.getApplicationContext();
    private String aIE;
    private final n sdk;

    public f(n nVar) {
        this.sdk = nVar;
    }

    public void uB() {
        if (((Boolean) this.sdk.a(com.applovin.impl.sdk.c.b.aKQ)).booleanValue()) {
            this.sdk.BN();
            if (x.Fn()) {
                this.sdk.BN().f("OpenMeasurementService", "Initializing Open Measurement SDK v" + getSdkVersion() + APSSharedUtil.TRUNCATE_SEPARATOR);
            }
            AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.sdk.a.f$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    f.this.IW();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void IW() {
        long currentTimeMillis = System.currentTimeMillis();
        Omid.activate(this.E);
        this.sdk.BN();
        if (x.Fn()) {
            x BN = this.sdk.BN();
            StringBuilder sb = new StringBuilder("Init ");
            sb.append(isInitialized() ? "succeeded" : a.h.t);
            sb.append(" and took ");
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            sb.append("ms");
            BN.f("OpenMeasurementService", sb.toString());
        }
        IU();
    }

    public boolean isInitialized() {
        return Omid.isActive();
    }

    public String getSdkVersion() {
        return Omid.getVersion();
    }

    public Partner getPartner() {
        return Partner.createPartner((String) this.sdk.a(com.applovin.impl.sdk.c.b.aKR), AppLovinSdk.VERSION);
    }

    public String IT() {
        return this.aIE;
    }

    private void IU() {
        this.sdk.BO().a(new ab(this.sdk, "OpenMeasurementService", new Runnable() { // from class: com.applovin.impl.sdk.a.f$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                f.this.IV();
            }
        }), q.b.BACKGROUND);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void IV() {
        if (this.aIE != null) {
            return;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.E.getResources().openRawResource(R.raw.omsdk_v_1_0)));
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
            this.sdk.BN();
            if (x.Fn()) {
                this.sdk.BN().c("OpenMeasurementService", "Failed to retrieve resource omsdk_v_1_0.js", th3);
            }
        }
    }

    public String dl(String str) {
        try {
            return ScriptInjector.injectScriptContentIntoHtml(this.aIE, str);
        } catch (Throwable th) {
            this.sdk.BN();
            if (x.Fn()) {
                this.sdk.BN().c("OpenMeasurementService", "Failed to inject JavaScript SDK into HTML", th);
            }
            return str;
        }
    }
}
