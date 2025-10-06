package sg.bigo.ads.p445a.p446a;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsServiceConnection;
import androidx.browser.customtabs.CustomTabsSession;
import sg.bigo.ads.p445a.p446a.C8926b;

/* renamed from: sg.bigo.ads.a.a.a */
/* loaded from: classes4.dex */
public final class C8925a implements InterfaceC8928d {

    /* renamed from: a */
    public CustomTabsClient f25168a;

    /* renamed from: b */
    public CustomTabsServiceConnection f25169b;

    /* renamed from: c */
    public a f25170c;

    /* renamed from: d */
    public CustomTabsCallback f25171d;

    /* renamed from: e */
    private CustomTabsSession f25172e;

    /* renamed from: sg.bigo.ads.a.a.a$a */
    public interface a {
        /* renamed from: c */
        void mo29447c();

        /* renamed from: d */
        void mo29448d();
    }

    /* renamed from: sg.bigo.ads.a.a.a$b */
    public interface b {
        /* renamed from: a */
        void mo29449a(Context context, C8926b.a aVar);

        /* renamed from: a */
        void mo29450a(C8926b.a aVar);
    }

    /* renamed from: a */
    public final CustomTabsSession m29444a() {
        CustomTabsSession newSession;
        CustomTabsClient customTabsClient = this.f25168a;
        if (customTabsClient != null) {
            newSession = this.f25172e == null ? customTabsClient.newSession(new CustomTabsCallback() { // from class: sg.bigo.ads.a.a.a.1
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
                    if (C8925a.this.f25171d != null) {
                        C8925a.this.f25171d.onNavigationEvent(i2, bundle);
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
            return this.f25172e;
        }
        this.f25172e = newSession;
        return this.f25172e;
    }

    @Override // sg.bigo.ads.p445a.p446a.InterfaceC8928d
    /* renamed from: a */
    public final void mo29445a(CustomTabsClient customTabsClient) {
        this.f25168a = customTabsClient;
        customTabsClient.warmup(0L);
        a aVar = this.f25170c;
        if (aVar != null) {
            aVar.mo29447c();
        }
    }

    @Override // sg.bigo.ads.p445a.p446a.InterfaceC8928d
    /* renamed from: b */
    public final void mo29446b() {
        this.f25168a = null;
        this.f25172e = null;
        a aVar = this.f25170c;
        if (aVar != null) {
            aVar.mo29448d();
        }
    }
}
