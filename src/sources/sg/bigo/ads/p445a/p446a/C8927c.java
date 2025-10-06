package sg.bigo.ads.p445a.p446a;

import android.content.ComponentName;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsServiceConnection;
import java.lang.ref.WeakReference;

/* renamed from: sg.bigo.ads.a.a.c */
/* loaded from: classes4.dex */
public final class C8927c extends CustomTabsServiceConnection {

    /* renamed from: a */
    private WeakReference<InterfaceC8928d> f25181a;

    public C8927c(InterfaceC8928d interfaceC8928d) {
        this.f25181a = new WeakReference<>(interfaceC8928d);
    }

    @Override // androidx.browser.customtabs.CustomTabsServiceConnection
    public final void onCustomTabsServiceConnected(ComponentName componentName, CustomTabsClient customTabsClient) {
        InterfaceC8928d interfaceC8928d = this.f25181a.get();
        if (interfaceC8928d != null) {
            interfaceC8928d.mo29445a(customTabsClient);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        InterfaceC8928d interfaceC8928d = this.f25181a.get();
        if (interfaceC8928d != null) {
            interfaceC8928d.mo29446b();
        }
    }
}
