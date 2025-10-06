package com.applovin.impl.mediation.debugger.c;

import android.net.Uri;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.applovin.impl.mediation.debugger.a;
import com.applovin.impl.sdk.e.d;
import com.applovin.impl.sdk.e.w;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.x;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public class a extends d {
    private String anT;
    private final InterfaceC0069a apN;
    private final String apO;

    /* renamed from: com.applovin.impl.mediation.debugger.c.a$a, reason: collision with other inner class name */
    public interface InterfaceC0069a {
        void a(a.b bVar, String str);

        void t(String str, String str2);
    }

    public a(n nVar, String str, InterfaceC0069a interfaceC0069a) {
        super("TaskFetchAppAdsContent", nVar);
        this.apO = str;
        this.apN = interfaceC0069a;
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList = new ArrayList(Arrays.asList(Uri.parse(this.apO).getAuthority().split("\\.")));
        if (arrayList.size() > 0) {
            String str = (String) arrayList.get(0);
            if ("www".equals(str) || ApsMetricsDataMap.APSMETRICS_FIELD_METRICS.equals(str)) {
                arrayList.remove(0);
            }
        }
        String join = TextUtils.join(".", arrayList);
        Uri build = new Uri.Builder().scheme("https").authority(join).appendPath("app-ads.txt").build();
        com.applovin.impl.sdk.network.c Ig = com.applovin.impl.sdk.network.c.D(this.sdk).cX("GET").cW(build.toString()).cY(new Uri.Builder().scheme("http").authority(join).appendPath("app-ads.txt").build().toString()).ad("").aS(false).Ig();
        this.anT = build.toString();
        x xVar = this.logger;
        if (x.Fn()) {
            this.logger.f(this.tag, "Looking up app-ads.txt at " + this.anT);
        }
        this.sdk.BO().b(new w<String>(Ig, this.sdk) { // from class: com.applovin.impl.mediation.debugger.c.a.1
            @Override // com.applovin.impl.sdk.e.w, com.applovin.impl.sdk.network.b.d
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public void d(String str2, int i2) {
                if (TextUtils.isEmpty(str2)) {
                    x xVar2 = this.logger;
                    if (x.Fn()) {
                        this.logger.i(this.tag, "No app-ads.txt found");
                    }
                    a.this.apN.a(a.b.APPADSTXT_NOT_FOUND, a.this.anT);
                    return;
                }
                x xVar3 = this.logger;
                if (x.Fn()) {
                    this.logger.f(this.tag, "Found app-ads.txt");
                }
                a.this.apN.t(str2, a.this.anT);
            }

            @Override // com.applovin.impl.sdk.e.w, com.applovin.impl.sdk.network.b.d
            public void a(int i2, String str2, String str3) {
                x xVar2 = this.logger;
                if (x.Fn()) {
                    this.logger.i(this.tag, "Unable to fetch app-ads.txt due to: " + str2 + ", and received error code: " + i2);
                }
                a.this.apN.a(a.b.APPADSTXT_NOT_FOUND, a.this.anT);
            }
        });
    }
}
