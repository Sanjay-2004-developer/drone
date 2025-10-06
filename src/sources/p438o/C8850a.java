package p438o;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Metadata(m29323d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0002J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002J-\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00022\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\u0007\"\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\tJ\u0016\u0010\u000b\u001a\u00020\u00042\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0002R\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\f¨\u0006\u0014"}, m29324d2 = {"Lo/a;", "", "", "list", "", "a", "elem", "", "items", "([Ljava/lang/Object;)Ljava/util/List;", "methodArgs", "b", "Ljava/lang/String;", "CONST_COMMA", ApsMetricsDataMap.APSMETRICS_FIELD_CUSTOM, "CONST_START_OF_ARRAY", "d", "CONST_END_OF_ARRAY", "<init>", "()V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: o.a */
/* loaded from: classes4.dex */
public final class C8850a {

    /* renamed from: a */
    public static final C8850a f25105a = new C8850a();

    /* renamed from: b, reason: from kotlin metadata */
    private static final String CONST_COMMA = ",";

    /* renamed from: c, reason: from kotlin metadata */
    private static final String CONST_START_OF_ARRAY = "[";

    /* renamed from: d, reason: from kotlin metadata */
    private static final String CONST_END_OF_ARRAY = "]";

    private C8850a() {
    }

    /* renamed from: a */
    private final String m29383a(Object elem) {
        if (!(elem instanceof String)) {
            return String.valueOf(elem);
        }
        return "'" + elem + '\'';
    }

    /* renamed from: a */
    private final String m29384a(List<?> list) {
        Iterator<T> it = list.iterator();
        String str = "[";
        while (it.hasNext()) {
            str = str + f25105a.m29383a(it.next()) + AbstractJsonLexerKt.COMMA;
        }
        return StringsKt.removeSuffix(str, (CharSequence) CONST_COMMA) + AbstractJsonLexerKt.END_LIST;
    }

    /* renamed from: a */
    public final List<Object> m29385a(Object... items) {
        Intrinsics.checkNotNullParameter(items, "items");
        return CollectionsKt.listOf(Arrays.copyOf(items, items.length));
    }

    /* renamed from: b */
    public final String m29386b(List<? extends Object> methodArgs) {
        Intrinsics.checkNotNullParameter(methodArgs, "methodArgs");
        String str = new String();
        for (Object obj : methodArgs) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(obj instanceof List ? f25105a.m29384a((List<?>) obj) : f25105a.m29383a(obj));
            str = sb.toString() + AbstractJsonLexerKt.COMMA;
        }
        return StringsKt.removeSuffix(str, (CharSequence) CONST_COMMA);
    }
}
