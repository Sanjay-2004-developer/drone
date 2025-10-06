package p426e;

import android.content.Context;
import com.ironsource.environment.globaldata.C6896c;
import com.ironsource.environment.globaldata.C6897d;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(m29323d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0004\u001a\u00020\u0002H\u0007J\u000e\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, m29324d2 = {"Le/b;", "", "Lorg/json/JSONObject;", "tokenData", "a", "Landroid/content/Context;", "context", "", "", "[Ljava/lang/String;", "mTokenKeyList", "Lcom/ironsource/environment/globaldata/c;", "b", "Lcom/ironsource/environment/globaldata/c;", "mGlobalDataReader", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: e.b */
/* loaded from: classes4.dex */
public final class C8731b {

    /* renamed from: a, reason: from kotlin metadata */
    private final String[] mTokenKeyList = C8730a.INSTANCE.m29247a();

    /* renamed from: b, reason: from kotlin metadata */
    private final C6896c mGlobalDataReader = new C6896c();

    /* renamed from: a */
    private final JSONObject m29248a(JSONObject tokenData) {
        JSONObject m20596b = C6897d.m20596b(tokenData.optJSONObject("md"));
        if (m20596b != null) {
            tokenData.put("md", m20596b);
        }
        return tokenData;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use the new method getToken(context: Context)")
    /* renamed from: a */
    public final JSONObject m29249a() {
        JSONObject m20590a = this.mGlobalDataReader.m20590a(this.mTokenKeyList);
        Intrinsics.checkNotNullExpressionValue(m20590a, "mGlobalDataReader.getDataByKeys(mTokenKeyList)");
        return m29248a(m20590a);
    }

    /* renamed from: a */
    public final JSONObject m29250a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        JSONObject m20587a = this.mGlobalDataReader.m20587a(context, this.mTokenKeyList);
        Intrinsics.checkNotNullExpressionValue(m20587a, "mGlobalDataReader.getDat…s(context, mTokenKeyList)");
        return m29248a(m20587a);
    }
}
