package com.bytedance.sdk.openadsdk.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import android.view.WindowManager;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2926l;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.InterfaceC3005t;
import com.bytedance.sdk.openadsdk.core.bannerexpress.C2880a;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.dislike.C3056b;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.tool.C3156a;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class TTDelegateActivity extends TTBaseActivity {

    /* renamed from: c */
    private static final Map<String, C2880a.a> f8939c = Collections.synchronizedMap(new HashMap());

    /* renamed from: a */
    private Intent f8940a;

    /* renamed from: b */
    private InterfaceC3005t f8941b;

    /* renamed from: a */
    public static void m13776a(AbstractC2944q abstractC2944q, String str, C2880a.a aVar) {
        if (abstractC2944q == null) {
            return;
        }
        Intent intent = new Intent(C2985o.m16723a(), (Class<?>) TTDelegateActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("type", 6);
        intent.putExtra("ext_info", abstractC2944q.mo16303ac());
        intent.putExtra("filter_words", C3156a.m18190a(abstractC2944q.mo16305ae()));
        intent.putExtra("creative_info", abstractC2944q.mo16315ao().toString());
        intent.putExtra("closed_listener_key", str);
        if (aVar != null) {
            if (C3136b.m18071c()) {
                C2922h.m15900b().m15913a(str, aVar);
            } else {
                f8939c.put(str, aVar);
            }
        }
        if (C2985o.m16723a() != null) {
            C2985o.m16723a().startActivity(intent);
        }
    }

    /* renamed from: a */
    public static void m13775a(AbstractC2944q abstractC2944q, String str) {
        m13776a(abstractC2944q, str, null);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!C2926l.m15963e()) {
            finish();
            return;
        }
        m13779b();
        this.f8940a = getIntent();
        if (C2985o.m16723a() == null) {
            C2985o.m16724a(this);
        }
    }

    /* renamed from: b */
    private void m13779b() {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.alpha = 0.0f;
        window.setAttributes(attributes);
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (C2985o.m16723a() == null) {
            C2985o.m16724a(this);
        }
        setIntent(intent);
        this.f8940a = intent;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.TTBaseActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        InterfaceC3005t interfaceC3005t = this.f8941b;
        if ((interfaceC3005t == null || ((C3056b) interfaceC3005t).f12498a == null || !((C3056b) this.f8941b).f12498a.isShowing()) && this.f8940a != null) {
            m13780c();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    /* renamed from: c */
    private void m13780c() {
        int intExtra = this.f8940a.getIntExtra("type", 0);
        if (intExtra != 1) {
            if (intExtra == 6) {
                m13778a(this.f8940a.getStringExtra("ext_info"), this.f8940a.getStringExtra("filter_words"), this.f8940a.getStringExtra("closed_listener_key"), this.f8940a.getStringExtra("creative_info"));
                return;
            }
            finish();
        }
    }

    /* renamed from: a */
    private void m13778a(String str, String str2, final String str3, String str4) {
        if (str2 != null && str != null && this.f8941b == null) {
            C3056b c3056b = new C3056b(this, str, C3156a.m18191a(str2), str4);
            this.f8941b = c3056b;
            c3056b.m17656a(str3);
            this.f8941b.mo16981a(new InterfaceC3005t.a() { // from class: com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.1
                @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3005t.a
                /* renamed from: a */
                public void mo13782a(int i2, String str5) {
                    C2880a.a m15919c;
                    C2528l.m13482c("showDislike", "closedListenerKey=" + str3 + ",onSelected->position=" + i2 + ",value=" + str5);
                    if (TTDelegateActivity.f8939c != null && TTDelegateActivity.f8939c.size() > 0 && !TextUtils.isEmpty(str3) && !C3136b.m18071c()) {
                        C2880a.a aVar = (C2880a.a) TTDelegateActivity.f8939c.get(str3);
                        if (aVar != null) {
                            aVar.mo14111a();
                        }
                    } else if (!TextUtils.isEmpty(str3) && (m15919c = C2922h.m15900b().m15919c(str3)) != null) {
                        m15919c.mo14111a();
                        C2922h.m15900b().m15925d(str3);
                    }
                    TTDelegateActivity.this.m13777a(str3);
                    TTDelegateActivity.this.finish();
                }

                @Override // com.bytedance.sdk.openadsdk.core.InterfaceC3005t.a
                /* renamed from: a */
                public void mo13781a() {
                    if (!((C3056b) TTDelegateActivity.this.f8941b).m17659b()) {
                        TTDelegateActivity.this.m13777a(str3);
                        TTDelegateActivity.this.finish();
                    }
                    ((C3056b) TTDelegateActivity.this.f8941b).m17658a(false);
                }
            });
        }
        InterfaceC3005t interfaceC3005t = this.f8941b;
        if (interfaceC3005t != null) {
            interfaceC3005t.mo16980a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13777a(String str) {
        C2528l.m13482c("showDislike", "removeDislikeListener....closedListenerKey=" + str);
        Map<String, C2880a.a> map = f8939c;
        if (map == null || TextUtils.isEmpty(str)) {
            return;
        }
        map.remove(str);
        if (C2528l.m13488d()) {
            C2528l.m13482c("showDislike", "removeDislikeListener....mListenerMap.size:" + map.size());
        }
    }
}
