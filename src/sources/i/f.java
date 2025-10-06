package i;

import com.ironsource.mediationsdk.model.v;
import k.a;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¨\u0006\u0006"}, d2 = {"Lcom/ironsource/mediationsdk/model/v;", com.ironsource.sdk.ISNAdView.a.f10885p, "", "isManual", "Lk/a;", "b", "mediationsdk_release"}, k = 2, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class f {
    /* JADX INFO: Access modifiers changed from: private */
    public static final k.a b(v vVar, boolean z) {
        return new k.a(z ? a.EnumC0316a.MANUAL : vVar.k().e() ? a.EnumC0316a.AUTOMATIC_LOAD_WHILE_SHOW : a.EnumC0316a.AUTOMATIC_LOAD_AFTER_CLOSE, vVar.k().j(), vVar.k().b(), -1L);
    }
}
