package com.applovin.impl.p067a.p068a.p070b.p071a;

import android.R;
import android.app.Activity;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.applovin.creative.MaxCreativeDebuggerDisplayedAdActivity;
import com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1619a;
import com.applovin.impl.mediation.debugger.p088ui.p093d.C1621c;
import com.applovin.impl.p067a.p068a.p070b.p071a.C1477b;
import com.applovin.impl.sdk.C1678a;
import com.applovin.impl.sdk.utils.C1793b;
import com.applovin.sdk.C1872R;

/* renamed from: com.applovin.impl.a.a.b.a.a */
/* loaded from: classes.dex */
public class ActivityC1475a extends Activity {
    private C1477b akj;
    private FrameLayout akw;
    private ListView akx;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("MAX Creative Debugger");
        setContentView(C1872R.layout.mediation_debugger_list_view);
        this.akw = (FrameLayout) findViewById(R.id.content);
        this.akx = (ListView) findViewById(C1872R.id.listView);
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        C1477b c1477b = this.akj;
        if (c1477b == null) {
            finish();
            return;
        }
        this.akx.setAdapter((ListAdapter) c1477b);
        C1477b c1477b2 = this.akj;
        if (c1477b2 != null && !c1477b2.getSdk().m9152Co().isCreativeDebuggerEnabled()) {
            m6744gf(C1872R.string.applovin_creative_debugger_disabled_text);
            return;
        }
        C1477b c1477b3 = this.akj;
        if (c1477b3 == null || !c1477b3.m6756tK()) {
            return;
        }
        m6744gf(C1872R.string.applovin_creative_debugger_no_ads_text);
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        C1477b c1477b = this.akj;
        if (c1477b != null) {
            c1477b.m8035a(null);
            this.akj.m6755tJ();
        }
    }

    /* renamed from: a */
    public void m6745a(C1477b c1477b, final C1678a c1678a) {
        this.akj = c1477b;
        c1477b.m8035a(new AbstractViewOnClickListenerC1622d.a() { // from class: com.applovin.impl.a.a.b.a.a.1
            @Override // com.applovin.impl.mediation.debugger.p088ui.p093d.AbstractViewOnClickListenerC1622d.a
            public void onClick(final C1619a c1619a, C1621c c1621c) {
                if (c1619a.m8003wP() != C1477b.a.RECENT_ADS.ordinal()) {
                    return;
                }
                C1793b.m9618a(ActivityC1475a.this, MaxCreativeDebuggerDisplayedAdActivity.class, c1678a, new C1793b.a<MaxCreativeDebuggerDisplayedAdActivity>() { // from class: com.applovin.impl.a.a.b.a.a.1.1
                    @Override // com.applovin.impl.sdk.utils.C1793b.a
                    /* renamed from: a, reason: merged with bridge method [inline-methods] */
                    public void onActivityCreated(MaxCreativeDebuggerDisplayedAdActivity maxCreativeDebuggerDisplayedAdActivity) {
                        maxCreativeDebuggerDisplayedAdActivity.m6761a(ActivityC1475a.this.akj.m6757tL().get(c1619a.m8004wQ()), ActivityC1475a.this.akj.getSdk());
                    }
                });
            }
        });
    }

    /* renamed from: gf */
    private void m6744gf(int i2) {
        TextView textView = new TextView(this);
        textView.setGravity(17);
        textView.setTextSize(18.0f);
        textView.setText(i2);
        this.akw.addView(textView, new FrameLayout.LayoutParams(-1, -1, 17));
        this.akw.bringChildToFront(textView);
    }
}
