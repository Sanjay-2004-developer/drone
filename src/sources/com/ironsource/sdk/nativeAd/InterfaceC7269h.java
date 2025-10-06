package com.ironsource.sdk.nativeAd;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.mediationsdk.C7098p;
import com.ironsource.sdk.data.C7249g;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001:\u0001\u0007J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\b\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH&J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004H&J\b\u0010\u000e\u001a\u00020\u0006H&R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u000f8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\u0010\"\u0004\b\u0007\u0010\u0011¨\u0006\u0013"}, m29324d2 = {"Lcom/ironsource/sdk/nativeAd/h;", "", "Landroid/app/Activity;", "activity", "Lorg/json/JSONObject;", "loadParams", "", "a", "destroy", "Lcom/ironsource/sdk/nativeAd/f;", "viewHolder", "Lcom/ironsource/sdk/data/g;", "viewVisibilityParams", "clickParams", "b", "Lcom/ironsource/sdk/nativeAd/h$a;", "()Lcom/ironsource/sdk/nativeAd/h$a;", "(Lcom/ironsource/sdk/nativeAd/h$a;)V", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.sdk.nativeAd.h */
/* loaded from: classes3.dex */
public interface InterfaceC7269h {

    @Metadata(m29323d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&J\b\u0010\b\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0004H&¨\u0006\t"}, m29324d2 = {"Lcom/ironsource/sdk/nativeAd/h$a;", "", "Lcom/ironsource/sdk/nativeAd/c;", C7098p.f16386p, "", "a", "", "reason", "b", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.sdk.nativeAd.h$a */
    public interface a {
        /* renamed from: a */
        void mo23596a();

        /* renamed from: a */
        void mo23597a(C7264c adData);

        /* renamed from: a */
        void mo23598a(String reason);

        /* renamed from: b */
        void mo23599b();
    }

    /* renamed from: a */
    a mo23694a();

    /* renamed from: a */
    void mo23695a(Activity activity, JSONObject loadParams);

    /* renamed from: a */
    void mo23696a(C7249g viewVisibilityParams);

    /* renamed from: a */
    void mo23697a(C7267f viewHolder);

    /* renamed from: a */
    void mo23698a(a aVar);

    /* renamed from: a */
    void mo23699a(JSONObject clickParams);

    /* renamed from: b */
    void mo23700b();

    void destroy();
}
