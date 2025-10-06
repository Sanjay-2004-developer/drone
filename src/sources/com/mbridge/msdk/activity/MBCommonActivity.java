package com.mbridge.msdk.activity;

import android.os.Build;
import android.os.Bundle;
import com.mbridge.msdk.foundation.webview.BrowserView;
import com.mbridge.msdk.foundation.webview.C7760b;

/* loaded from: classes3.dex */
public class MBCommonActivity extends DomainMBCommonActivity {

    /* renamed from: b */
    private boolean f18667b = false;

    @Override // com.mbridge.msdk.activity.DomainMBCommonActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        super.onCreate(bundle);
    }

    @Override // android.app.Activity
    public void finish() {
        if (this.browserView != null) {
            this.browserView.setListener(null);
            this.browserView.destroy();
        }
        BrowserView remove = C7760b.f21317a.remove(this.f18658a);
        if (remove != null) {
            remove.setListener(null);
            remove.destroy();
        }
        this.f18667b = true;
        super.finish();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.f18667b) {
            return;
        }
        if (this.browserView != null) {
            this.browserView.setListener(null);
            this.browserView.destroy();
        }
        BrowserView remove = C7760b.f21317a.remove(this.f18658a);
        if (remove != null) {
            remove.setListener(null);
            remove.destroy();
        }
    }
}
