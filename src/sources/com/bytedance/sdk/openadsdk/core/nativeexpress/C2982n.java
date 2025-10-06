package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.view.View;
import com.bytedance.sdk.component.adexpress.p164b.AbstractC2149a;
import com.bytedance.sdk.component.adexpress.p164b.C2161m;
import com.bytedance.sdk.component.adexpress.p164b.C2162n;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2151c;
import com.bytedance.sdk.component.adexpress.p164b.InterfaceC2155g;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: NativeRender.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.nativeexpress.n */
/* loaded from: classes2.dex */
public class C2982n extends AbstractC2149a<BackupView> {

    /* renamed from: a */
    AtomicBoolean f11749a = new AtomicBoolean(false);

    /* renamed from: b */
    private BackupView f11750b;

    /* renamed from: c */
    private final View f11751c;

    /* renamed from: d */
    private InterfaceC2151c f11752d;

    /* renamed from: e */
    private InterfaceC2155g f11753e;

    /* renamed from: f */
    private final C2161m f11754f;

    public C2982n(View view, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, C2161m c2161m) {
        this.f11751c = view;
        this.f11754f = c2161m;
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2152d
    /* renamed from: a */
    public void mo11421a(InterfaceC2155g interfaceC2155g) {
        this.f11753e = interfaceC2155g;
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.n.1
            @Override // java.lang.Runnable
            public void run() {
                C2982n.this.m16694b();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m16694b() {
        if (this.f11749a.get()) {
            return;
        }
        InterfaceC2151c interfaceC2151c = this.f11752d;
        boolean z = false;
        if (interfaceC2151c != null && interfaceC2151c.mo11420a((NativeExpressView) this.f11751c, 0)) {
            z = true;
        }
        if (!z) {
            this.f11753e.mo11418a(107);
            return;
        }
        this.f11754f.m11457e().mo11437e();
        BackupView backupView = (BackupView) this.f11751c.findViewWithTag("tt_express_backup_fl_tag_26");
        this.f11750b = backupView;
        if (backupView != null) {
            C2162n c2162n = new C2162n();
            BackupView backupView2 = this.f11750b;
            float realWidth = backupView2 == null ? 0.0f : backupView2.getRealWidth();
            BackupView backupView3 = this.f11750b;
            float realHeight = backupView3 != null ? backupView3.getRealHeight() : 0.0f;
            c2162n.m11521a(true);
            c2162n.m11516a(realWidth);
            c2162n.m11523b(realHeight);
            this.f11753e.mo11419a(this.f11750b, c2162n);
            return;
        }
        this.f11753e.mo11418a(107);
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.InterfaceC2152d
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public BackupView mo11422e() {
        return this.f11750b;
    }

    @Override // com.bytedance.sdk.component.adexpress.p164b.AbstractC2149a
    /* renamed from: a */
    public void mo11408a(InterfaceC2151c interfaceC2151c) {
        this.f11752d = interfaceC2151c;
    }
}
