package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.view.View;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.aa;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: NativeRender.java */
/* loaded from: classes2.dex */
public class n extends com.bytedance.sdk.component.adexpress.b.a<BackupView> {

    /* renamed from: a, reason: collision with root package name */
    AtomicBoolean f6643a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    private BackupView f6644b;

    /* renamed from: c, reason: collision with root package name */
    private final View f6645c;

    /* renamed from: d, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.b.c f6646d;

    /* renamed from: e, reason: collision with root package name */
    private com.bytedance.sdk.component.adexpress.b.g f6647e;

    /* renamed from: f, reason: collision with root package name */
    private final com.bytedance.sdk.component.adexpress.b.m f6648f;

    public n(View view, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, com.bytedance.sdk.component.adexpress.b.m mVar) {
        this.f6645c = view;
        this.f6648f = mVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.b.d
    public void a(com.bytedance.sdk.component.adexpress.b.g gVar) {
        this.f6647e = gVar;
        aa.a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.n.1
            @Override // java.lang.Runnable
            public void run() {
                n.this.b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.f6643a.get()) {
            return;
        }
        com.bytedance.sdk.component.adexpress.b.c cVar = this.f6646d;
        boolean z = false;
        if (cVar != null && cVar.a((NativeExpressView) this.f6645c, 0)) {
            z = true;
        }
        if (!z) {
            this.f6647e.a(107);
            return;
        }
        this.f6648f.e().e();
        BackupView backupView = (BackupView) this.f6645c.findViewWithTag("tt_express_backup_fl_tag_26");
        this.f6644b = backupView;
        if (backupView != null) {
            com.bytedance.sdk.component.adexpress.b.n nVar = new com.bytedance.sdk.component.adexpress.b.n();
            BackupView backupView2 = this.f6644b;
            float realWidth = backupView2 == null ? 0.0f : backupView2.getRealWidth();
            BackupView backupView3 = this.f6644b;
            float realHeight = backupView3 != null ? backupView3.getRealHeight() : 0.0f;
            nVar.a(true);
            nVar.a(realWidth);
            nVar.b(realHeight);
            this.f6647e.a(this.f6644b, nVar);
            return;
        }
        this.f6647e.a(107);
    }

    @Override // com.bytedance.sdk.component.adexpress.b.d
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BackupView e() {
        return this.f6644b;
    }

    @Override // com.bytedance.sdk.component.adexpress.b.a
    public void a(com.bytedance.sdk.component.adexpress.b.c cVar) {
        this.f6646d = cVar;
    }
}
