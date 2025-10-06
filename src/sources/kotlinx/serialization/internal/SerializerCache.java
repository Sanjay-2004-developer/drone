package kotlinx.serialization.internal;

import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.sdk.constants.C7198a;
import kotlin.Metadata;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;

/* compiled from: Platform.common.kt */
@Metadata(m29323d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b`\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u001e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H&¨\u0006\u0007"}, m29324d2 = {"Lkotlinx/serialization/internal/SerializerCache;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "get", "Lkotlinx/serialization/KSerializer;", C7198a.h.f17580W, "Lkotlin/reflect/KClass;", "kotlinx-serialization-core"}, m29325k = 1, m29326mv = {1, 7, 1}, m29328xi = 48)
/* loaded from: classes4.dex */
public interface SerializerCache<T> {
    KSerializer<T> get(KClass<Object> key);
}
