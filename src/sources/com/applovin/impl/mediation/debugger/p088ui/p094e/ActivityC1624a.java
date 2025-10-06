package com.applovin.impl.mediation.debugger.p088ui.p094e;

import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.core.view.ViewCompat;
import com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a;
import com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1623e;
import com.applovin.impl.sdk.C1760n;
import com.applovin.sdk.C1872R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: com.applovin.impl.mediation.debugger.ui.e.a */
/* loaded from: classes.dex */
public class ActivityC1624a extends AbstractActivityC1606a {
    private AbstractViewOnClickListenerC1622d aqw;
    private C1760n sdk;

    /* renamed from: com.applovin.impl.mediation.debugger.ui.e.a$a */
    private enum a {
        MISSING_TC_NETWORKS,
        MISSING_AC_NETWORKS,
        LISTED_TC_NETWORKS,
        LISTED_AC_NETWORKS,
        OTHER_NETWORKS
    }

    public void initialize(final Set<String> set, final Set<String> set2, final Set<String> set3, final Set<String> set4, final Set<String> set5, C1760n c1760n) {
        this.sdk = c1760n;
        AbstractViewOnClickListenerC1622d abstractViewOnClickListenerC1622d = new AbstractViewOnClickListenerC1622d(this) { // from class: com.applovin.impl.mediation.debugger.ui.e.a.1
            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: tM */
            protected int mo6758tM() {
                return a.values().length;
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: gg */
            protected int mo6752gg(int i2) {
                if (i2 == a.MISSING_TC_NETWORKS.ordinal()) {
                    return set.size();
                }
                if (i2 == a.MISSING_AC_NETWORKS.ordinal()) {
                    return set2.size();
                }
                if (i2 == a.LISTED_TC_NETWORKS.ordinal()) {
                    return set3.size();
                }
                if (i2 == a.LISTED_AC_NETWORKS.ordinal()) {
                    return set4.size();
                }
                return set5.size();
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: gh */
            protected C1621c mo6753gh(int i2) {
                if (i2 == a.MISSING_TC_NETWORKS.ordinal()) {
                    return new C1623e("MISSING TCF VENDORS (TC STRING)");
                }
                if (i2 == a.MISSING_AC_NETWORKS.ordinal()) {
                    return new C1623e("MISSING ATP NETWORKS (AC STRING)");
                }
                if (i2 == a.LISTED_TC_NETWORKS.ordinal()) {
                    return new C1623e("LISTED TCF VENDORS (TC STRING)");
                }
                if (i2 == a.LISTED_AC_NETWORKS.ordinal()) {
                    return new C1623e("LISTED ATP NETWORKS (AC STRING)");
                }
                return new C1623e("NON-CONFIGURABLE NETWORKS");
            }

            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d
            /* renamed from: gi */
            protected List<C1621c> mo6754gi(int i2) {
                Set set6;
                boolean z = true;
                if (i2 == a.MISSING_TC_NETWORKS.ordinal()) {
                    set6 = set;
                } else if (i2 == a.MISSING_AC_NETWORKS.ordinal()) {
                    set6 = set2;
                } else {
                    z = false;
                    if (i2 == a.LISTED_TC_NETWORKS.ordinal()) {
                        set6 = set3;
                    } else if (i2 == a.LISTED_AC_NETWORKS.ordinal()) {
                        set6 = set4;
                    } else {
                        set6 = set5;
                    }
                }
                ArrayList arrayList = new ArrayList(set6.size());
                Iterator it = set6.iterator();
                while (it.hasNext()) {
                    arrayList.add(ActivityC1624a.this.m8040b((String) it.next(), z));
                }
                return arrayList;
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
        setTitle("Configured CMP Networks");
        ((ListView) findViewById(C1872R.id.listView)).setAdapter((ListAdapter) this.aqw);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public C1621c m8040b(String str, boolean z) {
        return C1621c.m8010wW().m8021bO(str).m8026gl(z ? -65536 : ViewCompat.MEASURED_STATE_MASK).m8029wX();
    }
}
