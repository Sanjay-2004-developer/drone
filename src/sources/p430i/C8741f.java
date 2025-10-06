package p430i;

import com.ironsource.mediationsdk.model.C7091v;
import com.ironsource.sdk.ISNAdView.C7180a;
import kotlin.Metadata;
import p432k.C8747a;

@Metadata(m29323d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¨\u0006\u0006"}, m29324d2 = {"Lcom/ironsource/mediationsdk/model/v;", C7180a.f17208p, "", "isManual", "Lk/a;", "b", "mediationsdk_release"}, m29325k = 2, m29326mv = {1, 8, 0})
/* renamed from: i.f */
/* loaded from: classes4.dex */
public final class C8741f {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final C8747a m29315b(C7091v c7091v, boolean z) {
        return new C8747a(z ? C8747a.a.MANUAL : c7091v.m22096k().m22595e() ? C8747a.a.AUTOMATIC_LOAD_WHILE_SHOW : C8747a.a.AUTOMATIC_LOAD_AFTER_CLOSE, c7091v.m22096k().m22600j(), c7091v.m22096k().m22592b(), -1L);
    }
}
