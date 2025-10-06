package sg.bigo.ads.a.a;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsServiceConnection;
import androidx.browser.customtabs.CustomTabsSession;
import sg.bigo.ads.a.a.b;

/* loaded from: classes4.dex */
public final class a implements d {

    /* renamed from: a, reason: collision with root package name */
    public CustomTabsClient f17468a;

    /* renamed from: b, reason: collision with root package name */
    public CustomTabsServiceConnection f17469b;

    /* renamed from: c, reason: collision with root package name */
    public InterfaceC0321a f17470c;

    /* renamed from: d, reason: collision with root package name */
    public CustomTabsCallback f17471d;

    /* renamed from: e, reason: collision with root package name */
    private CustomTabsSession f17472e;

    /* renamed from: sg.bigo.ads.a.a.a$a, reason: collision with other inner class name */
    public interface InterfaceC0321a {
        void c();

        void d();
    }

    public interface b {
        void a(Context context, b.a aVar);

        void a(b.a aVar);
    }

    public final CustomTabsSession a() {
        CustomTabsSession newSession;
        CustomTabsClient customTabsClient = this.f17468a;
        if (customTabsClient != null) {
            newSession = this.f17472e == null ? customTabsClient.newSession(new CustomTabsCallback() { // from class: sg.bigo.ads.a.a.a.1
                @Override // androidx.browser.customtabs.CustomTabsCallback
                public final void extraCallback(String str, Bundle bundle) {
                    super.extraCallback(str, bundle);
                }

                @Override // androidx.browser.customtabs.CustomTabsCallback
                public final void onMessageChannelReady(Bundle bundle) {
                    super.onMessageChannelReady(bundle);
                }

                @Override // androidx.browser.customtabs.CustomTabsCallback
                public final void onNavigationEvent(int i2, Bundle bundle) {
                    super.onNavigationEvent(i2, bundle);
                    if (a.this.f17471d != null) {
                        a.this.f17471d.onNavigationEvent(i2, bundle);
                    }
                }

                @Override // androidx.browser.customtabs.CustomTabsCallback
                public final void onPostMessage(String str, Bundle bundle) {
                    super.onPostMessage(str, bundle);
                }

                @Override // androidx.browser.customtabs.CustomTabsCallback
                public final void onRelationshipValidationResult(int i2, Uri uri, boolean z, Bundle bundle) {
                    super.onRelationshipValidationResult(i2, uri, z, bundle);
                }
            }) : null;
            return this.f17472e;
        }
        this.f17472e = newSession;
        return this.f17472e;
    }

    @Override // sg.bigo.ads.a.a.d
    public final void a(CustomTabsClient customTabsClient) {
        this.f17468a = customTabsClient;
        customTabsClient.warmup(0L);
        InterfaceC0321a interfaceC0321a = this.f17470c;
        if (interfaceC0321a != null) {
            interfaceC0321a.c();
        }
    }

    @Override // sg.bigo.ads.a.a.d
    public final void b() {
        this.f17468a = null;
        this.f17472e = null;
        InterfaceC0321a interfaceC0321a = this.f17470c;
        if (interfaceC0321a != null) {
            interfaceC0321a.d();
        }
    }
}
