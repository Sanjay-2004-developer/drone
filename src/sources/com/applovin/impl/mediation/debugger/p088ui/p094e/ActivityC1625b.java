package com.applovin.impl.mediation.debugger.p088ui.p094e;

import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a;
import com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1623e;
import com.applovin.impl.privacy.p099b.C1658c;
import com.applovin.impl.privacy.p099b.C1659d;
import com.applovin.impl.sdk.C1760n;
import com.applovin.sdk.AppLovinPrivacySettings;
import com.applovin.sdk.C1872R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.applovin.impl.mediation.debugger.ui.e.b */
/* loaded from: classes.dex */
public class ActivityC1625b extends AbstractActivityC1606a {
    private AbstractViewOnClickListenerC1622d aqw;
    private C1760n sdk;

    /* renamed from: com.applovin.impl.mediation.debugger.ui.e.b$a */
    private enum a {
        TC_NETWORKS,
        AC_NETWORKS
    }

    public void initialize(C1760n c1760n) {
        this.sdk = c1760n;
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        final boolean m8348ct = C1659d.m8348ct(c1760n.m9150Cm().m8334At());
        if (!m8348ct) {
            arrayList2.add(m8041b("Has User Consent", AppLovinPrivacySettings.hasUserConsent(this)));
        }
        for (C1658c c1658c : c1760n.m9150Cm().m8335Au()) {
            Boolean m8341Ay = c1658c.m8341Ay();
            if (m8341Ay != null) {
                if (c1658c.m8338Av() == C1658c.a.TCF_VENDOR) {
                    arrayList.add(m8041b(c1658c.getDisplayName(), m8341Ay.booleanValue()));
                } else if (c1658c.m8338Av() == C1658c.a.ATP_NETWORK) {
                    arrayList2.add(m8041b(c1658c.getDisplayName(), m8341Ay.booleanValue()));
                }
            } else if (m8348ct && c1658c.m8338Av() == C1658c.a.ATP_NETWORK) {
                arrayList2.add(m8041b(c1658c.getDisplayName(), AppLovinPrivacySettings.hasUserConsent(this)));
            }
        }
        AbstractViewOnClickListenerC1622d abstractViewOnClickListenerC1622d = new AbstractViewOnClickListenerC1622d(this) { // from class: com.applovin.impl.mediation.debugger.ui.e.b.1
            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: tM */
            protected int mo6758tM() {
                return a.values().length;
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: gg */
            protected int mo6752gg(int i2) {
                if (i2 == a.TC_NETWORKS.ordinal()) {
                    return arrayList.size();
                }
                return arrayList2.size();
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: gh */
            protected C1621c mo6753gh(int i2) {
                if (i2 == a.TC_NETWORKS.ordinal()) {
                    return new C1623e("TCF VENDORS (TC STRING)");
                }
                return new C1623e(m8348ct ? "ATP NETWORKS (AC STRING)" : "APPLOVIN PRIVACY SETTING");
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: gi */
            protected List<C1621c> mo6754gi(int i2) {
                if (i2 == a.TC_NETWORKS.ordinal()) {
                    return arrayList;
                }
                return arrayList2;
            }
        };
        this.aqw = abstractViewOnClickListenerC1622d;
        abstractViewOnClickListenerC1622d.notifyDataSetChanged();
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a
    protected C1760n getSdk() {
        return this.sdk;
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1872R.layout.mediation_debugger_list_view);
        setTitle("Network Consent Statuses");
        ((ListView) findViewById(C1872R.id.listView)).setAdapter((ListAdapter) this.aqw);
    }

    /* renamed from: b */
    private C1621c m8041b(String str, boolean z) {
        return C1621c.m8010wW().m8021bO(str).m8022bP(String.valueOf(z)).m8029wX();
    }
}
