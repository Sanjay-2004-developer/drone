package a;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import com.ironsource.environment.globaldata.a;
import com.ironsource.environment.globaldata.c;
import com.ironsource.environment.globaldata.d;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0006\u0010\u0004\u001a\u00020\u0002R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0006R$\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\t0\bj\b\u0012\u0004\u0012\u00020\t`\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"La/b;", "", "Lorg/json/JSONObject;", "tokenData", "a", "Lcom/ironsource/environment/globaldata/a$a;", "Lcom/ironsource/environment/globaldata/a$a;", "adUnit", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "mAuctionKeyList", "Lcom/ironsource/environment/globaldata/c;", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "Lcom/ironsource/environment/globaldata/c;", "mGlobalDataReader", "<init>", "(Lcom/ironsource/environment/globaldata/a$a;)V", "mediationsdk_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a.EnumC0213a adUnit;

    /* renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final ArrayList<String> mAuctionKeyList = new ArrayList<>(new a().a());

    /* renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final c mGlobalDataReader = new c();

    public b(a.EnumC0213a enumC0213a) {
        this.adUnit = enumC0213a;
    }

    private final JSONObject a(JSONObject tokenData) {
        JSONObject b2 = d.b(tokenData.optJSONObject("md"));
        if (b2 != null) {
            tokenData.put("md", b2);
        }
        return tokenData;
    }

    public final JSONObject a() {
        a.EnumC0213a enumC0213a = this.adUnit;
        JSONObject a2 = enumC0213a != null ? this.mGlobalDataReader.a(this.mAuctionKeyList, enumC0213a) : null;
        if (a2 == null) {
            a2 = this.mGlobalDataReader.a(this.mAuctionKeyList);
            Intrinsics.checkNotNullExpressionValue(a2, "mGlobalDataReader.getDataByKeys(mAuctionKeyList)");
        }
        return a(a2);
    }
}
