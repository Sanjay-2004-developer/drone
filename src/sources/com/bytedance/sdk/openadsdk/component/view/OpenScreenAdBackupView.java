package com.bytedance.sdk.openadsdk.component.view;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.core.model.C2940m;
import com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;

/* loaded from: classes2.dex */
public class OpenScreenAdBackupView extends BackupView {

    /* renamed from: a */
    private NativeExpressView f10704a;

    public OpenScreenAdBackupView(Context context) {
        super(context);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView
    /* renamed from: a */
    protected void mo14087a(View view, int i2, C2940m c2940m) {
        NativeExpressView nativeExpressView = this.f10704a;
        if (nativeExpressView != null) {
            nativeExpressView.mo11426a(view, i2, c2940m);
        }
    }

    /* renamed from: a */
    public void m15397a(NativeExpressView nativeExpressView) {
        this.f10704a = nativeExpressView;
        nativeExpressView.addView(this, new FrameLayout.LayoutParams(-1, -1));
    }
}
