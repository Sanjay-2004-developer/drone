package com.ironsource.mediationsdk;

import com.ironsource.eventsmodule.C6924b;
import com.ironsource.lifecycle.C6930a;
import com.ironsource.lifecycle.RunnableC6936g;
import com.ironsource.mediationsdk.events.C7037h;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005¨\u0006\t"}, m29324d2 = {"Lcom/ironsource/mediationsdk/c1;", "", "", "a", "Lcom/ironsource/lifecycle/a;", "Lcom/ironsource/lifecycle/a;", "calculator", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.mediationsdk.c1 */
/* loaded from: classes3.dex */
public final class C6995c1 {

    /* renamed from: a, reason: from kotlin metadata */
    private C6930a calculator;

    @Metadata(m29323d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, m29324d2 = {"Lcom/ironsource/mediationsdk/c1$a;", "Lcom/ironsource/lifecycle/g;", "", "run", "<init>", "(Lcom/ironsource/mediationsdk/c1;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
    /* renamed from: com.ironsource.mediationsdk.c1$a */
    private final class a extends RunnableC6936g {
        public a() {
        }

        @Override // com.ironsource.lifecycle.RunnableC6936g, java.lang.Runnable
        public void run() {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
            try {
                mediationAdditionalData.put(IronSourceConstants.EVENTS_DURATION, getTimeInForeground());
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
            C7037h.f15747P.mo20696a(new C6924b(44, mediationAdditionalData));
        }
    }

    /* renamed from: a */
    public final void m21208a() {
        this.calculator = new C6930a(new a());
    }
}
