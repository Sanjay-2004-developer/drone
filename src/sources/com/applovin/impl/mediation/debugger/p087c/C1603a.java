package com.applovin.impl.mediation.debugger.p087c;

import android.net.Uri;
import android.text.TextUtils;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.applovin.impl.mediation.debugger.C1588a;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.network.C1777c;
import com.applovin.impl.sdk.p105e.AbstractC1748w;
import com.applovin.impl.sdk.p105e.AbstractRunnableC1729d;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: com.applovin.impl.mediation.debugger.c.a */
/* loaded from: classes.dex */
public class C1603a extends AbstractRunnableC1729d {
    private String anT;
    private final a apN;
    private final String apO;

    /* renamed from: com.applovin.impl.mediation.debugger.c.a$a */
    public interface a {
        /* renamed from: a */
        void mo7751a(C1588a.b bVar, String str);

        /* renamed from: t */
        void mo7753t(String str, String str2);
    }

    public C1603a(C1760n c1760n, String str, a aVar) {
        super("TaskFetchAppAdsContent", c1760n);
        this.apO = str;
        this.apN = aVar;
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
        C1777c mo9249Ig = C1777c.m9227D(this.sdk).mo9260cX("GET").mo9259cW(build.toString()).mo9261cY(new Uri.Builder().scheme("http").authority(join).appendPath("app-ads.txt").build().toString()).mo9258ad("").mo9255aS(false).mo9249Ig();
        this.anT = build.toString();
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Looking up app-ads.txt at " + this.anT);
        }
        this.sdk.m9106BO().m8932b(new AbstractC1748w<String>(mo9249Ig, this.sdk) { // from class: com.applovin.impl.mediation.debugger.c.a.1
            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public void mo7545d(String str2, int i2) {
                if (TextUtils.isEmpty(str2)) {
                    C1820x c1820x2 = this.logger;
                    if (C1820x.m10022Fn()) {
                        this.logger.m10036i(this.tag, "No app-ads.txt found");
                    }
                    C1603a.this.apN.mo7751a(C1588a.b.APPADSTXT_NOT_FOUND, C1603a.this.anT);
                    return;
                }
                C1820x c1820x3 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10033f(this.tag, "Found app-ads.txt");
                }
                C1603a.this.apN.mo7753t(str2, C1603a.this.anT);
            }

            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo7542a(int i2, String str2, String str3) {
                C1820x c1820x2 = this.logger;
                if (C1820x.m10022Fn()) {
                    this.logger.m10036i(this.tag, "Unable to fetch app-ads.txt due to: " + str2 + ", and received error code: " + i2);
                }
                C1603a.this.apN.mo7751a(C1588a.b.APPADSTXT_NOT_FOUND, C1603a.this.anT);
            }
        });
    }
}
