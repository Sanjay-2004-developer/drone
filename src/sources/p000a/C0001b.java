package p000a;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.environment.globaldata.C6896c;
import com.ironsource.environment.globaldata.C6897d;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0004\u001a\u00020\u0002R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0006R$\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, m29324d2 = {"La/b;", "", "Lorg/json/JSONObject;", "tokenData", "a", "Lcom/ironsource/environment/globaldata/a$a;", "Lcom/ironsource/environment/globaldata/a$a;", "adUnit", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "mAuctionKeyList", "Lcom/ironsource/environment/globaldata/c;", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "Lcom/ironsource/environment/globaldata/c;", "mGlobalDataReader", "<init>", "(Lcom/ironsource/environment/globaldata/a$a;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: a.b */
/* loaded from: classes.dex */
public final class C0001b {

    /* renamed from: a, reason: from kotlin metadata */
    private final C6894a.a adUnit;

    /* renamed from: b, reason: from kotlin metadata */
    private final ArrayList<String> mAuctionKeyList = new ArrayList<>(new C0000a().m0a());

    /* renamed from: c, reason: from kotlin metadata */
    private final C6896c mGlobalDataReader = new C6896c();

    public C0001b(C6894a.a aVar) {
        this.adUnit = aVar;
    }

    /* renamed from: a */
    private final JSONObject m1a(JSONObject tokenData) {
        JSONObject m20596b = C6897d.m20596b(tokenData.optJSONObject("md"));
        if (m20596b != null) {
            tokenData.put("md", m20596b);
        }
        return tokenData;
    }

    /* renamed from: a */
    public final JSONObject m2a() {
        C6894a.a aVar = this.adUnit;
        JSONObject m20589a = aVar != null ? this.mGlobalDataReader.m20589a(this.mAuctionKeyList, aVar) : null;
        if (m20589a == null) {
            m20589a = this.mGlobalDataReader.m20588a(this.mAuctionKeyList);
            Intrinsics.checkNotNullExpressionValue(m20589a, "mGlobalDataReader.getDataByKeys(mAuctionKeyList)");
        }
        return m1a(m20589a);
    }
}
