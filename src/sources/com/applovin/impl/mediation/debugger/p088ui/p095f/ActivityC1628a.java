package com.applovin.impl.mediation.debugger.p088ui.p095f;

import android.os.Bundle;
import android.text.SpannedString;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.core.view.ViewCompat;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.impl.mediation.debugger.p083b.p084a.C1594c;
import com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a;
import com.applovin.impl.mediation.debugger.p088ui.p090b.p091a.C1614a;
import com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1619a;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1623e;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.C1872R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.applovin.impl.mediation.debugger.ui.f.a */
/* loaded from: classes.dex */
public class ActivityC1628a extends AbstractActivityC1606a {
    private ListView akx;
    private List<C1621c> aqn;
    private List<C1621c> aqo;
    private AbstractViewOnClickListenerC1622d aqw;
    private List<C1594c> atC;
    private List<C1594c> atD;
    private C1760n sdk;

    /* renamed from: com.applovin.impl.mediation.debugger.ui.f.a$a */
    enum a {
        BIDDERS,
        WATERFALL,
        COUNT
    }

    public ActivityC1628a() {
        this.communicatorTopics.add("network_sdk_version_updated");
    }

    public void initialize(List<C1594c> list, List<C1594c> list2, final C1760n c1760n) {
        this.sdk = c1760n;
        this.atC = list;
        this.atD = list2;
        this.aqn = m8057B(list);
        this.aqo = m8057B(list2);
        AbstractViewOnClickListenerC1622d abstractViewOnClickListenerC1622d = new AbstractViewOnClickListenerC1622d(this) { // from class: com.applovin.impl.mediation.debugger.ui.f.a.1
            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: xa */
            protected C1621c mo8038xa() {
                return new C1621c.a(C1621c.b.SECTION_CENTERED).m8021bO("Select a network to load ads using your MAX ad unit configuration. Once enabled, this functionality will reset on the next app session.").m8029wX();
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: tM */
            protected int mo6758tM() {
                return a.COUNT.ordinal();
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: gg */
            protected int mo6752gg(int i2) {
                return i2 == a.BIDDERS.ordinal() ? ActivityC1628a.this.aqn.size() : ActivityC1628a.this.aqo.size();
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: gh */
            protected C1621c mo6753gh(int i2) {
                if (i2 == a.BIDDERS.ordinal()) {
                    return new C1623e("BIDDERS");
                }
                return new C1623e("WATERFALL");
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: gi */
            protected List<C1621c> mo6754gi(int i2) {
                return i2 == a.BIDDERS.ordinal() ? ActivityC1628a.this.aqn : ActivityC1628a.this.aqo;
            }
        };
        this.aqw = abstractViewOnClickListenerC1622d;
        abstractViewOnClickListenerC1622d.m8035a(new AbstractViewOnClickListenerC1622d.a() { // from class: com.applovin.impl.mediation.debugger.ui.f.a$$ExternalSyntheticLambda0
            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d.a
            public final void onClick(C1619a c1619a, C1621c c1621c) {
                ActivityC1628a.this.m8059a(c1760n, c1619a, c1621c);
            }
        });
        this.aqw.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m8059a(C1760n c1760n, C1619a c1619a, C1621c c1621c) {
        List<String> m7795uO = m8060b(c1619a).m7795uO();
        if (m7795uO.equals(c1760n.m9133CE().m8092xk())) {
            c1760n.m9133CE().m8088C(null);
        } else {
            c1760n.m9133CE().m8088C(m7795uO);
        }
        this.aqw.notifyDataSetChanged();
    }

    /* renamed from: B */
    private List<C1621c> m8057B(List<C1594c> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (final C1594c c1594c : list) {
            arrayList.add(new C1614a(c1594c.m7796uP(), this) { // from class: com.applovin.impl.mediation.debugger.ui.f.a.2
                @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c
                /* renamed from: wU */
                public SpannedString mo8014wU() {
                    return StringUtils.createSpannedString(c1594c.getDisplayName(), isEnabled() ? ViewCompat.MEASURED_STATE_MASK : -7829368, 18, 1);
                }

                @Override // com.applovin.impl.mediation.debugger.p088ui.p090b.p091a.C1614a, com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c
                /* renamed from: tO */
                public int mo6749tO() {
                    if (ActivityC1628a.this.sdk.m9133CE().m8092xk() == null || !ActivityC1628a.this.sdk.m9133CE().m8092xk().equals(c1594c.m7795uO())) {
                        return 0;
                    }
                    return C1872R.drawable.applovin_ic_check_mark_borderless;
                }

                @Override // com.applovin.impl.mediation.debugger.p088ui.p090b.p091a.C1614a, com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c
                /* renamed from: tP */
                public int mo6750tP() {
                    if (ActivityC1628a.this.sdk.m9133CE().m8092xk() == null || !ActivityC1628a.this.sdk.m9133CE().m8092xk().equals(c1594c.m7795uO())) {
                        return super.mo6750tP();
                    }
                    return -16776961;
                }
            });
        }
        return arrayList;
    }

    /* renamed from: b */
    private C1594c m8060b(C1619a c1619a) {
        if (c1619a.m8003wP() == a.BIDDERS.ordinal()) {
            return this.atC.get(c1619a.m8004wQ());
        }
        return this.atD.get(c1619a.m8004wQ());
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("Select Live Network");
        setContentView(C1872R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(C1872R.id.listView);
        this.akx = listView;
        listView.setAdapter((ListAdapter) this.aqw);
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a
    protected C1760n getSdk() {
        return this.sdk;
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a, com.applovin.communicator.AppLovinCommunicatorSubscriber
    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        this.aqn = m8057B(this.atC);
        this.aqo = m8057B(this.atD);
        this.aqw.m8037wZ();
    }
}
