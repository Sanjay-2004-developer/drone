package com.applovin.impl.mediation.debugger.p088ui.p094e;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a;
import com.applovin.impl.sdk.C1760n;
import com.applovin.sdk.C1872R;

/* renamed from: com.applovin.impl.mediation.debugger.ui.e.d */
/* loaded from: classes.dex */
public class ActivityC1627d extends AbstractActivityC1606a {
    private String alf;
    private C1760n sdk;
    private String title;

    public void initialize(String str, String str2, C1760n c1760n) {
        this.sdk = c1760n;
        this.title = str;
        this.alf = str2;
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a
    protected C1760n getSdk() {
        return this.sdk;
    }

    @Override // com.applovin.impl.mediation.debugger.p088ui.AbstractActivityC1606a, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C1872R.layout.mediation_debugger_text_view_activity);
        setTitle(this.title);
        ((TextView) findViewById(C1872R.id.textView)).setText(this.alf);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C1872R.menu.mediation_debugger_activity_menu, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (C1872R.id.action_share == menuItem.getItemId()) {
            m8056we();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* renamed from: we */
    private void m8056we() {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", this.alf);
        intent.putExtra("android.intent.extra.TITLE", this.title);
        intent.putExtra("android.intent.extra.SUBJECT", this.title);
        startActivity(Intent.createChooser(intent, null));
    }
}
