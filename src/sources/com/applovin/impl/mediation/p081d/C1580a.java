package com.applovin.impl.mediation.p081d;

import android.app.Activity;
import android.text.TextUtils;
import com.amazon.aps.shared.util.APSSharedUtil;
import com.applovin.impl.mediation.p077b.C1566f;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import com.applovin.impl.sdk.p105e.AbstractRunnableC1729d;
import com.applovin.sdk.AppLovinMediationProvider;
import java.util.List;

/* renamed from: com.applovin.impl.mediation.d.a */
/* loaded from: classes.dex */
public class C1580a extends AbstractRunnableC1729d {
    private final Activity ahM;
    private final List<C1566f> alZ;

    public C1580a(List<C1566f> list, Activity activity, C1760n c1760n) {
        super("TaskAutoInitAdapters", c1760n, true);
        this.alZ = list;
        this.ahM = activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.alZ.size() > 0) {
            C1820x c1820x = this.logger;
            if (C1820x.m10022Fn()) {
                C1820x c1820x2 = this.logger;
                String str = this.tag;
                StringBuilder sb = new StringBuilder("Auto-initing ");
                sb.append(this.alZ.size());
                sb.append(" adapters");
                sb.append(this.sdk.m9133CE().isEnabled() ? " in test mode" : "");
                sb.append(APSSharedUtil.TRUNCATE_SEPARATOR);
                c1820x2.m10033f(str, sb.toString());
            }
            if (TextUtils.isEmpty(this.sdk.getMediationProvider())) {
                this.sdk.setMediationProvider(AppLovinMediationProvider.MAX);
            } else if (!this.sdk.m9121Br()) {
                C1820x.m10024H("AppLovinSdk", "Auto-initing adapters for non-MAX mediation provider: " + this.sdk.getMediationProvider());
            }
            if (this.ahM == null) {
                C1820x.m10024H("AppLovinSdk", "\n**********\nAttempting to init 3rd-party SDKs without an Activity instance.\n**********\n");
            }
            for (final C1566f c1566f : this.alZ) {
                this.sdk.m9106BO().m8934h(new Runnable() { // from class: com.applovin.impl.mediation.d.a$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        C1580a.this.m7626d(c1566f);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m7626d(C1566f c1566f) {
        C1820x c1820x = this.logger;
        if (C1820x.m10022Fn()) {
            this.logger.m10033f(this.tag, "Auto-initing adapter: " + c1566f);
        }
        this.sdk.m9161Cx().m8096a(c1566f, this.ahM);
    }
}
