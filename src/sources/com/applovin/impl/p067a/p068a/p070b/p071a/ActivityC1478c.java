package com.applovin.impl.p067a.p068a.p070b.p071a;

import android.app.Activity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.applovin.impl.p067a.p068a.p069a.C1474a;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.utils.C1805n;
import com.applovin.sdk.C1872R;

/* renamed from: com.applovin.impl.a.a.b.a.c */
/* loaded from: classes.dex */
public class ActivityC1478c extends Activity {
    private C1474a akI;
    private TextView akJ;
    private Button akK;
    private C1760n sdk;

    /* renamed from: a */
    public void m6761a(C1474a c1474a, C1760n c1760n) {
        this.akI = c1474a;
        this.sdk = c1760n;
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!isInitialized()) {
            finish();
            return;
        }
        setTitle(this.akI.m6740tG() + " - " + this.akI.getNetworkName());
        setContentView(C1872R.layout.creative_debugger_displayed_ad_detail_activity);
        m6760tN();
        Button button = (Button) findViewById(C1872R.id.report_ad_button);
        this.akK = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.applovin.impl.a.a.b.a.c$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivityC1478c.this.m6759o(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public /* synthetic */ void m6759o(View view) {
        this.sdk.m9152Co().m6735a(this.akI, this, true);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C1872R.menu.creative_debugger_displayed_ad_activity_menu, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (!isInitialized()) {
            finish();
            return false;
        }
        if (C1872R.id.action_share == menuItem.getItemId()) {
            this.sdk.m9152Co().m6735a(this.akI, this, false);
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* renamed from: tN */
    private void m6760tN() {
        C1805n c1805n = new C1805n();
        c1805n.m9813dz(this.sdk.m9152Co().m6734a(this.akI));
        String m6733X = this.sdk.m9152Co().m6733X(this.akI.m6741tH());
        if (m6733X != null) {
            c1805n.m9813dz("\nBid Response Preview:\n");
            c1805n.m9813dz(m6733X);
        }
        TextView textView = (TextView) findViewById(C1872R.id.email_report_tv);
        this.akJ = textView;
        textView.setText(c1805n.toString());
        this.akJ.setTextColor(ViewCompat.MEASURED_STATE_MASK);
    }

    private boolean isInitialized() {
        return (this.akI == null || this.sdk == null) ? false : true;
    }
}
