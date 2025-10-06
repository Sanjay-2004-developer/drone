package com.applovin.impl.mediation.debugger.p088ui.testmode;

import android.os.Bundle;
import android.text.SpannedString;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.core.view.ViewCompat;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.impl.mediation.debugger.p083b.p086c.C1601b;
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
import java.util.Collections;
import java.util.List;

/* renamed from: com.applovin.impl.mediation.debugger.ui.testmode.b */
/* loaded from: classes.dex */
public class ActivityC1632b extends AbstractActivityC1606a {
    private ListView akx;
    private AbstractViewOnClickListenerC1622d aqw;
    private List<C1601b> are;
    private List<C1621c> auk;
    private C1760n sdk;

    public ActivityC1632b() {
        this.communicatorTopics.add("network_sdk_version_updated");
    }

    public void initialize(final List<C1601b> list, final C1760n c1760n) {
        this.sdk = c1760n;
        this.are = list;
        this.auk = m8083B(list);
        AbstractViewOnClickListenerC1622d abstractViewOnClickListenerC1622d = new AbstractViewOnClickListenerC1622d(this) { // from class: com.applovin.impl.mediation.debugger.ui.testmode.b.1
            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: tM */
            protected int mo6758tM() {
                return 1;
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: xa */
            protected C1621c mo8038xa() {
                return new C1621c.a(C1621c.b.SECTION_CENTERED).m8021bO("Select a network to load test ads using your MAX ad unit configuration. Once enabled, this functionality will reset on the next app session.").m8029wX();
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: gg */
            protected int mo6752gg(int i2) {
                return list.size();
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: gh */
            protected C1621c mo6753gh(int i2) {
                return new C1623e("TEST MODE NETWORKS");
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: gi */
            protected List<C1621c> mo6754gi(int i2) {
                return ActivityC1632b.this.auk;
            }
        };
        this.aqw = abstractViewOnClickListenerC1622d;
        abstractViewOnClickListenerC1622d.m8035a(new AbstractViewOnClickListenerC1622d.a() { // from class: com.applovin.impl.mediation.debugger.ui.testmode.b.2
            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d.a
            public void onClick(C1619a c1619a, C1621c c1621c) {
                List<String> singletonList = Collections.singletonList(((C1601b) list.get(c1619a.m8004wQ())).getName());
                if (singletonList.equals(c1760n.m9133CE().m8092xk())) {
                    c1760n.m9133CE().m8088C(null);
                } else {
                    c1760n.m9133CE().m8088C(singletonList);
                }
                ActivityC1632b.this.aqw.notifyDataSetChanged();
            }
        });
        this.aqw.notifyDataSetChanged();
    }

    /* renamed from: B */
    private List<C1621c> m8083B(List<C1601b> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (final C1601b c1601b : list) {
            arrayList.add(new C1614a(c1601b, this) { // from class: com.applovin.impl.mediation.debugger.ui.testmode.b.3
                @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c
                /* renamed from: wU */
                public SpannedString mo8014wU() {
                    return StringUtils.createSpannedString(c1601b.getDisplayName(), isEnabled() ? ViewCompat.MEASURED_STATE_MASK : -7829368, 18, 1);
                }

                @Override // com.applovin.impl.mediation.debugger.p088ui.p090b.p091a.C1614a, com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c
                /* renamed from: tO */
                public int mo6749tO() {
                    if (Collections.singletonList(c1601b.getName()).equals(ActivityC1632b.this.sdk.m9133CE().m8092xk())) {
                        return C1872R.drawable.applovin_ic_check_mark_borderless;
                    }
                    return 0;
                }

                @Override // com.applovin.impl.mediation.debugger.p088ui.p090b.p091a.C1614a, com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c
                /* renamed from: tP */
                public int mo6750tP() {
                    if (Collections.singletonList(c1601b.getName()).equals(ActivityC1632b.this.sdk.m9133CE().m8092xk())) {
                        return -16776961;
                    }
                    return super.mo6750tP();
                }
            });
        }
        return arrayList;
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("Select Test Mode Network");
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
        this.auk = m8083B(this.are);
        this.aqw.notifyDataSetChanged();
    }
}
